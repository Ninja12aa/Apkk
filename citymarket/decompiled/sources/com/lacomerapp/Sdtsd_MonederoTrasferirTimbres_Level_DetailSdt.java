package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt extends com.genexus.xml.c {
    private static HashMap C = new HashMap();
    protected h2.p A;
    protected h2.p B;

    /* renamed from: a, reason: collision with root package name */
    protected byte f15590a;

    /* renamed from: b, reason: collision with root package name */
    protected short f15591b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15592c;

    /* renamed from: d, reason: collision with root package name */
    protected int f15593d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f15594e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f15595f;

    /* renamed from: g, reason: collision with root package name */
    protected String f15596g;

    /* renamed from: h, reason: collision with root package name */
    protected String f15597h;

    /* renamed from: i, reason: collision with root package name */
    protected String f15598i;

    /* renamed from: j, reason: collision with root package name */
    protected String f15599j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f15600k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f15601l;

    /* renamed from: m, reason: collision with root package name */
    protected String f15602m;

    /* renamed from: n, reason: collision with root package name */
    protected String f15603n;

    /* renamed from: o, reason: collision with root package name */
    protected String f15604o;

    /* renamed from: p, reason: collision with root package name */
    protected String f15605p;

    /* renamed from: q, reason: collision with root package name */
    protected String f15606q;

    /* renamed from: r, reason: collision with root package name */
    protected String f15607r;

    /* renamed from: s, reason: collision with root package name */
    protected String f15608s;

    /* renamed from: t, reason: collision with root package name */
    protected String f15609t;

    /* renamed from: u, reason: collision with root package name */
    protected String f15610u;

    /* renamed from: v, reason: collision with root package name */
    protected String f15611v;

    /* renamed from: w, reason: collision with root package name */
    protected String f15612w;

    /* renamed from: x, reason: collision with root package name */
    protected String f15613x;

    /* renamed from: y, reason: collision with root package name */
    protected String f15614y;

    /* renamed from: z, reason: collision with root package name */
    protected String f15615z;

    public Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt() {
        this(new u0(Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) C.get(str);
    }

    @k0
    public String getgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Alwayson() {
        return this.f15615z;
    }

    public String getgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Alwayson_gxi() {
        return this.f15610u;
    }

    public String getgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Campobusqueda() {
        return this.f15609t;
    }

    public BigDecimal getgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Cantidad() {
        return this.f15595f;
    }

    @k0
    public String getgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Flechaseleccion() {
        return this.f15613x;
    }

    public String getgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Flechaseleccion_gxi() {
        return this.f15603n;
    }

    public String getgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Formatoseleccionado() {
        return this.f15612w;
    }

    public String getgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Gxdynprop() {
        return this.f15598i;
    }

    @k0
    public String getgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Imagetimbres() {
        return this.f15614y;
    }

    public String getgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Imagetimbres_gxi() {
        return this.f15605p;
    }

    public BigDecimal getgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Importetotal() {
        return this.f15594e;
    }

    public String getgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Menuseccion() {
        return this.f15611v;
    }

    public String getgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Monederos() {
        return this.f15606q;
    }

    public String getgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Monederosdestino() {
        return this.f15607r;
    }

    public String getgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Pgmname() {
        return this.f15597h;
    }

    public h2.p getgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Sdtlistaseleccion() {
        if (this.B == null) {
            this.B = new h2.p(SdtsdtListaSeleccion_sdtListaSeleccionItem.class, "sdtListaSeleccionItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f15590a = (byte) 0;
        return this.B;
    }

    public boolean getgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Sdtlistaseleccion_IsNull() {
        return this.B == null;
    }

    public h2.p getgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Sdtsugerenciabusqueda() {
        if (this.A == null) {
            this.A = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f15590a = (byte) 0;
        return this.A;
    }

    public boolean getgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Sdtsugerenciabusqueda_IsNull() {
        return this.A == null;
    }

    public String getgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Simbolopesos() {
        return this.f15608s;
    }

    public String getgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Sucursalnombre() {
        return this.f15602m;
    }

    public String getgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Time() {
        return this.f15596g;
    }

    public String getgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Titulo() {
        return this.f15604o;
    }

    public int getgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Totalarticulos() {
        return this.f15593d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f15601l = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15590a = (byte) 1;
        this.f15602m = "";
        this.f15613x = "";
        this.f15603n = "";
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f15594e = bigDecimal;
        this.f15604o = "";
        this.f15614y = "";
        this.f15605p = "";
        this.f15606q = "";
        this.f15607r = "";
        this.f15608s = "";
        this.f15595f = bigDecimal;
        this.f15609t = "";
        this.f15615z = "";
        this.f15610u = "";
        this.f15611v = "";
        this.f15612w = "";
        this.f15596g = "";
        this.f15597h = "";
        this.f15598i = "";
        this.f15599j = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15601l = false;
        this.f15599j = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15592c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15599j) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15591b = (short) 0;
                this.f15600k = false;
                if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                    if (this.A == null) {
                        this.A = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.A.S(jVar, "Sdtsugerenciabusqueda");
                    }
                    this.f15600k = true;
                    if (t02 > 0) {
                        this.f15591b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Sdtlistaseleccion")) {
                    if (this.B == null) {
                        this.B = new h2.p(SdtsdtListaSeleccion_sdtListaSeleccionItem.class, "sdtListaSeleccionItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.B.S(jVar, "Sdtlistaseleccion");
                    }
                    this.f15600k = true;
                    if (t02 > 0) {
                        this.f15591b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtlistaseleccion")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f15593d = (int) getnumericvalue(jVar.m0());
                    this.f15600k = true;
                    if (t02 > 0) {
                        this.f15591b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalnombre")) {
                    this.f15602m = jVar.m0();
                    this.f15600k = true;
                    if (t02 > 0) {
                        this.f15591b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion")) {
                    this.f15613x = jVar.m0();
                    this.f15600k = true;
                    if (t02 > 0) {
                        this.f15591b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion_GXI")) {
                    this.f15603n = jVar.m0();
                    this.f15600k = true;
                    if (t02 > 0) {
                        this.f15591b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Importetotal")) {
                    this.f15594e = h2.k.f(jVar.m0());
                    this.f15600k = true;
                    if (t02 > 0) {
                        this.f15591b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.f15604o = jVar.m0();
                    this.f15600k = true;
                    if (t02 > 0) {
                        this.f15591b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagetimbres")) {
                    this.f15614y = jVar.m0();
                    this.f15600k = true;
                    if (t02 > 0) {
                        this.f15591b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagetimbres_GXI")) {
                    this.f15605p = jVar.m0();
                    this.f15600k = true;
                    if (t02 > 0) {
                        this.f15591b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Monederos")) {
                    this.f15606q = jVar.m0();
                    this.f15600k = true;
                    if (t02 > 0) {
                        this.f15591b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Monederosdestino")) {
                    this.f15607r = jVar.m0();
                    this.f15600k = true;
                    if (t02 > 0) {
                        this.f15591b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Simbolopesos")) {
                    this.f15608s = jVar.m0();
                    this.f15600k = true;
                    if (t02 > 0) {
                        this.f15591b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Cantidad")) {
                    this.f15595f = h2.k.f(jVar.m0());
                    this.f15600k = true;
                    if (t02 > 0) {
                        this.f15591b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.f15609t = jVar.m0();
                    this.f15600k = true;
                    if (t02 > 0) {
                        this.f15591b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Alwayson")) {
                    this.f15615z = jVar.m0();
                    this.f15600k = true;
                    if (t02 > 0) {
                        this.f15591b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Alwayson_GXI")) {
                    this.f15610u = jVar.m0();
                    this.f15600k = true;
                    if (t02 > 0) {
                        this.f15591b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Menuseccion")) {
                    this.f15611v = jVar.m0();
                    this.f15600k = true;
                    if (t02 > 0) {
                        this.f15591b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f15612w = jVar.m0();
                    this.f15600k = true;
                    if (t02 > 0) {
                        this.f15591b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Time")) {
                    this.f15596g = jVar.m0();
                    this.f15600k = true;
                    if (t02 > 0) {
                        this.f15591b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f15597h = jVar.m0();
                    this.f15600k = true;
                    if (t02 > 0) {
                        this.f15591b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f15598i = jVar.m0();
                    this.f15600k = true;
                    if (t02 > 0) {
                        this.f15591b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15600k) {
                    this.f15591b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15592c = (short) (this.f15592c + 1);
                if (this.f15591b == 0 || this.f15601l) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15599j);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15592c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.e f10 = b2.a.f5233a.f();
        if (this.A != null) {
            for (int i10 = 0; i10 < this.A.size(); i10++) {
                SdtSDTSugerenciaBusqueda sdtSDTSugerenciaBusqueda = (SdtSDTSugerenciaBusqueda) this.A.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTSugerenciaBusqueda", dVar, f10);
                sdtSDTSugerenciaBusqueda.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtsugerenciabusqueda", f10);
        b2.e f11 = b2.a.f5233a.f();
        if (this.B != null) {
            for (int i11 = 0; i11 < this.B.size(); i11++) {
                SdtsdtListaSeleccion_sdtListaSeleccionItem sdtsdtListaSeleccion_sdtListaSeleccionItem = (SdtsdtListaSeleccion_sdtListaSeleccionItem) this.B.elementAt(i11);
                b2.d b11 = b2.a.f5233a.b("", "sdtListaSeleccion.sdtListaSeleccionItem", dVar, f11);
                sdtsdtListaSeleccion_sdtListaSeleccionItem.sdttoentity(b11);
                f11.l(b11);
            }
        }
        dVar.b("Sdtlistaseleccion", f11);
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f15593d, 8, 0)));
        dVar.b("Sucursalnombre", d0.trim(this.f15602m));
        String str = this.f15613x;
        dVar.b("Flechaseleccion", (str == null || str.length() != 0) ? d0.trim(this.f15613x) : h2.r.b(this.f15603n));
        dVar.b("Importetotal", d0.trim(d0.str(this.f15594e, 12, 2)));
        dVar.b("Titulo", d0.trim(this.f15604o));
        String str2 = this.f15614y;
        dVar.b("Imagetimbres", (str2 == null || str2.length() != 0) ? d0.trim(this.f15614y) : h2.r.b(this.f15605p));
        dVar.b("Monederos", d0.trim(this.f15606q));
        dVar.b("Monederosdestino", d0.trim(this.f15607r));
        dVar.b("Simbolopesos", d0.trim(this.f15608s));
        dVar.b("Cantidad", d0.trim(d0.str(this.f15595f, 10, 2)));
        dVar.b("Campobusqueda", d0.trim(this.f15609t));
        String str3 = this.f15615z;
        dVar.b("Alwayson", (str3 == null || str3.length() != 0) ? d0.trim(this.f15615z) : h2.r.b(this.f15610u));
        dVar.b("Menuseccion", d0.trim(this.f15611v));
        dVar.b("Formatoseleccionado", d0.trim(this.f15612w));
        dVar.b("Time", d0.trim(this.f15596g));
        dVar.b("Pgmname", d0.trim(this.f15597h));
        dVar.b("Gxdynprop", d0.trim(this.f15598i));
    }

    public void setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Alwayson(String str) {
        this.f15590a = (byte) 0;
        this.f15615z = str;
    }

    public void setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Alwayson_gxi(String str) {
        this.f15590a = (byte) 0;
        this.f15610u = str;
    }

    public void setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Campobusqueda(String str) {
        this.f15590a = (byte) 0;
        this.f15609t = str;
    }

    public void setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Cantidad(BigDecimal bigDecimal) {
        this.f15590a = (byte) 0;
        this.f15595f = bigDecimal;
    }

    public void setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Flechaseleccion(String str) {
        this.f15590a = (byte) 0;
        this.f15613x = str;
    }

    public void setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Flechaseleccion_gxi(String str) {
        this.f15590a = (byte) 0;
        this.f15603n = str;
    }

    public void setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f15590a = (byte) 0;
        this.f15612w = str;
    }

    public void setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Gxdynprop(String str) {
        this.f15590a = (byte) 0;
        this.f15598i = str;
    }

    public void setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Imagetimbres(String str) {
        this.f15590a = (byte) 0;
        this.f15614y = str;
    }

    public void setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Imagetimbres_gxi(String str) {
        this.f15590a = (byte) 0;
        this.f15605p = str;
    }

    public void setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Importetotal(BigDecimal bigDecimal) {
        this.f15590a = (byte) 0;
        this.f15594e = bigDecimal;
    }

    public void setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Menuseccion(String str) {
        this.f15590a = (byte) 0;
        this.f15611v = str;
    }

    public void setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Monederos(String str) {
        this.f15590a = (byte) 0;
        this.f15606q = str;
    }

    public void setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Monederosdestino(String str) {
        this.f15590a = (byte) 0;
        this.f15607r = str;
    }

    public void setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Pgmname(String str) {
        this.f15590a = (byte) 0;
        this.f15597h = str;
    }

    public void setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Sdtlistaseleccion(h2.p pVar) {
        this.f15590a = (byte) 0;
        this.B = pVar;
    }

    public void setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Sdtlistaseleccion_SetNull() {
        this.B = null;
    }

    public void setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Sdtsugerenciabusqueda(h2.p pVar) {
        this.f15590a = (byte) 0;
        this.A = pVar;
    }

    public void setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Sdtsugerenciabusqueda_SetNull() {
        this.A = null;
    }

    public void setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Simbolopesos(String str) {
        this.f15590a = (byte) 0;
        this.f15608s = str;
    }

    public void setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Sucursalnombre(String str) {
        this.f15590a = (byte) 0;
        this.f15602m = str;
    }

    public void setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Time(String str) {
        this.f15590a = (byte) 0;
        this.f15596g = str;
    }

    public void setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Titulo(String str) {
        this.f15590a = (byte) 0;
        this.f15604o = str;
    }

    public void setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Totalarticulos(int i10) {
        this.f15590a = (byte) 0;
        this.f15593d = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sd_MonederoTrasferirTimbres_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.A != null) {
            this.A.e0(kVar, "Sdtsugerenciabusqueda", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        if (this.B != null) {
            this.B.e0(kVar, "Sdtlistaseleccion", d0.strcmp(str2, "http://tempuri.org/") != 0 ? "http://tempuri.org/" : "[*:nosend]http://tempuri.org/", z10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f15593d, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalnombre", this.f15602m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion", this.f15613x);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion_GXI", this.f15603n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Importetotal", d0.trim(d0.strNoRound(this.f15594e, 12, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Titulo", this.f15604o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imagetimbres", this.f15614y);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imagetimbres_GXI", this.f15605p);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Monederos", this.f15606q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Monederosdestino", this.f15607r);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Simbolopesos", this.f15608s);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Cantidad", d0.trim(d0.strNoRound(this.f15595f, 10, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.f15609t);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Alwayson", this.f15615z);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Alwayson_GXI", this.f15610u);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Menuseccion", this.f15611v);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f15612w);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Time", this.f15596g);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f15597h);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f15598i);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt");
        this.A = null;
        this.B = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt");
        this.A = null;
        this.B = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.A;
        if (pVar != null) {
            AddObjectProperty("Sdtsugerenciabusqueda", pVar, false, false);
        }
        h2.p pVar2 = this.B;
        if (pVar2 != null) {
            AddObjectProperty("Sdtlistaseleccion", pVar2, false, false);
        }
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f15593d), false, false);
        AddObjectProperty("Sucursalnombre", this.f15602m, false, false);
        AddObjectProperty("Flechaseleccion", this.f15613x, false, false);
        AddObjectProperty("Flechaseleccion_GXI", this.f15603n, false, false);
        AddObjectProperty("Importetotal", this.f15594e, false, false);
        AddObjectProperty("Titulo", this.f15604o, false, false);
        AddObjectProperty("Imagetimbres", this.f15614y, false, false);
        AddObjectProperty("Imagetimbres_GXI", this.f15605p, false, false);
        AddObjectProperty("Monederos", this.f15606q, false, false);
        AddObjectProperty("Monederosdestino", this.f15607r, false, false);
        AddObjectProperty("Simbolopesos", this.f15608s, false, false);
        AddObjectProperty("Cantidad", this.f15595f, false, false);
        AddObjectProperty("Campobusqueda", this.f15609t, false, false);
        AddObjectProperty("Alwayson", this.f15615z, false, false);
        AddObjectProperty("Alwayson_GXI", this.f15610u, false, false);
        AddObjectProperty("Menuseccion", this.f15611v, false, false);
        AddObjectProperty("Formatoseleccionado", this.f15612w, false, false);
        AddObjectProperty("Time", this.f15596g, false, false);
        AddObjectProperty("Pgmname", this.f15597h, false, false);
        AddObjectProperty("Gxdynprop", this.f15598i, false, false);
    }
}
