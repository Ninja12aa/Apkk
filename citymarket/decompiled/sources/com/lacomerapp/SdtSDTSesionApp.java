package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.Date;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTSesionApp extends com.genexus.xml.c {

    /* renamed from: x, reason: collision with root package name */
    private static HashMap f13987x = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13988a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f13989b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f13990c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f13991d;

    /* renamed from: e, reason: collision with root package name */
    protected short f13992e;

    /* renamed from: f, reason: collision with root package name */
    protected short f13993f;

    /* renamed from: g, reason: collision with root package name */
    protected long f13994g;

    /* renamed from: h, reason: collision with root package name */
    protected String f13995h;

    /* renamed from: i, reason: collision with root package name */
    protected String f13996i;

    /* renamed from: j, reason: collision with root package name */
    protected String f13997j;

    /* renamed from: k, reason: collision with root package name */
    protected String f13998k;

    /* renamed from: l, reason: collision with root package name */
    protected Date f13999l;

    /* renamed from: m, reason: collision with root package name */
    protected Date f14000m;

    /* renamed from: n, reason: collision with root package name */
    protected Date f14001n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f14002o;

    /* renamed from: p, reason: collision with root package name */
    protected boolean f14003p;

    /* renamed from: q, reason: collision with root package name */
    protected String f14004q;

    /* renamed from: r, reason: collision with root package name */
    protected String f14005r;

    /* renamed from: s, reason: collision with root package name */
    protected String f14006s;

    /* renamed from: t, reason: collision with root package name */
    protected String f14007t;

    /* renamed from: u, reason: collision with root package name */
    protected String f14008u;

    /* renamed from: v, reason: collision with root package name */
    protected String f14009v;

    /* renamed from: w, reason: collision with root package name */
    protected String f14010w;

    public SdtSDTSesionApp() {
        this(new u0(SdtSDTSesionApp.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13987x.get(str);
    }

    public String getgxTv_SdtSDTSesionApp_Sesionappformato() {
        return this.f14010w;
    }

    public String getgxTv_SdtSDTSesionApp_Sesionappversioncode() {
        return this.f14008u;
    }

    public String getgxTv_SdtSDTSesionApp_Sesionappversionname() {
        return this.f14009v;
    }

    public long getgxTv_SdtSDTSesionApp_Sesioncliid() {
        return this.f13994g;
    }

    public byte getgxTv_SdtSDTSesionApp_Sesiondevicetype() {
        return this.f13989b;
    }

    public Date getgxTv_SdtSDTSesionApp_Sesionfechaactualizacion() {
        return this.f14000m;
    }

    public Date getgxTv_SdtSDTSesionApp_Sesionfecharegistro() {
        return this.f13999l;
    }

    public String getgxTv_SdtSDTSesionApp_Sesionid() {
        return this.f14004q;
    }

    public String getgxTv_SdtSDTSesionApp_Sesionlanguage() {
        return this.f13995h;
    }

    public String getgxTv_SdtSDTSesionApp_Sesionosname() {
        return this.f14005r;
    }

    public String getgxTv_SdtSDTSesionApp_Sesionosversion() {
        return this.f14006s;
    }

    public String getgxTv_SdtSDTSesionApp_Sesionplatformname() {
        return this.f14007t;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f14003p = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14004q = "";
        this.f13988a = (byte) 1;
        this.f14005r = "";
        this.f14006s = "";
        this.f13995h = "";
        this.f14007t = "";
        this.f14008u = "";
        this.f14009v = "";
        this.f13999l = d0.resetTime(d0.nullDate());
        this.f13990c = (byte) 1;
        this.f14000m = d0.resetTime(d0.nullDate());
        this.f13991d = (byte) 1;
        this.f14010w = "";
        this.f13996i = "";
        this.f13997j = "";
        this.f13998k = "";
        this.f14001n = d0.resetTime(d0.nullDate());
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
        this.f14003p = false;
        this.f13996i = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13993f = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13996i) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13992e = r22;
                this.f14002o = r22;
                if (d0.strcmp2(jVar.h0(), "SesionID")) {
                    this.f14004q = jVar.m0();
                    this.f14002o = true;
                    if (t02 > 0) {
                        this.f13992e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SesionCliId")) {
                    this.f13994g = getnumericvalue(jVar.m0());
                    this.f14002o = true;
                    if (t02 > 0) {
                        this.f13992e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SesionOSName")) {
                    this.f14005r = jVar.m0();
                    this.f14002o = true;
                    if (t02 > 0) {
                        this.f13992e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SesionOSVersion")) {
                    this.f14006s = jVar.m0();
                    this.f14002o = true;
                    if (t02 > 0) {
                        this.f13992e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SesionLanguage")) {
                    this.f13995h = jVar.m0();
                    this.f14002o = true;
                    if (t02 > 0) {
                        this.f13992e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SesionDeviceType")) {
                    this.f13989b = (byte) getnumericvalue(jVar.m0());
                    this.f14002o = true;
                    if (t02 > 0) {
                        this.f13992e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SesionPlatformName")) {
                    this.f14007t = jVar.m0();
                    this.f14002o = true;
                    if (t02 > 0) {
                        this.f13992e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SesionAppVersionCode")) {
                    this.f14008u = jVar.m0();
                    this.f14002o = true;
                    if (t02 > 0) {
                        this.f13992e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SesionAppVersionName")) {
                    this.f14009v = jVar.m0();
                    this.f14002o = true;
                    if (t02 > 0) {
                        this.f13992e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SesionFechaRegistro")) {
                    if (d0.strcmp(jVar.m0(), "") == 0 || jVar.J("xsi:nil") == 1) {
                        s10 = t02;
                        str2 = "xsi:nil";
                        this.f13999l = d0.resetTime(d0.nullDate());
                        this.f13990c = (byte) 1;
                    } else {
                        this.f13990c = r22;
                        str2 = "xsi:nil";
                        s10 = t02;
                        this.f13999l = com.genexus.xml.c.localUtil.ymdhmsToT((short) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 1, 4), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 6, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 9, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 12, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 15, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 18, 2), ".")));
                    }
                    this.f14002o = true;
                    if (s10 > 0) {
                        this.f13992e = (short) 1;
                    }
                    t02 = jVar.t0();
                } else {
                    str2 = "xsi:nil";
                }
                if (d0.strcmp2(jVar.h0(), "SesionFechaActualizacion")) {
                    if (d0.strcmp(jVar.m0(), "") == 0 || jVar.J(str2) == 1) {
                        z10 = false;
                        this.f14000m = d0.resetTime(d0.nullDate());
                        this.f13991d = (byte) 1;
                    } else {
                        z10 = false;
                        this.f13991d = (byte) 0;
                        this.f14000m = com.genexus.xml.c.localUtil.ymdhmsToT((short) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 1, 4), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 6, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 9, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 12, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 15, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 18, 2), ".")));
                    }
                    this.f14002o = true;
                    if (t02 > 0) {
                        this.f13992e = (short) 1;
                    }
                    t02 = jVar.t0();
                    r22 = z10;
                } else {
                    r22 = 0;
                }
                if (d0.strcmp2(jVar.h0(), "SesionAppFormato")) {
                    this.f14010w = jVar.m0();
                    this.f14002o = true;
                    if (t02 > 0) {
                        this.f13992e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14002o) {
                    this.f13992e = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13993f = (short) (this.f13993f + 1);
                if (this.f13992e == 0 || this.f14003p) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13996i);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13993f * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTSesionApp_Sesionappformato(String str) {
        this.f13988a = (byte) 0;
        this.f14010w = str;
    }

    public void setgxTv_SdtSDTSesionApp_Sesionappversioncode(String str) {
        this.f13988a = (byte) 0;
        this.f14008u = str;
    }

    public void setgxTv_SdtSDTSesionApp_Sesionappversionname(String str) {
        this.f13988a = (byte) 0;
        this.f14009v = str;
    }

    public void setgxTv_SdtSDTSesionApp_Sesioncliid(long j10) {
        this.f13988a = (byte) 0;
        this.f13994g = j10;
    }

    public void setgxTv_SdtSDTSesionApp_Sesiondevicetype(byte b10) {
        this.f13988a = (byte) 0;
        this.f13989b = b10;
    }

    public void setgxTv_SdtSDTSesionApp_Sesionfechaactualizacion(Date date) {
        this.f13991d = (byte) 0;
        this.f13988a = (byte) 0;
        this.f14000m = date;
    }

    public void setgxTv_SdtSDTSesionApp_Sesionfecharegistro(Date date) {
        this.f13990c = (byte) 0;
        this.f13988a = (byte) 0;
        this.f13999l = date;
    }

    public void setgxTv_SdtSDTSesionApp_Sesionid(String str) {
        this.f13988a = (byte) 0;
        this.f14004q = str;
    }

    public void setgxTv_SdtSDTSesionApp_Sesionlanguage(String str) {
        this.f13988a = (byte) 0;
        this.f13995h = str;
    }

    public void setgxTv_SdtSDTSesionApp_Sesionosname(String str) {
        this.f13988a = (byte) 0;
        this.f14005r = str;
    }

    public void setgxTv_SdtSDTSesionApp_Sesionosversion(String str) {
        this.f13988a = (byte) 0;
        this.f14006s = str;
    }

    public void setgxTv_SdtSDTSesionApp_Sesionplatformname(String str) {
        this.f13988a = (byte) 0;
        this.f14007t = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x02e2, code lost:
    
        if (h2.d0.strcmp(r4, "LaComerApp_PerfHorario") != 0) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x02e4, code lost:
    
        r17.p("xmlns", "LaComerApp_PerfHorario");
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x04a1, code lost:
    
        if (h2.d0.strcmp(r4, "LaComerApp_PerfHorario") != 0) goto L56;
     */
    @Override // com.genexus.xml.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        String str3;
        String str4 = str;
        if (d0.strcmp("", str4) == 0) {
            str4 = "SDTSesionApp";
        }
        String str5 = str2;
        if (d0.strcmp("", str5) == 0) {
            str5 = "LaComerApp_PerfHorario";
        }
        kVar.y(str4);
        if (d0.strcmp(d0.left(str5, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str5);
        } else {
            str5 = d0.right(str5, d0.len(str5) - 10);
        }
        kVar.s("SesionID", this.f14004q);
        if (d0.strcmp(str5, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SesionCliId", d0.trim(d0.str(this.f13994g, 10, 0)));
        if (d0.strcmp(str5, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SesionOSName", this.f14005r);
        if (d0.strcmp(str5, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SesionOSVersion", this.f14006s);
        if (d0.strcmp(str5, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SesionLanguage", this.f13995h);
        if (d0.strcmp(str5, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SesionDeviceType", d0.trim(d0.str(this.f13989b, 1, 0)));
        if (d0.strcmp(str5, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SesionPlatformName", this.f14007t);
        if (d0.strcmp(str5, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SesionAppVersionCode", this.f14008u);
        if (d0.strcmp(str5, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SesionAppVersionName", this.f14009v);
        if (d0.strcmp(str5, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (d0.dateCompare(d0.nullDate(), this.f13999l) && this.f13990c == 1) {
            kVar.s("SesionFechaRegistro", "");
            if (d0.strcmp(str5, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
            str3 = "0000";
        } else {
            this.f13997j = "";
            this.f13998k = d0.trim(d0.str(d0.year(this.f13999l), 10, 0));
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f13997j);
            str3 = "0000";
            sb2.append(d0.substring(str3, 1, 4 - d0.len(this.f13998k)));
            sb2.append(this.f13998k);
            this.f13997j = sb2.toString();
            this.f13997j += "-";
            this.f13998k = d0.trim(d0.str(d0.month(this.f13999l), 10, 0));
            this.f13997j += d0.substring("00", 1, 2 - d0.len(this.f13998k)) + this.f13998k;
            this.f13997j += "-";
            this.f13998k = d0.trim(d0.str(d0.day(this.f13999l), 10, 0));
            this.f13997j += d0.substring("00", 1, 2 - d0.len(this.f13998k)) + this.f13998k;
            this.f13997j += "T";
            this.f13998k = d0.trim(d0.str(d0.hour(this.f13999l), 10, 0));
            this.f13997j += d0.substring("00", 1, 2 - d0.len(this.f13998k)) + this.f13998k;
            this.f13997j += ":";
            this.f13998k = d0.trim(d0.str(d0.minute(this.f13999l), 10, 0));
            this.f13997j += d0.substring("00", 1, 2 - d0.len(this.f13998k)) + this.f13998k;
            this.f13997j += ":";
            this.f13998k = d0.trim(d0.str(d0.second(this.f13999l), 10, 0));
            String str6 = this.f13997j + d0.substring("00", 1, 2 - d0.len(this.f13998k)) + this.f13998k;
            this.f13997j = str6;
            kVar.s("SesionFechaRegistro", str6);
            if (d0.strcmp(str5, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        if (d0.dateCompare(d0.nullDate(), this.f14000m) && this.f13991d == 1) {
            kVar.s("SesionFechaActualizacion", "");
        } else {
            this.f13997j = "";
            this.f13998k = d0.trim(d0.str(d0.year(this.f14000m), 10, 0));
            this.f13997j += d0.substring(str3, 1, 4 - d0.len(this.f13998k)) + this.f13998k;
            this.f13997j += "-";
            this.f13998k = d0.trim(d0.str(d0.month(this.f14000m), 10, 0));
            this.f13997j += d0.substring("00", 1, 2 - d0.len(this.f13998k)) + this.f13998k;
            this.f13997j += "-";
            this.f13998k = d0.trim(d0.str(d0.day(this.f14000m), 10, 0));
            this.f13997j += d0.substring("00", 1, 2 - d0.len(this.f13998k)) + this.f13998k;
            this.f13997j += "T";
            this.f13998k = d0.trim(d0.str(d0.hour(this.f14000m), 10, 0));
            this.f13997j += d0.substring("00", 1, 2 - d0.len(this.f13998k)) + this.f13998k;
            this.f13997j += ":";
            this.f13998k = d0.trim(d0.str(d0.minute(this.f14000m), 10, 0));
            this.f13997j += d0.substring("00", 1, 2 - d0.len(this.f13998k)) + this.f13998k;
            this.f13997j += ":";
            this.f13998k = d0.trim(d0.str(d0.second(this.f14000m), 10, 0));
            String str7 = this.f13997j + d0.substring("00", 1, 2 - d0.len(this.f13998k)) + this.f13998k;
            this.f13997j = str7;
            kVar.s("SesionFechaActualizacion", str7);
        }
        kVar.s("SesionAppFormato", this.f14010w);
        if (d0.strcmp(str5, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTSesionApp(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTSesionApp");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTSesionApp(u0 u0Var) {
        super(u0Var, "SdtSDTSesionApp");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("SesionID", this.f14004q, false, false);
        AddObjectProperty("SesionCliId", Long.valueOf(this.f13994g), false, false);
        AddObjectProperty("SesionOSName", this.f14005r, false, false);
        AddObjectProperty("SesionOSVersion", this.f14006s, false, false);
        AddObjectProperty("SesionLanguage", this.f13995h, false, false);
        AddObjectProperty("SesionDeviceType", Byte.valueOf(this.f13989b), false, false);
        AddObjectProperty("SesionPlatformName", this.f14007t, false, false);
        AddObjectProperty("SesionAppVersionCode", this.f14008u, false, false);
        AddObjectProperty("SesionAppVersionName", this.f14009v, false, false);
        this.f14001n = this.f13999l;
        this.f13997j = "";
        this.f13998k = d0.trim(d0.str(d0.year(r11), 10, 0));
        this.f13997j += d0.substring("0000", 1, 4 - d0.len(this.f13998k)) + this.f13998k;
        this.f13997j += "-";
        this.f13998k = d0.trim(d0.str(d0.month(this.f14001n), 10, 0));
        this.f13997j += d0.substring("00", 1, 2 - d0.len(this.f13998k)) + this.f13998k;
        this.f13997j += "-";
        this.f13998k = d0.trim(d0.str(d0.day(this.f14001n), 10, 0));
        this.f13997j += d0.substring("00", 1, 2 - d0.len(this.f13998k)) + this.f13998k;
        this.f13997j += "T";
        this.f13998k = d0.trim(d0.str(d0.hour(this.f14001n), 10, 0));
        this.f13997j += d0.substring("00", 1, 2 - d0.len(this.f13998k)) + this.f13998k;
        this.f13997j += ":";
        this.f13998k = d0.trim(d0.str(d0.minute(this.f14001n), 10, 0));
        this.f13997j += d0.substring("00", 1, 2 - d0.len(this.f13998k)) + this.f13998k;
        this.f13997j += ":";
        this.f13998k = d0.trim(d0.str(d0.second(this.f14001n), 10, 0));
        String str = this.f13997j + d0.substring("00", 1, 2 - d0.len(this.f13998k)) + this.f13998k;
        this.f13997j = str;
        AddObjectProperty("SesionFechaRegistro", str, false, false);
        this.f14001n = this.f14000m;
        this.f13997j = "";
        this.f13998k = d0.trim(d0.str(d0.year(r1), 10, 0));
        this.f13997j += d0.substring("0000", 1, 4 - d0.len(this.f13998k)) + this.f13998k;
        this.f13997j += "-";
        this.f13998k = d0.trim(d0.str(d0.month(this.f14001n), 10, 0));
        this.f13997j += d0.substring("00", 1, 2 - d0.len(this.f13998k)) + this.f13998k;
        this.f13997j += "-";
        this.f13998k = d0.trim(d0.str(d0.day(this.f14001n), 10, 0));
        this.f13997j += d0.substring("00", 1, 2 - d0.len(this.f13998k)) + this.f13998k;
        this.f13997j += "T";
        this.f13998k = d0.trim(d0.str(d0.hour(this.f14001n), 10, 0));
        this.f13997j += d0.substring("00", 1, 2 - d0.len(this.f13998k)) + this.f13998k;
        this.f13997j += ":";
        this.f13998k = d0.trim(d0.str(d0.minute(this.f14001n), 10, 0));
        this.f13997j += d0.substring("00", 1, 2 - d0.len(this.f13998k)) + this.f13998k;
        this.f13997j += ":";
        this.f13998k = d0.trim(d0.str(d0.second(this.f14001n), 10, 0));
        String str2 = this.f13997j + d0.substring("00", 1, 2 - d0.len(this.f13998k)) + this.f13998k;
        this.f13997j = str2;
        AddObjectProperty("SesionFechaActualizacion", str2, false, false);
        AddObjectProperty("SesionAppFormato", this.f14010w, false, false);
    }
}
