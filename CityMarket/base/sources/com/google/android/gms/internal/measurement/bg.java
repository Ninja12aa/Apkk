package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.ListenableFuture;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class bg implements com.google.common.util.concurrent.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Vf f17918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.common.util.concurrent.j f17919b;

    public bg(Vf vf, com.google.common.util.concurrent.j jVar) {
        this.f17918a = vf;
        this.f17919b = jVar;
    }

    @Override // com.google.common.util.concurrent.j
    public final ListenableFuture apply(Object obj) {
        Vf vf = this.f17918a;
        Intrinsics.c(vf);
        Uf ufB = Cf.b();
        Vf vfA = Cf.a(ufB, vf);
        try {
            ListenableFuture listenableFutureApply = this.f17919b.apply(obj);
            if (listenableFutureApply == null) {
                throw new IllegalStateException("AsyncFunction should return a ListenableFuture instead of null.");
            }
            Cf.a(ufB, vfA);
            return listenableFutureApply;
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
        com.google.common.util.concurrent.j jVar = this.f17919b;
        StringBuilder sb2 = new StringBuilder(jVar.toString().length() + 14);
        sb2.append("propagating=[");
        sb2.append(jVar);
        sb2.append(']');
        return sb2.toString();
    }
}
