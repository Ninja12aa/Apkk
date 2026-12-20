package com.lacomerapp;

import h2.d0;
import h2.h0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class lsdticket_001validaticket extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private boolean f18746i;

    /* renamed from: j, reason: collision with root package name */
    private String f18747j;

    /* renamed from: k, reason: collision with root package name */
    private String f18748k;

    /* renamed from: l, reason: collision with root package name */
    private String f18749l;

    /* renamed from: m, reason: collision with root package name */
    private boolean[] f18750m;

    /* renamed from: n, reason: collision with root package name */
    private String[] f18751n;

    public lsdticket_001validaticket(int i10) {
        super(i10, new u0(lsdticket_001validaticket.class), "");
    }

    private void k(String str, boolean[] zArr, String[] strArr) {
        this.f18747j = str;
        this.f18750m = zArr;
        this.f18751n = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        boolean[] zArr = {false};
        String[] strArr = {""};
        j(hVar.k("Ticket"), zArr, strArr);
        hVar.b("Error", d0.trim(d0.booltostr(zArr[0])));
        hVar.b("msgV", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f18750m[0] = this.f18746i;
        this.f18751n[0] = this.f18748k;
        h();
        g();
    }

    public void j(String str, boolean[] zArr, String[] strArr) {
        k(str, zArr, strArr);
    }

    public void l() {
        this.f18748k = "";
        this.f18749l = "";
    }

    protected void m() {
        this.f18749l = "^\\d{22}$";
        this.f18746i = true;
        if (h0.IsMatch(this.f18747j, "^\\d{22}$")) {
            this.f18746i = false;
        } else {
            this.f18748k = "El número de ticket debe ser de 22 digitos";
        }
        i();
    }
}
