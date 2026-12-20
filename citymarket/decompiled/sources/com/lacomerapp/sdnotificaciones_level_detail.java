package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class sdnotificaciones_level_detail extends y implements b2.g {
    private String A;
    private String B;
    private String C;
    private String D;
    private String E;
    private String F;
    private String G;
    private String H;
    private String I;
    private String J;
    private String K;
    private SdtSDNotificaciones_Level_DetailSdt[] L;
    private b2.b M;
    private h2.p N;
    private h2.p O;
    private SdtSDNotificaciones_Level_DetailSdt P;

    /* renamed from: i, reason: collision with root package name */
    private int f21255i;

    /* renamed from: j, reason: collision with root package name */
    private int f21256j;

    /* renamed from: k, reason: collision with root package name */
    private int f21257k;

    /* renamed from: l, reason: collision with root package name */
    private BigDecimal f21258l;

    /* renamed from: m, reason: collision with root package name */
    private String f21259m;

    /* renamed from: n, reason: collision with root package name */
    private String f21260n;

    /* renamed from: o, reason: collision with root package name */
    private String f21261o;

    /* renamed from: p, reason: collision with root package name */
    private String f21262p;

    /* renamed from: q, reason: collision with root package name */
    private String f21263q;

    /* renamed from: r, reason: collision with root package name */
    private String f21264r;

    /* renamed from: s, reason: collision with root package name */
    private String f21265s;

    /* renamed from: t, reason: collision with root package name */
    private String f21266t;

    /* renamed from: u, reason: collision with root package name */
    private String f21267u;

    /* renamed from: v, reason: collision with root package name */
    private String f21268v;

    /* renamed from: w, reason: collision with root package name */
    private String f21269w;

    /* renamed from: x, reason: collision with root package name */
    private String f21270x;

    /* renamed from: y, reason: collision with root package name */
    private String f21271y;

    /* renamed from: z, reason: collision with root package name */
    private String f21272z;

    public sdnotificaciones_level_detail(int i10) {
        super(i10, new u0(sdnotificaciones_level_detail.class), "");
    }

    private void k(int i10, SdtSDNotificaciones_Level_DetailSdt[] sdtSDNotificaciones_Level_DetailSdtArr) {
        this.f21255i = i10;
        this.L = sdtSDNotificaciones_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDNotificaciones_Level_DetailSdt[] sdtSDNotificaciones_Level_DetailSdtArr = {new SdtSDNotificaciones_Level_DetailSdt()};
        j((int) d0.lval(hVar.k("gxid")), sdtSDNotificaciones_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDNotificaciones_Level_Detail", null);
        SdtSDNotificaciones_Level_DetailSdt sdtSDNotificaciones_Level_DetailSdt = sdtSDNotificaciones_Level_DetailSdtArr[0];
        if (sdtSDNotificaciones_Level_DetailSdt != null) {
            sdtSDNotificaciones_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.L[0] = this.P;
        h();
        g();
    }

    public void j(int i10, SdtSDNotificaciones_Level_DetailSdt[] sdtSDNotificaciones_Level_DetailSdtArr) {
        k(i10, sdtSDNotificaciones_Level_DetailSdtArr);
    }

    public void l() {
        this.P = new SdtSDNotificaciones_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f21259m = "";
        this.M = b2.a.f5233a.k();
        this.f21262p = "";
        this.N = new h2.p(SdtJsonNotificaciones_Notificacion.class, "Notificacion", "LaComerApp_PerfHorario", this.f28598a);
        this.O = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f21263q = "";
        this.D = "";
        this.f21264r = "";
        this.f21258l = h2.k.f28513a;
        this.f21265s = "";
        this.E = "";
        this.f21266t = "";
        this.F = "";
        this.f21267u = "";
        this.G = "";
        this.f21268v = "";
        this.H = "";
        this.f21269w = "";
        this.I = "";
        this.f21270x = "";
        this.J = "";
        this.f21271y = "";
        this.f21272z = "";
        this.K = "";
        this.A = "";
        this.B = "";
        this.C = "";
        this.f21260n = "";
        this.f21261o = "SDNotificaciones";
        this.f21260n = d0.time();
        this.f21261o = "SDNotificaciones";
        this.f21260n = d0.time();
    }

    protected void m() {
        String str = "gxid_" + d0.str(this.f21255i, 8, 0);
        this.f21259m = str;
        if (d0.strcmp(this.M.b(str), "") == 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f21262p);
            sb2.append(d0.strcmp(this.f21262p, "") == 0 ? "" : ", ");
            sb2.append("[\"Busqueda\",\"Visible\",\"False\"]");
            this.f21262p = sb2.toString();
            this.M.c(this.f21259m, "true");
        }
        this.P.setgxTv_SdtSDNotificaciones_Level_DetailSdt_Jsonnotificaciones(this.N);
        this.P.setgxTv_SdtSDNotificaciones_Level_DetailSdt_Sdtsugerenciabusqueda(this.O);
        this.P.setgxTv_SdtSDNotificaciones_Level_DetailSdt_Totalarticulos(this.f21256j);
        this.P.setgxTv_SdtSDNotificaciones_Level_DetailSdt_Sucursalnombre(this.f21263q);
        this.P.setgxTv_SdtSDNotificaciones_Level_DetailSdt_Flechaseleccion(this.D);
        this.P.setgxTv_SdtSDNotificaciones_Level_DetailSdt_Flechaseleccion_gxi(this.f21264r);
        this.P.setgxTv_SdtSDNotificaciones_Level_DetailSdt_Importetotal(this.f21258l);
        this.P.setgxTv_SdtSDNotificaciones_Level_DetailSdt_Titulo(this.f21265s);
        this.P.setgxTv_SdtSDNotificaciones_Level_DetailSdt_Botonsi(this.E);
        this.P.setgxTv_SdtSDNotificaciones_Level_DetailSdt_Botonsi_gxi(this.f21266t);
        this.P.setgxTv_SdtSDNotificaciones_Level_DetailSdt_Botonno(this.F);
        this.P.setgxTv_SdtSDNotificaciones_Level_DetailSdt_Botonno_gxi(this.f21267u);
        this.P.setgxTv_SdtSDNotificaciones_Level_DetailSdt_Botonsi1(this.G);
        this.P.setgxTv_SdtSDNotificaciones_Level_DetailSdt_Botonsi1_gxi(this.f21268v);
        this.P.setgxTv_SdtSDNotificaciones_Level_DetailSdt_Botonno1(this.H);
        this.P.setgxTv_SdtSDNotificaciones_Level_DetailSdt_Botonno1_gxi(this.f21269w);
        this.P.setgxTv_SdtSDNotificaciones_Level_DetailSdt_Botonsi2(this.I);
        this.P.setgxTv_SdtSDNotificaciones_Level_DetailSdt_Botonsi2_gxi(this.f21270x);
        this.P.setgxTv_SdtSDNotificaciones_Level_DetailSdt_Botonno2(this.J);
        this.P.setgxTv_SdtSDNotificaciones_Level_DetailSdt_Botonno2_gxi(this.f21271y);
        this.P.setgxTv_SdtSDNotificaciones_Level_DetailSdt_Campobusqueda(this.f21272z);
        this.P.setgxTv_SdtSDNotificaciones_Level_DetailSdt_Alwayson(this.K);
        this.P.setgxTv_SdtSDNotificaciones_Level_DetailSdt_Alwayson_gxi(this.A);
        this.P.setgxTv_SdtSDNotificaciones_Level_DetailSdt_Timercarrito(this.f21257k);
        this.P.setgxTv_SdtSDNotificaciones_Level_DetailSdt_Menuseccion(this.B);
        this.P.setgxTv_SdtSDNotificaciones_Level_DetailSdt_Formatoseleccionado(this.C);
        this.P.setgxTv_SdtSDNotificaciones_Level_DetailSdt_Time(this.f21260n);
        this.P.setgxTv_SdtSDNotificaciones_Level_DetailSdt_Pgmname(this.f21261o);
        this.P.setgxTv_SdtSDNotificaciones_Level_DetailSdt_Gxdynprop("[ " + this.f21262p + " ]");
        this.f21262p = "";
        i();
    }
}
