package io.sentry.android.core.internal.util;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import io.sentry.util.thread.IThreadChecker;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e implements IThreadChecker {

    /* renamed from: a, reason: collision with root package name */
    public static final e f9264a;

    /* renamed from: b, reason: collision with root package name */
    public static volatile long f9265b;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, io.sentry.android.core.internal.util.e] */
    static {
        ?? obj = new Object();
        new Handler(Looper.getMainLooper()).post(new E1.c(11));
        f9264a = obj;
        f9265b = Process.myTid();
    }

    public static long d(Thread thread) {
        if (Build.VERSION.SDK_INT >= 36) {
            return thread.threadId();
        }
        return thread.getId();
    }

    @Override // io.sentry.util.thread.IThreadChecker
    public final String a() {
        if (c()) {
            return "main";
        }
        return Thread.currentThread().getName();
    }

    @Override // io.sentry.util.thread.IThreadChecker
    public final long b() {
        return Process.myTid();
    }

    @Override // io.sentry.util.thread.IThreadChecker
    public final boolean c() {
        if (d(Looper.getMainLooper().getThread()) == d(Thread.currentThread())) {
            return true;
        }
        return false;
    }
}
