package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class utf8tochar extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f22706i;

    /* renamed from: j, reason: collision with root package name */
    private String[] f22707j;

    public utf8tochar(int i10) {
        super(i10, new u0(utf8tochar.class), "");
    }

    private void k(String[] strArr) {
        this.f22706i = strArr[0];
        this.f22707j = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        strArr[0] = hVar.k("Palabras");
        j(strArr);
        hVar.b("Palabras", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f22707j[0] = this.f22706i;
        h();
        g();
    }

    public void j(String[] strArr) {
        k(strArr);
    }

    public void l() {
    }

    protected void m() {
        this.f22706i = d0.strReplace(d0.strReplace(d0.strReplace(d0.strReplace(d0.strReplace(d0.strReplace(d0.strReplace(d0.strReplace(d0.strReplace(d0.strReplace(d0.strReplace(d0.strReplace(d0.strReplace(d0.strReplace(this.f22706i, "%C3%B1", "ñ"), "%C3%91", "Ñ"), "%C3%A1", "á"), "%C3%A9", "é"), "%C3%AD", "í"), "%C3%B3", "ó"), "%C3%BA", "ú"), "%C3%81", "Á"), "%C3%89", "É"), "%C3%8D", "Í"), "%C3%93", "Ó"), "%C3%9A", "Ú"), "%C3%BC", "ü"), "%C3%9C", "Ü");
        i();
    }

    public utf8tochar(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
