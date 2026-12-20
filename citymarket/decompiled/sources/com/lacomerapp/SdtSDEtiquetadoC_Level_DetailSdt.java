package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.Date;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDEtiquetadoC_Level_DetailSdt extends com.genexus.xml.c {
    private static HashMap C = new HashMap();
    protected String A;
    protected SdtRequestCasoSF B;

    /* renamed from: a, reason: collision with root package name */
    protected byte f11429a;

    /* renamed from: b, reason: collision with root package name */
    protected short f11430b;

    /* renamed from: c, reason: collision with root package name */
    protected short f11431c;

    /* renamed from: d, reason: collision with root package name */
    protected long f11432d;

    /* renamed from: e, reason: collision with root package name */
    protected String f11433e;

    /* renamed from: f, reason: collision with root package name */
    protected String f11434f;

    /* renamed from: g, reason: collision with root package name */
    protected String f11435g;

    /* renamed from: h, reason: collision with root package name */
    protected String f11436h;

    /* renamed from: i, reason: collision with root package name */
    protected String f11437i;

    /* renamed from: j, reason: collision with root package name */
    protected Date f11438j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f11439k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f11440l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f11441m;

    /* renamed from: n, reason: collision with root package name */
    protected String f11442n;

    /* renamed from: o, reason: collision with root package name */
    protected String f11443o;

    /* renamed from: p, reason: collision with root package name */
    protected String f11444p;

    /* renamed from: q, reason: collision with root package name */
    protected String f11445q;

    /* renamed from: r, reason: collision with root package name */
    protected String f11446r;

    /* renamed from: s, reason: collision with root package name */
    protected String f11447s;

    /* renamed from: t, reason: collision with root package name */
    protected String f11448t;

    /* renamed from: u, reason: collision with root package name */
    protected String f11449u;

    /* renamed from: v, reason: collision with root package name */
    protected String f11450v;

    /* renamed from: w, reason: collision with root package name */
    protected String f11451w;

    /* renamed from: x, reason: collision with root package name */
    protected String f11452x;

    /* renamed from: y, reason: collision with root package name */
    protected String f11453y;

    /* renamed from: z, reason: collision with root package name */
    protected String f11454z;

    public SdtSDEtiquetadoC_Level_DetailSdt() {
        this(new u0(SdtSDEtiquetadoC_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) C.get(str);
    }

    public String getgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Auxserviciojson() {
        return this.f11451w;
    }

    public String getgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Comentario() {
        return this.f11442n;
    }

    public String getgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Descripcion() {
        return this.f11454z;
    }

    public String getgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Gxdynprop() {
        return this.f11434f;
    }

    public String getgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Historialjson() {
        return this.f11445q;
    }

    public boolean getgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Incomentario() {
        return this.f11439k;
    }

    public String getgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Nivel() {
        return this.f11452x;
    }

    public String getgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Nivelanterior() {
        return this.f11453y;
    }

    public long getgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Pedidoid() {
        return this.f11432d;
    }

    public String getgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Pgmname() {
        return this.f11433e;
    }

    public SdtRequestCasoSF getgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Requestcasosf() {
        if (this.B == null) {
            this.B = new SdtRequestCasoSF(this.remoteHandle, this.context);
        }
        this.f11429a = (byte) 0;
        return this.B;
    }

    public boolean getgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Requestcasosf_IsNull() {
        return this.B == null;
    }

    public String getgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Seguridadjson() {
        return this.f11450v;
    }

    public String getgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Strclieid() {
        return this.f11443o;
    }

    public String getgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Strsucid() {
        return this.f11444p;
    }

    public String getgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Tipificacion_1() {
        return this.f11446r;
    }

    public String getgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Tipificacion_2() {
        return this.f11447s;
    }

    public String getgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Tipificacion_3() {
        return this.f11448t;
    }

    public String getgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Tipificacion_4() {
        return this.f11449u;
    }

    public String getgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Tipoanterior() {
        return this.A;
    }

    public Date getgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Today() {
        return this.f11438j;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f11441m = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f11442n = "";
        this.f11429a = (byte) 1;
        this.f11443o = "";
        this.f11438j = d0.nullDate();
        this.f11444p = "";
        this.f11445q = "";
        this.f11446r = "";
        this.f11447s = "";
        this.f11448t = "";
        this.f11449u = "";
        this.f11450v = "";
        this.f11451w = "";
        this.f11433e = "";
        this.f11452x = "";
        this.f11453y = "";
        this.f11454z = "";
        this.A = "";
        this.f11434f = "";
        this.f11435g = "";
        this.f11436h = "";
        this.f11437i = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f11441m = false;
        this.f11435g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f11431c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f11435g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f11430b = (short) 0;
                this.f11440l = false;
                if (d0.strcmp2(jVar.h0(), "Comentario")) {
                    this.f11442n = jVar.m0();
                    this.f11440l = true;
                    if (t02 > 0) {
                        this.f11430b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pedidoid")) {
                    this.f11432d = getnumericvalue(jVar.m0());
                    this.f11440l = true;
                    if (t02 > 0) {
                        this.f11430b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Requestcasosf")) {
                    if (this.B == null) {
                        this.B = new SdtRequestCasoSF(this.remoteHandle, this.context);
                    }
                    short readxml = this.B.readxml(jVar, "Requestcasosf");
                    this.f11440l = true;
                    if (readxml > 0) {
                        this.f11430b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Strclieid")) {
                    this.f11443o = jVar.m0();
                    this.f11440l = true;
                    if (t02 > 0) {
                        this.f11430b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Today")) {
                    this.f11438j = (d0.strcmp(jVar.m0(), "") == 0 || jVar.J("xsi:nil") == 1) ? d0.nullDate() : com.genexus.xml.c.localUtil.ymdtod((int) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 1, 4), ".")), (int) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 6, 2), ".")), (int) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 9, 2), ".")));
                    this.f11440l = true;
                    if (t02 > 0) {
                        this.f11430b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Strsucid")) {
                    this.f11444p = jVar.m0();
                    this.f11440l = true;
                    if (t02 > 0) {
                        this.f11430b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Incomentario")) {
                    this.f11439k = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f11440l = true;
                    if (t02 > 0) {
                        this.f11430b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Historialjson")) {
                    this.f11445q = jVar.m0();
                    this.f11440l = true;
                    if (t02 > 0) {
                        this.f11430b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Tipificacion_1")) {
                    this.f11446r = jVar.m0();
                    this.f11440l = true;
                    if (t02 > 0) {
                        this.f11430b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Tipificacion_2")) {
                    this.f11447s = jVar.m0();
                    this.f11440l = true;
                    if (t02 > 0) {
                        this.f11430b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Tipificacion_3")) {
                    this.f11448t = jVar.m0();
                    this.f11440l = true;
                    if (t02 > 0) {
                        this.f11430b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Tipificacion_4")) {
                    this.f11449u = jVar.m0();
                    this.f11440l = true;
                    if (t02 > 0) {
                        this.f11430b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Seguridadjson")) {
                    this.f11450v = jVar.m0();
                    this.f11440l = true;
                    if (t02 > 0) {
                        this.f11430b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Auxserviciojson")) {
                    this.f11451w = jVar.m0();
                    this.f11440l = true;
                    if (t02 > 0) {
                        this.f11430b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f11433e = jVar.m0();
                    this.f11440l = true;
                    if (t02 > 0) {
                        this.f11430b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Nivel")) {
                    this.f11452x = jVar.m0();
                    this.f11440l = true;
                    if (t02 > 0) {
                        this.f11430b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Nivelanterior")) {
                    this.f11453y = jVar.m0();
                    this.f11440l = true;
                    if (t02 > 0) {
                        this.f11430b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Descripcion")) {
                    this.f11454z = jVar.m0();
                    this.f11440l = true;
                    if (t02 > 0) {
                        this.f11430b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Tipoanterior")) {
                    this.A = jVar.m0();
                    this.f11440l = true;
                    if (t02 > 0) {
                        this.f11430b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f11434f = jVar.m0();
                    this.f11440l = true;
                    if (t02 > 0) {
                        this.f11430b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f11440l) {
                    this.f11430b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f11431c = (short) (this.f11431c + 1);
                if (this.f11430b == 0 || this.f11441m) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f11435g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f11431c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Comentario", d0.trim(this.f11442n));
        dVar.b("Pedidoid", d0.trim(d0.str(this.f11432d, 10, 0)));
        b2.d j10 = b2.a.f5233a.j("", "RequestCasoSF", dVar);
        SdtRequestCasoSF sdtRequestCasoSF = this.B;
        if (sdtRequestCasoSF != null) {
            sdtRequestCasoSF.sdttoentity(j10);
        }
        dVar.b("Requestcasosf", j10);
        dVar.b("Strclieid", d0.trim(this.f11443o));
        dVar.b("Today", d0.dateToCharREST(this.f11438j));
        dVar.b("Strsucid", d0.trim(this.f11444p));
        dVar.b("Incomentario", d0.trim(d0.booltostr(this.f11439k)));
        dVar.b("Historialjson", d0.trim(this.f11445q));
        dVar.b("Tipificacion_1", d0.trim(this.f11446r));
        dVar.b("Tipificacion_2", d0.trim(this.f11447s));
        dVar.b("Tipificacion_3", d0.trim(this.f11448t));
        dVar.b("Tipificacion_4", d0.trim(this.f11449u));
        dVar.b("Seguridadjson", d0.trim(this.f11450v));
        dVar.b("Auxserviciojson", d0.trim(this.f11451w));
        dVar.b("Pgmname", d0.trim(this.f11433e));
        dVar.b("Nivel", d0.trim(this.f11452x));
        dVar.b("Nivelanterior", d0.trim(this.f11453y));
        dVar.b("Descripcion", d0.trim(this.f11454z));
        dVar.b("Tipoanterior", d0.trim(this.A));
        dVar.b("Gxdynprop", d0.trim(this.f11434f));
    }

    public void setgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Auxserviciojson(String str) {
        this.f11429a = (byte) 0;
        this.f11451w = str;
    }

    public void setgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Comentario(String str) {
        this.f11429a = (byte) 0;
        this.f11442n = str;
    }

    public void setgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Descripcion(String str) {
        this.f11429a = (byte) 0;
        this.f11454z = str;
    }

    public void setgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Gxdynprop(String str) {
        this.f11429a = (byte) 0;
        this.f11434f = str;
    }

    public void setgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Historialjson(String str) {
        this.f11429a = (byte) 0;
        this.f11445q = str;
    }

    public void setgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Incomentario(boolean z10) {
        this.f11429a = (byte) 0;
        this.f11439k = z10;
    }

    public void setgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Nivel(String str) {
        this.f11429a = (byte) 0;
        this.f11452x = str;
    }

    public void setgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Nivelanterior(String str) {
        this.f11429a = (byte) 0;
        this.f11453y = str;
    }

    public void setgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Pedidoid(long j10) {
        this.f11429a = (byte) 0;
        this.f11432d = j10;
    }

    public void setgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Pgmname(String str) {
        this.f11429a = (byte) 0;
        this.f11433e = str;
    }

    public void setgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Requestcasosf(SdtRequestCasoSF sdtRequestCasoSF) {
        this.f11429a = (byte) 0;
        this.B = sdtRequestCasoSF;
    }

    public void setgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Requestcasosf_SetNull() {
        this.B = null;
    }

    public void setgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Seguridadjson(String str) {
        this.f11429a = (byte) 0;
        this.f11450v = str;
    }

    public void setgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Strclieid(String str) {
        this.f11429a = (byte) 0;
        this.f11443o = str;
    }

    public void setgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Strsucid(String str) {
        this.f11429a = (byte) 0;
        this.f11444p = str;
    }

    public void setgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Tipificacion_1(String str) {
        this.f11429a = (byte) 0;
        this.f11446r = str;
    }

    public void setgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Tipificacion_2(String str) {
        this.f11429a = (byte) 0;
        this.f11447s = str;
    }

    public void setgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Tipificacion_3(String str) {
        this.f11429a = (byte) 0;
        this.f11448t = str;
    }

    public void setgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Tipificacion_4(String str) {
        this.f11429a = (byte) 0;
        this.f11449u = str;
    }

    public void setgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Tipoanterior(String str) {
        this.f11429a = (byte) 0;
        this.A = str;
    }

    public void setgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Today(Date date) {
        this.f11429a = (byte) 0;
        this.f11438j = date;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDEtiquetadoC_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Comentario", this.f11442n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pedidoid", d0.trim(d0.str(this.f11432d, 10, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        if (this.B != null) {
            this.B.writexml(kVar, "Requestcasosf", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/");
        }
        kVar.s("Strclieid", this.f11443o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        this.f11436h = "";
        this.f11437i = d0.trim(d0.str(d0.year(this.f11438j), 10, 0));
        this.f11436h += d0.substring("0000", 1, 4 - d0.len(this.f11437i)) + this.f11437i;
        this.f11436h += "-";
        this.f11437i = d0.trim(d0.str(d0.month(this.f11438j), 10, 0));
        this.f11436h += d0.substring("00", 1, 2 - d0.len(this.f11437i)) + this.f11437i;
        this.f11436h += "-";
        this.f11437i = d0.trim(d0.str(d0.day(this.f11438j), 10, 0));
        String str3 = this.f11436h + d0.substring("00", 1, 2 - d0.len(this.f11437i)) + this.f11437i;
        this.f11436h = str3;
        kVar.s("Today", str3);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Strsucid", this.f11444p);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Incomentario", d0.booltostr(this.f11439k));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Historialjson", this.f11445q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Tipificacion_1", this.f11446r);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Tipificacion_2", this.f11447s);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Tipificacion_3", this.f11448t);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Tipificacion_4", this.f11449u);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Seguridadjson", this.f11450v);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Auxserviciojson", this.f11451w);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f11433e);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Nivel", this.f11452x);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Nivelanterior", this.f11453y);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Descripcion", this.f11454z);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Tipoanterior", this.A);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f11434f);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDEtiquetadoC_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDEtiquetadoC_Level_DetailSdt");
        this.B = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDEtiquetadoC_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDEtiquetadoC_Level_DetailSdt");
        this.B = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Comentario", this.f11442n, false, false);
        AddObjectProperty("Pedidoid", Long.valueOf(this.f11432d), false, false);
        Object obj = this.B;
        if (obj != null) {
            AddObjectProperty("Requestcasosf", obj, false, false);
        }
        AddObjectProperty("Strclieid", this.f11443o, false, false);
        this.f11436h = "";
        this.f11437i = d0.trim(d0.str(d0.year(this.f11438j), 10, 0));
        this.f11436h += d0.substring("0000", 1, 4 - d0.len(this.f11437i)) + this.f11437i;
        this.f11436h += "-";
        this.f11437i = d0.trim(d0.str(d0.month(this.f11438j), 10, 0));
        this.f11436h += d0.substring("00", 1, 2 - d0.len(this.f11437i)) + this.f11437i;
        this.f11436h += "-";
        this.f11437i = d0.trim(d0.str(d0.day(this.f11438j), 10, 0));
        String str = this.f11436h + d0.substring("00", 1, 2 - d0.len(this.f11437i)) + this.f11437i;
        this.f11436h = str;
        AddObjectProperty("Today", str, false, false);
        AddObjectProperty("Strsucid", this.f11444p, false, false);
        AddObjectProperty("Incomentario", Boolean.valueOf(this.f11439k), false, false);
        AddObjectProperty("Historialjson", this.f11445q, false, false);
        AddObjectProperty("Tipificacion_1", this.f11446r, false, false);
        AddObjectProperty("Tipificacion_2", this.f11447s, false, false);
        AddObjectProperty("Tipificacion_3", this.f11448t, false, false);
        AddObjectProperty("Tipificacion_4", this.f11449u, false, false);
        AddObjectProperty("Seguridadjson", this.f11450v, false, false);
        AddObjectProperty("Auxserviciojson", this.f11451w, false, false);
        AddObjectProperty("Pgmname", this.f11433e, false, false);
        AddObjectProperty("Nivel", this.f11452x, false, false);
        AddObjectProperty("Nivelanterior", this.f11453y, false, false);
        AddObjectProperty("Descripcion", this.f11454z, false, false);
        AddObjectProperty("Tipoanterior", this.A, false, false);
        AddObjectProperty("Gxdynprop", this.f11434f, false, false);
    }
}
