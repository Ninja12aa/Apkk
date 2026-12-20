package com.lacomerapp;

import h2.d0;
import h2.g0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class sdsvc_sdplantillaaltadireccion_level_detail extends y {

    /* renamed from: i, reason: collision with root package name */
    protected s6.m f22256i;

    /* renamed from: j, reason: collision with root package name */
    protected s6.m f22257j;

    /* renamed from: k, reason: collision with root package name */
    protected h2.p f22258k;

    /* renamed from: l, reason: collision with root package name */
    protected h2.p[] f22259l;

    public sdsvc_sdplantillaaltadireccion_level_detail(int i10) {
        super(i10, new u0(sdsvc_sdplantillaaltadireccion_level_detail.class), "");
    }

    public String dyn_entity_sucursalid1(b2.h hVar) {
        return k(hVar.k("codigoPostal")).a();
    }

    protected void h() {
    }

    protected void i() {
        h();
    }

    public void j() {
        this.f22256i = new s6.m();
        this.f22257j = new s6.m();
        this.f22258k = new h2.p(SdtSDTSucursalGeo_SDTSucursalGeoItem.class, "SDTSucursalGeoItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f22259l = new h2.p[1];
    }

    public g0 k(String str) {
        j();
        this.f22256i.e();
        this.f22257j.e();
        this.f22256i.b(d0.ltrimstr(h2.k.d(0L), 9, 0));
        this.f22257j.b("");
        this.f22259l[0] = this.f22258k;
        new dpsucursalesxcp(this.f28598a, this.f28599b).j(str, this.f22259l);
        h2.p pVar = this.f22259l[0];
        this.f22258k = pVar;
        pVar.U("Sucursal");
        for (int i10 = 1; i10 <= this.f22258k.size(); i10++) {
            SdtSDTSucursalGeo_SDTSucursalGeoItem sdtSDTSucursalGeo_SDTSucursalGeoItem = (SdtSDTSucursalGeo_SDTSucursalGeoItem) this.f22258k.elementAt(i10 - 1);
            this.f22256i.b(d0.ltrimstr(sdtSDTSucursalGeo_SDTSucursalGeoItem.getgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Succid(), 10, 0));
            this.f22257j.b(sdtSDTSucursalGeo_SDTSucursalGeoItem.getgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Sucursal());
        }
        i();
        return d0.stringCollectionsToJsonObj(this.f22256i, this.f22257j);
    }
}
