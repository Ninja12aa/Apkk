package com.lacomerapp;

import h2.b0;
import h2.d0;
import h2.h0;
import h2.p0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class probtienepalabrasporcoma extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private short f19696i;

    /* renamed from: j, reason: collision with root package name */
    private int f19697j;

    /* renamed from: k, reason: collision with root package name */
    private String f19698k;

    /* renamed from: l, reason: collision with root package name */
    private String[] f19699l;

    /* renamed from: m, reason: collision with root package name */
    private String f19700m;

    /* renamed from: n, reason: collision with root package name */
    private String f19701n;

    /* renamed from: o, reason: collision with root package name */
    private String f19702o;

    /* renamed from: p, reason: collision with root package name */
    private String f19703p;

    /* renamed from: q, reason: collision with root package name */
    private String[] f19704q;

    /* renamed from: r, reason: collision with root package name */
    private h2.p[] f19705r;

    /* renamed from: s, reason: collision with root package name */
    private b0 f19706s;

    /* renamed from: t, reason: collision with root package name */
    private h2.p f19707t;

    /* renamed from: u, reason: collision with root package name */
    private SdtSDTPalabraClave f19708u;

    public probtienepalabrasporcoma(int i10) {
        super(i10, new u0(probtienepalabrasporcoma.class), "");
    }

    private void k(String str, String str2, String[] strArr, h2.p[] pVarArr) {
        this.f19700m = str;
        this.f19701n = str2;
        this.f19702o = strArr[0];
        this.f19704q = strArr;
        this.f19705r = pVarArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        h2.p[] pVarArr = {new h2.p(SdtSDTPalabraClave.class, "SDTPalabraClave", "LaComerApp_PerfHorario", this.f28598a)};
        String k10 = hVar.k("FormatoSeleccionado");
        String k11 = hVar.k("Palabras");
        strArr[0] = hVar.k("Busqueda");
        j(k10, k11, strArr, pVarArr);
        hVar.b("Busqueda", d0.trim(strArr[0]));
        b2.e f10 = b2.a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                SdtSDTPalabraClave sdtSDTPalabraClave = (SdtSDTPalabraClave) pVarArr[0].elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTPalabraClave", null, f10);
                sdtSDTPalabraClave.sdttoentity(b10);
                f10.l(b10);
            }
        }
        hVar.b("SDTPalabrasClave", f10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19704q[0] = this.f19702o;
        this.f19705r[0] = this.f19707t;
        h();
        g();
    }

    public void j(String str, String str2, String[] strArr, h2.p[] pVarArr) {
        k(str, str2, strArr, pVarArr);
    }

    public void l() {
        this.f19707t = new h2.p(SdtSDTPalabraClave.class, "SDTPalabraClave", "LaComerApp_PerfHorario", this.f28598a);
        this.f19698k = "";
        this.f19699l = new String[1];
        this.f19706s = new b0(String.class, "internal", "");
        this.f19703p = "";
        this.f19708u = new SdtSDTPalabraClave(this.f28598a, this.f28599b);
    }

    protected void m() {
        SdtSDTPalabraClave sdtSDTPalabraClave;
        p0 j10;
        String g10;
        String str;
        this.f19707t.clear();
        this.f19696i = (short) 0;
        String str2 = this.f19701n;
        this.f19698k = str2;
        this.f19699l[0] = str2;
        new utf8tochar(this.f28598a, this.f28599b).j(this.f19699l);
        String str3 = this.f19699l[0];
        this.f19701n = this.f19698k;
        this.f19706s = new b0(String.class, "internal", "", h0.Split(this.f19701n, ","));
        this.f19697j = 1;
        while (this.f19697j <= this.f19706s.size()) {
            String str4 = (String) this.f19706s.elementAt(this.f19697j - 1);
            this.f19703p = str4;
            this.f19703p = d0.trim(str4);
            this.f19696i = (short) (this.f19696i + 1);
            if (d0.strcmp("", this.f19702o) == 0) {
                this.f19702o = this.f19703p;
            }
            SdtSDTPalabraClave sdtSDTPalabraClave2 = new SdtSDTPalabraClave(this.f28598a, this.f28599b);
            this.f19708u = sdtSDTPalabraClave2;
            sdtSDTPalabraClave2.setgxTv_SdtSDTPalabraClave_Num(this.f19696i);
            this.f19708u.setgxTv_SdtSDTPalabraClave_Palabraclave(this.f19703p);
            if (d0.strcmp(this.f19702o, this.f19703p) != 0) {
                sdtSDTPalabraClave = this.f19708u;
                j10 = this.f28599b.j();
                g10 = this.f28599b.j().g();
                str = "fb5e287a-e5f1-4ece-a5d7-df96639c603f";
            } else if (d0.strcmp(this.f19700m, "LC") == 0) {
                sdtSDTPalabraClave = this.f19708u;
                j10 = this.f28599b.j();
                g10 = this.f28599b.j().g();
                str = "d8d47e80-591d-4297-9cc5-409400f2ae75";
            } else if (d0.strcmp(this.f19700m, "F") == 0) {
                sdtSDTPalabraClave = this.f19708u;
                j10 = this.f28599b.j();
                g10 = this.f28599b.j().g();
                str = "b50d1e83-81ae-4455-b26d-72ec1e12e288";
            } else if (d0.strcmp(this.f19700m, "CM") == 0) {
                sdtSDTPalabraClave = this.f19708u;
                j10 = this.f28599b.j();
                g10 = this.f28599b.j().g();
                str = "029b2686-86ec-402d-820c-8e19a913e536";
            } else {
                this.f19707t.l(this.f19708u, 0);
                this.f19697j++;
            }
            sdtSDTPalabraClave.setgxTv_SdtSDTPalabraClave_Img_borrar(j10.c(str, "", g10));
            this.f19708u.setgxTv_SdtSDTPalabraClave_Img_borrar_gxi(h2.r.d(this.f28599b.j().c(str, "", this.f28599b.j().g()), this.f28599b.j()));
            this.f19707t.l(this.f19708u, 0);
            this.f19697j++;
        }
        i();
    }

    public probtienepalabrasporcoma(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
