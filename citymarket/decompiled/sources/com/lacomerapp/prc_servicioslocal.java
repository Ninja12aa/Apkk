package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class prc_servicioslocal extends y implements b2.g {
    private String A;
    private String B;
    private String C;
    private String D;
    private String E;
    private String F;
    private String G;
    private String H;
    private String I;
    private b2.h J;
    private b2.h K;
    private String[] L;
    private m6.n M;
    private String[] N;
    private String[] O;
    private boolean[] P;
    private String[] Q;
    private boolean[] R;
    private String[] S;
    private boolean[] T;
    private int[] U;
    private boolean[] V;
    private byte[] W;
    private boolean[] X;
    private String[] Y;
    private boolean[] Z;

    /* renamed from: a0, reason: collision with root package name */
    private short[] f19491a0;

    /* renamed from: b0, reason: collision with root package name */
    private boolean[] f19492b0;

    /* renamed from: c0, reason: collision with root package name */
    private byte[] f19493c0;

    /* renamed from: d0, reason: collision with root package name */
    private boolean[] f19494d0;

    /* renamed from: e0, reason: collision with root package name */
    private byte[] f19495e0;

    /* renamed from: f0, reason: collision with root package name */
    private boolean[] f19496f0;

    /* renamed from: g0, reason: collision with root package name */
    private String[] f19497g0;

    /* renamed from: h0, reason: collision with root package name */
    private boolean[] f19498h0;

    /* renamed from: i, reason: collision with root package name */
    private byte f19499i;

    /* renamed from: i0, reason: collision with root package name */
    private String[] f19500i0;

    /* renamed from: j, reason: collision with root package name */
    private byte f19501j;

    /* renamed from: j0, reason: collision with root package name */
    private boolean[] f19502j0;

    /* renamed from: k, reason: collision with root package name */
    private byte f19503k;

    /* renamed from: k0, reason: collision with root package name */
    private SdtSDTService f19504k0;

    /* renamed from: l, reason: collision with root package name */
    private short f19505l;

    /* renamed from: m, reason: collision with root package name */
    private short f19506m;

    /* renamed from: n, reason: collision with root package name */
    private int f19507n;

    /* renamed from: o, reason: collision with root package name */
    private String f19508o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f19509p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f19510q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f19511r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f19512s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f19513t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f19514u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f19515v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f19516w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f19517x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f19518y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f19519z;

    public prc_servicioslocal(int i10) {
        super(i10, new u0(prc_servicioslocal.class), "");
    }

    private void k(String str, String[] strArr) {
        this.A = str;
        this.L = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        j(hVar.k("ServicioId"), strArr);
        hVar.b("ServicioJSON", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.L[0] = this.B;
        h();
        g();
    }

    public void j(String str, String[] strArr) {
        k(str, strArr);
    }

    public void l() {
        this.B = "";
        this.f19504k0 = new SdtSDTService(this.f28598a, this.f28599b);
        this.N = new String[]{""};
        this.O = new String[]{""};
        this.P = new boolean[]{false};
        this.Q = new String[]{""};
        this.R = new boolean[]{false};
        this.S = new String[]{""};
        this.T = new boolean[]{false};
        this.U = new int[1];
        this.V = new boolean[]{false};
        this.W = new byte[1];
        this.X = new boolean[]{false};
        this.Y = new String[]{""};
        this.Z = new boolean[]{false};
        this.f19491a0 = new short[1];
        this.f19492b0 = new boolean[]{false};
        this.f19493c0 = new byte[1];
        this.f19494d0 = new boolean[]{false};
        this.f19495e0 = new byte[1];
        this.f19496f0 = new boolean[]{false};
        this.f19497g0 = new String[]{""};
        this.f19498h0 = new boolean[]{false};
        this.f19500i0 = new String[]{""};
        this.f19502j0 = new boolean[]{false};
        this.C = "";
        this.D = "";
        this.E = "";
        this.F = "";
        this.G = "";
        this.H = "";
        this.I = "";
        this.f19508o = "";
        this.M = new m6.f(this.f28599b, this.f28598a, new l(), new Object[]{new Object[]{this.N, this.O, this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.f19491a0, this.f19492b0, this.f19493c0, this.f19494d0, this.f19495e0, this.f19496f0, this.f19497g0, this.f19498h0, this.f19500i0, this.f19502j0}});
        this.f19508o = "prc_ServiciosLocal";
    }

    protected void m() {
        this.f19504k0 = new SdtSDTService(this.f28598a, this.f28599b);
        this.M.f(0, new Object[]{this.A});
        if (this.M.a(0) != 101) {
            String str = this.N[0];
            this.C = str;
            this.D = this.O[0];
            this.f19509p = this.P[0];
            this.E = this.Q[0];
            this.f19510q = this.R[0];
            this.F = this.S[0];
            this.f19511r = this.T[0];
            this.f19507n = this.U[0];
            this.f19512s = this.V[0];
            this.f19499i = this.W[0];
            this.f19513t = this.X[0];
            this.G = this.Y[0];
            this.f19514u = this.Z[0];
            this.f19505l = this.f19491a0[0];
            this.f19515v = this.f19492b0[0];
            this.f19501j = this.f19493c0[0];
            this.f19516w = this.f19494d0[0];
            this.f19503k = this.f19495e0[0];
            this.f19517x = this.f19496f0[0];
            this.H = this.f19497g0[0];
            this.f19518y = this.f19498h0[0];
            this.I = this.f19500i0[0];
            this.f19519z = this.f19502j0[0];
            this.f19504k0.setgxTv_SdtSDTService_Servicioid(str);
            this.f19504k0.setgxTv_SdtSDTService_Serviciodescripcion(this.D);
            this.f19504k0.setgxTv_SdtSDTService_Serviciohost(this.E);
            this.f19504k0.setgxTv_SdtSDTService_Serviciobaseurl(this.F);
            this.f19504k0.setgxTv_SdtSDTService_Servicioport(this.f19507n);
            this.f19504k0.setgxTv_SdtSDTService_Serviciosecure(this.f19499i);
            this.f19504k0.setgxTv_SdtSDTService_Servicioname(this.G);
            this.f19504k0.setgxTv_SdtSDTService_Serviciotimeout(this.f19505l);
            this.f19504k0.setgxTv_SdtSDTService_Servicioauthentication(this.f19501j);
            this.f19504k0.setgxTv_SdtSDTService_Servicioauthenticationmetod(this.f19503k);
            this.f19504k0.setgxTv_SdtSDTService_Servicioauthenticationuser(this.H);
            this.f19504k0.setgxTv_SdtSDTService_Servicioauthenticationpassword(this.I);
        }
        this.M.c(0);
        this.B = this.f19504k0.toJSonString(false, true);
        if (d0.strcmp("", this.f19504k0.getgxTv_SdtSDTService_Servicioid()) == 0) {
            this.f19506m = (short) 95;
            b2.h m10 = b2.a.f5233a.m();
            this.J = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f19508o));
            this.J.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim("No se encontro en tabla de [Servicios], servicio: " + this.A));
            this.K = b2.a.f5233a.c("log_guarda_error", this.J);
        }
        i();
    }

    public prc_servicioslocal(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
