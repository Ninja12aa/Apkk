package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class sdchat_level_detail extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private int f20656i;

    /* renamed from: j, reason: collision with root package name */
    private int f20657j;

    /* renamed from: k, reason: collision with root package name */
    private BigDecimal f20658k;

    /* renamed from: l, reason: collision with root package name */
    private String f20659l;

    /* renamed from: m, reason: collision with root package name */
    private String f20660m;

    /* renamed from: n, reason: collision with root package name */
    private String f20661n;

    /* renamed from: o, reason: collision with root package name */
    private String f20662o;

    /* renamed from: p, reason: collision with root package name */
    private String f20663p;

    /* renamed from: q, reason: collision with root package name */
    private String f20664q;

    /* renamed from: r, reason: collision with root package name */
    private String f20665r;

    /* renamed from: s, reason: collision with root package name */
    private String f20666s;

    /* renamed from: t, reason: collision with root package name */
    private SdtSDChat_Level_DetailSdt[] f20667t;

    /* renamed from: u, reason: collision with root package name */
    private h2.p f20668u;

    /* renamed from: v, reason: collision with root package name */
    private SdtSDChat_Level_DetailSdt f20669v;

    public sdchat_level_detail(int i10) {
        super(i10, new u0(sdchat_level_detail.class), "");
    }

    private void k(int i10, SdtSDChat_Level_DetailSdt[] sdtSDChat_Level_DetailSdtArr) {
        this.f20656i = i10;
        this.f20667t = sdtSDChat_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDChat_Level_DetailSdt[] sdtSDChat_Level_DetailSdtArr = {new SdtSDChat_Level_DetailSdt()};
        j((int) d0.lval(hVar.k("gxid")), sdtSDChat_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDChat_Level_Detail", null);
        SdtSDChat_Level_DetailSdt sdtSDChat_Level_DetailSdt = sdtSDChat_Level_DetailSdtArr[0];
        if (sdtSDChat_Level_DetailSdt != null) {
            sdtSDChat_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f20667t[0] = this.f20669v;
        h();
        g();
    }

    public void j(int i10, SdtSDChat_Level_DetailSdt[] sdtSDChat_Level_DetailSdtArr) {
        k(i10, sdtSDChat_Level_DetailSdtArr);
    }

    public void l() {
        this.f20669v = new SdtSDChat_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f20668u = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f20661n = "";
        this.f20666s = "";
        this.f20662o = "";
        this.f20658k = h2.k.f28513a;
        this.f20663p = "";
        this.f20664q = "";
        this.f20665r = "";
        this.f20659l = "";
        this.f20660m = "SDChat";
        this.f20659l = d0.time();
        this.f20660m = "SDChat";
        this.f20659l = d0.time();
    }

    protected void m() {
        this.f20669v.setgxTv_SdtSDChat_Level_DetailSdt_Sdtsugerenciabusqueda(this.f20668u);
        this.f20669v.setgxTv_SdtSDChat_Level_DetailSdt_Totalarticulos(this.f20657j);
        this.f20669v.setgxTv_SdtSDChat_Level_DetailSdt_Sucursalnombre(this.f20661n);
        this.f20669v.setgxTv_SdtSDChat_Level_DetailSdt_Flechaseleccion(this.f20666s);
        this.f20669v.setgxTv_SdtSDChat_Level_DetailSdt_Flechaseleccion_gxi(this.f20662o);
        this.f20669v.setgxTv_SdtSDChat_Level_DetailSdt_Importetotal(this.f20658k);
        this.f20669v.setgxTv_SdtSDChat_Level_DetailSdt_Titulo(this.f20663p);
        this.f20669v.setgxTv_SdtSDChat_Level_DetailSdt_Pagina(this.f20664q);
        this.f20669v.setgxTv_SdtSDChat_Level_DetailSdt_Campobusqueda(this.f20665r);
        this.f20669v.setgxTv_SdtSDChat_Level_DetailSdt_Time(this.f20659l);
        this.f20669v.setgxTv_SdtSDChat_Level_DetailSdt_Pgmname(this.f20660m);
        i();
    }
}
