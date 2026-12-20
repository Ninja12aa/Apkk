package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class sd_mone_pago_serv_level_detail extends y implements b2.g {
    private String A;
    private String B;
    private String C;
    private String D;
    private String E;
    private String F;
    private SdtSD_Mone_Pago_Serv_Level_DetailSdt[] G;
    private b2.b H;
    private h2.p I;
    private SdtSD_Mone_Pago_Serv_Level_DetailSdt J;

    /* renamed from: i, reason: collision with root package name */
    private int f20144i;

    /* renamed from: j, reason: collision with root package name */
    private int f20145j;

    /* renamed from: k, reason: collision with root package name */
    private int f20146k;

    /* renamed from: l, reason: collision with root package name */
    private BigDecimal f20147l;

    /* renamed from: m, reason: collision with root package name */
    private BigDecimal f20148m;

    /* renamed from: n, reason: collision with root package name */
    private String f20149n;

    /* renamed from: o, reason: collision with root package name */
    private String f20150o;

    /* renamed from: p, reason: collision with root package name */
    private String f20151p;

    /* renamed from: q, reason: collision with root package name */
    private String f20152q;

    /* renamed from: r, reason: collision with root package name */
    private String f20153r;

    /* renamed from: s, reason: collision with root package name */
    private String f20154s;

    /* renamed from: t, reason: collision with root package name */
    private String f20155t;

    /* renamed from: u, reason: collision with root package name */
    private String f20156u;

    /* renamed from: v, reason: collision with root package name */
    private String f20157v;

    /* renamed from: w, reason: collision with root package name */
    private String f20158w;

    /* renamed from: x, reason: collision with root package name */
    private String f20159x;

    /* renamed from: y, reason: collision with root package name */
    private String f20160y;

    /* renamed from: z, reason: collision with root package name */
    private String f20161z;

    public sd_mone_pago_serv_level_detail(int i10) {
        super(i10, new u0(sd_mone_pago_serv_level_detail.class), "");
    }

    private void k(String str, int i10, String str2, int i11, SdtSD_Mone_Pago_Serv_Level_DetailSdt[] sdtSD_Mone_Pago_Serv_Level_DetailSdtArr) {
        this.f20153r = str;
        this.f20144i = i10;
        this.f20154s = str2;
        this.f20145j = i11;
        this.G = sdtSD_Mone_Pago_Serv_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSD_Mone_Pago_Serv_Level_DetailSdt[] sdtSD_Mone_Pago_Serv_Level_DetailSdtArr = {new SdtSD_Mone_Pago_Serv_Level_DetailSdt()};
        j(hVar.k("CuentaMonedero"), (int) d0.lval(hVar.k("biller_Cat_id")), hVar.k("biller_Cat_nombre"), (int) d0.lval(hVar.k("gxid")), sdtSD_Mone_Pago_Serv_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SD_Mone_Pago_Serv_Level_Detail", null);
        SdtSD_Mone_Pago_Serv_Level_DetailSdt sdtSD_Mone_Pago_Serv_Level_DetailSdt = sdtSD_Mone_Pago_Serv_Level_DetailSdtArr[0];
        if (sdtSD_Mone_Pago_Serv_Level_DetailSdt != null) {
            sdtSD_Mone_Pago_Serv_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.G[0] = this.J;
        h();
        g();
    }

    public void j(String str, int i10, String str2, int i11, SdtSD_Mone_Pago_Serv_Level_DetailSdt[] sdtSD_Mone_Pago_Serv_Level_DetailSdtArr) {
        k(str, i10, str2, i11, sdtSD_Mone_Pago_Serv_Level_DetailSdtArr);
    }

    public void l() {
        this.J = new SdtSD_Mone_Pago_Serv_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f20149n = "";
        this.H = b2.a.f5233a.k();
        this.f20155t = "";
        this.I = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f20156u = "";
        this.E = "";
        this.f20157v = "";
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f20147l = bigDecimal;
        this.f20158w = "";
        this.F = "";
        this.f20159x = "";
        this.f20160y = "";
        this.f20161z = "";
        this.f20150o = "";
        this.A = "";
        this.f20148m = bigDecimal;
        this.B = "";
        this.C = "";
        this.D = "";
        this.f20151p = "";
        this.f20152q = "SD_Mone_Pago_Serv";
        this.f20151p = d0.time();
        this.f20152q = "SD_Mone_Pago_Serv";
        this.f20151p = d0.time();
    }

    protected void m() {
        String str = "gxid_" + d0.str(this.f20145j, 8, 0);
        this.f20149n = str;
        if (d0.strcmp(this.H.b(str), "") == 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f20155t);
            sb2.append(d0.strcmp(this.f20155t, "") == 0 ? "" : ", ");
            sb2.append("[\"Busqueda\",\"Visible\",\"False\"]");
            this.f20155t = sb2.toString();
            this.H.c(this.f20149n, "true");
        }
        this.J.setgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Sdtsugerenciabusqueda(this.I);
        this.J.setgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Totalarticulos(this.f20146k);
        this.J.setgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Sucursalnombre(this.f20156u);
        this.J.setgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Flechaseleccion(this.E);
        this.J.setgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Flechaseleccion_gxi(this.f20157v);
        this.J.setgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Importetotal(this.f20147l);
        this.J.setgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Titulo(this.f20158w);
        this.J.setgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Img_tarjetav(this.F);
        this.J.setgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Img_tarjetav_gxi(this.f20159x);
        this.J.setgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Numcuenta(this.f20160y);
        this.J.setgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Barcode(this.f20161z);
        this.J.setgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Phone(this.f20150o);
        this.J.setgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Nombrecuenta(this.A);
        this.J.setgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Monto(this.f20148m);
        this.J.setgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Campobusqueda(this.B);
        this.J.setgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Menuseccion(this.C);
        this.J.setgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Formatoseleccionado(this.D);
        this.J.setgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Time(this.f20151p);
        this.J.setgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Pgmname(this.f20152q);
        this.J.setgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Gxdynprop("[ " + this.f20155t + " ]");
        this.f20155t = "";
        i();
    }
}
