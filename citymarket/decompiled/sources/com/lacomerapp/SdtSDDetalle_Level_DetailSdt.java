package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDDetalle_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: u, reason: collision with root package name */
    private static HashMap f11343u = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f11344a;

    /* renamed from: b, reason: collision with root package name */
    protected short f11345b;

    /* renamed from: c, reason: collision with root package name */
    protected short f11346c;

    /* renamed from: d, reason: collision with root package name */
    protected short f11347d;

    /* renamed from: e, reason: collision with root package name */
    protected int f11348e;

    /* renamed from: f, reason: collision with root package name */
    protected String f11349f;

    /* renamed from: g, reason: collision with root package name */
    protected String f11350g;

    /* renamed from: h, reason: collision with root package name */
    protected String f11351h;

    /* renamed from: i, reason: collision with root package name */
    protected String f11352i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f11353j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f11354k;

    /* renamed from: l, reason: collision with root package name */
    protected String f11355l;

    /* renamed from: m, reason: collision with root package name */
    protected String f11356m;

    /* renamed from: n, reason: collision with root package name */
    protected String f11357n;

    /* renamed from: o, reason: collision with root package name */
    protected String f11358o;

    /* renamed from: p, reason: collision with root package name */
    protected String f11359p;

    /* renamed from: q, reason: collision with root package name */
    protected String f11360q;

    /* renamed from: r, reason: collision with root package name */
    protected String f11361r;

    /* renamed from: s, reason: collision with root package name */
    protected String f11362s;

    /* renamed from: t, reason: collision with root package name */
    protected h2.p f11363t;

    public SdtSDDetalle_Level_DetailSdt() {
        this(new u0(SdtSDDetalle_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f11343u.get(str);
    }

    @k0
    public String getgxTv_SdtSDDetalle_Level_DetailSdt_Alwayson() {
        return this.f11362s;
    }

    public String getgxTv_SdtSDDetalle_Level_DetailSdt_Alwayson_gxi() {
        return this.f11359p;
    }

    public String getgxTv_SdtSDDetalle_Level_DetailSdt_Campobusqueda() {
        return this.f11358o;
    }

    @k0
    public String getgxTv_SdtSDDetalle_Level_DetailSdt_Flechaseleccion() {
        return this.f11361r;
    }

    public String getgxTv_SdtSDDetalle_Level_DetailSdt_Flechaseleccion_gxi() {
        return this.f11356m;
    }

    public String getgxTv_SdtSDDetalle_Level_DetailSdt_Formatoseleccionado() {
        return this.f11360q;
    }

    public String getgxTv_SdtSDDetalle_Level_DetailSdt_Gxdynprop() {
        return this.f11351h;
    }

    public short getgxTv_SdtSDDetalle_Level_DetailSdt_Importetotal() {
        return this.f11345b;
    }

    public String getgxTv_SdtSDDetalle_Level_DetailSdt_Pgmname() {
        return this.f11349f;
    }

    public h2.p getgxTv_SdtSDDetalle_Level_DetailSdt_Sdtsugerenciabusqueda() {
        if (this.f11363t == null) {
            this.f11363t = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f11344a = (byte) 0;
        return this.f11363t;
    }

    public boolean getgxTv_SdtSDDetalle_Level_DetailSdt_Sdtsugerenciabusqueda_IsNull() {
        return this.f11363t == null;
    }

    public String getgxTv_SdtSDDetalle_Level_DetailSdt_Sucursalnombre() {
        return this.f11355l;
    }

    public String getgxTv_SdtSDDetalle_Level_DetailSdt_Time() {
        return this.f11350g;
    }

    public String getgxTv_SdtSDDetalle_Level_DetailSdt_Titulo() {
        return this.f11357n;
    }

    public int getgxTv_SdtSDDetalle_Level_DetailSdt_Totalarticulos() {
        return this.f11348e;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f11354k = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f11344a = (byte) 1;
        this.f11355l = "";
        this.f11361r = "";
        this.f11356m = "";
        this.f11357n = "";
        this.f11358o = "";
        this.f11362s = "";
        this.f11359p = "";
        this.f11360q = "";
        this.f11349f = "";
        this.f11350g = "";
        this.f11351h = "";
        this.f11352i = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f11354k = false;
        this.f11352i = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f11347d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f11352i) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f11346c = (short) 0;
                this.f11353j = false;
                if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                    if (this.f11363t == null) {
                        this.f11363t = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f11363t.S(jVar, "Sdtsugerenciabusqueda");
                    }
                    this.f11353j = true;
                    if (t02 > 0) {
                        this.f11346c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f11348e = (int) getnumericvalue(jVar.m0());
                    this.f11353j = true;
                    if (t02 > 0) {
                        this.f11346c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalnombre")) {
                    this.f11355l = jVar.m0();
                    this.f11353j = true;
                    if (t02 > 0) {
                        this.f11346c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion")) {
                    this.f11361r = jVar.m0();
                    this.f11353j = true;
                    if (t02 > 0) {
                        this.f11346c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion_GXI")) {
                    this.f11356m = jVar.m0();
                    this.f11353j = true;
                    if (t02 > 0) {
                        this.f11346c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Importetotal")) {
                    this.f11345b = (short) getnumericvalue(jVar.m0());
                    this.f11353j = true;
                    if (t02 > 0) {
                        this.f11346c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.f11357n = jVar.m0();
                    this.f11353j = true;
                    if (t02 > 0) {
                        this.f11346c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.f11358o = jVar.m0();
                    this.f11353j = true;
                    if (t02 > 0) {
                        this.f11346c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Alwayson")) {
                    this.f11362s = jVar.m0();
                    this.f11353j = true;
                    if (t02 > 0) {
                        this.f11346c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Alwayson_GXI")) {
                    this.f11359p = jVar.m0();
                    this.f11353j = true;
                    if (t02 > 0) {
                        this.f11346c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f11360q = jVar.m0();
                    this.f11353j = true;
                    if (t02 > 0) {
                        this.f11346c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f11349f = jVar.m0();
                    this.f11353j = true;
                    if (t02 > 0) {
                        this.f11346c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Time")) {
                    this.f11350g = jVar.m0();
                    this.f11353j = true;
                    if (t02 > 0) {
                        this.f11346c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f11351h = jVar.m0();
                    this.f11353j = true;
                    if (t02 > 0) {
                        this.f11346c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f11353j) {
                    this.f11346c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f11347d = (short) (this.f11347d + 1);
                if (this.f11346c == 0 || this.f11354k) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f11352i);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f11347d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.e f10 = b2.a.f5233a.f();
        if (this.f11363t != null) {
            for (int i10 = 0; i10 < this.f11363t.size(); i10++) {
                SdtSDTSugerenciaBusqueda sdtSDTSugerenciaBusqueda = (SdtSDTSugerenciaBusqueda) this.f11363t.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTSugerenciaBusqueda", dVar, f10);
                sdtSDTSugerenciaBusqueda.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtsugerenciabusqueda", f10);
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f11348e, 8, 0)));
        dVar.b("Sucursalnombre", d0.trim(this.f11355l));
        String str = this.f11361r;
        dVar.b("Flechaseleccion", (str == null || str.length() != 0) ? d0.trim(this.f11361r) : h2.r.b(this.f11356m));
        dVar.b("Importetotal", d0.trim(d0.str(this.f11345b, 4, 0)));
        dVar.b("Titulo", d0.trim(this.f11357n));
        dVar.b("Campobusqueda", d0.trim(this.f11358o));
        String str2 = this.f11362s;
        dVar.b("Alwayson", (str2 == null || str2.length() != 0) ? d0.trim(this.f11362s) : h2.r.b(this.f11359p));
        dVar.b("Formatoseleccionado", d0.trim(this.f11360q));
        dVar.b("Pgmname", d0.trim(this.f11349f));
        dVar.b("Time", d0.trim(this.f11350g));
        dVar.b("Gxdynprop", d0.trim(this.f11351h));
    }

    public void setgxTv_SdtSDDetalle_Level_DetailSdt_Alwayson(String str) {
        this.f11344a = (byte) 0;
        this.f11362s = str;
    }

    public void setgxTv_SdtSDDetalle_Level_DetailSdt_Alwayson_gxi(String str) {
        this.f11344a = (byte) 0;
        this.f11359p = str;
    }

    public void setgxTv_SdtSDDetalle_Level_DetailSdt_Campobusqueda(String str) {
        this.f11344a = (byte) 0;
        this.f11358o = str;
    }

    public void setgxTv_SdtSDDetalle_Level_DetailSdt_Flechaseleccion(String str) {
        this.f11344a = (byte) 0;
        this.f11361r = str;
    }

    public void setgxTv_SdtSDDetalle_Level_DetailSdt_Flechaseleccion_gxi(String str) {
        this.f11344a = (byte) 0;
        this.f11356m = str;
    }

    public void setgxTv_SdtSDDetalle_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f11344a = (byte) 0;
        this.f11360q = str;
    }

    public void setgxTv_SdtSDDetalle_Level_DetailSdt_Gxdynprop(String str) {
        this.f11344a = (byte) 0;
        this.f11351h = str;
    }

    public void setgxTv_SdtSDDetalle_Level_DetailSdt_Importetotal(short s10) {
        this.f11344a = (byte) 0;
        this.f11345b = s10;
    }

    public void setgxTv_SdtSDDetalle_Level_DetailSdt_Pgmname(String str) {
        this.f11344a = (byte) 0;
        this.f11349f = str;
    }

    public void setgxTv_SdtSDDetalle_Level_DetailSdt_Sdtsugerenciabusqueda(h2.p pVar) {
        this.f11344a = (byte) 0;
        this.f11363t = pVar;
    }

    public void setgxTv_SdtSDDetalle_Level_DetailSdt_Sdtsugerenciabusqueda_SetNull() {
        this.f11363t = null;
    }

    public void setgxTv_SdtSDDetalle_Level_DetailSdt_Sucursalnombre(String str) {
        this.f11344a = (byte) 0;
        this.f11355l = str;
    }

    public void setgxTv_SdtSDDetalle_Level_DetailSdt_Time(String str) {
        this.f11344a = (byte) 0;
        this.f11350g = str;
    }

    public void setgxTv_SdtSDDetalle_Level_DetailSdt_Titulo(String str) {
        this.f11344a = (byte) 0;
        this.f11357n = str;
    }

    public void setgxTv_SdtSDDetalle_Level_DetailSdt_Totalarticulos(int i10) {
        this.f11344a = (byte) 0;
        this.f11348e = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDDetalle_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f11363t != null) {
            this.f11363t.e0(kVar, "Sdtsugerenciabusqueda", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f11348e, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalnombre", this.f11355l);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion", this.f11361r);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion_GXI", this.f11356m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Importetotal", d0.trim(d0.str(this.f11345b, 4, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Titulo", this.f11357n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.f11358o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Alwayson", this.f11362s);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Alwayson_GXI", this.f11359p);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f11360q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f11349f);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Time", this.f11350g);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f11351h);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDDetalle_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDDetalle_Level_DetailSdt");
        this.f11363t = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDDetalle_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDDetalle_Level_DetailSdt");
        this.f11363t = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.f11363t;
        if (pVar != null) {
            AddObjectProperty("Sdtsugerenciabusqueda", pVar, false, false);
        }
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f11348e), false, false);
        AddObjectProperty("Sucursalnombre", this.f11355l, false, false);
        AddObjectProperty("Flechaseleccion", this.f11361r, false, false);
        AddObjectProperty("Flechaseleccion_GXI", this.f11356m, false, false);
        AddObjectProperty("Importetotal", Short.valueOf(this.f11345b), false, false);
        AddObjectProperty("Titulo", this.f11357n, false, false);
        AddObjectProperty("Campobusqueda", this.f11358o, false, false);
        AddObjectProperty("Alwayson", this.f11362s, false, false);
        AddObjectProperty("Alwayson_GXI", this.f11359p, false, false);
        AddObjectProperty("Formatoseleccionado", this.f11360q, false, false);
        AddObjectProperty("Pgmname", this.f11349f, false, false);
        AddObjectProperty("Time", this.f11350g, false, false);
        AddObjectProperty("Gxdynprop", this.f11351h, false, false);
    }
}
