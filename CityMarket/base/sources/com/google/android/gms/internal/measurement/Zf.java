package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.ListenableFuture;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Zf implements com.google.common.util.concurrent.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Vf f17868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.common.util.concurrent.i f17869b;

    public Zf(Vf vf, com.google.common.util.concurrent.i iVar) {
        this.f17868a = vf;
        this.f17869b = iVar;
    }

    @Override // com.google.common.util.concurrent.i
    public final ListenableFuture call() {
        Vf vf = this.f17868a;
        Intrinsics.c(vf);
        Uf ufB = Cf.b();
        Vf vfA = Cf.a(ufB, vf);
        try {
            ListenableFuture listenableFutureCall = this.f17869b.call();
            Cf.a(ufB, vfA);
            Intrinsics.checkNotNullExpressionValue(listenableFutureCall, "wrapInTrace(...)");
            return listenableFutureCall;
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
        com.google.common.util.concurrent.i iVar = this.f17869b;
        StringBuilder sb2 = new StringBuilder(iVar.toString().length() + 14);
        sb2.append("propagating=[");
        sb2.append(iVar);
        sb2.append(']');
        return sb2.toString();
    }
}
