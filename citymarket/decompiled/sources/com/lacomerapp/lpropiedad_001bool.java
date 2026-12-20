package com.lacomerapp;

import com.lacomerapp.mobile.propiedadofflinebool;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class lpropiedad_001bool extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private boolean f18691i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f18692j;

    /* renamed from: k, reason: collision with root package name */
    private boolean[] f18693k;

    /* renamed from: l, reason: collision with root package name */
    private String f18694l;

    /* renamed from: m, reason: collision with root package name */
    private boolean[] f18695m;

    public lpropiedad_001bool(int i10) {
        super(i10, new u0(lpropiedad_001bool.class), "");
    }

    private void k(String str, boolean[] zArr) {
        this.f18694l = str;
        this.f18695m = zArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        boolean[] zArr = {false};
        j(hVar.k("Id_propiedad"), zArr);
        hVar.b("isBool", d0.trim(d0.booltostr(zArr[0])));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f18695m[0] = this.f18691i;
        h();
        g();
    }

    public void j(String str, boolean[] zArr) {
        k(str, zArr);
    }

    public void l() {
        this.f18693k = new boolean[1];
    }

    protected void m() {
        boolean z10 = this.f18691i;
        this.f18692j = z10;
        this.f18693k[0] = z10;
        new propiedadofflinebool(this.f28598a, this.f28599b).j(this.f18694l, this.f18693k);
        boolean z11 = this.f18693k[0];
        this.f18692j = z11;
        this.f18691i = z11;
        i();
    }

    public lpropiedad_001bool(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
