package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class G4 implements I4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P6 f17425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17426b;

    public G4(P6 p10, String str) {
        this.f17425a = p10;
        this.f17426b = str;
    }

    @Override // com.google.android.gms.internal.measurement.I4
    public final P6 a(InterfaceC1858s4 interfaceC1858s4) {
        P6 p6C = this.f17425a.c();
        String str = this.f17426b;
        p6C.f(str, interfaceC1858s4);
        p6C.f17636d.put(str, Boolean.TRUE);
        return p6C;
    }
}
