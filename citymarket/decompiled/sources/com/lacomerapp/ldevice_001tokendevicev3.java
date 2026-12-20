package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class ldevice_001tokendevicev3 extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f18293i;

    /* renamed from: j, reason: collision with root package name */
    private String[] f18294j;

    /* renamed from: k, reason: collision with root package name */
    private String f18295k;

    /* renamed from: l, reason: collision with root package name */
    private String f18296l;

    /* renamed from: m, reason: collision with root package name */
    private String f18297m;

    /* renamed from: n, reason: collision with root package name */
    private String[] f18298n;

    public ldevice_001tokendevicev3(int i10) {
        super(i10, new u0(ldevice_001tokendevicev3.class), "");
    }

    private void k(String str, String str2, String[] strArr) {
        this.f18295k = str;
        this.f18296l = str2;
        this.f18298n = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        j(hVar.k("cObjName"), hVar.k("Flujo"), strArr);
        hVar.b("AutBinW", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f18298n[0] = this.f18297m;
        h();
        g();
    }

    public void j(String str, String str2, String[] strArr) {
        k(str, str2, strArr);
    }

    public void l() {
        this.f18297m = "";
        this.f18293i = "";
        this.f18294j = new String[1];
    }

    protected void m() {
        String str = this.f18297m;
        this.f18293i = str;
        this.f18294j[0] = str;
        new autbinwtoken(this.f28598a, this.f28599b).j(this.f18295k, this.f18296l, this.f18294j);
        String str2 = this.f18294j[0];
        this.f18293i = str2;
        this.f18297m = str2;
        i();
    }

    public ldevice_001tokendevicev3(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
