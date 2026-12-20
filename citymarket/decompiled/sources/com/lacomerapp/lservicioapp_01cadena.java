package com.lacomerapp;

import com.genexuscore.genexus.common.SdtLog;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class lservicioapp_01cadena extends y implements b2.g {
    private String A;
    private String B;
    private SdtSDTService C;
    private String[] D;
    private m6.n E;
    private String[] F;
    private String[] G;
    private boolean[] H;
    private String[] I;
    private boolean[] J;
    private byte[] K;
    private boolean[] L;
    private int[] M;
    private boolean[] N;
    private short[] O;
    private boolean[] P;
    private String[] Q;
    private boolean[] R;

    /* renamed from: i, reason: collision with root package name */
    private byte f18788i;

    /* renamed from: j, reason: collision with root package name */
    private byte f18789j;

    /* renamed from: k, reason: collision with root package name */
    private short f18790k;

    /* renamed from: l, reason: collision with root package name */
    private int f18791l;

    /* renamed from: m, reason: collision with root package name */
    private String f18792m;

    /* renamed from: n, reason: collision with root package name */
    private String[] f18793n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f18794o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f18795p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f18796q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f18797r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f18798s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f18799t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f18800u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f18801v;

    /* renamed from: w, reason: collision with root package name */
    private String f18802w;

    /* renamed from: x, reason: collision with root package name */
    private String f18803x;

    /* renamed from: y, reason: collision with root package name */
    private String f18804y;

    /* renamed from: z, reason: collision with root package name */
    private String f18805z;

    public lservicioapp_01cadena(int i10) {
        super(i10, new u0(lservicioapp_01cadena.class), "");
    }

    private void k(String str, boolean z10, String[] strArr) {
        this.f18802w = str;
        this.f18794o = z10;
        this.D = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        j(hVar.k("ServicioId"), d0.boolval(hVar.k("IsEncript")), strArr);
        hVar.b("Json", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.D[0] = this.f18803x;
        h();
        g();
    }

    public void j(String str, boolean z10, String[] strArr) {
        k(str, z10, strArr);
    }

    public void l() {
        this.f18803x = "";
        this.F = new String[]{""};
        this.G = new String[]{""};
        this.H = new boolean[]{false};
        this.I = new String[]{""};
        this.J = new boolean[]{false};
        this.K = new byte[1];
        this.L = new boolean[]{false};
        this.M = new int[1];
        this.N = new boolean[]{false};
        this.O = new short[1];
        this.P = new boolean[]{false};
        this.Q = new String[]{""};
        this.R = new boolean[]{false};
        this.f18804y = "";
        this.f18805z = "";
        this.A = "";
        this.B = "";
        this.C = new SdtSDTService(this.f28598a, this.f28599b);
        this.f18792m = "";
        this.f18793n = new String[1];
        this.E = new m6.f(this.f28599b, this.f28598a, new j(), new Object[]{new Object[]{this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, this.P, this.Q, this.R}});
    }

    protected void m() {
        this.f18788i = (byte) 0;
        this.E.f(0, new Object[]{this.f18802w});
        if (this.E.a(0) != 101) {
            String str = this.F[0];
            this.f18804y = str;
            this.f18805z = this.G[0];
            this.f18795p = this.H[0];
            this.A = this.I[0];
            this.f18796q = this.J[0];
            this.f18789j = this.K[0];
            this.f18797r = this.L[0];
            this.f18791l = this.M[0];
            this.f18798s = this.N[0];
            this.f18790k = this.O[0];
            this.f18799t = this.P[0];
            this.B = this.Q[0];
            this.f18800u = this.R[0];
            this.f18788i = (byte) 1;
            this.C.setgxTv_SdtSDTService_Servicioid(d0.trim(str));
            this.C.setgxTv_SdtSDTService_Serviciohost(d0.trim(this.f18805z));
            this.C.setgxTv_SdtSDTService_Serviciobaseurl(d0.trim(this.A));
            this.C.setgxTv_SdtSDTService_Serviciosecure(this.f18789j);
            this.C.setgxTv_SdtSDTService_Servicioport(this.f18791l);
            SdtSDTService sdtSDTService = this.C;
            short s10 = this.f18790k;
            if (s10 == 0) {
                s10 = 15;
            }
            sdtSDTService.setgxTv_SdtSDTService_Serviciotimeout(s10);
            this.C.setgxTv_SdtSDTService_Servicioname(d0.trim(this.B));
            this.f18801v = true;
        }
        this.E.c(0);
        if (this.f18788i == 0) {
            new SdtLog(this.f28598a, this.f28599b).m("Servicio no encontrado: " + d0.trim(this.f18802w), "AppLccDB");
        }
        if (this.f18801v) {
            String jSonString = this.C.toJSonString(false, true);
            this.f18803x = jSonString;
            if (this.f18794o) {
                this.f18792m = jSonString;
                this.f18793n[0] = jSonString;
                new lpem_001e(this.f28598a, this.f28599b).j(this.f18803x, this.f18793n);
                String str2 = this.f18793n[0];
                this.f18792m = str2;
                this.f18803x = str2;
            }
        }
        i();
    }

    public lservicioapp_01cadena(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
