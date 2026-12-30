package com.yandex.mapkit.location;

public interface LocationSequenceQualitySession {
    void suspend();

    void resume();

    void cancel();
}
