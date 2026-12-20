package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.google.api.client.http.HttpMethods;
import com.lacomerapp.mobile.lsecurebinw_003;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class servguardasucursalfavorita extends y implements b2.g {
    private String A;
    private String B;
    private String C;
    private String D;
    private String E;
    private String F;
    private b2.h G;
    private b2.h H;
    private b2.d I;
    private SdtSDTSucursalFavorita J;
    private boolean[] K;
    private String[] L;
    private SdtSDTService M;
    private SdtSDTService[] N;
    private SdtSDTService_String O;

    /* renamed from: i, reason: collision with root package name */
    private int f22379i;

    /* renamed from: j, reason: collision with root package name */
    private long f22380j;

    /* renamed from: k, reason: collision with root package name */
    private String f22381k;

    /* renamed from: l, reason: collision with root package name */
    private String f22382l;

    /* renamed from: m, reason: collision with root package name */
    private String[] f22383m;

    /* renamed from: n, reason: collision with root package name */
    private String f22384n;

    /* renamed from: o, reason: collision with root package name */
    private String f22385o;

    /* renamed from: p, reason: collision with root package name */
    private String f22386p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f22387q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f22388r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f22389s;

    /* renamed from: t, reason: collision with root package name */
    private boolean[] f22390t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f22391u;

    /* renamed from: v, reason: collision with root package name */
    private String f22392v;

    /* renamed from: w, reason: collision with root package name */
    private String f22393w;

    /* renamed from: x, reason: collision with root package name */
    private String f22394x;

    /* renamed from: y, reason: collision with root package name */
    private String f22395y;

    /* renamed from: z, reason: collision with root package name */
    private String f22396z;

    public servguardasucursalfavorita(int i10) {
        super(i10, new u0(servguardasucursalfavorita.class), "");
    }

    private void k(String str, String str2, long j10, int i10, String str3, String str4, String str5, String str6, boolean[] zArr, String[] strArr) {
        this.f22392v = str;
        this.f22393w = str2;
        this.f22380j = j10;
        this.f22379i = i10;
        this.f22394x = str3;
        this.f22395y = str4;
        this.f22396z = str5;
        this.A = str6;
        this.K = zArr;
        this.L = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        boolean[] zArr = {false};
        String[] strArr = {""};
        j(hVar.k("AutBinW"), hVar.k("TokenRestric"), d0.lval(hVar.k("ClienteId")), (int) d0.lval(hVar.k("SucursalId")), hVar.k("Calle"), hVar.k("NumeroExterior"), hVar.k("NumeroInterior"), hVar.k("CodigoPostal"), zArr, strArr);
        hVar.b("GuardadoExitoso", d0.trim(d0.booltostr(zArr[0])));
        hVar.b("Mensaje", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.K[0] = this.f22387q;
        this.L[0] = this.B;
        h();
        g();
    }

    public void j(String str, String str2, long j10, int i10, String str3, String str4, String str5, String str6, boolean[] zArr, String[] strArr) {
        k(str, str2, j10, i10, str3, str4, str5, str6, zArr, strArr);
    }

    public void l() {
        this.B = "";
        this.f22381k = "";
        this.C = "";
        this.D = "";
        this.M = new SdtSDTService(this.f28598a, this.f28599b);
        this.N = new SdtSDTService[1];
        this.J = new SdtSDTSucursalFavorita(this.f28598a, this.f28599b);
        this.E = "";
        this.O = new SdtSDTService_String(this.f28598a, this.f28599b);
        this.F = "";
        this.f22390t = new boolean[1];
        this.f22382l = "";
        this.f22383m = new String[1];
        this.f22384n = "";
        this.f22385o = "";
        this.f22386p = "";
        this.f22381k = "servGuardaSucursalFavorita";
    }

    protected void m() {
        String str;
        this.f22390t[0] = this.f22388r;
        this.f22383m[0] = this.C;
        new lsecurebinw_003(this.f28598a, this.f28599b).j(this.f22392v, this.f22380j, true, this.f22381k, this.f22390t, this.f22383m);
        boolean z10 = this.f22390t[0];
        this.f22388r = z10;
        this.C = this.f22383m[0];
        if (z10) {
            this.D = "GuardaSucursalRecogeFav";
            b2.h m10 = b2.a.f5233a.m();
            this.G = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.D));
            this.G.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(new lpem_001e(this.f28598a, this.f28599b).k(this.D)));
            this.N[0] = this.M;
            b2.h c10 = b2.a.f5233a.c("obtieneparametrosservicio", this.G);
            this.H = c10;
            if (c10 != null) {
                b2.d dVar = (b2.d) c10.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                this.I = dVar;
                if (dVar != null) {
                    if (this.M == null) {
                        this.M = new SdtSDTService(this.f28598a, this.f28599b);
                    }
                    this.M.entitytosdt(this.I);
                }
            }
            this.J.setgxTv_SdtSDTSucursalFavorita_Clieid(this.f22380j);
            this.J.setgxTv_SdtSDTSucursalFavorita_Succid(this.f22379i);
            if (d0.strcmp("", this.f22394x) == 0) {
                this.J.setgxTv_SdtSDTSucursalFavorita_Calle(" ");
            } else {
                this.J.setgxTv_SdtSDTSucursalFavorita_Calle(this.f22394x);
            }
            if (d0.strcmp("", this.f22395y) == 0) {
                this.J.setgxTv_SdtSDTSucursalFavorita_Numext(" ");
            } else {
                this.J.setgxTv_SdtSDTSucursalFavorita_Numext(this.f22395y);
            }
            if (d0.strcmp("", this.f22396z) == 0) {
                this.J.setgxTv_SdtSDTSucursalFavorita_Numint(" ");
            } else {
                this.J.setgxTv_SdtSDTSucursalFavorita_Numint(this.f22396z);
            }
            this.J.setgxTv_SdtSDTSucursalFavorita_Cp(this.A);
            this.E = this.J.toJSonString(false, true);
            SdtSDTService_String sdtSDTService_String = new SdtSDTService_String(this.f28598a, this.f28599b);
            this.O = sdtSDTService_String;
            sdtSDTService_String.setgxTv_SdtSDTService_String_Valor(this.E);
            this.M.getgxTv_SdtSDTService_Strings().l(this.O, 0);
            this.M.setgxTv_SdtSDTService_Serviciolog(this.f22381k);
            this.M.setgxTv_SdtSDTService_Serviciourl(this.D);
            this.M.setgxTv_SdtSDTService_Serviciometodo(HttpMethods.POST);
            String jSonString = this.M.toJSonString(false, true);
            this.F = jSonString;
            this.f22382l = jSonString;
            this.f22383m[0] = jSonString;
            new lpem_001e(this.f28598a, this.f28599b).j(this.F, this.f22383m);
            String str2 = this.f22383m[0];
            this.f22382l = str2;
            this.F = str2;
            b2.h m11 = b2.a.f5233a.m();
            this.G = m11;
            String[] strArr = this.f22383m;
            String str3 = this.F;
            strArr[0] = str3;
            m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(str3));
            this.f22390t[0] = this.f22389s;
            b2.h c11 = b2.a.f5233a.c("httpclient_execute", this.G);
            this.H = c11;
            if (c11 != null) {
                this.F = c11.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                this.f22389s = d0.boolval(this.H.k("2"));
            }
            String str4 = this.F;
            this.f22382l = str4;
            this.f22383m[0] = str4;
            new lpem_001d(this.f28598a, this.f28599b).j(this.F, this.f22383m);
            String str5 = this.f22383m[0];
            this.f22382l = str5;
            this.F = str5;
            this.f22391u = this.M.fromJSonString(str5, null);
            if (!this.f22389s) {
                this.f22387q = true;
                i();
            } else {
                this.f22387q = false;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(d0.trim(d0.str(this.M.getgxTv_SdtSDTService_Servicioerrcode(), 4, 0)));
                sb2.append(d0.trim(this.M.getgxTv_SdtSDTService_Servicioerrdescription()));
                str = "No se ha podido guardar su tienda favorita, favor de intentar más tarde.";
            }
        } else {
            this.f22387q = false;
            str = "Error de comunicación";
        }
        this.B = str;
        i();
    }
}
