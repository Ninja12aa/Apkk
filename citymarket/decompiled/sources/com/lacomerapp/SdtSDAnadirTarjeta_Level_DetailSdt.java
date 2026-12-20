package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDAnadirTarjeta_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: v, reason: collision with root package name */
    private static HashMap f10836v = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10837a;

    /* renamed from: b, reason: collision with root package name */
    protected short f10838b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10839c;

    /* renamed from: d, reason: collision with root package name */
    protected int f10840d;

    /* renamed from: e, reason: collision with root package name */
    protected int f10841e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f10842f;

    /* renamed from: g, reason: collision with root package name */
    protected String f10843g;

    /* renamed from: h, reason: collision with root package name */
    protected String f10844h;

    /* renamed from: i, reason: collision with root package name */
    protected String f10845i;

    /* renamed from: j, reason: collision with root package name */
    protected String f10846j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f10847k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f10848l;

    /* renamed from: m, reason: collision with root package name */
    protected String f10849m;

    /* renamed from: n, reason: collision with root package name */
    protected String f10850n;

    /* renamed from: o, reason: collision with root package name */
    protected String f10851o;

    /* renamed from: p, reason: collision with root package name */
    protected String f10852p;

    /* renamed from: q, reason: collision with root package name */
    protected String f10853q;

    /* renamed from: r, reason: collision with root package name */
    protected String f10854r;

    /* renamed from: s, reason: collision with root package name */
    protected String f10855s;

    /* renamed from: t, reason: collision with root package name */
    protected String f10856t;

    /* renamed from: u, reason: collision with root package name */
    protected h2.p f10857u;

    public SdtSDAnadirTarjeta_Level_DetailSdt() {
        this(new u0(SdtSDAnadirTarjeta_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10836v.get(str);
    }

    public String getgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Auxpagina() {
        return this.f10855s;
    }

    public String getgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Campobusqueda() {
        return this.f10853q;
    }

    @k0
    public String getgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Flechaseleccion() {
        return this.f10856t;
    }

    public String getgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Flechaseleccion_gxi() {
        return this.f10850n;
    }

    public String getgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Formatoseleccionado() {
        return this.f10854r;
    }

    public String getgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Gxdynprop() {
        return this.f10845i;
    }

    public BigDecimal getgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Importetotal() {
        return this.f10842f;
    }

    public String getgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Pagina() {
        return this.f10852p;
    }

    public String getgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Pgmname() {
        return this.f10844h;
    }

    public h2.p getgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Sdtsugerenciabusqueda() {
        if (this.f10857u == null) {
            this.f10857u = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f10837a = (byte) 0;
        return this.f10857u;
    }

    public boolean getgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Sdtsugerenciabusqueda_IsNull() {
        return this.f10857u == null;
    }

    public String getgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Sucursalnombre() {
        return this.f10849m;
    }

    public String getgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Time() {
        return this.f10843g;
    }

    public int getgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Timercarrito() {
        return this.f10841e;
    }

    public String getgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Titulo() {
        return this.f10851o;
    }

    public int getgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Totalarticulos() {
        return this.f10840d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f10848l = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10837a = (byte) 1;
        this.f10849m = "";
        this.f10856t = "";
        this.f10850n = "";
        this.f10842f = h2.k.f28513a;
        this.f10851o = "";
        this.f10852p = "";
        this.f10853q = "";
        this.f10854r = "";
        this.f10855s = "";
        this.f10843g = "";
        this.f10844h = "";
        this.f10845i = "";
        this.f10846j = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10848l = false;
        this.f10846j = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10839c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10846j) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10838b = (short) 0;
                this.f10847k = false;
                if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                    if (this.f10857u == null) {
                        this.f10857u = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f10857u.S(jVar, "Sdtsugerenciabusqueda");
                    }
                    this.f10847k = true;
                    if (t02 > 0) {
                        this.f10838b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f10840d = (int) getnumericvalue(jVar.m0());
                    this.f10847k = true;
                    if (t02 > 0) {
                        this.f10838b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalnombre")) {
                    this.f10849m = jVar.m0();
                    this.f10847k = true;
                    if (t02 > 0) {
                        this.f10838b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion")) {
                    this.f10856t = jVar.m0();
                    this.f10847k = true;
                    if (t02 > 0) {
                        this.f10838b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion_GXI")) {
                    this.f10850n = jVar.m0();
                    this.f10847k = true;
                    if (t02 > 0) {
                        this.f10838b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Importetotal")) {
                    this.f10842f = h2.k.f(jVar.m0());
                    this.f10847k = true;
                    if (t02 > 0) {
                        this.f10838b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.f10851o = jVar.m0();
                    this.f10847k = true;
                    if (t02 > 0) {
                        this.f10838b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pagina")) {
                    this.f10852p = jVar.m0();
                    this.f10847k = true;
                    if (t02 > 0) {
                        this.f10838b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.f10853q = jVar.m0();
                    this.f10847k = true;
                    if (t02 > 0) {
                        this.f10838b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timercarrito")) {
                    this.f10841e = (int) getnumericvalue(jVar.m0());
                    this.f10847k = true;
                    if (t02 > 0) {
                        this.f10838b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f10854r = jVar.m0();
                    this.f10847k = true;
                    if (t02 > 0) {
                        this.f10838b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Auxpagina")) {
                    this.f10855s = jVar.m0();
                    this.f10847k = true;
                    if (t02 > 0) {
                        this.f10838b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Time")) {
                    this.f10843g = jVar.m0();
                    this.f10847k = true;
                    if (t02 > 0) {
                        this.f10838b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f10844h = jVar.m0();
                    this.f10847k = true;
                    if (t02 > 0) {
                        this.f10838b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f10845i = jVar.m0();
                    this.f10847k = true;
                    if (t02 > 0) {
                        this.f10838b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10847k) {
                    this.f10838b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10839c = (short) (this.f10839c + 1);
                if (this.f10838b == 0 || this.f10848l) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10846j);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10839c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.e f10 = b2.a.f5233a.f();
        if (this.f10857u != null) {
            for (int i10 = 0; i10 < this.f10857u.size(); i10++) {
                SdtSDTSugerenciaBusqueda sdtSDTSugerenciaBusqueda = (SdtSDTSugerenciaBusqueda) this.f10857u.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTSugerenciaBusqueda", dVar, f10);
                sdtSDTSugerenciaBusqueda.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtsugerenciabusqueda", f10);
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f10840d, 8, 0)));
        dVar.b("Sucursalnombre", d0.trim(this.f10849m));
        String str = this.f10856t;
        dVar.b("Flechaseleccion", (str == null || str.length() != 0) ? d0.trim(this.f10856t) : h2.r.b(this.f10850n));
        dVar.b("Importetotal", d0.trim(d0.str(this.f10842f, 12, 2)));
        dVar.b("Titulo", d0.trim(this.f10851o));
        dVar.b("Pagina", d0.trim(this.f10852p));
        dVar.b("Campobusqueda", d0.trim(this.f10853q));
        dVar.b("Timercarrito", d0.trim(d0.str(this.f10841e, 6, 0)));
        dVar.b("Formatoseleccionado", d0.trim(this.f10854r));
        dVar.b("Auxpagina", d0.trim(this.f10855s));
        dVar.b("Time", d0.trim(this.f10843g));
        dVar.b("Pgmname", d0.trim(this.f10844h));
        dVar.b("Gxdynprop", d0.trim(this.f10845i));
    }

    public void setgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Auxpagina(String str) {
        this.f10837a = (byte) 0;
        this.f10855s = str;
    }

    public void setgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Campobusqueda(String str) {
        this.f10837a = (byte) 0;
        this.f10853q = str;
    }

    public void setgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Flechaseleccion(String str) {
        this.f10837a = (byte) 0;
        this.f10856t = str;
    }

    public void setgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Flechaseleccion_gxi(String str) {
        this.f10837a = (byte) 0;
        this.f10850n = str;
    }

    public void setgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f10837a = (byte) 0;
        this.f10854r = str;
    }

    public void setgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Gxdynprop(String str) {
        this.f10837a = (byte) 0;
        this.f10845i = str;
    }

    public void setgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Importetotal(BigDecimal bigDecimal) {
        this.f10837a = (byte) 0;
        this.f10842f = bigDecimal;
    }

    public void setgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Pagina(String str) {
        this.f10837a = (byte) 0;
        this.f10852p = str;
    }

    public void setgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Pgmname(String str) {
        this.f10837a = (byte) 0;
        this.f10844h = str;
    }

    public void setgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Sdtsugerenciabusqueda(h2.p pVar) {
        this.f10837a = (byte) 0;
        this.f10857u = pVar;
    }

    public void setgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Sdtsugerenciabusqueda_SetNull() {
        this.f10857u = null;
    }

    public void setgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Sucursalnombre(String str) {
        this.f10837a = (byte) 0;
        this.f10849m = str;
    }

    public void setgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Time(String str) {
        this.f10837a = (byte) 0;
        this.f10843g = str;
    }

    public void setgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Timercarrito(int i10) {
        this.f10837a = (byte) 0;
        this.f10841e = i10;
    }

    public void setgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Titulo(String str) {
        this.f10837a = (byte) 0;
        this.f10851o = str;
    }

    public void setgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Totalarticulos(int i10) {
        this.f10837a = (byte) 0;
        this.f10840d = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDAnadirTarjeta_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f10857u != null) {
            this.f10857u.e0(kVar, "Sdtsugerenciabusqueda", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f10840d, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalnombre", this.f10849m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion", this.f10856t);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion_GXI", this.f10850n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Importetotal", d0.trim(d0.strNoRound(this.f10842f, 12, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Titulo", this.f10851o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pagina", this.f10852p);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.f10853q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timercarrito", d0.trim(d0.str(this.f10841e, 6, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f10854r);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Auxpagina", this.f10855s);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Time", this.f10843g);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f10844h);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f10845i);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDAnadirTarjeta_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDAnadirTarjeta_Level_DetailSdt");
        this.f10857u = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDAnadirTarjeta_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDAnadirTarjeta_Level_DetailSdt");
        this.f10857u = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.f10857u;
        if (pVar != null) {
            AddObjectProperty("Sdtsugerenciabusqueda", pVar, false, false);
        }
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f10840d), false, false);
        AddObjectProperty("Sucursalnombre", this.f10849m, false, false);
        AddObjectProperty("Flechaseleccion", this.f10856t, false, false);
        AddObjectProperty("Flechaseleccion_GXI", this.f10850n, false, false);
        AddObjectProperty("Importetotal", this.f10842f, false, false);
        AddObjectProperty("Titulo", this.f10851o, false, false);
        AddObjectProperty("Pagina", this.f10852p, false, false);
        AddObjectProperty("Campobusqueda", this.f10853q, false, false);
        AddObjectProperty("Timercarrito", Integer.valueOf(this.f10841e), false, false);
        AddObjectProperty("Formatoseleccionado", this.f10854r, false, false);
        AddObjectProperty("Auxpagina", this.f10855s, false, false);
        AddObjectProperty("Time", this.f10843g, false, false);
        AddObjectProperty("Pgmname", this.f10844h, false, false);
        AddObjectProperty("Gxdynprop", this.f10845i, false, false);
    }
}
