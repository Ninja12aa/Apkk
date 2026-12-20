package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDAnadirTarjetaFormaPago_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: u, reason: collision with root package name */
    private static HashMap f10799u = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10800a;

    /* renamed from: b, reason: collision with root package name */
    protected short f10801b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10802c;

    /* renamed from: d, reason: collision with root package name */
    protected int f10803d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f10804e;

    /* renamed from: f, reason: collision with root package name */
    protected String f10805f;

    /* renamed from: g, reason: collision with root package name */
    protected String f10806g;

    /* renamed from: h, reason: collision with root package name */
    protected String f10807h;

    /* renamed from: i, reason: collision with root package name */
    protected String f10808i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f10809j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f10810k;

    /* renamed from: l, reason: collision with root package name */
    protected String f10811l;

    /* renamed from: m, reason: collision with root package name */
    protected String f10812m;

    /* renamed from: n, reason: collision with root package name */
    protected String f10813n;

    /* renamed from: o, reason: collision with root package name */
    protected String f10814o;

    /* renamed from: p, reason: collision with root package name */
    protected String f10815p;

    /* renamed from: q, reason: collision with root package name */
    protected String f10816q;

    /* renamed from: r, reason: collision with root package name */
    protected String f10817r;

    /* renamed from: s, reason: collision with root package name */
    protected String f10818s;

    /* renamed from: t, reason: collision with root package name */
    protected h2.p f10819t;

    public SdtSDAnadirTarjetaFormaPago_Level_DetailSdt() {
        this(new u0(SdtSDAnadirTarjetaFormaPago_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10799u.get(str);
    }

    public String getgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Auxpagina() {
        return this.f10817r;
    }

    public String getgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Campobusqueda() {
        return this.f10815p;
    }

    @k0
    public String getgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Flechaseleccion() {
        return this.f10818s;
    }

    public String getgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Flechaseleccion_gxi() {
        return this.f10812m;
    }

    public String getgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Formatoseleccionado() {
        return this.f10816q;
    }

    public String getgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Gxdynprop() {
        return this.f10807h;
    }

    public BigDecimal getgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Importetotal() {
        return this.f10804e;
    }

    public String getgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Pagina() {
        return this.f10814o;
    }

    public String getgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Pgmname() {
        return this.f10806g;
    }

    public h2.p getgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Sdtsugerenciabusqueda() {
        if (this.f10819t == null) {
            this.f10819t = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f10800a = (byte) 0;
        return this.f10819t;
    }

    public boolean getgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Sdtsugerenciabusqueda_IsNull() {
        return this.f10819t == null;
    }

    public String getgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Sucursalnombre() {
        return this.f10811l;
    }

    public String getgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Time() {
        return this.f10805f;
    }

    public String getgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Titulo() {
        return this.f10813n;
    }

    public int getgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Totalarticulos() {
        return this.f10803d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f10810k = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10800a = (byte) 1;
        this.f10811l = "";
        this.f10818s = "";
        this.f10812m = "";
        this.f10804e = h2.k.f28513a;
        this.f10813n = "";
        this.f10814o = "";
        this.f10815p = "";
        this.f10816q = "";
        this.f10817r = "";
        this.f10805f = "";
        this.f10806g = "";
        this.f10807h = "";
        this.f10808i = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10810k = false;
        this.f10808i = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10802c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10808i) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10801b = (short) 0;
                this.f10809j = false;
                if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                    if (this.f10819t == null) {
                        this.f10819t = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f10819t.S(jVar, "Sdtsugerenciabusqueda");
                    }
                    this.f10809j = true;
                    if (t02 > 0) {
                        this.f10801b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f10803d = (int) getnumericvalue(jVar.m0());
                    this.f10809j = true;
                    if (t02 > 0) {
                        this.f10801b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalnombre")) {
                    this.f10811l = jVar.m0();
                    this.f10809j = true;
                    if (t02 > 0) {
                        this.f10801b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion")) {
                    this.f10818s = jVar.m0();
                    this.f10809j = true;
                    if (t02 > 0) {
                        this.f10801b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion_GXI")) {
                    this.f10812m = jVar.m0();
                    this.f10809j = true;
                    if (t02 > 0) {
                        this.f10801b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Importetotal")) {
                    this.f10804e = h2.k.f(jVar.m0());
                    this.f10809j = true;
                    if (t02 > 0) {
                        this.f10801b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.f10813n = jVar.m0();
                    this.f10809j = true;
                    if (t02 > 0) {
                        this.f10801b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pagina")) {
                    this.f10814o = jVar.m0();
                    this.f10809j = true;
                    if (t02 > 0) {
                        this.f10801b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.f10815p = jVar.m0();
                    this.f10809j = true;
                    if (t02 > 0) {
                        this.f10801b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f10816q = jVar.m0();
                    this.f10809j = true;
                    if (t02 > 0) {
                        this.f10801b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Auxpagina")) {
                    this.f10817r = jVar.m0();
                    this.f10809j = true;
                    if (t02 > 0) {
                        this.f10801b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Time")) {
                    this.f10805f = jVar.m0();
                    this.f10809j = true;
                    if (t02 > 0) {
                        this.f10801b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f10806g = jVar.m0();
                    this.f10809j = true;
                    if (t02 > 0) {
                        this.f10801b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f10807h = jVar.m0();
                    this.f10809j = true;
                    if (t02 > 0) {
                        this.f10801b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10809j) {
                    this.f10801b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10802c = (short) (this.f10802c + 1);
                if (this.f10801b == 0 || this.f10810k) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10808i);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10802c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.e f10 = b2.a.f5233a.f();
        if (this.f10819t != null) {
            for (int i10 = 0; i10 < this.f10819t.size(); i10++) {
                SdtSDTSugerenciaBusqueda sdtSDTSugerenciaBusqueda = (SdtSDTSugerenciaBusqueda) this.f10819t.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTSugerenciaBusqueda", dVar, f10);
                sdtSDTSugerenciaBusqueda.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtsugerenciabusqueda", f10);
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f10803d, 8, 0)));
        dVar.b("Sucursalnombre", d0.trim(this.f10811l));
        String str = this.f10818s;
        dVar.b("Flechaseleccion", (str == null || str.length() != 0) ? d0.trim(this.f10818s) : h2.r.b(this.f10812m));
        dVar.b("Importetotal", d0.trim(d0.str(this.f10804e, 12, 2)));
        dVar.b("Titulo", d0.trim(this.f10813n));
        dVar.b("Pagina", d0.trim(this.f10814o));
        dVar.b("Campobusqueda", d0.trim(this.f10815p));
        dVar.b("Formatoseleccionado", d0.trim(this.f10816q));
        dVar.b("Auxpagina", d0.trim(this.f10817r));
        dVar.b("Time", d0.trim(this.f10805f));
        dVar.b("Pgmname", d0.trim(this.f10806g));
        dVar.b("Gxdynprop", d0.trim(this.f10807h));
    }

    public void setgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Auxpagina(String str) {
        this.f10800a = (byte) 0;
        this.f10817r = str;
    }

    public void setgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Campobusqueda(String str) {
        this.f10800a = (byte) 0;
        this.f10815p = str;
    }

    public void setgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Flechaseleccion(String str) {
        this.f10800a = (byte) 0;
        this.f10818s = str;
    }

    public void setgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Flechaseleccion_gxi(String str) {
        this.f10800a = (byte) 0;
        this.f10812m = str;
    }

    public void setgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f10800a = (byte) 0;
        this.f10816q = str;
    }

    public void setgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Gxdynprop(String str) {
        this.f10800a = (byte) 0;
        this.f10807h = str;
    }

    public void setgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Importetotal(BigDecimal bigDecimal) {
        this.f10800a = (byte) 0;
        this.f10804e = bigDecimal;
    }

    public void setgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Pagina(String str) {
        this.f10800a = (byte) 0;
        this.f10814o = str;
    }

    public void setgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Pgmname(String str) {
        this.f10800a = (byte) 0;
        this.f10806g = str;
    }

    public void setgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Sdtsugerenciabusqueda(h2.p pVar) {
        this.f10800a = (byte) 0;
        this.f10819t = pVar;
    }

    public void setgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Sdtsugerenciabusqueda_SetNull() {
        this.f10819t = null;
    }

    public void setgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Sucursalnombre(String str) {
        this.f10800a = (byte) 0;
        this.f10811l = str;
    }

    public void setgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Time(String str) {
        this.f10800a = (byte) 0;
        this.f10805f = str;
    }

    public void setgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Titulo(String str) {
        this.f10800a = (byte) 0;
        this.f10813n = str;
    }

    public void setgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Totalarticulos(int i10) {
        this.f10800a = (byte) 0;
        this.f10803d = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDAnadirTarjetaFormaPago_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f10819t != null) {
            this.f10819t.e0(kVar, "Sdtsugerenciabusqueda", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f10803d, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalnombre", this.f10811l);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion", this.f10818s);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion_GXI", this.f10812m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Importetotal", d0.trim(d0.strNoRound(this.f10804e, 12, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Titulo", this.f10813n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pagina", this.f10814o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.f10815p);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f10816q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Auxpagina", this.f10817r);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Time", this.f10805f);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f10806g);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f10807h);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDAnadirTarjetaFormaPago_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDAnadirTarjetaFormaPago_Level_DetailSdt");
        this.f10819t = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDAnadirTarjetaFormaPago_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDAnadirTarjetaFormaPago_Level_DetailSdt");
        this.f10819t = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.f10819t;
        if (pVar != null) {
            AddObjectProperty("Sdtsugerenciabusqueda", pVar, false, false);
        }
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f10803d), false, false);
        AddObjectProperty("Sucursalnombre", this.f10811l, false, false);
        AddObjectProperty("Flechaseleccion", this.f10818s, false, false);
        AddObjectProperty("Flechaseleccion_GXI", this.f10812m, false, false);
        AddObjectProperty("Importetotal", this.f10804e, false, false);
        AddObjectProperty("Titulo", this.f10813n, false, false);
        AddObjectProperty("Pagina", this.f10814o, false, false);
        AddObjectProperty("Campobusqueda", this.f10815p, false, false);
        AddObjectProperty("Formatoseleccionado", this.f10816q, false, false);
        AddObjectProperty("Auxpagina", this.f10817r, false, false);
        AddObjectProperty("Time", this.f10805f, false, false);
        AddObjectProperty("Pgmname", this.f10806g, false, false);
        AddObjectProperty("Gxdynprop", this.f10807h, false, false);
    }
}
