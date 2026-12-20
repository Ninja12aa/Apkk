package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.google.api.client.http.HttpMethods;
import com.lacomerapp.mobile.lsecurebinw_003;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class servvalidartarjetavales extends y implements b2.g {
    private b2.h A;
    private b2.d B;
    private SdtSDTService_String C;
    private SdtPeticionValidaTarjeta D;
    private boolean[] E;
    private SdtSDTService F;
    private SdtSDTService[] G;
    private SdtRespuestaValidaTarjeta H;

    /* renamed from: i, reason: collision with root package name */
    private long f22615i;

    /* renamed from: j, reason: collision with root package name */
    private String f22616j;

    /* renamed from: k, reason: collision with root package name */
    private String f22617k;

    /* renamed from: l, reason: collision with root package name */
    private String[] f22618l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f22619m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f22620n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f22621o;

    /* renamed from: p, reason: collision with root package name */
    private boolean[] f22622p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f22623q;

    /* renamed from: r, reason: collision with root package name */
    private String f22624r;

    /* renamed from: s, reason: collision with root package name */
    private String f22625s;

    /* renamed from: t, reason: collision with root package name */
    private String f22626t;

    /* renamed from: u, reason: collision with root package name */
    private String f22627u;

    /* renamed from: v, reason: collision with root package name */
    private String f22628v;

    /* renamed from: w, reason: collision with root package name */
    private String f22629w;

    /* renamed from: x, reason: collision with root package name */
    private String f22630x;

    /* renamed from: y, reason: collision with root package name */
    private String f22631y;

    /* renamed from: z, reason: collision with root package name */
    private b2.h f22632z;

    public servvalidartarjetavales(int i10) {
        super(i10, new u0(servvalidartarjetavales.class), "");
    }

    private void k(String str, String str2, long j10, String str3, boolean[] zArr) {
        this.f22624r = str;
        this.f22625s = str2;
        this.f22615i = j10;
        this.f22626t = str3;
        this.E = zArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        boolean[] zArr = {false};
        j(hVar.k("AutBinW"), hVar.k("TokenRestric"), d0.lval(hVar.k("ClienteId")), hVar.k("Tarjeta"), zArr);
        hVar.b("ProcesoExitoso", d0.trim(d0.booltostr(zArr[0])));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.E[0] = this.f22619m;
        h();
        g();
    }

    public void j(String str, String str2, long j10, String str3, boolean[] zArr) {
        k(str, str2, j10, str3, zArr);
    }

    public void l() {
        this.f22616j = "";
        this.f22627u = "";
        this.f22628v = "";
        this.F = new SdtSDTService(this.f28598a, this.f28599b);
        this.G = new SdtSDTService[1];
        this.f22629w = "";
        this.D = new SdtPeticionValidaTarjeta(this.f28598a, this.f28599b);
        this.f22630x = "";
        this.C = new SdtSDTService_String(this.f28598a, this.f28599b);
        this.f22631y = "";
        this.f22622p = new boolean[1];
        this.f22617k = "";
        this.f22618l = new String[1];
        this.H = new SdtRespuestaValidaTarjeta(this.f28598a, this.f28599b);
        this.f22616j = "servValidarTarjetaVales";
    }

    protected void m() {
        this.f22622p[0] = this.f22620n;
        this.f22618l[0] = this.f22627u;
        new lsecurebinw_003(this.f28598a, this.f28599b).j(this.f22624r, this.f22615i, false, this.f22616j, this.f22622p, this.f22618l);
        boolean z10 = this.f22622p[0];
        this.f22620n = z10;
        String[] strArr = this.f22618l;
        this.f22627u = strArr[0];
        if (z10) {
            String str = this.f22628v;
            this.f22617k = str;
            strArr[0] = str;
            new lpem_001e(this.f28598a, this.f28599b).j("ValesElectronicos_ValidaTarjeta", this.f22618l);
            String str2 = this.f22618l[0];
            this.f22617k = str2;
            this.f22628v = str2;
            b2.h m10 = b2.a.f5233a.m();
            this.f22632z = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f22628v));
            this.G[0] = this.F;
            b2.h c10 = b2.a.f5233a.c("obtieneparametrosservicio", this.f22632z);
            this.A = c10;
            if (c10 != null) {
                b2.d dVar = (b2.d) c10.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                this.B = dVar;
                if (dVar != null) {
                    if (this.F == null) {
                        this.F = new SdtSDTService(this.f28598a, this.f28599b);
                    }
                    this.F.entitytosdt(this.B);
                }
            }
            String trim = d0.trim(this.F.getgxTv_SdtSDTService_Servicioname());
            this.f22629w = trim;
            this.F.setgxTv_SdtSDTService_Serviciourl(trim);
            this.F.setgxTv_SdtSDTService_Serviciometodo(HttpMethods.POST);
            this.F.setgxTv_SdtSDTService_Serviciolog(this.f22616j);
            this.D.setgxTv_SdtPeticionValidaTarjeta_Tarjeta(d0.lval(this.f22626t));
            String jSonString = this.D.toJSonString(false, true);
            this.f22630x = jSonString;
            this.C.setgxTv_SdtSDTService_String_Valor(jSonString);
            this.F.getgxTv_SdtSDTService_Strings().l(this.C, 0);
            String jSonString2 = this.F.toJSonString(false, true);
            this.f22631y = jSonString2;
            this.f22617k = jSonString2;
            this.f22618l[0] = jSonString2;
            new lpem_001e(this.f28598a, this.f28599b).j(this.f22631y, this.f22618l);
            String str3 = this.f22618l[0];
            this.f22617k = str3;
            this.f22631y = str3;
            b2.h m11 = b2.a.f5233a.m();
            this.f22632z = m11;
            String[] strArr2 = this.f22618l;
            String str4 = this.f22631y;
            strArr2[0] = str4;
            m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(str4));
            this.f22622p[0] = this.f22621o;
            b2.h c11 = b2.a.f5233a.c("httpclient_execute", this.f22632z);
            this.A = c11;
            if (c11 != null) {
                this.f22631y = c11.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                this.f22621o = d0.boolval(this.A.k("2"));
            }
            String str5 = this.f22631y;
            this.f22617k = str5;
            this.f22618l[0] = str5;
            new lpem_001d(this.f28598a, this.f28599b).j(this.f22631y, this.f22618l);
            String str6 = this.f22618l[0];
            this.f22617k = str6;
            this.f22631y = str6;
            this.f22623q = this.F.fromJSonString(str6, null);
            if (this.f22621o) {
                this.f22619m = false;
                b2.h m12 = b2.a.f5233a.m();
                this.f22632z = m12;
                m12.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f22616j));
                this.f22632z.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim("Error : " + d0.trim(d0.str(this.F.getgxTv_SdtSDTService_Servicioerrcode(), 4, 0)) + " " + d0.trim(this.F.getgxTv_SdtSDTService_Servicioerrdescription())));
                this.A = b2.a.f5233a.c("log_guarda_error", this.f22632z);
            } else {
                this.H.fromJSonString(this.F.getgxTv_SdtSDTService_Servicioresponse(), null);
                this.f22619m = this.H.getgxTv_SdtRespuestaValidaTarjeta_Isvalid();
            }
        } else {
            this.f22619m = false;
        }
        i();
    }
}
