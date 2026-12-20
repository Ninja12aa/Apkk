package com.google.android.gms.internal.measurement;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Jf extends AbstractC1937wf implements InterfaceC1920vf {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Exception f17518g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f17519h;

    public Jf(String str, InterfaceC1920vf interfaceC1920vf, Pf pf, boolean z10, Uf uf) {
        super("<missing root>:".concat(str), interfaceC1920vf, Pf.a(pf, Of.f17625f), uf);
        this.f17518g = interfaceC1920vf.zzf();
        this.f17519h = z10;
    }

    public Jf(UUID uuid, String str, String str2, Pf pf, Exception exc, boolean z10, boolean z11, Uf uf) {
        super("<missing root>:".concat(str2), uuid, str, Pf.a(pf, Of.f17625f), uf);
        this.f17518g = exc;
        this.f17519h = false;
    }

    @Override // com.google.android.gms.internal.measurement.Vf
    public final Vf O(String str, Pf pf, Uf uf) {
        AtomicReference atomicReference = Cf.f17330a;
        return n0(str, pf, true, uf);
    }

    @Override // com.google.android.gms.internal.measurement.Vf
    public final Pf d() {
        return Of.f17624e;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1920vf
    public final Jf n0(String str, Pf pf, boolean z10, Uf uf) {
        boolean z11 = this.f17519h;
        if (z10 && !z11) {
            AtomicReference atomicReference = Cf.f17330a;
        }
        return new Jf(str, this, pf, (z10 && !z11) || z11, uf);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1920vf
    public final Exception zzf() {
        return this.f17518g;
    }
}
