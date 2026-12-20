package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class popupcalificaapp_level_detail extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private int f19411i;

    /* renamed from: j, reason: collision with root package name */
    private String f19412j;

    /* renamed from: k, reason: collision with root package name */
    private String f19413k;

    /* renamed from: l, reason: collision with root package name */
    private String f19414l;

    /* renamed from: m, reason: collision with root package name */
    private String f19415m;

    /* renamed from: n, reason: collision with root package name */
    private String f19416n;

    /* renamed from: o, reason: collision with root package name */
    private SdtPopUpCalificaApp_Level_DetailSdt[] f19417o;

    /* renamed from: p, reason: collision with root package name */
    private b2.b f19418p;

    /* renamed from: q, reason: collision with root package name */
    private SdtPopUpCalificaApp_Level_DetailSdt f19419q;

    public popupcalificaapp_level_detail(int i10) {
        super(i10, new u0(popupcalificaapp_level_detail.class), "");
    }

    private void k(int i10, SdtPopUpCalificaApp_Level_DetailSdt[] sdtPopUpCalificaApp_Level_DetailSdtArr) {
        this.f19411i = i10;
        this.f19417o = sdtPopUpCalificaApp_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtPopUpCalificaApp_Level_DetailSdt[] sdtPopUpCalificaApp_Level_DetailSdtArr = {new SdtPopUpCalificaApp_Level_DetailSdt()};
        j((int) d0.lval(hVar.k("gxid")), sdtPopUpCalificaApp_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "PopUpCalificaApp_Level_Detail", null);
        SdtPopUpCalificaApp_Level_DetailSdt sdtPopUpCalificaApp_Level_DetailSdt = sdtPopUpCalificaApp_Level_DetailSdtArr[0];
        if (sdtPopUpCalificaApp_Level_DetailSdt != null) {
            sdtPopUpCalificaApp_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19417o[0] = this.f19419q;
        h();
        g();
    }

    public void j(int i10, SdtPopUpCalificaApp_Level_DetailSdt[] sdtPopUpCalificaApp_Level_DetailSdtArr) {
        k(i10, sdtPopUpCalificaApp_Level_DetailSdtArr);
    }

    public void l() {
        this.f19419q = new SdtPopUpCalificaApp_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f19412j = "";
        this.f19418p = b2.a.f5233a.k();
        this.f19415m = "";
        this.f19413k = "";
        this.f19416n = "";
        this.f19414l = "";
    }

    protected void m() {
        String str = "gxid_" + d0.str(this.f19411i, 8, 0);
        this.f19412j = str;
        if (d0.strcmp(this.f19418p.b(str), "") == 0) {
            this.f19418p.c(this.f19412j, "true");
        }
        this.f19419q.setgxTv_SdtPopUpCalificaApp_Level_DetailSdt_Logo(this.f19415m);
        this.f19419q.setgxTv_SdtPopUpCalificaApp_Level_DetailSdt_Logo_gxi(this.f19413k);
        this.f19419q.setgxTv_SdtPopUpCalificaApp_Level_DetailSdt_Estrellas(this.f19416n);
        this.f19419q.setgxTv_SdtPopUpCalificaApp_Level_DetailSdt_Estrellas_gxi(this.f19414l);
        i();
    }
}
