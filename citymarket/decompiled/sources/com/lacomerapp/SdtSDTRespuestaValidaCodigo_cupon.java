package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTRespuestaValidaCodigo_cupon extends com.genexus.xml.c {

    /* renamed from: u, reason: collision with root package name */
    private static HashMap f13813u = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13814a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f13815b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f13816c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f13817d;

    /* renamed from: e, reason: collision with root package name */
    protected short f13818e;

    /* renamed from: f, reason: collision with root package name */
    protected short f13819f;

    /* renamed from: g, reason: collision with root package name */
    protected BigDecimal f13820g;

    /* renamed from: h, reason: collision with root package name */
    protected BigDecimal f13821h;

    /* renamed from: i, reason: collision with root package name */
    protected String f13822i;

    /* renamed from: j, reason: collision with root package name */
    protected String f13823j;

    /* renamed from: k, reason: collision with root package name */
    protected String f13824k;

    /* renamed from: l, reason: collision with root package name */
    protected Date f13825l;

    /* renamed from: m, reason: collision with root package name */
    protected Date f13826m;

    /* renamed from: n, reason: collision with root package name */
    protected Date f13827n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f13828o;

    /* renamed from: p, reason: collision with root package name */
    protected boolean f13829p;

    /* renamed from: q, reason: collision with root package name */
    protected boolean f13830q;

    /* renamed from: r, reason: collision with root package name */
    protected boolean f13831r;

    /* renamed from: s, reason: collision with root package name */
    protected String f13832s;

    /* renamed from: t, reason: collision with root package name */
    protected SdtSDTRespuestaValidaCodigo_cupon_cuponera f13833t;

    public SdtSDTRespuestaValidaCodigo_cupon() {
        this(new u0(SdtSDTRespuestaValidaCodigo_cupon.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13813u.get(str);
    }

    public String getgxTv_SdtSDTRespuestaValidaCodigo_cupon_Codigo() {
        return this.f13832s;
    }

    public SdtSDTRespuestaValidaCodigo_cupon_cuponera getgxTv_SdtSDTRespuestaValidaCodigo_cupon_Cuponera() {
        if (this.f13833t == null) {
            this.f13833t = new SdtSDTRespuestaValidaCodigo_cupon_cuponera(this.remoteHandle, this.context);
        }
        this.f13817d = (byte) 0;
        this.f13814a = (byte) 0;
        return this.f13833t;
    }

    public boolean getgxTv_SdtSDTRespuestaValidaCodigo_cupon_Cuponera_IsNull() {
        return this.f13833t == null;
    }

    public byte getgxTv_SdtSDTRespuestaValidaCodigo_cupon_Cuponera_N() {
        return this.f13817d;
    }

    public BigDecimal getgxTv_SdtSDTRespuestaValidaCodigo_cupon_Id() {
        return this.f13820g;
    }

    public BigDecimal getgxTv_SdtSDTRespuestaValidaCodigo_cupon_Idtipo() {
        return this.f13821h;
    }

    public boolean getgxTv_SdtSDTRespuestaValidaCodigo_cupon_Isvigente() {
        return this.f13828o;
    }

    public boolean getgxTv_SdtSDTRespuestaValidaCodigo_cupon_Requiereticket() {
        return this.f13829p;
    }

    public Date getgxTv_SdtSDTRespuestaValidaCodigo_cupon_Vigenciafin() {
        return this.f13825l;
    }

    public Date getgxTv_SdtSDTRespuestaValidaCodigo_cupon_Vigenciaini() {
        return this.f13826m;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13832s = "";
        this.f13814a = (byte) 1;
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f13820g = bigDecimal;
        this.f13821h = bigDecimal;
        this.f13825l = d0.resetTime(d0.nullDate());
        this.f13815b = (byte) 1;
        this.f13826m = d0.resetTime(d0.nullDate());
        this.f13816c = (byte) 1;
        this.f13817d = (byte) 1;
        this.f13822i = "";
        this.f13823j = "";
        this.f13824k = "";
        this.f13827n = d0.resetTime(d0.nullDate());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, byte, short] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        String str2;
        boolean z10;
        short s10;
        ?? r22 = 0;
        this.f13831r = false;
        this.f13822i = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13819f = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13822i) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13818e = r22;
                this.f13830q = r22;
                if (d0.strcmp2(jVar.h0(), "codigo")) {
                    this.f13832s = jVar.m0();
                    this.f13830q = true;
                    if (t02 > 0) {
                        this.f13818e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "id")) {
                    this.f13820g = h2.k.f(jVar.m0());
                    this.f13830q = true;
                    if (t02 > 0) {
                        this.f13818e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "idTipo")) {
                    this.f13821h = h2.k.f(jVar.m0());
                    this.f13830q = true;
                    if (t02 > 0) {
                        this.f13818e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "vigenciaFin")) {
                    if (d0.strcmp(jVar.m0(), "") == 0 || jVar.J("xsi:nil") == 1) {
                        s10 = t02;
                        str2 = "xsi:nil";
                        this.f13825l = d0.resetTime(d0.nullDate());
                        this.f13815b = (byte) 1;
                    } else {
                        this.f13815b = r22;
                        str2 = "xsi:nil";
                        s10 = t02;
                        this.f13825l = com.genexus.xml.c.localUtil.ymdhmsToT((short) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 1, 4), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 6, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 9, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 12, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 15, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 18, 2), ".")));
                    }
                    this.f13830q = true;
                    if (s10 > 0) {
                        this.f13818e = (short) 1;
                    }
                    t02 = jVar.t0();
                } else {
                    str2 = "xsi:nil";
                }
                if (d0.strcmp2(jVar.h0(), "vigenciaIni")) {
                    if (d0.strcmp(jVar.m0(), "") == 0 || jVar.J(str2) == 1) {
                        z10 = false;
                        this.f13826m = d0.resetTime(d0.nullDate());
                        this.f13816c = (byte) 1;
                    } else {
                        z10 = false;
                        this.f13816c = (byte) 0;
                        this.f13826m = com.genexus.xml.c.localUtil.ymdhmsToT((short) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 1, 4), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 6, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 9, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 12, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 15, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 18, 2), ".")));
                    }
                    this.f13830q = true;
                    if (t02 > 0) {
                        this.f13818e = (short) 1;
                    }
                    t02 = jVar.t0();
                    r22 = z10;
                } else {
                    r22 = 0;
                }
                if (d0.strcmp2(jVar.h0(), "cuponera")) {
                    if (this.f13833t == null) {
                        this.f13833t = new SdtSDTRespuestaValidaCodigo_cupon_cuponera(this.remoteHandle, this.context);
                    }
                    short readxml = this.f13833t.readxml(jVar, "cuponera");
                    this.f13830q = true;
                    if (readxml > 0) {
                        this.f13818e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "isVigente")) {
                    this.f13828o = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f13830q = true;
                    if (t02 > 0) {
                        this.f13818e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "requiereTicket")) {
                    this.f13829p = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f13830q = true;
                    if (t02 > 0) {
                        this.f13818e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13830q) {
                    this.f13818e = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13819f = (short) (this.f13819f + 1);
                if (this.f13818e == 0 || this.f13831r) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13822i);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13819f * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTRespuestaValidaCodigo_cupon_Codigo(String str) {
        this.f13814a = (byte) 0;
        this.f13832s = str;
    }

    public void setgxTv_SdtSDTRespuestaValidaCodigo_cupon_Cuponera(SdtSDTRespuestaValidaCodigo_cupon_cuponera sdtSDTRespuestaValidaCodigo_cupon_cuponera) {
        this.f13817d = (byte) 0;
        this.f13814a = (byte) 0;
        this.f13833t = sdtSDTRespuestaValidaCodigo_cupon_cuponera;
    }

    public void setgxTv_SdtSDTRespuestaValidaCodigo_cupon_Cuponera_SetNull() {
        this.f13817d = (byte) 1;
        this.f13833t = null;
    }

    public void setgxTv_SdtSDTRespuestaValidaCodigo_cupon_Id(BigDecimal bigDecimal) {
        this.f13814a = (byte) 0;
        this.f13820g = bigDecimal;
    }

    public void setgxTv_SdtSDTRespuestaValidaCodigo_cupon_Idtipo(BigDecimal bigDecimal) {
        this.f13814a = (byte) 0;
        this.f13821h = bigDecimal;
    }

    public void setgxTv_SdtSDTRespuestaValidaCodigo_cupon_Isvigente(boolean z10) {
        this.f13814a = (byte) 0;
        this.f13828o = z10;
    }

    public void setgxTv_SdtSDTRespuestaValidaCodigo_cupon_Requiereticket(boolean z10) {
        this.f13814a = (byte) 0;
        this.f13829p = z10;
    }

    public void setgxTv_SdtSDTRespuestaValidaCodigo_cupon_Vigenciafin(Date date) {
        this.f13815b = (byte) 0;
        this.f13814a = (byte) 0;
        this.f13825l = date;
    }

    public void setgxTv_SdtSDTRespuestaValidaCodigo_cupon_Vigenciaini(Date date) {
        this.f13816c = (byte) 0;
        this.f13814a = (byte) 0;
        this.f13826m = date;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtSDTRespuestaValidaCodigo_cupon(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTRespuestaValidaCodigo_cupon");
        this.f13833t = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x009a, code lost:
    
        if (h2.d0.strcmp(r2, "LaComerApp_PerfHorario") != 0) goto L24;
     */
    @Override // com.genexus.xml.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        String str3;
        String str4 = str2;
        String str5 = str;
        if (d0.strcmp("", str5) == 0) {
            str5 = "SDTRespuestaValidaCodigo.cupon";
        }
        kVar.y(str5);
        String str6 = "xmlns";
        if (d0.strcmp(d0.left(str4, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str4);
        } else {
            str4 = d0.right(str4, d0.len(str2) - 10);
        }
        kVar.s("codigo", this.f13832s);
        if (d0.strcmp(str4, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("id", d0.trim(d0.strNoRound(this.f13820g, 10, 5)));
        if (d0.strcmp(str4, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("idTipo", d0.trim(d0.strNoRound(this.f13821h, 10, 5)));
        if (d0.strcmp(str4, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (d0.dateCompare(d0.nullDate(), this.f13825l) && this.f13815b == 1) {
            kVar.s("vigenciaFin", "");
        } else {
            this.f13823j = "";
            this.f13824k = d0.trim(d0.str(d0.year(this.f13825l), 10, 0));
            this.f13823j += d0.substring("0000", 1, 4 - d0.len(this.f13824k)) + this.f13824k;
            this.f13823j += "-";
            this.f13824k = d0.trim(d0.str(d0.month(this.f13825l), 10, 0));
            this.f13823j += d0.substring("00", 1, 2 - d0.len(this.f13824k)) + this.f13824k;
            this.f13823j += "-";
            this.f13824k = d0.trim(d0.str(d0.day(this.f13825l), 10, 0));
            this.f13823j += d0.substring("00", 1, 2 - d0.len(this.f13824k)) + this.f13824k;
            this.f13823j += "T";
            this.f13824k = d0.trim(d0.str(d0.hour(this.f13825l), 10, 0));
            this.f13823j += d0.substring("00", 1, 2 - d0.len(this.f13824k)) + this.f13824k;
            this.f13823j += ":";
            this.f13824k = d0.trim(d0.str(d0.minute(this.f13825l), 10, 0));
            this.f13823j += d0.substring("00", 1, 2 - d0.len(this.f13824k)) + this.f13824k;
            this.f13823j += ":";
            this.f13824k = d0.trim(d0.str(d0.second(this.f13825l), 10, 0));
            String str7 = this.f13823j + d0.substring("00", 1, 2 - d0.len(this.f13824k)) + this.f13824k;
            this.f13823j = str7;
            kVar.s("vigenciaFin", str7);
            if (d0.strcmp(str4, "LaComerApp_PerfHorario") != 0) {
                str6 = "xmlns";
                kVar.p(str6, "LaComerApp_PerfHorario");
            } else {
                str6 = "xmlns";
            }
        }
        if (d0.dateCompare(d0.nullDate(), this.f13826m) && this.f13816c == 1) {
            kVar.s("vigenciaIni", "");
            if (d0.strcmp(str4, "LaComerApp_PerfHorario") != 0) {
                kVar.p(str6, "LaComerApp_PerfHorario");
            }
            str3 = str6;
        } else {
            this.f13823j = "";
            String str8 = str6;
            this.f13824k = d0.trim(d0.str(d0.year(this.f13826m), 10, 0));
            this.f13823j += d0.substring("0000", 1, 4 - d0.len(this.f13824k)) + this.f13824k;
            this.f13823j += "-";
            this.f13824k = d0.trim(d0.str(d0.month(this.f13826m), 10, 0));
            this.f13823j += d0.substring("00", 1, 2 - d0.len(this.f13824k)) + this.f13824k;
            this.f13823j += "-";
            this.f13824k = d0.trim(d0.str(d0.day(this.f13826m), 10, 0));
            this.f13823j += d0.substring("00", 1, 2 - d0.len(this.f13824k)) + this.f13824k;
            this.f13823j += "T";
            this.f13824k = d0.trim(d0.str(d0.hour(this.f13826m), 10, 0));
            this.f13823j += d0.substring("00", 1, 2 - d0.len(this.f13824k)) + this.f13824k;
            this.f13823j += ":";
            this.f13824k = d0.trim(d0.str(d0.minute(this.f13826m), 10, 0));
            this.f13823j += d0.substring("00", 1, 2 - d0.len(this.f13824k)) + this.f13824k;
            this.f13823j += ":";
            this.f13824k = d0.trim(d0.str(d0.second(this.f13826m), 10, 0));
            String str9 = this.f13823j + d0.substring("00", 1, 2 - d0.len(this.f13824k)) + this.f13824k;
            this.f13823j = str9;
            kVar.s("vigenciaIni", str9);
            if (d0.strcmp(str4, "LaComerApp_PerfHorario") != 0) {
                str3 = str8;
                kVar.p(str3, "LaComerApp_PerfHorario");
            } else {
                str3 = str8;
            }
        }
        if (this.f13833t != null) {
            this.f13833t.writexml(kVar, "cuponera", d0.strcmp(str4, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.s("isVigente", d0.booltostr(this.f13828o));
        if (d0.strcmp(str4, "LaComerApp_PerfHorario") != 0) {
            kVar.p(str3, "LaComerApp_PerfHorario");
        }
        kVar.s("requiereTicket", d0.booltostr(this.f13829p));
        if (d0.strcmp(str4, "LaComerApp_PerfHorario") != 0) {
            kVar.p(str3, "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTRespuestaValidaCodigo_cupon(u0 u0Var) {
        super(u0Var, "SdtSDTRespuestaValidaCodigo_cupon");
        this.f13833t = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("codigo", this.f13832s, false, false);
        AddObjectProperty("id", this.f13820g, false, false);
        AddObjectProperty("idTipo", this.f13821h, false, false);
        this.f13827n = this.f13825l;
        this.f13823j = "";
        this.f13824k = d0.trim(d0.str(d0.year(r11), 10, 0));
        this.f13823j += d0.substring("0000", 1, 4 - d0.len(this.f13824k)) + this.f13824k;
        this.f13823j += "-";
        this.f13824k = d0.trim(d0.str(d0.month(this.f13827n), 10, 0));
        this.f13823j += d0.substring("00", 1, 2 - d0.len(this.f13824k)) + this.f13824k;
        this.f13823j += "-";
        this.f13824k = d0.trim(d0.str(d0.day(this.f13827n), 10, 0));
        this.f13823j += d0.substring("00", 1, 2 - d0.len(this.f13824k)) + this.f13824k;
        this.f13823j += "T";
        this.f13824k = d0.trim(d0.str(d0.hour(this.f13827n), 10, 0));
        this.f13823j += d0.substring("00", 1, 2 - d0.len(this.f13824k)) + this.f13824k;
        this.f13823j += ":";
        this.f13824k = d0.trim(d0.str(d0.minute(this.f13827n), 10, 0));
        this.f13823j += d0.substring("00", 1, 2 - d0.len(this.f13824k)) + this.f13824k;
        this.f13823j += ":";
        this.f13824k = d0.trim(d0.str(d0.second(this.f13827n), 10, 0));
        String str = this.f13823j + d0.substring("00", 1, 2 - d0.len(this.f13824k)) + this.f13824k;
        this.f13823j = str;
        AddObjectProperty("vigenciaFin", str, false, false);
        this.f13827n = this.f13826m;
        this.f13823j = "";
        this.f13824k = d0.trim(d0.str(d0.year(r1), 10, 0));
        this.f13823j += d0.substring("0000", 1, 4 - d0.len(this.f13824k)) + this.f13824k;
        this.f13823j += "-";
        this.f13824k = d0.trim(d0.str(d0.month(this.f13827n), 10, 0));
        this.f13823j += d0.substring("00", 1, 2 - d0.len(this.f13824k)) + this.f13824k;
        this.f13823j += "-";
        this.f13824k = d0.trim(d0.str(d0.day(this.f13827n), 10, 0));
        this.f13823j += d0.substring("00", 1, 2 - d0.len(this.f13824k)) + this.f13824k;
        this.f13823j += "T";
        this.f13824k = d0.trim(d0.str(d0.hour(this.f13827n), 10, 0));
        this.f13823j += d0.substring("00", 1, 2 - d0.len(this.f13824k)) + this.f13824k;
        this.f13823j += ":";
        this.f13824k = d0.trim(d0.str(d0.minute(this.f13827n), 10, 0));
        this.f13823j += d0.substring("00", 1, 2 - d0.len(this.f13824k)) + this.f13824k;
        this.f13823j += ":";
        this.f13824k = d0.trim(d0.str(d0.second(this.f13827n), 10, 0));
        String str2 = this.f13823j + d0.substring("00", 1, 2 - d0.len(this.f13824k)) + this.f13824k;
        this.f13823j = str2;
        AddObjectProperty("vigenciaIni", str2, false, false);
        Object obj = this.f13833t;
        if (obj != null) {
            AddObjectProperty("cuponera", obj, false, false);
        }
        AddObjectProperty("isVigente", Boolean.valueOf(this.f13828o), false, false);
        AddObjectProperty("requiereTicket", Boolean.valueOf(this.f13829p), false, false);
    }
}
