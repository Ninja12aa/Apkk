package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class sd_mone_list_serv_level_detail extends y implements b2.g {
    private String A;
    private SdtSD_Mone_List_Serv_Level_DetailSdt[] B;
    private b2.b C;
    private h2.p D;
    private h2.p E;
    private h2.p[] F;
    private SdtSD_Mone_List_Serv_Level_DetailSdt G;

    /* renamed from: i, reason: collision with root package name */
    private int f20108i;

    /* renamed from: j, reason: collision with root package name */
    private int f20109j;

    /* renamed from: k, reason: collision with root package name */
    private int f20110k;

    /* renamed from: l, reason: collision with root package name */
    private BigDecimal f20111l;

    /* renamed from: m, reason: collision with root package name */
    private String f20112m;

    /* renamed from: n, reason: collision with root package name */
    private String f20113n;

    /* renamed from: o, reason: collision with root package name */
    private String f20114o;

    /* renamed from: p, reason: collision with root package name */
    private String f20115p;

    /* renamed from: q, reason: collision with root package name */
    private String f20116q;

    /* renamed from: r, reason: collision with root package name */
    private String f20117r;

    /* renamed from: s, reason: collision with root package name */
    private String f20118s;

    /* renamed from: t, reason: collision with root package name */
    private String f20119t;

    /* renamed from: u, reason: collision with root package name */
    private String f20120u;

    /* renamed from: v, reason: collision with root package name */
    private String f20121v;

    /* renamed from: w, reason: collision with root package name */
    private String f20122w;

    /* renamed from: x, reason: collision with root package name */
    private String f20123x;

    /* renamed from: y, reason: collision with root package name */
    private String f20124y;

    /* renamed from: z, reason: collision with root package name */
    private String f20125z;

    public sd_mone_list_serv_level_detail(int i10) {
        super(i10, new u0(sd_mone_list_serv_level_detail.class), "");
    }

    private void k(String str, int i10, String str2, String str3, int i11, SdtSD_Mone_List_Serv_Level_DetailSdt[] sdtSD_Mone_List_Serv_Level_DetailSdtArr) {
        this.f20115p = str;
        this.f20108i = i10;
        this.f20116q = str2;
        this.f20117r = str3;
        this.f20109j = i11;
        this.B = sdtSD_Mone_List_Serv_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSD_Mone_List_Serv_Level_DetailSdt[] sdtSD_Mone_List_Serv_Level_DetailSdtArr = {new SdtSD_Mone_List_Serv_Level_DetailSdt()};
        j(hVar.k("CuentaMonedero"), (int) d0.lval(hVar.k("biller_Cat_id")), hVar.k("biller_Cat_nombre"), hVar.k("FormatoSeleccionado"), (int) d0.lval(hVar.k("gxid")), sdtSD_Mone_List_Serv_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SD_Mone_List_Serv_Level_Detail", null);
        SdtSD_Mone_List_Serv_Level_DetailSdt sdtSD_Mone_List_Serv_Level_DetailSdt = sdtSD_Mone_List_Serv_Level_DetailSdtArr[0];
        if (sdtSD_Mone_List_Serv_Level_DetailSdt != null) {
            sdtSD_Mone_List_Serv_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.B[0] = this.G;
        h();
        g();
    }

    public void j(String str, int i10, String str2, String str3, int i11, SdtSD_Mone_List_Serv_Level_DetailSdt[] sdtSD_Mone_List_Serv_Level_DetailSdtArr) {
        k(str, i10, str2, str3, i11, sdtSD_Mone_List_Serv_Level_DetailSdtArr);
    }

    public void l() {
        this.G = new SdtSD_Mone_List_Serv_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f20112m = "";
        this.C = b2.a.f5233a.k();
        this.f20118s = "";
        this.E = new h2.p(SdtSDTBiller_Cat_SDTBiller_CatItem.class, "SDTBiller_CatItem", "LaComerApp_PerfHorario", this.f28598a);
        this.F = new h2.p[1];
        this.D = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f20119t = "";
        this.f20125z = "";
        this.f20120u = "";
        this.f20111l = h2.k.f28513a;
        this.f20121v = "";
        this.A = "";
        this.f20122w = "";
        this.f20123x = "";
        this.f20124y = "";
        this.f20113n = "";
        this.f20114o = "SD_Mone_List_Serv";
        this.f20113n = d0.time();
        this.f20114o = "SD_Mone_List_Serv";
        this.f20113n = d0.time();
    }

    protected void m() {
        String str = "gxid_" + d0.str(this.f20109j, 8, 0);
        this.f20112m = str;
        if (d0.strcmp(this.C.b(str), "") == 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f20118s);
            sb2.append(d0.strcmp(this.f20118s, "") == 0 ? "" : ", ");
            sb2.append("[\"Busqueda\",\"Visible\",\"False\"]");
            this.f20118s = sb2.toString();
            this.F[0] = this.E;
            new obtienelistabiller(this.f28598a, this.f28599b).j(this.f20117r, this.F);
            this.E = this.F[0];
            this.C.setObject(this.f20112m + "gxvar_Sdtbiller_cat", this.E);
            this.C.c(this.f20112m, "true");
        } else {
            this.E = (h2.p) this.C.getObject(this.f20112m + "gxvar_Sdtbiller_cat");
        }
        this.G.setgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Sdtbiller_cat(this.E);
        this.G.setgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Sdtsugerenciabusqueda(this.D);
        this.G.setgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Totalarticulos(this.f20110k);
        this.G.setgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Sucursalnombre(this.f20119t);
        this.G.setgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Flechaseleccion(this.f20125z);
        this.G.setgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Flechaseleccion_gxi(this.f20120u);
        this.G.setgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Importetotal(this.f20111l);
        this.G.setgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Titulo(this.f20121v);
        this.G.setgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Img_tarjetav(this.A);
        this.G.setgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Img_tarjetav_gxi(this.f20122w);
        this.G.setgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Campobusqueda(this.f20123x);
        this.G.setgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Menuseccion(this.f20124y);
        this.G.setgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Formatoseleccionado(this.f20117r);
        this.G.setgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Time(this.f20113n);
        this.G.setgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Pgmname(this.f20114o);
        this.G.setgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Cuentamonedero(this.f20115p);
        this.G.setgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Gxdynprop("[ " + this.f20118s + " ]");
        this.f20118s = "";
        i();
    }
}
