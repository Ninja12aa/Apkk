package com.onesignal;

import android.os.Handler;
import android.os.HandlerThread;
import com.onesignal.w3;

/* loaded from: classes3.dex */
class l3 extends HandlerThread {

    /* renamed from: b, reason: collision with root package name */
    private static final String f25356b = "com.onesignal.l3";

    /* renamed from: c, reason: collision with root package name */
    private static final Object f25357c = new Object();

    /* renamed from: d, reason: collision with root package name */
    private static l3 f25358d;

    /* renamed from: a, reason: collision with root package name */
    private final Handler f25359a;

    private l3() {
        super(f25356b);
        start();
        this.f25359a = new Handler(getLooper());
    }

    static l3 b() {
        if (f25358d == null) {
            synchronized (f25357c) {
                try {
                    if (f25358d == null) {
                        f25358d = new l3();
                    }
                } finally {
                }
            }
        }
        return f25358d;
    }

    void a(Runnable runnable) {
        synchronized (f25357c) {
            w3.a(w3.w.DEBUG, "Running destroyTimeout with runnable: " + runnable.toString());
            this.f25359a.removeCallbacks(runnable);
        }
    }

    void c(long j10, Runnable runnable) {
        synchronized (f25357c) {
            a(runnable);
            w3.a(w3.w.DEBUG, "Running startTimeout with timeout: " + j10 + " and runnable: " + runnable.toString());
            this.f25359a.postDelayed(runnable, j10);
        }
    }
}
