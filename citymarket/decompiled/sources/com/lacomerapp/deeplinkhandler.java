package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class deeplinkhandler extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f17938i;

    /* renamed from: j, reason: collision with root package name */
    private String[] f17939j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f17940k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f17941l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f17942m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f17943n;

    /* renamed from: o, reason: collision with root package name */
    private boolean[] f17944o;

    /* renamed from: p, reason: collision with root package name */
    private String f17945p;

    /* renamed from: q, reason: collision with root package name */
    private String f17946q;

    /* renamed from: r, reason: collision with root package name */
    private String f17947r;

    /* renamed from: s, reason: collision with root package name */
    private String f17948s;

    /* renamed from: t, reason: collision with root package name */
    private String f17949t;

    /* renamed from: u, reason: collision with root package name */
    private String f17950u;

    /* renamed from: v, reason: collision with root package name */
    private boolean[] f17951v;

    /* renamed from: w, reason: collision with root package name */
    private boolean[] f17952w;

    /* renamed from: x, reason: collision with root package name */
    private boolean[] f17953x;

    /* renamed from: y, reason: collision with root package name */
    private String[] f17954y;

    public deeplinkhandler(int i10) {
        super(i10, new u0(deeplinkhandler.class), "");
    }

    private void k(String str, String str2, boolean[] zArr, boolean[] zArr2, boolean[] zArr3, String[] strArr) {
        this.f17945p = str;
        this.f17946q = str2;
        this.f17940k = zArr[0];
        this.f17951v = zArr;
        this.f17952w = zArr2;
        this.f17953x = zArr3;
        this.f17954y = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        boolean[] zArr = {false};
        boolean[] zArr2 = {false};
        boolean[] zArr3 = {false};
        String[] strArr = {""};
        String k10 = hVar.k("AppBase");
        String k11 = hVar.k("Url");
        zArr[0] = d0.boolval(hVar.k("IsHandler"));
        j(k10, k11, zArr, zArr2, zArr3, strArr);
        hVar.b("IsHandler", d0.trim(d0.booltostr(zArr[0])));
        hVar.b("IsDeepLink", d0.trim(d0.booltostr(zArr2[0])));
        hVar.b("IsDinamic", d0.trim(d0.booltostr(zArr3[0])));
        hVar.b("object", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f17951v[0] = this.f17940k;
        this.f17952w[0] = this.f17941l;
        this.f17953x[0] = this.f17942m;
        this.f17954y[0] = this.f17947r;
        h();
        g();
    }

    public void j(String str, String str2, boolean[] zArr, boolean[] zArr2, boolean[] zArr3, String[] strArr) {
        k(str, str2, zArr, zArr2, zArr3, strArr);
    }

    public void l() {
        this.f17947r = "";
        this.f17948s = "";
        this.f17949t = "";
        this.f17944o = new boolean[1];
        this.f17950u = "";
        this.f17938i = "";
        this.f17939j = new String[1];
    }

    protected void m() {
        String str;
        if (d0.strcmp(this.f17945p, "CITY") == 0) {
            this.f17948s = "APP_DEEPLINK_CM";
            str = "APP_DEEPLINK_CM_URL";
        } else if (d0.strcmp(this.f17945p, "FRESKO") == 0) {
            this.f17948s = "APP_DEEPLINK_FK";
            str = "APP_DEEPLINK_FK_URL";
        } else {
            this.f17948s = "APP_DEEPLINK_LC";
            str = "APP_DEEPLINK_LC_URL";
        }
        this.f17949t = str;
        boolean z10 = this.f17941l;
        this.f17943n = z10;
        this.f17944o[0] = z10;
        new lpropiedad_001bool(this.f28598a, this.f28599b).j(this.f17948s, this.f17944o);
        boolean z11 = this.f17944o[0];
        this.f17943n = z11;
        this.f17941l = z11;
        if (z11) {
            String str2 = this.f17950u;
            this.f17938i = str2;
            this.f17939j[0] = str2;
            new lpropiedad_001(this.f28598a, this.f28599b).j(this.f17949t, false, this.f17939j);
            String str3 = this.f17939j[0];
            this.f17938i = str3;
            this.f17950u = str3;
            if (d0.strcmp(d0.lower(this.f17946q), d0.lower(this.f17950u)) == 0) {
                this.f17940k = true;
            }
        }
        i();
    }
}
