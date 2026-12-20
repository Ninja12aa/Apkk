package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class lpem_001 extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f18671i;

    /* renamed from: j, reason: collision with root package name */
    private String[] f18672j;

    public lpem_001(int i10) {
        super(i10, new u0(lpem_001.class), "");
    }

    private void k(String[] strArr) {
        this.f18672j = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        j(strArr);
        hVar.b("Char", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f18672j[0] = this.f18671i;
        h();
        g();
    }

    public void j(String[] strArr) {
        k(strArr);
    }

    public void l() {
        this.f18671i = "";
    }

    protected void m() {
        this.f18671i = "6856AB1BB080431A3226754051524886";
        i();
    }

    public lpem_001(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
