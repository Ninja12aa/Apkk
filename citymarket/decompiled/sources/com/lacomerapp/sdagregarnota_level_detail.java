package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class sdagregarnota_level_detail extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private int f20453i;

    /* renamed from: j, reason: collision with root package name */
    private String f20454j;

    /* renamed from: k, reason: collision with root package name */
    private String f20455k;

    /* renamed from: l, reason: collision with root package name */
    private SdtSDAgregarNota_Level_DetailSdt[] f20456l;

    /* renamed from: m, reason: collision with root package name */
    private SdtSDAgregarNota_Level_DetailSdt f20457m;

    public sdagregarnota_level_detail(int i10) {
        super(i10, new u0(sdagregarnota_level_detail.class), "");
    }

    private void k(int i10, SdtSDAgregarNota_Level_DetailSdt[] sdtSDAgregarNota_Level_DetailSdtArr) {
        this.f20453i = i10;
        this.f20456l = sdtSDAgregarNota_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDAgregarNota_Level_DetailSdt[] sdtSDAgregarNota_Level_DetailSdtArr = {new SdtSDAgregarNota_Level_DetailSdt()};
        j((int) d0.lval(hVar.k("gxid")), sdtSDAgregarNota_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDAgregarNota_Level_Detail", null);
        SdtSDAgregarNota_Level_DetailSdt sdtSDAgregarNota_Level_DetailSdt = sdtSDAgregarNota_Level_DetailSdtArr[0];
        if (sdtSDAgregarNota_Level_DetailSdt != null) {
            sdtSDAgregarNota_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f20456l[0] = this.f20457m;
        h();
        g();
    }

    public void j(int i10, SdtSDAgregarNota_Level_DetailSdt[] sdtSDAgregarNota_Level_DetailSdtArr) {
        k(i10, sdtSDAgregarNota_Level_DetailSdtArr);
    }

    public void l() {
        this.f20457m = new SdtSDAgregarNota_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f20455k = "";
        this.f20454j = "";
        this.f20454j = d0.time();
        this.f20454j = d0.time();
    }

    protected void m() {
        this.f20457m.setgxTv_SdtSDAgregarNota_Level_DetailSdt_Carritoartobs(this.f20455k);
        this.f20457m.setgxTv_SdtSDAgregarNota_Level_DetailSdt_Time(this.f20454j);
        i();
    }
}
