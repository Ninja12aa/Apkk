package com.lacomerapp;

import com.genexus.SdtMessages_Message;
import com.genexuscore.genexus.client.SdtClientStorage;
import com.genexuscore.genexus.common.SdtCrashAnalytics;
import com.genexuscore.genexus.common.SdtLog;
import com.lacomerapp.mobile.propiedadoffline;
import com.lacomerapp.mobile.propiedadofflinebool;
import h2.b0;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class lfirebasecrashv3 extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private short f18591i;

    /* renamed from: j, reason: collision with root package name */
    private short f18592j;

    /* renamed from: k, reason: collision with root package name */
    private long f18593k;

    /* renamed from: l, reason: collision with root package name */
    private String f18594l;

    /* renamed from: m, reason: collision with root package name */
    private String f18595m;

    /* renamed from: n, reason: collision with root package name */
    private String[] f18596n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f18597o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f18598p;

    /* renamed from: q, reason: collision with root package name */
    private boolean[] f18599q;

    /* renamed from: r, reason: collision with root package name */
    private String f18600r;

    /* renamed from: s, reason: collision with root package name */
    private String f18601s;

    /* renamed from: t, reason: collision with root package name */
    private String f18602t;

    /* renamed from: u, reason: collision with root package name */
    private String f18603u;

    /* renamed from: v, reason: collision with root package name */
    private String f18604v;

    /* renamed from: w, reason: collision with root package name */
    private b0 f18605w;

    /* renamed from: x, reason: collision with root package name */
    private h2.p f18606x;

    public lfirebasecrashv3(int i10) {
        super(i10, new u0(lfirebasecrashv3.class), "");
    }

    private void k(String str, short s10, String str2, String str3) {
        this.f18594l = str;
        this.f18591i = s10;
        this.f18602t = str2;
        this.f18600r = str3;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        j(hVar.k("LogPanel"), (short) d0.lval(hVar.k("LogLevel")), hVar.k("cPgmname"), hVar.k("Log"));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        h();
        g();
    }

    public void j(String str, short s10, String str2, String str3) {
        k(str, s10, str2, str3);
    }

    public void l() {
        this.f18599q = new boolean[1];
        this.f18603u = "";
        this.f18606x = new h2.p(SdtMessages_Message.class, "Message", "GeneXus", this.f28598a);
        this.f18605w = new b0(String.class, "internal", "");
        this.f18595m = "";
        this.f18596n = new String[1];
        this.f18604v = "";
        this.f18601s = "";
    }

    protected void m() {
        this.f18593k = d0.lval(new SdtClientStorage(this.f28598a, this.f28599b).k("PedidoId"));
        boolean z10 = this.f18597o;
        this.f18598p = z10;
        this.f18599q[0] = z10;
        new propiedadofflinebool(this.f28598a, this.f28599b).j("APP_FIREBASE_ENABLE", this.f18599q);
        boolean z11 = this.f18599q[0];
        this.f18598p = z11;
        this.f18597o = z11;
        if (z11) {
            boolean z12 = new SdtCrashAnalytics(this.f28598a, this.f28599b).getgxTv_SdtCrashAnalytics_Enabled();
            this.f18597o = z12;
            if (z12) {
                String str = this.f18603u;
                this.f18595m = str;
                this.f18596n[0] = str;
                new propiedadoffline(this.f28598a, this.f28599b).j("APP_FIREBASE_LOG", this.f18596n);
                String str2 = this.f18596n[0];
                this.f18595m = str2;
                this.f18603u = str2;
                this.f18597o = this.f18605w.H(str2, this.f18606x);
                new SdtLog(this.f28598a, this.f28599b).n(this.f18605w.Z(false), "FIREBASECRASH");
                if (this.f18605w.L(d0.rtrim(this.f18594l)) > 0) {
                    String str3 = this.f18603u;
                    this.f18595m = str3;
                    this.f18596n[0] = str3;
                    new propiedadoffline(this.f28598a, this.f28599b).j("APP_FIREBASE_LOG_LEVEL", this.f18596n);
                    String str4 = this.f18596n[0];
                    this.f18595m = str4;
                    this.f18603u = str4;
                    short lval = (short) d0.lval(str4);
                    this.f18592j = lval;
                    short s10 = this.f18591i;
                    if (s10 >= lval) {
                        this.f18604v = s10 == 20 ? "ERROR" : s10 == 30 ? "FATAL" : s10 == 10 ? "INFO" : s10 == 15 ? "WARNING" : "DEBUG";
                        this.f18601s = d0.trim(this.f18604v) + " :: " + d0.trim(d0.str(this.f18593k, 10, 0)) + " :: " + this.f18602t + " - " + this.f18600r;
                        new SdtCrashAnalytics(this.f28598a, this.f28599b).k(this.f18601s);
                    }
                }
            }
        }
        short s11 = this.f18591i;
        if (s11 == 20) {
            new SdtLog(this.f28598a, this.f28599b).l(d0.trim(d0.str(this.f18593k, 10, 0)) + " :: " + d0.trim(this.f18602t) + " :: " + this.f18600r, "FIREBASECRASH");
        } else if (s11 == 30) {
            new SdtLog(this.f28598a, this.f28599b).m(d0.trim(d0.str(this.f18593k, 10, 0)) + " :: " + d0.trim(this.f18602t) + " :: " + this.f18600r, "FIREBASECRASH");
        } else if (s11 == 10) {
            new SdtLog(this.f28598a, this.f28599b).n(d0.trim(d0.str(this.f18593k, 10, 0)) + " :: " + d0.trim(this.f18602t) + " :: " + this.f18600r, "FIREBASECRASH");
        } else if (s11 == 15) {
            new SdtLog(this.f28598a, this.f28599b).o(d0.trim(d0.str(this.f18593k, 10, 0)) + " :: " + d0.trim(this.f18602t) + " :: " + this.f18600r, "FIREBASECRASH");
        } else {
            new SdtLog(this.f28598a, this.f28599b).k(d0.trim(d0.str(this.f18593k, 10, 0)) + " :: " + d0.trim(this.f18602t) + " :: " + this.f18600r, "FIREBASECRASH");
        }
        i();
    }

    public lfirebasecrashv3(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
