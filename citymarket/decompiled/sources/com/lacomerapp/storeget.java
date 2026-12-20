package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class storeget extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private int f22642i;

    /* renamed from: j, reason: collision with root package name */
    private String f22643j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f22644k;

    /* renamed from: l, reason: collision with root package name */
    private String f22645l;

    /* renamed from: m, reason: collision with root package name */
    private String f22646m;

    /* renamed from: n, reason: collision with root package name */
    private String[] f22647n;

    /* renamed from: o, reason: collision with root package name */
    private m6.n f22648o;

    /* renamed from: p, reason: collision with root package name */
    private String[] f22649p;

    /* renamed from: q, reason: collision with root package name */
    private String[] f22650q;

    /* renamed from: r, reason: collision with root package name */
    private boolean[] f22651r;

    /* renamed from: s, reason: collision with root package name */
    private int[] f22652s;

    public storeget(int i10) {
        super(i10, new u0(storeget.class), "");
    }

    private void k(String str, String[] strArr) {
        this.f22643j = str;
        this.f22647n = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        j(hVar.k("StoreId"), strArr);
        hVar.b("StoreVal", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f22647n[0] = this.f22645l;
        h();
        g();
    }

    public void j(String str, String[] strArr) {
        k(str, strArr);
    }

    public void l() {
        this.f22645l = "";
        this.f22649p = new String[]{""};
        this.f22650q = new String[]{""};
        this.f22651r = new boolean[]{false};
        this.f22652s = new int[1];
        this.f22646m = "";
        this.f22648o = new m6.f(this.f28599b, this.f28598a, new t(), new Object[]{new Object[]{this.f22649p, this.f22650q, this.f22651r, this.f22652s}});
    }

    protected void m() {
        this.f22648o.f(0, new Object[]{this.f22643j});
        while (this.f22648o.a(0) != 101) {
            String str = this.f22650q[0];
            this.f22646m = str;
            this.f22644k = this.f22651r[0];
            this.f22642i = this.f22652s[0];
            this.f22645l = str;
            this.f22648o.e(0);
        }
        this.f22648o.c(0);
        i();
    }

    public storeget(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
