package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;
import java.util.Date;

/* loaded from: classes3.dex */
public final class ldevicestoreget extends y implements b2.g {
    private boolean[] A;
    private String[] B;
    private m6.n C;
    private String[] D;
    private int[] E;
    private String[] F;
    private boolean[] G;
    private Date[] H;
    private boolean[] I;
    private String[] J;
    private boolean[] K;
    private SdtsdtTokenDevice L;
    private SdtsdtTokenDevice M;
    private SdtsdtTokenDevice[] N;

    /* renamed from: i, reason: collision with root package name */
    private int f18459i;

    /* renamed from: j, reason: collision with root package name */
    private long f18460j;

    /* renamed from: k, reason: collision with root package name */
    private String f18461k;

    /* renamed from: l, reason: collision with root package name */
    private String f18462l;

    /* renamed from: m, reason: collision with root package name */
    private Date f18463m;

    /* renamed from: n, reason: collision with root package name */
    private Date f18464n;

    /* renamed from: o, reason: collision with root package name */
    private Date f18465o;

    /* renamed from: p, reason: collision with root package name */
    private Date f18466p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f18467q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f18468r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f18469s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f18470t;

    /* renamed from: u, reason: collision with root package name */
    private String f18471u;

    /* renamed from: v, reason: collision with root package name */
    private String f18472v;

    /* renamed from: w, reason: collision with root package name */
    private String f18473w;

    /* renamed from: x, reason: collision with root package name */
    private String f18474x;

    /* renamed from: y, reason: collision with root package name */
    private String f18475y;

    /* renamed from: z, reason: collision with root package name */
    private String f18476z;

    public ldevicestoreget(int i10) {
        super(i10, new u0(ldevicestoreget.class), "");
    }

    private void k(String str, long j10, String str2, boolean[] zArr, String[] strArr) {
        this.f18473w = str;
        this.f18460j = j10;
        this.f18461k = str2;
        this.A = zArr;
        this.B = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        boolean[] zArr = {false};
        String[] strArr = {""};
        j(hVar.k("AutBinw"), d0.lval(hVar.k("StoreSucId")), hVar.k("StoreId"), zArr, strArr);
        hVar.b("IsOK", d0.trim(d0.booltostr(zArr[0])));
        hVar.b("StoreVal", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.A[0] = this.f18467q;
        this.B[0] = this.f18471u;
        h();
        g();
    }

    public void j(String str, long j10, String str2, boolean[] zArr, String[] strArr) {
        k(str, j10, str2, zArr, strArr);
    }

    public void l() {
        this.f18471u = "";
        this.f18463m = d0.resetTime(d0.nullDate());
        this.f18465o = d0.nullDate();
        this.L = new SdtsdtTokenDevice(this.f28598a, this.f28599b);
        this.M = new SdtsdtTokenDevice(this.f28598a, this.f28599b);
        this.N = new SdtsdtTokenDevice[1];
        this.f18474x = "";
        this.f18475y = "";
        this.D = new String[]{""};
        this.E = new int[1];
        this.F = new String[]{""};
        this.G = new boolean[]{false};
        this.H = new Date[]{d0.nullDate()};
        this.I = new boolean[]{false};
        this.J = new String[]{""};
        this.K = new boolean[]{false};
        this.f18462l = "";
        this.f18476z = "";
        this.f18464n = d0.resetTime(d0.nullDate());
        this.f18472v = "";
        this.f18466p = d0.nullDate();
        this.C = new m6.f(this.f28599b, this.f28598a, new b(), new Object[]{new Object[]{this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K}});
    }

    protected void m() {
        Date now = d0.now();
        this.f18463m = now;
        this.f18465o = d0.resetTime(now);
        SdtsdtTokenDevice sdtsdtTokenDevice = this.L;
        this.M = sdtsdtTokenDevice;
        this.N[0] = sdtsdtTokenDevice;
        new tokendevicefromstring(this.f28598a, this.f28599b).j(this.f18473w, this.N);
        SdtsdtTokenDevice sdtsdtTokenDevice2 = this.N[0];
        this.M = sdtsdtTokenDevice2;
        this.L = sdtsdtTokenDevice2;
        this.f18474x = d0.trim(this.L.getgxTv_SdtsdtTokenDevice_Versionname()) + "_" + d0.trim(this.L.getgxTv_SdtsdtTokenDevice_Finger());
        this.f18475y = d0.trim(d0.str(this.f18460j, 10, 0)) + " - " + this.f18461k;
        this.C.f(0, new Object[]{this.f18461k, new Long(this.f18460j)});
        if (this.C.a(0) != 101) {
            this.f18462l = this.D[0];
            this.f18459i = this.E[0];
            String str = this.F[0];
            this.f18476z = str;
            this.f18468r = this.G[0];
            this.f18464n = this.H[0];
            this.f18469s = this.I[0];
            this.f18472v = this.J[0];
            this.f18470t = this.K[0];
            if (d0.strcmp(str, this.f18474x) == 0) {
                this.f18466p = d0.resetTime(this.f18464n);
                if (d0.dateCompare(d0.nullDate(), this.f18464n) || ((this.f18464n.after(this.f18463m) || d0.dateCompare(this.f18464n, this.f18463m)) && d0.dateCompare(d0.resetTime(this.f18466p), d0.resetTime(this.f18465o)))) {
                    this.f18471u = this.f18472v;
                    this.f18467q = true;
                }
            }
        }
        this.C.c(0);
        i();
    }

    public ldevicestoreget(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
