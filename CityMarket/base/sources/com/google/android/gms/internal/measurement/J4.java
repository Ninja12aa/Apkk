package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class J4 implements I4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P6 f17498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17499b;

    public J4(P6 p10, String str) {
        this.f17498a = p10;
        this.f17499b = str;
    }

    @Override // com.google.android.gms.internal.measurement.I4
    public final P6 a(InterfaceC1858s4 interfaceC1858s4) {
        String str = this.f17499b;
        P6 p10 = this.f17498a;
        p10.f(str, interfaceC1858s4);
        return p10;
    }
}
