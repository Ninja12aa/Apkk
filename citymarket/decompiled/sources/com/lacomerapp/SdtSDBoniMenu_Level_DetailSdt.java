package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDBoniMenu_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: u, reason: collision with root package name */
    private static HashMap f10943u = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10944a;

    /* renamed from: b, reason: collision with root package name */
    protected short f10945b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10946c;

    /* renamed from: d, reason: collision with root package name */
    protected int f10947d;

    /* renamed from: e, reason: collision with root package name */
    protected int f10948e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f10949f;

    /* renamed from: g, reason: collision with root package name */
    protected String f10950g;

    /* renamed from: h, reason: collision with root package name */
    protected String f10951h;

    /* renamed from: i, reason: collision with root package name */
    protected String f10952i;

    /* renamed from: j, reason: collision with root package name */
    protected String f10953j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f10954k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f10955l;

    /* renamed from: m, reason: collision with root package name */
    protected String f10956m;

    /* renamed from: n, reason: collision with root package name */
    protected String f10957n;

    /* renamed from: o, reason: collision with root package name */
    protected String f10958o;

    /* renamed from: p, reason: collision with root package name */
    protected String f10959p;

    /* renamed from: q, reason: collision with root package name */
    protected String f10960q;

    /* renamed from: r, reason: collision with root package name */
    protected String f10961r;

    /* renamed from: s, reason: collision with root package name */
    protected String f10962s;

    /* renamed from: t, reason: collision with root package name */
    protected h2.p f10963t;

    public SdtSDBoniMenu_Level_DetailSdt() {
        this(new u0(SdtSDBoniMenu_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10943u.get(str);
    }

    public String getgxTv_SdtSDBoniMenu_Level_DetailSdt_Campobusqueda() {
        return this.f10959p;
    }

    @k0
    public String getgxTv_SdtSDBoniMenu_Level_DetailSdt_Flechaseleccion() {
        return this.f10962s;
    }

    public String getgxTv_SdtSDBoniMenu_Level_DetailSdt_Flechaseleccion_gxi() {
        return this.f10957n;
    }

    public String getgxTv_SdtSDBoniMenu_Level_DetailSdt_Formatoseleccionado() {
        return this.f10961r;
    }

    public String getgxTv_SdtSDBoniMenu_Level_DetailSdt_Gxdynprop() {
        return this.f10952i;
    }

    public BigDecimal getgxTv_SdtSDBoniMenu_Level_DetailSdt_Importetotal() {
        return this.f10949f;
    }

    public String getgxTv_SdtSDBoniMenu_Level_DetailSdt_Menuseccion() {
        return this.f10960q;
    }

    public String getgxTv_SdtSDBoniMenu_Level_DetailSdt_Pgmname() {
        return this.f10951h;
    }

    public h2.p getgxTv_SdtSDBoniMenu_Level_DetailSdt_Sdtsugerenciabusqueda() {
        if (this.f10963t == null) {
            this.f10963t = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f10944a = (byte) 0;
        return this.f10963t;
    }

    public boolean getgxTv_SdtSDBoniMenu_Level_DetailSdt_Sdtsugerenciabusqueda_IsNull() {
        return this.f10963t == null;
    }

    public String getgxTv_SdtSDBoniMenu_Level_DetailSdt_Sucursalnombre() {
        return this.f10956m;
    }

    public String getgxTv_SdtSDBoniMenu_Level_DetailSdt_Time() {
        return this.f10950g;
    }

    public int getgxTv_SdtSDBoniMenu_Level_DetailSdt_Timercarrito() {
        return this.f10948e;
    }

    public String getgxTv_SdtSDBoniMenu_Level_DetailSdt_Titulo() {
        return this.f10958o;
    }

    public int getgxTv_SdtSDBoniMenu_Level_DetailSdt_Totalarticulos() {
        return this.f10947d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f10955l = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10944a = (byte) 1;
        this.f10956m = "";
        this.f10962s = "";
        this.f10957n = "";
        this.f10949f = h2.k.f28513a;
        this.f10958o = "";
        this.f10959p = "";
        this.f10960q = "";
        this.f10961r = "";
        this.f10950g = "";
        this.f10951h = "";
        this.f10952i = "";
        this.f10953j = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10955l = false;
        this.f10953j = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10946c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10953j) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10945b = (short) 0;
                this.f10954k = false;
                if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                    if (this.f10963t == null) {
                        this.f10963t = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f10963t.S(jVar, "Sdtsugerenciabusqueda");
                    }
                    this.f10954k = true;
                    if (t02 > 0) {
                        this.f10945b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f10947d = (int) getnumericvalue(jVar.m0());
                    this.f10954k = true;
                    if (t02 > 0) {
                        this.f10945b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalnombre")) {
                    this.f10956m = jVar.m0();
                    this.f10954k = true;
                    if (t02 > 0) {
                        this.f10945b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion")) {
                    this.f10962s = jVar.m0();
                    this.f10954k = true;
                    if (t02 > 0) {
                        this.f10945b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion_GXI")) {
                    this.f10957n = jVar.m0();
                    this.f10954k = true;
                    if (t02 > 0) {
                        this.f10945b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Importetotal")) {
                    this.f10949f = h2.k.f(jVar.m0());
                    this.f10954k = true;
                    if (t02 > 0) {
                        this.f10945b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.f10958o = jVar.m0();
                    this.f10954k = true;
                    if (t02 > 0) {
                        this.f10945b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.f10959p = jVar.m0();
                    this.f10954k = true;
                    if (t02 > 0) {
                        this.f10945b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timercarrito")) {
                    this.f10948e = (int) getnumericvalue(jVar.m0());
                    this.f10954k = true;
                    if (t02 > 0) {
                        this.f10945b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Menuseccion")) {
                    this.f10960q = jVar.m0();
                    this.f10954k = true;
                    if (t02 > 0) {
                        this.f10945b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f10961r = jVar.m0();
                    this.f10954k = true;
                    if (t02 > 0) {
                        this.f10945b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Time")) {
                    this.f10950g = jVar.m0();
                    this.f10954k = true;
                    if (t02 > 0) {
                        this.f10945b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f10951h = jVar.m0();
                    this.f10954k = true;
                    if (t02 > 0) {
                        this.f10945b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f10952i = jVar.m0();
                    this.f10954k = true;
                    if (t02 > 0) {
                        this.f10945b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10954k) {
                    this.f10945b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10946c = (short) (this.f10946c + 1);
                if (this.f10945b == 0 || this.f10955l) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10953j);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10946c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.e f10 = b2.a.f5233a.f();
        if (this.f10963t != null) {
            for (int i10 = 0; i10 < this.f10963t.size(); i10++) {
                SdtSDTSugerenciaBusqueda sdtSDTSugerenciaBusqueda = (SdtSDTSugerenciaBusqueda) this.f10963t.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTSugerenciaBusqueda", dVar, f10);
                sdtSDTSugerenciaBusqueda.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtsugerenciabusqueda", f10);
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f10947d, 8, 0)));
        dVar.b("Sucursalnombre", d0.trim(this.f10956m));
        String str = this.f10962s;
        dVar.b("Flechaseleccion", (str == null || str.length() != 0) ? d0.trim(this.f10962s) : h2.r.b(this.f10957n));
        dVar.b("Importetotal", d0.trim(d0.str(this.f10949f, 12, 2)));
        dVar.b("Titulo", d0.trim(this.f10958o));
        dVar.b("Campobusqueda", d0.trim(this.f10959p));
        dVar.b("Timercarrito", d0.trim(d0.str(this.f10948e, 6, 0)));
        dVar.b("Menuseccion", d0.trim(this.f10960q));
        dVar.b("Formatoseleccionado", d0.trim(this.f10961r));
        dVar.b("Time", d0.trim(this.f10950g));
        dVar.b("Pgmname", d0.trim(this.f10951h));
        dVar.b("Gxdynprop", d0.trim(this.f10952i));
    }

    public void setgxTv_SdtSDBoniMenu_Level_DetailSdt_Campobusqueda(String str) {
        this.f10944a = (byte) 0;
        this.f10959p = str;
    }

    public void setgxTv_SdtSDBoniMenu_Level_DetailSdt_Flechaseleccion(String str) {
        this.f10944a = (byte) 0;
        this.f10962s = str;
    }

    public void setgxTv_SdtSDBoniMenu_Level_DetailSdt_Flechaseleccion_gxi(String str) {
        this.f10944a = (byte) 0;
        this.f10957n = str;
    }

    public void setgxTv_SdtSDBoniMenu_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f10944a = (byte) 0;
        this.f10961r = str;
    }

    public void setgxTv_SdtSDBoniMenu_Level_DetailSdt_Gxdynprop(String str) {
        this.f10944a = (byte) 0;
        this.f10952i = str;
    }

    public void setgxTv_SdtSDBoniMenu_Level_DetailSdt_Importetotal(BigDecimal bigDecimal) {
        this.f10944a = (byte) 0;
        this.f10949f = bigDecimal;
    }

    public void setgxTv_SdtSDBoniMenu_Level_DetailSdt_Menuseccion(String str) {
        this.f10944a = (byte) 0;
        this.f10960q = str;
    }

    public void setgxTv_SdtSDBoniMenu_Level_DetailSdt_Pgmname(String str) {
        this.f10944a = (byte) 0;
        this.f10951h = str;
    }

    public void setgxTv_SdtSDBoniMenu_Level_DetailSdt_Sdtsugerenciabusqueda(h2.p pVar) {
        this.f10944a = (byte) 0;
        this.f10963t = pVar;
    }

    public void setgxTv_SdtSDBoniMenu_Level_DetailSdt_Sdtsugerenciabusqueda_SetNull() {
        this.f10963t = null;
    }

    public void setgxTv_SdtSDBoniMenu_Level_DetailSdt_Sucursalnombre(String str) {
        this.f10944a = (byte) 0;
        this.f10956m = str;
    }

    public void setgxTv_SdtSDBoniMenu_Level_DetailSdt_Time(String str) {
        this.f10944a = (byte) 0;
        this.f10950g = str;
    }

    public void setgxTv_SdtSDBoniMenu_Level_DetailSdt_Timercarrito(int i10) {
        this.f10944a = (byte) 0;
        this.f10948e = i10;
    }

    public void setgxTv_SdtSDBoniMenu_Level_DetailSdt_Titulo(String str) {
        this.f10944a = (byte) 0;
        this.f10958o = str;
    }

    public void setgxTv_SdtSDBoniMenu_Level_DetailSdt_Totalarticulos(int i10) {
        this.f10944a = (byte) 0;
        this.f10947d = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDBoniMenu_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f10963t != null) {
            this.f10963t.e0(kVar, "Sdtsugerenciabusqueda", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f10947d, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalnombre", this.f10956m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion", this.f10962s);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion_GXI", this.f10957n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Importetotal", d0.trim(d0.strNoRound(this.f10949f, 12, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Titulo", this.f10958o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.f10959p);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timercarrito", d0.trim(d0.str(this.f10948e, 6, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Menuseccion", this.f10960q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f10961r);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Time", this.f10950g);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f10951h);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f10952i);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDBoniMenu_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDBoniMenu_Level_DetailSdt");
        this.f10963t = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDBoniMenu_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDBoniMenu_Level_DetailSdt");
        this.f10963t = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.f10963t;
        if (pVar != null) {
            AddObjectProperty("Sdtsugerenciabusqueda", pVar, false, false);
        }
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f10947d), false, false);
        AddObjectProperty("Sucursalnombre", this.f10956m, false, false);
        AddObjectProperty("Flechaseleccion", this.f10962s, false, false);
        AddObjectProperty("Flechaseleccion_GXI", this.f10957n, false, false);
        AddObjectProperty("Importetotal", this.f10949f, false, false);
        AddObjectProperty("Titulo", this.f10958o, false, false);
        AddObjectProperty("Campobusqueda", this.f10959p, false, false);
        AddObjectProperty("Timercarrito", Integer.valueOf(this.f10948e), false, false);
        AddObjectProperty("Menuseccion", this.f10960q, false, false);
        AddObjectProperty("Formatoseleccionado", this.f10961r, false, false);
        AddObjectProperty("Time", this.f10950g, false, false);
        AddObjectProperty("Pgmname", this.f10951h, false, false);
        AddObjectProperty("Gxdynprop", this.f10952i, false, false);
    }
}
