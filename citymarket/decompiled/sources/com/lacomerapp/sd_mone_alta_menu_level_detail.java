package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class sd_mone_alta_menu_level_detail extends y implements b2.g {
    private String A;
    private String B;
    private SdtSD_Mone_Alta_Menu_Level_DetailSdt[] C;
    private h2.p D;
    private SdtSD_Mone_Alta_Menu_Level_DetailSdt E;

    /* renamed from: i, reason: collision with root package name */
    private int f20008i;

    /* renamed from: j, reason: collision with root package name */
    private int f20009j;

    /* renamed from: k, reason: collision with root package name */
    private long f20010k;

    /* renamed from: l, reason: collision with root package name */
    private BigDecimal f20011l;

    /* renamed from: m, reason: collision with root package name */
    private String f20012m;

    /* renamed from: n, reason: collision with root package name */
    private String f20013n;

    /* renamed from: o, reason: collision with root package name */
    private String f20014o;

    /* renamed from: p, reason: collision with root package name */
    private String f20015p;

    /* renamed from: q, reason: collision with root package name */
    private String f20016q;

    /* renamed from: r, reason: collision with root package name */
    private String f20017r;

    /* renamed from: s, reason: collision with root package name */
    private String f20018s;

    /* renamed from: t, reason: collision with root package name */
    private String f20019t;

    /* renamed from: u, reason: collision with root package name */
    private String f20020u;

    /* renamed from: v, reason: collision with root package name */
    private String f20021v;

    /* renamed from: w, reason: collision with root package name */
    private String f20022w;

    /* renamed from: x, reason: collision with root package name */
    private String f20023x;

    /* renamed from: y, reason: collision with root package name */
    private String f20024y;

    /* renamed from: z, reason: collision with root package name */
    private String f20025z;

    public sd_mone_alta_menu_level_detail(int i10) {
        super(i10, new u0(sd_mone_alta_menu_level_detail.class), "");
    }

    private void k(int i10, SdtSD_Mone_Alta_Menu_Level_DetailSdt[] sdtSD_Mone_Alta_Menu_Level_DetailSdtArr) {
        this.f20008i = i10;
        this.C = sdtSD_Mone_Alta_Menu_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSD_Mone_Alta_Menu_Level_DetailSdt[] sdtSD_Mone_Alta_Menu_Level_DetailSdtArr = {new SdtSD_Mone_Alta_Menu_Level_DetailSdt()};
        j((int) d0.lval(hVar.k("gxid")), sdtSD_Mone_Alta_Menu_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SD_Mone_Alta_Menu_Level_Detail", null);
        SdtSD_Mone_Alta_Menu_Level_DetailSdt sdtSD_Mone_Alta_Menu_Level_DetailSdt = sdtSD_Mone_Alta_Menu_Level_DetailSdtArr[0];
        if (sdtSD_Mone_Alta_Menu_Level_DetailSdt != null) {
            sdtSD_Mone_Alta_Menu_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.C[0] = this.E;
        h();
        g();
    }

    public void j(int i10, SdtSD_Mone_Alta_Menu_Level_DetailSdt[] sdtSD_Mone_Alta_Menu_Level_DetailSdtArr) {
        k(i10, sdtSD_Mone_Alta_Menu_Level_DetailSdtArr);
    }

    public void l() {
        this.E = new SdtSD_Mone_Alta_Menu_Level_DetailSdt(this.f28598a, this.f28599b);
        this.D = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f20013n = "";
        this.f20024y = "";
        this.f20014o = "";
        this.f20011l = h2.k.f28513a;
        this.f20015p = "";
        this.f20025z = "";
        this.f20016q = "";
        this.f20017r = "";
        this.f20018s = "";
        this.A = "";
        this.f20019t = "";
        this.f20020u = "";
        this.B = "";
        this.f20021v = "";
        this.f20022w = "";
        this.f20023x = "";
        this.f20012m = "SD_Mone_Alta_Menu";
    }

    protected void m() {
        this.E.setgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Sdtsugerenciabusqueda(this.D);
        this.E.setgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Totalarticulos(this.f20009j);
        this.E.setgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Sucursalnombre(this.f20013n);
        this.E.setgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Flechaseleccion(this.f20024y);
        this.E.setgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Flechaseleccion_gxi(this.f20014o);
        this.E.setgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Importetotal(this.f20011l);
        this.E.setgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Titulo(this.f20015p);
        this.E.setgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Img_monedero(this.f20025z);
        this.E.setgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Img_monedero_gxi(this.f20016q);
        this.E.setgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Campobusqueda(this.f20017r);
        this.E.setgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Descripcionmensaje(this.f20018s);
        this.E.setgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Logo(this.A);
        this.E.setgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Logo_gxi(this.f20019t);
        this.E.setgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Mensajedescripcion(this.f20020u);
        this.E.setgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Codigo(this.f20010k);
        this.E.setgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Alwayson(this.B);
        this.E.setgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Alwayson_gxi(this.f20021v);
        this.E.setgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Menuseccion(this.f20022w);
        this.E.setgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Formatoseleccionado(this.f20023x);
        this.E.setgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Pgmname(this.f20012m);
        i();
    }
}
