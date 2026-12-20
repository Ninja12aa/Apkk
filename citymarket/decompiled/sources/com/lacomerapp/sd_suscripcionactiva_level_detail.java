package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class sd_suscripcionactiva_level_detail extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private int f20331i;

    /* renamed from: j, reason: collision with root package name */
    private int f20332j;

    /* renamed from: k, reason: collision with root package name */
    private int f20333k;

    /* renamed from: l, reason: collision with root package name */
    private BigDecimal f20334l;

    /* renamed from: m, reason: collision with root package name */
    private String f20335m;

    /* renamed from: n, reason: collision with root package name */
    private String f20336n;

    /* renamed from: o, reason: collision with root package name */
    private String f20337o;

    /* renamed from: p, reason: collision with root package name */
    private String f20338p;

    /* renamed from: q, reason: collision with root package name */
    private String f20339q;

    /* renamed from: r, reason: collision with root package name */
    private String f20340r;

    /* renamed from: s, reason: collision with root package name */
    private String f20341s;

    /* renamed from: t, reason: collision with root package name */
    private String f20342t;

    /* renamed from: u, reason: collision with root package name */
    private String f20343u;

    /* renamed from: v, reason: collision with root package name */
    private String f20344v;

    /* renamed from: w, reason: collision with root package name */
    private Sdtsd_SuscripcionActiva_Level_DetailSdt[] f20345w;

    /* renamed from: x, reason: collision with root package name */
    private h2.p f20346x;

    /* renamed from: y, reason: collision with root package name */
    private Sdtsdt_Suscripcion f20347y;

    /* renamed from: z, reason: collision with root package name */
    private Sdtsd_SuscripcionActiva_Level_DetailSdt f20348z;

    public sd_suscripcionactiva_level_detail(int i10) {
        super(i10, new u0(sd_suscripcionactiva_level_detail.class), "");
    }

    private void k(String str, int i10, Sdtsd_SuscripcionActiva_Level_DetailSdt[] sdtsd_SuscripcionActiva_Level_DetailSdtArr) {
        this.f20336n = str;
        this.f20331i = i10;
        this.f20345w = sdtsd_SuscripcionActiva_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        Sdtsd_SuscripcionActiva_Level_DetailSdt[] sdtsd_SuscripcionActiva_Level_DetailSdtArr = {new Sdtsd_SuscripcionActiva_Level_DetailSdt()};
        j(hVar.k("SuscripcionClienteJSON"), (int) d0.lval(hVar.k("gxid")), sdtsd_SuscripcionActiva_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "sd_SuscripcionActiva_Level_Detail", null);
        Sdtsd_SuscripcionActiva_Level_DetailSdt sdtsd_SuscripcionActiva_Level_DetailSdt = sdtsd_SuscripcionActiva_Level_DetailSdtArr[0];
        if (sdtsd_SuscripcionActiva_Level_DetailSdt != null) {
            sdtsd_SuscripcionActiva_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f20345w[0] = this.f20348z;
        h();
        g();
    }

    public void j(String str, int i10, Sdtsd_SuscripcionActiva_Level_DetailSdt[] sdtsd_SuscripcionActiva_Level_DetailSdtArr) {
        k(str, i10, sdtsd_SuscripcionActiva_Level_DetailSdtArr);
    }

    public void l() {
        this.f20348z = new Sdtsd_SuscripcionActiva_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f20346x = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f20337o = "";
        this.f20344v = "";
        this.f20338p = "";
        this.f20334l = h2.k.f28513a;
        this.f20339q = "";
        this.f20347y = new Sdtsdt_Suscripcion(this.f28598a, this.f28599b);
        this.f20340r = "";
        this.f20341s = "";
        this.f20342t = "";
        this.f20343u = "";
        this.f20335m = "sd_SuscripcionActiva";
    }

    protected void m() {
        this.f20348z.setgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Sdtsugerenciabusqueda(this.f20346x);
        this.f20348z.setgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Totalarticulos(this.f20332j);
        this.f20348z.setgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Sucursalnombre(this.f20337o);
        this.f20348z.setgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Flechaseleccion(this.f20344v);
        this.f20348z.setgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Flechaseleccion_gxi(this.f20338p);
        this.f20348z.setgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Importetotal(this.f20334l);
        this.f20348z.setgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Titulo(this.f20339q);
        this.f20348z.setgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Sdt_suscripcion(this.f20347y);
        this.f20348z.setgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Descripcionmensaje(this.f20340r);
        this.f20348z.setgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Campobusqueda(this.f20341s);
        this.f20348z.setgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Timercarrito(this.f20333k);
        this.f20348z.setgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Formatoseleccionado(this.f20342t);
        this.f20348z.setgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Menuseccion(this.f20343u);
        this.f20348z.setgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Pgmname(this.f20335m);
        i();
    }
}
