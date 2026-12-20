package com.google.android.gms.internal.measurement;

import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class S6 implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ V6 f17686b;

    public S6(V6 v10, String str) {
        Objects.requireNonNull(v10);
        this.f17686b = v10;
        C3247p.h(str);
        this.f17685a = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th) {
        this.f17686b.c().f6995f.b(th, this.f17685a);
    }
}
