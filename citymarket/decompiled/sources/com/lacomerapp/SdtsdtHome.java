package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.Date;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtHome extends com.genexus.xml.c {
    private static HashMap Q = new HashMap();
    protected String A;
    protected String B;
    protected String C;
    protected String D;
    protected String E;
    protected String F;
    protected String G;
    protected String H;
    protected String I;
    protected String J;
    protected String K;
    protected String L;
    protected String M;
    protected String N;
    protected String O;
    protected String P;

    /* renamed from: a, reason: collision with root package name */
    protected byte f15977a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f15978b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f15979c;

    /* renamed from: d, reason: collision with root package name */
    protected short f15980d;

    /* renamed from: e, reason: collision with root package name */
    protected short f15981e;

    /* renamed from: f, reason: collision with root package name */
    protected short f15982f;

    /* renamed from: g, reason: collision with root package name */
    protected short f15983g;

    /* renamed from: h, reason: collision with root package name */
    protected int f15984h;

    /* renamed from: i, reason: collision with root package name */
    protected int f15985i;

    /* renamed from: j, reason: collision with root package name */
    protected String f15986j;

    /* renamed from: k, reason: collision with root package name */
    protected String f15987k;

    /* renamed from: l, reason: collision with root package name */
    protected String f15988l;

    /* renamed from: m, reason: collision with root package name */
    protected String f15989m;

    /* renamed from: n, reason: collision with root package name */
    protected Date f15990n;

    /* renamed from: o, reason: collision with root package name */
    protected Date f15991o;

    /* renamed from: p, reason: collision with root package name */
    protected boolean f15992p;

    /* renamed from: q, reason: collision with root package name */
    protected boolean f15993q;

    /* renamed from: r, reason: collision with root package name */
    protected boolean f15994r;

    /* renamed from: s, reason: collision with root package name */
    protected boolean f15995s;

    /* renamed from: t, reason: collision with root package name */
    protected String f15996t;

    /* renamed from: u, reason: collision with root package name */
    protected String f15997u;

    /* renamed from: v, reason: collision with root package name */
    protected String f15998v;

    /* renamed from: w, reason: collision with root package name */
    protected String f15999w;

    /* renamed from: x, reason: collision with root package name */
    protected String f16000x;

    /* renamed from: y, reason: collision with root package name */
    protected String f16001y;

    /* renamed from: z, reason: collision with root package name */
    protected String f16002z;

    public SdtsdtHome() {
        this(new u0(SdtsdtHome.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) Q.get(str);
    }

    public String getgxTv_SdtsdtHome_Base() {
        return this.C;
    }

    public String getgxTv_SdtsdtHome_Errdesc() {
        return this.B;
    }

    public short getgxTv_SdtsdtHome_Errid() {
        return this.f15981e;
    }

    public Date getgxTv_SdtsdtHome_Fchrecargadata() {
        return this.f15990n;
    }

    public String getgxTv_SdtsdtHome_Formato() {
        return this.f16002z;
    }

    public String getgxTv_SdtsdtHome_Formatoapp() {
        return this.A;
    }

    @k0
    public String getgxTv_SdtsdtHome_Icocancelaedicion() {
        return this.P;
    }

    public String getgxTv_SdtsdtHome_Icocancelaedicion_gxi() {
        return this.K;
    }

    @k0
    public String getgxTv_SdtsdtHome_Icocierracancelacion() {
        return this.O;
    }

    public String getgxTv_SdtsdtHome_Icocierracancelacion_gxi() {
        return this.J;
    }

    @k0
    public String getgxTv_SdtsdtHome_Imgalwayson() {
        return this.L;
    }

    public String getgxTv_SdtsdtHome_Imgalwayson_gxi() {
        return this.G;
    }

    @k0
    public String getgxTv_SdtsdtHome_Imgflechaseleccion() {
        return this.M;
    }

    public String getgxTv_SdtsdtHome_Imgflechaseleccion_gxi() {
        return this.H;
    }

    @k0
    public String getgxTv_SdtsdtHome_Imgiconoedicion() {
        return this.N;
    }

    public String getgxTv_SdtsdtHome_Imgiconoedicion_gxi() {
        return this.I;
    }

    public boolean getgxTv_SdtsdtHome_Isnewhomecontroller() {
        return this.f15993q;
    }

    public boolean getgxTv_SdtsdtHome_Isrecargadata() {
        return this.f15992p;
    }

    public String getgxTv_SdtsdtHome_Logpanel() {
        return this.f15986j;
    }

    public String getgxTv_SdtsdtHome_Propdata() {
        return this.f15996t;
    }

    public String getgxTv_SdtsdtHome_Propiedadstore() {
        return this.f16000x;
    }

    public String getgxTv_SdtsdtHome_Propmd5() {
        return this.E;
    }

    public String getgxTv_SdtsdtHome_Servdata() {
        return this.f15997u;
    }

    public String getgxTv_SdtsdtHome_Servmd5() {
        return this.F;
    }

    public String getgxTv_SdtsdtHome_Sistema() {
        return this.f15998v;
    }

    public String getgxTv_SdtsdtHome_Sistemasub() {
        return this.f15999w;
    }

    public short getgxTv_SdtsdtHome_Sucursalfmt() {
        return this.f15980d;
    }

    public int getgxTv_SdtsdtHome_Sucursalid() {
        return this.f15984h;
    }

    public int getgxTv_SdtsdtHome_Sucursalidvirtual() {
        return this.f15985i;
    }

    public String getgxTv_SdtsdtHome_Sucursalnom() {
        return this.f16001y;
    }

    public byte getgxTv_SdtsdtHome_Tipoapp() {
        return this.f15979c;
    }

    public String getgxTv_SdtsdtHome_Token() {
        return this.D;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f15995s = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15998v = "";
        this.f15977a = (byte) 1;
        this.f15999w = "";
        this.f16000x = "";
        this.f16001y = "";
        this.f16002z = "";
        this.A = "";
        this.B = "";
        this.C = "";
        this.f15986j = "";
        this.f15990n = d0.resetTime(d0.nullDate());
        this.f15978b = (byte) 1;
        this.D = "";
        this.f15996t = "";
        this.E = "";
        this.F = "";
        this.f15997u = "";
        this.L = "";
        this.G = "";
        this.M = "";
        this.H = "";
        this.N = "";
        this.I = "";
        this.O = "";
        this.J = "";
        this.P = "";
        this.K = "";
        this.f15987k = "";
        this.f15988l = "";
        this.f15989m = "";
        this.f15991o = d0.resetTime(d0.nullDate());
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x02bc  */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, byte, short] */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v84 */
    /* JADX WARN: Type inference failed for: r1v85, types: [boolean, short] */
    /* JADX WARN: Type inference failed for: r1v92 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int, short] */
    /* JADX WARN: Type inference failed for: r3v29 */
    @Override // com.genexus.xml.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public short readxml(com.genexus.xml.j jVar, String str) {
        short s10;
        ?? r12;
        ?? r13 = 0;
        this.f15995s = false;
        this.f15987k = jVar.i0();
        ?? r32 = 1;
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15983g = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15987k) != 0 || jVar.k0() == r32) && t02 > 0) {
                this.f15982f = r13;
                this.f15994r = r13;
                if (d0.strcmp2(jVar.h0(), "Sistema")) {
                    this.f15998v = jVar.m0();
                    this.f15994r = r32;
                    if (t02 > 0) {
                        this.f15982f = r32;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SistemaSub")) {
                    this.f15999w = jVar.m0();
                    this.f15994r = r32;
                    if (t02 > 0) {
                        this.f15982f = r32;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PropiedadStore")) {
                    this.f16000x = jVar.m0();
                    this.f15994r = r32;
                    if (t02 > 0) {
                        this.f15982f = r32;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IsRecargaData")) {
                    this.f15992p = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f15994r = r32;
                    if (t02 > 0) {
                        this.f15982f = r32;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SucursalId")) {
                    this.f15984h = (int) getnumericvalue(jVar.m0());
                    this.f15994r = r32;
                    if (t02 > 0) {
                        this.f15982f = r32;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SucursalIdVirtual")) {
                    this.f15985i = (int) getnumericvalue(jVar.m0());
                    this.f15994r = r32;
                    if (t02 > 0) {
                        this.f15982f = r32;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SucursalNom")) {
                    this.f16001y = jVar.m0();
                    this.f15994r = r32;
                    if (t02 > 0) {
                        this.f15982f = r32;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SucursalFmt")) {
                    this.f15980d = (short) getnumericvalue(jVar.m0());
                    this.f15994r = r32;
                    if (t02 > 0) {
                        this.f15982f = r32;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formato")) {
                    this.f16002z = jVar.m0();
                    this.f15994r = r32;
                    if (t02 > 0) {
                        this.f15982f = r32;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "FormatoApp")) {
                    this.A = jVar.m0();
                    this.f15994r = r32;
                    if (t02 > 0) {
                        this.f15982f = r32;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ErrId")) {
                    this.f15981e = (short) getnumericvalue(jVar.m0());
                    this.f15994r = r32;
                    if (t02 > 0) {
                        this.f15982f = r32;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ErrDesc")) {
                    this.B = jVar.m0();
                    this.f15994r = r32;
                    if (t02 > 0) {
                        this.f15982f = r32;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Base")) {
                    this.C = jVar.m0();
                    this.f15994r = r32;
                    if (t02 > 0) {
                        this.f15982f = r32;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "LogPanel")) {
                    this.f15986j = jVar.m0();
                    this.f15994r = r32;
                    if (t02 > 0) {
                        this.f15982f = r32;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "FchRecargaData")) {
                    if (d0.strcmp(jVar.m0(), "") != 0 && jVar.J("xsi:nil") != r32) {
                        this.f15978b = r13;
                        this.f15990n = com.genexus.xml.c.localUtil.ymdhmsToT((short) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), r32, 4), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 6, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 9, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 12, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 15, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 18, 2), ".")), (short) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 21, 3), ".")));
                        r12 = 1;
                        this.f15994r = r12;
                        if (t02 > 0) {
                            this.f15982f = r12;
                        }
                        t02 = jVar.t0();
                    }
                    this.f15990n = d0.resetTime(d0.nullDate());
                    r12 = 1;
                    this.f15978b = (byte) 1;
                    this.f15994r = r12;
                    if (t02 > 0) {
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TipoApp")) {
                    this.f15979c = (byte) getnumericvalue(jVar.m0());
                    this.f15994r = true;
                    if (t02 > 0) {
                        this.f15982f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Token")) {
                    this.D = jVar.m0();
                    this.f15994r = true;
                    if (t02 > 0) {
                        this.f15982f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PropData")) {
                    this.f15996t = jVar.m0();
                    this.f15994r = true;
                    if (t02 > 0) {
                        this.f15982f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PropMd5")) {
                    this.E = jVar.m0();
                    this.f15994r = true;
                    if (t02 > 0) {
                        this.f15982f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServMd5")) {
                    this.F = jVar.m0();
                    this.f15994r = true;
                    if (t02 > 0) {
                        this.f15982f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServData")) {
                    this.f15997u = jVar.m0();
                    this.f15994r = true;
                    if (t02 > 0) {
                        this.f15982f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ImgAlwaysOn")) {
                    this.L = jVar.m0();
                    this.f15994r = true;
                    if (t02 > 0) {
                        this.f15982f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ImgAlwaysOn_GXI")) {
                    this.G = jVar.m0();
                    this.f15994r = true;
                    if (t02 > 0) {
                        this.f15982f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ImgFlechaSeleccion")) {
                    this.M = jVar.m0();
                    this.f15994r = true;
                    if (t02 > 0) {
                        this.f15982f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ImgFlechaSeleccion_GXI")) {
                    this.H = jVar.m0();
                    this.f15994r = true;
                    if (t02 > 0) {
                        this.f15982f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ImgIconoEdicion")) {
                    this.N = jVar.m0();
                    this.f15994r = true;
                    if (t02 > 0) {
                        this.f15982f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ImgIconoEdicion_GXI")) {
                    this.I = jVar.m0();
                    this.f15994r = true;
                    if (t02 > 0) {
                        this.f15982f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IcoCierraCancelacion")) {
                    this.O = jVar.m0();
                    this.f15994r = true;
                    if (t02 > 0) {
                        this.f15982f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IcoCierraCancelacion_GXI")) {
                    this.J = jVar.m0();
                    this.f15994r = true;
                    if (t02 > 0) {
                        this.f15982f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IcoCancelaEdicion")) {
                    this.P = jVar.m0();
                    this.f15994r = true;
                    if (t02 > 0) {
                        this.f15982f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IcoCancelaEdicion_GXI")) {
                    this.K = jVar.m0();
                    this.f15994r = true;
                    if (t02 > 0) {
                        this.f15982f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IsNewHomeController")) {
                    this.f15993q = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    s10 = 1;
                    this.f15994r = true;
                    if (t02 > 0) {
                        this.f15982f = (short) 1;
                    }
                    t02 = jVar.t0();
                } else {
                    s10 = 1;
                }
                if (!this.f15994r) {
                    this.f15982f = s10;
                    t02 = jVar.t0();
                }
                this.f15983g = (short) (this.f15983g + s10);
                if (this.f15982f == 0 || this.f15995s) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15987k);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15983g * (-1));
                }
                r13 = 0;
                r32 = 1;
            }
        }
        return t02;
    }

    public void setgxTv_SdtsdtHome_Base(String str) {
        this.f15977a = (byte) 0;
        this.C = str;
    }

    public void setgxTv_SdtsdtHome_Errdesc(String str) {
        this.f15977a = (byte) 0;
        this.B = str;
    }

    public void setgxTv_SdtsdtHome_Errid(short s10) {
        this.f15977a = (byte) 0;
        this.f15981e = s10;
    }

    public void setgxTv_SdtsdtHome_Fchrecargadata(Date date) {
        this.f15978b = (byte) 0;
        this.f15977a = (byte) 0;
        this.f15990n = date;
    }

    public void setgxTv_SdtsdtHome_Formato(String str) {
        this.f15977a = (byte) 0;
        this.f16002z = str;
    }

    public void setgxTv_SdtsdtHome_Formatoapp(String str) {
        this.f15977a = (byte) 0;
        this.A = str;
    }

    public void setgxTv_SdtsdtHome_Icocancelaedicion(String str) {
        this.f15977a = (byte) 0;
        this.P = str;
    }

    public void setgxTv_SdtsdtHome_Icocancelaedicion_gxi(String str) {
        this.f15977a = (byte) 0;
        this.K = str;
    }

    public void setgxTv_SdtsdtHome_Icocierracancelacion(String str) {
        this.f15977a = (byte) 0;
        this.O = str;
    }

    public void setgxTv_SdtsdtHome_Icocierracancelacion_gxi(String str) {
        this.f15977a = (byte) 0;
        this.J = str;
    }

    public void setgxTv_SdtsdtHome_Imgalwayson(String str) {
        this.f15977a = (byte) 0;
        this.L = str;
    }

    public void setgxTv_SdtsdtHome_Imgalwayson_gxi(String str) {
        this.f15977a = (byte) 0;
        this.G = str;
    }

    public void setgxTv_SdtsdtHome_Imgflechaseleccion(String str) {
        this.f15977a = (byte) 0;
        this.M = str;
    }

    public void setgxTv_SdtsdtHome_Imgflechaseleccion_gxi(String str) {
        this.f15977a = (byte) 0;
        this.H = str;
    }

    public void setgxTv_SdtsdtHome_Imgiconoedicion(String str) {
        this.f15977a = (byte) 0;
        this.N = str;
    }

    public void setgxTv_SdtsdtHome_Imgiconoedicion_gxi(String str) {
        this.f15977a = (byte) 0;
        this.I = str;
    }

    public void setgxTv_SdtsdtHome_Isnewhomecontroller(boolean z10) {
        this.f15977a = (byte) 0;
        this.f15993q = z10;
    }

    public void setgxTv_SdtsdtHome_Isrecargadata(boolean z10) {
        this.f15977a = (byte) 0;
        this.f15992p = z10;
    }

    public void setgxTv_SdtsdtHome_Logpanel(String str) {
        this.f15977a = (byte) 0;
        this.f15986j = str;
    }

    public void setgxTv_SdtsdtHome_Propdata(String str) {
        this.f15977a = (byte) 0;
        this.f15996t = str;
    }

    public void setgxTv_SdtsdtHome_Propiedadstore(String str) {
        this.f15977a = (byte) 0;
        this.f16000x = str;
    }

    public void setgxTv_SdtsdtHome_Propmd5(String str) {
        this.f15977a = (byte) 0;
        this.E = str;
    }

    public void setgxTv_SdtsdtHome_Servdata(String str) {
        this.f15977a = (byte) 0;
        this.f15997u = str;
    }

    public void setgxTv_SdtsdtHome_Servmd5(String str) {
        this.f15977a = (byte) 0;
        this.F = str;
    }

    public void setgxTv_SdtsdtHome_Sistema(String str) {
        this.f15977a = (byte) 0;
        this.f15998v = str;
    }

    public void setgxTv_SdtsdtHome_Sistemasub(String str) {
        this.f15977a = (byte) 0;
        this.f15999w = str;
    }

    public void setgxTv_SdtsdtHome_Sucursalfmt(short s10) {
        this.f15977a = (byte) 0;
        this.f15980d = s10;
    }

    public void setgxTv_SdtsdtHome_Sucursalid(int i10) {
        this.f15977a = (byte) 0;
        this.f15984h = i10;
    }

    public void setgxTv_SdtsdtHome_Sucursalidvirtual(int i10) {
        this.f15977a = (byte) 0;
        this.f15985i = i10;
    }

    public void setgxTv_SdtsdtHome_Sucursalnom(String str) {
        this.f15977a = (byte) 0;
        this.f16001y = str;
    }

    public void setgxTv_SdtsdtHome_Tipoapp(byte b10) {
        this.f15977a = (byte) 0;
        this.f15979c = b10;
    }

    public void setgxTv_SdtsdtHome_Token(String str) {
        this.f15977a = (byte) 0;
        this.D = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x035b, code lost:
    
        if (h2.d0.strcmp(r13, "LaComerApp_PerfHorario") != 0) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0159, code lost:
    
        if (h2.d0.strcmp(r13, "LaComerApp_PerfHorario") != 0) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x015b, code lost:
    
        r11.p("xmlns", "LaComerApp_PerfHorario");
     */
    @Override // com.genexus.xml.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtHome";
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
        kVar.s("Sistema", this.f15998v);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SistemaSub", this.f15999w);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PropiedadStore", this.f16000x);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IsRecargaData", d0.booltostr(this.f15992p));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SucursalId", d0.trim(d0.str(this.f15984h, 8, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SucursalIdVirtual", d0.trim(d0.str(this.f15985i, 8, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SucursalNom", this.f16001y);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SucursalFmt", d0.trim(d0.str(this.f15980d, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Formato", this.f16002z);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("FormatoApp", this.A);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ErrId", d0.trim(d0.str(this.f15981e, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ErrDesc", this.B);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Base", this.C);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("LogPanel", this.f15986j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (d0.dateCompare(d0.nullDate(), this.f15990n) && this.f15978b == 1) {
            kVar.s("FchRecargaData", "");
        } else {
            this.f15988l = "";
            this.f15989m = d0.trim(d0.str(d0.year(this.f15990n), 10, 0));
            this.f15988l += d0.substring("0000", 1, 4 - d0.len(this.f15989m)) + this.f15989m;
            this.f15988l += "-";
            this.f15989m = d0.trim(d0.str(d0.month(this.f15990n), 10, 0));
            this.f15988l += d0.substring("00", 1, 2 - d0.len(this.f15989m)) + this.f15989m;
            this.f15988l += "-";
            this.f15989m = d0.trim(d0.str(d0.day(this.f15990n), 10, 0));
            this.f15988l += d0.substring("00", 1, 2 - d0.len(this.f15989m)) + this.f15989m;
            this.f15988l += "T";
            this.f15989m = d0.trim(d0.str(d0.hour(this.f15990n), 10, 0));
            this.f15988l += d0.substring("00", 1, 2 - d0.len(this.f15989m)) + this.f15989m;
            this.f15988l += ":";
            this.f15989m = d0.trim(d0.str(d0.minute(this.f15990n), 10, 0));
            this.f15988l += d0.substring("00", 1, 2 - d0.len(this.f15989m)) + this.f15989m;
            this.f15988l += ":";
            this.f15989m = d0.trim(d0.str(d0.second(this.f15990n), 10, 0));
            this.f15988l += d0.substring("00", 1, 2 - d0.len(this.f15989m)) + this.f15989m;
            this.f15988l += ".";
            this.f15989m = d0.trim(d0.str(d0.millisecond(this.f15990n), 10, 0));
            String str3 = this.f15988l + d0.substring("000", 1, 3 - d0.len(this.f15989m)) + this.f15989m;
            this.f15988l = str3;
            kVar.s("FchRecargaData", str3);
        }
        kVar.s("TipoApp", d0.trim(d0.str(this.f15979c, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Token", this.D);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PropData", this.f15996t);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PropMd5", this.E);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServMd5", this.F);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServData", this.f15997u);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ImgAlwaysOn", this.L);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ImgAlwaysOn_GXI", this.G);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ImgFlechaSeleccion", this.M);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ImgFlechaSeleccion_GXI", this.H);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ImgIconoEdicion", this.N);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ImgIconoEdicion_GXI", this.I);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IcoCierraCancelacion", this.O);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IcoCierraCancelacion_GXI", this.J);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IcoCancelaEdicion", this.P);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IcoCancelaEdicion_GXI", this.K);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IsNewHomeController", d0.booltostr(this.f15993q));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtHome(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtHome");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtHome(u0 u0Var) {
        super(u0Var, "SdtsdtHome");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Sistema", this.f15998v, false, false);
        AddObjectProperty("SistemaSub", this.f15999w, false, false);
        AddObjectProperty("PropiedadStore", this.f16000x, false, false);
        AddObjectProperty("IsRecargaData", Boolean.valueOf(this.f15992p), false, false);
        AddObjectProperty("SucursalId", Integer.valueOf(this.f15984h), false, false);
        AddObjectProperty("SucursalIdVirtual", Integer.valueOf(this.f15985i), false, false);
        AddObjectProperty("SucursalNom", this.f16001y, false, false);
        AddObjectProperty("SucursalFmt", Short.valueOf(this.f15980d), false, false);
        AddObjectProperty("Formato", this.f16002z, false, false);
        AddObjectProperty("FormatoApp", this.A, false, false);
        AddObjectProperty("ErrId", Short.valueOf(this.f15981e), false, false);
        AddObjectProperty("ErrDesc", this.B, false, false);
        AddObjectProperty("Base", this.C, false, false);
        AddObjectProperty("LogPanel", this.f15986j, false, false);
        this.f15991o = this.f15990n;
        this.f15988l = "";
        this.f15989m = d0.trim(d0.str(d0.year(r8), 10, 0));
        this.f15988l += d0.substring("0000", 1, 4 - d0.len(this.f15989m)) + this.f15989m;
        this.f15988l += "-";
        this.f15989m = d0.trim(d0.str(d0.month(this.f15991o), 10, 0));
        this.f15988l += d0.substring("00", 1, 2 - d0.len(this.f15989m)) + this.f15989m;
        this.f15988l += "-";
        this.f15989m = d0.trim(d0.str(d0.day(this.f15991o), 10, 0));
        this.f15988l += d0.substring("00", 1, 2 - d0.len(this.f15989m)) + this.f15989m;
        this.f15988l += "T";
        this.f15989m = d0.trim(d0.str(d0.hour(this.f15991o), 10, 0));
        this.f15988l += d0.substring("00", 1, 2 - d0.len(this.f15989m)) + this.f15989m;
        this.f15988l += ":";
        this.f15989m = d0.trim(d0.str(d0.minute(this.f15991o), 10, 0));
        this.f15988l += d0.substring("00", 1, 2 - d0.len(this.f15989m)) + this.f15989m;
        this.f15988l += ":";
        this.f15989m = d0.trim(d0.str(d0.second(this.f15991o), 10, 0));
        this.f15988l += d0.substring("00", 1, 2 - d0.len(this.f15989m)) + this.f15989m;
        this.f15988l += ".";
        this.f15989m = d0.trim(d0.str(d0.millisecond(this.f15991o), 10, 0));
        String str = this.f15988l + d0.substring("000", 1, 3 - d0.len(this.f15989m)) + this.f15989m;
        this.f15988l = str;
        AddObjectProperty("FchRecargaData", str, false, false);
        AddObjectProperty("TipoApp", Byte.valueOf(this.f15979c), false, false);
        AddObjectProperty("Token", this.D, false, false);
        AddObjectProperty("PropData", this.f15996t, false, false);
        AddObjectProperty("PropMd5", this.E, false, false);
        AddObjectProperty("ServMd5", this.F, false, false);
        AddObjectProperty("ServData", this.f15997u, false, false);
        AddObjectProperty("ImgAlwaysOn", this.L, false, false);
        AddObjectProperty("ImgAlwaysOn_GXI", this.G, false, false);
        AddObjectProperty("ImgFlechaSeleccion", this.M, false, false);
        AddObjectProperty("ImgFlechaSeleccion_GXI", this.H, false, false);
        AddObjectProperty("ImgIconoEdicion", this.N, false, false);
        AddObjectProperty("ImgIconoEdicion_GXI", this.I, false, false);
        AddObjectProperty("IcoCierraCancelacion", this.O, false, false);
        AddObjectProperty("IcoCierraCancelacion_GXI", this.J, false, false);
        AddObjectProperty("IcoCancelaEdicion", this.P, false, false);
        AddObjectProperty("IcoCancelaEdicion_GXI", this.K, false, false);
        AddObjectProperty("IsNewHomeController", Boolean.valueOf(this.f15993q), false, false);
    }
}
