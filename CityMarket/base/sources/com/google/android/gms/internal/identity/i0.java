package com.google.android.gms.internal.identity;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class i0 extends g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k0 f17234c;

    public i0(k0 k0Var, int i10) {
        super(k0Var.size(), i10);
        this.f17234c = k0Var;
    }

    @Override // com.google.android.gms.internal.identity.g0
    public final Object a(int i10) {
        return this.f17234c.get(i10);
    }
}
