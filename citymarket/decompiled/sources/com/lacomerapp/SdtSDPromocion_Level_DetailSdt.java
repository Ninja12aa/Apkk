package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDPromocion_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: p, reason: collision with root package name */
    private static HashMap f11967p = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f11968a;

    /* renamed from: b, reason: collision with root package name */
    protected short f11969b;

    /* renamed from: c, reason: collision with root package name */
    protected short f11970c;

    /* renamed from: d, reason: collision with root package name */
    protected int f11971d;

    /* renamed from: e, reason: collision with root package name */
    protected long f11972e;

    /* renamed from: f, reason: collision with root package name */
    protected String f11973f;

    /* renamed from: g, reason: collision with root package name */
    protected String f11974g;

    /* renamed from: h, reason: collision with root package name */
    protected String f11975h;

    /* renamed from: i, reason: collision with root package name */
    protected String f11976i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f11977j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f11978k;

    /* renamed from: l, reason: collision with root package name */
    protected String f11979l;

    /* renamed from: m, reason: collision with root package name */
    protected String f11980m;

    /* renamed from: n, reason: collision with root package name */
    protected String f11981n;

    /* renamed from: o, reason: collision with root package name */
    protected h2.p f11982o;

    public SdtSDPromocion_Level_DetailSdt() {
        this(new u0(SdtSDPromocion_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f11967p.get(str);
    }

    public String getgxTv_SdtSDPromocion_Level_DetailSdt_Campobusqueda() {
        return this.f11979l;
    }

    public String getgxTv_SdtSDPromocion_Level_DetailSdt_Formatoseleccionado() {
        return this.f11980m;
    }

    public String getgxTv_SdtSDPromocion_Level_DetailSdt_Gxdynprop() {
        return this.f11975h;
    }

    public String getgxTv_SdtSDPromocion_Level_DetailSdt_Menuseccion() {
        return this.f11981n;
    }

    public long getgxTv_SdtSDPromocion_Level_DetailSdt_Pasilloid() {
        return this.f11972e;
    }

    public String getgxTv_SdtSDPromocion_Level_DetailSdt_Pgmname() {
        return this.f11974g;
    }

    public h2.p getgxTv_SdtSDPromocion_Level_DetailSdt_Sdtsugerenciabusqueda() {
        if (this.f11982o == null) {
            this.f11982o = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f11968a = (byte) 0;
        return this.f11982o;
    }

    public boolean getgxTv_SdtSDPromocion_Level_DetailSdt_Sdtsugerenciabusqueda_IsNull() {
        return this.f11982o == null;
    }

    public String getgxTv_SdtSDPromocion_Level_DetailSdt_Time() {
        return this.f11973f;
    }

    public int getgxTv_SdtSDPromocion_Level_DetailSdt_Totalarticulos() {
        return this.f11971d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f11978k = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f11968a = (byte) 1;
        this.f11979l = "";
        this.f11980m = "";
        this.f11981n = "";
        this.f11973f = "";
        this.f11974g = "";
        this.f11975h = "";
        this.f11976i = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f11978k = false;
        this.f11976i = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f11970c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f11976i) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f11969b = (short) 0;
                this.f11977j = false;
                if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                    if (this.f11982o == null) {
                        this.f11982o = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f11982o.S(jVar, "Sdtsugerenciabusqueda");
                    }
                    this.f11977j = true;
                    if (t02 > 0) {
                        this.f11969b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f11971d = (int) getnumericvalue(jVar.m0());
                    this.f11977j = true;
                    if (t02 > 0) {
                        this.f11969b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.f11979l = jVar.m0();
                    this.f11977j = true;
                    if (t02 > 0) {
                        this.f11969b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f11980m = jVar.m0();
                    this.f11977j = true;
                    if (t02 > 0) {
                        this.f11969b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pasilloid")) {
                    this.f11972e = getnumericvalue(jVar.m0());
                    this.f11977j = true;
                    if (t02 > 0) {
                        this.f11969b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Menuseccion")) {
                    this.f11981n = jVar.m0();
                    this.f11977j = true;
                    if (t02 > 0) {
                        this.f11969b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Time")) {
                    this.f11973f = jVar.m0();
                    this.f11977j = true;
                    if (t02 > 0) {
                        this.f11969b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f11974g = jVar.m0();
                    this.f11977j = true;
                    if (t02 > 0) {
                        this.f11969b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f11975h = jVar.m0();
                    this.f11977j = true;
                    if (t02 > 0) {
                        this.f11969b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f11977j) {
                    this.f11969b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f11970c = (short) (this.f11970c + 1);
                if (this.f11969b == 0 || this.f11978k) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f11976i);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f11970c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.e f10 = b2.a.f5233a.f();
        if (this.f11982o != null) {
            for (int i10 = 0; i10 < this.f11982o.size(); i10++) {
                SdtSDTSugerenciaBusqueda sdtSDTSugerenciaBusqueda = (SdtSDTSugerenciaBusqueda) this.f11982o.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTSugerenciaBusqueda", dVar, f10);
                sdtSDTSugerenciaBusqueda.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtsugerenciabusqueda", f10);
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f11971d, 8, 0)));
        dVar.b("Campobusqueda", d0.trim(this.f11979l));
        dVar.b("Formatoseleccionado", d0.trim(this.f11980m));
        dVar.b("Pasilloid", d0.trim(d0.str(this.f11972e, 10, 0)));
        dVar.b("Menuseccion", d0.trim(this.f11981n));
        dVar.b("Time", d0.trim(this.f11973f));
        dVar.b("Pgmname", d0.trim(this.f11974g));
        dVar.b("Gxdynprop", d0.trim(this.f11975h));
    }

    public void setgxTv_SdtSDPromocion_Level_DetailSdt_Campobusqueda(String str) {
        this.f11968a = (byte) 0;
        this.f11979l = str;
    }

    public void setgxTv_SdtSDPromocion_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f11968a = (byte) 0;
        this.f11980m = str;
    }

    public void setgxTv_SdtSDPromocion_Level_DetailSdt_Gxdynprop(String str) {
        this.f11968a = (byte) 0;
        this.f11975h = str;
    }

    public void setgxTv_SdtSDPromocion_Level_DetailSdt_Menuseccion(String str) {
        this.f11968a = (byte) 0;
        this.f11981n = str;
    }

    public void setgxTv_SdtSDPromocion_Level_DetailSdt_Pasilloid(long j10) {
        this.f11968a = (byte) 0;
        this.f11972e = j10;
    }

    public void setgxTv_SdtSDPromocion_Level_DetailSdt_Pgmname(String str) {
        this.f11968a = (byte) 0;
        this.f11974g = str;
    }

    public void setgxTv_SdtSDPromocion_Level_DetailSdt_Sdtsugerenciabusqueda(h2.p pVar) {
        this.f11968a = (byte) 0;
        this.f11982o = pVar;
    }

    public void setgxTv_SdtSDPromocion_Level_DetailSdt_Sdtsugerenciabusqueda_SetNull() {
        this.f11982o = null;
    }

    public void setgxTv_SdtSDPromocion_Level_DetailSdt_Time(String str) {
        this.f11968a = (byte) 0;
        this.f11973f = str;
    }

    public void setgxTv_SdtSDPromocion_Level_DetailSdt_Totalarticulos(int i10) {
        this.f11968a = (byte) 0;
        this.f11971d = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDPromocion_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f11982o != null) {
            this.f11982o.e0(kVar, "Sdtsugerenciabusqueda", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f11971d, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.f11979l);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f11980m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pasilloid", d0.trim(d0.str(this.f11972e, 10, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Menuseccion", this.f11981n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Time", this.f11973f);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f11974g);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f11975h);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDPromocion_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDPromocion_Level_DetailSdt");
        this.f11982o = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDPromocion_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDPromocion_Level_DetailSdt");
        this.f11982o = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.f11982o;
        if (pVar != null) {
            AddObjectProperty("Sdtsugerenciabusqueda", pVar, false, false);
        }
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f11971d), false, false);
        AddObjectProperty("Campobusqueda", this.f11979l, false, false);
        AddObjectProperty("Formatoseleccionado", this.f11980m, false, false);
        AddObjectProperty("Pasilloid", Long.valueOf(this.f11972e), false, false);
        AddObjectProperty("Menuseccion", this.f11981n, false, false);
        AddObjectProperty("Time", this.f11973f, false, false);
        AddObjectProperty("Pgmname", this.f11974g, false, false);
        AddObjectProperty("Gxdynprop", this.f11975h, false, false);
    }
}
