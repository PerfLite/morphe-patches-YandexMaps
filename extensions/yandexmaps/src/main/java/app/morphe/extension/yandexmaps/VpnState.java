package app.morphe.extension.yandexmaps;

import android.net.NetworkCapabilities;

/** Отвечает приложению о сети так, как если бы VPN не было. */
@SuppressWarnings("unused")
public final class VpnState {
    private VpnState() {
    }

    /** Вместо {@link NetworkCapabilities#hasTransport}. */
    public static boolean hasTransport(NetworkCapabilities capabilities, int transport) {
        if (transport == NetworkCapabilities.TRANSPORT_VPN) return false;
        if (capabilities.hasTransport(transport)) return true;

        // VPN без сведений о сети под ним: без этого приложение решило бы, что сети нет.
        // Мобильная, а не Wi-Fi: так приложение не начнёт большие загрузки «только по Wi-Fi».
        return transport == NetworkCapabilities.TRANSPORT_CELLULAR
                && capabilities.hasTransport(NetworkCapabilities.TRANSPORT_VPN)
                && !capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI)
                && !capabilities.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET);
    }

    /** Вместо {@link NetworkCapabilities#hasCapability}. */
    public static boolean hasCapability(NetworkCapabilities capabilities, int capability) {
        return capability == NetworkCapabilities.NET_CAPABILITY_NOT_VPN || capabilities.hasCapability(capability);
    }
}
