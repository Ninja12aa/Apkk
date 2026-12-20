package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDBoniTarjVirtual_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: v, reason: collision with root package name */
    private static HashMap f11012v = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f11013a;

    /* renamed from: b, reason: collision with root package name */
    protected short f11014b;

    /* renamed from: c, reason: collision with root package name */
    protected short f11015c;

    /* renamed from: d, reason: collision with root package name */
    protected int f11016d;

    /* renamed from: e, reason: collision with root package name */
    protected int f11017e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f11018f;

    /* renamed from: g, reason: collision with root package name */
    protected String f11019g;

    /* renamed from: h, reason: collision with root package name */
    protected String f11020h;

    /* renamed from: i, reason: collision with root package name */
    protected String f11021i;

    /* renamed from: j, reason: collision with root package name */
    protected String f11022j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f11023k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f11024l;

    /* renamed from: m, reason: collision with root package name */
    protected String f11025m;

    /* renamed from: n, reason: collision with root package name */
    protected String f11026n;

    /* renamed from: o, reason: collision with root package name */
    protected String f11027o;

    /* renamed from: p, reason: collision with root package name */
    protected String f11028p;

    /* renamed from: q, reason: collision with root package name */
    protected String f11029q;

    /* renamed from: r, reason: collision with root package name */
    protected String f11030r;

    /* renamed from: s, reason: collision with root package name */
    protected String f11031s;

    /* renamed from: t, reason: collision with root package name */
    protected String f11032t;

    /* renamed from: u, reason: collision with root package name */
    protected h2.p f11033u;

    public SdtSDBoniTarjVirtual_Level_DetailSdt() {
        this(new u0(SdtSDBoniTarjVirtual_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f11012v.get(str);
    }

    public String getgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Campobusqueda() {
        return this.f11029q;
    }

    @k0
    public String getgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Flechaseleccion() {
        return this.f11032t;
    }

    public String getgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Flechaseleccion_gxi() {
        return this.f11027o;
    }

    public String getgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Formatoseleccionado() {
        return this.f11031s;
    }

    public String getgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Gxdynprop() {
        return this.f11021i;
    }

    public String getgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Imghtml() {
        return this.f11025m;
    }

    public BigDecimal getgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Importetotal() {
        return this.f11018f;
    }

    public String getgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Menuseccion() {
        return this.f11030r;
    }

    public String getgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Pgmname() {
        return this.f11020h;
    }

    public h2.p getgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Sdtsugerenciabusqueda() {
        if (this.f11033u == null) {
            this.f11033u = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f11013a = (byte) 0;
        return this.f11033u;
    }

    public boolean getgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Sdtsugerenciabusqueda_IsNull() {
        return this.f11033u == null;
    }

    public String getgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Sucursalnombre() {
        return this.f11026n;
    }

    public String getgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Time() {
        return this.f11019g;
    }

    public int getgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Timercarrito() {
        return this.f11017e;
    }

    public String getgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Titulo() {
        return this.f11028p;
    }

    public int getgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Totalarticulos() {
        return this.f11016d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f11024l = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f11013a = (byte) 1;
        this.f11026n = "";
        this.f11032t = "";
        this.f11027o = "";
        this.f11018f = h2.k.f28513a;
        this.f11028p = "";
        this.f11025m = "";
        this.f11029q = "";
        this.f11030r = "";
        this.f11031s = "";
        this.f11019g = "";
        this.f11020h = "";
        this.f11021i = "";
        this.f11022j = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f11024l = false;
        this.f11022j = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f11015c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f11022j) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f11014b = (short) 0;
                this.f11023k = false;
                if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                    if (this.f11033u == null) {
                        this.f11033u = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f11033u.S(jVar, "Sdtsugerenciabusqueda");
                    }
                    this.f11023k = true;
                    if (t02 > 0) {
                        this.f11014b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f11016d = (int) getnumericvalue(jVar.m0());
                    this.f11023k = true;
                    if (t02 > 0) {
                        this.f11014b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalnombre")) {
                    this.f11026n = jVar.m0();
                    this.f11023k = true;
                    if (t02 > 0) {
                        this.f11014b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion")) {
                    this.f11032t = jVar.m0();
                    this.f11023k = true;
                    if (t02 > 0) {
                        this.f11014b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion_GXI")) {
                    this.f11027o = jVar.m0();
                    this.f11023k = true;
                    if (t02 > 0) {
                        this.f11014b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Importetotal")) {
                    this.f11018f = h2.k.f(jVar.m0());
                    this.f11023k = true;
                    if (t02 > 0) {
                        this.f11014b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.f11028p = jVar.m0();
                    this.f11023k = true;
                    if (t02 > 0) {
                        this.f11014b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imghtml")) {
                    this.f11025m = jVar.m0();
                    this.f11023k = true;
                    if (t02 > 0) {
                        this.f11014b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.f11029q = jVar.m0();
                    this.f11023k = true;
                    if (t02 > 0) {
                        this.f11014b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timercarrito")) {
                    this.f11017e = (int) getnumericvalue(jVar.m0());
                    this.f11023k = true;
                    if (t02 > 0) {
                        this.f11014b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Menuseccion")) {
                    this.f11030r = jVar.m0();
                    this.f11023k = true;
                    if (t02 > 0) {
                        this.f11014b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f11031s = jVar.m0();
                    this.f11023k = true;
                    if (t02 > 0) {
                        this.f11014b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Time")) {
                    this.f11019g = jVar.m0();
                    this.f11023k = true;
                    if (t02 > 0) {
                        this.f11014b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f11020h = jVar.m0();
                    this.f11023k = true;
                    if (t02 > 0) {
                        this.f11014b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f11021i = jVar.m0();
                    this.f11023k = true;
                    if (t02 > 0) {
                        this.f11014b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f11023k) {
                    this.f11014b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f11015c = (short) (this.f11015c + 1);
                if (this.f11014b == 0 || this.f11024l) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f11022j);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f11015c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.e f10 = b2.a.f5233a.f();
        if (this.f11033u != null) {
            for (int i10 = 0; i10 < this.f11033u.size(); i10++) {
                SdtSDTSugerenciaBusqueda sdtSDTSugerenciaBusqueda = (SdtSDTSugerenciaBusqueda) this.f11033u.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTSugerenciaBusqueda", dVar, f10);
                sdtSDTSugerenciaBusqueda.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtsugerenciabusqueda", f10);
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f11016d, 8, 0)));
        dVar.b("Sucursalnombre", d0.trim(this.f11026n));
        String str = this.f11032t;
        dVar.b("Flechaseleccion", (str == null || str.length() != 0) ? d0.trim(this.f11032t) : h2.r.b(this.f11027o));
        dVar.b("Importetotal", d0.trim(d0.str(this.f11018f, 18, 2)));
        dVar.b("Titulo", d0.trim(this.f11028p));
        dVar.b("Imghtml", d0.trim(this.f11025m));
        dVar.b("Campobusqueda", d0.trim(this.f11029q));
        dVar.b("Timercarrito", d0.trim(d0.str(this.f11017e, 6, 0)));
        dVar.b("Menuseccion", d0.trim(this.f11030r));
        dVar.b("Formatoseleccionado", d0.trim(this.f11031s));
        dVar.b("Time", d0.trim(this.f11019g));
        dVar.b("Pgmname", d0.trim(this.f11020h));
        dVar.b("Gxdynprop", d0.trim(this.f11021i));
    }

    public void setgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Campobusqueda(String str) {
        this.f11013a = (byte) 0;
        this.f11029q = str;
    }

    public void setgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Flechaseleccion(String str) {
        this.f11013a = (byte) 0;
        this.f11032t = str;
    }

    public void setgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Flechaseleccion_gxi(String str) {
        this.f11013a = (byte) 0;
        this.f11027o = str;
    }

    public void setgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f11013a = (byte) 0;
        this.f11031s = str;
    }

    public void setgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Gxdynprop(String str) {
        this.f11013a = (byte) 0;
        this.f11021i = str;
    }

    public void setgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Imghtml(String str) {
        this.f11013a = (byte) 0;
        this.f11025m = str;
    }

    public void setgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Importetotal(BigDecimal bigDecimal) {
        this.f11013a = (byte) 0;
        this.f11018f = bigDecimal;
    }

    public void setgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Menuseccion(String str) {
        this.f11013a = (byte) 0;
        this.f11030r = str;
    }

    public void setgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Pgmname(String str) {
        this.f11013a = (byte) 0;
        this.f11020h = str;
    }

    public void setgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Sdtsugerenciabusqueda(h2.p pVar) {
        this.f11013a = (byte) 0;
        this.f11033u = pVar;
    }

    public void setgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Sdtsugerenciabusqueda_SetNull() {
        this.f11033u = null;
    }

    public void setgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Sucursalnombre(String str) {
        this.f11013a = (byte) 0;
        this.f11026n = str;
    }

    public void setgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Time(String str) {
        this.f11013a = (byte) 0;
        this.f11019g = str;
    }

    public void setgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Timercarrito(int i10) {
        this.f11013a = (byte) 0;
        this.f11017e = i10;
    }

    public void setgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Titulo(String str) {
        this.f11013a = (byte) 0;
        this.f11028p = str;
    }

    public void setgxTv_SdtSDBoniTarjVirtual_Level_DetailSdt_Totalarticulos(int i10) {
        this.f11013a = (byte) 0;
        this.f11016d = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDBoniTarjVirtual_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f11033u != null) {
            this.f11033u.e0(kVar, "Sdtsugerenciabusqueda", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f11016d, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalnombre", this.f11026n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion", this.f11032t);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion_GXI", this.f11027o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Importetotal", d0.trim(d0.strNoRound(this.f11018f, 18, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Titulo", this.f11028p);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imghtml", this.f11025m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.f11029q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timercarrito", d0.trim(d0.str(this.f11017e, 6, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Menuseccion", this.f11030r);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f11031s);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Time", this.f11019g);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f11020h);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f11021i);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDBoniTarjVirtual_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDBoniTarjVirtual_Level_DetailSdt");
        this.f11033u = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDBoniTarjVirtual_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDBoniTarjVirtual_Level_DetailSdt");
        this.f11033u = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.f11033u;
        if (pVar != null) {
            AddObjectProperty("Sdtsugerenciabusqueda", pVar, false, false);
        }
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f11016d), false, false);
        AddObjectProperty("Sucursalnombre", this.f11026n, false, false);
        AddObjectProperty("Flechaseleccion", this.f11032t, false, false);
        AddObjectProperty("Flechaseleccion_GXI", this.f11027o, false, false);
        AddObjectProperty("Importetotal", d0.ltrim(d0.strNoRound(this.f11018f, 18, 2)), false, false);
        AddObjectProperty("Titulo", this.f11028p, false, false);
        AddObjectProperty("Imghtml", this.f11025m, false, false);
        AddObjectProperty("Campobusqueda", this.f11029q, false, false);
        AddObjectProperty("Timercarrito", Integer.valueOf(this.f11017e), false, false);
        AddObjectProperty("Menuseccion", this.f11030r, false, false);
        AddObjectProperty("Formatoseleccionado", this.f11031s, false, false);
        AddObjectProperty("Time", this.f11019g, false, false);
        AddObjectProperty("Pgmname", this.f11020h, false, false);
        AddObjectProperty("Gxdynprop", this.f11021i, false, false);
    }
}
