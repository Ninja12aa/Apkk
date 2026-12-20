package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDChat_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: r, reason: collision with root package name */
    private static HashMap f11034r = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f11035a;

    /* renamed from: b, reason: collision with root package name */
    protected short f11036b;

    /* renamed from: c, reason: collision with root package name */
    protected short f11037c;

    /* renamed from: d, reason: collision with root package name */
    protected int f11038d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f11039e;

    /* renamed from: f, reason: collision with root package name */
    protected String f11040f;

    /* renamed from: g, reason: collision with root package name */
    protected String f11041g;

    /* renamed from: h, reason: collision with root package name */
    protected String f11042h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f11043i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f11044j;

    /* renamed from: k, reason: collision with root package name */
    protected String f11045k;

    /* renamed from: l, reason: collision with root package name */
    protected String f11046l;

    /* renamed from: m, reason: collision with root package name */
    protected String f11047m;

    /* renamed from: n, reason: collision with root package name */
    protected String f11048n;

    /* renamed from: o, reason: collision with root package name */
    protected String f11049o;

    /* renamed from: p, reason: collision with root package name */
    protected String f11050p;

    /* renamed from: q, reason: collision with root package name */
    protected h2.p f11051q;

    public SdtSDChat_Level_DetailSdt() {
        this(new u0(SdtSDChat_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f11034r.get(str);
    }

    public String getgxTv_SdtSDChat_Level_DetailSdt_Campobusqueda() {
        return this.f11049o;
    }

    @k0
    public String getgxTv_SdtSDChat_Level_DetailSdt_Flechaseleccion() {
        return this.f11050p;
    }

    public String getgxTv_SdtSDChat_Level_DetailSdt_Flechaseleccion_gxi() {
        return this.f11046l;
    }

    public BigDecimal getgxTv_SdtSDChat_Level_DetailSdt_Importetotal() {
        return this.f11039e;
    }

    public String getgxTv_SdtSDChat_Level_DetailSdt_Pagina() {
        return this.f11048n;
    }

    public String getgxTv_SdtSDChat_Level_DetailSdt_Pgmname() {
        return this.f11041g;
    }

    public h2.p getgxTv_SdtSDChat_Level_DetailSdt_Sdtsugerenciabusqueda() {
        if (this.f11051q == null) {
            this.f11051q = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f11035a = (byte) 0;
        return this.f11051q;
    }

    public boolean getgxTv_SdtSDChat_Level_DetailSdt_Sdtsugerenciabusqueda_IsNull() {
        return this.f11051q == null;
    }

    public String getgxTv_SdtSDChat_Level_DetailSdt_Sucursalnombre() {
        return this.f11045k;
    }

    public String getgxTv_SdtSDChat_Level_DetailSdt_Time() {
        return this.f11040f;
    }

    public String getgxTv_SdtSDChat_Level_DetailSdt_Titulo() {
        return this.f11047m;
    }

    public int getgxTv_SdtSDChat_Level_DetailSdt_Totalarticulos() {
        return this.f11038d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f11044j = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f11035a = (byte) 1;
        this.f11045k = "";
        this.f11050p = "";
        this.f11046l = "";
        this.f11039e = h2.k.f28513a;
        this.f11047m = "";
        this.f11048n = "";
        this.f11049o = "";
        this.f11040f = "";
        this.f11041g = "";
        this.f11042h = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f11044j = false;
        this.f11042h = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f11037c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f11042h) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f11036b = (short) 0;
                this.f11043i = false;
                if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                    if (this.f11051q == null) {
                        this.f11051q = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f11051q.S(jVar, "Sdtsugerenciabusqueda");
                    }
                    this.f11043i = true;
                    if (t02 > 0) {
                        this.f11036b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f11038d = (int) getnumericvalue(jVar.m0());
                    this.f11043i = true;
                    if (t02 > 0) {
                        this.f11036b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalnombre")) {
                    this.f11045k = jVar.m0();
                    this.f11043i = true;
                    if (t02 > 0) {
                        this.f11036b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion")) {
                    this.f11050p = jVar.m0();
                    this.f11043i = true;
                    if (t02 > 0) {
                        this.f11036b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion_GXI")) {
                    this.f11046l = jVar.m0();
                    this.f11043i = true;
                    if (t02 > 0) {
                        this.f11036b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Importetotal")) {
                    this.f11039e = h2.k.f(jVar.m0());
                    this.f11043i = true;
                    if (t02 > 0) {
                        this.f11036b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.f11047m = jVar.m0();
                    this.f11043i = true;
                    if (t02 > 0) {
                        this.f11036b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pagina")) {
                    this.f11048n = jVar.m0();
                    this.f11043i = true;
                    if (t02 > 0) {
                        this.f11036b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.f11049o = jVar.m0();
                    this.f11043i = true;
                    if (t02 > 0) {
                        this.f11036b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Time")) {
                    this.f11040f = jVar.m0();
                    this.f11043i = true;
                    if (t02 > 0) {
                        this.f11036b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f11041g = jVar.m0();
                    this.f11043i = true;
                    if (t02 > 0) {
                        this.f11036b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f11043i) {
                    this.f11036b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f11037c = (short) (this.f11037c + 1);
                if (this.f11036b == 0 || this.f11044j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f11042h);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f11037c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.e f10 = b2.a.f5233a.f();
        if (this.f11051q != null) {
            for (int i10 = 0; i10 < this.f11051q.size(); i10++) {
                SdtSDTSugerenciaBusqueda sdtSDTSugerenciaBusqueda = (SdtSDTSugerenciaBusqueda) this.f11051q.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTSugerenciaBusqueda", dVar, f10);
                sdtSDTSugerenciaBusqueda.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtsugerenciabusqueda", f10);
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f11038d, 8, 0)));
        dVar.b("Sucursalnombre", d0.trim(this.f11045k));
        String str = this.f11050p;
        dVar.b("Flechaseleccion", (str == null || str.length() != 0) ? d0.trim(this.f11050p) : h2.r.b(this.f11046l));
        dVar.b("Importetotal", d0.trim(d0.str(this.f11039e, 12, 2)));
        dVar.b("Titulo", d0.trim(this.f11047m));
        dVar.b("Pagina", d0.trim(this.f11048n));
        dVar.b("Campobusqueda", d0.trim(this.f11049o));
        dVar.b("Time", d0.trim(this.f11040f));
        dVar.b("Pgmname", d0.trim(this.f11041g));
    }

    public void setgxTv_SdtSDChat_Level_DetailSdt_Campobusqueda(String str) {
        this.f11035a = (byte) 0;
        this.f11049o = str;
    }

    public void setgxTv_SdtSDChat_Level_DetailSdt_Flechaseleccion(String str) {
        this.f11035a = (byte) 0;
        this.f11050p = str;
    }

    public void setgxTv_SdtSDChat_Level_DetailSdt_Flechaseleccion_gxi(String str) {
        this.f11035a = (byte) 0;
        this.f11046l = str;
    }

    public void setgxTv_SdtSDChat_Level_DetailSdt_Importetotal(BigDecimal bigDecimal) {
        this.f11035a = (byte) 0;
        this.f11039e = bigDecimal;
    }

    public void setgxTv_SdtSDChat_Level_DetailSdt_Pagina(String str) {
        this.f11035a = (byte) 0;
        this.f11048n = str;
    }

    public void setgxTv_SdtSDChat_Level_DetailSdt_Pgmname(String str) {
        this.f11035a = (byte) 0;
        this.f11041g = str;
    }

    public void setgxTv_SdtSDChat_Level_DetailSdt_Sdtsugerenciabusqueda(h2.p pVar) {
        this.f11035a = (byte) 0;
        this.f11051q = pVar;
    }

    public void setgxTv_SdtSDChat_Level_DetailSdt_Sdtsugerenciabusqueda_SetNull() {
        this.f11051q = null;
    }

    public void setgxTv_SdtSDChat_Level_DetailSdt_Sucursalnombre(String str) {
        this.f11035a = (byte) 0;
        this.f11045k = str;
    }

    public void setgxTv_SdtSDChat_Level_DetailSdt_Time(String str) {
        this.f11035a = (byte) 0;
        this.f11040f = str;
    }

    public void setgxTv_SdtSDChat_Level_DetailSdt_Titulo(String str) {
        this.f11035a = (byte) 0;
        this.f11047m = str;
    }

    public void setgxTv_SdtSDChat_Level_DetailSdt_Totalarticulos(int i10) {
        this.f11035a = (byte) 0;
        this.f11038d = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDChat_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f11051q != null) {
            this.f11051q.e0(kVar, "Sdtsugerenciabusqueda", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f11038d, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalnombre", this.f11045k);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion", this.f11050p);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion_GXI", this.f11046l);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Importetotal", d0.trim(d0.strNoRound(this.f11039e, 12, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Titulo", this.f11047m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pagina", this.f11048n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.f11049o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Time", this.f11040f);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f11041g);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDChat_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDChat_Level_DetailSdt");
        this.f11051q = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDChat_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDChat_Level_DetailSdt");
        this.f11051q = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.f11051q;
        if (pVar != null) {
            AddObjectProperty("Sdtsugerenciabusqueda", pVar, false, false);
        }
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f11038d), false, false);
        AddObjectProperty("Sucursalnombre", this.f11045k, false, false);
        AddObjectProperty("Flechaseleccion", this.f11050p, false, false);
        AddObjectProperty("Flechaseleccion_GXI", this.f11046l, false, false);
        AddObjectProperty("Importetotal", this.f11039e, false, false);
        AddObjectProperty("Titulo", this.f11047m, false, false);
        AddObjectProperty("Pagina", this.f11048n, false, false);
        AddObjectProperty("Campobusqueda", this.f11049o, false, false);
        AddObjectProperty("Time", this.f11040f, false, false);
        AddObjectProperty("Pgmname", this.f11041g, false, false);
    }
}
