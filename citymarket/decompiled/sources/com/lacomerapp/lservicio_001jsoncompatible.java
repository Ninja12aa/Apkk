package com.lacomerapp;

import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class lservicio_001jsoncompatible extends y implements b2.g {
    private String[] A;
    private boolean[] B;
    private String[] C;
    private boolean[] D;
    private int[] E;
    private boolean[] F;
    private byte[] G;
    private boolean[] H;
    private short[] I;
    private boolean[] J;
    private SdtSDTService K;

    /* renamed from: i, reason: collision with root package name */
    private byte f18770i;

    /* renamed from: j, reason: collision with root package name */
    private short f18771j;

    /* renamed from: k, reason: collision with root package name */
    private int f18772k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f18773l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f18774m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f18775n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f18776o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f18777p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f18778q;

    /* renamed from: r, reason: collision with root package name */
    private String f18779r;

    /* renamed from: s, reason: collision with root package name */
    private String f18780s;

    /* renamed from: t, reason: collision with root package name */
    private String f18781t;

    /* renamed from: u, reason: collision with root package name */
    private String f18782u;

    /* renamed from: v, reason: collision with root package name */
    private SdtSDTService[] f18783v;

    /* renamed from: w, reason: collision with root package name */
    private m6.n f18784w;

    /* renamed from: x, reason: collision with root package name */
    private String[] f18785x;

    /* renamed from: y, reason: collision with root package name */
    private String[] f18786y;

    /* renamed from: z, reason: collision with root package name */
    private boolean[] f18787z;

    public lservicio_001jsoncompatible(int i10) {
        super(i10, new u0(lservicio_001jsoncompatible.class), "");
    }

    private void k(String str, SdtSDTService[] sdtSDTServiceArr) {
        this.f18779r = str;
        this.f18783v = sdtSDTServiceArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDTService[] sdtSDTServiceArr = {new SdtSDTService()};
        j(hVar.k("ServicioId"), sdtSDTServiceArr);
        b2.d j10 = b2.a.f5233a.j("", "SDTService", null);
        SdtSDTService sdtSDTService = sdtSDTServiceArr[0];
        if (sdtSDTService != null) {
            sdtSDTService.sdttoentity(j10);
        }
        hVar.b("sdtService", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f18783v[0] = this.K;
        h();
        g();
    }

    public void j(String str, SdtSDTService[] sdtSDTServiceArr) {
        k(str, sdtSDTServiceArr);
    }

    public void l() {
        this.K = new SdtSDTService(this.f28598a, this.f28599b);
        this.f18785x = new String[]{""};
        this.f18786y = new String[]{""};
        this.f18787z = new boolean[]{false};
        this.A = new String[]{""};
        this.B = new boolean[]{false};
        this.C = new String[]{""};
        this.D = new boolean[]{false};
        this.E = new int[1];
        this.F = new boolean[]{false};
        this.G = new byte[1];
        this.H = new boolean[]{false};
        this.I = new short[1];
        this.J = new boolean[]{false};
        this.f18780s = "";
        this.f18781t = "";
        this.f18782u = "";
        this.f18784w = new m6.f(this.f28599b, this.f28598a, new i(), new Object[]{new Object[]{this.f18785x, this.f18786y, this.f18787z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J}});
    }

    protected void m() {
        this.f18784w.f(0, new Object[]{this.f18779r});
        if (this.f18784w.a(0) != 101) {
            String str = this.f18786y[0];
            this.f18780s = str;
            this.f18773l = this.f18787z[0];
            this.f18781t = this.A[0];
            this.f18774m = this.B[0];
            this.f18782u = this.C[0];
            this.f18775n = this.D[0];
            this.f18772k = this.E[0];
            this.f18776o = this.F[0];
            this.f18770i = this.G[0];
            this.f18777p = this.H[0];
            this.f18771j = this.I[0];
            this.f18778q = this.J[0];
            this.K.setgxTv_SdtSDTService_Serviciobaseurl(str);
            this.K.setgxTv_SdtSDTService_Serviciohost(this.f18781t);
            this.K.setgxTv_SdtSDTService_Servicioid(this.f18779r);
            this.K.setgxTv_SdtSDTService_Servicioname(this.f18782u);
            this.K.setgxTv_SdtSDTService_Servicioport(this.f18772k);
            this.K.setgxTv_SdtSDTService_Serviciosecure(this.f18770i);
            SdtSDTService sdtSDTService = this.K;
            short s10 = this.f18771j;
            if (s10 == 0) {
                s10 = 15;
            }
            sdtSDTService.setgxTv_SdtSDTService_Serviciotimeout(s10);
        }
        this.f18784w.c(0);
        i();
    }

    public lservicio_001jsoncompatible(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
