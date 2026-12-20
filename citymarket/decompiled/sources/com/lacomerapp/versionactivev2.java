package com.lacomerapp;

import com.lacomerapp.mobile.propiedadoffline;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class versionactivev2 extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private short f22722i;

    /* renamed from: j, reason: collision with root package name */
    private String f22723j;

    /* renamed from: k, reason: collision with root package name */
    private String[] f22724k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f22725l;

    /* renamed from: m, reason: collision with root package name */
    private boolean[] f22726m;

    /* renamed from: n, reason: collision with root package name */
    private String f22727n;

    /* renamed from: o, reason: collision with root package name */
    private String f22728o;

    /* renamed from: p, reason: collision with root package name */
    private String f22729p;

    /* renamed from: q, reason: collision with root package name */
    private String f22730q;

    /* renamed from: r, reason: collision with root package name */
    private String f22731r;

    /* renamed from: s, reason: collision with root package name */
    private String f22732s;

    /* renamed from: t, reason: collision with root package name */
    private short[] f22733t;

    /* renamed from: u, reason: collision with root package name */
    private SdtsdtTokenDevice f22734u;

    /* renamed from: v, reason: collision with root package name */
    private SdtsdtTokenDevice f22735v;

    /* renamed from: w, reason: collision with root package name */
    private SdtsdtTokenDevice[] f22736w;

    public versionactivev2(int i10) {
        super(i10, new u0(versionactivev2.class), "");
    }

    private void k(String str, short[] sArr) {
        this.f22727n = str;
        this.f22733t = sArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        j(hVar.k("AutBinw"), new short[]{0});
        hVar.b("Actualiza", d0.trim(d0.str(r1[0], 4, 0)));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f22733t[0] = this.f22722i;
        h();
        g();
    }

    public void j(String str, short[] sArr) {
        k(str, sArr);
    }

    public void l() {
        this.f22734u = new SdtsdtTokenDevice(this.f28598a, this.f28599b);
        this.f22735v = new SdtsdtTokenDevice(this.f28598a, this.f28599b);
        this.f22736w = new SdtsdtTokenDevice[1];
        this.f22728o = "";
        this.f22729p = "";
        this.f22730q = "";
        this.f22731r = "";
        this.f22723j = "";
        this.f22726m = new boolean[1];
        this.f22732s = "";
        this.f22724k = new String[1];
    }

    protected void m() {
        SdtsdtTokenDevice sdtsdtTokenDevice = this.f22734u;
        this.f22735v = sdtsdtTokenDevice;
        this.f22736w[0] = sdtsdtTokenDevice;
        new tokendevicefromstring(this.f28598a, this.f28599b).j(this.f22727n, this.f22736w);
        SdtsdtTokenDevice sdtsdtTokenDevice2 = this.f22736w[0];
        this.f22735v = sdtsdtTokenDevice2;
        this.f22734u = sdtsdtTokenDevice2;
        this.f22728o = sdtsdtTokenDevice2.getgxTv_SdtsdtTokenDevice_Versioncode();
        this.f22729p = this.f22734u.getgxTv_SdtsdtTokenDevice_Subsys();
        this.f22730q = "V" + d0.trim(this.f22728o) + "_" + d0.trim(this.f22729p);
        String str = this.f22731r;
        this.f22723j = str;
        this.f22724k[0] = str;
        new propiedadoffline(this.f28598a, this.f28599b).j(this.f22730q, this.f22724k);
        String str2 = this.f22724k[0];
        this.f22723j = str2;
        this.f22731r = str2;
        if (d0.strcmp(str2, "S") == 0) {
            this.f22722i = (short) 2;
        } else if (d0.strcmp(this.f22731r, "N") == 0) {
            this.f22722i = (short) 3;
            this.f22726m[0] = this.f22725l;
            this.f22724k[0] = this.f22732s;
            new ldevicestoreget(this.f28598a, this.f28599b).j(this.f22727n, 0L, "ACTUALIZAR_APP", this.f22726m, this.f22724k);
            this.f22725l = this.f22726m[0];
            String str3 = this.f22724k[0];
            this.f22732s = str3;
            if (d0.strcmp(str3, "N") == 0) {
                this.f22722i = (short) 0;
            }
        }
        i();
    }
}
