package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.genexuscore.genexus.client.SdtClientStorage;
import com.google.api.client.http.HttpMethods;
import com.lacomerapp.mobile.ldevicehttp;
import com.lacomerapp.mobile.propiedadoffline;
import h2.b0;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class ldevicewarv2 extends y implements b2.g {
    private boolean A;
    private String B;
    private String C;
    private String D;
    private String E;
    private String F;
    private String G;
    private String H;
    private String I;
    private String J;
    private String K;
    private String L;
    private String M;
    private String N;
    private b0 O;
    private boolean[] P;
    private boolean[] Q;
    private h2.p R;
    private SdtsdtTokenDevice S;
    private SdtsdtTokenDevice T;
    private SdtsdtTokenDevice[] U;

    /* renamed from: i, reason: collision with root package name */
    private byte f18545i;

    /* renamed from: j, reason: collision with root package name */
    private byte[] f18546j;

    /* renamed from: k, reason: collision with root package name */
    private byte f18547k;

    /* renamed from: l, reason: collision with root package name */
    private short f18548l;

    /* renamed from: m, reason: collision with root package name */
    private short f18549m;

    /* renamed from: n, reason: collision with root package name */
    private short f18550n;

    /* renamed from: o, reason: collision with root package name */
    private short[] f18551o;

    /* renamed from: p, reason: collision with root package name */
    private int f18552p;

    /* renamed from: q, reason: collision with root package name */
    private int[] f18553q;

    /* renamed from: r, reason: collision with root package name */
    private String f18554r;

    /* renamed from: s, reason: collision with root package name */
    private String[] f18555s;

    /* renamed from: t, reason: collision with root package name */
    private String[] f18556t;

    /* renamed from: u, reason: collision with root package name */
    private String[] f18557u;

    /* renamed from: v, reason: collision with root package name */
    private String[] f18558v;

    /* renamed from: w, reason: collision with root package name */
    private String f18559w;

    /* renamed from: x, reason: collision with root package name */
    private String[] f18560x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f18561y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f18562z;

    public ldevicewarv2(int i10) {
        super(i10, new u0(ldevicewarv2.class), "");
    }

    private void l(String str, boolean[] zArr, boolean[] zArr2) {
        this.E = str;
        this.P = zArr;
        this.Q = zArr2;
        m();
        n();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        boolean[] zArr = {false};
        boolean[] zArr2 = {false};
        k(hVar.k("autbinw"), zArr, zArr2);
        hVar.b("ExisteWAR", d0.trim(d0.booltostr(zArr[0])));
        hVar.b("ProblemaRed", d0.trim(d0.booltostr(zArr2[0])));
        return true;
    }

    protected void h() {
    }

    public void i() {
        String str;
        this.A = false;
        short s10 = this.f18548l;
        if (s10 <= 1) {
            if (s10 == 0) {
                this.f18551o[0] = this.f18549m;
                this.f18557u[0] = this.K;
                this.f18553q[0] = this.f18550n;
                this.f18558v[0] = this.L;
                this.f18556t[0] = this.B;
                this.f18555s[0] = this.M;
                this.f18560x[0] = this.C;
                new ldevicehttp(this.f28598a, this.f28599b).j(this.E, this.f18554r, HttpMethods.HEAD, this.F, this.f18552p, this.f18545i, this.G, (short) 3, "", this.J, this.R, this.f18551o, this.f18557u, this.f18553q, this.f18558v, this.f18556t, this.f18555s, this.f18560x);
                this.f18549m = this.f18551o[0];
                this.K = this.f18557u[0];
                this.f18550n = (short) this.f18553q[0];
                this.L = this.f18558v[0];
                this.B = this.f18556t[0];
                this.M = this.f18555s[0];
                str = this.f18560x[0];
            } else {
                this.f18551o[0] = this.f18549m;
                this.f18560x[0] = this.K;
                this.f18553q[0] = this.f18550n;
                this.f18555s[0] = this.L;
                this.f18556t[0] = this.B;
                this.f18557u[0] = this.M;
                this.f18558v[0] = this.C;
                new ldevicehttp(this.f28598a, this.f28599b).j(this.E, this.f18554r, HttpMethods.GET, this.F, this.f18552p, this.f18545i, this.G, (short) 3, "", this.J, this.R, this.f18551o, this.f18560x, this.f18553q, this.f18555s, this.f18556t, this.f18557u, this.f18558v);
                this.f18549m = this.f18551o[0];
                this.K = this.f18560x[0];
                this.f18550n = (short) this.f18553q[0];
                this.L = this.f18555s[0];
                this.B = this.f18556t[0];
                this.M = this.f18557u[0];
                str = this.f18558v[0];
            }
            this.C = str;
            this.D = "Disp:" + d0.trim(this.S.getgxTv_SdtsdtTokenDevice_Dispositivo()) + ", App:" + d0.trim(this.S.getgxTv_SdtsdtTokenDevice_Versioncode()) + ", Err:" + d0.trim(d0.str(this.f18549m, 4, 0)) + " " + d0.trim(this.K) + ", Statuscode:" + d0.trim(d0.str(this.f18550n, 3, 0)) + " " + d0.trim(this.L) + ", Data:" + d0.trim(this.B);
            short s11 = this.f18549m;
            if (s11 == 0 && this.f18550n == 200) {
                this.f18561y = true;
                return;
            }
            if (s11 == 0 && this.f18550n == 404) {
                return;
            }
            if (s11 != 0 || this.f18550n <= 0) {
                if (s11 == 1) {
                    this.f18562z = true;
                    new lfirebasecrash(this.f28598a, this.f28599b).j(this.f18554r, this.D);
                    return;
                } else {
                    this.f18548l = (short) (this.f18548l + 1);
                    new lfirebasecrash(this.f28598a, this.f28599b).j(this.f18554r, this.D);
                    i();
                    return;
                }
            }
            String str2 = this.N;
            this.f18559w = str2;
            this.f18560x[0] = str2;
            new propiedadoffline(this.f28598a, this.f28599b).j("GENERAL_STATUSCODE", this.f18560x);
            String str3 = this.f18560x[0];
            this.f18559w = str3;
            this.N = str3;
            if (d0.strcmp("", str3) == 0) {
                this.N = "[520]";
            }
            this.O.H(this.N, null);
            if (this.O.Q(this.f18550n) > 0) {
                this.f18562z = true;
            } else {
                this.f18548l = (short) (this.f18548l + 1);
                new lfirebasecrash(this.f28598a, this.f28599b).j(this.f18554r, this.D);
                i();
                if (this.A) {
                    return;
                }
            }
            String str4 = this.N;
            this.f18559w = str4;
            this.f18560x[0] = str4;
            new propiedadoffline(this.f28598a, this.f28599b).j("GENERAL_CLOUD_STATUS", this.f18560x);
            String str5 = this.f18560x[0];
            this.f18559w = str5;
            this.N = str5;
            if (d0.strcmp("", str5) == 0) {
                this.N = "[]";
            }
            this.O.H(this.N, null);
            if (this.O.Q(this.f18550n) > 0) {
                new SdtClientStorage(this.f28598a, this.f28599b).m("CLOUDFLARE_SHOW", WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                new SdtClientStorage(this.f28598a, this.f28599b).m("CLOUDFLARE_RAY", this.M);
            }
        }
    }

    protected void j() {
        this.P[0] = this.f18561y;
        this.Q[0] = this.f18562z;
        h();
        g();
    }

    public void k(String str, boolean[] zArr, boolean[] zArr2) {
        l(str, zArr, zArr2);
    }

    public void m() {
        this.S = new SdtsdtTokenDevice(this.f28598a, this.f28599b);
        this.T = new SdtsdtTokenDevice(this.f28598a, this.f28599b);
        this.U = new SdtsdtTokenDevice[1];
        this.f18546j = new byte[1];
        this.F = "";
        this.G = "";
        this.H = "";
        this.I = "";
        this.J = "";
        this.f18554r = "";
        this.R = new h2.p(SdtsdtHeader_sdtHeaderItem.class, "sdtHeaderItem", "LaComerApp_PerfHorario", this.f28598a);
        this.K = "";
        this.L = "";
        this.B = "";
        this.M = "";
        this.C = "";
        this.f18551o = new short[1];
        this.f18553q = new int[1];
        this.f18555s = new String[1];
        this.f18556t = new String[1];
        this.f18557u = new String[1];
        this.f18558v = new String[1];
        this.D = "";
        this.N = "";
        this.O = new b0(Short.class, "internal", "");
        this.f18559w = "";
        this.f18560x = new String[1];
        this.f18554r = "lDeviceWarV2";
    }

    protected void n() {
        StringBuilder sb2;
        String str;
        SdtsdtTokenDevice sdtsdtTokenDevice = this.S;
        this.T = sdtsdtTokenDevice;
        this.U[0] = sdtsdtTokenDevice;
        new tokendevicefromstring(this.f28598a, this.f28599b).j(this.E, this.U);
        SdtsdtTokenDevice sdtsdtTokenDevice2 = this.U[0];
        this.T = sdtsdtTokenDevice2;
        this.S = sdtsdtTokenDevice2;
        if (sdtsdtTokenDevice2.getgxTv_SdtsdtTokenDevice_Networktype() == 0) {
            this.f18562z = true;
        } else {
            this.f18546j[0] = this.f18545i;
            this.f18558v[0] = this.F;
            this.f18553q[0] = this.f18552p;
            this.f18557u[0] = this.G;
            new detailfromurl(this.f28598a, this.f28599b).j(this.E, this.f18546j, this.f18558v, this.f18553q, this.f18557u);
            this.f18545i = this.f18546j[0];
            this.F = this.f18558v[0];
            this.f18552p = this.f18553q[0];
            this.G = this.f18557u[0];
            this.H = this.S.getgxTv_SdtsdtTokenDevice_Appbase();
            byte b10 = this.S.getgxTv_SdtsdtTokenDevice_Smartdevicetype();
            this.f18547k = b10;
            this.I = b10 == 1 ? "android" : "ios";
            if (d0.strcmp(this.H, "FRESKO") == 0) {
                sb2 = new StringBuilder();
                str = "gxmetadata/sdplantillahomefresko.";
            } else if (d0.strcmp(this.H, "CITY") == 0) {
                sb2 = new StringBuilder();
                str = "gxmetadata/sdplantillahomecity.";
            } else {
                sb2 = new StringBuilder();
                str = "gxmetadata/sdplantillahome.";
            }
            sb2.append(str);
            sb2.append(d0.trim(this.I));
            sb2.append(".json");
            this.J = sb2.toString();
            new SdtClientStorage(this.f28598a, this.f28599b).l("CLOUDFLARE_SHOW");
            new SdtClientStorage(this.f28598a, this.f28599b).l("CLOUDFLARE_RAY");
            i();
            if (this.A) {
                this.A = true;
                j();
                return;
            }
        }
        j();
    }
}
