package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDCuerpoPromo_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: v, reason: collision with root package name */
    private static HashMap f11143v = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f11144a;

    /* renamed from: b, reason: collision with root package name */
    protected short f11145b;

    /* renamed from: c, reason: collision with root package name */
    protected short f11146c;

    /* renamed from: d, reason: collision with root package name */
    protected short f11147d;

    /* renamed from: e, reason: collision with root package name */
    protected short f11148e;

    /* renamed from: f, reason: collision with root package name */
    protected short f11149f;

    /* renamed from: g, reason: collision with root package name */
    protected short f11150g;

    /* renamed from: h, reason: collision with root package name */
    protected long f11151h;

    /* renamed from: i, reason: collision with root package name */
    protected long f11152i;

    /* renamed from: j, reason: collision with root package name */
    protected String f11153j;

    /* renamed from: k, reason: collision with root package name */
    protected String f11154k;

    /* renamed from: l, reason: collision with root package name */
    protected String f11155l;

    /* renamed from: m, reason: collision with root package name */
    protected String f11156m;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f11157n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f11158o;

    /* renamed from: p, reason: collision with root package name */
    protected String f11159p;

    /* renamed from: q, reason: collision with root package name */
    protected String f11160q;

    /* renamed from: r, reason: collision with root package name */
    protected String f11161r;

    /* renamed from: s, reason: collision with root package name */
    protected String f11162s;

    /* renamed from: t, reason: collision with root package name */
    protected h2.p f11163t;

    /* renamed from: u, reason: collision with root package name */
    protected h2.p f11164u;

    public SdtSDCuerpoPromo_Level_DetailSdt() {
        this(new u0(SdtSDCuerpoPromo_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f11143v.get(str);
    }

    public String getgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Carritoartobs() {
        return this.f11160q;
    }

    public long getgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Carritoid() {
        return this.f11151h;
    }

    public String getgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Formatoseleccionado() {
        return this.f11161r;
    }

    public String getgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Gxdynprop() {
        return this.f11155l;
    }

    public String getgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Gxprops_sdtproductos() {
        return this.f11153j;
    }

    public String getgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Msgv() {
        return this.f11162s;
    }

    public short getgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Paginabusqueda() {
        return this.f11148e;
    }

    public long getgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Pasilloseleccionadoid() {
        return this.f11152i;
    }

    public h2.p getgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Sdtpaginas() {
        if (this.f11163t == null) {
            this.f11163t = new h2.p(SdtSDTPaginaVar.class, "SDTPaginaVar", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f11144a = (byte) 0;
        return this.f11163t;
    }

    public boolean getgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Sdtpaginas_IsNull() {
        return this.f11163t == null;
    }

    public h2.p getgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Sdtproductos() {
        if (this.f11164u == null) {
            this.f11164u = new h2.p(SdtSDTProducto.class, "SDTProducto", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f11144a = (byte) 0;
        return this.f11164u;
    }

    public boolean getgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Sdtproductos_IsNull() {
        return this.f11164u == null;
    }

    public short getgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Tiempo() {
        return this.f11145b;
    }

    public String getgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Time() {
        return this.f11154k;
    }

    public short getgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Timer() {
        return this.f11146c;
    }

    public short getgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Timeragregado() {
        return this.f11147d;
    }

    public String getgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Ver() {
        return this.f11159p;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f11158o = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f11153j = "";
        this.f11144a = (byte) 1;
        this.f11159p = "";
        this.f11160q = "";
        this.f11154k = "";
        this.f11161r = "";
        this.f11162s = "";
        this.f11155l = "";
        this.f11156m = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f11158o = false;
        this.f11156m = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f11150g = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f11156m) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f11149f = (short) 0;
                this.f11157n = false;
                if (d0.strcmp2(jVar.h0(), "Gxprops_sdtproductos")) {
                    this.f11153j = jVar.m0();
                    this.f11157n = true;
                    if (t02 > 0) {
                        this.f11149f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sdtpaginas")) {
                    if (this.f11163t == null) {
                        this.f11163t = new h2.p(SdtSDTPaginaVar.class, "SDTPaginaVar", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f11163t.S(jVar, "Sdtpaginas");
                    }
                    this.f11157n = true;
                    if (t02 > 0) {
                        this.f11149f = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtpaginas")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Sdtproductos")) {
                    if (this.f11164u == null) {
                        this.f11164u = new h2.p(SdtSDTProducto.class, "SDTProducto", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f11164u.S(jVar, "Sdtproductos");
                    }
                    this.f11157n = true;
                    if (t02 > 0) {
                        this.f11149f = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtproductos")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Tiempo")) {
                    this.f11145b = (short) getnumericvalue(jVar.m0());
                    this.f11157n = true;
                    if (t02 > 0) {
                        this.f11149f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Ver")) {
                    this.f11159p = jVar.m0();
                    this.f11157n = true;
                    if (t02 > 0) {
                        this.f11149f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timer")) {
                    this.f11146c = (short) getnumericvalue(jVar.m0());
                    this.f11157n = true;
                    if (t02 > 0) {
                        this.f11149f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Carritoartobs")) {
                    this.f11160q = jVar.m0();
                    this.f11157n = true;
                    if (t02 > 0) {
                        this.f11149f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timeragregado")) {
                    this.f11147d = (short) getnumericvalue(jVar.m0());
                    this.f11157n = true;
                    if (t02 > 0) {
                        this.f11149f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Time")) {
                    this.f11154k = jVar.m0();
                    this.f11157n = true;
                    if (t02 > 0) {
                        this.f11149f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f11161r = jVar.m0();
                    this.f11157n = true;
                    if (t02 > 0) {
                        this.f11149f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Carritoid")) {
                    this.f11151h = getnumericvalue(jVar.m0());
                    this.f11157n = true;
                    if (t02 > 0) {
                        this.f11149f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Msgv")) {
                    this.f11162s = jVar.m0();
                    this.f11157n = true;
                    if (t02 > 0) {
                        this.f11149f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Paginabusqueda")) {
                    this.f11148e = (short) getnumericvalue(jVar.m0());
                    this.f11157n = true;
                    if (t02 > 0) {
                        this.f11149f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pasilloseleccionadoid")) {
                    this.f11152i = getnumericvalue(jVar.m0());
                    this.f11157n = true;
                    if (t02 > 0) {
                        this.f11149f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f11155l = jVar.m0();
                    this.f11157n = true;
                    if (t02 > 0) {
                        this.f11149f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f11157n) {
                    this.f11149f = (short) 1;
                    t02 = jVar.t0();
                }
                this.f11150g = (short) (this.f11150g + 1);
                if (this.f11149f == 0 || this.f11158o) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f11156m);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f11150g * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Gxprops_sdtproductos", d0.trim(this.f11153j));
        b2.e f10 = b2.a.f5233a.f();
        if (this.f11163t != null) {
            for (int i10 = 0; i10 < this.f11163t.size(); i10++) {
                SdtSDTPaginaVar sdtSDTPaginaVar = (SdtSDTPaginaVar) this.f11163t.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTPaginaVar", dVar, f10);
                sdtSDTPaginaVar.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtpaginas", f10);
        b2.e f11 = b2.a.f5233a.f();
        if (this.f11164u != null) {
            for (int i11 = 0; i11 < this.f11164u.size(); i11++) {
                SdtSDTProducto sdtSDTProducto = (SdtSDTProducto) this.f11164u.elementAt(i11);
                b2.d b11 = b2.a.f5233a.b("", "SDTProducto", dVar, f11);
                sdtSDTProducto.sdttoentity(b11);
                f11.l(b11);
            }
        }
        dVar.b("Sdtproductos", f11);
        dVar.b("Tiempo", d0.trim(d0.str(this.f11145b, 4, 0)));
        dVar.b("Ver", d0.trim(this.f11159p));
        dVar.b("Timer", d0.trim(d0.str(this.f11146c, 4, 0)));
        dVar.b("Carritoartobs", d0.trim(this.f11160q));
        dVar.b("Timeragregado", d0.trim(d0.str(this.f11147d, 4, 0)));
        dVar.b("Time", d0.trim(this.f11154k));
        dVar.b("Formatoseleccionado", d0.trim(this.f11161r));
        dVar.b("Carritoid", d0.trim(d0.str(this.f11151h, 14, 0)));
        dVar.b("Msgv", d0.trim(this.f11162s));
        dVar.b("Paginabusqueda", d0.trim(d0.str(this.f11148e, 4, 0)));
        dVar.b("Pasilloseleccionadoid", d0.trim(d0.str(this.f11152i, 10, 0)));
        dVar.b("Gxdynprop", d0.trim(this.f11155l));
    }

    public void setgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Carritoartobs(String str) {
        this.f11144a = (byte) 0;
        this.f11160q = str;
    }

    public void setgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Carritoid(long j10) {
        this.f11144a = (byte) 0;
        this.f11151h = j10;
    }

    public void setgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f11144a = (byte) 0;
        this.f11161r = str;
    }

    public void setgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Gxdynprop(String str) {
        this.f11144a = (byte) 0;
        this.f11155l = str;
    }

    public void setgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Gxprops_sdtproductos(String str) {
        this.f11144a = (byte) 0;
        this.f11153j = str;
    }

    public void setgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Msgv(String str) {
        this.f11144a = (byte) 0;
        this.f11162s = str;
    }

    public void setgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Paginabusqueda(short s10) {
        this.f11144a = (byte) 0;
        this.f11148e = s10;
    }

    public void setgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Pasilloseleccionadoid(long j10) {
        this.f11144a = (byte) 0;
        this.f11152i = j10;
    }

    public void setgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Sdtpaginas(h2.p pVar) {
        this.f11144a = (byte) 0;
        this.f11163t = pVar;
    }

    public void setgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Sdtpaginas_SetNull() {
        this.f11163t = null;
    }

    public void setgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Sdtproductos(h2.p pVar) {
        this.f11144a = (byte) 0;
        this.f11164u = pVar;
    }

    public void setgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Sdtproductos_SetNull() {
        this.f11164u = null;
    }

    public void setgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Tiempo(short s10) {
        this.f11144a = (byte) 0;
        this.f11145b = s10;
    }

    public void setgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Time(String str) {
        this.f11144a = (byte) 0;
        this.f11154k = str;
    }

    public void setgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Timer(short s10) {
        this.f11144a = (byte) 0;
        this.f11146c = s10;
    }

    public void setgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Timeragregado(short s10) {
        this.f11144a = (byte) 0;
        this.f11147d = s10;
    }

    public void setgxTv_SdtSDCuerpoPromo_Level_DetailSdt_Ver(String str) {
        this.f11144a = (byte) 0;
        this.f11159p = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDCuerpoPromo_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Gxprops_sdtproductos", this.f11153j);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        if (this.f11163t != null) {
            this.f11163t.e0(kVar, "Sdtpaginas", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        if (this.f11164u != null) {
            this.f11164u.e0(kVar, "Sdtproductos", d0.strcmp(str2, "http://tempuri.org/") != 0 ? "http://tempuri.org/" : "[*:nosend]http://tempuri.org/", z10);
        }
        kVar.s("Tiempo", d0.trim(d0.str(this.f11145b, 4, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Ver", this.f11159p);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timer", d0.trim(d0.str(this.f11146c, 4, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Carritoartobs", this.f11160q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timeragregado", d0.trim(d0.str(this.f11147d, 4, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Time", this.f11154k);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f11161r);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Carritoid", d0.trim(d0.str(this.f11151h, 14, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Msgv", this.f11162s);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Paginabusqueda", d0.trim(d0.str(this.f11148e, 4, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pasilloseleccionadoid", d0.trim(d0.str(this.f11152i, 10, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f11155l);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDCuerpoPromo_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDCuerpoPromo_Level_DetailSdt");
        this.f11163t = null;
        this.f11164u = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDCuerpoPromo_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDCuerpoPromo_Level_DetailSdt");
        this.f11163t = null;
        this.f11164u = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Gxprops_sdtproductos", this.f11153j, false, false);
        h2.p pVar = this.f11163t;
        if (pVar != null) {
            AddObjectProperty("Sdtpaginas", pVar, false, false);
        }
        h2.p pVar2 = this.f11164u;
        if (pVar2 != null) {
            AddObjectProperty("Sdtproductos", pVar2, false, false);
        }
        AddObjectProperty("Tiempo", Short.valueOf(this.f11145b), false, false);
        AddObjectProperty("Ver", this.f11159p, false, false);
        AddObjectProperty("Timer", Short.valueOf(this.f11146c), false, false);
        AddObjectProperty("Carritoartobs", this.f11160q, false, false);
        AddObjectProperty("Timeragregado", Short.valueOf(this.f11147d), false, false);
        AddObjectProperty("Time", this.f11154k, false, false);
        AddObjectProperty("Formatoseleccionado", this.f11161r, false, false);
        AddObjectProperty("Carritoid", Long.valueOf(this.f11151h), false, false);
        AddObjectProperty("Msgv", this.f11162s, false, false);
        AddObjectProperty("Paginabusqueda", Short.valueOf(this.f11148e), false, false);
        AddObjectProperty("Pasilloseleccionadoid", Long.valueOf(this.f11152i), false, false);
        AddObjectProperty("Gxdynprop", this.f11155l, false, false);
    }
}
