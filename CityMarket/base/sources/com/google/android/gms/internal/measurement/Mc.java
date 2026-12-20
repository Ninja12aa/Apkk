package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Mc implements InterfaceC1917vc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uc f17572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Nc f17573b;

    public Mc(Nc nc2, Uc uc2) {
        Objects.requireNonNull(nc2);
        this.f17573b = nc2;
        this.f17572a = uc2;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1917vc
    public final void a(C1900uc c1900uc) {
        Iterator it = this.f17573b.f17598f.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            if (((Lc) it.next()).a((Y1) c1900uc.y()) && !z10) {
                this.f17572a.zza();
                z10 = true;
            }
        }
    }
}
