package com.lacomerapp;

import com.genexuscore.genexus.client.SdtClientStorage;
import h2.d0;
import h2.u0;
import h2.y;
import java.util.Date;

/* loaded from: classes3.dex */
public final class ldevicestoreset extends y implements b2.g {
    private String A;
    private m6.n B;
    private String[] C;
    private int[] D;
    private String[] E;
    private boolean[] F;
    private String[] G;
    private boolean[] H;
    private Date[] I;
    private boolean[] J;
    private m6.n K;
    private SdtsdtTokenDevice L;
    private SdtsdtTokenDevice M;
    private SdtsdtTokenDevice[] N;

    /* renamed from: i, reason: collision with root package name */
    private byte f18493i;

    /* renamed from: j, reason: collision with root package name */
    private short f18494j;

    /* renamed from: k, reason: collision with root package name */
    private short f18495k;

    /* renamed from: l, reason: collision with root package name */
    private int f18496l;

    /* renamed from: m, reason: collision with root package name */
    private long f18497m;

    /* renamed from: n, reason: collision with root package name */
    private String f18498n;

    /* renamed from: o, reason: collision with root package name */
    private String f18499o;

    /* renamed from: p, reason: collision with root package name */
    private String f18500p;

    /* renamed from: q, reason: collision with root package name */
    private Date f18501q;

    /* renamed from: r, reason: collision with root package name */
    private Date f18502r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f18503s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f18504t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f18505u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f18506v;

    /* renamed from: w, reason: collision with root package name */
    private String f18507w;

    /* renamed from: x, reason: collision with root package name */
    private String f18508x;

    /* renamed from: y, reason: collision with root package name */
    private String f18509y;

    /* renamed from: z, reason: collision with root package name */
    private String f18510z;

    public ldevicestoreset(int i10) {
        super(i10, new u0(ldevicestoreset.class), "");
    }

    private void k(String str, long j10, String str2, String str3, short s10) {
        this.f18509y = str;
        this.f18497m = j10;
        this.f18498n = str2;
        this.f18507w = str3;
        this.f18494j = s10;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        j(hVar.k("AutbinW"), d0.lval(hVar.k("StoreSucId")), hVar.k("StoreId"), hVar.k("StoreVal"), (short) d0.lval(hVar.k("Minute")));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        h();
        g();
    }

    public void j(String str, long j10, String str2, String str3, short s10) {
        k(str, j10, str2, str3, s10);
    }

    public void l() {
        this.f18501q = d0.resetTime(d0.nullDate());
        this.L = new SdtsdtTokenDevice(this.f28598a, this.f28599b);
        this.M = new SdtsdtTokenDevice(this.f28598a, this.f28599b);
        this.N = new SdtsdtTokenDevice[1];
        this.f18510z = "";
        this.C = new String[]{""};
        this.D = new int[1];
        this.E = new String[]{""};
        this.F = new boolean[]{false};
        this.G = new String[]{""};
        this.H = new boolean[]{false};
        this.I = new Date[]{d0.nullDate()};
        this.J = new boolean[]{false};
        this.f18499o = "";
        this.f18508x = "";
        this.A = "";
        this.f18502r = d0.resetTime(d0.nullDate());
        this.f18500p = "";
        this.K = new m6.f(this.f28599b, this.f28598a, new e(), new Object[0]);
        this.B = new m6.f(this.f28599b, this.f28598a, new d(), new Object[]{new Object[]{this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J}, new Object[0], new Object[0]});
    }

    protected void m() {
        String str;
        Date now = d0.now();
        this.f18501q = now;
        this.f18501q = d0.dtadd(now, this.f18494j * 60);
        SdtsdtTokenDevice sdtsdtTokenDevice = this.L;
        this.M = sdtsdtTokenDevice;
        this.N[0] = sdtsdtTokenDevice;
        new tokendevicefromstring(this.f28598a, this.f28599b).j(this.f18509y, this.N);
        SdtsdtTokenDevice sdtsdtTokenDevice2 = this.N[0];
        this.M = sdtsdtTokenDevice2;
        this.L = sdtsdtTokenDevice2;
        this.f18510z = d0.trim(this.L.getgxTv_SdtsdtTokenDevice_Versionname()) + "_" + d0.trim(this.L.getgxTv_SdtsdtTokenDevice_Finger());
        this.f18493i = (byte) 0;
        this.B.f(0, new Object[]{this.f18498n, new Long(this.f18497m)});
        if (this.B.a(0) != 101) {
            this.f18499o = this.C[0];
            this.f18496l = this.D[0];
            String str2 = this.E[0];
            boolean z10 = this.F[0];
            String str3 = this.G[0];
            boolean z11 = this.H[0];
            this.f18502r = this.I[0];
            this.f18505u = this.J[0];
            this.f18493i = (byte) 1;
            this.f18508x = this.f18507w;
            this.f18503s = false;
            this.A = this.f18510z;
            this.f18504t = false;
            this.f18502r = this.f18494j > 0 ? this.f18501q : d0.resetTime(d0.nullDate());
            this.f18505u = false;
            this.f18506v = true;
            this.B.f(1, new Object[]{new Boolean(this.f18503s), this.f18508x, new Boolean(this.f18504t), this.A, new Boolean(this.f18505u), this.f18502r, this.f18499o, new Integer(this.f18496l)});
        }
        this.B.c(0);
        if (this.f18493i == 0) {
            this.f18496l = (int) this.f18497m;
            this.f18499o = this.f18498n;
            this.f18508x = this.f18507w;
            this.f18503s = false;
            this.A = this.f18510z;
            this.f18504t = false;
            this.f18502r = this.f18494j > 0 ? this.f18501q : d0.resetTime(d0.nullDate());
            this.f18505u = false;
            this.f18506v = true;
            this.B.f(2, new Object[]{this.f18499o, new Integer(this.f18496l), new Boolean(this.f18503s), this.f18508x, new Boolean(this.f18505u), this.f18502r, new Boolean(this.f18504t), this.A});
            if (this.B.a(2) == 1) {
                this.f18495k = (short) 1;
                str = this.f28600c.getMessages().b("GXM_noupdate");
            } else {
                this.f18495k = (short) 0;
                str = "";
            }
            this.f18500p = str;
        }
        if (this.f18506v) {
            h2.b.k(this.f28599b, this.f28598a, this.B, "ldevicestoreset");
        }
        new SdtClientStorage(this.f28598a, this.f28599b).m(this.f18498n, this.f18507w);
        i();
    }

    public ldevicestoreset(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
