package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class f9 extends o {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ g9 f8266e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f9(g9 g9Var, zzgt zzgtVar) {
        super(zzgtVar);
        this.f8266e = g9Var;
    }

    @Override // com.google.android.gms.measurement.internal.o
    public final void c() {
        this.f8266e.m();
        this.f8266e.f8546a.b().v().a("Starting upload from DelayedRunnable");
        this.f8266e.f8317b.C();
    }
}
