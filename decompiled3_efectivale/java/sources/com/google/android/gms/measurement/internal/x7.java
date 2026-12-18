package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class x7 extends o {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ n8 f8832e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x7(n8 n8Var, zzgt zzgtVar) {
        super(zzgtVar);
        this.f8832e = n8Var;
    }

    @Override // com.google.android.gms.measurement.internal.o
    public final void c() {
        n8 n8Var = this.f8832e;
        n8Var.h();
        if (!n8Var.z()) {
            return;
        }
        n8Var.f8546a.b().v().a("Inactivity, disconnecting from the service");
        n8Var.Q();
    }
}
