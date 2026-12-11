package io.sentry.android.core;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;
import io.sentry.ILogger;
import io.sentry.SentryLevel;

/* loaded from: classes4.dex */
public final class SentryShakeDetector implements SensorEventListener {
    static final int ACCELERATION_THRESHOLD = 13;
    private Sensor accelerometer;
    private boolean closed;
    private Handler handler;
    private HandlerThread handlerThread;
    private volatile Listener listener;
    private ILogger logger;
    private final SampleQueue queue = new SampleQueue();
    private SensorManager sensorManager;

    public interface Listener {
        void onShake();
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    public SentryShakeDetector(ILogger iLogger) {
        this.logger = iLogger;
    }

    synchronized void reopen() {
        this.closed = false;
    }

    synchronized void init(Context context, ILogger iLogger) {
        this.logger = iLogger;
        init(context);
    }

    private synchronized void init(Context context) {
        if (this.closed) {
            return;
        }
        if (this.sensorManager == null) {
            this.sensorManager = (SensorManager) context.getSystemService("sensor");
        }
        SensorManager sensorManager = this.sensorManager;
        if (sensorManager != null && this.accelerometer == null) {
            this.accelerometer = sensorManager.getDefaultSensor(1, false);
        }
        if (this.accelerometer != null && this.handlerThread == null) {
            HandlerThread handlerThread = new HandlerThread("sentry-shake");
            this.handlerThread = handlerThread;
            handlerThread.start();
            this.handler = new Handler(this.handlerThread.getLooper());
        }
    }

    public synchronized void start(Context context, Listener listener) {
        if (this.closed) {
            return;
        }
        this.listener = listener;
        init(context);
        SensorManager sensorManager = this.sensorManager;
        if (sensorManager == null) {
            this.logger.log(SentryLevel.WARNING, "SensorManager is not available. Shake detection disabled.", new Object[0]);
            return;
        }
        Sensor sensor = this.accelerometer;
        if (sensor == null) {
            this.logger.log(SentryLevel.WARNING, "Accelerometer sensor not available. Shake detection disabled.", new Object[0]);
        } else {
            sensorManager.registerListener(this, sensor, 3, this.handler);
        }
    }

    public synchronized void stop() {
        this.listener = null;
        SensorManager sensorManager = this.sensorManager;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
        Handler handler = this.handler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: io.sentry.android.core.SentryShakeDetector$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    SentryShakeDetector.this.m1785lambda$stop$0$iosentryandroidcoreSentryShakeDetector();
                }
            });
        }
    }

    /* renamed from: lambda$stop$0$io-sentry-android-core-SentryShakeDetector, reason: not valid java name */
    /* synthetic */ void m1785lambda$stop$0$iosentryandroidcoreSentryShakeDetector() {
        this.queue.clear();
    }

    public synchronized void close() {
        this.closed = true;
        stop();
        HandlerThread handlerThread = this.handlerThread;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            this.handlerThread = null;
            this.handler = null;
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() != 1) {
            return;
        }
        float f = sensorEvent.values[0];
        float f2 = sensorEvent.values[1];
        float f3 = sensorEvent.values[2];
        this.queue.add(sensorEvent.timestamp, Math.sqrt((double) (((f * f) + (f2 * f2)) + (f3 * f3))) > 13.0d);
        if (this.queue.isShaking()) {
            this.queue.clear();
            Listener listener = this.listener;
            if (listener != null) {
                listener.onShake();
            }
        }
    }

    static class SampleQueue {
        private static final long MAX_WINDOW_SIZE_NS = 500000000;
        private static final int MIN_QUEUE_SIZE = 4;
        private static final long MIN_WINDOW_SIZE_NS = 250000000;
        private int acceleratingCount;
        private Sample newest;
        private Sample oldest;
        private final SamplePool pool = new SamplePool();
        private int sampleCount;

        SampleQueue() {
        }

        void add(long j, boolean z) {
            purge(j - MAX_WINDOW_SIZE_NS);
            Sample acquire = this.pool.acquire();
            acquire.timestamp = j;
            acquire.accelerating = z;
            acquire.next = null;
            Sample sample = this.newest;
            if (sample != null) {
                sample.next = acquire;
            }
            this.newest = acquire;
            if (this.oldest == null) {
                this.oldest = acquire;
            }
            this.sampleCount++;
            if (z) {
                this.acceleratingCount++;
            }
        }

        void clear() {
            while (true) {
                Sample sample = this.oldest;
                if (sample != null) {
                    this.oldest = sample.next;
                    this.pool.release(sample);
                } else {
                    this.newest = null;
                    this.sampleCount = 0;
                    this.acceleratingCount = 0;
                    return;
                }
            }
        }

        private void purge(long j) {
            Sample sample;
            while (this.sampleCount >= 4 && (sample = this.oldest) != null && j - sample.timestamp > 0) {
                Sample sample2 = this.oldest;
                if (sample2.accelerating) {
                    this.acceleratingCount--;
                }
                this.sampleCount--;
                Sample sample3 = sample2.next;
                this.oldest = sample3;
                if (sample3 == null) {
                    this.newest = null;
                }
                this.pool.release(sample2);
            }
        }

        boolean isShaking() {
            Sample sample = this.newest;
            if (sample == null || this.oldest == null || this.sampleCount < 4 || sample.timestamp - this.oldest.timestamp < MIN_WINDOW_SIZE_NS) {
                return false;
            }
            int i = this.acceleratingCount;
            int i2 = this.sampleCount;
            return i >= (i2 >> 1) + (i2 >> 2);
        }
    }

    static class Sample {
        boolean accelerating;
        Sample next;
        long timestamp;

        Sample() {
        }
    }

    static class SamplePool {
        private Sample head;

        SamplePool() {
        }

        Sample acquire() {
            Sample sample = this.head;
            if (sample == null) {
                return new Sample();
            }
            this.head = sample.next;
            return sample;
        }

        void release(Sample sample) {
            sample.next = this.head;
            this.head = sample;
        }
    }
}
