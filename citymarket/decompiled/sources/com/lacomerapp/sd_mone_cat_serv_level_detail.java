package com.lacomerapp;

import h2.b0;
import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class sd_mone_cat_serv_level_detail extends y implements b2.g {
    private String A;
    private String B;
    private String C;
    private String D;
    private String E;
    private SdtSD_Mone_Cat_Serv_Level_DetailSdt[] F;
    private b2.b G;
    private b0 H;
    private h2.p I;
    private h2.p J;
    private h2.p[] K;
    private SdtSD_Mone_Cat_Serv_Level_DetailSdt L;

    /* renamed from: i, reason: collision with root package name */
    private int f20068i;

    /* renamed from: j, reason: collision with root package name */
    private int f20069j;

    /* renamed from: k, reason: collision with root package name */
    private int f20070k;

    /* renamed from: l, reason: collision with root package name */
    private BigDecimal f20071l;

    /* renamed from: m, reason: collision with root package name */
    private String f20072m;

    /* renamed from: n, reason: collision with root package name */
    private String f20073n;

    /* renamed from: o, reason: collision with root package name */
    private String f20074o;

    /* renamed from: p, reason: collision with root package name */
    private String f20075p;

    /* renamed from: q, reason: collision with root package name */
    private String f20076q;

    /* renamed from: r, reason: collision with root package name */
    private String f20077r;

    /* renamed from: s, reason: collision with root package name */
    private String f20078s;

    /* renamed from: t, reason: collision with root package name */
    private String f20079t;

    /* renamed from: u, reason: collision with root package name */
    private String f20080u;

    /* renamed from: v, reason: collision with root package name */
    private String f20081v;

    /* renamed from: w, reason: collision with root package name */
    private String f20082w;

    /* renamed from: x, reason: collision with root package name */
    private String f20083x;

    /* renamed from: y, reason: collision with root package name */
    private String f20084y;

    /* renamed from: z, reason: collision with root package name */
    private String f20085z;

    public sd_mone_cat_serv_level_detail(int i10) {
        super(i10, new u0(sd_mone_cat_serv_level_detail.class), "");
    }

    private void k(String str, String str2, String str3, String str4, int i10, SdtSD_Mone_Cat_Serv_Level_DetailSdt[] sdtSD_Mone_Cat_Serv_Level_DetailSdtArr) {
        this.f20075p = str;
        this.f20076q = str2;
        this.f20077r = str3;
        this.f20078s = str4;
        this.f20068i = i10;
        this.F = sdtSD_Mone_Cat_Serv_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSD_Mone_Cat_Serv_Level_DetailSdt[] sdtSD_Mone_Cat_Serv_Level_DetailSdtArr = {new SdtSD_Mone_Cat_Serv_Level_DetailSdt()};
        j(hVar.k("CuentaMonedero"), hVar.k("CuentaEmail"), hVar.k("FormatoSeleccionado"), hVar.k("claseAtt"), (int) d0.lval(hVar.k("gxid")), sdtSD_Mone_Cat_Serv_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SD_Mone_Cat_Serv_Level_Detail", null);
        SdtSD_Mone_Cat_Serv_Level_DetailSdt sdtSD_Mone_Cat_Serv_Level_DetailSdt = sdtSD_Mone_Cat_Serv_Level_DetailSdtArr[0];
        if (sdtSD_Mone_Cat_Serv_Level_DetailSdt != null) {
            sdtSD_Mone_Cat_Serv_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.F[0] = this.L;
        h();
        g();
    }

    public void j(String str, String str2, String str3, String str4, int i10, SdtSD_Mone_Cat_Serv_Level_DetailSdt[] sdtSD_Mone_Cat_Serv_Level_DetailSdtArr) {
        k(str, str2, str3, str4, i10, sdtSD_Mone_Cat_Serv_Level_DetailSdtArr);
    }

    public void l() {
        this.L = new SdtSD_Mone_Cat_Serv_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f20072m = "";
        this.G = b2.a.f5233a.k();
        this.f20079t = "";
        this.J = new h2.p(SdtSDTBiller_Cat_SDTBiller_CatItem.class, "SDTBiller_CatItem", "LaComerApp_PerfHorario", this.f28598a);
        this.K = new h2.p[1];
        this.f20080u = "";
        this.H = new b0(String.class, "internal", "");
        this.I = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f20081v = "";
        this.C = "";
        this.f20082w = "";
        this.f20071l = h2.k.f28513a;
        this.f20083x = "";
        this.D = "";
        this.f20084y = "";
        this.f20085z = "";
        this.E = "";
        this.A = "";
        this.B = "";
        this.f20073n = "";
        this.f20074o = "SD_Mone_Cat_Serv";
        this.f20073n = d0.time();
        this.f20074o = "SD_Mone_Cat_Serv";
        this.f20073n = d0.time();
    }

    protected void m() {
        String str = "gxid_" + d0.str(this.f20068i, 8, 0);
        this.f20072m = str;
        if (d0.strcmp(this.G.b(str), "") == 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f20079t);
            sb2.append(d0.strcmp(this.f20079t, "") == 0 ? "" : ", ");
            sb2.append("[\"Busqueda\",\"Visible\",\"False\"]");
            this.f20079t = sb2.toString();
            this.K[0] = this.J;
            new obtienecategoriasbiller(this.f28598a, this.f28599b).j(this.f20077r, this.K);
            this.J = this.K[0];
            this.G.setObject(this.f20072m + "gxvar_Sdtbiller_cat", this.J);
            this.G.c(this.f20072m, "true");
        } else {
            this.J = (h2.p) this.G.getObject(this.f20072m + "gxvar_Sdtbiller_cat");
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(this.f20079t);
        sb3.append(d0.strcmp(this.f20079t, "") == 0 ? "" : ", ");
        sb3.append("[\"Ctlbiller_cat_nombre\",\"Class\",\"");
        sb3.append(d0.encodeJSON(this.f20078s));
        sb3.append("\"]");
        this.f20079t = sb3.toString();
        this.f20069j = 1;
        while (this.f20069j <= this.J.size()) {
            h2.p pVar = this.J;
            pVar.D((SdtSDTBiller_Cat_SDTBiller_CatItem) pVar.elementAt(this.f20069j - 1));
            StringBuilder sb4 = new StringBuilder();
            sb4.append(this.f20080u);
            sb4.append(d0.strcmp(this.f20080u, "") == 0 ? "" : ", ");
            sb4.append("[\"Ctlbiller_cat_nombre\",\"Class\",\"");
            sb4.append(d0.encodeJSON(this.f20078s));
            sb4.append("\"]");
            this.f20080u = sb4.toString();
            String str2 = "[" + this.f20080u + "]";
            this.f20080u = str2;
            this.H.l(str2, 0);
            this.f20080u = "";
            this.f20069j++;
        }
        this.L.setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Gxprops_sdtbiller_cat(this.H.Z(false));
        this.H.clear();
        this.L.setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Sdtbiller_cat(this.J);
        this.L.setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Sdtsugerenciabusqueda(this.I);
        this.L.setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Totalarticulos(this.f20070k);
        this.L.setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Sucursalnombre(this.f20081v);
        this.L.setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Flechaseleccion(this.C);
        this.L.setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Flechaseleccion_gxi(this.f20082w);
        this.L.setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Importetotal(this.f20071l);
        this.L.setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Titulo(this.f20083x);
        this.L.setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Img_tarjetav(this.D);
        this.L.setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Img_tarjetav_gxi(this.f20084y);
        this.L.setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Campobusqueda(this.f20085z);
        this.L.setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Alwayson(this.E);
        this.L.setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Alwayson_gxi(this.A);
        this.L.setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Menuseccion(this.B);
        this.L.setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Formatoseleccionado(this.f20077r);
        this.L.setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Time(this.f20073n);
        this.L.setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Pgmname(this.f20074o);
        this.L.setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Cuentamonedero(this.f20075p);
        this.L.setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Gxdynprop("[ " + this.f20079t + " ]");
        this.f20079t = "";
        i();
    }
}
