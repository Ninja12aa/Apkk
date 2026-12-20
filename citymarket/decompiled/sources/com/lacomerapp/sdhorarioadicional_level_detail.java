package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class sdhorarioadicional_level_detail extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private short f21127i;

    /* renamed from: j, reason: collision with root package name */
    private int f21128j;

    /* renamed from: k, reason: collision with root package name */
    private String f21129k;

    /* renamed from: l, reason: collision with root package name */
    private String f21130l;

    /* renamed from: m, reason: collision with root package name */
    private String f21131m;

    /* renamed from: n, reason: collision with root package name */
    private SdtsdHorarioAdicional_Level_DetailSdt[] f21132n;

    /* renamed from: o, reason: collision with root package name */
    private SdtsdHorarioAdicional_Level_DetailSdt f21133o;

    public sdhorarioadicional_level_detail(int i10) {
        super(i10, new u0(sdhorarioadicional_level_detail.class), "");
    }

    private void k(String str, short s10, String str2, int i10, SdtsdHorarioAdicional_Level_DetailSdt[] sdtsdHorarioAdicional_Level_DetailSdtArr) {
        this.f21130l = str;
        this.f21127i = s10;
        this.f21131m = str2;
        this.f21128j = i10;
        this.f21132n = sdtsdHorarioAdicional_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtsdHorarioAdicional_Level_DetailSdt[] sdtsdHorarioAdicional_Level_DetailSdtArr = {new SdtsdHorarioAdicional_Level_DetailSdt()};
        j(hVar.k("EstatusCliJSON"), (short) d0.lval(hVar.k("PickupActivo")), hVar.k("FormatoSeleccionado"), (int) d0.lval(hVar.k("gxid")), sdtsdHorarioAdicional_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "sdHorarioAdicional_Level_Detail", null);
        SdtsdHorarioAdicional_Level_DetailSdt sdtsdHorarioAdicional_Level_DetailSdt = sdtsdHorarioAdicional_Level_DetailSdtArr[0];
        if (sdtsdHorarioAdicional_Level_DetailSdt != null) {
            sdtsdHorarioAdicional_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f21132n[0] = this.f21133o;
        h();
        g();
    }

    public void j(String str, short s10, String str2, int i10, SdtsdHorarioAdicional_Level_DetailSdt[] sdtsdHorarioAdicional_Level_DetailSdtArr) {
        k(str, s10, str2, i10, sdtsdHorarioAdicional_Level_DetailSdtArr);
    }

    public void l() {
        this.f21133o = new SdtsdHorarioAdicional_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f21129k = "sdHorarioAdicional";
    }

    protected void m() {
        this.f21133o.setgxTv_SdtsdHorarioAdicional_Level_DetailSdt_Pgmname(this.f21129k);
        this.f21133o.setgxTv_SdtsdHorarioAdicional_Level_DetailSdt_Formatoseleccionado(this.f21131m);
        i();
    }
}
