package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class lservicio_001cadenacompatible extends y implements b2.g {
    private String[] A;
    private m6.n B;
    private String[] C;
    private String[] D;
    private boolean[] E;
    private String[] F;
    private boolean[] G;
    private String[] H;
    private boolean[] I;
    private int[] J;
    private boolean[] K;
    private byte[] L;
    private boolean[] M;
    private short[] N;
    private boolean[] O;

    /* renamed from: i, reason: collision with root package name */
    private byte f18752i;

    /* renamed from: j, reason: collision with root package name */
    private short f18753j;

    /* renamed from: k, reason: collision with root package name */
    private int f18754k;

    /* renamed from: l, reason: collision with root package name */
    private String f18755l;

    /* renamed from: m, reason: collision with root package name */
    private String[] f18756m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f18757n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f18758o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f18759p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f18760q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f18761r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f18762s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f18763t;

    /* renamed from: u, reason: collision with root package name */
    private String f18764u;

    /* renamed from: v, reason: collision with root package name */
    private String f18765v;

    /* renamed from: w, reason: collision with root package name */
    private String f18766w;

    /* renamed from: x, reason: collision with root package name */
    private String f18767x;

    /* renamed from: y, reason: collision with root package name */
    private String f18768y;

    /* renamed from: z, reason: collision with root package name */
    private SdtSDTService f18769z;

    public lservicio_001cadenacompatible(int i10) {
        super(i10, new u0(lservicio_001cadenacompatible.class), "");
    }

    private void k(String str, boolean z10, String[] strArr) {
        this.f18764u = str;
        this.f18757n = z10;
        this.A = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        j(hVar.k("ServicioId"), d0.boolval(hVar.k("IsEncript")), strArr);
        hVar.b("cServicio", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.A[0] = this.f18765v;
        h();
        g();
    }

    public void j(String str, boolean z10, String[] strArr) {
        k(str, z10, strArr);
    }

    public void l() {
        this.f18765v = "";
        this.C = new String[]{""};
        this.D = new String[]{""};
        this.E = new boolean[]{false};
        this.F = new String[]{""};
        this.G = new boolean[]{false};
        this.H = new String[]{""};
        this.I = new boolean[]{false};
        this.J = new int[1];
        this.K = new boolean[]{false};
        this.L = new byte[1];
        this.M = new boolean[]{false};
        this.N = new short[1];
        this.O = new boolean[]{false};
        this.f18766w = "";
        this.f18767x = "";
        this.f18768y = "";
        this.f18769z = new SdtSDTService(this.f28598a, this.f28599b);
        this.f18755l = "";
        this.f18756m = new String[1];
        this.B = new m6.f(this.f28599b, this.f28598a, new h(), new Object[]{new Object[]{this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O}});
    }

    protected void m() {
        this.B.f(0, new Object[]{this.f18764u});
        if (this.B.a(0) != 101) {
            String str = this.D[0];
            this.f18766w = str;
            this.f18758o = this.E[0];
            this.f18767x = this.F[0];
            this.f18759p = this.G[0];
            this.f18768y = this.H[0];
            this.f18760q = this.I[0];
            this.f18754k = this.J[0];
            this.f18761r = this.K[0];
            this.f18752i = this.L[0];
            this.f18762s = this.M[0];
            this.f18753j = this.N[0];
            this.f18763t = this.O[0];
            this.f18769z.setgxTv_SdtSDTService_Serviciobaseurl(str);
            this.f18769z.setgxTv_SdtSDTService_Serviciohost(this.f18767x);
            this.f18769z.setgxTv_SdtSDTService_Servicioid(this.f18764u);
            this.f18769z.setgxTv_SdtSDTService_Servicioname(this.f18768y);
            this.f18769z.setgxTv_SdtSDTService_Servicioport(this.f18754k);
            this.f18769z.setgxTv_SdtSDTService_Serviciosecure(this.f18752i);
            SdtSDTService sdtSDTService = this.f18769z;
            short s10 = this.f18753j;
            if (s10 == 0) {
                s10 = 15;
            }
            sdtSDTService.setgxTv_SdtSDTService_Serviciotimeout(s10);
        }
        this.B.c(0);
        String jSonString = this.f18769z.toJSonString(false, true);
        this.f18765v = jSonString;
        if (this.f18757n) {
            this.f18755l = jSonString;
            this.f18756m[0] = jSonString;
            new lpem_001e(this.f28598a, this.f28599b).j(this.f18765v, this.f18756m);
            String str2 = this.f18756m[0];
            this.f18755l = str2;
            this.f18765v = str2;
        }
        i();
    }

    public lservicio_001cadenacompatible(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
