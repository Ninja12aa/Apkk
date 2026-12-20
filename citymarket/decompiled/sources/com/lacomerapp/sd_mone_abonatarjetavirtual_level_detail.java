package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class sd_mone_abonatarjetavirtual_level_detail extends y implements b2.g {
    private String A;
    private String B;
    private String C;
    private String D;
    private String E;
    private String F;
    private SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt[] G;
    private h2.p H;
    private SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt I;

    /* renamed from: i, reason: collision with root package name */
    private short f19972i;

    /* renamed from: j, reason: collision with root package name */
    private short f19973j;

    /* renamed from: k, reason: collision with root package name */
    private int f19974k;

    /* renamed from: l, reason: collision with root package name */
    private int f19975l;

    /* renamed from: m, reason: collision with root package name */
    private int f19976m;

    /* renamed from: n, reason: collision with root package name */
    private BigDecimal f19977n;

    /* renamed from: o, reason: collision with root package name */
    private String f19978o;

    /* renamed from: p, reason: collision with root package name */
    private String f19979p;

    /* renamed from: q, reason: collision with root package name */
    private String f19980q;

    /* renamed from: r, reason: collision with root package name */
    private String f19981r;

    /* renamed from: s, reason: collision with root package name */
    private String f19982s;

    /* renamed from: t, reason: collision with root package name */
    private String f19983t;

    /* renamed from: u, reason: collision with root package name */
    private String f19984u;

    /* renamed from: v, reason: collision with root package name */
    private String f19985v;

    /* renamed from: w, reason: collision with root package name */
    private String f19986w;

    /* renamed from: x, reason: collision with root package name */
    private String f19987x;

    /* renamed from: y, reason: collision with root package name */
    private String f19988y;

    /* renamed from: z, reason: collision with root package name */
    private String f19989z;

    public sd_mone_abonatarjetavirtual_level_detail(int i10) {
        super(i10, new u0(sd_mone_abonatarjetavirtual_level_detail.class), "");
    }

    private void k(String str, String str2, int i10, SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt[] sdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdtArr) {
        this.f19981r = str;
        this.f19982s = str2;
        this.f19974k = i10;
        this.G = sdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt[] sdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdtArr = {new SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt()};
        j(hVar.k("CuentaMonedero"), hVar.k("CuentaEmail"), (int) d0.lval(hVar.k("gxid")), sdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SD_Mone_AbonaTarjetaVirtual_Level_Detail", null);
        SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt sdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt = sdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdtArr[0];
        if (sdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt != null) {
            sdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.G[0] = this.I;
        h();
        g();
    }

    public void j(String str, String str2, int i10, SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt[] sdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdtArr) {
        k(str, str2, i10, sdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdtArr);
    }

    public void l() {
        this.I = new SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt(this.f28598a, this.f28599b);
        this.H = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f19983t = "";
        this.E = "";
        this.f19984u = "";
        this.f19977n = h2.k.f28513a;
        this.f19985v = "";
        this.f19986w = "";
        this.f19987x = "";
        this.f19988y = "";
        this.f19980q = "";
        this.f19989z = "";
        this.F = "";
        this.A = "";
        this.B = "";
        this.C = "";
        this.D = "";
        this.f19978o = "";
        this.f19979p = "SD_Mone_AbonaTarjetaVirtual";
        this.f19978o = d0.time();
        this.f19979p = "SD_Mone_AbonaTarjetaVirtual";
        this.f19978o = d0.time();
    }

    protected void m() {
        this.I.setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Sdtsugerenciabusqueda(this.H);
        this.I.setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Totalarticulos(this.f19975l);
        this.I.setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Sucursalnombre(this.f19983t);
        this.I.setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Flechaseleccion(this.E);
        this.I.setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Flechaseleccion_gxi(this.f19984u);
        this.I.setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Importetotal(this.f19977n);
        this.I.setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Titulo(this.f19985v);
        this.I.setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Saldo(this.f19986w);
        this.I.setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Timbres(this.f19987x);
        this.I.setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Puntos(this.f19988y);
        this.I.setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Timer2(this.f19972i);
        this.I.setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Timer1(this.f19973j);
        this.I.setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Imghtml(this.f19980q);
        this.I.setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Campobusqueda(this.f19989z);
        this.I.setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Logo(this.F);
        this.I.setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Logo_gxi(this.A);
        this.I.setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Monederocodigo(this.B);
        this.I.setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Timercarrito(this.f19976m);
        this.I.setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Menuseccion(this.C);
        this.I.setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Formatoseleccionado(this.D);
        this.I.setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Time(this.f19978o);
        this.I.setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Pgmname(this.f19979p);
        this.I.setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Cuentamonedero(this.f19981r);
        i();
    }
}
