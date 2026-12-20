package com.google.android.gms.internal.mlkit_common;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k8 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o8 f18845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2048f8 f18846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ zzmv f18847c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f18848d;

    public /* synthetic */ k8(o8 o8Var, InterfaceC2048f8 interfaceC2048f8, zzmv zzmvVar, String str) {
        this.f18845a = o8Var;
        this.f18846b = interfaceC2048f8;
        this.f18847c = zzmvVar;
        this.f18848d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        o8 o8Var = this.f18845a;
        o8Var.getClass();
        InterfaceC2048f8 interfaceC2048f8 = this.f18846b;
        r8 r8Var = (r8) interfaceC2048f8;
        D5 d10 = r8Var.f18929a;
        d10.f18598b = this.f18847c;
        D7 d11 = new F5(d10, null).f18628a;
        if (d11 == null || (str = d11.f18606d) == null || str.isEmpty()) {
            str = "NA";
        }
        r8Var.f18930b = o8Var.c(str, this.f18848d);
        o8Var.f18885c.a(interfaceC2048f8);
    }
}
