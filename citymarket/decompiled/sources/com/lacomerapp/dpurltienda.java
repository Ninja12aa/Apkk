package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class dpurltienda extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private byte f18093i;

    /* renamed from: j, reason: collision with root package name */
    private String f18094j;

    /* renamed from: k, reason: collision with root package name */
    private String f18095k;

    /* renamed from: l, reason: collision with root package name */
    private String f18096l;

    /* renamed from: m, reason: collision with root package name */
    private String f18097m;

    /* renamed from: n, reason: collision with root package name */
    private SdtsdtUrlTienda[] f18098n;

    /* renamed from: o, reason: collision with root package name */
    private SdtsdtTokenDevice f18099o;

    /* renamed from: p, reason: collision with root package name */
    private SdtsdtTokenDevice f18100p;

    /* renamed from: q, reason: collision with root package name */
    private SdtsdtTokenDevice[] f18101q;

    /* renamed from: r, reason: collision with root package name */
    private SdtsdtUrlTienda f18102r;

    public dpurltienda(int i10) {
        super(i10, new u0(dpurltienda.class), "");
    }

    private void k(String str, String str2, SdtsdtUrlTienda[] sdtsdtUrlTiendaArr) {
        this.f18094j = str;
        this.f18095k = str2;
        this.f18098n = sdtsdtUrlTiendaArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtsdtUrlTienda[] sdtsdtUrlTiendaArr = {new SdtsdtUrlTienda()};
        j(hVar.k("AutBinw"), hVar.k("TiendaURL"), sdtsdtUrlTiendaArr);
        b2.d j10 = b2.a.f5233a.j("", "sdtUrlTienda", null);
        SdtsdtUrlTienda sdtsdtUrlTienda = sdtsdtUrlTiendaArr[0];
        if (sdtsdtUrlTienda != null) {
            sdtsdtUrlTienda.sdttoentity(j10);
        }
        hVar.b("ReturnValue", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f18098n[0] = this.f18102r;
        h();
        g();
    }

    public void j(String str, String str2, SdtsdtUrlTienda[] sdtsdtUrlTiendaArr) {
        k(str, str2, sdtsdtUrlTiendaArr);
    }

    public void l() {
        this.f18102r = new SdtsdtUrlTienda(this.f28598a, this.f28599b);
        this.f18099o = new SdtsdtTokenDevice(this.f28598a, this.f28599b);
        this.f18100p = new SdtsdtTokenDevice(this.f28598a, this.f28599b);
        this.f18101q = new SdtsdtTokenDevice[1];
        this.f18096l = "";
        this.f18097m = "";
    }

    protected void m() {
        SdtsdtUrlTienda sdtsdtUrlTienda;
        String str;
        SdtsdtTokenDevice sdtsdtTokenDevice = this.f18099o;
        this.f18100p = sdtsdtTokenDevice;
        this.f18101q[0] = sdtsdtTokenDevice;
        new tokendevicefromstring(this.f28598a, this.f28599b).j(this.f18094j, this.f18101q);
        SdtsdtTokenDevice sdtsdtTokenDevice2 = this.f18101q[0];
        this.f18100p = sdtsdtTokenDevice2;
        this.f18099o = sdtsdtTokenDevice2;
        this.f18093i = sdtsdtTokenDevice2.getgxTv_SdtsdtTokenDevice_Smartdevicetype();
        this.f18096l = this.f18099o.getgxTv_SdtsdtTokenDevice_Appbase();
        this.f18097m = this.f18099o.getgxTv_SdtsdtTokenDevice_Subsys();
        if (this.f18093i == 0 && d0.strcmp(this.f18096l, "CITY") == 0 && d0.strcmp("", this.f18095k) == 0) {
            sdtsdtUrlTienda = this.f18102r;
            str = "https://apps.apple.com/mx/app/city-market/id1470121384";
        } else if (this.f18093i == 0 && d0.strcmp(this.f18096l, "FRESKO") == 0 && d0.strcmp("", this.f18095k) == 0) {
            sdtsdtUrlTienda = this.f18102r;
            str = "https://apps.apple.com/mx/app/fresko/id1470122581";
        } else if (this.f18093i == 0 && d0.strcmp(this.f18096l, "LACOMER") == 0 && d0.strcmp("", this.f18095k) == 0) {
            sdtsdtUrlTienda = this.f18102r;
            str = "https://apps.apple.com/mx/app/la-comer/id1383866805";
        } else if (this.f18093i == 1 && d0.strcmp(this.f18097m, "Huawei") == 0 && d0.strcmp(this.f18096l, "CITY") == 0 && d0.strcmp("", this.f18095k) == 0) {
            sdtsdtUrlTienda = this.f18102r;
            str = "https://appgallery.huawei.com/app/C102077269";
        } else if (this.f18093i == 1 && d0.strcmp(this.f18097m, "Huawei") == 0 && d0.strcmp(this.f18096l, "FRESKO") == 0 && d0.strcmp("", this.f18095k) == 0) {
            sdtsdtUrlTienda = this.f18102r;
            str = "https://appgallery.huawei.com/app/C102077293";
        } else if (this.f18093i == 1 && d0.strcmp(this.f18097m, "Huawei") == 0 && d0.strcmp(this.f18096l, "LACOMER") == 0 && d0.strcmp("", this.f18095k) == 0) {
            sdtsdtUrlTienda = this.f18102r;
            str = "https://appgallery.huawei.com/app/C102064965";
        } else if (this.f18093i == 1 && d0.strcmp(this.f18096l, "CITY") == 0 && d0.strcmp("", this.f18095k) == 0) {
            sdtsdtUrlTienda = this.f18102r;
            str = "market://details?id=com.CityMarket";
        } else if (this.f18093i == 1 && d0.strcmp(this.f18096l, "FRESKO") == 0 && d0.strcmp("", this.f18095k) == 0) {
            sdtsdtUrlTienda = this.f18102r;
            str = "market://details?id=com.FreskoApp";
        } else if (this.f18093i == 1 && d0.strcmp(this.f18096l, "LACOMER") == 0 && d0.strcmp("", this.f18095k) == 0) {
            sdtsdtUrlTienda = this.f18102r;
            str = "market://details?id=com.LaComerApp";
        } else {
            sdtsdtUrlTienda = this.f18102r;
            str = this.f18095k;
        }
        sdtsdtUrlTienda.setgxTv_SdtsdtUrlTienda_Url(str);
        i();
    }
}
