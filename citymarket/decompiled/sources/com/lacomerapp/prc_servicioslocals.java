package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.b0;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class prc_servicioslocals extends y implements b2.g {
    private String A;
    private String B;
    private String C;
    private String D;
    private String E;
    private String F;
    private String G;
    private b2.h H;
    private b2.h I;
    private h2.p[] J;
    private m6.n K;
    private String[] L;
    private String[] M;
    private boolean[] N;
    private String[] O;
    private boolean[] P;
    private String[] Q;
    private boolean[] R;
    private int[] S;
    private boolean[] T;
    private byte[] U;
    private boolean[] V;
    private String[] W;
    private boolean[] X;
    private short[] Y;
    private boolean[] Z;

    /* renamed from: a0, reason: collision with root package name */
    private byte[] f19520a0;

    /* renamed from: b0, reason: collision with root package name */
    private boolean[] f19521b0;

    /* renamed from: c0, reason: collision with root package name */
    private byte[] f19522c0;

    /* renamed from: d0, reason: collision with root package name */
    private boolean[] f19523d0;

    /* renamed from: e0, reason: collision with root package name */
    private String[] f19524e0;

    /* renamed from: f0, reason: collision with root package name */
    private boolean[] f19525f0;

    /* renamed from: g0, reason: collision with root package name */
    private String[] f19526g0;

    /* renamed from: h0, reason: collision with root package name */
    private boolean[] f19527h0;

    /* renamed from: i, reason: collision with root package name */
    private byte f19528i;

    /* renamed from: i0, reason: collision with root package name */
    private b0 f19529i0;

    /* renamed from: j, reason: collision with root package name */
    private byte f19530j;

    /* renamed from: j0, reason: collision with root package name */
    private h2.p f19531j0;

    /* renamed from: k, reason: collision with root package name */
    private byte f19532k;

    /* renamed from: k0, reason: collision with root package name */
    private SdtSDTService f19533k0;

    /* renamed from: l, reason: collision with root package name */
    private short f19534l;

    /* renamed from: m, reason: collision with root package name */
    private int f19535m;

    /* renamed from: n, reason: collision with root package name */
    private String f19536n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f19537o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f19538p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f19539q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f19540r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f19541s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f19542t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f19543u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f19544v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f19545w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f19546x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f19547y;

    /* renamed from: z, reason: collision with root package name */
    private String f19548z;

    public prc_servicioslocals(int i10) {
        super(i10, new u0(prc_servicioslocals.class), "");
    }

    private void k(b0 b0Var, h2.p[] pVarArr) {
        this.f19529i0 = b0Var;
        this.J = pVarArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        b0 b0Var = new b0(String.class, "internal", "");
        h2.p[] pVarArr = {new h2.p(SdtSDTService.class, "SDTService", "LaComerApp_PerfHorario", this.f28598a)};
        b0Var.fromJSonString(hVar.k("ServicioIds"));
        j(b0Var, pVarArr);
        b2.e f10 = b2.a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                SdtSDTService sdtSDTService = (SdtSDTService) pVarArr[0].elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTService", null, f10);
                sdtSDTService.sdttoentity(b10);
                f10.l(b10);
            }
        }
        hVar.b("SDTServices", f10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.J[0] = this.f19531j0;
        h();
        g();
    }

    public void j(b0 b0Var, h2.p[] pVarArr) {
        k(b0Var, pVarArr);
    }

    public void l() {
        this.f19531j0 = new h2.p(SdtSDTService.class, "SDTService", "LaComerApp_PerfHorario", this.f28598a);
        this.f19548z = "";
        this.L = new String[]{""};
        this.M = new String[]{""};
        this.N = new boolean[]{false};
        this.O = new String[]{""};
        this.P = new boolean[]{false};
        this.Q = new String[]{""};
        this.R = new boolean[]{false};
        this.S = new int[1];
        this.T = new boolean[]{false};
        this.U = new byte[1];
        this.V = new boolean[]{false};
        this.W = new String[]{""};
        this.X = new boolean[]{false};
        this.Y = new short[1];
        this.Z = new boolean[]{false};
        this.f19520a0 = new byte[1];
        this.f19521b0 = new boolean[]{false};
        this.f19522c0 = new byte[1];
        this.f19523d0 = new boolean[]{false};
        this.f19524e0 = new String[]{""};
        this.f19525f0 = new boolean[]{false};
        this.f19526g0 = new String[]{""};
        this.f19527h0 = new boolean[]{false};
        this.A = "";
        this.B = "";
        this.C = "";
        this.D = "";
        this.E = "";
        this.F = "";
        this.f19533k0 = new SdtSDTService(this.f28598a, this.f28599b);
        this.G = "";
        this.f19536n = "";
        this.K = new m6.f(this.f28599b, this.f28598a, new m(), new Object[]{new Object[]{this.L, this.M, this.N, this.O, this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.f19520a0, this.f19521b0, this.f19522c0, this.f19523d0, this.f19524e0, this.f19525f0, this.f19526g0, this.f19527h0}});
        this.f19536n = "prc_ServiciosLocals";
    }

    protected void m() {
        this.f19531j0 = new h2.p(SdtSDTService.class, "SDTService", "LaComerApp_PerfHorario", this.f28598a);
        this.K.g(0, new Object[]{new Object[]{this.f19548z, this.f19529i0}, new int[]{7}});
        this.K.b(0);
        while (this.K.a(0) != 101) {
            this.f19548z = this.L[0];
            this.A = this.M[0];
            this.f19537o = this.N[0];
            this.B = this.O[0];
            this.f19538p = this.P[0];
            this.C = this.Q[0];
            this.f19539q = this.R[0];
            this.f19535m = this.S[0];
            this.f19540r = this.T[0];
            this.f19528i = this.U[0];
            this.f19541s = this.V[0];
            this.D = this.W[0];
            this.f19542t = this.X[0];
            this.f19534l = this.Y[0];
            this.f19543u = this.Z[0];
            this.f19530j = this.f19520a0[0];
            this.f19544v = this.f19521b0[0];
            this.f19532k = this.f19522c0[0];
            this.f19545w = this.f19523d0[0];
            this.E = this.f19524e0[0];
            this.f19546x = this.f19525f0[0];
            this.F = this.f19526g0[0];
            this.f19547y = this.f19527h0[0];
            SdtSDTService sdtSDTService = new SdtSDTService(this.f28598a, this.f28599b);
            this.f19533k0 = sdtSDTService;
            sdtSDTService.setgxTv_SdtSDTService_Servicioid(this.f19548z);
            this.f19533k0.setgxTv_SdtSDTService_Serviciodescripcion(this.A);
            this.f19533k0.setgxTv_SdtSDTService_Serviciohost(this.B);
            this.f19533k0.setgxTv_SdtSDTService_Serviciobaseurl(this.C);
            this.f19533k0.setgxTv_SdtSDTService_Servicioport(this.f19535m);
            this.f19533k0.setgxTv_SdtSDTService_Serviciosecure(this.f19528i);
            this.f19533k0.setgxTv_SdtSDTService_Servicioname(this.D);
            this.f19533k0.setgxTv_SdtSDTService_Serviciotimeout(this.f19534l);
            this.f19533k0.setgxTv_SdtSDTService_Servicioauthentication(this.f19530j);
            this.f19533k0.setgxTv_SdtSDTService_Servicioauthenticationmetod(this.f19532k);
            this.f19533k0.setgxTv_SdtSDTService_Servicioauthenticationuser(this.E);
            this.f19533k0.setgxTv_SdtSDTService_Servicioauthenticationpassword(this.F);
            this.f19531j0.l(this.f19533k0, 0);
            this.K.e(0);
        }
        this.K.c(0);
        this.G = this.f19531j0.Z(false);
        if (this.f19531j0.size() != this.f19529i0.size()) {
            b2.h m10 = b2.a.f5233a.m();
            this.H = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f19536n));
            this.H.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim("No se encontro en tabla de [Servicios], un servicio especifico de los ids: " + this.f19529i0.Z(false)));
            this.I = b2.a.f5233a.c("log_guarda_error", this.H);
        }
        this.f19531j0.U("ServicioId");
        i();
    }
}
