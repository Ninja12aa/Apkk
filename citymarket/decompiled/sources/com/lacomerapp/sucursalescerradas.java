package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.google.api.client.http.HttpMethods;
import com.google.api.client.http.HttpStatusCodes;
import h2.d0;
import h2.u0;
import h2.y;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public final class sucursalescerradas extends y implements b2.g {
    private SdtRespuestaSuccCerradas A;
    private SdtRespuestaSuccCerradas B;
    private SdtRespuestaSuccCerradas_sucusales C;
    private SdtSDTService D;

    /* renamed from: i, reason: collision with root package name */
    private short f22681i;

    /* renamed from: j, reason: collision with root package name */
    private int f22682j;

    /* renamed from: k, reason: collision with root package name */
    private String[] f22683k;

    /* renamed from: l, reason: collision with root package name */
    private String f22684l;

    /* renamed from: m, reason: collision with root package name */
    private String f22685m;

    /* renamed from: n, reason: collision with root package name */
    private String f22686n;

    /* renamed from: o, reason: collision with root package name */
    private String f22687o;

    /* renamed from: p, reason: collision with root package name */
    private String f22688p;

    /* renamed from: q, reason: collision with root package name */
    private String f22689q;

    /* renamed from: r, reason: collision with root package name */
    private String f22690r;

    /* renamed from: s, reason: collision with root package name */
    private String f22691s;

    /* renamed from: t, reason: collision with root package name */
    private String f22692t;

    /* renamed from: u, reason: collision with root package name */
    private b2.h f22693u;

    /* renamed from: v, reason: collision with root package name */
    private b2.h f22694v;

    /* renamed from: w, reason: collision with root package name */
    private SdtRespuestaSuccCerradas[] f22695w;

    /* renamed from: x, reason: collision with root package name */
    private short[] f22696x;

    /* renamed from: y, reason: collision with root package name */
    private String[] f22697y;

    /* renamed from: z, reason: collision with root package name */
    private s6.c f22698z;

    public sucursalescerradas(int i10) {
        super(i10, new u0(sucursalescerradas.class), "");
    }

    private void k(String str, SdtRespuestaSuccCerradas[] sdtRespuestaSuccCerradasArr, short[] sArr, String[] strArr) {
        this.f22686n = str;
        this.f22695w = sdtRespuestaSuccCerradasArr;
        this.f22696x = sArr;
        this.f22697y = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtRespuestaSuccCerradas[] sdtRespuestaSuccCerradasArr = {new SdtRespuestaSuccCerradas()};
        String[] strArr = {""};
        j(hVar.k("Formato"), sdtRespuestaSuccCerradasArr, new short[]{0}, strArr);
        b2.d j10 = b2.a.f5233a.j("", "RespuestaSuccCerradas", null);
        SdtRespuestaSuccCerradas sdtRespuestaSuccCerradas = sdtRespuestaSuccCerradasArr[0];
        if (sdtRespuestaSuccCerradas != null) {
            sdtRespuestaSuccCerradas.sdttoentity(j10);
        }
        hVar.b("fmtRespuestaSuccCerradas", j10);
        hVar.b("CodError", d0.trim(d0.str(r2[0], 4, 0)));
        hVar.b("Mensaje", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f22695w[0] = this.A;
        this.f22696x[0] = this.f22681i;
        this.f22697y[0] = this.f22687o;
        h();
        g();
    }

    public void j(String str, SdtRespuestaSuccCerradas[] sdtRespuestaSuccCerradasArr, short[] sArr, String[] strArr) {
        k(str, sdtRespuestaSuccCerradasArr, sArr, strArr);
    }

    public void l() {
        this.A = new SdtRespuestaSuccCerradas(this.f28598a, this.f28599b);
        this.f22687o = "";
        this.f22688p = "";
        this.f22683k = new String[1];
        this.D = new SdtSDTService(this.f28598a, this.f28599b);
        this.f22698z = new s6.c();
        this.f22689q = "";
        this.f22690r = "";
        this.f22691s = "";
        this.f22685m = "";
        this.B = new SdtRespuestaSuccCerradas(this.f28598a, this.f28599b);
        this.f22684l = "";
        this.f22692t = "";
        this.C = new SdtRespuestaSuccCerradas_sucusales(this.f28598a, this.f28599b);
        this.f22684l = "SucursalesCerradas";
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x01b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void m() {
        StringBuilder sb2;
        int h10;
        String sb3;
        String str;
        this.f22683k[0] = this.f22688p;
        new prc_servicioslocal(this.f28598a, this.f28599b).j("SucursalesCerradas", this.f22683k);
        String str2 = this.f22683k[0];
        this.f22688p = str2;
        this.D.fromJSonString(str2, null);
        if (d0.strcmp("", this.f22687o) == 0 && d0.strcmp(this.f22687o, "") == 0) {
            this.f22698z.b("Content-type", "application/json; charset=utf-8");
            this.f22698z.q(this.D.getgxTv_SdtSDTService_Serviciohost());
            this.f22698z.p(this.D.getgxTv_SdtSDTService_Serviciobaseurl());
            this.f22698z.v(this.D.getgxTv_SdtSDTService_Serviciosecure());
            if (this.D.getgxTv_SdtSDTService_Servicioport() != 0) {
                this.f22698z.s(this.D.getgxTv_SdtSDTService_Servicioport());
            }
            this.f22689q = "Host:" + this.D.getgxTv_SdtSDTService_Serviciohost() + "--Port:" + d0.str(this.f22698z.l(), 10, 2) + "--BaseURL:" + this.f22698z.g();
            this.f22698z.f(HttpMethods.POST, this.D.getgxTv_SdtSDTService_Servicioname());
            StringBuilder sb4 = new StringBuilder();
            sb4.append(this.f22689q);
            sb4.append(d0.newLine());
            sb4.append(this.f22691s);
            this.f22690r = sb4.toString();
            if (this.f22698z.h() == 0) {
                this.f22685m = this.f22698z.o();
                this.f22690r += "SucursalesCerradasResponse:" + this.f22685m + d0.newLine();
                if (this.f22698z.n() == 200) {
                    this.f22681i = (short) 0;
                    this.B.fromJSonString(this.f22685m, null);
                    b2.h m10 = b2.a.f5233a.m();
                    this.f22693u = m10;
                    m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f22684l));
                    this.f22693u.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim("Recupera " + this.B.toJSonString(false, true)));
                    this.f22694v = b2.a.f5233a.c("log_guarda_error", this.f22693u);
                    if (d0.strcmp(this.f22686n, "lacomer") == 0) {
                        str = "Comer";
                    } else if (d0.strcmp(this.f22686n, "fresko") == 0) {
                        str = "Fresko";
                    } else if (d0.strcmp(this.f22686n, "city") == 0) {
                        str = "City";
                    } else {
                        if (d0.strcmp(this.f22686n, "sumesa") == 0) {
                            str = "Sumesa";
                        }
                        this.A = new SdtRespuestaSuccCerradas(this.f28598a, this.f28599b);
                        this.f22682j = 1;
                        while (this.f22682j <= this.B.getgxTv_SdtRespuestaSuccCerradas_Sucusales().size()) {
                            SdtRespuestaSuccCerradas_sucusales sdtRespuestaSuccCerradas_sucusales = (SdtRespuestaSuccCerradas_sucusales) this.B.getgxTv_SdtRespuestaSuccCerradas_Sucusales().elementAt(this.f22682j - 1);
                            this.C = sdtRespuestaSuccCerradas_sucusales;
                            if (d0.like(sdtRespuestaSuccCerradas_sucusales.getgxTv_SdtRespuestaSuccCerradas_sucusales_Succdesc(), d0.padr("%" + this.f22692t + "%", HttpStatusCodes.STATUS_CODE_OK, "%"), PolyshapeWriter.KEY_SEPERATOR)) {
                                this.A.getgxTv_SdtRespuestaSuccCerradas_Sucusales().l(this.C, 0);
                            }
                            this.f22682j++;
                        }
                        this.f22690r += "Por Formato: " + this.B.toJSonString(false, true);
                    }
                    this.f22692t = str;
                    this.A = new SdtRespuestaSuccCerradas(this.f28598a, this.f28599b);
                    this.f22682j = 1;
                    while (this.f22682j <= this.B.getgxTv_SdtRespuestaSuccCerradas_Sucusales().size()) {
                    }
                    this.f22690r += "Por Formato: " + this.B.toJSonString(false, true);
                } else if (this.f22698z.n() == 400) {
                    this.f22681i = (short) 4;
                    sb3 = "Error 400 en la respuesta del servicio.";
                    this.f22687o = sb3;
                    b2.h m11 = b2.a.f5233a.m();
                    this.f22693u = m11;
                    m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("LogSuccCerradas"));
                    this.f22693u.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f22687o));
                    this.f22694v = b2.a.f5233a.c("log_guarda_error", this.f22693u);
                } else {
                    this.f22681i = (short) 3;
                    sb2 = new StringBuilder();
                    sb2.append("Error no identificado en la respuesta del servicio Status Code: ( ");
                    h10 = this.f22698z.n();
                }
            } else {
                this.f22681i = (short) 4;
                sb2 = new StringBuilder();
                sb2.append("Error no identificado en la respuesta del servicio Error Code: ( ");
                h10 = this.f22698z.h();
            }
            sb2.append(d0.trim(d0.str(h10, 10, 2)));
            sb2.append(" ).");
            sb3 = sb2.toString();
            this.f22687o = sb3;
            b2.h m112 = b2.a.f5233a.m();
            this.f22693u = m112;
            m112.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("LogSuccCerradas"));
            this.f22693u.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f22687o));
            this.f22694v = b2.a.f5233a.c("log_guarda_error", this.f22693u);
        } else {
            this.f22681i = (short) 1;
        }
        b2.h m12 = b2.a.f5233a.m();
        this.f22693u = m12;
        m12.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("LogSuccCerradas"));
        this.f22693u.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f22690r));
        this.f22694v = b2.a.f5233a.c("log_guarda", this.f22693u);
        i();
    }
}
