package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;
import java.util.Date;

/* loaded from: classes3.dex */
public final class sd_mone_alta_fisico_level_detail extends y implements b2.g {
    private String A;
    private String B;
    private String C;
    private String D;
    private String E;
    private String F;
    private String G;
    private SdtSD_Mone_Alta_Fisico_Level_DetailSdt[] H;
    private h2.p I;
    private SdtSD_Mone_Alta_Fisico_Level_DetailSdt J;

    /* renamed from: i, reason: collision with root package name */
    private int f19990i;

    /* renamed from: j, reason: collision with root package name */
    private int f19991j;

    /* renamed from: k, reason: collision with root package name */
    private BigDecimal f19992k;

    /* renamed from: l, reason: collision with root package name */
    private String f19993l;

    /* renamed from: m, reason: collision with root package name */
    private Date f19994m;

    /* renamed from: n, reason: collision with root package name */
    private String f19995n;

    /* renamed from: o, reason: collision with root package name */
    private String f19996o;

    /* renamed from: p, reason: collision with root package name */
    private String f19997p;

    /* renamed from: q, reason: collision with root package name */
    private String f19998q;

    /* renamed from: r, reason: collision with root package name */
    private String f19999r;

    /* renamed from: s, reason: collision with root package name */
    private String f20000s;

    /* renamed from: t, reason: collision with root package name */
    private String f20001t;

    /* renamed from: u, reason: collision with root package name */
    private String f20002u;

    /* renamed from: v, reason: collision with root package name */
    private String f20003v;

    /* renamed from: w, reason: collision with root package name */
    private String f20004w;

    /* renamed from: x, reason: collision with root package name */
    private String f20005x;

    /* renamed from: y, reason: collision with root package name */
    private String f20006y;

    /* renamed from: z, reason: collision with root package name */
    private String f20007z;

    public sd_mone_alta_fisico_level_detail(int i10) {
        super(i10, new u0(sd_mone_alta_fisico_level_detail.class), "");
    }

    private void k(int i10, SdtSD_Mone_Alta_Fisico_Level_DetailSdt[] sdtSD_Mone_Alta_Fisico_Level_DetailSdtArr) {
        this.f19990i = i10;
        this.H = sdtSD_Mone_Alta_Fisico_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSD_Mone_Alta_Fisico_Level_DetailSdt[] sdtSD_Mone_Alta_Fisico_Level_DetailSdtArr = {new SdtSD_Mone_Alta_Fisico_Level_DetailSdt()};
        j((int) d0.lval(hVar.k("gxid")), sdtSD_Mone_Alta_Fisico_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SD_Mone_Alta_Fisico_Level_Detail", null);
        SdtSD_Mone_Alta_Fisico_Level_DetailSdt sdtSD_Mone_Alta_Fisico_Level_DetailSdt = sdtSD_Mone_Alta_Fisico_Level_DetailSdtArr[0];
        if (sdtSD_Mone_Alta_Fisico_Level_DetailSdt != null) {
            sdtSD_Mone_Alta_Fisico_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.H[0] = this.J;
        h();
        g();
    }

    public void j(int i10, SdtSD_Mone_Alta_Fisico_Level_DetailSdt[] sdtSD_Mone_Alta_Fisico_Level_DetailSdtArr) {
        k(i10, sdtSD_Mone_Alta_Fisico_Level_DetailSdtArr);
    }

    public void l() {
        this.J = new SdtSD_Mone_Alta_Fisico_Level_DetailSdt(this.f28598a, this.f28599b);
        this.I = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f19995n = "";
        this.C = "";
        this.f19996o = "";
        this.f19992k = h2.k.f28513a;
        this.f19997p = "";
        this.D = "";
        this.f19998q = "";
        this.f19999r = "";
        this.f20000s = "";
        this.f19994m = d0.nullDate();
        this.f20001t = "";
        this.f20002u = "";
        this.E = "";
        this.f20003v = "";
        this.F = "";
        this.f20004w = "";
        this.f20005x = "";
        this.f20006y = "";
        this.G = "";
        this.f20007z = "";
        this.A = "";
        this.B = "";
        this.f19993l = "SD_Mone_Alta_Fisico";
    }

    protected void m() {
        this.J.setgxTv_SdtSD_Mone_Alta_Fisico_Level_DetailSdt_Sdtsugerenciabusqueda(this.I);
        this.J.setgxTv_SdtSD_Mone_Alta_Fisico_Level_DetailSdt_Totalarticulos(this.f19991j);
        this.J.setgxTv_SdtSD_Mone_Alta_Fisico_Level_DetailSdt_Sucursalnombre(this.f19995n);
        this.J.setgxTv_SdtSD_Mone_Alta_Fisico_Level_DetailSdt_Flechaseleccion(this.C);
        this.J.setgxTv_SdtSD_Mone_Alta_Fisico_Level_DetailSdt_Flechaseleccion_gxi(this.f19996o);
        this.J.setgxTv_SdtSD_Mone_Alta_Fisico_Level_DetailSdt_Importetotal(this.f19992k);
        this.J.setgxTv_SdtSD_Mone_Alta_Fisico_Level_DetailSdt_Titulo(this.f19997p);
        this.J.setgxTv_SdtSD_Mone_Alta_Fisico_Level_DetailSdt_Img_monedero(this.D);
        this.J.setgxTv_SdtSD_Mone_Alta_Fisico_Level_DetailSdt_Img_monedero_gxi(this.f19998q);
        this.J.setgxTv_SdtSD_Mone_Alta_Fisico_Level_DetailSdt_P_numero(this.f19999r);
        this.J.setgxTv_SdtSD_Mone_Alta_Fisico_Level_DetailSdt_Fechanacimiento(this.f20000s);
        this.J.setgxTv_SdtSD_Mone_Alta_Fisico_Level_DetailSdt_Date(this.f19994m);
        this.J.setgxTv_SdtSD_Mone_Alta_Fisico_Level_DetailSdt_P_correo(this.f20001t);
        this.J.setgxTv_SdtSD_Mone_Alta_Fisico_Level_DetailSdt_Campobusqueda(this.f20002u);
        this.J.setgxTv_SdtSD_Mone_Alta_Fisico_Level_DetailSdt_Monederoayuimage(this.E);
        this.J.setgxTv_SdtSD_Mone_Alta_Fisico_Level_DetailSdt_Monederoayuimage_gxi(this.f20003v);
        this.J.setgxTv_SdtSD_Mone_Alta_Fisico_Level_DetailSdt_Logo(this.F);
        this.J.setgxTv_SdtSD_Mone_Alta_Fisico_Level_DetailSdt_Logo_gxi(this.f20004w);
        this.J.setgxTv_SdtSD_Mone_Alta_Fisico_Level_DetailSdt_Monederocodigo(this.f20005x);
        this.J.setgxTv_SdtSD_Mone_Alta_Fisico_Level_DetailSdt_Descripcionmensaje(this.f20006y);
        this.J.setgxTv_SdtSD_Mone_Alta_Fisico_Level_DetailSdt_Alwayson(this.G);
        this.J.setgxTv_SdtSD_Mone_Alta_Fisico_Level_DetailSdt_Alwayson_gxi(this.f20007z);
        this.J.setgxTv_SdtSD_Mone_Alta_Fisico_Level_DetailSdt_Menuseccion(this.A);
        this.J.setgxTv_SdtSD_Mone_Alta_Fisico_Level_DetailSdt_Formatoseleccionado(this.B);
        this.J.setgxTv_SdtSD_Mone_Alta_Fisico_Level_DetailSdt_Pgmname(this.f19993l);
        i();
    }
}
