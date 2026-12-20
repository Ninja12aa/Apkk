package com.lacomerapp;

import h2.b0;
import h2.d0;
import h2.h0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class getemailmask extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private byte f18219i;

    /* renamed from: j, reason: collision with root package name */
    private short f18220j;

    /* renamed from: k, reason: collision with root package name */
    private String f18221k;

    /* renamed from: l, reason: collision with root package name */
    private String f18222l;

    /* renamed from: m, reason: collision with root package name */
    private String f18223m;

    /* renamed from: n, reason: collision with root package name */
    private String f18224n;

    /* renamed from: o, reason: collision with root package name */
    private String f18225o;

    /* renamed from: p, reason: collision with root package name */
    private String[] f18226p;

    /* renamed from: q, reason: collision with root package name */
    private b0 f18227q;

    public getemailmask(int i10) {
        super(i10, new u0(getemailmask.class), "");
    }

    private void k(String str, String[] strArr) {
        this.f18222l = str;
        this.f18226p = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        j(hVar.k("Email"), strArr);
        hVar.b("Mask", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f18226p[0] = this.f18223m;
        h();
        g();
    }

    public void j(String str, String[] strArr) {
        k(str, strArr);
    }

    public void l() {
        this.f18223m = "";
        this.f18227q = new b0(String.class, "internal", "");
        this.f18224n = "";
        this.f18225o = "";
        this.f18221k = "";
    }

    protected void m() {
        b0 b0Var = new b0(String.class, "internal", "", h0.Split(this.f18222l, "@"));
        this.f18227q = b0Var;
        this.f18224n = (String) b0Var.elementAt(0);
        this.f18225o = (String) this.f18227q.elementAt(1);
        this.f18220j = (short) d0.len(this.f18224n);
        this.f18219i = (byte) 2;
        while (true) {
            byte b10 = this.f18219i;
            if (b10 > this.f18220j) {
                this.f18223m = d0.trim(this.f18224n) + "@" + d0.trim(this.f18225o);
                i();
                return;
            }
            String charAt = d0.charAt(this.f18224n, b10);
            this.f18221k = charAt;
            this.f18224n = d0.strReplace(this.f18224n, charAt, "*");
            this.f18219i = (byte) (this.f18219i + 2);
        }
    }
}
