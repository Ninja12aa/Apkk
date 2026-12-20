package com.lacomerapp;

import h2.b0;
import h2.h0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class prcortartexto extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f19635i;

    /* renamed from: j, reason: collision with root package name */
    private String f19636j;

    /* renamed from: k, reason: collision with root package name */
    private b0[] f19637k;

    /* renamed from: l, reason: collision with root package name */
    private b0 f19638l;

    public prcortartexto(int i10) {
        super(i10, new u0(prcortartexto.class), "");
    }

    private void k(String str, String str2, b0[] b0VarArr) {
        this.f19636j = str;
        this.f19635i = str2;
        this.f19637k = b0VarArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        b0[] b0VarArr = {new b0(String.class, "internal", "")};
        j(hVar.k("TextoCortar"), hVar.k("ExpresionRegular"), b0VarArr);
        b0 b0Var = b0VarArr[0];
        if (b0Var != null) {
            hVar.b("TextoColeccion", b0Var.W());
        }
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19637k[0] = this.f19638l;
        h();
        g();
    }

    public void j(String str, String str2, b0[] b0VarArr) {
        k(str, str2, b0VarArr);
    }

    public void l() {
        this.f19638l = new b0(String.class, "internal", "");
    }

    protected void m() {
        this.f19638l = new b0(String.class, "internal", "", h0.Split(this.f19636j, this.f19635i));
        i();
    }
}
