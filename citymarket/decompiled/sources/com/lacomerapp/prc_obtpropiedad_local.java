package com.lacomerapp;

import com.lacomerapp.mobile.propiedadoffline;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class prc_obtpropiedad_local extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f19457i;

    /* renamed from: j, reason: collision with root package name */
    private String[] f19458j;

    /* renamed from: k, reason: collision with root package name */
    private String f19459k;

    /* renamed from: l, reason: collision with root package name */
    private String f19460l;

    /* renamed from: m, reason: collision with root package name */
    private String[] f19461m;

    public prc_obtpropiedad_local(int i10) {
        super(i10, new u0(prc_obtpropiedad_local.class), "");
    }

    private void k(String str, String[] strArr) {
        this.f19459k = str;
        this.f19461m = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        j(hVar.k("Id_propiedad"), strArr);
        hVar.b("VALOR", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19461m[0] = this.f19460l;
        h();
        g();
    }

    public void j(String str, String[] strArr) {
        k(str, strArr);
    }

    public void l() {
        this.f19460l = "";
        this.f19457i = "";
        this.f19458j = new String[1];
    }

    protected void m() {
        String str = this.f19460l;
        this.f19457i = str;
        this.f19458j[0] = str;
        new propiedadoffline(this.f28598a, this.f28599b).j(this.f19459k, this.f19458j);
        String str2 = this.f19458j[0];
        this.f19457i = str2;
        this.f19460l = str2;
        i();
    }

    public prc_obtpropiedad_local(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
