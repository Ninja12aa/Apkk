package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class sddashboardfooter_level_detail extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private int f20811i;

    /* renamed from: j, reason: collision with root package name */
    private String f20812j;

    /* renamed from: k, reason: collision with root package name */
    private String f20813k;

    /* renamed from: l, reason: collision with root package name */
    private String f20814l;

    /* renamed from: m, reason: collision with root package name */
    private String f20815m;

    /* renamed from: n, reason: collision with root package name */
    private String f20816n;

    /* renamed from: o, reason: collision with root package name */
    private String f20817o;

    /* renamed from: p, reason: collision with root package name */
    private String f20818p;

    /* renamed from: q, reason: collision with root package name */
    private String f20819q;

    /* renamed from: r, reason: collision with root package name */
    private String f20820r;

    /* renamed from: s, reason: collision with root package name */
    private String f20821s;

    /* renamed from: t, reason: collision with root package name */
    private String f20822t;

    /* renamed from: u, reason: collision with root package name */
    private SdtSDDashboardFooter_Level_DetailSdt[] f20823u;

    /* renamed from: v, reason: collision with root package name */
    private SdtSDDashboardFooter_Level_DetailSdt f20824v;

    public sddashboardfooter_level_detail(int i10) {
        super(i10, new u0(sddashboardfooter_level_detail.class), "");
    }

    private void k(int i10, SdtSDDashboardFooter_Level_DetailSdt[] sdtSDDashboardFooter_Level_DetailSdtArr) {
        this.f20811i = i10;
        this.f20823u = sdtSDDashboardFooter_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDDashboardFooter_Level_DetailSdt[] sdtSDDashboardFooter_Level_DetailSdtArr = {new SdtSDDashboardFooter_Level_DetailSdt()};
        j((int) d0.lval(hVar.k("gxid")), sdtSDDashboardFooter_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDDashboardFooter_Level_Detail", null);
        SdtSDDashboardFooter_Level_DetailSdt sdtSDDashboardFooter_Level_DetailSdt = sdtSDDashboardFooter_Level_DetailSdtArr[0];
        if (sdtSDDashboardFooter_Level_DetailSdt != null) {
            sdtSDDashboardFooter_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f20823u[0] = this.f20824v;
        h();
        g();
    }

    public void j(int i10, SdtSDDashboardFooter_Level_DetailSdt[] sdtSDDashboardFooter_Level_DetailSdtArr) {
        k(i10, sdtSDDashboardFooter_Level_DetailSdtArr);
    }

    public void l() {
        this.f20824v = new SdtSDDashboardFooter_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f20818p = "";
        this.f20813k = "";
        this.f20819q = "";
        this.f20814l = "";
        this.f20820r = "";
        this.f20815m = "";
        this.f20821s = "";
        this.f20816n = "";
        this.f20822t = "";
        this.f20817o = "";
        this.f20812j = "SDDashboardFooter";
    }

    protected void m() {
        this.f20824v.setgxTv_SdtSDDashboardFooter_Level_DetailSdt_Img_home(this.f20818p);
        this.f20824v.setgxTv_SdtSDDashboardFooter_Level_DetailSdt_Img_home_gxi(this.f20813k);
        this.f20824v.setgxTv_SdtSDDashboardFooter_Level_DetailSdt_Img_sucursal(this.f20819q);
        this.f20824v.setgxTv_SdtSDDashboardFooter_Level_DetailSdt_Img_sucursal_gxi(this.f20814l);
        this.f20824v.setgxTv_SdtSDDashboardFooter_Level_DetailSdt_Img_departamentos(this.f20820r);
        this.f20824v.setgxTv_SdtSDDashboardFooter_Level_DetailSdt_Img_departamentos_gxi(this.f20815m);
        this.f20824v.setgxTv_SdtSDDashboardFooter_Level_DetailSdt_Img_monedero(this.f20821s);
        this.f20824v.setgxTv_SdtSDDashboardFooter_Level_DetailSdt_Img_monedero_gxi(this.f20816n);
        this.f20824v.setgxTv_SdtSDDashboardFooter_Level_DetailSdt_Img_listas(this.f20822t);
        this.f20824v.setgxTv_SdtSDDashboardFooter_Level_DetailSdt_Img_listas_gxi(this.f20817o);
        this.f20824v.setgxTv_SdtSDDashboardFooter_Level_DetailSdt_Pgmname(this.f20812j);
        i();
    }
}
