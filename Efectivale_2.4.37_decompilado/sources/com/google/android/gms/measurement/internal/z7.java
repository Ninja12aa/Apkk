package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class z7 extends o {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ n8 f8880e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z7(n8 n8Var, zzgt zzgtVar) {
        super(zzgtVar);
        this.f8880e = n8Var;
    }

    @Override // com.google.android.gms.measurement.internal.o
    public final void c() {
        this.f8880e.f8546a.b().w().a("Tasks have been queued for a long time");
    }
}
