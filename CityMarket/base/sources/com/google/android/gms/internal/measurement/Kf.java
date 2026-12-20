package com.google.android.gms.internal.measurement;

import java.util.UUID;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Kf extends AbstractC1937wf {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Kf f17535g = new Kf(UUID.randomUUID());

    private Kf(UUID uuid) {
        super("<skip trace>", uuid, AbstractC1836qf.a(uuid), Of.f17624e, Cf.b());
    }

    @Override // com.google.android.gms.internal.measurement.Vf
    public final Vf O(String str, Pf pf, Uf uf) {
        throw new IllegalStateException("Can't create child trace for no trace!");
    }

    @Override // com.google.android.gms.internal.measurement.Vf
    public final Pf d() {
        return Of.f17624e;
    }
}
