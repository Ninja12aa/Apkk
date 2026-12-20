package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.google.api.client.http.HttpMethods;
import com.lacomerapp.mobile.lsecurebinw_003;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class servcalificarapp extends y implements b2.g {
    private b2.h A;
    private b2.h B;
    private b2.d C;
    private boolean[] D;
    private SdtSDTCalificaApp E;
    private SdtSDTService F;
    private SdtSDTService[] G;

    /* renamed from: i, reason: collision with root package name */
    private short f22343i;

    /* renamed from: j, reason: collision with root package name */
    private long f22344j;

    /* renamed from: k, reason: collision with root package name */
    private long f22345k;

    /* renamed from: l, reason: collision with root package name */
    private String f22346l;

    /* renamed from: m, reason: collision with root package name */
    private String f22347m;

    /* renamed from: n, reason: collision with root package name */
    private String[] f22348n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f22349o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f22350p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f22351q;

    /* renamed from: r, reason: collision with root package name */
    private boolean[] f22352r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f22353s;

    /* renamed from: t, reason: collision with root package name */
    private String f22354t;

    /* renamed from: u, reason: collision with root package name */
    private String f22355u;

    /* renamed from: v, reason: collision with root package name */
    private String f22356v;

    /* renamed from: w, reason: collision with root package name */
    private String f22357w;

    /* renamed from: x, reason: collision with root package name */
    private String f22358x;

    /* renamed from: y, reason: collision with root package name */
    private String f22359y;

    /* renamed from: z, reason: collision with root package name */
    private String f22360z;

    public servcalificarapp(int i10) {
        super(i10, new u0(servcalificarapp.class), "");
    }

    private void k(String str, String str2, short s10, long j10, long j11, boolean[] zArr) {
        this.f22354t = str;
        this.f22355u = str2;
        this.f22343i = s10;
        this.f22344j = j10;
        this.f22345k = j11;
        this.D = zArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        boolean[] zArr = {false};
        j(hVar.k("AutBinW"), hVar.k("TokenRestric"), (short) d0.lval(hVar.k("TipoAccionId")), d0.lval(hVar.k("ClienteId")), d0.lval(hVar.k("PedidoId")), zArr);
        hVar.b("CalificaApp", d0.trim(d0.booltostr(zArr[0])));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.D[0] = this.f22349o;
        h();
        g();
    }

    public void j(String str, String str2, short s10, long j10, long j11, boolean[] zArr) {
        k(str, str2, s10, j10, j11, zArr);
    }

    public void l() {
        this.f22346l = "";
        this.f22356v = "";
        this.f22357w = "";
        this.f22358x = "";
        this.F = new SdtSDTService(this.f28598a, this.f28599b);
        this.G = new SdtSDTService[1];
        this.f22359y = "";
        this.f22352r = new boolean[1];
        this.f22347m = "";
        this.f22348n = new String[1];
        this.f22360z = "";
        this.E = new SdtSDTCalificaApp(this.f28598a, this.f28599b);
        this.f22346l = "servCalificarApp";
    }

    protected void m() {
        this.f22352r[0] = this.f22350p;
        this.f22348n[0] = this.f22356v;
        new lsecurebinw_003(this.f28598a, this.f28599b).j(this.f22354t, this.f22344j, true, this.f22346l, this.f22352r, this.f22348n);
        boolean z10 = this.f22352r[0];
        this.f22350p = z10;
        this.f22356v = this.f22348n[0];
        if (z10) {
            this.f22357w = "CalificaApp";
            this.f22358x = this.f22357w + "?";
            this.f22358x = d0.trim(this.f22358x) + "&tipoAccion=" + d0.trim(d0.str(this.f22343i, 4, 0));
            this.f22358x = d0.trim(this.f22358x) + "&clieId=" + d0.trim(d0.str(this.f22344j, 10, 0));
            this.f22358x = d0.trim(this.f22358x) + "&pediId=" + d0.trim(d0.str(this.f22345k, 10, 0));
            b2.h m10 = b2.a.f5233a.m();
            this.A = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f22357w));
            this.A.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(new lpem_001e(this.f28598a, this.f28599b).k(this.f22357w)));
            this.G[0] = this.F;
            b2.h c10 = b2.a.f5233a.c("obtieneparametrosservicio", this.A);
            this.B = c10;
            if (c10 != null) {
                b2.d dVar = (b2.d) c10.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                this.C = dVar;
                if (dVar != null) {
                    if (this.F == null) {
                        this.F = new SdtSDTService(this.f28598a, this.f28599b);
                    }
                    this.F.entitytosdt(this.C);
                }
            }
            this.F.setgxTv_SdtSDTService_Serviciometodo(HttpMethods.GET);
            this.F.setgxTv_SdtSDTService_Serviciourl(this.f22358x);
            this.F.setgxTv_SdtSDTService_Serviciolog(this.f22346l);
            String jSonString = this.F.toJSonString(false, true);
            this.f22359y = jSonString;
            this.f22347m = jSonString;
            this.f22348n[0] = jSonString;
            new lpem_001e(this.f28598a, this.f28599b).j(this.f22359y, this.f22348n);
            String str = this.f22348n[0];
            this.f22347m = str;
            this.f22359y = str;
            b2.h m11 = b2.a.f5233a.m();
            this.A = m11;
            String[] strArr = this.f22348n;
            String str2 = this.f22359y;
            strArr[0] = str2;
            m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(str2));
            this.f22352r[0] = this.f22351q;
            b2.h c11 = b2.a.f5233a.c("httpclient_execute", this.A);
            this.B = c11;
            if (c11 != null) {
                this.f22359y = c11.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                this.f22351q = d0.boolval(this.B.k("2"));
            }
            String str3 = this.f22359y;
            this.f22347m = str3;
            this.f22348n[0] = str3;
            new lpem_001d(this.f28598a, this.f28599b).j(this.f22359y, this.f22348n);
            String str4 = this.f22348n[0];
            this.f22347m = str4;
            this.f22359y = str4;
            this.f22353s = this.F.fromJSonString(str4, null);
            String str5 = this.F.getgxTv_SdtSDTService_Servicioresponse();
            this.f22360z = str5;
            if (this.f22351q) {
                this.f22349o = false;
                b2.h m12 = b2.a.f5233a.m();
                this.A = m12;
                m12.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f22346l));
                this.A.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim("Error de ejecución ->" + this.f22360z));
                this.B = b2.a.f5233a.c("log_guarda", this.A);
            } else {
                this.E.fromJSonString(str5, null);
                if (this.E.getgxTv_SdtSDTCalificaApp_Status() == 0) {
                    this.f22349o = true;
                }
            }
            i();
        }
        this.f22349o = false;
        i();
    }
}
