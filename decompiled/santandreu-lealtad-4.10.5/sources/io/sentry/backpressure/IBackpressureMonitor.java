package io.sentry.backpressure;

/* loaded from: classes4.dex */
public interface IBackpressureMonitor {
    void close();

    int getDownsampleFactor();

    void start();
}
