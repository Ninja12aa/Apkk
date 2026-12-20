package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDPlantillaAltaTarjeta_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: u, reason: collision with root package name */
    private static HashMap f11658u = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f11659a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f11660b;

    /* renamed from: c, reason: collision with root package name */
    protected short f11661c;

    /* renamed from: d, reason: collision with root package name */
    protected short f11662d;

    /* renamed from: e, reason: collision with root package name */
    protected int f11663e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f11664f;

    /* renamed from: g, reason: collision with root package name */
    protected String f11665g;

    /* renamed from: h, reason: collision with root package name */
    protected String f11666h;

    /* renamed from: i, reason: collision with root package name */
    protected String f11667i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f11668j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f11669k;

    /* renamed from: l, reason: collision with root package name */
    protected String f11670l;

    /* renamed from: m, reason: collision with root package name */
    protected String f11671m;

    /* renamed from: n, reason: collision with root package name */
    protected String f11672n;

    /* renamed from: o, reason: collision with root package name */
    protected String f11673o;

    /* renamed from: p, reason: collision with root package name */
    protected String f11674p;

    /* renamed from: q, reason: collision with root package name */
    protected String f11675q;

    /* renamed from: r, reason: collision with root package name */
    protected String f11676r;

    /* renamed from: s, reason: collision with root package name */
    protected String f11677s;

    /* renamed from: t, reason: collision with root package name */
    protected h2.p f11678t;

    public SdtSDPlantillaAltaTarjeta_Level_DetailSdt() {
        this(new u0(SdtSDPlantillaAltaTarjeta_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f11658u.get(str);
    }

    public String getgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Campobusqueda() {
        return this.f11673o;
    }

    public String getgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Descripcionmensaje() {
        return this.f11674p;
    }

    @k0
    public String getgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Flechaseleccion() {
        return this.f11677s;
    }

    public String getgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Flechaseleccion_gxi() {
        return this.f11671m;
    }

    public String getgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Formatoseleccionado() {
        return this.f11676r;
    }

    public String getgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Gxdynprop() {
        return this.f11666h;
    }

    public BigDecimal getgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Importetotal() {
        return this.f11664f;
    }

    public String getgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Menuseccion() {
        return this.f11675q;
    }

    public String getgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Pgmname() {
        return this.f11665g;
    }

    public h2.p getgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Sdtsugerenciabusqueda() {
        if (this.f11678t == null) {
            this.f11678t = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f11659a = (byte) 0;
        return this.f11678t;
    }

    public boolean getgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Sdtsugerenciabusqueda_IsNull() {
        return this.f11678t == null;
    }

    public String getgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Sucursalnombre() {
        return this.f11670l;
    }

    public byte getgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Tipotarjeta() {
        return this.f11660b;
    }

    public String getgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Titulo() {
        return this.f11672n;
    }

    public int getgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Totalarticulos() {
        return this.f11663e;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f11669k = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f11659a = (byte) 1;
        this.f11670l = "";
        this.f11677s = "";
        this.f11671m = "";
        this.f11664f = h2.k.f28513a;
        this.f11672n = "";
        this.f11673o = "";
        this.f11674p = "";
        this.f11675q = "";
        this.f11676r = "";
        this.f11665g = "";
        this.f11666h = "";
        this.f11667i = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f11669k = false;
        this.f11667i = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f11662d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f11667i) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f11661c = (short) 0;
                this.f11668j = false;
                if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                    if (this.f11678t == null) {
                        this.f11678t = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f11678t.S(jVar, "Sdtsugerenciabusqueda");
                    }
                    this.f11668j = true;
                    if (t02 > 0) {
                        this.f11661c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f11663e = (int) getnumericvalue(jVar.m0());
                    this.f11668j = true;
                    if (t02 > 0) {
                        this.f11661c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalnombre")) {
                    this.f11670l = jVar.m0();
                    this.f11668j = true;
                    if (t02 > 0) {
                        this.f11661c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion")) {
                    this.f11677s = jVar.m0();
                    this.f11668j = true;
                    if (t02 > 0) {
                        this.f11661c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion_GXI")) {
                    this.f11671m = jVar.m0();
                    this.f11668j = true;
                    if (t02 > 0) {
                        this.f11661c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Importetotal")) {
                    this.f11664f = h2.k.f(jVar.m0());
                    this.f11668j = true;
                    if (t02 > 0) {
                        this.f11661c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.f11672n = jVar.m0();
                    this.f11668j = true;
                    if (t02 > 0) {
                        this.f11661c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.f11673o = jVar.m0();
                    this.f11668j = true;
                    if (t02 > 0) {
                        this.f11661c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Descripcionmensaje")) {
                    this.f11674p = jVar.m0();
                    this.f11668j = true;
                    if (t02 > 0) {
                        this.f11661c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Tipotarjeta")) {
                    this.f11660b = (byte) getnumericvalue(jVar.m0());
                    this.f11668j = true;
                    if (t02 > 0) {
                        this.f11661c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Menuseccion")) {
                    this.f11675q = jVar.m0();
                    this.f11668j = true;
                    if (t02 > 0) {
                        this.f11661c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f11676r = jVar.m0();
                    this.f11668j = true;
                    if (t02 > 0) {
                        this.f11661c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f11665g = jVar.m0();
                    this.f11668j = true;
                    if (t02 > 0) {
                        this.f11661c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f11666h = jVar.m0();
                    this.f11668j = true;
                    if (t02 > 0) {
                        this.f11661c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f11668j) {
                    this.f11661c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f11662d = (short) (this.f11662d + 1);
                if (this.f11661c == 0 || this.f11669k) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f11667i);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f11662d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.e f10 = b2.a.f5233a.f();
        if (this.f11678t != null) {
            for (int i10 = 0; i10 < this.f11678t.size(); i10++) {
                SdtSDTSugerenciaBusqueda sdtSDTSugerenciaBusqueda = (SdtSDTSugerenciaBusqueda) this.f11678t.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTSugerenciaBusqueda", dVar, f10);
                sdtSDTSugerenciaBusqueda.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtsugerenciabusqueda", f10);
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f11663e, 8, 0)));
        dVar.b("Sucursalnombre", d0.trim(this.f11670l));
        String str = this.f11677s;
        dVar.b("Flechaseleccion", (str == null || str.length() != 0) ? d0.trim(this.f11677s) : h2.r.b(this.f11671m));
        dVar.b("Importetotal", d0.trim(d0.str(this.f11664f, 12, 2)));
        dVar.b("Titulo", d0.trim(this.f11672n));
        dVar.b("Campobusqueda", d0.trim(this.f11673o));
        dVar.b("Descripcionmensaje", d0.trim(this.f11674p));
        dVar.b("Tipotarjeta", d0.trim(d0.str(this.f11660b, 2, 0)));
        dVar.b("Menuseccion", d0.trim(this.f11675q));
        dVar.b("Formatoseleccionado", d0.trim(this.f11676r));
        dVar.b("Pgmname", d0.trim(this.f11665g));
        dVar.b("Gxdynprop", d0.trim(this.f11666h));
    }

    public void setgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Campobusqueda(String str) {
        this.f11659a = (byte) 0;
        this.f11673o = str;
    }

    public void setgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Descripcionmensaje(String str) {
        this.f11659a = (byte) 0;
        this.f11674p = str;
    }

    public void setgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Flechaseleccion(String str) {
        this.f11659a = (byte) 0;
        this.f11677s = str;
    }

    public void setgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Flechaseleccion_gxi(String str) {
        this.f11659a = (byte) 0;
        this.f11671m = str;
    }

    public void setgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f11659a = (byte) 0;
        this.f11676r = str;
    }

    public void setgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Gxdynprop(String str) {
        this.f11659a = (byte) 0;
        this.f11666h = str;
    }

    public void setgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Importetotal(BigDecimal bigDecimal) {
        this.f11659a = (byte) 0;
        this.f11664f = bigDecimal;
    }

    public void setgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Menuseccion(String str) {
        this.f11659a = (byte) 0;
        this.f11675q = str;
    }

    public void setgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Pgmname(String str) {
        this.f11659a = (byte) 0;
        this.f11665g = str;
    }

    public void setgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Sdtsugerenciabusqueda(h2.p pVar) {
        this.f11659a = (byte) 0;
        this.f11678t = pVar;
    }

    public void setgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Sdtsugerenciabusqueda_SetNull() {
        this.f11678t = null;
    }

    public void setgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Sucursalnombre(String str) {
        this.f11659a = (byte) 0;
        this.f11670l = str;
    }

    public void setgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Tipotarjeta(byte b10) {
        this.f11659a = (byte) 0;
        this.f11660b = b10;
    }

    public void setgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Titulo(String str) {
        this.f11659a = (byte) 0;
        this.f11672n = str;
    }

    public void setgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Totalarticulos(int i10) {
        this.f11659a = (byte) 0;
        this.f11663e = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDPlantillaAltaTarjeta_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f11678t != null) {
            this.f11678t.e0(kVar, "Sdtsugerenciabusqueda", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f11663e, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalnombre", this.f11670l);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion", this.f11677s);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion_GXI", this.f11671m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Importetotal", d0.trim(d0.strNoRound(this.f11664f, 12, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Titulo", this.f11672n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.f11673o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Descripcionmensaje", this.f11674p);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Tipotarjeta", d0.trim(d0.str(this.f11660b, 2, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Menuseccion", this.f11675q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f11676r);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f11665g);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f11666h);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDPlantillaAltaTarjeta_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDPlantillaAltaTarjeta_Level_DetailSdt");
        this.f11678t = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDPlantillaAltaTarjeta_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDPlantillaAltaTarjeta_Level_DetailSdt");
        this.f11678t = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.f11678t;
        if (pVar != null) {
            AddObjectProperty("Sdtsugerenciabusqueda", pVar, false, false);
        }
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f11663e), false, false);
        AddObjectProperty("Sucursalnombre", this.f11670l, false, false);
        AddObjectProperty("Flechaseleccion", this.f11677s, false, false);
        AddObjectProperty("Flechaseleccion_GXI", this.f11671m, false, false);
        AddObjectProperty("Importetotal", this.f11664f, false, false);
        AddObjectProperty("Titulo", this.f11672n, false, false);
        AddObjectProperty("Campobusqueda", this.f11673o, false, false);
        AddObjectProperty("Descripcionmensaje", this.f11674p, false, false);
        AddObjectProperty("Tipotarjeta", Byte.valueOf(this.f11660b), false, false);
        AddObjectProperty("Menuseccion", this.f11675q, false, false);
        AddObjectProperty("Formatoseleccionado", this.f11676r, false, false);
        AddObjectProperty("Pgmname", this.f11665g, false, false);
        AddObjectProperty("Gxdynprop", this.f11666h, false, false);
    }
}
