package com.lacomerapp.mobile;

import b2.d;
import b2.g;
import b2.h;
import com.genexus.android.websockets.WebSocketClient;
import com.genexuscore.genexus.common.SdtRuntime;
import com.google.api.client.http.HttpMethods;
import com.google.common.net.HttpHeaders;
import com.lacomerapp.SdtSDTService;
import com.lacomerapp.SdtSDTService_HeaderItem;
import com.lacomerapp.SdtsdtTokenDevice;
import com.lacomerapp.cloudflarerayid;
import com.lacomerapp.ldevice_ipv3;
import com.lacomerapp.prcproperties;
import com.lacomerapp.setserviceheader;
import com.lacomerapp.tokendevicefromstring;
import com.lacomerapp.url_encoding;
import h2.b0;
import h2.d0;
import h2.u0;
import h2.y;
import v6.n;

/* loaded from: classes3.dex */
public final class servicehttp extends y implements g {
    private String A;
    private String B;
    private String C;
    private String D;
    private String E;
    private String F;
    private String G;
    private String H;
    private String I;
    private String J;
    private String K;
    private String L;
    private h M;
    private h N;
    private short[] O;
    private String[] P;
    private int[] Q;
    private String[] R;
    private String[] S;
    private n[] T;
    private String[] U;
    private s6.c V;
    private n W;
    private b0 X;
    private SdtSDTService Y;
    private SdtSDTService_HeaderItem Z;

    /* renamed from: a0, reason: collision with root package name */
    private SdtsdtTokenDevice f19209a0;

    /* renamed from: b0, reason: collision with root package name */
    private SdtsdtTokenDevice f19210b0;

    /* renamed from: c0, reason: collision with root package name */
    private SdtsdtTokenDevice[] f19211c0;

    /* renamed from: i, reason: collision with root package name */
    private short f19212i;

    /* renamed from: j, reason: collision with root package name */
    private short f19213j;

    /* renamed from: k, reason: collision with root package name */
    private short f19214k;

    /* renamed from: l, reason: collision with root package name */
    private short f19215l;

    /* renamed from: m, reason: collision with root package name */
    private int f19216m;

    /* renamed from: n, reason: collision with root package name */
    private int f19217n;

    /* renamed from: o, reason: collision with root package name */
    private String f19218o;

    /* renamed from: p, reason: collision with root package name */
    private String f19219p;

    /* renamed from: q, reason: collision with root package name */
    private String[] f19220q;

    /* renamed from: r, reason: collision with root package name */
    private String f19221r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f19222s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f19223t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f19224u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f19225v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f19226w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f19227x;

    /* renamed from: y, reason: collision with root package name */
    private boolean[] f19228y;

    /* renamed from: z, reason: collision with root package name */
    private String f19229z;

    public servicehttp(int i10) {
        super(i10, new u0(servicehttp.class), "");
    }

