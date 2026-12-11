package com.google.android.gms.internal.measurement;

import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* renamed from: com.google.android.gms.internal.measurement.v3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ThreadFactoryC0977v3 implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    public final ThreadFactory f7608a;

    public ThreadFactoryC0977v3(F3 f32) {
        Objects.requireNonNull(f32);
        this.f7608a = Executors.defaultThreadFactory();
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread newThread = this.f7608a.newThread(runnable);
        newThread.setName("ScionFrontendApi");
        return newThread;
    }
}
