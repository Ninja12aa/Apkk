package com.google.firebase.concurrent;

import android.os.StrictMode;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: CustomThreadFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements ThreadFactory {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ThreadFactory f21428e = Executors.defaultThreadFactory();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicLong f21429a = new AtomicLong();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f21430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final StrictMode.ThreadPolicy f21432d;

    public a(String str, int i10, StrictMode.ThreadPolicy threadPolicy) {
        this.f21430b = str;
        this.f21431c = i10;
        this.f21432d = threadPolicy;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = f21428e.newThread(new A3.c(27, this, runnable));
        Locale locale = Locale.ROOT;
        threadNewThread.setName(this.f21430b + " Thread #" + this.f21429a.getAndIncrement());
        return threadNewThread;
    }
}
