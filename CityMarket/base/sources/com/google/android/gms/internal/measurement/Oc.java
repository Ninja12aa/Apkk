package com.google.android.gms.internal.measurement;

import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Oc implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Runnable f17620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.common.util.concurrent.A f17621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f17622c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TimeUnit f17623d;

    public Oc(Rc rc2, Runnable runnable, com.google.common.util.concurrent.A a10, long j10, TimeUnit timeUnit) {
        this.f17620a = runnable;
        this.f17621b = a10;
        this.f17622c = j10;
        this.f17623d = timeUnit;
        Objects.requireNonNull(rc2);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f17620a.run();
        com.google.common.util.concurrent.C.b.a aVarSchedule = this.f17621b.schedule((Runnable) this, this.f17622c, this.f17623d);
        aVarSchedule.c(new Fc(aVarSchedule), com.google.common.util.concurrent.C.a());
    }
}
