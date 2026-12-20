package com.lacomerapp;

import h2.b0;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class lpropiedad_001boolcollecion extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f18696i;

    /* renamed from: j, reason: collision with root package name */
    private String f18697j;

    /* renamed from: k, reason: collision with root package name */
    private String f18698k;

    /* renamed from: l, reason: collision with root package name */
    private String[] f18699l;

    /* renamed from: m, reason: collision with root package name */
    private m6.n f18700m;

    /* renamed from: n, reason: collision with root package name */
    private String[] f18701n;

    /* renamed from: o, reason: collision with root package name */
    private String[] f18702o;

    /* renamed from: p, reason: collision with root package name */
    private b0 f18703p;

    /* renamed from: q, reason: collision with root package name */
    private h2.p f18704q;

    /* renamed from: r, reason: collision with root package name */
    private SdtSDTBack_Tc_Propiedad_Bool f18705r;

    public lpropiedad_001boolcollecion(int i10) {
        super(i10, new u0(lpropiedad_001boolcollecion.class), "");
    }

    private void k(b0 b0Var, String[] strArr) {
        this.f18703p = b0Var;
        this.f18699l = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        b0 b0Var = new b0(String.class, "internal", "");
        String[] strArr = {""};
        b0Var.fromJSonString(hVar.k("Id_propiedad"));
        j(b0Var, strArr);
        hVar.b("PropiedadJSON", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f18699l[0] = this.f18696i;
        h();
        g();
    }

    public void j(b0 b0Var, String[] strArr) {
        k(b0Var, strArr);
    }

    public void l() {
        this.f18696i = "";
        this.f18697j = "";
        this.f18698k = "";
        this.f18701n = new String[]{""};
        this.f18702o = new String[]{""};
        this.f18705r = new SdtSDTBack_Tc_Propiedad_Bool(this.f28598a, this.f28599b);
        this.f18704q = new h2.p(SdtSDTBack_Tc_Propiedad_Bool.class, "SDTBack_Tc_Propiedad_Bool", "LaComerApp_PerfHorario", this.f28598a);
        this.f18700m = new m6.f(this.f28599b, this.f28598a, new f(), new Object[]{new Object[]{this.f18701n, this.f18702o}});
    }

    protected void m() {
        this.f18700m.g(0, new Object[]{new Object[]{this.f18697j, this.f18703p, this.f18698k}, new int[]{7, 7}});
        this.f18700m.b(0);
        while (this.f18700m.a(0) != 101) {
            this.f18698k = this.f18701n[0];
            this.f18697j = this.f18702o[0];
            SdtSDTBack_Tc_Propiedad_Bool sdtSDTBack_Tc_Propiedad_Bool = new SdtSDTBack_Tc_Propiedad_Bool(this.f28598a, this.f28599b);
            this.f18705r = sdtSDTBack_Tc_Propiedad_Bool;
            sdtSDTBack_Tc_Propiedad_Bool.setgxTv_SdtSDTBack_Tc_Propiedad_Bool_Id_propiedad(this.f18697j);
            this.f18705r.setgxTv_SdtSDTBack_Tc_Propiedad_Bool_Isbool(true);
            this.f18704q.l(this.f18705r, 0);
            this.f18700m.e(0);
        }
        this.f18700m.c(0);
        this.f18696i = this.f18704q.Z(false);
        i();
    }
}
