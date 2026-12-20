package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class sdteclado_level_detail extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private int f22260i;

    /* renamed from: j, reason: collision with root package name */
    private String f22261j;

    /* renamed from: k, reason: collision with root package name */
    private String f22262k;

    /* renamed from: l, reason: collision with root package name */
    private String f22263l;

    /* renamed from: m, reason: collision with root package name */
    private String f22264m;

    /* renamed from: n, reason: collision with root package name */
    private SdtSDTeclado_Level_DetailSdt[] f22265n;

    /* renamed from: o, reason: collision with root package name */
    private SdtSDTeclado_Level_DetailSdt f22266o;

    public sdteclado_level_detail(int i10) {
        super(i10, new u0(sdteclado_level_detail.class), "");
    }

    private void k(int i10, SdtSDTeclado_Level_DetailSdt[] sdtSDTeclado_Level_DetailSdtArr) {
        this.f22260i = i10;
        this.f22265n = sdtSDTeclado_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDTeclado_Level_DetailSdt[] sdtSDTeclado_Level_DetailSdtArr = {new SdtSDTeclado_Level_DetailSdt()};
        j((int) d0.lval(hVar.k("gxid")), sdtSDTeclado_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDTeclado_Level_Detail", null);
        SdtSDTeclado_Level_DetailSdt sdtSDTeclado_Level_DetailSdt = sdtSDTeclado_Level_DetailSdtArr[0];
        if (sdtSDTeclado_Level_DetailSdt != null) {
            sdtSDTeclado_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f22265n[0] = this.f22266o;
        h();
        g();
    }

    public void j(int i10, SdtSDTeclado_Level_DetailSdt[] sdtSDTeclado_Level_DetailSdtArr) {
        k(i10, sdtSDTeclado_Level_DetailSdtArr);
    }

    public void l() {
        this.f22266o = new SdtSDTeclado_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f22264m = "";
        this.f22262k = "";
        this.f22263l = "";
        this.f22261j = "SDTeclado";
    }

    protected void m() {
        this.f22266o.setgxTv_SdtSDTeclado_Level_DetailSdt_Unidadimage(this.f22264m);
        this.f22266o.setgxTv_SdtSDTeclado_Level_DetailSdt_Unidadimage_gxi(this.f22262k);
        this.f22266o.setgxTv_SdtSDTeclado_Level_DetailSdt_Productocantidad(this.f22263l);
        this.f22266o.setgxTv_SdtSDTeclado_Level_DetailSdt_Pgmname(this.f22261j);
        i();
    }
}
