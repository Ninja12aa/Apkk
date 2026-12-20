package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class sd_suscripcionplus_level_detail extends y implements b2.g {
    private h2.p A;
    private Sdtsd_SuscripcionPlus_Level_DetailSdt B;

    /* renamed from: i, reason: collision with root package name */
    private int f20349i;

    /* renamed from: j, reason: collision with root package name */
    private int f20350j;

    /* renamed from: k, reason: collision with root package name */
    private int f20351k;

    /* renamed from: l, reason: collision with root package name */
    private BigDecimal f20352l;

    /* renamed from: m, reason: collision with root package name */
    private String f20353m;

    /* renamed from: n, reason: collision with root package name */
    private String f20354n;

    /* renamed from: o, reason: collision with root package name */
    private String f20355o;

    /* renamed from: p, reason: collision with root package name */
    private String f20356p;

    /* renamed from: q, reason: collision with root package name */
    private String f20357q;

    /* renamed from: r, reason: collision with root package name */
    private String f20358r;

    /* renamed from: s, reason: collision with root package name */
    private String f20359s;

    /* renamed from: t, reason: collision with root package name */
    private String f20360t;

    /* renamed from: u, reason: collision with root package name */
    private String f20361u;

    /* renamed from: v, reason: collision with root package name */
    private String f20362v;

    /* renamed from: w, reason: collision with root package name */
    private String f20363w;

    /* renamed from: x, reason: collision with root package name */
    private String f20364x;

    /* renamed from: y, reason: collision with root package name */
    private String f20365y;

    /* renamed from: z, reason: collision with root package name */
    private Sdtsd_SuscripcionPlus_Level_DetailSdt[] f20366z;

    public sd_suscripcionplus_level_detail(int i10) {
        super(i10, new u0(sd_suscripcionplus_level_detail.class), "");
    }

    private void k(int i10, Sdtsd_SuscripcionPlus_Level_DetailSdt[] sdtsd_SuscripcionPlus_Level_DetailSdtArr) {
        this.f20349i = i10;
        this.f20366z = sdtsd_SuscripcionPlus_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        Sdtsd_SuscripcionPlus_Level_DetailSdt[] sdtsd_SuscripcionPlus_Level_DetailSdtArr = {new Sdtsd_SuscripcionPlus_Level_DetailSdt()};
        j((int) d0.lval(hVar.k("gxid")), sdtsd_SuscripcionPlus_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "sd_SuscripcionPlus_Level_Detail", null);
        Sdtsd_SuscripcionPlus_Level_DetailSdt sdtsd_SuscripcionPlus_Level_DetailSdt = sdtsd_SuscripcionPlus_Level_DetailSdtArr[0];
        if (sdtsd_SuscripcionPlus_Level_DetailSdt != null) {
            sdtsd_SuscripcionPlus_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f20366z[0] = this.B;
        h();
        g();
    }

    public void j(int i10, Sdtsd_SuscripcionPlus_Level_DetailSdt[] sdtsd_SuscripcionPlus_Level_DetailSdtArr) {
        k(i10, sdtsd_SuscripcionPlus_Level_DetailSdtArr);
    }

    public void l() {
        this.B = new Sdtsd_SuscripcionPlus_Level_DetailSdt(this.f28598a, this.f28599b);
        this.A = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f20354n = "";
        this.f20363w = "";
        this.f20355o = "";
        this.f20352l = h2.k.f28513a;
        this.f20356p = "";
        this.f20364x = "";
        this.f20357q = "";
        this.f20358r = "";
        this.f20359s = "";
        this.f20365y = "";
        this.f20360t = "";
        this.f20361u = "";
        this.f20362v = "";
        this.f20353m = "sd_SuscripcionPlus";
    }

    protected void m() {
        this.B.setgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Sdtsugerenciabusqueda(this.A);
        this.B.setgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Totalarticulos(this.f20350j);
        this.B.setgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Sucursalnombre(this.f20354n);
        this.B.setgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Flechaseleccion(this.f20363w);
        this.B.setgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Flechaseleccion_gxi(this.f20355o);
        this.B.setgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Importetotal(this.f20352l);
        this.B.setgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Titulo(this.f20356p);
        this.B.setgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Img_logoplus(this.f20364x);
        this.B.setgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Img_logoplus_gxi(this.f20357q);
        this.B.setgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Descripcionmensaje(this.f20358r);
        this.B.setgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Campobusqueda(this.f20359s);
        this.B.setgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Imgcerrar(this.f20365y);
        this.B.setgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Imgcerrar_gxi(this.f20360t);
        this.B.setgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Timercarrito(this.f20351k);
        this.B.setgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Menuseccion(this.f20361u);
        this.B.setgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Formatoseleccionado(this.f20362v);
        this.B.setgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Pgmname(this.f20353m);
        i();
    }
}
