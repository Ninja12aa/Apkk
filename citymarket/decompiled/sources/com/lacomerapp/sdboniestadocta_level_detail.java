package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;
import java.util.Date;

/* loaded from: classes3.dex */
public final class sdboniestadocta_level_detail extends y implements b2.g {
    private String A;
    private String B;
    private String C;
    private String D;
    private String E;
    private SdtSDBoniEstadoCta_Level_DetailSdt[] F;
    private b2.b G;
    private h2.p H;
    private SdtSdtConsultaCtaBoni I;
    private SdtSDBoniEstadoCta_Level_DetailSdt J;

    /* renamed from: i, reason: collision with root package name */
    private int f20566i;

    /* renamed from: j, reason: collision with root package name */
    private int f20567j;

    /* renamed from: k, reason: collision with root package name */
    private int f20568k;

    /* renamed from: l, reason: collision with root package name */
    private BigDecimal f20569l;

    /* renamed from: m, reason: collision with root package name */
    private String f20570m;

    /* renamed from: n, reason: collision with root package name */
    private String f20571n;

    /* renamed from: o, reason: collision with root package name */
    private String f20572o;

    /* renamed from: p, reason: collision with root package name */
    private Date f20573p;

    /* renamed from: q, reason: collision with root package name */
    private Date f20574q;

    /* renamed from: r, reason: collision with root package name */
    private Date f20575r;

    /* renamed from: s, reason: collision with root package name */
    private String f20576s;

    /* renamed from: t, reason: collision with root package name */
    private String f20577t;

    /* renamed from: u, reason: collision with root package name */
    private String f20578u;

    /* renamed from: v, reason: collision with root package name */
    private String f20579v;

    /* renamed from: w, reason: collision with root package name */
    private String f20580w;

    /* renamed from: x, reason: collision with root package name */
    private String f20581x;

    /* renamed from: y, reason: collision with root package name */
    private String f20582y;

    /* renamed from: z, reason: collision with root package name */
    private String f20583z;

    public sdboniestadocta_level_detail(int i10) {
        super(i10, new u0(sdboniestadocta_level_detail.class), "");
    }

    private void k(String str, String str2, int i10, SdtSDBoniEstadoCta_Level_DetailSdt[] sdtSDBoniEstadoCta_Level_DetailSdtArr) {
        this.f20576s = str;
        this.f20577t = str2;
        this.f20566i = i10;
        this.F = sdtSDBoniEstadoCta_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDBoniEstadoCta_Level_DetailSdt[] sdtSDBoniEstadoCta_Level_DetailSdtArr = {new SdtSDBoniEstadoCta_Level_DetailSdt()};
        j(hVar.k("FormatoSel"), hVar.k("MenuSeccionSel"), (int) d0.lval(hVar.k("gxid")), sdtSDBoniEstadoCta_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDBoniEstadoCta_Level_Detail", null);
        SdtSDBoniEstadoCta_Level_DetailSdt sdtSDBoniEstadoCta_Level_DetailSdt = sdtSDBoniEstadoCta_Level_DetailSdtArr[0];
        if (sdtSDBoniEstadoCta_Level_DetailSdt != null) {
            sdtSDBoniEstadoCta_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.F[0] = this.J;
        h();
        g();
    }

    public void j(String str, String str2, int i10, SdtSDBoniEstadoCta_Level_DetailSdt[] sdtSDBoniEstadoCta_Level_DetailSdtArr) {
        k(str, str2, i10, sdtSDBoniEstadoCta_Level_DetailSdtArr);
    }

    public void l() {
        this.J = new SdtSDBoniEstadoCta_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f20570m = "";
        this.G = b2.a.f5233a.k();
        this.f20578u = "";
        this.f20579v = "";
        this.f20580w = "";
        this.I = new SdtSdtConsultaCtaBoni(this.f28598a, this.f28599b);
        this.H = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f20581x = "";
        this.E = "";
        this.f20582y = "";
        this.f20569l = h2.k.f28513a;
        this.f20583z = "";
        this.f20573p = d0.nullDate();
        this.f20574q = d0.nullDate();
        this.A = "";
        this.B = "";
        this.f20575r = d0.nullDate();
        this.C = "";
        this.D = "";
        this.f20571n = "";
        this.f20572o = "SDBoniEstadoCta";
        this.f20571n = d0.time();
        this.f20572o = "SDBoniEstadoCta";
        this.f20571n = d0.time();
    }

    protected void m() {
        String str = "gxid_" + d0.str(this.f20566i, 8, 0);
        this.f20570m = str;
        if (d0.strcmp(this.G.b(str), "") == 0) {
            this.f20578u = this.f20576s;
            this.f20579v = this.f20577t;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f20580w);
            sb2.append(d0.strcmp(this.f20580w, "") == 0 ? "" : ", ");
            sb2.append("[\"Busqueda\",\"Visible\",\"False\"]");
            this.f20580w = sb2.toString();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(this.f20580w);
            sb3.append(d0.strcmp(this.f20580w, "") == 0 ? "" : ", ");
            sb3.append("[\"Applicationbar\",\"Visible\",\"False\"]");
            this.f20580w = sb3.toString();
            this.f20579v = this.f20577t;
            this.G.c(this.f20570m + "gxvar_Menuseccion", this.f20579v);
            this.G.c(this.f20570m + "gxvar_Formatoseleccionado", this.f20578u);
            this.G.c(this.f20570m, "true");
        } else {
            this.f20578u = this.G.b(this.f20570m + "gxvar_Formatoseleccionado");
            this.f20579v = this.G.b(this.f20570m + "gxvar_Menuseccion");
        }
        this.J.setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Sdtconsultactaboni(this.I);
        this.J.setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Sdtsugerenciabusqueda(this.H);
        this.J.setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Totalarticulos(this.f20567j);
        this.J.setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Sucursalnombre(this.f20581x);
        this.J.setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Flechaseleccion(this.E);
        this.J.setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Flechaseleccion_gxi(this.f20582y);
        this.J.setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Importetotal(this.f20569l);
        this.J.setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Titulo(this.f20583z);
        this.J.setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_F1date(this.f20573p);
        this.J.setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_F2date(this.f20574q);
        this.J.setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Numtarjeta(this.A);
        this.J.setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Campobusqueda(this.B);
        this.J.setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Date(this.f20575r);
        this.J.setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Timercarrito(this.f20568k);
        this.J.setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Empleado(this.C);
        this.J.setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Nombre(this.D);
        this.J.setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Menuseccion(this.f20579v);
        this.J.setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Formatoseleccionado(this.f20578u);
        this.J.setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Time(this.f20571n);
        this.J.setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Pgmname(this.f20572o);
        this.J.setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Gxdynprop("[ " + this.f20580w + " ]");
        this.f20580w = "";
        i();
    }
}
