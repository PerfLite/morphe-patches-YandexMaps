package app.morphe.extension.yandexmaps;

import android.app.ActivityManager.RunningAppProcessInfo;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

import com.yandex.mapkit.location.LocationManager;
import com.yandex.mapkit.location.LocationSequenceQualitySession;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/**
 * Останавливает источники координат MapKit, когда приложение ушло в фон и ничего важного не делает.
 *
 * <p>Важность берётся у системы. Пока работает служба переднего плана (ведение по маршруту, запись поездки) или
 * приложением управляет Android Auto, процесс важнее фонового, и GPS остаётся включён.
 */
@SuppressWarnings("unused")
public final class BackgroundLocation {
    private static final String TAG = "BackgroundLocation";
    private static final long FIRST_CHECK_MS = 5_000;
    private static final long NEXT_CHECK_MS = 30_000;
    private static final long EVENT_CHECK_MS = 1_000;

    private static final Handler MAIN = new Handler(Looper.getMainLooper());
    private static final Set<Object> LIVE = Collections.newSetFromMap(new WeakHashMap<>());
    private static final Set<Object> SUSPENDED = Collections.newSetFromMap(new WeakHashMap<>());

    /** Приложение свёрнуто: между MapKit.onStop() и MapKit.onStart(). */
    private static volatile boolean background;

    /** Проверка повторяется: ведение может закончиться без открытия приложения. Спящий телефон таймер не будит. */
    private static final Runnable CHECK = new Runnable() {
        @Override
        public void run() {
            RunningAppProcessInfo process = new RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(process);
            if (process.importance >= RunningAppProcessInfo.IMPORTANCE_SERVICE) {
                suspendAll();
            } else {
                resumeAll();
            }
            MAIN.postDelayed(this, NEXT_CHECK_MS);
        }
    };

    private BackgroundLocation() {
    }

    /** Из конструкторов LocationManagerBinding и LocationSequenceQualitySessionBinding. */
    public static synchronized void created(Object source) {
        // У наследников (симулятор, заглушка) своего GPS нет.
        String name = source.getClass().getSimpleName();
        if (name.equals("LocationManagerBinding") || name.equals("LocationSequenceQualitySessionBinding")) {
            LIVE.add(source);
            checkSoon();
        }
    }

    /** Вместо {@link Context#startForegroundService}: в фоне могло начаться ведение по маршруту. */
    public static ComponentName startForegroundService(Context context, Intent intent) {
        ComponentName service = context.startForegroundService(intent);
        checkSoon();
        return service;
    }

    /** Вместо {@link LocationSequenceQualitySession#cancel}. */
    public static synchronized void cancel(LocationSequenceQualitySession session) {
        LIVE.remove(session);
        SUSPENDED.remove(session);
        session.cancel();
    }

    /** После MapKit.onStop(). */
    public static void onStop() {
        background = true;
        MAIN.removeCallbacks(CHECK);
        MAIN.postDelayed(CHECK, FIRST_CHECK_MS);
    }

    /** После MapKit.onStart(). */
    public static void onStart() {
        background = false;
        MAIN.removeCallbacks(CHECK);
        MAIN.post(BackgroundLocation::resumeAll);
    }

    private static void checkSoon() {
        if (!background) return;
        MAIN.postDelayed(() -> {
            if (!background) return;
            MAIN.removeCallbacks(CHECK);
            CHECK.run();
        }, EVENT_CHECK_MS);
    }

    private static synchronized void suspendAll() {
        for (Object source : new ArrayList<>(LIVE)) {
            if (SUSPENDED.contains(source)) continue;
            try {
                if (source instanceof LocationManager) {
                    ((LocationManager) source).suspend();
                } else {
                    ((LocationSequenceQualitySession) source).suspend();
                }
                SUSPENDED.add(source);
            } catch (RuntimeException e) {
                Log.w(TAG, "suspend", e);
            }
        }
    }

    private static synchronized void resumeAll() {
        for (Object source : new ArrayList<>(SUSPENDED)) {
            try {
                if (source instanceof LocationManager) {
                    ((LocationManager) source).resume();
                } else {
                    ((LocationSequenceQualitySession) source).resume();
                }
                SUSPENDED.remove(source);
            } catch (RuntimeException e) {
                Log.w(TAG, "resume", e);
            }
        }
    }
}
