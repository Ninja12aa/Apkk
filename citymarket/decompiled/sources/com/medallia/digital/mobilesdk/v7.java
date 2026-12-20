package com.medallia.digital.mobilesdk;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* loaded from: classes3.dex */
final class v7 {

    /* renamed from: c, reason: collision with root package name */
    private static v7 f24521c;

    /* renamed from: a, reason: collision with root package name */
    private final Executor f24522a = Executors.newSingleThreadExecutor();

    /* renamed from: b, reason: collision with root package name */
    private final Executor f24523b = new b();

    private static class b implements Executor {

        /* renamed from: a, reason: collision with root package name */
        private final Handler f24524a;

        private b() {
            this.f24524a = new Handler(Looper.getMainLooper());
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f24524a.post(runnable);
        }
    }

    private v7() {
    }

    static v7 b() {
        if (f24521c == null) {
            f24521c = new v7();
        }
        return f24521c;
    }

    protected Executor a() {
        return this.f24522a;
    }

    protected Executor c() {
        return this.f24523b;
    }
}
