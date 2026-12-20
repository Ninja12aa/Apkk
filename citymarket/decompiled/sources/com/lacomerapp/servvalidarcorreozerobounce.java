package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.google.api.client.http.HttpMethods;
import com.google.common.net.HttpHeaders;
import com.lacomerapp.mobile.lsecurebinw_003;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class servvalidarcorreozerobounce extends y implements b2.g {
    private b2.h A;
    private b2.h B;
    private s6.c C;
    private SdtSDT_RequestZeroBounce D;
    private String[] E;
    private boolean[] F;
    private SdtSDT_Response_zeroBounce G;
    private SdtSDTService H;

    /* renamed from: i, reason: collision with root package name */
    private short f22579i;

    /* renamed from: j, reason: collision with root package name */
    private long f22580j;

    /* renamed from: k, reason: collision with root package name */
    private String f22581k;

    /* renamed from: l, reason: collision with root package name */
    private String[] f22582l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f22583m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f22584n;

    /* renamed from: o, reason: collision with root package name */
    private boolean[] f22585o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f22586p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f22587q;

    /* renamed from: r, reason: collision with root package name */
    private String f22588r;

    /* renamed from: s, reason: collision with root package name */
    private String f22589s;

    /* renamed from: t, reason: collision with root package name */
    private String f22590t;

    /* renamed from: u, reason: collision with root package name */
    private String f22591u;

    /* renamed from: v, reason: collision with root package name */
    private String f22592v;

    /* renamed from: w, reason: collision with root package name */
    private String f22593w;

    /* renamed from: x, reason: collision with root package name */
    private String f22594x;

    /* renamed from: y, reason: collision with root package name */
    private String f22595y;

    /* renamed from: z, reason: collision with root package name */
    private String f22596z;

    public servvalidarcorreozerobounce(int i10) {
        super(i10, new u0(servvalidarcorreozerobounce.class), "");
    }

    private void k(String str, String str2, long j10, String str3, String[] strArr, boolean[] zArr) {
        this.f22588r = str;
        this.f22589s = str2;
        this.f22580j = j10;
        this.f22590t = str3;
        this.E = strArr;
        this.F = zArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        boolean[] zArr = {false};
        j(hVar.k("AutBinW"), hVar.k("TokenRestric"), d0.lval(hVar.k("ClienteId")), hVar.k("CorreoElectronico"), strArr, zArr);
        hVar.b("Mensaje", d0.trim(strArr[0]));
        hVar.b("correoValido", d0.trim(d0.booltostr(zArr[0])));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.E[0] = this.f22591u;
        this.F[0] = this.f22583m;
        h();
        g();
    }

    public void j(String str, String str2, long j10, String str3, String[] strArr, boolean[] zArr) {
        k(str, str2, j10, str3, strArr, zArr);
    }

    public void l() {
        this.f22591u = "";
        this.f22581k = "";
        this.f22585o = new boolean[1];
        this.f22592v = "";
        this.f22593w = "";
        this.f22594x = "";
        this.f22582l = new String[1];
        this.H = new SdtSDTService(this.f28598a, this.f28599b);
        this.f22595y = "";
        this.C = new s6.c();
        this.D = new SdtSDT_RequestZeroBounce(this.f28598a, this.f28599b);
        this.f22596z = "";
        this.G = new SdtSDT_Response_zeroBounce(this.f28598a, this.f28599b);
        this.f22581k = "servValidarCorreoZeroBounce";
    }

    protected void m() {
        b2.h hVar;
        StringBuilder sb2;
        int h10;
        String sb3;
        this.f22585o[0] = this.f22584n;
        this.f22582l[0] = this.f22592v;
        new lsecurebinw_003(this.f28598a, this.f28599b).j(this.f22588r, this.f22580j, true, this.f22581k, this.f22585o, this.f22582l);
        boolean z10 = this.f22585o[0];
        this.f22584n = z10;
        String[] strArr = this.f22582l;
        this.f22592v = strArr[0];
        if (z10) {
            strArr[0] = this.f22593w;
            new prc_obtpropiedad_local(this.f28598a, this.f28599b).j("ACT_VALIDACION_CORREO", this.f22582l);
            this.f22593w = this.f22582l[0];
            short lval = (short) d0.lval(d0.trim(r0));
            this.f22579i = lval;
            if (lval == 1) {
                this.f22582l[0] = this.f22594x;
                new prc_servicioslocal(this.f28598a, this.f28599b).j("validacorreoauth", this.f22582l);
                String str = this.f22582l[0];
                this.f22594x = str;
                this.H.fromJSonString(str, null);
                this.f22595y = this.H.getgxTv_SdtSDTService_Servicioname();
                this.C.q(this.H.getgxTv_SdtSDTService_Serviciohost());
                this.C.s(this.H.getgxTv_SdtSDTService_Servicioport());
                this.C.v(this.H.getgxTv_SdtSDTService_Serviciosecure());
                this.C.p(this.H.getgxTv_SdtSDTService_Serviciobaseurl());
                this.C.b(HttpHeaders.CACHE_CONTROL, "no-cache");
                this.D.setgxTv_SdtSDT_RequestZeroBounce_Correoelectronico(this.f22590t);
                String jSonString = this.D.toJSonString(false, true);
                this.f22596z = jSonString;
                this.C.d(jSonString);
                this.C.f(HttpMethods.POST, this.f22595y);
                this.f22596z = this.C.o();
                if (this.C.h() != 0) {
                    this.f22591u = "*Ocurrió un error al validar su correo electrónico, favor de intentar mas tarde.";
                    this.f22586p = true;
                    this.f22583m = false;
                    this.f22587q = this.C.h() != 0;
                    this.f22591u = this.C.i();
                    b2.h m10 = b2.a.f5233a.m();
                    this.A = m10;
                    m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f22581k));
                    hVar = this.A;
                    sb2 = new StringBuilder();
                    h10 = this.C.h();
                } else if (this.C.n() == 200) {
                    String o10 = this.C.o();
                    this.f22596z = o10;
                    this.G.fromJSonString(o10, null);
                    this.f22586p = this.G.getgxTv_SdtSDT_Response_zeroBounce_Error();
                    this.f22591u = this.G.getgxTv_SdtSDT_Response_zeroBounce_Message();
                    this.f22583m = this.G.getgxTv_SdtSDT_Response_zeroBounce_Valid();
                    if (this.f22586p) {
                        this.f22583m = false;
                        this.f22591u = "Ocurrió un error al validar su correo electrónico, favor de intentar mas tarde.";
                        b2.h m11 = b2.a.f5233a.m();
                        this.A = m11;
                        m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f22581k));
                        hVar = this.A;
                        sb3 = this.D.toJSonString(false, true) + " Response: " + this.f22596z;
                        hVar.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(sb3));
                        this.B = b2.a.f5233a.c("log_guarda_error", this.A);
                    }
                } else {
                    this.f22586p = true;
                    this.f22591u = "-Ocurrió un error al validar su correo electrónico, favor de intentar mas tarde.";
                    b2.h m12 = b2.a.f5233a.m();
                    this.A = m12;
                    m12.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f22581k));
                    hVar = this.A;
                    sb2 = new StringBuilder();
                    h10 = this.C.n();
                }
                sb2.append(d0.str(h10, 10, 2));
                sb2.append(" ");
                sb2.append(this.C.i());
                sb3 = sb2.toString();
                hVar.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(sb3));
                this.B = b2.a.f5233a.c("log_guarda_error", this.A);
            } else {
                this.f22583m = true;
            }
        } else {
            this.f22586p = true;
            this.f22591u = "Error de comunicación";
        }
        i();
    }
}
