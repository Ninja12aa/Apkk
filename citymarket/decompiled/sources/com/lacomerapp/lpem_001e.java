package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class lpem_001e extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f18679i;

    /* renamed from: j, reason: collision with root package name */
    private String[] f18680j;

    /* renamed from: k, reason: collision with root package name */
    private String f18681k;

    /* renamed from: l, reason: collision with root package name */
    private String f18682l;

    /* renamed from: m, reason: collision with root package name */
    private String f18683m;

    /* renamed from: n, reason: collision with root package name */
    private String[] f18684n;

    public lpem_001e(int i10) {
        super(i10, new u0(lpem_001e.class), "");
    }

    private void l(String str, String[] strArr) {
        this.f18681k = str;
        this.f18684n = strArr;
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
        this.f18684n[0] = this.f18682l;
        h();
        g();
    }

    public void j(String str, String[] strArr) {
        l(str, strArr);
    }

    public String k(String str) {
        this.f18681k = str;
        this.f18684n = new String[]{""};
        m();
        n();
        return this.f18684n[0];
    }

    public void m() {
        this.f18682l = "";
        this.f18683m = "";
        this.f18679i = "";
        this.f18680j = new String[1];
    }

    protected void n() {
        if (d0.strcmp("", this.f18681k) != 0) {
            String str = this.f18683m;
            this.f18679i = str;
            this.f18680j[0] = str;
            new lpem_001(this.f28598a, this.f28599b).j(this.f18680j);
            String str2 = this.f18680j[0];
            this.f18679i = str2;
            this.f18683m = str2;
            this.f18682l = this.f28602e.j(this.f18681k, str2);
        }
        i();
    }

    public lpem_001e(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
