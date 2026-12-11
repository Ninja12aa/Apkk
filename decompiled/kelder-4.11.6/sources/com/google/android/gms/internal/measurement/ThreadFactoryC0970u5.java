package com.google.android.gms.internal.measurement;

import java.util.concurrent.ThreadFactory;

/* renamed from: com.google.android.gms.internal.measurement.u5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class ThreadFactoryC0970u5 implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ ThreadFactoryC0970u5 f7594a = new ThreadFactoryC0970u5();

    @Override // java.util.concurrent.ThreadFactory
    public final /* synthetic */ Thread newThread(Runnable runnable) {
        Object obj = C0952s5.j;
        return new Thread(runnable, "ProcessStablePhenotypeFlag");
    }
}
