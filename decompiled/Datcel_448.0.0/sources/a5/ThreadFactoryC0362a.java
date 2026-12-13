package a5;

import android.os.StrictMode;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: a5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ThreadFactoryC0362a implements ThreadFactory {

    /* renamed from: e, reason: collision with root package name */
    public static final ThreadFactory f8419e = Executors.defaultThreadFactory();

    /* renamed from: a, reason: collision with root package name */
    public final AtomicLong f8420a = new AtomicLong();

    /* renamed from: b, reason: collision with root package name */
    public final String f8421b;

    /* renamed from: c, reason: collision with root package name */
    public final int f8422c;

    /* renamed from: d, reason: collision with root package name */
    public final StrictMode.ThreadPolicy f8423d;

    public ThreadFactoryC0362a(String str, int i9, StrictMode.ThreadPolicy threadPolicy) {
        this.f8421b = str;
        this.f8422c = i9;
        this.f8423d = threadPolicy;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread newThread = f8419e.newThread(new Z4.d(1, this, runnable));
        Locale locale = Locale.ROOT;
        newThread.setName(this.f8421b + " Thread #" + this.f8420a.getAndIncrement());
        return newThread;
    }
}
