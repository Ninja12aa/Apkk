package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDEliminarCuenta_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: y, reason: collision with root package name */
    private static HashMap f11378y = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f11379a;

    /* renamed from: b, reason: collision with root package name */
    protected short f11380b;

    /* renamed from: c, reason: collision with root package name */
    protected short f11381c;

    /* renamed from: d, reason: collision with root package name */
    protected int f11382d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f11383e;

    /* renamed from: f, reason: collision with root package name */
    protected String f11384f;

    /* renamed from: g, reason: collision with root package name */
    protected String f11385g;

    /* renamed from: h, reason: collision with root package name */
    protected String f11386h;

    /* renamed from: i, reason: collision with root package name */
    protected String f11387i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f11388j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f11389k;

    /* renamed from: l, reason: collision with root package name */
    protected String f11390l;

    /* renamed from: m, reason: collision with root package name */
    protected String f11391m;

    /* renamed from: n, reason: collision with root package name */
    protected String f11392n;

    /* renamed from: o, reason: collision with root package name */
    protected String f11393o;

    /* renamed from: p, reason: collision with root package name */
    protected String f11394p;

    /* renamed from: q, reason: collision with root package name */
    protected String f11395q;

    /* renamed from: r, reason: collision with root package name */
    protected String f11396r;

    /* renamed from: s, reason: collision with root package name */
    protected String f11397s;

    /* renamed from: t, reason: collision with root package name */
    protected String f11398t;

    /* renamed from: u, reason: collision with root package name */
    protected String f11399u;

    /* renamed from: v, reason: collision with root package name */
    protected String f11400v;

    /* renamed from: w, reason: collision with root package name */
    protected String f11401w;

    /* renamed from: x, reason: collision with root package name */
    protected h2.p f11402x;

    public SdtSDEliminarCuenta_Level_DetailSdt() {
        this(new u0(SdtSDEliminarCuenta_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f11378y.get(str);
    }

    public String getgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Campobusqueda() {
        return this.f11394p;
    }

    public String getgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Descripcionmensaje() {
        return this.f11397s;
    }

    @k0
    public String getgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Flechaseleccion() {
        return this.f11400v;
    }

    public String getgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Flechaseleccion_gxi() {
        return this.f11392n;
    }

    public String getgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Formatoseleccionado() {
        return this.f11399u;
    }

    public String getgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Gxdynprop() {
        return this.f11386h;
    }

    public BigDecimal getgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Importetotal() {
        return this.f11383e;
    }

    @k0
    public String getgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Logo() {
        return this.f11401w;
    }

    public String getgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Logo_gxi() {
        return this.f11395q;
    }

    public String getgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Menuseccion() {
        return this.f11398t;
    }

    public String getgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Monederocodigo() {
        return this.f11396r;
    }

    public String getgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Motivobaja() {
        return this.f11390l;
    }

    public String getgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Pgmname() {
        return this.f11384f;
    }

    public h2.p getgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Sdtsugerenciabusqueda() {
        if (this.f11402x == null) {
            this.f11402x = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f11379a = (byte) 0;
        return this.f11402x;
    }

    public boolean getgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Sdtsugerenciabusqueda_IsNull() {
        return this.f11402x == null;
    }

    public String getgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Sucursalnombre() {
        return this.f11391m;
    }

    public String getgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Time() {
        return this.f11385g;
    }

    public String getgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Titulo() {
        return this.f11393o;
    }

    public int getgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Totalarticulos() {
        return this.f11382d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f11389k = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f11379a = (byte) 1;
        this.f11391m = "";
        this.f11400v = "";
        this.f11392n = "";
        this.f11383e = h2.k.f28513a;
        this.f11393o = "";
        this.f11390l = "";
        this.f11394p = "";
        this.f11401w = "";
        this.f11395q = "";
        this.f11396r = "";
        this.f11397s = "";
        this.f11398t = "";
        this.f11399u = "";
        this.f11384f = "";
        this.f11385g = "";
        this.f11386h = "";
        this.f11387i = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f11389k = false;
        this.f11387i = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f11381c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f11387i) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f11380b = (short) 0;
                this.f11388j = false;
                if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                    if (this.f11402x == null) {
                        this.f11402x = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f11402x.S(jVar, "Sdtsugerenciabusqueda");
                    }
                    this.f11388j = true;
                    if (t02 > 0) {
                        this.f11380b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f11382d = (int) getnumericvalue(jVar.m0());
                    this.f11388j = true;
                    if (t02 > 0) {
                        this.f11380b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalnombre")) {
                    this.f11391m = jVar.m0();
                    this.f11388j = true;
                    if (t02 > 0) {
                        this.f11380b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion")) {
                    this.f11400v = jVar.m0();
                    this.f11388j = true;
                    if (t02 > 0) {
                        this.f11380b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion_GXI")) {
                    this.f11392n = jVar.m0();
                    this.f11388j = true;
                    if (t02 > 0) {
                        this.f11380b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Importetotal")) {
                    this.f11383e = h2.k.f(jVar.m0());
                    this.f11388j = true;
                    if (t02 > 0) {
                        this.f11380b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.f11393o = jVar.m0();
                    this.f11388j = true;
                    if (t02 > 0) {
                        this.f11380b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Motivobaja")) {
                    this.f11390l = jVar.m0();
                    this.f11388j = true;
                    if (t02 > 0) {
                        this.f11380b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.f11394p = jVar.m0();
                    this.f11388j = true;
                    if (t02 > 0) {
                        this.f11380b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Logo")) {
                    this.f11401w = jVar.m0();
                    this.f11388j = true;
                    if (t02 > 0) {
                        this.f11380b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Logo_GXI")) {
                    this.f11395q = jVar.m0();
                    this.f11388j = true;
                    if (t02 > 0) {
                        this.f11380b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Monederocodigo")) {
                    this.f11396r = jVar.m0();
                    this.f11388j = true;
                    if (t02 > 0) {
                        this.f11380b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Descripcionmensaje")) {
                    this.f11397s = jVar.m0();
                    this.f11388j = true;
                    if (t02 > 0) {
                        this.f11380b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Menuseccion")) {
                    this.f11398t = jVar.m0();
                    this.f11388j = true;
                    if (t02 > 0) {
                        this.f11380b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f11399u = jVar.m0();
                    this.f11388j = true;
                    if (t02 > 0) {
                        this.f11380b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f11384f = jVar.m0();
                    this.f11388j = true;
                    if (t02 > 0) {
                        this.f11380b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Time")) {
                    this.f11385g = jVar.m0();
                    this.f11388j = true;
                    if (t02 > 0) {
                        this.f11380b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f11386h = jVar.m0();
                    this.f11388j = true;
                    if (t02 > 0) {
                        this.f11380b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f11388j) {
                    this.f11380b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f11381c = (short) (this.f11381c + 1);
                if (this.f11380b == 0 || this.f11389k) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f11387i);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f11381c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.e f10 = b2.a.f5233a.f();
        if (this.f11402x != null) {
            for (int i10 = 0; i10 < this.f11402x.size(); i10++) {
                SdtSDTSugerenciaBusqueda sdtSDTSugerenciaBusqueda = (SdtSDTSugerenciaBusqueda) this.f11402x.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTSugerenciaBusqueda", dVar, f10);
                sdtSDTSugerenciaBusqueda.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtsugerenciabusqueda", f10);
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f11382d, 8, 0)));
        dVar.b("Sucursalnombre", d0.trim(this.f11391m));
        String str = this.f11400v;
        dVar.b("Flechaseleccion", (str == null || str.length() != 0) ? d0.trim(this.f11400v) : h2.r.b(this.f11392n));
        dVar.b("Importetotal", d0.trim(d0.str(this.f11383e, 12, 2)));
        dVar.b("Titulo", d0.trim(this.f11393o));
        dVar.b("Motivobaja", d0.trim(this.f11390l));
        dVar.b("Campobusqueda", d0.trim(this.f11394p));
        String str2 = this.f11401w;
        dVar.b("Logo", (str2 == null || str2.length() != 0) ? d0.trim(this.f11401w) : h2.r.b(this.f11395q));
        dVar.b("Monederocodigo", d0.trim(this.f11396r));
        dVar.b("Descripcionmensaje", d0.trim(this.f11397s));
        dVar.b("Menuseccion", d0.trim(this.f11398t));
        dVar.b("Formatoseleccionado", d0.trim(this.f11399u));
        dVar.b("Pgmname", d0.trim(this.f11384f));
        dVar.b("Time", d0.trim(this.f11385g));
        dVar.b("Gxdynprop", d0.trim(this.f11386h));
    }

    public void setgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Campobusqueda(String str) {
        this.f11379a = (byte) 0;
        this.f11394p = str;
    }

    public void setgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Descripcionmensaje(String str) {
        this.f11379a = (byte) 0;
        this.f11397s = str;
    }

    public void setgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Flechaseleccion(String str) {
        this.f11379a = (byte) 0;
        this.f11400v = str;
    }

    public void setgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Flechaseleccion_gxi(String str) {
        this.f11379a = (byte) 0;
        this.f11392n = str;
    }

    public void setgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f11379a = (byte) 0;
        this.f11399u = str;
    }

    public void setgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Gxdynprop(String str) {
        this.f11379a = (byte) 0;
        this.f11386h = str;
    }

    public void setgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Importetotal(BigDecimal bigDecimal) {
        this.f11379a = (byte) 0;
        this.f11383e = bigDecimal;
    }

    public void setgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Logo(String str) {
        this.f11379a = (byte) 0;
        this.f11401w = str;
    }

    public void setgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Logo_gxi(String str) {
        this.f11379a = (byte) 0;
        this.f11395q = str;
    }

    public void setgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Menuseccion(String str) {
        this.f11379a = (byte) 0;
        this.f11398t = str;
    }

    public void setgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Monederocodigo(String str) {
        this.f11379a = (byte) 0;
        this.f11396r = str;
    }

    public void setgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Motivobaja(String str) {
        this.f11379a = (byte) 0;
        this.f11390l = str;
    }

    public void setgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Pgmname(String str) {
        this.f11379a = (byte) 0;
        this.f11384f = str;
    }

    public void setgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Sdtsugerenciabusqueda(h2.p pVar) {
        this.f11379a = (byte) 0;
        this.f11402x = pVar;
    }

    public void setgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Sdtsugerenciabusqueda_SetNull() {
        this.f11402x = null;
    }

    public void setgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Sucursalnombre(String str) {
        this.f11379a = (byte) 0;
        this.f11391m = str;
    }

    public void setgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Time(String str) {
        this.f11379a = (byte) 0;
        this.f11385g = str;
    }

    public void setgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Titulo(String str) {
        this.f11379a = (byte) 0;
        this.f11393o = str;
    }

    public void setgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Totalarticulos(int i10) {
        this.f11379a = (byte) 0;
        this.f11382d = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDEliminarCuenta_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f11402x != null) {
            this.f11402x.e0(kVar, "Sdtsugerenciabusqueda", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f11382d, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalnombre", this.f11391m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion", this.f11400v);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion_GXI", this.f11392n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Importetotal", d0.trim(d0.strNoRound(this.f11383e, 12, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Titulo", this.f11393o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Motivobaja", this.f11390l);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.f11394p);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Logo", this.f11401w);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Logo_GXI", this.f11395q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Monederocodigo", this.f11396r);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Descripcionmensaje", this.f11397s);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Menuseccion", this.f11398t);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f11399u);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f11384f);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Time", this.f11385g);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f11386h);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDEliminarCuenta_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDEliminarCuenta_Level_DetailSdt");
        this.f11402x = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDEliminarCuenta_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDEliminarCuenta_Level_DetailSdt");
        this.f11402x = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.f11402x;
        if (pVar != null) {
            AddObjectProperty("Sdtsugerenciabusqueda", pVar, false, false);
        }
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f11382d), false, false);
        AddObjectProperty("Sucursalnombre", this.f11391m, false, false);
        AddObjectProperty("Flechaseleccion", this.f11400v, false, false);
        AddObjectProperty("Flechaseleccion_GXI", this.f11392n, false, false);
        AddObjectProperty("Importetotal", this.f11383e, false, false);
        AddObjectProperty("Titulo", this.f11393o, false, false);
        AddObjectProperty("Motivobaja", this.f11390l, false, false);
        AddObjectProperty("Campobusqueda", this.f11394p, false, false);
        AddObjectProperty("Logo", this.f11401w, false, false);
        AddObjectProperty("Logo_GXI", this.f11395q, false, false);
        AddObjectProperty("Monederocodigo", this.f11396r, false, false);
        AddObjectProperty("Descripcionmensaje", this.f11397s, false, false);
        AddObjectProperty("Menuseccion", this.f11398t, false, false);
        AddObjectProperty("Formatoseleccionado", this.f11399u, false, false);
        AddObjectProperty("Pgmname", this.f11384f, false, false);
        AddObjectProperty("Time", this.f11385g, false, false);
        AddObjectProperty("Gxdynprop", this.f11386h, false, false);
    }
}
