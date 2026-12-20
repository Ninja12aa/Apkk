package com.lacomerapp;

import com.lacomerapp.mobile.servicehttp;
import h2.b0;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class ldevicewar extends y implements b2.g {
    private String A;
    private String B;
    private String C;
    private String D;
    private String E;
    private String F;
    private String G;
    private String H;
    private String I;
    private boolean[] J;
    private v6.n K;
    private v6.n[] L;
    private b0 M;
    private SdtSDTService N;

    /* renamed from: i, reason: collision with root package name */
    private byte f18527i;

    /* renamed from: j, reason: collision with root package name */
    private byte[] f18528j;

    /* renamed from: k, reason: collision with root package name */
    private short f18529k;

    /* renamed from: l, reason: collision with root package name */
    private short f18530l;

    /* renamed from: m, reason: collision with root package name */
    private short f18531m;

    /* renamed from: n, reason: collision with root package name */
    private short[] f18532n;

    /* renamed from: o, reason: collision with root package name */
    private short f18533o;

    /* renamed from: p, reason: collision with root package name */
    private int f18534p;

    /* renamed from: q, reason: collision with root package name */
    private int[] f18535q;

    /* renamed from: r, reason: collision with root package name */
    private String f18536r;

    /* renamed from: s, reason: collision with root package name */
    private String[] f18537s;

    /* renamed from: t, reason: collision with root package name */
    private String[] f18538t;

    /* renamed from: u, reason: collision with root package name */
    private String[] f18539u;

    /* renamed from: v, reason: collision with root package name */
    private String[] f18540v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f18541w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f18542x;

    /* renamed from: y, reason: collision with root package name */
    private String f18543y;

    /* renamed from: z, reason: collision with root package name */
    private String f18544z;

    public ldevicewar(int i10) {
        super(i10, new u0(ldevicewar.class), "");
    }

    private void l(String str, String str2, byte b10, String str3, boolean[] zArr) {
        this.A = str;
        this.B = str2;
        this.f18527i = b10;
        this.C = str3;
        this.J = zArr;
        m();
        n();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        boolean[] zArr = {false};
        k(hVar.k("autbinw"), hVar.k("AppBase"), (byte) d0.lval(hVar.k("deviceType")), hVar.k("ApplicationServerURL"), zArr);
        hVar.b("ExisteWAR", d0.trim(d0.booltostr(zArr[0])));
        return true;
    }

    protected void h() {
    }

    public void i() {
        this.f18542x = false;
        if (this.f18530l <= 1) {
            SdtSDTService sdtSDTService = new SdtSDTService(this.f28598a, this.f28599b);
            this.N = sdtSDTService;
            sdtSDTService.setgxTv_SdtSDTService_Servicioid("VALIDAWAR");
            this.N.setgxTv_SdtSDTService_Intento(this.f18530l);
            this.N.setgxTv_SdtSDTService_Serviciologlevel((short) (this.f18530l > 0 ? 5 : 0));
            this.N.setgxTv_SdtSDTService_Servicioport(this.f18534p);
            this.N.setgxTv_SdtSDTService_Serviciosecure((byte) this.f18529k);
            if (this.f18529k == 1 && this.f18534p == 0) {
                this.N.setgxTv_SdtSDTService_Servicioport(443);
            }
            this.N.setgxTv_SdtSDTService_Serviciohost(this.D);
            this.N.setgxTv_SdtSDTService_Serviciobaseurl(this.E);
            this.N.setgxTv_SdtSDTService_Serviciotimeout((short) 4);
            this.N.setgxTv_SdtSDTService_Serviciolog(this.f18536r);
            this.N.setgxTv_SdtSDTService_Serviciourl(this.G);
            this.N.setgxTv_SdtSDTService_Servicioautbinw(this.A);
            this.N.setgxTv_SdtSDTService_Isoff(true);
            this.f18532n[0] = this.f18531m;
            this.f18537s[0] = this.H;
            this.f18535q[0] = this.f18533o;
            this.f18538t[0] = this.I;
            this.f18539u[0] = this.f18543y;
            this.L[0] = this.K;
            this.f18540v[0] = this.f18544z;
            new servicehttp(this.f28598a, this.f28599b).j(this.N, false, false, this.M, this.f18532n, this.f18537s, this.f18535q, this.f18538t, this.f18539u, this.L, this.f18540v);
            short s10 = this.f18532n[0];
            this.f18531m = s10;
            this.H = this.f18537s[0];
            short s11 = (short) this.f18535q[0];
            this.f18533o = s11;
            this.I = this.f18538t[0];
            this.f18543y = this.f18539u[0];
            this.K = this.L[0];
            this.f18544z = this.f18540v[0];
            if (s10 == 0 && s11 == 200) {
                this.f18541w = true;
            } else {
                if (s10 == 0 && s11 == 404) {
                    return;
                }
                this.f18530l = (short) (this.f18530l + 1);
                i();
            }
        }
    }

    protected void j() {
        this.J[0] = this.f18541w;
        h();
        g();
    }

    public void k(String str, String str2, byte b10, String str3, boolean[] zArr) {
        l(str, str2, b10, str3, zArr);
    }

    public void m() {
        this.f18528j = new byte[1];
        this.D = "";
        this.E = "";
        this.F = "";
        this.G = "";
        this.N = new SdtSDTService(this.f28598a, this.f28599b);
        this.f18536r = "";
        this.M = new b0(String.class, "internal", "");
        this.f18532n = new short[1];
        this.H = "";
        this.f18537s = new String[1];
        this.f18535q = new int[1];
        this.I = "";
        this.f18538t = new String[1];
        this.f18543y = "";
        this.f18539u = new String[1];
        this.K = new v6.n();
        this.L = new v6.n[1];
        this.f18544z = "";
        this.f18540v = new String[1];
        this.f18536r = "lDeviceWar";
    }

    protected void n() {
        StringBuilder sb2;
        String str;
        this.f18528j[0] = (byte) this.f18529k;
        this.f18538t[0] = this.D;
        this.f18535q[0] = this.f18534p;
        this.f18537s[0] = this.E;
        new detailfromurl(this.f28598a, this.f28599b).j(this.A, this.f18528j, this.f18538t, this.f18535q, this.f18537s);
        this.f18529k = this.f18528j[0];
        this.D = this.f18538t[0];
        this.f18534p = this.f18535q[0];
        this.E = this.f18537s[0];
        this.F = this.f18527i == 1 ? "android" : "ios";
        if (d0.strcmp(this.B, "FRESKO") == 0) {
            sb2 = new StringBuilder();
            str = "gxmetadata/sdplantillahomefresko.";
        } else if (d0.strcmp(this.B, "CITY") == 0) {
            sb2 = new StringBuilder();
            str = "gxmetadata/sdplantillahomecity.";
        } else {
            sb2 = new StringBuilder();
            str = "gxmetadata/sdplantillahome.";
        }
        sb2.append(str);
        sb2.append(d0.trim(this.F));
        sb2.append(".json");
        this.G = sb2.toString();
        i();
        j();
    }
}
