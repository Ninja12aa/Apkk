package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDAtencion_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: z, reason: collision with root package name */
    private static HashMap f10891z = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10892a;

    /* renamed from: b, reason: collision with root package name */
    protected short f10893b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10894c;

    /* renamed from: d, reason: collision with root package name */
    protected short f10895d;

    /* renamed from: e, reason: collision with root package name */
    protected int f10896e;

    /* renamed from: f, reason: collision with root package name */
    protected long f10897f;

    /* renamed from: g, reason: collision with root package name */
    protected BigDecimal f10898g;

    /* renamed from: h, reason: collision with root package name */
    protected String f10899h;

    /* renamed from: i, reason: collision with root package name */
    protected String f10900i;

    /* renamed from: j, reason: collision with root package name */
    protected String f10901j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f10902k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f10903l;

    /* renamed from: m, reason: collision with root package name */
    protected String f10904m;

    /* renamed from: n, reason: collision with root package name */
    protected String f10905n;

    /* renamed from: o, reason: collision with root package name */
    protected String f10906o;

    /* renamed from: p, reason: collision with root package name */
    protected String f10907p;

    /* renamed from: q, reason: collision with root package name */
    protected String f10908q;

    /* renamed from: r, reason: collision with root package name */
    protected String f10909r;

    /* renamed from: s, reason: collision with root package name */
    protected String f10910s;

    /* renamed from: t, reason: collision with root package name */
    protected String f10911t;

    /* renamed from: u, reason: collision with root package name */
    protected String f10912u;

    /* renamed from: v, reason: collision with root package name */
    protected String f10913v;

    /* renamed from: w, reason: collision with root package name */
    protected String f10914w;

    /* renamed from: x, reason: collision with root package name */
    protected h2.p f10915x;

    /* renamed from: y, reason: collision with root package name */
    protected h2.p f10916y;

    public SdtSDAtencion_Level_DetailSdt() {
        this(new u0(SdtSDAtencion_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10891z.get(str);
    }

    public String getgxTv_SdtSDAtencion_Level_DetailSdt_Aux_pgmname() {
        return this.f10913v;
    }

    public String getgxTv_SdtSDAtencion_Level_DetailSdt_Campobusqueda() {
        return this.f10908q;
    }

    public String getgxTv_SdtSDAtencion_Level_DetailSdt_Descripcionmensaje() {
        return this.f10907p;
    }

    public String getgxTv_SdtSDAtencion_Level_DetailSdt_Etiquetasjson() {
        return this.f10909r;
    }

    @k0
    public String getgxTv_SdtSDAtencion_Level_DetailSdt_Flechaseleccion() {
        return this.f10914w;
    }

    public String getgxTv_SdtSDAtencion_Level_DetailSdt_Flechaseleccion_gxi() {
        return this.f10905n;
    }

    public String getgxTv_SdtSDAtencion_Level_DetailSdt_Formatoseleccionado() {
        return this.f10911t;
    }

    public String getgxTv_SdtSDAtencion_Level_DetailSdt_Gxdynprop() {
        return this.f10900i;
    }

    public String getgxTv_SdtSDAtencion_Level_DetailSdt_Historialjson() {
        return this.f10910s;
    }

    public BigDecimal getgxTv_SdtSDAtencion_Level_DetailSdt_Importetotal() {
        return this.f10898g;
    }

    public String getgxTv_SdtSDAtencion_Level_DetailSdt_Menuseccion() {
        return this.f10912u;
    }

    public long getgxTv_SdtSDAtencion_Level_DetailSdt_Pedidoid() {
        return this.f10897f;
    }

    public String getgxTv_SdtSDAtencion_Level_DetailSdt_Pgmname() {
        return this.f10899h;
    }

    public h2.p getgxTv_SdtSDAtencion_Level_DetailSdt_Sdthistorialsf() {
        if (this.f10915x == null) {
            this.f10915x = new h2.p(SdtSDTHistorialSF_SDTHistorialSFItem.class, "SDTHistorialSFItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f10892a = (byte) 0;
        return this.f10915x;
    }

    public boolean getgxTv_SdtSDAtencion_Level_DetailSdt_Sdthistorialsf_IsNull() {
        return this.f10915x == null;
    }

    public h2.p getgxTv_SdtSDAtencion_Level_DetailSdt_Sdtsugerenciabusqueda() {
        if (this.f10916y == null) {
            this.f10916y = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f10892a = (byte) 0;
        return this.f10916y;
    }

    public boolean getgxTv_SdtSDAtencion_Level_DetailSdt_Sdtsugerenciabusqueda_IsNull() {
        return this.f10916y == null;
    }

    public String getgxTv_SdtSDAtencion_Level_DetailSdt_Sucursalnombre() {
        return this.f10904m;
    }

    public int getgxTv_SdtSDAtencion_Level_DetailSdt_Timercarrito() {
        return this.f10896e;
    }

    public String getgxTv_SdtSDAtencion_Level_DetailSdt_Titulo() {
        return this.f10906o;
    }

    public short getgxTv_SdtSDAtencion_Level_DetailSdt_Totalarticulos() {
        return this.f10893b;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f10903l = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10892a = (byte) 1;
        this.f10904m = "";
        this.f10914w = "";
        this.f10905n = "";
        this.f10898g = h2.k.f28513a;
        this.f10906o = "";
        this.f10907p = "";
        this.f10908q = "";
        this.f10909r = "";
        this.f10910s = "";
        this.f10911t = "";
        this.f10912u = "";
        this.f10913v = "";
        this.f10899h = "";
        this.f10900i = "";
        this.f10901j = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10903l = false;
        this.f10901j = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10895d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10901j) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10894c = (short) 0;
                this.f10902k = false;
                if (d0.strcmp2(jVar.h0(), "Sdthistorialsf")) {
                    if (this.f10915x == null) {
                        this.f10915x = new h2.p(SdtSDTHistorialSF_SDTHistorialSFItem.class, "SDTHistorialSFItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f10915x.S(jVar, "Sdthistorialsf");
                    }
                    this.f10902k = true;
                    if (t02 > 0) {
                        this.f10894c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdthistorialsf")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                    if (this.f10916y == null) {
                        this.f10916y = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f10916y.S(jVar, "Sdtsugerenciabusqueda");
                    }
                    this.f10902k = true;
                    if (t02 > 0) {
                        this.f10894c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f10893b = (short) getnumericvalue(jVar.m0());
                    this.f10902k = true;
                    if (t02 > 0) {
                        this.f10894c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalnombre")) {
                    this.f10904m = jVar.m0();
                    this.f10902k = true;
                    if (t02 > 0) {
                        this.f10894c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion")) {
                    this.f10914w = jVar.m0();
                    this.f10902k = true;
                    if (t02 > 0) {
                        this.f10894c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion_GXI")) {
                    this.f10905n = jVar.m0();
                    this.f10902k = true;
                    if (t02 > 0) {
                        this.f10894c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Importetotal")) {
                    this.f10898g = h2.k.f(jVar.m0());
                    this.f10902k = true;
                    if (t02 > 0) {
                        this.f10894c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.f10906o = jVar.m0();
                    this.f10902k = true;
                    if (t02 > 0) {
                        this.f10894c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Descripcionmensaje")) {
                    this.f10907p = jVar.m0();
                    this.f10902k = true;
                    if (t02 > 0) {
                        this.f10894c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.f10908q = jVar.m0();
                    this.f10902k = true;
                    if (t02 > 0) {
                        this.f10894c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timercarrito")) {
                    this.f10896e = (int) getnumericvalue(jVar.m0());
                    this.f10902k = true;
                    if (t02 > 0) {
                        this.f10894c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Etiquetasjson")) {
                    this.f10909r = jVar.m0();
                    this.f10902k = true;
                    if (t02 > 0) {
                        this.f10894c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Historialjson")) {
                    this.f10910s = jVar.m0();
                    this.f10902k = true;
                    if (t02 > 0) {
                        this.f10894c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f10911t = jVar.m0();
                    this.f10902k = true;
                    if (t02 > 0) {
                        this.f10894c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Menuseccion")) {
                    this.f10912u = jVar.m0();
                    this.f10902k = true;
                    if (t02 > 0) {
                        this.f10894c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Aux_pgmname")) {
                    this.f10913v = jVar.m0();
                    this.f10902k = true;
                    if (t02 > 0) {
                        this.f10894c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pedidoid")) {
                    this.f10897f = getnumericvalue(jVar.m0());
                    this.f10902k = true;
                    if (t02 > 0) {
                        this.f10894c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f10899h = jVar.m0();
                    this.f10902k = true;
                    if (t02 > 0) {
                        this.f10894c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f10900i = jVar.m0();
                    this.f10902k = true;
                    if (t02 > 0) {
                        this.f10894c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10902k) {
                    this.f10894c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10895d = (short) (this.f10895d + 1);
                if (this.f10894c == 0 || this.f10903l) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10901j);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10895d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.e f10 = b2.a.f5233a.f();
        if (this.f10915x != null) {
            for (int i10 = 0; i10 < this.f10915x.size(); i10++) {
                SdtSDTHistorialSF_SDTHistorialSFItem sdtSDTHistorialSF_SDTHistorialSFItem = (SdtSDTHistorialSF_SDTHistorialSFItem) this.f10915x.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTHistorialSF.SDTHistorialSFItem", dVar, f10);
                sdtSDTHistorialSF_SDTHistorialSFItem.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdthistorialsf", f10);
        b2.e f11 = b2.a.f5233a.f();
        if (this.f10916y != null) {
            for (int i11 = 0; i11 < this.f10916y.size(); i11++) {
                SdtSDTSugerenciaBusqueda sdtSDTSugerenciaBusqueda = (SdtSDTSugerenciaBusqueda) this.f10916y.elementAt(i11);
                b2.d b11 = b2.a.f5233a.b("", "SDTSugerenciaBusqueda", dVar, f11);
                sdtSDTSugerenciaBusqueda.sdttoentity(b11);
                f11.l(b11);
            }
        }
        dVar.b("Sdtsugerenciabusqueda", f11);
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f10893b, 4, 0)));
        dVar.b("Sucursalnombre", d0.trim(this.f10904m));
        String str = this.f10914w;
        dVar.b("Flechaseleccion", (str == null || str.length() != 0) ? d0.trim(this.f10914w) : h2.r.b(this.f10905n));
        dVar.b("Importetotal", d0.trim(d0.str(this.f10898g, 18, 2)));
        dVar.b("Titulo", d0.trim(this.f10906o));
        dVar.b("Descripcionmensaje", d0.trim(this.f10907p));
        dVar.b("Campobusqueda", d0.trim(this.f10908q));
        dVar.b("Timercarrito", d0.trim(d0.str(this.f10896e, 6, 0)));
        dVar.b("Etiquetasjson", d0.trim(this.f10909r));
        dVar.b("Historialjson", d0.trim(this.f10910s));
        dVar.b("Formatoseleccionado", d0.trim(this.f10911t));
        dVar.b("Menuseccion", d0.trim(this.f10912u));
        dVar.b("Aux_pgmname", d0.trim(this.f10913v));
        dVar.b("Pedidoid", d0.trim(d0.str(this.f10897f, 10, 0)));
        dVar.b("Pgmname", d0.trim(this.f10899h));
        dVar.b("Gxdynprop", d0.trim(this.f10900i));
    }

    public void setgxTv_SdtSDAtencion_Level_DetailSdt_Aux_pgmname(String str) {
        this.f10892a = (byte) 0;
        this.f10913v = str;
    }

    public void setgxTv_SdtSDAtencion_Level_DetailSdt_Campobusqueda(String str) {
        this.f10892a = (byte) 0;
        this.f10908q = str;
    }

    public void setgxTv_SdtSDAtencion_Level_DetailSdt_Descripcionmensaje(String str) {
        this.f10892a = (byte) 0;
        this.f10907p = str;
    }

    public void setgxTv_SdtSDAtencion_Level_DetailSdt_Etiquetasjson(String str) {
        this.f10892a = (byte) 0;
        this.f10909r = str;
    }

    public void setgxTv_SdtSDAtencion_Level_DetailSdt_Flechaseleccion(String str) {
        this.f10892a = (byte) 0;
        this.f10914w = str;
    }

    public void setgxTv_SdtSDAtencion_Level_DetailSdt_Flechaseleccion_gxi(String str) {
        this.f10892a = (byte) 0;
        this.f10905n = str;
    }

    public void setgxTv_SdtSDAtencion_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f10892a = (byte) 0;
        this.f10911t = str;
    }

    public void setgxTv_SdtSDAtencion_Level_DetailSdt_Gxdynprop(String str) {
        this.f10892a = (byte) 0;
        this.f10900i = str;
    }

    public void setgxTv_SdtSDAtencion_Level_DetailSdt_Historialjson(String str) {
        this.f10892a = (byte) 0;
        this.f10910s = str;
    }

    public void setgxTv_SdtSDAtencion_Level_DetailSdt_Importetotal(BigDecimal bigDecimal) {
        this.f10892a = (byte) 0;
        this.f10898g = bigDecimal;
    }

    public void setgxTv_SdtSDAtencion_Level_DetailSdt_Menuseccion(String str) {
        this.f10892a = (byte) 0;
        this.f10912u = str;
    }

    public void setgxTv_SdtSDAtencion_Level_DetailSdt_Pedidoid(long j10) {
        this.f10892a = (byte) 0;
        this.f10897f = j10;
    }

    public void setgxTv_SdtSDAtencion_Level_DetailSdt_Pgmname(String str) {
        this.f10892a = (byte) 0;
        this.f10899h = str;
    }

    public void setgxTv_SdtSDAtencion_Level_DetailSdt_Sdthistorialsf(h2.p pVar) {
        this.f10892a = (byte) 0;
        this.f10915x = pVar;
    }

    public void setgxTv_SdtSDAtencion_Level_DetailSdt_Sdthistorialsf_SetNull() {
        this.f10915x = null;
    }

    public void setgxTv_SdtSDAtencion_Level_DetailSdt_Sdtsugerenciabusqueda(h2.p pVar) {
        this.f10892a = (byte) 0;
        this.f10916y = pVar;
    }

    public void setgxTv_SdtSDAtencion_Level_DetailSdt_Sdtsugerenciabusqueda_SetNull() {
        this.f10916y = null;
    }

    public void setgxTv_SdtSDAtencion_Level_DetailSdt_Sucursalnombre(String str) {
        this.f10892a = (byte) 0;
        this.f10904m = str;
    }

    public void setgxTv_SdtSDAtencion_Level_DetailSdt_Timercarrito(int i10) {
        this.f10892a = (byte) 0;
        this.f10896e = i10;
    }

    public void setgxTv_SdtSDAtencion_Level_DetailSdt_Titulo(String str) {
        this.f10892a = (byte) 0;
        this.f10906o = str;
    }

    public void setgxTv_SdtSDAtencion_Level_DetailSdt_Totalarticulos(short s10) {
        this.f10892a = (byte) 0;
        this.f10893b = s10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDAtencion_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f10915x != null) {
            this.f10915x.e0(kVar, "Sdthistorialsf", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        if (this.f10916y != null) {
            this.f10916y.e0(kVar, "Sdtsugerenciabusqueda", d0.strcmp(str2, "http://tempuri.org/") != 0 ? "http://tempuri.org/" : "[*:nosend]http://tempuri.org/", z10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f10893b, 4, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalnombre", this.f10904m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion", this.f10914w);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion_GXI", this.f10905n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Importetotal", d0.trim(d0.strNoRound(this.f10898g, 18, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Titulo", this.f10906o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Descripcionmensaje", this.f10907p);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.f10908q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timercarrito", d0.trim(d0.str(this.f10896e, 6, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Etiquetasjson", this.f10909r);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Historialjson", this.f10910s);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f10911t);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Menuseccion", this.f10912u);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Aux_pgmname", this.f10913v);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pedidoid", d0.trim(d0.str(this.f10897f, 10, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f10899h);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f10900i);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDAtencion_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDAtencion_Level_DetailSdt");
        this.f10915x = null;
        this.f10916y = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDAtencion_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDAtencion_Level_DetailSdt");
        this.f10915x = null;
        this.f10916y = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.f10915x;
        if (pVar != null) {
            AddObjectProperty("Sdthistorialsf", pVar, false, false);
        }
        h2.p pVar2 = this.f10916y;
        if (pVar2 != null) {
            AddObjectProperty("Sdtsugerenciabusqueda", pVar2, false, false);
        }
        AddObjectProperty("Totalarticulos", Short.valueOf(this.f10893b), false, false);
        AddObjectProperty("Sucursalnombre", this.f10904m, false, false);
        AddObjectProperty("Flechaseleccion", this.f10914w, false, false);
        AddObjectProperty("Flechaseleccion_GXI", this.f10905n, false, false);
        AddObjectProperty("Importetotal", d0.ltrim(d0.strNoRound(this.f10898g, 18, 2)), false, false);
        AddObjectProperty("Titulo", this.f10906o, false, false);
        AddObjectProperty("Descripcionmensaje", this.f10907p, false, false);
        AddObjectProperty("Campobusqueda", this.f10908q, false, false);
        AddObjectProperty("Timercarrito", Integer.valueOf(this.f10896e), false, false);
        AddObjectProperty("Etiquetasjson", this.f10909r, false, false);
        AddObjectProperty("Historialjson", this.f10910s, false, false);
        AddObjectProperty("Formatoseleccionado", this.f10911t, false, false);
        AddObjectProperty("Menuseccion", this.f10912u, false, false);
        AddObjectProperty("Aux_pgmname", this.f10913v, false, false);
        AddObjectProperty("Pedidoid", Long.valueOf(this.f10897f), false, false);
        AddObjectProperty("Pgmname", this.f10899h, false, false);
        AddObjectProperty("Gxdynprop", this.f10900i, false, false);
    }
}
