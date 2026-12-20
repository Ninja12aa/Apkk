package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDSaldoAddTarjeta_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: q, reason: collision with root package name */
    private static HashMap f12103q = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12104a;

    /* renamed from: b, reason: collision with root package name */
    protected short f12105b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12106c;

    /* renamed from: d, reason: collision with root package name */
    protected int f12107d;

    /* renamed from: e, reason: collision with root package name */
    protected String f12108e;

    /* renamed from: f, reason: collision with root package name */
    protected String f12109f;

    /* renamed from: g, reason: collision with root package name */
    protected String f12110g;

    /* renamed from: h, reason: collision with root package name */
    protected String f12111h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f12112i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f12113j;

    /* renamed from: k, reason: collision with root package name */
    protected String f12114k;

    /* renamed from: l, reason: collision with root package name */
    protected String f12115l;

    /* renamed from: m, reason: collision with root package name */
    protected String f12116m;

    /* renamed from: n, reason: collision with root package name */
    protected String f12117n;

    /* renamed from: o, reason: collision with root package name */
    protected String f12118o;

    /* renamed from: p, reason: collision with root package name */
    protected h2.p f12119p;

    public SdtSDSaldoAddTarjeta_Level_DetailSdt() {
        this(new u0(SdtSDSaldoAddTarjeta_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12103q.get(str);
    }

    public String getgxTv_SdtSDSaldoAddTarjeta_Level_DetailSdt_Auxpagina() {
        return this.f12117n;
    }

    public String getgxTv_SdtSDSaldoAddTarjeta_Level_DetailSdt_Campobusqueda() {
        return this.f12115l;
    }

    public String getgxTv_SdtSDSaldoAddTarjeta_Level_DetailSdt_Cuentamonedero() {
        return this.f12118o;
    }

    public String getgxTv_SdtSDSaldoAddTarjeta_Level_DetailSdt_Formatoseleccionado() {
        return this.f12116m;
    }

    public String getgxTv_SdtSDSaldoAddTarjeta_Level_DetailSdt_Gxdynprop() {
        return this.f12110g;
    }

    public String getgxTv_SdtSDSaldoAddTarjeta_Level_DetailSdt_Pagina() {
        return this.f12114k;
    }

    public String getgxTv_SdtSDSaldoAddTarjeta_Level_DetailSdt_Pgmname() {
        return this.f12109f;
    }

    public h2.p getgxTv_SdtSDSaldoAddTarjeta_Level_DetailSdt_Sdtsugerenciabusqueda() {
        if (this.f12119p == null) {
            this.f12119p = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f12104a = (byte) 0;
        return this.f12119p;
    }

    public boolean getgxTv_SdtSDSaldoAddTarjeta_Level_DetailSdt_Sdtsugerenciabusqueda_IsNull() {
        return this.f12119p == null;
    }

    public String getgxTv_SdtSDSaldoAddTarjeta_Level_DetailSdt_Time() {
        return this.f12108e;
    }

    public int getgxTv_SdtSDSaldoAddTarjeta_Level_DetailSdt_Totalarticulos() {
        return this.f12107d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f12113j = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12104a = (byte) 1;
        this.f12114k = "";
        this.f12115l = "";
        this.f12116m = "";
        this.f12117n = "";
        this.f12118o = "";
        this.f12108e = "";
        this.f12109f = "";
        this.f12110g = "";
        this.f12111h = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12113j = false;
        this.f12111h = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12106c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12111h) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12105b = (short) 0;
                this.f12112i = false;
                if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                    if (this.f12119p == null) {
                        this.f12119p = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f12119p.S(jVar, "Sdtsugerenciabusqueda");
                    }
                    this.f12112i = true;
                    if (t02 > 0) {
                        this.f12105b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f12107d = (int) getnumericvalue(jVar.m0());
                    this.f12112i = true;
                    if (t02 > 0) {
                        this.f12105b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pagina")) {
                    this.f12114k = jVar.m0();
                    this.f12112i = true;
                    if (t02 > 0) {
                        this.f12105b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.f12115l = jVar.m0();
                    this.f12112i = true;
                    if (t02 > 0) {
                        this.f12105b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f12116m = jVar.m0();
                    this.f12112i = true;
                    if (t02 > 0) {
                        this.f12105b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Auxpagina")) {
                    this.f12117n = jVar.m0();
                    this.f12112i = true;
                    if (t02 > 0) {
                        this.f12105b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Cuentamonedero")) {
                    this.f12118o = jVar.m0();
                    this.f12112i = true;
                    if (t02 > 0) {
                        this.f12105b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Time")) {
                    this.f12108e = jVar.m0();
                    this.f12112i = true;
                    if (t02 > 0) {
                        this.f12105b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f12109f = jVar.m0();
                    this.f12112i = true;
                    if (t02 > 0) {
                        this.f12105b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f12110g = jVar.m0();
                    this.f12112i = true;
                    if (t02 > 0) {
                        this.f12105b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12112i) {
                    this.f12105b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12106c = (short) (this.f12106c + 1);
                if (this.f12105b == 0 || this.f12113j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12111h);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12106c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.e f10 = b2.a.f5233a.f();
        if (this.f12119p != null) {
            for (int i10 = 0; i10 < this.f12119p.size(); i10++) {
                SdtSDTSugerenciaBusqueda sdtSDTSugerenciaBusqueda = (SdtSDTSugerenciaBusqueda) this.f12119p.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTSugerenciaBusqueda", dVar, f10);
                sdtSDTSugerenciaBusqueda.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtsugerenciabusqueda", f10);
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f12107d, 8, 0)));
        dVar.b("Pagina", d0.trim(this.f12114k));
        dVar.b("Campobusqueda", d0.trim(this.f12115l));
        dVar.b("Formatoseleccionado", d0.trim(this.f12116m));
        dVar.b("Auxpagina", d0.trim(this.f12117n));
        dVar.b("Cuentamonedero", d0.trim(this.f12118o));
        dVar.b("Time", d0.trim(this.f12108e));
        dVar.b("Pgmname", d0.trim(this.f12109f));
        dVar.b("Gxdynprop", d0.trim(this.f12110g));
    }

    public void setgxTv_SdtSDSaldoAddTarjeta_Level_DetailSdt_Auxpagina(String str) {
        this.f12104a = (byte) 0;
        this.f12117n = str;
    }

    public void setgxTv_SdtSDSaldoAddTarjeta_Level_DetailSdt_Campobusqueda(String str) {
        this.f12104a = (byte) 0;
        this.f12115l = str;
    }

    public void setgxTv_SdtSDSaldoAddTarjeta_Level_DetailSdt_Cuentamonedero(String str) {
        this.f12104a = (byte) 0;
        this.f12118o = str;
    }

    public void setgxTv_SdtSDSaldoAddTarjeta_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f12104a = (byte) 0;
        this.f12116m = str;
    }

    public void setgxTv_SdtSDSaldoAddTarjeta_Level_DetailSdt_Gxdynprop(String str) {
        this.f12104a = (byte) 0;
        this.f12110g = str;
    }

    public void setgxTv_SdtSDSaldoAddTarjeta_Level_DetailSdt_Pagina(String str) {
        this.f12104a = (byte) 0;
        this.f12114k = str;
    }

    public void setgxTv_SdtSDSaldoAddTarjeta_Level_DetailSdt_Pgmname(String str) {
        this.f12104a = (byte) 0;
        this.f12109f = str;
    }

    public void setgxTv_SdtSDSaldoAddTarjeta_Level_DetailSdt_Sdtsugerenciabusqueda(h2.p pVar) {
        this.f12104a = (byte) 0;
        this.f12119p = pVar;
    }

    public void setgxTv_SdtSDSaldoAddTarjeta_Level_DetailSdt_Sdtsugerenciabusqueda_SetNull() {
        this.f12119p = null;
    }

    public void setgxTv_SdtSDSaldoAddTarjeta_Level_DetailSdt_Time(String str) {
        this.f12104a = (byte) 0;
        this.f12108e = str;
    }

    public void setgxTv_SdtSDSaldoAddTarjeta_Level_DetailSdt_Totalarticulos(int i10) {
        this.f12104a = (byte) 0;
        this.f12107d = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDSaldoAddTarjeta_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f12119p != null) {
            this.f12119p.e0(kVar, "Sdtsugerenciabusqueda", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f12107d, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pagina", this.f12114k);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.f12115l);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f12116m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Auxpagina", this.f12117n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Cuentamonedero", this.f12118o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Time", this.f12108e);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f12109f);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f12110g);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDSaldoAddTarjeta_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDSaldoAddTarjeta_Level_DetailSdt");
        this.f12119p = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDSaldoAddTarjeta_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDSaldoAddTarjeta_Level_DetailSdt");
        this.f12119p = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.f12119p;
        if (pVar != null) {
            AddObjectProperty("Sdtsugerenciabusqueda", pVar, false, false);
        }
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f12107d), false, false);
        AddObjectProperty("Pagina", this.f12114k, false, false);
        AddObjectProperty("Campobusqueda", this.f12115l, false, false);
        AddObjectProperty("Formatoseleccionado", this.f12116m, false, false);
        AddObjectProperty("Auxpagina", this.f12117n, false, false);
        AddObjectProperty("Cuentamonedero", this.f12118o, false, false);
        AddObjectProperty("Time", this.f12108e, false, false);
        AddObjectProperty("Pgmname", this.f12109f, false, false);
        AddObjectProperty("Gxdynprop", this.f12110g, false, false);
    }
}
