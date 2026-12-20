package com.lacomerapp;

import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class cargahorariossdt extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f17214i;

    /* renamed from: j, reason: collision with root package name */
    private String f17215j;

    /* renamed from: k, reason: collision with root package name */
    private String f17216k;

    /* renamed from: l, reason: collision with root package name */
    private h2.p[] f17217l;

    /* renamed from: m, reason: collision with root package name */
    private h2.p[] f17218m;

    /* renamed from: n, reason: collision with root package name */
    private SdtSDTHorariosEnv_SDTHorariosEnvItem[] f17219n;

    /* renamed from: o, reason: collision with root package name */
    private h2.p f17220o;

    /* renamed from: p, reason: collision with root package name */
    private h2.p f17221p;

    /* renamed from: q, reason: collision with root package name */
    private SdtSDTHorariosEnv_SDTHorariosEnvItem f17222q;

    public cargahorariossdt(int i10) {
        super(i10, new u0(cargahorariossdt.class), "");
    }

    private void k(String str, String str2, String str3, h2.p[] pVarArr, h2.p[] pVarArr2, SdtSDTHorariosEnv_SDTHorariosEnvItem[] sdtSDTHorariosEnv_SDTHorariosEnvItemArr) {
        this.f17214i = str;
        this.f17215j = str2;
        this.f17216k = str3;
        this.f17217l = pVarArr;
        this.f17218m = pVarArr2;
        this.f17219n = sdtSDTHorariosEnv_SDTHorariosEnvItemArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p[] pVarArr = {new h2.p(SdtSDTFechasEnv_SDTFechasEnvItem.class, "SDTFechasEnvItem", "LaComerApp_PerfHorario", this.f28598a)};
        h2.p[] pVarArr2 = {new h2.p(SdtSDTHorariosEnv_SDTHorariosEnvItem.class, "SDTHorariosEnvItem", "LaComerApp_PerfHorario", this.f28598a)};
        SdtSDTHorariosEnv_SDTHorariosEnvItem[] sdtSDTHorariosEnv_SDTHorariosEnvItemArr = {new SdtSDTHorariosEnv_SDTHorariosEnvItem()};
        j(hVar.k("FechasJson"), hVar.k("HorariosJson"), hVar.k("HoraJson"), pVarArr, pVarArr2, sdtSDTHorariosEnv_SDTHorariosEnvItemArr);
        b2.e f10 = b2.a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                SdtSDTFechasEnv_SDTFechasEnvItem sdtSDTFechasEnv_SDTFechasEnvItem = (SdtSDTFechasEnv_SDTFechasEnvItem) pVarArr[0].elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTFechasEnv.SDTFechasEnvItem", null, f10);
                sdtSDTFechasEnv_SDTFechasEnvItem.sdttoentity(b10);
                f10.l(b10);
            }
        }
        hVar.b("Fechas", f10);
        b2.e f11 = b2.a.f5233a.f();
        if (pVarArr2[0] != null) {
            for (int i11 = 0; i11 < pVarArr2[0].size(); i11++) {
                SdtSDTHorariosEnv_SDTHorariosEnvItem sdtSDTHorariosEnv_SDTHorariosEnvItem = (SdtSDTHorariosEnv_SDTHorariosEnvItem) pVarArr2[0].elementAt(i11);
                b2.d b11 = b2.a.f5233a.b("", "SDTHorariosEnv.SDTHorariosEnvItem", null, f11);
                sdtSDTHorariosEnv_SDTHorariosEnvItem.sdttoentity(b11);
                f11.l(b11);
            }
        }
        hVar.b("Horarios", f11);
        b2.d j10 = b2.a.f5233a.j("", "SDTHorariosEnv.SDTHorariosEnvItem", null);
        SdtSDTHorariosEnv_SDTHorariosEnvItem sdtSDTHorariosEnv_SDTHorariosEnvItem2 = sdtSDTHorariosEnv_SDTHorariosEnvItemArr[0];
        if (sdtSDTHorariosEnv_SDTHorariosEnvItem2 != null) {
            sdtSDTHorariosEnv_SDTHorariosEnvItem2.sdttoentity(j10);
        }
        hVar.b("HoraItem", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f17217l[0] = this.f17221p;
        this.f17218m[0] = this.f17220o;
        this.f17219n[0] = this.f17222q;
        h();
        g();
    }

    public void j(String str, String str2, String str3, h2.p[] pVarArr, h2.p[] pVarArr2, SdtSDTHorariosEnv_SDTHorariosEnvItem[] sdtSDTHorariosEnv_SDTHorariosEnvItemArr) {
        k(str, str2, str3, pVarArr, pVarArr2, sdtSDTHorariosEnv_SDTHorariosEnvItemArr);
    }

    public void l() {
        this.f17221p = new h2.p(SdtSDTFechasEnv_SDTFechasEnvItem.class, "SDTFechasEnvItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f17220o = new h2.p(SdtSDTHorariosEnv_SDTHorariosEnvItem.class, "SDTHorariosEnvItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f17222q = new SdtSDTHorariosEnv_SDTHorariosEnvItem(this.f28598a, this.f28599b);
    }

    protected void m() {
        this.f17221p.H(this.f17214i, null);
        this.f17220o.H(this.f17215j, null);
        this.f17222q.fromJSonString(this.f17216k, null);
        i();
    }
}
