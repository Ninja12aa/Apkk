package com.lacomerapp;

import com.lacomerapp.mobile.propiedadofflinebool;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class lpropiedadapp_01bool extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private boolean f18732i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f18733j;

    /* renamed from: k, reason: collision with root package name */
    private boolean[] f18734k;

    /* renamed from: l, reason: collision with root package name */
    private String f18735l;

    /* renamed from: m, reason: collision with root package name */
    private boolean[] f18736m;

    public lpropiedadapp_01bool(int i10) {
        super(i10, new u0(lpropiedadapp_01bool.class), "");
    }

    private void k(String str, boolean[] zArr) {
        this.f18735l = str;
        this.f18736m = zArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        boolean[] zArr = {false};
        j(hVar.k("ID_PROPIEDAD"), zArr);
        hVar.b("IsBool", d0.trim(d0.booltostr(zArr[0])));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f18736m[0] = this.f18732i;
        h();
        g();
    }

    public void j(String str, boolean[] zArr) {
        k(str, zArr);
    }

    public void l() {
        this.f18734k = new boolean[1];
    }

    protected void m() {
        boolean z10 = this.f18732i;
        this.f18733j = z10;
        this.f18734k[0] = z10;
        new propiedadofflinebool(this.f28598a, this.f28599b).j(this.f18735l, this.f18734k);
        boolean z11 = this.f18734k[0];
        this.f18733j = z11;
        this.f18732i = z11;
        i();
    }
}