    private void k(SdtSDTService sdtSDTService, boolean z10, boolean z11, b0 b0Var, short[] sArr, String[] strArr, int[] iArr, String[] strArr2, String[] strArr3, n[] nVarArr, String[] strArr4) {
        this.Y = sdtSDTService;
        this.f19222s = z10;
        this.f19223t = z11;
        this.X = b0Var;
        this.O = sArr;
        this.P = strArr;
        this.Q = iArr;
        this.R = strArr2;
        this.S = strArr3;
        this.T = nVarArr;
        this.U = strArr4;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(h hVar) {
        SdtSDTService sdtSDTService = new SdtSDTService();
        b0 b0Var = new b0(String.class, "internal", "");
        short[] sArr = {0};
        String[] strArr = {""};
        int[] iArr = {0};
        String[] strArr2 = {""};
        String[] strArr3 = {""};
        n[] nVarArr = {new n()};
        String[] strArr4 = {""};
        d dVar = (d) hVar.a("sdtService");
        if (dVar != null) {
            sdtSDTService.entitytosdt(dVar);
        }
        boolean boolval = d0.boolval(hVar.k("isAuthBasic"));
        boolean boolval2 = d0.boolval(hVar.k("isAuthRestric"));
        b0Var.fromJSonString(hVar.k("getheaders"));
        j(sdtSDTService, boolval, boolval2, b0Var, sArr, strArr, iArr, strArr2, strArr3, nVarArr, strArr4);
        hVar.b("ErrId", d0.trim(d0.str(sArr[0], 4, 0)));
        hVar.b("ErrDesc", d0.trim(strArr[0]));
        hVar.b("StatusCode", d0.trim(d0.str(iArr[0], 5, 0)));
        hVar.b("ReasonLine", d0.trim(strArr2[0]));
        hVar.b("Data", d0.trim(strArr3[0]));
        hVar.b("Trace", d0.trim(strArr4[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.O[0] = this.f19212i;
        this.P[0] = this.B;
        this.Q[0] = this.f19216m;
        this.R[0] = this.C;
        this.S[0] = this.f19229z;
        this.T[0] = this.W;
        this.U[0] = this.A;
        h();
        g();
    }

    public void j(SdtSDTService sdtSDTService, boolean z10, boolean z11, b0 b0Var, short[] sArr, String[] strArr, int[] iArr, String[] strArr2, String[] strArr3, n[] nVarArr, String[] strArr4) {
        k(sdtSDTService, z10, z11, b0Var, sArr, strArr, iArr, strArr2, strArr3, nVarArr, strArr4);
    }

    public void l() {
        this.B = "";
        this.C = "";
        this.f19229z = "";
        this.W = new n();
        this.A = "";
        this.Z = new SdtSDTService_HeaderItem(this.f28598a, this.f28599b);
        this.V = new s6.c();
        this.D = "";
        this.E = "";
        this.f19218o = "";
        this.F = "";
        this.G = "";
        this.H = "";
        this.I = "";
        this.J = "";
        this.K = "";
        this.L = "";
        this.f19219p = "";
        this.f19220q = new String[1];
        this.f19209a0 = new SdtsdtTokenDevice(this.f28598a, this.f28599b);
        this.f19210b0 = new SdtsdtTokenDevice(this.f28598a, this.f28599b);
        this.f19211c0 = new SdtsdtTokenDevice[1];
        this.f19228y = new boolean[1];
        this.f19221r = "Mobile.ServiceHTTP";
    }

    protected void m() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String strReplace;
        String str7;
        this.f19212i = (short) 9999;
        boolean z10 = true;
        this.f19217n = 1;
        while (this.f19217n <= this.Y.getgxTv_SdtSDTService_Headers().size()) {
            SdtSDTService_HeaderItem sdtSDTService_HeaderItem = (SdtSDTService_HeaderItem) this.Y.getgxTv_SdtSDTService_Headers().elementAt(this.f19217n - 1);
            this.Z = sdtSDTService_HeaderItem;
            this.V.b(sdtSDTService_HeaderItem.getgxTv_SdtSDTService_HeaderItem_Key(), this.Z.getgxTv_SdtSDTService_HeaderItem_Value());
            this.D += "-H '" + d0.trim(this.Z.getgxTv_SdtSDTService_HeaderItem_Key()) + ": " + d0.trim(this.Z.getgxTv_SdtSDTService_HeaderItem_Value()) + "' ";
            this.f19217n++;
        }
        if (this.f19222s) {
            String str8 = this.E;
            this.f19219p = str8;
            this.f19220q[0] = str8;
            new prcproperties(this.f28598a, this.f28599b).j(this.f19220q);
            String str9 = this.f19220q[0];
            this.f19219p = str9;
            this.E = str9;
            this.V.b(HttpHeaders.AUTHORIZATION, str9);
            this.Y.getgxTv_SdtSDTService_Headers().l(new setserviceheader(this.f28598a, this.f28599b).k(HttpHeaders.AUTHORIZATION, this.E), 0);
            this.D += "-H 'Authorization: " + d0.trim(this.E) + "' ";
        }
        if (this.f19223t) {
            this.V.b(HttpHeaders.AUTHORIZATION, "Bearer " + this.Y.getgxTv_SdtSDTService_Serviciotoken());
            this.Y.getgxTv_SdtSDTService_Headers().l(new setserviceheader(this.f28598a, this.f28599b).k(HttpHeaders.AUTHORIZATION, "Bearer " + this.Y.getgxTv_SdtSDTService_Serviciotoken()), 0);
            this.D += "-H 'Authorization: Bearer " + d0.trim(this.Y.getgxTv_SdtSDTService_Serviciotoken()) + "' ";
        }
        String str10 = "";
        if (d0.strcmp("", this.Y.getgxTv_SdtSDTService_Serviciodata()) != 0) {
            this.V.d(this.Y.getgxTv_SdtSDTService_Serviciodata());
            this.D += "-d '" + this.Y.getgxTv_SdtSDTService_Serviciodata() + "'";
        }
        this.V.s(this.Y.getgxTv_SdtSDTService_Servicioport());
        this.V.q(this.Y.getgxTv_SdtSDTService_Serviciohost());
        this.V.p(this.Y.getgxTv_SdtSDTService_Serviciobaseurl());
        this.V.v(this.Y.getgxTv_SdtSDTService_Serviciosecure());
        this.V.w(this.Y.getgxTv_SdtSDTService_Serviciotimeout());
        this.f19224u = this.Y.getgxTv_SdtSDTService_Serviciourlencode();
        this.f19218o = this.Y.getgxTv_SdtSDTService_Serviciourlencoding();
        this.F = d0.strcmp("", this.Y.getgxTv_SdtSDTService_Serviciourl()) == 0 ? this.Y.getgxTv_SdtSDTService_Servicioname() : this.Y.getgxTv_SdtSDTService_Serviciourl();
        String upper = d0.strcmp("", this.Y.getgxTv_SdtSDTService_Serviciometodo()) == 0 ? HttpMethods.GET : d0.upper(this.Y.getgxTv_SdtSDTService_Serviciometodo());
        this.G = upper;
        this.G = d0.trim(upper);
        if (this.f19224u) {
            String str11 = this.F;
            this.f19219p = str11;
            this.f19220q[0] = str11;
            new url_encoding(this.f28598a, this.f28599b).j(this.f19218o, this.F, this.f19220q);
            String str12 = this.f19220q[0];
            this.f19219p = str12;
            this.F = str12;
        }
        this.V.f(this.G, this.F);
        this.f19213j = (short) 1;
        while (this.f19213j <= this.X.size()) {
            String j10 = this.V.j((String) this.X.elementAt(this.f19213j - 1));
            this.H = j10;
            if (d0.strcmp("", j10) != 0) {
                this.W.j((String) this.X.elementAt(this.f19213j - 1), this.H);
            }
            this.f19213j = (short) (this.f19213j + 1);
        }
        this.B = this.V.i();
        this.f19212i = this.V.h();
        this.C = this.V.m();
        this.f19216m = this.V.n();
        this.f19229z = this.V.o();
        String str13 = this.Y.getgxTv_SdtSDTService_Serviciolog();
        this.I = str13;
        this.I = d0.strcmp("", str13) == 0 ? "ErrorService" : d0.trim(this.I);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.Y.getgxTv_SdtSDTService_Serviciosecure() == 1 ? "https://" : "http://");
        sb2.append(d0.trim(this.Y.getgxTv_SdtSDTService_Serviciohost()));
        if (this.Y.getgxTv_SdtSDTService_Servicioport() > 0) {
            str = ":" + d0.trim(d0.str(this.Y.getgxTv_SdtSDTService_Servicioport(), 5, 0));
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append(d0.trim(this.Y.getgxTv_SdtSDTService_Serviciobaseurl()));
        sb2.append(this.F);
        this.J = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        sb3.append("*******************************************************************************************************************************************");
        sb3.append(d0.chr(13));
        if (d0.strcmp("", this.f19218o) == 0) {
            str2 = "";
        } else {
            str2 = this.f19218o + " ";
        }
        sb3.append(str2);
        sb3.append(d0.trim(this.Y.getgxTv_SdtSDTService_Servicioid()));
        if (this.Y.getgxTv_SdtSDTService_Intento() > 0) {
            str3 = " [INTENTO " + d0.trim(d0.str(this.Y.getgxTv_SdtSDTService_Intento(), 4, 0)) + "] ";
        } else {
            str3 = " ";
        }
        sb3.append(str3);
        sb3.append(d0.trim(d0.upper(d0.booltostr(this.Y.getgxTv_SdtSDTService_Servicioforce()))));
        sb3.append(" ");
        sb3.append(d0.trim(this.G));
        sb3.append(" ");
        sb3.append(this.J);
        sb3.append(d0.chr(13));
        sb3.append("CURL: curl ");
        sb3.append(d0.trim(this.D));
        sb3.append("-X");
        if (d0.strcmp(d0.upper(this.G), HttpMethods.GET) == 0) {
            str4 = "";
        } else {
            str4 = " " + d0.upper(this.G);
        }
        sb3.append(str4);
        sb3.append(" \"");
        sb3.append(d0.trim(this.J));
        sb3.append("\"");
        sb3.append(d0.newLine());
        sb3.append("[[TRACEAUTBINW]][[CLOUFLARE_RAY]]");
        this.A = sb3.toString();
        if (this.f19212i != 0) {
            this.A += "ErrId: " + d0.trim(d0.str(this.f19212i, 4, 0)) + " - ErrDesc: " + this.B + d0.chr(13);
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.A);
        sb4.append("StatusCode: ");
        sb4.append(d0.trim(d0.str(this.f19216m, 5, 0)));
        sb4.append(" - ");
        sb4.append(this.C);
        if (d0.strcmp(d0.upper(this.G), HttpMethods.POST) == 0) {
            str5 = d0.chr(13) + d0.chr(9) + d0.chr(9) + "DATA -> " + this.Y.getgxTv_SdtSDTService_Serviciodata();
        } else {
            str5 = "";
        }
        sb4.append(str5);
        if (this.Y.getgxTv_SdtSDTService_Headers().size() > 0) {
            str6 = d0.chr(13) + d0.chr(9) + d0.chr(9) + "HEADERS -> " + this.Y.getgxTv_SdtSDTService_Headers().Z(false);
        } else {
            str6 = "";
        }
        sb4.append(str6);
        sb4.append(d0.chr(13));
        sb4.append(d0.chr(9));
        sb4.append(d0.chr(9));
        sb4.append("RESPONSE -> ");
        sb4.append(d0.chr(13));
        sb4.append(this.f19229z);
        this.A = sb4.toString();
        this.f19214k = this.Y.getgxTv_SdtSDTService_Serviciologlevel();
        this.f19219p = this.K;
        h m10 = b2.a.f5233a.m();
        this.M = m10;
        m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("SERVICE_HTTP_LOG_LEVEL"));
        this.f19220q[0] = this.f19219p;
        h c10 = b2.a.f5233a.c("mobile.lpropiedad", this.M);
        this.N = c10;
        if (c10 != null) {
            this.f19219p = c10.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
        }
        this.K = this.f19219p;
        this.f19215l = (short) d0.lval(d0.trim(r1));
        if (this.f19212i != 0 || this.f19216m >= 400) {
            String str14 = this.L;
            this.f19219p = str14;
            this.f19220q[0] = str14;
            new cloudflarerayid(this.f28598a, this.f28599b).j(this.f19229z, this.f19220q);
            String str15 = this.f19220q[0];
            this.f19219p = str15;
            this.L = str15;
            this.f19214k = (short) 30;
            if (d0.strcmp("", this.Y.getgxTv_SdtSDTService_Servicioautbinw()) != 0) {
                this.f19225v = true;
                SdtsdtTokenDevice sdtsdtTokenDevice = this.f19209a0;
                this.f19210b0 = sdtsdtTokenDevice;
                this.f19211c0[0] = sdtsdtTokenDevice;
                new tokendevicefromstring(this.f28598a, this.f28599b).j(this.Y.getgxTv_SdtSDTService_Servicioautbinw(), this.f19211c0);
                SdtsdtTokenDevice sdtsdtTokenDevice2 = this.f19211c0[0];
                this.f19210b0 = sdtsdtTokenDevice2;
                this.f19209a0 = sdtsdtTokenDevice2;
            }
        }
        if (this.f19225v) {
            strReplace = d0.strReplace(this.A, "[[TRACEAUTBINW]]", "AUTBINW: " + this.f19209a0.toJSonString(false, true) + d0.chr(13));
        } else {
            strReplace = d0.strReplace(this.A, "[[TRACEAUTBINW]]", "");
        }
        this.A = strReplace;
        if (d0.strcmp("", this.L) != 0) {
            str7 = this.A;
            str10 = "CLOUDFLARE_RAY_ID: " + d0.trim(this.L) + d0.chr(13);
        } else {
            str7 = this.A;
        }
        this.A = d0.strReplace(str7, "[[CLOUFLARE_RAY]]", str10);
        if (this.Y.getgxTv_SdtSDTService_Isoff() && new SdtRuntime(this.f28598a, this.f28599b).getgxTv_SdtRuntime_Environment() == 2) {
            boolean z11 = this.f19226w;
            this.f19227x = z11;
            this.f19228y[0] = z11;
            new lpropiedadbool(this.f28598a, this.f28599b).j("SERVICE_HTTP_LOG_DEVICE", this.f19228y);
            boolean z12 = this.f19228y[0];
            this.f19227x = z12;
            this.f19226w = z12;
            if (this.f19216m >= 500) {
                this.f19226w = true;
                new ldevice_ipv3(this.f28598a, this.f28599b).k(this.Y.getgxTv_SdtSDTService_Servicioautbinw(), (short) this.f19216m, this.C, this.L);
            }
        } else {
            if (this.f19216m < 500) {
                boolean z13 = this.f19226w;
                this.f19227x = z13;
                this.f19228y[0] = z13;
                new lpropiedadbool(this.f28598a, this.f28599b).j("SERVICE_HTTP_LOG", this.f19228y);
                z10 = this.f19228y[0];
                this.f19227x = z10;
            }
            this.f19226w = z10;
            if (this.f19214k >= this.f19215l) {
                h m11 = b2.a.f5233a.m();
                this.M = m11;
                m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.I));
                this.M.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f19221r));
                this.M.b("2", d0.trim(d0.str(this.f19214k, 4, 0)));
                this.M.b("3", d0.trim(this.A));
                this.N = b2.a.f5233a.c("gxlog", this.M);
            }
        }
        if (this.f19226w) {
            h m12 = b2.a.f5233a.m();
            this.M = m12;
            m12.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f19221r));
            this.M.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.I));
            this.M.b("2", d0.trim(d0.str(this.f19214k, 4, 0)));
            this.M.b("3", d0.trim(this.A));
            this.N = b2.a.f5233a.c("gxlog", this.M);
        }
        i();
    }

    public servicehttp(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
