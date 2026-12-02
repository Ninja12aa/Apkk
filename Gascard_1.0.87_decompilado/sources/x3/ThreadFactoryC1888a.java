package x3;

import android.os.StrictMode;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;
import u.RunnableC1758s;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: x3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ThreadFactoryC1888a implements ThreadFactory {

    /* renamed from: e, reason: collision with root package name */
    public static final ThreadFactory f14044e = Executors.defaultThreadFactory();

    /* renamed from: a, reason: collision with root package name */
    public final AtomicLong f14045a = new AtomicLong();

    /* renamed from: b, reason: collision with root package name */
    public final String f14046b;

    /* renamed from: c, reason: collision with root package name */
    public final int f14047c;

    /* renamed from: d, reason: collision with root package name */
    public final StrictMode.ThreadPolicy f14048d;

    public ThreadFactoryC1888a(String str, int i6, StrictMode.ThreadPolicy threadPolicy) {
        this.f14046b = str;
        this.f14047c = i6;
        this.f14048d = threadPolicy;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread newThread = f14044e.newThread(new RunnableC1758s(this, 13, runnable));
        Locale locale = Locale.ROOT;
        newThread.setName(this.f14046b + " Thread #" + this.f14045a.getAndIncrement());
        return newThread;
    }
}
