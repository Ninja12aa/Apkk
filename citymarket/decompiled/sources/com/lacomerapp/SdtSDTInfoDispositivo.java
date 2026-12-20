package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTInfoDispositivo extends com.genexus.xml.c {
    private static HashMap X = new HashMap();
    protected short A;
    protected long B;
    protected String C;
    protected String D;
    protected boolean E;
    protected boolean F;
    protected boolean G;
    protected String H;
    protected String I;
    protected String J;
    protected String K;
    protected String L;
    protected String M;
    protected String N;
    protected String O;
    protected String P;
    protected String Q;
    protected String R;
    protected String S;
    protected String T;
    protected String U;
    protected String V;
    protected String W;

    /* renamed from: a, reason: collision with root package name */
    protected byte f12880a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f12881b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f12882c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f12883d;

    /* renamed from: e, reason: collision with root package name */
    protected byte f12884e;

    /* renamed from: f, reason: collision with root package name */
    protected byte f12885f;

    /* renamed from: g, reason: collision with root package name */
    protected byte f12886g;

    /* renamed from: h, reason: collision with root package name */
    protected byte f12887h;

    /* renamed from: i, reason: collision with root package name */
    protected byte f12888i;

    /* renamed from: j, reason: collision with root package name */
    protected byte f12889j;

    /* renamed from: k, reason: collision with root package name */
    protected byte f12890k;

    /* renamed from: l, reason: collision with root package name */
    protected byte f12891l;

    /* renamed from: m, reason: collision with root package name */
    protected byte f12892m;

    /* renamed from: n, reason: collision with root package name */
    protected byte f12893n;

    /* renamed from: o, reason: collision with root package name */
    protected byte f12894o;

    /* renamed from: p, reason: collision with root package name */
    protected byte f12895p;

    /* renamed from: q, reason: collision with root package name */
    protected byte f12896q;

    /* renamed from: r, reason: collision with root package name */
    protected byte f12897r;

    /* renamed from: s, reason: collision with root package name */
    protected byte f12898s;

    /* renamed from: t, reason: collision with root package name */
    protected byte f12899t;

    /* renamed from: u, reason: collision with root package name */
    protected byte f12900u;

    /* renamed from: v, reason: collision with root package name */
    protected byte f12901v;

    /* renamed from: w, reason: collision with root package name */
    protected byte f12902w;

    /* renamed from: x, reason: collision with root package name */
    protected byte f12903x;

    /* renamed from: y, reason: collision with root package name */
    protected byte f12904y;

    /* renamed from: z, reason: collision with root package name */
    protected short f12905z;

    public SdtSDTInfoDispositivo() {
        this(new u0(SdtSDTInfoDispositivo.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) X.get(str);
    }

    public String getgxTv_SdtSDTInfoDispositivo_Sesionaccion() {
        return this.H;
    }

    public byte getgxTv_SdtSDTInfoDispositivo_Sesionaccion_N() {
        return this.f12897r;
    }

    public String getgxTv_SdtSDTInfoDispositivo_Sesionappid() {
        return this.V;
    }

    public byte getgxTv_SdtSDTInfoDispositivo_Sesionappid_N() {
        return this.f12902w;
    }

    public String getgxTv_SdtSDTInfoDispositivo_Sesionappversioncode() {
        return this.M;
    }

    public byte getgxTv_SdtSDTInfoDispositivo_Sesionappversioncode_N() {
        return this.f12887h;
    }

    public long getgxTv_SdtSDTInfoDispositivo_Sesioncliid() {
        return this.B;
    }

    public byte getgxTv_SdtSDTInfoDispositivo_Sesioncliid_N() {
        return this.f12882c;
    }

    public String getgxTv_SdtSDTInfoDispositivo_Sesioncomen() {
        return this.I;
    }

    public byte getgxTv_SdtSDTInfoDispositivo_Sesioncomen_N() {
        return this.f12903x;
    }

    public String getgxTv_SdtSDTInfoDispositivo_Sesiondeviceformatoid() {
        return this.O;
    }

    public byte getgxTv_SdtSDTInfoDispositivo_Sesiondeviceformatoid_N() {
        return this.f12890k;
    }

    public byte getgxTv_SdtSDTInfoDispositivo_Sesiondevicenetworktype() {
        return this.f12894o;
    }

    public byte getgxTv_SdtSDTInfoDispositivo_Sesiondevicenetworktype_N() {
        return this.f12895p;
    }

    public String getgxTv_SdtSDTInfoDispositivo_Sesiondevicenetworkurlservice() {
        return this.Q;
    }

    public byte getgxTv_SdtSDTInfoDispositivo_Sesiondevicenetworkurlservice_N() {
        return this.f12893n;
    }

    public byte getgxTv_SdtSDTInfoDispositivo_Sesiondevicetype() {
        return this.f12884e;
    }

    public byte getgxTv_SdtSDTInfoDispositivo_Sesiondevicetype_N() {
        return this.f12885f;
    }

    public String getgxTv_SdtSDTInfoDispositivo_Sesionemail() {
        return this.P;
    }

    public byte getgxTv_SdtSDTInfoDispositivo_Sesionemail_N() {
        return this.f12892m;
    }

    public String getgxTv_SdtSDTInfoDispositivo_Sesionfoliopedido() {
        return this.N;
    }

    public byte getgxTv_SdtSDTInfoDispositivo_Sesionfoliopedido_N() {
        return this.f12889j;
    }

    public String getgxTv_SdtSDTInfoDispositivo_Sesionid() {
        return this.J;
    }

    public byte getgxTv_SdtSDTInfoDispositivo_Sesionid_N() {
        return this.f12880a;
    }

    public boolean getgxTv_SdtSDTInfoDispositivo_Sesionisservicegeo() {
        return this.E;
    }

    public byte getgxTv_SdtSDTInfoDispositivo_Sesionisservicegeo_N() {
        return this.f12901v;
    }

    public String getgxTv_SdtSDTInfoDispositivo_Sesionlanguage() {
        return this.C;
    }

    public byte getgxTv_SdtSDTInfoDispositivo_Sesionlanguage_N() {
        return this.f12888i;
    }

    public byte getgxTv_SdtSDTInfoDispositivo_Sesionloginestado() {
        return this.f12891l;
    }

    public String getgxTv_SdtSDTInfoDispositivo_Sesionnow() {
        return this.T;
    }

    public byte getgxTv_SdtSDTInfoDispositivo_Sesionnow_N() {
        return this.f12899t;
    }

    public String getgxTv_SdtSDTInfoDispositivo_Sesionnowdev() {
        return this.U;
    }

    public byte getgxTv_SdtSDTInfoDispositivo_Sesionnowdev_N() {
        return this.f12900u;
    }

    public String getgxTv_SdtSDTInfoDispositivo_Sesionosversion() {
        return this.L;
    }

    public byte getgxTv_SdtSDTInfoDispositivo_Sesionosversion_N() {
        return this.f12886g;
    }

    public String getgxTv_SdtSDTInfoDispositivo_Sesionpantalla() {
        return this.R;
    }

    public byte getgxTv_SdtSDTInfoDispositivo_Sesionpantalla_N() {
        return this.f12896q;
    }

    public String getgxTv_SdtSDTInfoDispositivo_Sesionsucid() {
        return this.W;
    }

    public byte getgxTv_SdtSDTInfoDispositivo_Sesionsucid_N() {
        return this.f12904y;
    }

    public String getgxTv_SdtSDTInfoDispositivo_Sesiontoken() {
        return this.S;
    }

    public byte getgxTv_SdtSDTInfoDispositivo_Sesiontoken_N() {
        return this.f12898s;
    }

    public String getgxTv_SdtSDTInfoDispositivo_Sesionubicacion() {
        return this.K;
    }

    public byte getgxTv_SdtSDTInfoDispositivo_Sesionubicacion_N() {
        return this.f12883d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.G = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.J = "";
        this.f12880a = (byte) 1;
        this.f12881b = (byte) 1;
        this.f12882c = (byte) 1;
        this.K = "";
        this.f12883d = (byte) 1;
        this.f12885f = (byte) 1;
        this.L = "";
        this.f12886g = (byte) 1;
        this.M = "";
        this.f12887h = (byte) 1;
        this.C = "";
        this.f12888i = (byte) 1;
        this.N = "";
        this.f12889j = (byte) 1;
        this.O = "";
        this.f12890k = (byte) 1;
        this.P = "";
        this.f12892m = (byte) 1;
        this.Q = "";
        this.f12893n = (byte) 1;
        this.f12895p = (byte) 1;
        this.R = "";
        this.f12896q = (byte) 1;
        this.H = "";
        this.f12897r = (byte) 1;
        this.S = "";
        this.f12898s = (byte) 1;
        this.T = "";
        this.f12899t = (byte) 1;
        this.U = "";
        this.f12900u = (byte) 1;
        this.f12901v = (byte) 1;
        this.V = "";
        this.f12902w = (byte) 1;
        this.I = "";
        this.f12903x = (byte) 1;
        this.W = "";
        this.f12904y = (byte) 1;
        this.D = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.G = false;
        this.D = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.A = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.D) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12905z = (short) 0;
                this.F = false;
                if (d0.strcmp2(jVar.h0(), "SesionID")) {
                    this.J = jVar.m0();
                    this.f12880a = (byte) 0;
                    this.F = true;
                    if (t02 > 0) {
                        this.f12905z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SesionCliId")) {
                    this.B = getnumericvalue(jVar.m0());
                    this.f12882c = (byte) 0;
                    this.F = true;
                    if (t02 > 0) {
                        this.f12905z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SesionUbicacion")) {
                    this.K = jVar.m0();
                    this.f12883d = (byte) 0;
                    this.F = true;
                    if (t02 > 0) {
                        this.f12905z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SesionDeviceType")) {
                    this.f12884e = (byte) getnumericvalue(jVar.m0());
                    this.f12885f = (byte) 0;
                    this.F = true;
                    if (t02 > 0) {
                        this.f12905z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SesionOSVersion")) {
                    this.L = jVar.m0();
                    this.f12886g = (byte) 0;
                    this.F = true;
                    if (t02 > 0) {
                        this.f12905z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SesionAppVersionCode")) {
                    this.M = jVar.m0();
                    this.f12887h = (byte) 0;
                    this.F = true;
                    if (t02 > 0) {
                        this.f12905z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SesionLanguage")) {
                    this.C = jVar.m0();
                    this.f12888i = (byte) 0;
                    this.F = true;
                    if (t02 > 0) {
                        this.f12905z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SesionFolioPedido")) {
                    this.N = jVar.m0();
                    this.f12889j = (byte) 0;
                    this.F = true;
                    if (t02 > 0) {
                        this.f12905z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SesionDeviceFormatoId")) {
                    this.O = jVar.m0();
                    this.f12890k = (byte) 0;
                    this.F = true;
                    if (t02 > 0) {
                        this.f12905z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SesionLoginEstado")) {
                    this.f12891l = (byte) getnumericvalue(jVar.m0());
                    this.F = true;
                    if (t02 > 0) {
                        this.f12905z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "sesionEmail")) {
                    this.P = jVar.m0();
                    this.f12892m = (byte) 0;
                    this.F = true;
                    if (t02 > 0) {
                        this.f12905z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SesionDeviceNetworkUrlService")) {
                    this.Q = jVar.m0();
                    this.f12893n = (byte) 0;
                    this.F = true;
                    if (t02 > 0) {
                        this.f12905z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SesionDeviceNetworkType")) {
                    this.f12894o = (byte) getnumericvalue(jVar.m0());
                    this.f12895p = (byte) 0;
                    this.F = true;
                    if (t02 > 0) {
                        this.f12905z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SesionPantalla")) {
                    this.R = jVar.m0();
                    this.f12896q = (byte) 0;
                    this.F = true;
                    if (t02 > 0) {
                        this.f12905z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SesionAccion")) {
                    this.H = jVar.m0();
                    this.f12897r = (byte) 0;
                    this.F = true;
                    if (t02 > 0) {
                        this.f12905z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SesionToken")) {
                    this.S = jVar.m0();
                    this.f12898s = (byte) 0;
                    this.F = true;
                    if (t02 > 0) {
                        this.f12905z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SesionNow")) {
                    this.T = jVar.m0();
                    this.f12899t = (byte) 0;
                    this.F = true;
                    if (t02 > 0) {
                        this.f12905z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SesionNowDev")) {
                    this.U = jVar.m0();
                    this.f12900u = (byte) 0;
                    this.F = true;
                    if (t02 > 0) {
                        this.f12905z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SesionIsServiceGeo")) {
                    this.E = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f12901v = (byte) 0;
                    this.F = true;
                    if (t02 > 0) {
                        this.f12905z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SesionAppId")) {
                    this.V = jVar.m0();
                    this.f12902w = (byte) 0;
                    this.F = true;
                    if (t02 > 0) {
                        this.f12905z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SesionComen")) {
                    this.I = jVar.m0();
                    this.f12903x = (byte) 0;
                    this.F = true;
                    if (t02 > 0) {
                        this.f12905z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SesionSucId")) {
                    this.W = jVar.m0();
                    this.f12904y = (byte) 0;
                    this.F = true;
                    if (t02 > 0) {
                        this.f12905z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.F) {
                    this.f12905z = (short) 1;
                    t02 = jVar.t0();
                }
                this.A = (short) (this.A + 1);
                if (this.f12905z == 0 || this.G) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.D);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.A * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("SesionID", d0.trim(this.J));
        dVar.b("SesionCliId", d0.trim(d0.str(this.B, 10, 0)));
        dVar.b("SesionUbicacion", d0.trim(this.K));
        dVar.b("SesionDeviceType", d0.trim(d0.str(this.f12884e, 1, 0)));
        dVar.b("SesionOSVersion", d0.trim(this.L));
        dVar.b("SesionAppVersionCode", d0.trim(this.M));
        dVar.b("SesionLanguage", d0.trim(this.C));
        dVar.b("SesionFolioPedido", d0.trim(this.N));
        dVar.b("SesionDeviceFormatoId", d0.trim(this.O));
        dVar.b("SesionLoginEstado", d0.trim(d0.str(this.f12891l, 2, 0)));
        dVar.b("sesionEmail", d0.trim(this.P));
        dVar.b("SesionDeviceNetworkUrlService", d0.trim(this.Q));
        dVar.b("SesionDeviceNetworkType", d0.trim(d0.str(this.f12894o, 1, 0)));
        dVar.b("SesionPantalla", d0.trim(this.R));
        dVar.b("SesionAccion", d0.trim(this.H));
        dVar.b("SesionToken", d0.trim(this.S));
        dVar.b("SesionNow", d0.trim(this.T));
        dVar.b("SesionNowDev", d0.trim(this.U));
        dVar.b("SesionIsServiceGeo", d0.trim(d0.booltostr(this.E)));
        dVar.b("SesionAppId", d0.trim(this.V));
        dVar.b("SesionComen", d0.trim(this.I));
        dVar.b("SesionSucId", d0.trim(this.W));
    }

    public void setgxTv_SdtSDTInfoDispositivo_Sesionaccion(String str) {
        this.f12897r = (byte) 0;
        this.f12881b = (byte) 0;
        this.H = str;
    }

    public void setgxTv_SdtSDTInfoDispositivo_Sesionappid(String str) {
        this.f12902w = (byte) 0;
        this.f12881b = (byte) 0;
        this.V = str;
    }

    public void setgxTv_SdtSDTInfoDispositivo_Sesionappversioncode(String str) {
        this.f12887h = (byte) 0;
        this.f12881b = (byte) 0;
        this.M = str;
    }

    public void setgxTv_SdtSDTInfoDispositivo_Sesioncliid(long j10) {
        this.f12882c = (byte) 0;
        this.f12881b = (byte) 0;
        this.B = j10;
    }

    public void setgxTv_SdtSDTInfoDispositivo_Sesioncomen(String str) {
        this.f12903x = (byte) 0;
        this.f12881b = (byte) 0;
        this.I = str;
    }

    public void setgxTv_SdtSDTInfoDispositivo_Sesiondeviceformatoid(String str) {
        this.f12890k = (byte) 0;
        this.f12881b = (byte) 0;
        this.O = str;
    }

    public void setgxTv_SdtSDTInfoDispositivo_Sesiondevicenetworktype(byte b10) {
        this.f12895p = (byte) 0;
        this.f12881b = (byte) 0;
        this.f12894o = b10;
    }

    public void setgxTv_SdtSDTInfoDispositivo_Sesiondevicenetworkurlservice(String str) {
        this.f12893n = (byte) 0;
        this.f12881b = (byte) 0;
        this.Q = str;
    }

    public void setgxTv_SdtSDTInfoDispositivo_Sesiondevicetype(byte b10) {
        this.f12885f = (byte) 0;
        this.f12881b = (byte) 0;
        this.f12884e = b10;
    }

    public void setgxTv_SdtSDTInfoDispositivo_Sesionemail(String str) {
        this.f12892m = (byte) 0;
        this.f12881b = (byte) 0;
        this.P = str;
    }

    public void setgxTv_SdtSDTInfoDispositivo_Sesionfoliopedido(String str) {
        this.f12889j = (byte) 0;
        this.f12881b = (byte) 0;
        this.N = str;
    }

    public void setgxTv_SdtSDTInfoDispositivo_Sesionid(String str) {
        this.f12880a = (byte) 0;
        this.f12881b = (byte) 0;
        this.J = str;
    }

    public void setgxTv_SdtSDTInfoDispositivo_Sesionisservicegeo(boolean z10) {
        this.f12901v = (byte) 0;
        this.f12881b = (byte) 0;
        this.E = z10;
    }

    public void setgxTv_SdtSDTInfoDispositivo_Sesionlanguage(String str) {
        this.f12888i = (byte) 0;
        this.f12881b = (byte) 0;
        this.C = str;
    }

    public void setgxTv_SdtSDTInfoDispositivo_Sesionloginestado(byte b10) {
        this.f12881b = (byte) 0;
        this.f12891l = b10;
    }

    public void setgxTv_SdtSDTInfoDispositivo_Sesionnow(String str) {
        this.f12899t = (byte) 0;
        this.f12881b = (byte) 0;
        this.T = str;
    }

    public void setgxTv_SdtSDTInfoDispositivo_Sesionnowdev(String str) {
        this.f12900u = (byte) 0;
        this.f12881b = (byte) 0;
        this.U = str;
    }

    public void setgxTv_SdtSDTInfoDispositivo_Sesionosversion(String str) {
        this.f12886g = (byte) 0;
        this.f12881b = (byte) 0;
        this.L = str;
    }

    public void setgxTv_SdtSDTInfoDispositivo_Sesionpantalla(String str) {
        this.f12896q = (byte) 0;
        this.f12881b = (byte) 0;
        this.R = str;
    }

    public void setgxTv_SdtSDTInfoDispositivo_Sesionsucid(String str) {
        this.f12904y = (byte) 0;
        this.f12881b = (byte) 0;
        this.W = str;
    }

    public void setgxTv_SdtSDTInfoDispositivo_Sesiontoken(String str) {
        this.f12898s = (byte) 0;
        this.f12881b = (byte) 0;
        this.S = str;
    }

    public void setgxTv_SdtSDTInfoDispositivo_Sesionubicacion(String str) {
        this.f12883d = (byte) 0;
        this.f12881b = (byte) 0;
        this.K = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtSDTInfoDispositivo(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTInfoDispositivo");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTInfoDispositivo";
        }
        if (d0.strcmp("", str2) == 0) {
            str2 = "LaComerApp_PerfHorario";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (d0.strcmp("", this.J) != 0 || this.f12880a != 1) {
            kVar.s("SesionID", this.J);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        long j10 = this.B;
        if (0 != j10 || this.f12882c != 1) {
            kVar.s("SesionCliId", d0.trim(d0.str(j10, 10, 0)));
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        if (d0.strcmp("", this.K) != 0 || this.f12883d != 1) {
            kVar.s("SesionUbicacion", this.K);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        byte b10 = this.f12884e;
        if (b10 != 0 || this.f12885f != 1) {
            kVar.s("SesionDeviceType", d0.trim(d0.str(b10, 1, 0)));
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        if (d0.strcmp("", this.L) != 0 || this.f12886g != 1) {
            kVar.s("SesionOSVersion", this.L);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        if (d0.strcmp("", this.M) != 0 || this.f12887h != 1) {
            kVar.s("SesionAppVersionCode", this.M);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        if (d0.strcmp("", this.C) != 0 || this.f12888i != 1) {
            kVar.s("SesionLanguage", this.C);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        if (d0.strcmp("", this.N) != 0 || this.f12889j != 1) {
            kVar.s("SesionFolioPedido", this.N);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        if (d0.strcmp("", this.O) != 0 || this.f12890k != 1) {
            kVar.s("SesionDeviceFormatoId", this.O);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        kVar.s("SesionLoginEstado", d0.trim(d0.str(this.f12891l, 2, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (d0.strcmp("", this.P) != 0 || this.f12892m != 1) {
            kVar.s("sesionEmail", this.P);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        if (d0.strcmp("", this.Q) != 0 || this.f12893n != 1) {
            kVar.s("SesionDeviceNetworkUrlService", this.Q);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        byte b11 = this.f12894o;
        if (b11 != 0 || this.f12895p != 1) {
            kVar.s("SesionDeviceNetworkType", d0.trim(d0.str(b11, 1, 0)));
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        if (d0.strcmp("", this.R) != 0 || this.f12896q != 1) {
            kVar.s("SesionPantalla", this.R);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        if (d0.strcmp("", this.H) != 0 || this.f12897r != 1) {
            kVar.s("SesionAccion", this.H);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        if (d0.strcmp("", this.S) != 0 || this.f12898s != 1) {
            kVar.s("SesionToken", this.S);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        if (d0.strcmp("", this.T) != 0 || this.f12899t != 1) {
            kVar.s("SesionNow", this.T);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        if (d0.strcmp("", this.U) != 0 || this.f12900u != 1) {
            kVar.s("SesionNowDev", this.U);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        boolean z11 = this.E;
        if (z11 || this.f12901v != 1) {
            kVar.s("SesionIsServiceGeo", d0.booltostr(z11));
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        if (d0.strcmp("", this.V) != 0 || this.f12902w != 1) {
            kVar.s("SesionAppId", this.V);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        if (d0.strcmp("", this.I) != 0 || this.f12903x != 1) {
            kVar.s("SesionComen", this.I);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        if (d0.strcmp("", this.W) != 0 || this.f12904y != 1) {
            kVar.s("SesionSucId", this.W);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        kVar.t();
    }

    public SdtSDTInfoDispositivo(u0 u0Var) {
        super(u0Var, "SdtSDTInfoDispositivo");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        if (this.f12880a != 1) {
            AddObjectProperty("SesionID", this.J, false, false);
        }
        if (this.f12882c != 1) {
            AddObjectProperty("SesionCliId", Long.valueOf(this.B), false, false);
        }
        if (this.f12883d != 1) {
            AddObjectProperty("SesionUbicacion", this.K, false, false);
        }
        if (this.f12885f != 1) {
            AddObjectProperty("SesionDeviceType", Byte.valueOf(this.f12884e), false, false);
        }
        if (this.f12886g != 1) {
            AddObjectProperty("SesionOSVersion", this.L, false, false);
        }
        if (this.f12887h != 1) {
            AddObjectProperty("SesionAppVersionCode", this.M, false, false);
        }
        if (this.f12888i != 1) {
            AddObjectProperty("SesionLanguage", this.C, false, false);
        }
        if (this.f12889j != 1) {
            AddObjectProperty("SesionFolioPedido", this.N, false, false);
        }
        if (this.f12890k != 1) {
            AddObjectProperty("SesionDeviceFormatoId", this.O, false, false);
        }
        AddObjectProperty("SesionLoginEstado", Byte.valueOf(this.f12891l), false, false);
        if (this.f12892m != 1) {
            AddObjectProperty("sesionEmail", this.P, false, false);
        }
        if (this.f12893n != 1) {
            AddObjectProperty("SesionDeviceNetworkUrlService", this.Q, false, false);
        }
        if (this.f12895p != 1) {
            AddObjectProperty("SesionDeviceNetworkType", Byte.valueOf(this.f12894o), false, false);
        }
        if (this.f12896q != 1) {
            AddObjectProperty("SesionPantalla", this.R, false, false);
        }
        if (this.f12897r != 1) {
            AddObjectProperty("SesionAccion", this.H, false, false);
        }
        if (this.f12898s != 1) {
            AddObjectProperty("SesionToken", this.S, false, false);
        }
        if (this.f12899t != 1) {
            AddObjectProperty("SesionNow", this.T, false, false);
        }
        if (this.f12900u != 1) {
            AddObjectProperty("SesionNowDev", this.U, false, false);
        }
        if (this.f12901v != 1) {
            AddObjectProperty("SesionIsServiceGeo", Boolean.valueOf(this.E), false, false);
        }
        if (this.f12902w != 1) {
            AddObjectProperty("SesionAppId", this.V, false, false);
        }
        if (this.f12903x != 1) {
            AddObjectProperty("SesionComen", this.I, false, false);
        }
        if (this.f12904y != 1) {
            AddObjectProperty("SesionSucId", this.W, false, false);
        }
    }
}
