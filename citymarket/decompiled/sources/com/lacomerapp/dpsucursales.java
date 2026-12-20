package com.lacomerapp;

import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class dpsucursales extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private int f18073i;

    /* renamed from: j, reason: collision with root package name */
    private h2.p[] f18074j;

    /* renamed from: k, reason: collision with root package name */
    private h2.p f18075k;

    /* renamed from: l, reason: collision with root package name */
    private h2.p f18076l;

    /* renamed from: m, reason: collision with root package name */
    private h2.p f18077m;

    /* renamed from: n, reason: collision with root package name */
    private h2.p[] f18078n;

    /* renamed from: o, reason: collision with root package name */
    private SdtSDTSucursalGeo_SDTSucursalGeoItem f18079o;

    /* renamed from: p, reason: collision with root package name */
    private SdtSDTSucursalGeo_SDTSucursalGeoItem f18080p;

    public dpsucursales(int i10) {
        super(i10, new u0(dpsucursales.class), "");
    }

    private void k(h2.p[] pVarArr) {
        this.f18074j = pVarArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p[] pVarArr = {new h2.p(SdtSDTSucursalGeo_SDTSucursalGeoItem.class, "SDTSucursalGeoItem", "LaComerApp_PerfHorario", this.f28598a)};
        j(pVarArr);
        b2.e f10 = b2.a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                SdtSDTSucursalGeo_SDTSucursalGeoItem sdtSDTSucursalGeo_SDTSucursalGeoItem = (SdtSDTSucursalGeo_SDTSucursalGeoItem) pVarArr[0].elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTSucursalGeo.SDTSucursalGeoItem", null, f10);
                sdtSDTSucursalGeo_SDTSucursalGeoItem.sdttoentity(b10);
                f10.l(b10);
            }
        }
        hVar.b("ReturnValue", f10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f18074j[0] = this.f18075k;
        h();
        g();
    }

    public void j(h2.p[] pVarArr) {
        k(pVarArr);
    }

    public void l() {
        this.f18075k = new h2.p(SdtSDTSucursalGeo_SDTSucursalGeoItem.class, "SDTSucursalGeoItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f18076l = new h2.p(SdtSDTSucursalGeo_SDTSucursalGeoItem.class, "SDTSucursalGeoItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f18077m = new h2.p(SdtSDTSucursalGeo_SDTSucursalGeoItem.class, "SDTSucursalGeoItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f18078n = new h2.p[1];
        this.f18079o = new SdtSDTSucursalGeo_SDTSucursalGeoItem(this.f28598a, this.f28599b);
        this.f18080p = new SdtSDTSucursalGeo_SDTSucursalGeoItem(this.f28598a, this.f28599b);
    }

    protected void m() {
        h2.p pVar = this.f18076l;
        this.f18077m = pVar;
        this.f18078n[0] = pVar;
        new pconsultasucursalesdos(this.f28598a, this.f28599b).j(this.f18078n);
        h2.p pVar2 = this.f18078n[0];
        this.f18077m = pVar2;
        this.f18076l = pVar2;
        this.f18073i = 1;
        while (this.f18073i <= this.f18076l.size()) {
            this.f18079o = (SdtSDTSucursalGeo_SDTSucursalGeoItem) this.f18076l.elementAt(this.f18073i - 1);
            SdtSDTSucursalGeo_SDTSucursalGeoItem sdtSDTSucursalGeo_SDTSucursalGeoItem = new SdtSDTSucursalGeo_SDTSucursalGeoItem(this.f28598a, this.f28599b);
            this.f18080p = sdtSDTSucursalGeo_SDTSucursalGeoItem;
            this.f18075k.l(sdtSDTSucursalGeo_SDTSucursalGeoItem, 0);
            this.f18080p.setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Sucursal(this.f18079o.getgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Sucursal());
            this.f18080p.setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Succid(this.f18079o.getgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Succid());
            this.f18080p.setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Succidvirtual(this.f18079o.getgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Succidvirtual());
            this.f18073i++;
        }
        i();
    }
}
