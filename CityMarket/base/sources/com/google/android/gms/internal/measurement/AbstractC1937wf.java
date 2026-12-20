package com.google.android.gms.internal.measurement;

import java.util.UUID;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.wf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1937wf extends AbstractC1836qf {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Pf f18461f;

    public AbstractC1937wf(String str, Vf vf, Pf pf, Uf uf) {
        super(str, vf, uf);
        com.google.common.base.o.e(pf.f17643c);
        this.f18461f = pf;
    }

    public AbstractC1937wf(String str, UUID uuid, String str2, Pf pf, Uf uf) {
        super(str, uuid, str2, uf);
        com.google.common.base.o.e(pf.f17643c);
        this.f18461f = pf;
    }

    @Override // com.google.android.gms.internal.measurement.Vf
    public final Pf zzh() {
        return Pf.a(this.f18461f, d());
    }
}
