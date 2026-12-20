package com.lacomerapp;

import com.google.api.client.http.HttpMethods;
import com.google.common.net.HttpHeaders;
import com.lacomerapp.mobile.lsecurebinw_003;
import com.medallia.digital.mobilesdk.o2;
import h2.b0;
import h2.d0;
import h2.h0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class prc_validasiexistewar extends y implements b2.g {
    private String A;
    private String B;
    private s6.c C;
    private long[] D;
    private String[] E;
    private b0 F;
    private b0 G;

    /* renamed from: i, reason: collision with root package name */
    private byte f19563i;

    /* renamed from: j, reason: collision with root package name */
    private short f19564j;

    /* renamed from: k, reason: collision with root package name */
    private long f19565k;

    /* renamed from: l, reason: collision with root package name */
    private String f19566l;

    /* renamed from: m, reason: collision with root package name */
    private String[] f19567m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f19568n;

    /* renamed from: o, reason: collision with root package name */
    private boolean[] f19569o;

    /* renamed from: p, reason: collision with root package name */
    private String f19570p;

    /* renamed from: q, reason: collision with root package name */
    private String f19571q;

    /* renamed from: r, reason: collision with root package name */
    private String f19572r;

    /* renamed from: s, reason: collision with root package name */
    private String f19573s;

    /* renamed from: t, reason: collision with root package name */
    private String f19574t;

    /* renamed from: u, reason: collision with root package name */
    private String f19575u;

    /* renamed from: v, reason: collision with root package name */
    private String f19576v;

    /* renamed from: w, reason: collision with root package name */
    private String f19577w;

    /* renamed from: x, reason: collision with root package name */
    private String f19578x;

    /* renamed from: y, reason: collision with root package name */
    private String f19579y;

    /* renamed from: z, reason: collision with root package name */
    private String f19580z;

    public prc_validasiexistewar(int i10) {
        super(i10, new u0(prc_validasiexistewar.class), "");
    }

    private void k(String str, String str2, String str3, byte b10, String str4, long[] jArr, String[] strArr) {
        this.f19570p = str;
        this.f19571q = str2;
        this.f19572r = str3;
        this.f19563i = b10;
        this.f19573s = str4;
        this.D = jArr;
        this.E = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        long[] jArr = {0};
        String[] strArr = {""};
        j(hVar.k("AutBinW"), hVar.k("TokenRestric"), hVar.k("AppBase"), (byte) d0.lval(hVar.k("SesionDeviceType")), hVar.k("ApplicationServerURL"), jArr, strArr);
        hVar.b("CodError", d0.trim(d0.str(jArr[0], 10, 0)));
        hVar.b("Mensaje", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.D[0] = this.f19565k;
        this.E[0] = this.f19574t;
        h();
        g();
    }

    public void j(String str, String str2, String str3, byte b10, String str4, long[] jArr, String[] strArr) {
        k(str, str2, str3, b10, str4, jArr, strArr);
    }

    public void l() {
        this.f19574t = "";
        this.f19566l = "";
        this.f19569o = new boolean[1];
        this.f19575u = "";
        this.f19567m = new String[1];
        this.f19576v = "";
        this.C = new s6.c();
        this.F = new b0(String.class, "internal", "");
        this.f19577w = "";
        this.f19578x = "";
        this.f19579y = "";
        this.G = new b0(String.class, "internal", "");
        this.f19580z = "";
        this.A = "";
        this.B = "";
        this.f19566l = "prc_ValidaSiExisteWar";
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ad, code lost:
    
        if (r11.G.size() > 1) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00af, code lost:
    
        r11.f19580z = (java.lang.String) r11.G.elementAt(0);
        r11.A = (java.lang.String) r11.G.elementAt(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00fd, code lost:
    
        if (r11.G.size() > 1) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0185  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void m() {
        String str;
        StringBuilder sb2;
        String str2;
        this.f19569o[0] = this.f19568n;
        this.f19567m[0] = this.f19575u;
        new lsecurebinw_003(this.f28598a, this.f28599b).j(this.f19570p, 0L, false, this.f19566l, this.f19569o, this.f19567m);
        boolean z10 = this.f19569o[0];
        this.f19568n = z10;
        this.f19575u = this.f19567m[0];
        this.f19565k = 1L;
        if (z10) {
            this.f19574t = "Error de conexión";
            this.f19576v = "";
            short strSearch = (short) d0.strSearch(this.f19573s, "https", 1);
            this.f19564j = strSearch;
            if (strSearch > 0) {
                this.C.v(1);
            }
            b0 b0Var = new b0(String.class, "internal", "", h0.Split(this.f19573s, o2.f23978c));
            this.F = b0Var;
            if (this.f19563i == 0) {
                this.f19577w = "ios";
                if (b0Var.size() > 0) {
                    this.f19578x = (String) this.F.elementAt(1);
                    this.f19579y = (String) this.F.elementAt(2);
                }
                b0 b0Var2 = new b0(String.class, "internal", "", h0.Split(this.f19578x, ":"));
                this.G = b0Var2;
                if (b0Var2.size() != 1) {
                }
                this.f19580z = (String) this.G.elementAt(0);
                if (h2.g.a0(this.A, ".").doubleValue() > 0.0d) {
                    this.C.s((int) d0.lval(this.A));
                }
                this.C.q(this.f19580z);
                this.C.p(o2.f23978c + d0.trim(this.f19579y) + "/gxmetadata/");
                this.C.b("Content-type", "application/json; charset=utf-8");
                this.C.b(HttpHeaders.CACHE_CONTROL, "no-cache");
                this.C.w(5);
                if (d0.strcmp(this.f19572r, "FRESKO") != 0) {
                    sb2 = new StringBuilder();
                    str2 = "sdplantillahomefresko.";
                } else if (d0.strcmp(this.f19572r, "CITY") == 0) {
                    sb2 = new StringBuilder();
                    str2 = "sdplantillahomecity.";
                } else {
                    sb2 = new StringBuilder();
                    str2 = "sdplantillahome.";
                }
                sb2.append(str2);
                sb2.append(d0.trim(this.f19577w));
                sb2.append(".json");
                this.B = sb2.toString();
                this.C.f(HttpMethods.GET, this.B);
                if (this.C.h() != 0) {
                    this.f19565k = this.C.n();
                    this.f19574t = this.C.i();
                    if (this.C.n() == 200) {
                        this.f19565k = 0L;
                        str = this.C.o();
                        this.f19576v = str;
                    } else if (this.C.n() == 400) {
                        str = "Servicio not found";
                    }
                } else {
                    this.f19565k = this.C.h();
                    str = this.C.i();
                }
            } else {
                this.f19577w = "android";
                if (b0Var.size() > 0) {
                    this.f19578x = (String) this.F.elementAt(2);
                    this.f19579y = (String) this.F.elementAt(3);
                }
                b0 b0Var3 = new b0(String.class, "internal", "", h0.Split(this.f19578x, ":"));
                this.G = b0Var3;
                if (b0Var3.size() != 1) {
                }
                this.f19580z = (String) this.G.elementAt(0);
                if (h2.g.a0(this.A, ".").doubleValue() > 0.0d) {
                }
                this.C.q(this.f19580z);
                this.C.p(o2.f23978c + d0.trim(this.f19579y) + "/gxmetadata/");
                this.C.b("Content-type", "application/json; charset=utf-8");
                this.C.b(HttpHeaders.CACHE_CONTROL, "no-cache");
                this.C.w(5);
                if (d0.strcmp(this.f19572r, "FRESKO") != 0) {
                }
                sb2.append(str2);
                sb2.append(d0.trim(this.f19577w));
                sb2.append(".json");
                this.B = sb2.toString();
                this.C.f(HttpMethods.GET, this.B);
                if (this.C.h() != 0) {
                }
            }
            i();
        }
        str = "Error de comunicación";
        this.f19574t = str;
        i();
    }

    public prc_validasiexistewar(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
