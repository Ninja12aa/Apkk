package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDContactanos_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: x, reason: collision with root package name */
    private static HashMap f11052x = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f11053a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f11054b;

    /* renamed from: c, reason: collision with root package name */
    protected short f11055c;

    /* renamed from: d, reason: collision with root package name */
    protected short f11056d;

    /* renamed from: e, reason: collision with root package name */
    protected int f11057e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f11058f;

    /* renamed from: g, reason: collision with root package name */
    protected String f11059g;

    /* renamed from: h, reason: collision with root package name */
    protected String f11060h;

    /* renamed from: i, reason: collision with root package name */
    protected String f11061i;

    /* renamed from: j, reason: collision with root package name */
    protected String f11062j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f11063k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f11064l;

    /* renamed from: m, reason: collision with root package name */
    protected String f11065m;

    /* renamed from: n, reason: collision with root package name */
    protected String f11066n;

    /* renamed from: o, reason: collision with root package name */
    protected String f11067o;

    /* renamed from: p, reason: collision with root package name */
    protected String f11068p;

    /* renamed from: q, reason: collision with root package name */
    protected String f11069q;

    /* renamed from: r, reason: collision with root package name */
    protected String f11070r;

    /* renamed from: s, reason: collision with root package name */
    protected String f11071s;

    /* renamed from: t, reason: collision with root package name */
    protected String f11072t;

    /* renamed from: u, reason: collision with root package name */
    protected String f11073u;

    /* renamed from: v, reason: collision with root package name */
    protected h2.p f11074v;

    /* renamed from: w, reason: collision with root package name */
    protected SdtSDTContacto f11075w;

    public SdtSDContactanos_Level_DetailSdt() {
        this(new u0(SdtSDContactanos_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f11052x.get(str);
    }

    @k0
    public String getgxTv_SdtSDContactanos_Level_DetailSdt_Alwayson() {
        return this.f11073u;
    }

    public String getgxTv_SdtSDContactanos_Level_DetailSdt_Alwayson_gxi() {
        return this.f11069q;
    }

    public String getgxTv_SdtSDContactanos_Level_DetailSdt_Campobusqueda() {
        return this.f11068p;
    }

    @k0
    public String getgxTv_SdtSDContactanos_Level_DetailSdt_Flechaseleccion() {
        return this.f11072t;
    }

    public String getgxTv_SdtSDContactanos_Level_DetailSdt_Flechaseleccion_gxi() {
        return this.f11066n;
    }

    public String getgxTv_SdtSDContactanos_Level_DetailSdt_Formatoseleccionado() {
        return this.f11071s;
    }

    public String getgxTv_SdtSDContactanos_Level_DetailSdt_Gxdynprop() {
        return this.f11061i;
    }

    public BigDecimal getgxTv_SdtSDContactanos_Level_DetailSdt_Importetotal() {
        return this.f11058f;
    }

    public String getgxTv_SdtSDContactanos_Level_DetailSdt_Menuseccion() {
        return this.f11070r;
    }

    public String getgxTv_SdtSDContactanos_Level_DetailSdt_Pgmname() {
        return this.f11059g;
    }

    public SdtSDTContacto getgxTv_SdtSDContactanos_Level_DetailSdt_Sdtcontacto() {
        if (this.f11075w == null) {
            this.f11075w = new SdtSDTContacto(this.remoteHandle, this.context);
        }
        this.f11053a = (byte) 0;
        return this.f11075w;
    }

    public boolean getgxTv_SdtSDContactanos_Level_DetailSdt_Sdtcontacto_IsNull() {
        return this.f11075w == null;
    }

    public h2.p getgxTv_SdtSDContactanos_Level_DetailSdt_Sdtsugerenciabusqueda() {
        if (this.f11074v == null) {
            this.f11074v = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f11053a = (byte) 0;
        return this.f11074v;
    }

    public boolean getgxTv_SdtSDContactanos_Level_DetailSdt_Sdtsugerenciabusqueda_IsNull() {
        return this.f11074v == null;
    }

    public byte getgxTv_SdtSDContactanos_Level_DetailSdt_Smartdevicetype() {
        return this.f11054b;
    }

    public String getgxTv_SdtSDContactanos_Level_DetailSdt_Sucursalnombre() {
        return this.f11065m;
    }

    public String getgxTv_SdtSDContactanos_Level_DetailSdt_Time() {
        return this.f11060h;
    }

    public String getgxTv_SdtSDContactanos_Level_DetailSdt_Titulo() {
        return this.f11067o;
    }

    public int getgxTv_SdtSDContactanos_Level_DetailSdt_Totalarticulos() {
        return this.f11057e;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f11064l = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f11053a = (byte) 1;
        this.f11065m = "";
        this.f11072t = "";
        this.f11066n = "";
        this.f11058f = h2.k.f28513a;
        this.f11067o = "";
        this.f11068p = "";
        this.f11073u = "";
        this.f11069q = "";
        this.f11070r = "";
        this.f11071s = "";
        this.f11059g = "";
        this.f11060h = "";
        this.f11061i = "";
        this.f11062j = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f11064l = false;
        this.f11062j = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f11056d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f11062j) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f11055c = (short) 0;
                this.f11063k = false;
                if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                    if (this.f11074v == null) {
                        this.f11074v = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f11074v.S(jVar, "Sdtsugerenciabusqueda");
                    }
                    this.f11063k = true;
                    if (t02 > 0) {
                        this.f11055c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f11057e = (int) getnumericvalue(jVar.m0());
                    this.f11063k = true;
                    if (t02 > 0) {
                        this.f11055c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalnombre")) {
                    this.f11065m = jVar.m0();
                    this.f11063k = true;
                    if (t02 > 0) {
                        this.f11055c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion")) {
                    this.f11072t = jVar.m0();
                    this.f11063k = true;
                    if (t02 > 0) {
                        this.f11055c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion_GXI")) {
                    this.f11066n = jVar.m0();
                    this.f11063k = true;
                    if (t02 > 0) {
                        this.f11055c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Importetotal")) {
                    this.f11058f = h2.k.f(jVar.m0());
                    this.f11063k = true;
                    if (t02 > 0) {
                        this.f11055c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.f11067o = jVar.m0();
                    this.f11063k = true;
                    if (t02 > 0) {
                        this.f11055c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.f11068p = jVar.m0();
                    this.f11063k = true;
                    if (t02 > 0) {
                        this.f11055c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Alwayson")) {
                    this.f11073u = jVar.m0();
                    this.f11063k = true;
                    if (t02 > 0) {
                        this.f11055c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Alwayson_GXI")) {
                    this.f11069q = jVar.m0();
                    this.f11063k = true;
                    if (t02 > 0) {
                        this.f11055c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Menuseccion")) {
                    this.f11070r = jVar.m0();
                    this.f11063k = true;
                    if (t02 > 0) {
                        this.f11055c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f11071s = jVar.m0();
                    this.f11063k = true;
                    if (t02 > 0) {
                        this.f11055c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f11059g = jVar.m0();
                    this.f11063k = true;
                    if (t02 > 0) {
                        this.f11055c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Time")) {
                    this.f11060h = jVar.m0();
                    this.f11063k = true;
                    if (t02 > 0) {
                        this.f11055c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sdtcontacto")) {
                    if (this.f11075w == null) {
                        this.f11075w = new SdtSDTContacto(this.remoteHandle, this.context);
                    }
                    short readxml = this.f11075w.readxml(jVar, "Sdtcontacto");
                    this.f11063k = true;
                    if (readxml > 0) {
                        this.f11055c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Smartdevicetype")) {
                    this.f11054b = (byte) getnumericvalue(jVar.m0());
                    this.f11063k = true;
                    if (t02 > 0) {
                        this.f11055c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f11061i = jVar.m0();
                    this.f11063k = true;
                    if (t02 > 0) {
                        this.f11055c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f11063k) {
                    this.f11055c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f11056d = (short) (this.f11056d + 1);
                if (this.f11055c == 0 || this.f11064l) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f11062j);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f11056d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.e f10 = b2.a.f5233a.f();
        if (this.f11074v != null) {
            for (int i10 = 0; i10 < this.f11074v.size(); i10++) {
                SdtSDTSugerenciaBusqueda sdtSDTSugerenciaBusqueda = (SdtSDTSugerenciaBusqueda) this.f11074v.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTSugerenciaBusqueda", dVar, f10);
                sdtSDTSugerenciaBusqueda.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtsugerenciabusqueda", f10);
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f11057e, 8, 0)));
        dVar.b("Sucursalnombre", d0.trim(this.f11065m));
        String str = this.f11072t;
        dVar.b("Flechaseleccion", (str == null || str.length() != 0) ? d0.trim(this.f11072t) : h2.r.b(this.f11066n));
        dVar.b("Importetotal", d0.trim(d0.str(this.f11058f, 12, 2)));
        dVar.b("Titulo", d0.trim(this.f11067o));
        dVar.b("Campobusqueda", d0.trim(this.f11068p));
        String str2 = this.f11073u;
        dVar.b("Alwayson", (str2 == null || str2.length() != 0) ? d0.trim(this.f11073u) : h2.r.b(this.f11069q));
        dVar.b("Menuseccion", d0.trim(this.f11070r));
        dVar.b("Formatoseleccionado", d0.trim(this.f11071s));
        dVar.b("Pgmname", d0.trim(this.f11059g));
        dVar.b("Time", d0.trim(this.f11060h));
        b2.d j10 = b2.a.f5233a.j("", "SDTContacto", dVar);
        SdtSDTContacto sdtSDTContacto = this.f11075w;
        if (sdtSDTContacto != null) {
            sdtSDTContacto.sdttoentity(j10);
        }
        dVar.b("Sdtcontacto", j10);
        dVar.b("Smartdevicetype", d0.trim(d0.str(this.f11054b, 1, 0)));
        dVar.b("Gxdynprop", d0.trim(this.f11061i));
    }

    public void setgxTv_SdtSDContactanos_Level_DetailSdt_Alwayson(String str) {
        this.f11053a = (byte) 0;
        this.f11073u = str;
    }

    public void setgxTv_SdtSDContactanos_Level_DetailSdt_Alwayson_gxi(String str) {
        this.f11053a = (byte) 0;
        this.f11069q = str;
    }

    public void setgxTv_SdtSDContactanos_Level_DetailSdt_Campobusqueda(String str) {
        this.f11053a = (byte) 0;
        this.f11068p = str;
    }

    public void setgxTv_SdtSDContactanos_Level_DetailSdt_Flechaseleccion(String str) {
        this.f11053a = (byte) 0;
        this.f11072t = str;
    }

    public void setgxTv_SdtSDContactanos_Level_DetailSdt_Flechaseleccion_gxi(String str) {
        this.f11053a = (byte) 0;
        this.f11066n = str;
    }

    public void setgxTv_SdtSDContactanos_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f11053a = (byte) 0;
        this.f11071s = str;
    }

    public void setgxTv_SdtSDContactanos_Level_DetailSdt_Gxdynprop(String str) {
        this.f11053a = (byte) 0;
        this.f11061i = str;
    }

    public void setgxTv_SdtSDContactanos_Level_DetailSdt_Importetotal(BigDecimal bigDecimal) {
        this.f11053a = (byte) 0;
        this.f11058f = bigDecimal;
    }

    public void setgxTv_SdtSDContactanos_Level_DetailSdt_Menuseccion(String str) {
        this.f11053a = (byte) 0;
        this.f11070r = str;
    }

    public void setgxTv_SdtSDContactanos_Level_DetailSdt_Pgmname(String str) {
        this.f11053a = (byte) 0;
        this.f11059g = str;
    }

    public void setgxTv_SdtSDContactanos_Level_DetailSdt_Sdtcontacto(SdtSDTContacto sdtSDTContacto) {
        this.f11053a = (byte) 0;
        this.f11075w = sdtSDTContacto;
    }

    public void setgxTv_SdtSDContactanos_Level_DetailSdt_Sdtcontacto_SetNull() {
        this.f11075w = null;
    }

    public void setgxTv_SdtSDContactanos_Level_DetailSdt_Sdtsugerenciabusqueda(h2.p pVar) {
        this.f11053a = (byte) 0;
        this.f11074v = pVar;
    }

    public void setgxTv_SdtSDContactanos_Level_DetailSdt_Sdtsugerenciabusqueda_SetNull() {
        this.f11074v = null;
    }

    public void setgxTv_SdtSDContactanos_Level_DetailSdt_Smartdevicetype(byte b10) {
        this.f11053a = (byte) 0;
        this.f11054b = b10;
    }

    public void setgxTv_SdtSDContactanos_Level_DetailSdt_Sucursalnombre(String str) {
        this.f11053a = (byte) 0;
        this.f11065m = str;
    }

    public void setgxTv_SdtSDContactanos_Level_DetailSdt_Time(String str) {
        this.f11053a = (byte) 0;
        this.f11060h = str;
    }

    public void setgxTv_SdtSDContactanos_Level_DetailSdt_Titulo(String str) {
        this.f11053a = (byte) 0;
        this.f11067o = str;
    }

    public void setgxTv_SdtSDContactanos_Level_DetailSdt_Totalarticulos(int i10) {
        this.f11053a = (byte) 0;
        this.f11057e = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDContactanos_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f11074v != null) {
            this.f11074v.e0(kVar, "Sdtsugerenciabusqueda", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f11057e, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalnombre", this.f11065m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion", this.f11072t);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion_GXI", this.f11066n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Importetotal", d0.trim(d0.strNoRound(this.f11058f, 12, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Titulo", this.f11067o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.f11068p);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Alwayson", this.f11073u);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Alwayson_GXI", this.f11069q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Menuseccion", this.f11070r);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f11071s);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f11059g);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Time", this.f11060h);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        if (this.f11075w != null) {
            this.f11075w.writexml(kVar, "Sdtcontacto", d0.strcmp(str2, "http://tempuri.org/") != 0 ? "http://tempuri.org/" : "[*:nosend]http://tempuri.org/");
        }
        kVar.s("Smartdevicetype", d0.trim(d0.str(this.f11054b, 1, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f11061i);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDContactanos_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDContactanos_Level_DetailSdt");
        this.f11074v = null;
        this.f11075w = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDContactanos_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDContactanos_Level_DetailSdt");
        this.f11074v = null;
        this.f11075w = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.f11074v;
        if (pVar != null) {
            AddObjectProperty("Sdtsugerenciabusqueda", pVar, false, false);
        }
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f11057e), false, false);
        AddObjectProperty("Sucursalnombre", this.f11065m, false, false);
        AddObjectProperty("Flechaseleccion", this.f11072t, false, false);
        AddObjectProperty("Flechaseleccion_GXI", this.f11066n, false, false);
        AddObjectProperty("Importetotal", this.f11058f, false, false);
        AddObjectProperty("Titulo", this.f11067o, false, false);
        AddObjectProperty("Campobusqueda", this.f11068p, false, false);
        AddObjectProperty("Alwayson", this.f11073u, false, false);
        AddObjectProperty("Alwayson_GXI", this.f11069q, false, false);
        AddObjectProperty("Menuseccion", this.f11070r, false, false);
        AddObjectProperty("Formatoseleccionado", this.f11071s, false, false);
        AddObjectProperty("Pgmname", this.f11059g, false, false);
        AddObjectProperty("Time", this.f11060h, false, false);
        SdtSDTContacto sdtSDTContacto = this.f11075w;
        if (sdtSDTContacto != null) {
            AddObjectProperty("Sdtcontacto", sdtSDTContacto, false, false);
        }
        AddObjectProperty("Smartdevicetype", Byte.valueOf(this.f11054b), false, false);
        AddObjectProperty("Gxdynprop", this.f11061i, false, false);
    }
}
