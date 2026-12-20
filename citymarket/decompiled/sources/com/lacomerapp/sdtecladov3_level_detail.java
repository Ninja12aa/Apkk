package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class sdtecladov3_level_detail extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private int f22267i;

    /* renamed from: j, reason: collision with root package name */
    private String f22268j;

    /* renamed from: k, reason: collision with root package name */
    private String f22269k;

    /* renamed from: l, reason: collision with root package name */
    private String f22270l;

    /* renamed from: m, reason: collision with root package name */
    private String f22271m;

    /* renamed from: n, reason: collision with root package name */
    private SdtSDTecladoV3_Level_DetailSdt[] f22272n;

    /* renamed from: o, reason: collision with root package name */
    private SdtSDTecladoV3_Level_DetailSdt f22273o;

    public sdtecladov3_level_detail(int i10) {
        super(i10, new u0(sdtecladov3_level_detail.class), "");
    }

    private void k(int i10, SdtSDTecladoV3_Level_DetailSdt[] sdtSDTecladoV3_Level_DetailSdtArr) {
        this.f22267i = i10;
        this.f22272n = sdtSDTecladoV3_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDTecladoV3_Level_DetailSdt[] sdtSDTecladoV3_Level_DetailSdtArr = {new SdtSDTecladoV3_Level_DetailSdt()};
        j((int) d0.lval(hVar.k("gxid")), sdtSDTecladoV3_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDTecladoV3_Level_Detail", null);
        SdtSDTecladoV3_Level_DetailSdt sdtSDTecladoV3_Level_DetailSdt = sdtSDTecladoV3_Level_DetailSdtArr[0];
        if (sdtSDTecladoV3_Level_DetailSdt != null) {
            sdtSDTecladoV3_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f22272n[0] = this.f22273o;
        h();
        g();
    }

    public void j(int i10, SdtSDTecladoV3_Level_DetailSdt[] sdtSDTecladoV3_Level_DetailSdtArr) {
        k(i10, sdtSDTecladoV3_Level_DetailSdtArr);
    }

    public void l() {
        this.f22273o = new SdtSDTecladoV3_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f22271m = "";
        this.f22269k = "";
        this.f22270l = "";
        this.f22268j = "SDTecladoV3";
    }

    protected void m() {
        this.f22273o.setgxTv_SdtSDTecladoV3_Level_DetailSdt_Unidadimage(this.f22271m);
        this.f22273o.setgxTv_SdtSDTecladoV3_Level_DetailSdt_Unidadimage_gxi(this.f22269k);
        this.f22273o.setgxTv_SdtSDTecladoV3_Level_DetailSdt_Productocantidad(this.f22270l);
        this.f22273o.setgxTv_SdtSDTecladoV3_Level_DetailSdt_Pgmname(this.f22268j);
        i();
    }
}
