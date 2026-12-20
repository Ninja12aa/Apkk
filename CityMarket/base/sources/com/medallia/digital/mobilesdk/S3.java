package com.medallia.digital.mobilesdk;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes3.dex */
final class S3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static S3 f24298c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f24299a = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f24300b = new a(0);

    public static class a implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f24301a;

        private a() {
            this.f24301a = new Handler(Looper.getMainLooper());
        }

        public /* synthetic */ a(int i10) {
            this();
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f24301a.post(runnable);
        }
    }

    private S3() {
    }

    public static S3 b() {
        if (f24298c == null) {
            f24298c = new S3();
        }
        return f24298c;
    }

    public Executor a() {
        return this.f24299a;
    }

    public Executor c() {
        return this.f24300b;
    }
}
