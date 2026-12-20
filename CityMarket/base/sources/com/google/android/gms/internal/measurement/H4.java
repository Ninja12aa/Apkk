package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class H4 implements I4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P6 f17461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17462b;

    public H4(P6 p10, String str) {
        this.f17461a = p10;
        this.f17462b = str;
    }

    @Override // com.google.android.gms.internal.measurement.I4
    public final P6 a(InterfaceC1858s4 interfaceC1858s4) {
        P6 p6C = this.f17461a.c();
        p6C.f(this.f17462b, interfaceC1858s4);
        return p6C;
    }
}
