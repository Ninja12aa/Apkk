package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class ldevicestoregetforce extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private int f18477i;

    /* renamed from: j, reason: collision with root package name */
    private long f18478j;

    /* renamed from: k, reason: collision with root package name */
    private String f18479k;

    /* renamed from: l, reason: collision with root package name */
    private String f18480l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f18481m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f18482n;

    /* renamed from: o, reason: collision with root package name */
    private String f18483o;

    /* renamed from: p, reason: collision with root package name */
    private String f18484p;

    /* renamed from: q, reason: collision with root package name */
    private String f18485q;

    /* renamed from: r, reason: collision with root package name */
    private boolean[] f18486r;

    /* renamed from: s, reason: collision with root package name */
    private String[] f18487s;

    /* renamed from: t, reason: collision with root package name */
    private m6.n f18488t;

    /* renamed from: u, reason: collision with root package name */
    private String[] f18489u;

    /* renamed from: v, reason: collision with root package name */
    private int[] f18490v;

    /* renamed from: w, reason: collision with root package name */
    private String[] f18491w;

    /* renamed from: x, reason: collision with root package name */
    private boolean[] f18492x;

    public ldevicestoregetforce(int i10) {
        super(i10, new u0(ldevicestoregetforce.class), "");
    }

    private void k(String str, long j10, String str2, boolean[] zArr, String[] strArr) {
        this.f18485q = str;
        this.f18478j = j10;
        this.f18479k = str2;
        this.f18486r = zArr;
        this.f18487s = strArr;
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
        this.f18486r[0] = this.f18481m;
        this.f18487s[0] = this.f18483o;
        h();
        g();
    }

    public void j(String str, long j10, String str2, boolean[] zArr, String[] strArr) {
        k(str, j10, str2, zArr, strArr);
    }

    public void l() {
        this.f18483o = "";
        this.f18489u = new String[]{""};
        this.f18490v = new int[1];
        this.f18491w = new String[]{""};
        this.f18492x = new boolean[]{false};
        this.f18480l = "";
        this.f18484p = "";
        this.f18488t = new m6.f(this.f28599b, this.f28598a, new c(), new Object[]{new Object[]{this.f18489u, this.f18490v, this.f18491w, this.f18492x}});
    }

    protected void m() {
        this.f18488t.f(0, new Object[]{this.f18479k, new Long(this.f18478j)});
        if (this.f18488t.a(0) != 101) {
            this.f18480l = this.f18489u[0];
            this.f18477i = this.f18490v[0];
            String str = this.f18491w[0];
            this.f18484p = str;
            this.f18482n = this.f18492x[0];
            this.f18483o = str;
            this.f18481m = true;
        }
        this.f18488t.c(0);
        i();
    }

    public ldevicestoregetforce(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
