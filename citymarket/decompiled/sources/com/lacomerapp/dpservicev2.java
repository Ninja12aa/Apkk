package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.google.api.client.http.HttpMethods;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class dpservicev2 extends y implements b2.g {
    private boolean A;
    private boolean B;
    private boolean C;
    private boolean D;
    private boolean E;
    private boolean F;
    private boolean G;
    private boolean H;
    private boolean I;
    private boolean J;
    private boolean K;
    private String L;
    private String M;
    private String N;
    private String O;
    private String P;
    private String Q;
    private String R;
    private String S;
    private String T;
    private String U;
    private String V;
    private b2.h W;
    private b2.h X;
    private SdtSDTService[] Y;
    private m6.n Z;

    /* renamed from: a0, reason: collision with root package name */
    private String[] f18033a0;

    /* renamed from: b0, reason: collision with root package name */
    private String[] f18034b0;

    /* renamed from: c0, reason: collision with root package name */
    private boolean[] f18035c0;

    /* renamed from: d0, reason: collision with root package name */
    private String[] f18036d0;

    /* renamed from: e0, reason: collision with root package name */
    private boolean[] f18037e0;

    /* renamed from: f0, reason: collision with root package name */
    private String[] f18038f0;

    /* renamed from: g0, reason: collision with root package name */
    private boolean[] f18039g0;

    /* renamed from: h0, reason: collision with root package name */
    private int[] f18040h0;

    /* renamed from: i, reason: collision with root package name */
    private byte f18041i;

    /* renamed from: i0, reason: collision with root package name */
    private boolean[] f18042i0;

    /* renamed from: j, reason: collision with root package name */
    private byte f18043j;

    /* renamed from: j0, reason: collision with root package name */
    private byte[] f18044j0;

    /* renamed from: k, reason: collision with root package name */
    private byte f18045k;

    /* renamed from: k0, reason: collision with root package name */
    private boolean[] f18046k0;

    /* renamed from: l, reason: collision with root package name */
    private byte f18047l;

    /* renamed from: l0, reason: collision with root package name */
    private String[] f18048l0;

    /* renamed from: m, reason: collision with root package name */
    private byte[] f18049m;

    /* renamed from: m0, reason: collision with root package name */
    private boolean[] f18050m0;

    /* renamed from: n, reason: collision with root package name */
    private short f18051n;

    /* renamed from: n0, reason: collision with root package name */
    private short[] f18052n0;

    /* renamed from: o, reason: collision with root package name */
    private short f18053o;

    /* renamed from: o0, reason: collision with root package name */
    private boolean[] f18054o0;

    /* renamed from: p, reason: collision with root package name */
    private short f18055p;

    /* renamed from: p0, reason: collision with root package name */
    private String[] f18056p0;

    /* renamed from: q, reason: collision with root package name */
    private short f18057q;

    /* renamed from: q0, reason: collision with root package name */
    private boolean[] f18058q0;

    /* renamed from: r, reason: collision with root package name */
    private short f18059r;

    /* renamed from: r0, reason: collision with root package name */
    private byte[] f18060r0;

    /* renamed from: s, reason: collision with root package name */
    private short[] f18061s;

    /* renamed from: s0, reason: collision with root package name */
    private boolean[] f18062s0;

    /* renamed from: t, reason: collision with root package name */
    private int f18063t;

    /* renamed from: t0, reason: collision with root package name */
    private byte[] f18064t0;

    /* renamed from: u, reason: collision with root package name */
    private int f18065u;

    /* renamed from: u0, reason: collision with root package name */
    private boolean[] f18066u0;

    /* renamed from: v, reason: collision with root package name */
    private int[] f18067v;

    /* renamed from: v0, reason: collision with root package name */
    private SdtSDTService f18068v0;

    /* renamed from: w, reason: collision with root package name */
    private String f18069w;

    /* renamed from: x, reason: collision with root package name */
    private String[] f18070x;

    /* renamed from: y, reason: collision with root package name */
    private String[] f18071y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f18072z;

    public dpservicev2(int i10) {
        super(i10, new u0(dpservicev2.class), "");
    }

    private void k(String str, String str2, boolean z10, short s10, String str3, short s11, SdtSDTService[] sdtSDTServiceArr) {
        this.L = str;
        this.M = str2;
        this.f18072z = z10;
        this.f18051n = s10;
        this.N = str3;
        this.f18053o = s11;
        this.Y = sdtSDTServiceArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDTService[] sdtSDTServiceArr = {new SdtSDTService()};
        j(hVar.k("Metodo"), hVar.k("ServicioId"), d0.boolval(hVar.k("IsInternal")), (short) d0.lval(hVar.k("Intento")), hVar.k("cpgmName"), (short) d0.lval(hVar.k("LogLevel")), sdtSDTServiceArr);
        b2.d j10 = b2.a.f5233a.j("", "SDTService", null);
        SdtSDTService sdtSDTService = sdtSDTServiceArr[0];
        if (sdtSDTService != null) {
            sdtSDTService.sdttoentity(j10);
        }
        hVar.b("ReturnValue", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.Y[0] = this.f18068v0;
        h();
        g();
    }

    public void j(String str, String str2, boolean z10, short s10, String str3, short s11, SdtSDTService[] sdtSDTServiceArr) {
        k(str, str2, z10, s10, str3, s11, sdtSDTServiceArr);
    }

    public void l() {
        this.f18068v0 = new SdtSDTService(this.f28598a, this.f28599b);
        this.f18033a0 = new String[]{""};
        this.f18034b0 = new String[]{""};
        this.f18035c0 = new boolean[]{false};
        this.f18036d0 = new String[]{""};
        this.f18037e0 = new boolean[]{false};
        this.f18038f0 = new String[]{""};
        this.f18039g0 = new boolean[]{false};
        this.f18040h0 = new int[1];
        this.f18042i0 = new boolean[]{false};
        this.f18044j0 = new byte[1];
        this.f18046k0 = new boolean[]{false};
        this.f18048l0 = new String[]{""};
        this.f18050m0 = new boolean[]{false};
        this.f18052n0 = new short[1];
        this.f18054o0 = new boolean[]{false};
        this.f18056p0 = new String[]{""};
        this.f18058q0 = new boolean[]{false};
        this.f18060r0 = new byte[1];
        this.f18062s0 = new boolean[]{false};
        this.f18064t0 = new byte[1];
        this.f18066u0 = new boolean[]{false};
        this.O = "";
        this.P = "";
        this.Q = "";
        this.R = "";
        this.S = "";
        this.T = "";
        this.f18061s = new short[1];
        this.U = "";
        this.f18069w = "";
        this.V = "";
        this.f18070x = new String[1];
        this.f18067v = new int[1];
        this.f18049m = new byte[1];
        this.f18071y = new String[1];
        this.Z = new m6.f(this.f28599b, this.f28598a, new a(), new Object[]{new Object[]{this.f18033a0, this.f18034b0, this.f18035c0, this.f18036d0, this.f18037e0, this.f18038f0, this.f18039g0, this.f18040h0, this.f18042i0, this.f18044j0, this.f18046k0, this.f18048l0, this.f18050m0, this.f18052n0, this.f18054o0, this.f18056p0, this.f18058q0, this.f18060r0, this.f18062s0, this.f18064t0, this.f18066u0}});
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void m() {
        SdtSDTService sdtSDTService;
        String str;
        SdtSDTService sdtSDTService2;
        int i10;
        SdtSDTService sdtSDTService3;
        byte b10;
        SdtSDTService sdtSDTService4;
        String upper;
        SdtSDTService sdtSDTService5;
        String str2;
        SdtSDTService sdtSDTService6;
        short s10;
        this.Z.f(0, new Object[]{this.M});
        if (this.Z.a(0) != 101) {
            this.O = this.f18033a0[0];
            this.P = this.f18034b0[0];
            this.A = this.f18035c0[0];
            this.Q = this.f18036d0[0];
            this.B = this.f18037e0[0];
            this.R = this.f18038f0[0];
            this.C = this.f18039g0[0];
            this.f18063t = this.f18040h0[0];
            this.D = this.f18042i0[0];
            this.f18041i = this.f18044j0[0];
            this.E = this.f18046k0[0];
            this.S = this.f18048l0[0];
            this.F = this.f18050m0[0];
            this.f18055p = this.f18052n0[0];
            this.G = this.f18054o0[0];
            this.T = this.f18056p0[0];
            this.H = this.f18058q0[0];
            this.f18043j = this.f18060r0[0];
            this.I = this.f18062s0[0];
            this.f18045k = this.f18064t0[0];
            this.J = this.f18066u0[0];
            short s11 = this.f18057q;
            this.f18059r = s11;
            this.f18061s[0] = s11;
            new lentorno_001(this.f28598a, this.f28599b).j(this.f18061s);
            short s12 = this.f18061s[0];
            this.f18059r = s12;
            this.f18057q = s12;
            if (d0.strSearch(this.P, "FORCE_", 1) == 1) {
                this.K = true;
            } else {
                this.K = false;
            }
            if (this.f18072z && this.f18057q == 4 && !this.K) {
                this.f18069w = this.U;
                b2.h m10 = b2.a.f5233a.m();
                this.W = m10;
                m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("IP_SERVER_INTERNALv2"));
                this.f18070x[0] = this.f18069w;
                b2.h c10 = b2.a.f5233a.c("mobile.lpropiedad", this.W);
                this.X = c10;
                if (c10 != null) {
                    this.f18069w = c10.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                }
                this.U = this.f18069w;
            }
            if (this.f18072z && this.f18057q == 4 && !this.K) {
                this.U = d0.strcmp("", this.U) == 0 ? "10.2.4.220|80|0" : this.U;
            } else {
                this.U = "";
            }
            if (this.f18072z && this.f18057q == 4 && !this.K) {
                String str3 = this.U;
                this.f18069w = str3;
                this.f18070x[0] = this.V;
                this.f18067v[0] = this.f18065u;
                this.f18049m[0] = this.f18047l;
                this.f18071y[0] = str3;
                new ipservertoipsecureport(this.f28598a, this.f28599b).j(this.U, this.f18070x, this.f18067v, this.f18049m, this.f18071y);
                this.V = this.f18070x[0];
                this.f18065u = this.f18067v[0];
                this.f18047l = this.f18049m[0];
                String str4 = this.f18071y[0];
                this.f18069w = str4;
                this.U = str4;
            } else {
                this.U = "";
            }
            if (this.f18072z && this.f18057q == 4 && !this.K) {
                sdtSDTService = this.f18068v0;
                str = this.V;
            } else {
                sdtSDTService = this.f18068v0;
                str = this.Q;
            }
            sdtSDTService.setgxTv_SdtSDTService_Serviciohost(str);
            this.f18068v0.setgxTv_SdtSDTService_Serviciobaseurl(d0.trim(this.R));
            if (this.f18072z && this.f18057q == 4 && !this.K) {
                sdtSDTService2 = this.f18068v0;
                i10 = this.f18065u;
            } else {
                sdtSDTService2 = this.f18068v0;
                i10 = this.f18063t;
            }
            sdtSDTService2.setgxTv_SdtSDTService_Servicioport(i10);
            if (this.f18072z && this.f18057q == 4 && !this.K) {
                sdtSDTService3 = this.f18068v0;
                b10 = this.f18047l;
            } else {
                sdtSDTService3 = this.f18068v0;
                b10 = this.f18041i;
            }
            sdtSDTService3.setgxTv_SdtSDTService_Serviciosecure(b10);
            this.f18068v0.setgxTv_SdtSDTService_Servicioname(this.S);
            short s13 = this.f18055p;
            if (s13 == 0) {
                this.f18068v0.setgxTv_SdtSDTService_Serviciotimeout((short) 10);
            } else {
                this.f18068v0.setgxTv_SdtSDTService_Serviciotimeout(s13);
            }
            this.f18068v0.setgxTv_SdtSDTService_Servicioid(this.O);
            if (d0.strcmp("", this.L) == 0) {
                sdtSDTService4 = this.f18068v0;
                upper = HttpMethods.GET;
            } else {
                sdtSDTService4 = this.f18068v0;
                upper = d0.upper(this.L);
            }
            sdtSDTService4.setgxTv_SdtSDTService_Serviciometodo(upper);
            if (this.f18057q == 4) {
                this.f18068v0.setgxTv_SdtSDTService_Servicioforce(this.f18072z && !this.K);
            } else {
                this.f18068v0.setgxTv_SdtSDTService_Servicioforce(false);
            }
            if (d0.strcmp(d0.trim(d0.upper(this.T)), "ISO_8859_1") == 0) {
                sdtSDTService5 = this.f18068v0;
                str2 = "ISO-8859-1";
            } else if (d0.strcmp(d0.trim(d0.upper(this.T)), "ISO_8859_2") == 0) {
                sdtSDTService5 = this.f18068v0;
                str2 = "ISO-8859-2";
            } else if (d0.strcmp(d0.trim(d0.upper(this.T)), "ISO_8859_3") == 0) {
                sdtSDTService5 = this.f18068v0;
                str2 = "ISO-8859-3";
            } else if (d0.strcmp(d0.trim(d0.upper(this.T)), "ISO_8859_4") == 0) {
                sdtSDTService5 = this.f18068v0;
                str2 = "ISO-8859-4";
            } else if (d0.strcmp(d0.trim(d0.upper(this.T)), "UTF_8") == 0) {
                sdtSDTService5 = this.f18068v0;
                str2 = "UTF-8";
            } else {
                this.f18068v0.setgxTv_SdtSDTService_Serviciourlencoding("");
                if (this.f18043j == 1 || (!this.K && this.f18072z)) {
                    this.f18068v0.setgxTv_SdtSDTService_Serviciourlencode(false);
                } else {
                    this.f18068v0.setgxTv_SdtSDTService_Serviciourlencode(true);
                }
                if (this.f18045k != 1) {
                    this.f18068v0.setgxTv_SdtSDTService_Servicioautenticabasic(true);
                } else {
                    this.f18068v0.setgxTv_SdtSDTService_Servicioautenticabasic(false);
                }
                this.f18068v0.setgxTv_SdtSDTService_Intento(this.f18051n);
                this.f18068v0.setgxTv_SdtSDTService_Serviciolog(this.N);
                if (this.f18051n != 0) {
                    sdtSDTService6 = this.f18068v0;
                    s10 = this.f18053o;
                } else {
                    sdtSDTService6 = this.f18068v0;
                    s10 = 20;
                }
                sdtSDTService6.setgxTv_SdtSDTService_Serviciologlevel(s10);
            }
            sdtSDTService5.setgxTv_SdtSDTService_Serviciourlencoding(str2);
            if (this.f18043j == 1) {
            }
            this.f18068v0.setgxTv_SdtSDTService_Serviciourlencode(false);
            if (this.f18045k != 1) {
            }
            this.f18068v0.setgxTv_SdtSDTService_Intento(this.f18051n);
            this.f18068v0.setgxTv_SdtSDTService_Serviciolog(this.N);
            if (this.f18051n != 0) {
            }
            sdtSDTService6.setgxTv_SdtSDTService_Serviciologlevel(s10);
        }
        this.Z.c(0);
        i();
    }

    public dpservicev2(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
