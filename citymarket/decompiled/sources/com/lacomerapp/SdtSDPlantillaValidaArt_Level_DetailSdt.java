package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDPlantillaValidaArt_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: u, reason: collision with root package name */
    private static HashMap f11930u = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f11931a;

    /* renamed from: b, reason: collision with root package name */
    protected short f11932b;

    /* renamed from: c, reason: collision with root package name */
    protected short f11933c;

    /* renamed from: d, reason: collision with root package name */
    protected int f11934d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f11935e;

    /* renamed from: f, reason: collision with root package name */
    protected String f11936f;

    /* renamed from: g, reason: collision with root package name */
    protected String f11937g;

    /* renamed from: h, reason: collision with root package name */
    protected String f11938h;

    /* renamed from: i, reason: collision with root package name */
    protected String f11939i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f11940j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f11941k;

    /* renamed from: l, reason: collision with root package name */
    protected String f11942l;

    /* renamed from: m, reason: collision with root package name */
    protected String f11943m;

    /* renamed from: n, reason: collision with root package name */
    protected String f11944n;

    /* renamed from: o, reason: collision with root package name */
    protected String f11945o;

    /* renamed from: p, reason: collision with root package name */
    protected String f11946p;

    /* renamed from: q, reason: collision with root package name */
    protected String f11947q;

    /* renamed from: r, reason: collision with root package name */
    protected String f11948r;

    /* renamed from: s, reason: collision with root package name */
    protected String f11949s;

    /* renamed from: t, reason: collision with root package name */
    protected h2.p f11950t;

    public SdtSDPlantillaValidaArt_Level_DetailSdt() {
        this(new u0(SdtSDPlantillaValidaArt_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f11930u.get(str);
    }

    public String getgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Campobusqueda() {
        return this.f11945o;
    }

    @k0
    public String getgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Flechaseleccion() {
        return this.f11949s;
    }

    public String getgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Flechaseleccion_gxi() {
        return this.f11943m;
    }

    public String getgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Formatoseleccionado() {
        return this.f11948r;
    }

    public String getgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Gxdynprop() {
        return this.f11938h;
    }

    public BigDecimal getgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Importetotal() {
        return this.f11935e;
    }

    public String getgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Menuseccion() {
        return this.f11947q;
    }

    public String getgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Origen() {
        return this.f11946p;
    }

    public String getgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Pgmname() {
        return this.f11936f;
    }

    public h2.p getgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Sdtsugerenciabusqueda() {
        if (this.f11950t == null) {
            this.f11950t = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f11931a = (byte) 0;
        return this.f11950t;
    }

    public boolean getgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Sdtsugerenciabusqueda_IsNull() {
        return this.f11950t == null;
    }

    public String getgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Sucursalnombre() {
        return this.f11942l;
    }

    public String getgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Time() {
        return this.f11937g;
    }

    public String getgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Titulo() {
        return this.f11944n;
    }

    public int getgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Totalarticulos() {
        return this.f11934d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f11941k = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f11931a = (byte) 1;
        this.f11942l = "";
        this.f11949s = "";
        this.f11943m = "";
        this.f11935e = h2.k.f28513a;
        this.f11944n = "";
        this.f11945o = "";
        this.f11946p = "";
        this.f11947q = "";
        this.f11948r = "";
        this.f11936f = "";
        this.f11937g = "";
        this.f11938h = "";
        this.f11939i = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f11941k = false;
        this.f11939i = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f11933c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f11939i) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f11932b = (short) 0;
                this.f11940j = false;
                if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                    if (this.f11950t == null) {
                        this.f11950t = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f11950t.S(jVar, "Sdtsugerenciabusqueda");
                    }
                    this.f11940j = true;
                    if (t02 > 0) {
                        this.f11932b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f11934d = (int) getnumericvalue(jVar.m0());
                    this.f11940j = true;
                    if (t02 > 0) {
                        this.f11932b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalnombre")) {
                    this.f11942l = jVar.m0();
                    this.f11940j = true;
                    if (t02 > 0) {
                        this.f11932b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion")) {
                    this.f11949s = jVar.m0();
                    this.f11940j = true;
                    if (t02 > 0) {
                        this.f11932b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion_GXI")) {
                    this.f11943m = jVar.m0();
                    this.f11940j = true;
                    if (t02 > 0) {
                        this.f11932b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Importetotal")) {
                    this.f11935e = h2.k.f(jVar.m0());
                    this.f11940j = true;
                    if (t02 > 0) {
                        this.f11932b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.f11944n = jVar.m0();
                    this.f11940j = true;
                    if (t02 > 0) {
                        this.f11932b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.f11945o = jVar.m0();
                    this.f11940j = true;
                    if (t02 > 0) {
                        this.f11932b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Origen")) {
                    this.f11946p = jVar.m0();
                    this.f11940j = true;
                    if (t02 > 0) {
                        this.f11932b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Menuseccion")) {
                    this.f11947q = jVar.m0();
                    this.f11940j = true;
                    if (t02 > 0) {
                        this.f11932b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f11948r = jVar.m0();
                    this.f11940j = true;
                    if (t02 > 0) {
                        this.f11932b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f11936f = jVar.m0();
                    this.f11940j = true;
                    if (t02 > 0) {
                        this.f11932b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Time")) {
                    this.f11937g = jVar.m0();
                    this.f11940j = true;
                    if (t02 > 0) {
                        this.f11932b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f11938h = jVar.m0();
                    this.f11940j = true;
                    if (t02 > 0) {
                        this.f11932b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f11940j) {
                    this.f11932b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f11933c = (short) (this.f11933c + 1);
                if (this.f11932b == 0 || this.f11941k) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f11939i);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f11933c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.e f10 = b2.a.f5233a.f();
        if (this.f11950t != null) {
            for (int i10 = 0; i10 < this.f11950t.size(); i10++) {
                SdtSDTSugerenciaBusqueda sdtSDTSugerenciaBusqueda = (SdtSDTSugerenciaBusqueda) this.f11950t.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTSugerenciaBusqueda", dVar, f10);
                sdtSDTSugerenciaBusqueda.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtsugerenciabusqueda", f10);
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f11934d, 8, 0)));
        dVar.b("Sucursalnombre", d0.trim(this.f11942l));
        String str = this.f11949s;
        dVar.b("Flechaseleccion", (str == null || str.length() != 0) ? d0.trim(this.f11949s) : h2.r.b(this.f11943m));
        dVar.b("Importetotal", d0.trim(d0.str(this.f11935e, 12, 2)));
        dVar.b("Titulo", d0.trim(this.f11944n));
        dVar.b("Campobusqueda", d0.trim(this.f11945o));
        dVar.b("Origen", d0.trim(this.f11946p));
        dVar.b("Menuseccion", d0.trim(this.f11947q));
        dVar.b("Formatoseleccionado", d0.trim(this.f11948r));
        dVar.b("Pgmname", d0.trim(this.f11936f));
        dVar.b("Time", d0.trim(this.f11937g));
        dVar.b("Gxdynprop", d0.trim(this.f11938h));
    }

    public void setgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Campobusqueda(String str) {
        this.f11931a = (byte) 0;
        this.f11945o = str;
    }

    public void setgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Flechaseleccion(String str) {
        this.f11931a = (byte) 0;
        this.f11949s = str;
    }

    public void setgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Flechaseleccion_gxi(String str) {
        this.f11931a = (byte) 0;
        this.f11943m = str;
    }

    public void setgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f11931a = (byte) 0;
        this.f11948r = str;
    }

    public void setgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Gxdynprop(String str) {
        this.f11931a = (byte) 0;
        this.f11938h = str;
    }

    public void setgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Importetotal(BigDecimal bigDecimal) {
        this.f11931a = (byte) 0;
        this.f11935e = bigDecimal;
    }

    public void setgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Menuseccion(String str) {
        this.f11931a = (byte) 0;
        this.f11947q = str;
    }

    public void setgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Origen(String str) {
        this.f11931a = (byte) 0;
        this.f11946p = str;
    }

    public void setgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Pgmname(String str) {
        this.f11931a = (byte) 0;
        this.f11936f = str;
    }

    public void setgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Sdtsugerenciabusqueda(h2.p pVar) {
        this.f11931a = (byte) 0;
        this.f11950t = pVar;
    }

    public void setgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Sdtsugerenciabusqueda_SetNull() {
        this.f11950t = null;
    }

    public void setgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Sucursalnombre(String str) {
        this.f11931a = (byte) 0;
        this.f11942l = str;
    }

    public void setgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Time(String str) {
        this.f11931a = (byte) 0;
        this.f11937g = str;
    }

    public void setgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Titulo(String str) {
        this.f11931a = (byte) 0;
        this.f11944n = str;
    }

    public void setgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Totalarticulos(int i10) {
        this.f11931a = (byte) 0;
        this.f11934d = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDPlantillaValidaArt_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f11950t != null) {
            this.f11950t.e0(kVar, "Sdtsugerenciabusqueda", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f11934d, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalnombre", this.f11942l);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion", this.f11949s);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion_GXI", this.f11943m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Importetotal", d0.trim(d0.strNoRound(this.f11935e, 12, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Titulo", this.f11944n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.f11945o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Origen", this.f11946p);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Menuseccion", this.f11947q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f11948r);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f11936f);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Time", this.f11937g);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f11938h);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDPlantillaValidaArt_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDPlantillaValidaArt_Level_DetailSdt");
        this.f11950t = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDPlantillaValidaArt_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDPlantillaValidaArt_Level_DetailSdt");
        this.f11950t = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.f11950t;
        if (pVar != null) {
            AddObjectProperty("Sdtsugerenciabusqueda", pVar, false, false);
        }
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f11934d), false, false);
        AddObjectProperty("Sucursalnombre", this.f11942l, false, false);
        AddObjectProperty("Flechaseleccion", this.f11949s, false, false);
        AddObjectProperty("Flechaseleccion_GXI", this.f11943m, false, false);
        AddObjectProperty("Importetotal", this.f11935e, false, false);
        AddObjectProperty("Titulo", this.f11944n, false, false);
        AddObjectProperty("Campobusqueda", this.f11945o, false, false);
        AddObjectProperty("Origen", this.f11946p, false, false);
        AddObjectProperty("Menuseccion", this.f11947q, false, false);
        AddObjectProperty("Formatoseleccionado", this.f11948r, false, false);
        AddObjectProperty("Pgmname", this.f11936f, false, false);
        AddObjectProperty("Time", this.f11937g, false, false);
        AddObjectProperty("Gxdynprop", this.f11938h, false, false);
    }
}
