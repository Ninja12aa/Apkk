package com.lacomerapp;

import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class storeset extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private byte f22653i;

    /* renamed from: j, reason: collision with root package name */
    private short f22654j;

    /* renamed from: k, reason: collision with root package name */
    private int f22655k;

    /* renamed from: l, reason: collision with root package name */
    private String f22656l;

    /* renamed from: m, reason: collision with root package name */
    private String f22657m;

    /* renamed from: n, reason: collision with root package name */
    private String f22658n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f22659o;

    /* renamed from: p, reason: collision with root package name */
    private String f22660p;

    /* renamed from: q, reason: collision with root package name */
    private String f22661q;

    /* renamed from: r, reason: collision with root package name */
    private m6.n f22662r;

    /* renamed from: s, reason: collision with root package name */
    private m6.n f22663s;

    public storeset(int i10) {
        super(i10, new u0(storeset.class), "");
    }

    private void k(String str, String str2) {
        this.f22656l = str;
        this.f22660p = str2;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        j(hVar.k("StoreId"), hVar.k("StoreVal"));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        h();
        g();
    }

    public void j(String str, String str2) {
        k(str, str2);
    }

    public void l() {
        this.f22661q = "";
        this.f22657m = "";
        this.f22658n = "";
        this.f22663s = new m6.f(this.f28599b, this.f28598a, new v(), new Object[0]);
        this.f22662r = new m6.f(this.f28599b, this.f28598a, new u(), new Object[]{new Object[0], new Object[0]});
    }

    protected void m() {
        String str;
        this.f22653i = (byte) 0;
        this.f22659o = false;
        this.f22662r.f(0, new Object[]{new Boolean(false), this.f22660p, this.f22656l});
        if (this.f22662r.a(0) != 101) {
            this.f22653i = (byte) 1;
        }
        if (this.f22653i == 0) {
            String str2 = this.f22656l;
            this.f22657m = str2;
            this.f22661q = this.f22660p;
            this.f22659o = false;
            this.f22662r.f(1, new Object[]{str2, new Integer(this.f22655k), new Boolean(this.f22659o), this.f22661q});
            if (this.f22662r.a(1) == 1) {
                this.f22654j = (short) 1;
                str = this.f28600c.getMessages().b("GXM_noupdate");
            } else {
                this.f22654j = (short) 0;
                str = "";
            }
            this.f22658n = str;
        }
        h2.b.k(this.f28599b, this.f28598a, this.f22662r, "storeset");
        i();
    }
}
