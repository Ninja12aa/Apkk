package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class sdbonitarjvirtual_level_detail extends y implements b2.g {
    private SdtSDBoniTarjVirtual_Level_DetailSdt[] A;
    private b2.b B;
    private h2.p C;
    private SdtSDBoniTarjVirtual_Level_DetailSdt D;

    /* renamed from: i, reason: collision with root package name */
    private int f20638i;

    /* renamed from: j, reason: collision with root package name */
    private int f20639j;

    /* renamed from: k, reason: collision with root package name */
    private int f20640k;

    /* renamed from: l, reason: collision with root package name */
    private BigDecimal f20641l;

    /* renamed from: m, reason: collision with root package name */
    private String f20642m;

    /* renamed from: n, reason: collision with root package name */
    private String f20643n;

    /* renamed from: o, reason: collision with root package name */
    private String f20644o;

    /* renamed from: p, reason: collision with root package name */
    private String f20645p;

    /* renamed from: q, reason: collision with root package name */
    private String f20646q;

    /* renamed from: r, reason: collision with root package name */
    private String f20647r;

    /* renamed from: s, reason: collision with root package name */
    private String f20648s;

    /* renamed from: t, reason: collision with root package name */
    private String f20649t;

    /* renamed from: u, reason: collision with root package name */
    private String f20650u;

    /* renamed from: v, reason: collision with root package name */
    private String f20651v;

    /* renamed from: w, reason: collision with root package name */
    private String f20652w;

    /* renamed from: x, reason: collision with root package name */
    private String f20653x;

    /* renamed from: y, reason: collision with root package name */
    private String f20654y;

    /* renamed from: z, reason: collision with root package name */
    private String f20655z;

    public sdbonitarjvirtual_level_detail(int i10) {
        super(i10, new u0(sdbonitarjvirtual_level_detail.class), "");
    }

    private void k(String str, String str2, int i10, SdtSDBoniTarjVirtual_Level_DetailSdt[] sdtSDBoniTarjVirtual_Level_DetailSdtArr) {
        this.f20646q = str;
        this.f20647r = str2;
        this.f20638i = i10;
        this.A = sdtSDBoniTarjVirtual_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDBoniTarjVirtual_Level_DetailSdt[] sdtSDBoniTarjVirtual_Level_DetailSdtArr = {new SdtSDBoniTarjVirtual_Level_DetailSdt()};
        j(hVar.k("FormatoSel"), hVar.k("MenuSeccionSel"), (int) d0.lval(hVar.k("gxid")), sdtSDBoniTarjVirtual_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDBoniTarjVirtual_Level_Detail", null);
        SdtSDBoniTarjVirtual_Level_DetailSdt sdtSDBoniTarjVirtual_Level_DetailSdt = sdtSDBoniTarjVirtual_Level_DetailSdtArr[0];
        if (sdtSDBoniTarjVirtual_Level_DetailSdt != null) {
            sdtSDBoniTarjVirtual_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.A[0] = this.D;
        h();
        g();
    }

    public void j(String str, String str2, int i10, SdtSDBoniTarjVirtual_Level_DetailSdt[] sdtSDBoniTarjVirtual_Level_DetailSdtArr) {
        k(str, str2, i10, sdtSDBoniTarjVirtual_Level_DetailSdtArr);
    }

    public void l() {
        this.D = new SdtSDBoniTarjVirtual_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f20642m = "";
        this.B = b2.a.f5233a.k();
        this.f20648s = "";
        this.f20649t = "";
        this.f20650u = "";
        this.C = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f20651v = "";
        this.f20655z = "";
        this.f20652w = "";
        this.f20641l = h2.k.f28513a;
        this.f20653x = "";
        this.f20645p = "";
        this.f20654y = "";
        this.f20643n = "";
        this.f20644o = "SDBoniTarjVirtual";
        this.f20643n = d0.time();
        this.f20644o = "SDBoniTarjVirtual";
        this.f20643n = d0.time();
    }

    protected void m() {
        String str = "gxid_" + d0.str(this.f20638i, 8, 0);
        this.f20642m = str;
        if (d0.strcmp(this.B.b(str), "") == 0) {
            this.f20648s = this.f20646q;
            this.f20649t = this.f20647r;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f20650u);
            sb2.append(d0.strcmp(this.f20650u, "") == 0 ? "" : ", ");
            sb2.append("[\"Busqueda\",\"Visible\",\"False\"]");
            this.f20650u = sb2.toString();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(this.f20650u);
            sb3.append(d0.strcmp(this.f20650u, "") == 0 ? "" : ", ");
            sb3.append("[\"Applicationbar\",\"Visible\",\"False\"]");
            this.f20650u = sb3.toString();
            this.B.c(this.f20642m + "gxvar_Menuseccion", this.f20649t);
            this.B.c(this.f20642m + "gxvar_Formatoseleccionado", this.f20648s);
            this.B.c(this.f20642m, "true");
        } else {
            this.f20648s = this.B.b(this.f20642m + "gxvar_Formatoseleccionado");
            this.f20649t = this.B.b(this.f20642m + "gxvar_Menuseccion");
        }
        this.D.setgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Sdtsugerenciabusqueda(this.C);
        this.D.setgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Totalarticulos(this.f20639j);
        this.D.setgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Sucursalnombre(this.f20651v);
        this.D.setgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Flechaseleccion(this.f20655z);
        this.D.setgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Flechaseleccion_gxi(this.f20652w);
        this.D.setgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Importetotal(this.f20641l);
        this.D.setgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Titulo(this.f20653x);
        this.D.setgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Imghtml(this.f20645p);
        this.D.setgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Campobusqueda(this.f20654y);
        this.D.setgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Timercarrito(this.f20640k);
        this.D.setgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Menuseccion(this.f20649t);
        this.D.setgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Formatoseleccionado(this.f20648s);
        this.D.setgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Time(this.f20643n);
        this.D.setgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Pgmname(this.f20644o);
        this.D.setgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Gxdynprop("[ " + this.f20650u + " ]");
        this.f20650u = "";
        i();
    }
}
