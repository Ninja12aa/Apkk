package com.lacomerapp;

import com.genexuscore.genexus.common.SdtLocationInfo;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class locationinfolocationtogeolocation extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f18653i;

    /* renamed from: j, reason: collision with root package name */
    private String f18654j;

    /* renamed from: k, reason: collision with root package name */
    private String f18655k;

    /* renamed from: l, reason: collision with root package name */
    private h2.s f18656l;

    /* renamed from: m, reason: collision with root package name */
    private String[] f18657m;

    /* renamed from: n, reason: collision with root package name */
    private SdtLocationInfo f18658n;

    public locationinfolocationtogeolocation(int i10) {
        super(i10, new u0(locationinfolocationtogeolocation.class), "");
    }

    private void k(SdtLocationInfo sdtLocationInfo, String[] strArr) {
        this.f18658n = sdtLocationInfo;
        this.f18657m = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtLocationInfo sdtLocationInfo = new SdtLocationInfo();
        String[] strArr = {""};
        b2.d dVar = (b2.d) hVar.a("LocationInfo");
        if (dVar != null) {
            sdtLocationInfo.entitytosdt(dVar);
        }
        j(sdtLocationInfo, strArr);
        hVar.b("GeoLocation", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f18657m[0] = this.f18653i;
        h();
        g();
    }

    public void j(SdtLocationInfo sdtLocationInfo, String[] strArr) {
        k(sdtLocationInfo, strArr);
    }

    public void l() {
        this.f18653i = "";
        this.f18656l = new h2.s();
        this.f18654j = "";
        this.f18655k = "";
    }

    protected void m() {
        if (!h2.s.g(this.f18658n.getgxTv_SdtLocationInfo_Location())) {
            h2.s sVar = this.f18658n.getgxTv_SdtLocationInfo_Location();
            this.f18656l = sVar;
            this.f18654j = d0.str(sVar.c().doubleValue(), 9, 5);
            this.f18655k = d0.str(this.f18656l.d().doubleValue(), 9, 5);
            this.f18653i = d0.trim(this.f18654j) + "," + d0.trim(this.f18655k);
        }
        i();
    }

    public locationinfolocationtogeolocation(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
