package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.u0;
import h2.y;
import java.util.List;

/* loaded from: classes3.dex */
public final class dpsucursalesxcp extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private int f18081i;

    /* renamed from: j, reason: collision with root package name */
    private String f18082j;

    /* renamed from: k, reason: collision with root package name */
    private b2.h f18083k;

    /* renamed from: l, reason: collision with root package name */
    private b2.h f18084l;

    /* renamed from: m, reason: collision with root package name */
    private List f18085m;

    /* renamed from: n, reason: collision with root package name */
    private h2.p[] f18086n;

    /* renamed from: o, reason: collision with root package name */
    private h2.p f18087o;

    /* renamed from: p, reason: collision with root package name */
    private h2.p f18088p;

    /* renamed from: q, reason: collision with root package name */
    private h2.p f18089q;

    /* renamed from: r, reason: collision with root package name */
    private h2.p[] f18090r;

    /* renamed from: s, reason: collision with root package name */
    private SdtSDTSucursalGeo_SDTSucursalGeoItem f18091s;

    /* renamed from: t, reason: collision with root package name */
    private SdtSDTSucursalGeo_SDTSucursalGeoItem f18092t;

    public dpsucursalesxcp(int i10) {
        super(i10, new u0(dpsucursalesxcp.class), "");
    }

    private void k(String str, h2.p[] pVarArr) {
        this.f18082j = str;
        this.f18086n = pVarArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p[] pVarArr = {new h2.p(SdtSDTSucursalGeo_SDTSucursalGeoItem.class, "SDTSucursalGeoItem", "LaComerApp_PerfHorario", this.f28598a)};
        j(hVar.k("CodPostal"), pVarArr);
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
        this.f18086n[0] = this.f18087o;
        h();
        g();
    }

    public void j(String str, h2.p[] pVarArr) {
        k(str, pVarArr);
    }

    public void l() {
        this.f18087o = new h2.p(SdtSDTSucursalGeo_SDTSucursalGeoItem.class, "SDTSucursalGeoItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f18088p = new h2.p(SdtSDTSucursalGeo_SDTSucursalGeoItem.class, "SDTSucursalGeoItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f18089q = new h2.p(SdtSDTSucursalGeo_SDTSucursalGeoItem.class, "SDTSucursalGeoItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f18090r = new h2.p[1];
        this.f18091s = new SdtSDTSucursalGeo_SDTSucursalGeoItem(this.f28598a, this.f28599b);
        this.f18092t = new SdtSDTSucursalGeo_SDTSucursalGeoItem(this.f28598a, this.f28599b);
    }

    protected void m() {
        this.f18081i = 1;
        this.f18089q = this.f18088p;
        b2.h m10 = b2.a.f5233a.m();
        this.f18083k = m10;
        m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f18082j));
        this.f18090r[0] = this.f18089q;
        b2.h c10 = b2.a.f5233a.c("pconsultasuccservcp", this.f18083k);
        this.f18084l = c10;
        if (c10 != null) {
            this.f18089q = new h2.p();
            List<b2.d> list = (List) this.f18084l.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
            this.f18085m = list;
            if (list != null) {
                for (b2.d dVar : list) {
                    SdtSDTSucursalGeo_SDTSucursalGeoItem sdtSDTSucursalGeo_SDTSucursalGeoItem = new SdtSDTSucursalGeo_SDTSucursalGeoItem();
                    sdtSDTSucursalGeo_SDTSucursalGeoItem.entitytosdt(dVar);
                    this.f18089q.add(sdtSDTSucursalGeo_SDTSucursalGeoItem);
                }
            }
        }
        this.f18088p = this.f18089q;
        while (this.f18081i <= this.f18088p.size()) {
            this.f18091s = (SdtSDTSucursalGeo_SDTSucursalGeoItem) this.f18088p.elementAt(this.f18081i - 1);
            SdtSDTSucursalGeo_SDTSucursalGeoItem sdtSDTSucursalGeo_SDTSucursalGeoItem2 = new SdtSDTSucursalGeo_SDTSucursalGeoItem(this.f28598a, this.f28599b);
            this.f18092t = sdtSDTSucursalGeo_SDTSucursalGeoItem2;
            this.f18087o.l(sdtSDTSucursalGeo_SDTSucursalGeoItem2, 0);
            this.f18092t.setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Sucursal(this.f18091s.getgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Sucursal());
            this.f18092t.setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Succid(this.f18091s.getgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Succid());
            this.f18081i++;
        }
        i();
    }

    public dpsucursalesxcp(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
