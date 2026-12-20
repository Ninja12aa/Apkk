package com.google.android.gms.internal.mlkit_common;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class r8 implements InterfaceC2048f8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D5 f18929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public B7 f18930b = new B7();

    private r8(D5 d10, int i10) {
        this.f18929a = d10;
        C8.a();
    }

    public static r8 a(D5 d10) {
        return new r8(d10, 0);
    }

    public static r8 b() {
        return new r8(new D5(), 0);
    }
}
