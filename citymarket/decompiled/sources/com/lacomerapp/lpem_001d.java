package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class lpem_001d extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f18673i;

    /* renamed from: j, reason: collision with root package name */
    private String[] f18674j;

    /* renamed from: k, reason: collision with root package name */
    private String f18675k;

    /* renamed from: l, reason: collision with root package name */
    private String f18676l;

    /* renamed from: m, reason: collision with root package name */
    private String f18677m;

    /* renamed from: n, reason: collision with root package name */
    private String[] f18678n;

    public lpem_001d(int i10) {
        super(i10, new u0(lpem_001d.class), "");
    }

    private void l(String str, String[] strArr) {
        this.f18675k = str;
        this.f18678n = strArr;
        m();
        n();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        j(hVar.k("pCadena"), strArr);
        hVar.b("cCadena", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f18678n[0] = this.f18676l;
        h();
        g();
    }

    public void j(String str, String[] strArr) {
        l(str, strArr);
    }

    public String k(String str) {
        this.f18675k = str;
        this.f18678n = new String[]{""};
        m();
        n();
        return this.f18678n[0];
    }

    public void m() {
        this.f18676l = "";
        this.f18677m = "";
        this.f18673i = "";
        this.f18674j = new String[1];
    }

    protected void n() {
        if (d0.strcmp("", this.f18675k) != 0) {
            String str = this.f18677m;
            this.f18673i = str;
            this.f18674j[0] = str;
            new lpem_001(this.f28598a, this.f28599b).j(this.f18674j);
            String str2 = this.f18674j[0];
            this.f18673i = str2;
            this.f18677m = str2;
            this.f18676l = this.f28602e.i(this.f18675k, str2);
        }
        i();
    }

    public lpem_001d(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
