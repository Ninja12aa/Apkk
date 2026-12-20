package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class sdbonisaldo_level_detail extends y implements b2.g {
    private String A;
    private String B;
    private String C;
    private SdtSDBoniSaldo_Level_DetailSdt[] D;
    private b2.b E;
    private h2.p F;
    private SdtSDBoniSaldo_Level_DetailSdt G;

    /* renamed from: i, reason: collision with root package name */
    private int f20620i;

    /* renamed from: j, reason: collision with root package name */
    private int f20621j;

    /* renamed from: k, reason: collision with root package name */
    private int f20622k;

    /* renamed from: l, reason: collision with root package name */
    private BigDecimal f20623l;

    /* renamed from: m, reason: collision with root package name */
    private BigDecimal f20624m;

    /* renamed from: n, reason: collision with root package name */
    private BigDecimal f20625n;

    /* renamed from: o, reason: collision with root package name */
    private String f20626o;

    /* renamed from: p, reason: collision with root package name */
    private String f20627p;

    /* renamed from: q, reason: collision with root package name */
    private String f20628q;

    /* renamed from: r, reason: collision with root package name */
    private String f20629r;

    /* renamed from: s, reason: collision with root package name */
    private String f20630s;

    /* renamed from: t, reason: collision with root package name */
    private String f20631t;

    /* renamed from: u, reason: collision with root package name */
    private String f20632u;

    /* renamed from: v, reason: collision with root package name */
    private String f20633v;

    /* renamed from: w, reason: collision with root package name */
    private String f20634w;

    /* renamed from: x, reason: collision with root package name */
    private String f20635x;

    /* renamed from: y, reason: collision with root package name */
    private String f20636y;

    /* renamed from: z, reason: collision with root package name */
    private String f20637z;

    public sdbonisaldo_level_detail(int i10) {
        super(i10, new u0(sdbonisaldo_level_detail.class), "");
    }

    private void k(String str, String str2, int i10, SdtSDBoniSaldo_Level_DetailSdt[] sdtSDBoniSaldo_Level_DetailSdtArr) {
        this.f20629r = str;
        this.f20630s = str2;
        this.f20620i = i10;
        this.D = sdtSDBoniSaldo_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDBoniSaldo_Level_DetailSdt[] sdtSDBoniSaldo_Level_DetailSdtArr = {new SdtSDBoniSaldo_Level_DetailSdt()};
        j(hVar.k("FormatoSel"), hVar.k("MenuSeccionSel"), (int) d0.lval(hVar.k("gxid")), sdtSDBoniSaldo_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDBoniSaldo_Level_Detail", null);
        SdtSDBoniSaldo_Level_DetailSdt sdtSDBoniSaldo_Level_DetailSdt = sdtSDBoniSaldo_Level_DetailSdtArr[0];
        if (sdtSDBoniSaldo_Level_DetailSdt != null) {
            sdtSDBoniSaldo_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.D[0] = this.G;
        h();
        g();
    }

    public void j(String str, String str2, int i10, SdtSDBoniSaldo_Level_DetailSdt[] sdtSDBoniSaldo_Level_DetailSdtArr) {
        k(str, str2, i10, sdtSDBoniSaldo_Level_DetailSdtArr);
    }

    public void l() {
        this.G = new SdtSDBoniSaldo_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f20626o = "";
        this.E = b2.a.f5233a.k();
        this.f20631t = "";
        this.f20632u = "";
        this.f20633v = "";
        this.f20634w = "";
        this.F = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f20635x = "";
        this.C = "";
        this.f20636y = "";
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f20623l = bigDecimal;
        this.f20637z = "";
        this.A = "";
        this.f20624m = bigDecimal;
        this.f20625n = bigDecimal;
        this.B = "";
        this.f20627p = "";
        this.f20628q = "SDBoniSaldo";
        this.f20627p = d0.time();
        this.f20628q = "SDBoniSaldo";
        this.f20627p = d0.time();
    }

    protected void m() {
        String str = "gxid_" + d0.str(this.f20620i, 8, 0);
        this.f20626o = str;
        if (d0.strcmp(this.E.b(str), "") == 0) {
            this.f20631t = this.f20629r;
            this.f20632u = this.f20630s;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f20633v);
            sb2.append(d0.strcmp(this.f20633v, "") == 0 ? "" : ", ");
            sb2.append("[\"Busqueda\",\"Visible\",\"False\"]");
            this.f20633v = sb2.toString();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(this.f20633v);
            sb3.append(d0.strcmp(this.f20633v, "") == 0 ? "" : ", ");
            sb3.append("[\"Applicationbar\",\"Visible\",\"False\"]");
            this.f20633v = sb3.toString();
            this.f20632u = this.f20630s;
            this.f20634w = "";
            this.E.c(this.f20626o + "gxvar_Nombre", this.f20634w);
            this.E.c(this.f20626o + "gxvar_Menuseccion", this.f20632u);
            this.E.c(this.f20626o + "gxvar_Formatoseleccionado", this.f20631t);
            this.E.c(this.f20626o, "true");
        } else {
            this.f20631t = this.E.b(this.f20626o + "gxvar_Formatoseleccionado");
            this.f20632u = this.E.b(this.f20626o + "gxvar_Menuseccion");
            this.f20634w = this.E.b(this.f20626o + "gxvar_Nombre");
        }
        this.G.setgxTv_SdtSDBoniSaldo_Level_DetailSdt_Sdtsugerenciabusqueda(this.F);
        this.G.setgxTv_SdtSDBoniSaldo_Level_DetailSdt_Totalarticulos(this.f20621j);
        this.G.setgxTv_SdtSDBoniSaldo_Level_DetailSdt_Sucursalnombre(this.f20635x);
        this.G.setgxTv_SdtSDBoniSaldo_Level_DetailSdt_Flechaseleccion(this.C);
        this.G.setgxTv_SdtSDBoniSaldo_Level_DetailSdt_Flechaseleccion_gxi(this.f20636y);
        this.G.setgxTv_SdtSDBoniSaldo_Level_DetailSdt_Importetotal(this.f20623l);
        this.G.setgxTv_SdtSDBoniSaldo_Level_DetailSdt_Titulo(this.f20637z);
        this.G.setgxTv_SdtSDBoniSaldo_Level_DetailSdt_Nombre(this.f20634w);
        this.G.setgxTv_SdtSDBoniSaldo_Level_DetailSdt_Numtarjeta(this.A);
        this.G.setgxTv_SdtSDBoniSaldo_Level_DetailSdt_Importe(this.f20624m);
        this.G.setgxTv_SdtSDBoniSaldo_Level_DetailSdt_Saldo(this.f20625n);
        this.G.setgxTv_SdtSDBoniSaldo_Level_DetailSdt_Campobusqueda(this.B);
        this.G.setgxTv_SdtSDBoniSaldo_Level_DetailSdt_Timercarrito(this.f20622k);
        this.G.setgxTv_SdtSDBoniSaldo_Level_DetailSdt_Menuseccion(this.f20632u);
        this.G.setgxTv_SdtSDBoniSaldo_Level_DetailSdt_Formatoseleccionado(this.f20631t);
        this.G.setgxTv_SdtSDBoniSaldo_Level_DetailSdt_Time(this.f20627p);
        this.G.setgxTv_SdtSDBoniSaldo_Level_DetailSdt_Pgmname(this.f20628q);
        this.G.setgxTv_SdtSDBoniSaldo_Level_DetailSdt_Gxdynprop("[ " + this.f20633v + " ]");
        this.f20633v = "";
        i();
    }
}
