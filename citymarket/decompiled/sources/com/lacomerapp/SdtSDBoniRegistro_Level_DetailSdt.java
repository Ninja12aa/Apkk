package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDBoniRegistro_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: w, reason: collision with root package name */
    private static HashMap f10964w = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10965a;

    /* renamed from: b, reason: collision with root package name */
    protected short f10966b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10967c;

    /* renamed from: d, reason: collision with root package name */
    protected int f10968d;

    /* renamed from: e, reason: collision with root package name */
    protected int f10969e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f10970f;

    /* renamed from: g, reason: collision with root package name */
    protected String f10971g;

    /* renamed from: h, reason: collision with root package name */
    protected String f10972h;

    /* renamed from: i, reason: collision with root package name */
    protected String f10973i;

    /* renamed from: j, reason: collision with root package name */
    protected String f10974j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f10975k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f10976l;

    /* renamed from: m, reason: collision with root package name */
    protected String f10977m;

    /* renamed from: n, reason: collision with root package name */
    protected String f10978n;

    /* renamed from: o, reason: collision with root package name */
    protected String f10979o;

    /* renamed from: p, reason: collision with root package name */
    protected String f10980p;

    /* renamed from: q, reason: collision with root package name */
    protected String f10981q;

    /* renamed from: r, reason: collision with root package name */
    protected String f10982r;

    /* renamed from: s, reason: collision with root package name */
    protected String f10983s;

    /* renamed from: t, reason: collision with root package name */
    protected String f10984t;

    /* renamed from: u, reason: collision with root package name */
    protected String f10985u;

    /* renamed from: v, reason: collision with root package name */
    protected h2.p f10986v;

    public SdtSDBoniRegistro_Level_DetailSdt() {
        this(new u0(SdtSDBoniRegistro_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10964w.get(str);
    }

    public String getgxTv_SdtSDBoniRegistro_Level_DetailSdt_Campobusqueda() {
        return this.f10982r;
    }

    @k0
    public String getgxTv_SdtSDBoniRegistro_Level_DetailSdt_Flechaseleccion() {
        return this.f10985u;
    }

    public String getgxTv_SdtSDBoniRegistro_Level_DetailSdt_Flechaseleccion_gxi() {
        return this.f10978n;
    }

    public String getgxTv_SdtSDBoniRegistro_Level_DetailSdt_Formatoseleccionado() {
        return this.f10984t;
    }

    public String getgxTv_SdtSDBoniRegistro_Level_DetailSdt_Gxdynprop() {
        return this.f10973i;
    }

    public BigDecimal getgxTv_SdtSDBoniRegistro_Level_DetailSdt_Importetotal() {
        return this.f10970f;
    }

    public String getgxTv_SdtSDBoniRegistro_Level_DetailSdt_Menuseccion() {
        return this.f10983s;
    }

    public String getgxTv_SdtSDBoniRegistro_Level_DetailSdt_P_correo() {
        return this.f10981q;
    }

    public String getgxTv_SdtSDBoniRegistro_Level_DetailSdt_P_numero() {
        return this.f10980p;
    }

    public String getgxTv_SdtSDBoniRegistro_Level_DetailSdt_Pgmname() {
        return this.f10972h;
    }

    public h2.p getgxTv_SdtSDBoniRegistro_Level_DetailSdt_Sdtsugerenciabusqueda() {
        if (this.f10986v == null) {
            this.f10986v = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f10965a = (byte) 0;
        return this.f10986v;
    }

    public boolean getgxTv_SdtSDBoniRegistro_Level_DetailSdt_Sdtsugerenciabusqueda_IsNull() {
        return this.f10986v == null;
    }

    public String getgxTv_SdtSDBoniRegistro_Level_DetailSdt_Sucursalnombre() {
        return this.f10977m;
    }

    public String getgxTv_SdtSDBoniRegistro_Level_DetailSdt_Time() {
        return this.f10971g;
    }

    public int getgxTv_SdtSDBoniRegistro_Level_DetailSdt_Timercarrito() {
        return this.f10969e;
    }

    public String getgxTv_SdtSDBoniRegistro_Level_DetailSdt_Titulo() {
        return this.f10979o;
    }

    public int getgxTv_SdtSDBoniRegistro_Level_DetailSdt_Totalarticulos() {
        return this.f10968d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f10976l = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10965a = (byte) 1;
        this.f10977m = "";
        this.f10985u = "";
        this.f10978n = "";
        this.f10970f = h2.k.f28513a;
        this.f10979o = "";
        this.f10980p = "";
        this.f10981q = "";
        this.f10982r = "";
        this.f10983s = "";
        this.f10984t = "";
        this.f10971g = "";
        this.f10972h = "";
        this.f10973i = "";
        this.f10974j = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10976l = false;
        this.f10974j = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10967c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10974j) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10966b = (short) 0;
                this.f10975k = false;
                if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                    if (this.f10986v == null) {
                        this.f10986v = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f10986v.S(jVar, "Sdtsugerenciabusqueda");
                    }
                    this.f10975k = true;
                    if (t02 > 0) {
                        this.f10966b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f10968d = (int) getnumericvalue(jVar.m0());
                    this.f10975k = true;
                    if (t02 > 0) {
                        this.f10966b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalnombre")) {
                    this.f10977m = jVar.m0();
                    this.f10975k = true;
                    if (t02 > 0) {
                        this.f10966b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion")) {
                    this.f10985u = jVar.m0();
                    this.f10975k = true;
                    if (t02 > 0) {
                        this.f10966b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion_GXI")) {
                    this.f10978n = jVar.m0();
                    this.f10975k = true;
                    if (t02 > 0) {
                        this.f10966b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Importetotal")) {
                    this.f10970f = h2.k.f(jVar.m0());
                    this.f10975k = true;
                    if (t02 > 0) {
                        this.f10966b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.f10979o = jVar.m0();
                    this.f10975k = true;
                    if (t02 > 0) {
                        this.f10966b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "P_numero")) {
                    this.f10980p = jVar.m0();
                    this.f10975k = true;
                    if (t02 > 0) {
                        this.f10966b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "P_correo")) {
                    this.f10981q = jVar.m0();
                    this.f10975k = true;
                    if (t02 > 0) {
                        this.f10966b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.f10982r = jVar.m0();
                    this.f10975k = true;
                    if (t02 > 0) {
                        this.f10966b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timercarrito")) {
                    this.f10969e = (int) getnumericvalue(jVar.m0());
                    this.f10975k = true;
                    if (t02 > 0) {
                        this.f10966b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Menuseccion")) {
                    this.f10983s = jVar.m0();
                    this.f10975k = true;
                    if (t02 > 0) {
                        this.f10966b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f10984t = jVar.m0();
                    this.f10975k = true;
                    if (t02 > 0) {
                        this.f10966b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Time")) {
                    this.f10971g = jVar.m0();
                    this.f10975k = true;
                    if (t02 > 0) {
                        this.f10966b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f10972h = jVar.m0();
                    this.f10975k = true;
                    if (t02 > 0) {
                        this.f10966b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f10973i = jVar.m0();
                    this.f10975k = true;
                    if (t02 > 0) {
                        this.f10966b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10975k) {
                    this.f10966b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10967c = (short) (this.f10967c + 1);
                if (this.f10966b == 0 || this.f10976l) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10974j);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10967c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.e f10 = b2.a.f5233a.f();
        if (this.f10986v != null) {
            for (int i10 = 0; i10 < this.f10986v.size(); i10++) {
                SdtSDTSugerenciaBusqueda sdtSDTSugerenciaBusqueda = (SdtSDTSugerenciaBusqueda) this.f10986v.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTSugerenciaBusqueda", dVar, f10);
                sdtSDTSugerenciaBusqueda.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtsugerenciabusqueda", f10);
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f10968d, 8, 0)));
        dVar.b("Sucursalnombre", d0.trim(this.f10977m));
        String str = this.f10985u;
        dVar.b("Flechaseleccion", (str == null || str.length() != 0) ? d0.trim(this.f10985u) : h2.r.b(this.f10978n));
        dVar.b("Importetotal", d0.trim(d0.str(this.f10970f, 12, 2)));
        dVar.b("Titulo", d0.trim(this.f10979o));
        dVar.b("P_numero", d0.trim(this.f10980p));
        dVar.b("P_correo", d0.trim(this.f10981q));
        dVar.b("Campobusqueda", d0.trim(this.f10982r));
        dVar.b("Timercarrito", d0.trim(d0.str(this.f10969e, 6, 0)));
        dVar.b("Menuseccion", d0.trim(this.f10983s));
        dVar.b("Formatoseleccionado", d0.trim(this.f10984t));
        dVar.b("Time", d0.trim(this.f10971g));
        dVar.b("Pgmname", d0.trim(this.f10972h));
        dVar.b("Gxdynprop", d0.trim(this.f10973i));
    }

    public void setgxTv_SdtSDBoniRegistro_Level_DetailSdt_Campobusqueda(String str) {
        this.f10965a = (byte) 0;
        this.f10982r = str;
    }

    public void setgxTv_SdtSDBoniRegistro_Level_DetailSdt_Flechaseleccion(String str) {
        this.f10965a = (byte) 0;
        this.f10985u = str;
    }

    public void setgxTv_SdtSDBoniRegistro_Level_DetailSdt_Flechaseleccion_gxi(String str) {
        this.f10965a = (byte) 0;
        this.f10978n = str;
    }

    public void setgxTv_SdtSDBoniRegistro_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f10965a = (byte) 0;
        this.f10984t = str;
    }

    public void setgxTv_SdtSDBoniRegistro_Level_DetailSdt_Gxdynprop(String str) {
        this.f10965a = (byte) 0;
        this.f10973i = str;
    }

    public void setgxTv_SdtSDBoniRegistro_Level_DetailSdt_Importetotal(BigDecimal bigDecimal) {
        this.f10965a = (byte) 0;
        this.f10970f = bigDecimal;
    }

    public void setgxTv_SdtSDBoniRegistro_Level_DetailSdt_Menuseccion(String str) {
        this.f10965a = (byte) 0;
        this.f10983s = str;
    }

    public void setgxTv_SdtSDBoniRegistro_Level_DetailSdt_P_correo(String str) {
        this.f10965a = (byte) 0;
        this.f10981q = str;
    }

    public void setgxTv_SdtSDBoniRegistro_Level_DetailSdt_P_numero(String str) {
        this.f10965a = (byte) 0;
        this.f10980p = str;
    }

    public void setgxTv_SdtSDBoniRegistro_Level_DetailSdt_Pgmname(String str) {
        this.f10965a = (byte) 0;
        this.f10972h = str;
    }

    public void setgxTv_SdtSDBoniRegistro_Level_DetailSdt_Sdtsugerenciabusqueda(h2.p pVar) {
        this.f10965a = (byte) 0;
        this.f10986v = pVar;
    }

    public void setgxTv_SdtSDBoniRegistro_Level_DetailSdt_Sdtsugerenciabusqueda_SetNull() {
        this.f10986v = null;
    }

    public void setgxTv_SdtSDBoniRegistro_Level_DetailSdt_Sucursalnombre(String str) {
        this.f10965a = (byte) 0;
        this.f10977m = str;
    }

    public void setgxTv_SdtSDBoniRegistro_Level_DetailSdt_Time(String str) {
        this.f10965a = (byte) 0;
        this.f10971g = str;
    }

    public void setgxTv_SdtSDBoniRegistro_Level_DetailSdt_Timercarrito(int i10) {
        this.f10965a = (byte) 0;
        this.f10969e = i10;
    }

    public void setgxTv_SdtSDBoniRegistro_Level_DetailSdt_Titulo(String str) {
        this.f10965a = (byte) 0;
        this.f10979o = str;
    }

    public void setgxTv_SdtSDBoniRegistro_Level_DetailSdt_Totalarticulos(int i10) {
        this.f10965a = (byte) 0;
        this.f10968d = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDBoniRegistro_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f10986v != null) {
            this.f10986v.e0(kVar, "Sdtsugerenciabusqueda", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f10968d, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalnombre", this.f10977m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion", this.f10985u);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion_GXI", this.f10978n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Importetotal", d0.trim(d0.strNoRound(this.f10970f, 12, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Titulo", this.f10979o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("P_numero", this.f10980p);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("P_correo", this.f10981q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.f10982r);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timercarrito", d0.trim(d0.str(this.f10969e, 6, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Menuseccion", this.f10983s);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f10984t);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Time", this.f10971g);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f10972h);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f10973i);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDBoniRegistro_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDBoniRegistro_Level_DetailSdt");
        this.f10986v = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDBoniRegistro_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDBoniRegistro_Level_DetailSdt");
        this.f10986v = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.f10986v;
        if (pVar != null) {
            AddObjectProperty("Sdtsugerenciabusqueda", pVar, false, false);
        }
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f10968d), false, false);
        AddObjectProperty("Sucursalnombre", this.f10977m, false, false);
        AddObjectProperty("Flechaseleccion", this.f10985u, false, false);
        AddObjectProperty("Flechaseleccion_GXI", this.f10978n, false, false);
        AddObjectProperty("Importetotal", this.f10970f, false, false);
        AddObjectProperty("Titulo", this.f10979o, false, false);
        AddObjectProperty("P_numero", this.f10980p, false, false);
        AddObjectProperty("P_correo", this.f10981q, false, false);
        AddObjectProperty("Campobusqueda", this.f10982r, false, false);
        AddObjectProperty("Timercarrito", Integer.valueOf(this.f10969e), false, false);
        AddObjectProperty("Menuseccion", this.f10983s, false, false);
        AddObjectProperty("Formatoseleccionado", this.f10984t, false, false);
        AddObjectProperty("Time", this.f10971g, false, false);
        AddObjectProperty("Pgmname", this.f10972h, false, false);
        AddObjectProperty("Gxdynprop", this.f10973i, false, false);
    }
}
