package com.google.android.gms.internal.measurement;

import p174kotlin.Unit;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class cg implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p174kotlin.jvm.internal.I f17947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Vf f17948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Runnable f17949c;

    public cg(p174kotlin.jvm.internal.I i10, Vf vf, Runnable runnable) {
        this.f17947a = i10;
        this.f17948b = vf;
        this.f17949c = runnable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        if (((fg) this.f17947a.f31220a) != null) {
            throw null;
        }
        Vf vf = this.f17948b;
        Intrinsics.d(vf, "null cannot be cast to non-null type com.google.apps.tiktok.tracing.Trace");
        Runnable runnable = this.f17949c;
        Uf ufB = Cf.b();
        Vf vfA = Cf.a(ufB, vf);
        try {
            runnable.run();
            Unit unit = Unit.f31176a;
            Cf.a(ufB, vfA);
        } catch (Throwable th) {
            try {
                C1954xf.a(th);
                throw th;
            } catch (Throwable th2) {
                Cf.a(ufB, vfA);
                throw th2;
            }
        }
    }

    public final String toString() {
        Runnable runnable = this.f17949c;
        StringBuilder sb2 = new StringBuilder(runnable.toString().length() + 14);
        sb2.append("propagating=[");
        sb2.append(runnable);
        sb2.append(']');
        return sb2.toString();
    }
}
