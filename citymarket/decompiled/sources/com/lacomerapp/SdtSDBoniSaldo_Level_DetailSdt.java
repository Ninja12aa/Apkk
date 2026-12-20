package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDBoniSaldo_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: y, reason: collision with root package name */
    private static HashMap f10987y = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10988a;

    /* renamed from: b, reason: collision with root package name */
    protected short f10989b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10990c;

    /* renamed from: d, reason: collision with root package name */
    protected int f10991d;

    /* renamed from: e, reason: collision with root package name */
    protected int f10992e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f10993f;

    /* renamed from: g, reason: collision with root package name */
    protected BigDecimal f10994g;

    /* renamed from: h, reason: collision with root package name */
    protected BigDecimal f10995h;

    /* renamed from: i, reason: collision with root package name */
    protected String f10996i;

    /* renamed from: j, reason: collision with root package name */
    protected String f10997j;

    /* renamed from: k, reason: collision with root package name */
    protected String f10998k;

    /* renamed from: l, reason: collision with root package name */
    protected String f10999l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f11000m;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f11001n;

    /* renamed from: o, reason: collision with root package name */
    protected String f11002o;

    /* renamed from: p, reason: collision with root package name */
    protected String f11003p;

    /* renamed from: q, reason: collision with root package name */
    protected String f11004q;

    /* renamed from: r, reason: collision with root package name */
    protected String f11005r;

    /* renamed from: s, reason: collision with root package name */
    protected String f11006s;

    /* renamed from: t, reason: collision with root package name */
    protected String f11007t;

    /* renamed from: u, reason: collision with root package name */
    protected String f11008u;

    /* renamed from: v, reason: collision with root package name */
    protected String f11009v;

    /* renamed from: w, reason: collision with root package name */
    protected String f11010w;

    /* renamed from: x, reason: collision with root package name */
    protected h2.p f11011x;

    public SdtSDBoniSaldo_Level_DetailSdt() {
        this(new u0(SdtSDBoniSaldo_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10987y.get(str);
    }

    public String getgxTv_SdtSDBoniSaldo_Level_DetailSdt_Campobusqueda() {
        return this.f11007t;
    }

    @k0
    public String getgxTv_SdtSDBoniSaldo_Level_DetailSdt_Flechaseleccion() {
        return this.f11010w;
    }

    public String getgxTv_SdtSDBoniSaldo_Level_DetailSdt_Flechaseleccion_gxi() {
        return this.f11003p;
    }

    public String getgxTv_SdtSDBoniSaldo_Level_DetailSdt_Formatoseleccionado() {
        return this.f11009v;
    }

    public String getgxTv_SdtSDBoniSaldo_Level_DetailSdt_Gxdynprop() {
        return this.f10998k;
    }

    public BigDecimal getgxTv_SdtSDBoniSaldo_Level_DetailSdt_Importe() {
        return this.f10994g;
    }

    public BigDecimal getgxTv_SdtSDBoniSaldo_Level_DetailSdt_Importetotal() {
        return this.f10993f;
    }

    public String getgxTv_SdtSDBoniSaldo_Level_DetailSdt_Menuseccion() {
        return this.f11008u;
    }

    public String getgxTv_SdtSDBoniSaldo_Level_DetailSdt_Nombre() {
        return this.f11005r;
    }

    public String getgxTv_SdtSDBoniSaldo_Level_DetailSdt_Numtarjeta() {
        return this.f11006s;
    }

    public String getgxTv_SdtSDBoniSaldo_Level_DetailSdt_Pgmname() {
        return this.f10997j;
    }

    public BigDecimal getgxTv_SdtSDBoniSaldo_Level_DetailSdt_Saldo() {
        return this.f10995h;
    }

    public h2.p getgxTv_SdtSDBoniSaldo_Level_DetailSdt_Sdtsugerenciabusqueda() {
        if (this.f11011x == null) {
            this.f11011x = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f10988a = (byte) 0;
        return this.f11011x;
    }

    public boolean getgxTv_SdtSDBoniSaldo_Level_DetailSdt_Sdtsugerenciabusqueda_IsNull() {
        return this.f11011x == null;
    }

    public String getgxTv_SdtSDBoniSaldo_Level_DetailSdt_Sucursalnombre() {
        return this.f11002o;
    }

    public String getgxTv_SdtSDBoniSaldo_Level_DetailSdt_Time() {
        return this.f10996i;
    }

    public int getgxTv_SdtSDBoniSaldo_Level_DetailSdt_Timercarrito() {
        return this.f10992e;
    }

    public String getgxTv_SdtSDBoniSaldo_Level_DetailSdt_Titulo() {
        return this.f11004q;
    }

    public int getgxTv_SdtSDBoniSaldo_Level_DetailSdt_Totalarticulos() {
        return this.f10991d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f11001n = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10988a = (byte) 1;
        this.f11002o = "";
        this.f11010w = "";
        this.f11003p = "";
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f10993f = bigDecimal;
        this.f11004q = "";
        this.f11005r = "";
        this.f11006s = "";
        this.f10994g = bigDecimal;
        this.f10995h = bigDecimal;
        this.f11007t = "";
        this.f11008u = "";
        this.f11009v = "";
        this.f10996i = "";
        this.f10997j = "";
        this.f10998k = "";
        this.f10999l = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f11001n = false;
        this.f10999l = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10990c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10999l) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10989b = (short) 0;
                this.f11000m = false;
                if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                    if (this.f11011x == null) {
                        this.f11011x = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f11011x.S(jVar, "Sdtsugerenciabusqueda");
                    }
                    this.f11000m = true;
                    if (t02 > 0) {
                        this.f10989b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f10991d = (int) getnumericvalue(jVar.m0());
                    this.f11000m = true;
                    if (t02 > 0) {
                        this.f10989b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalnombre")) {
                    this.f11002o = jVar.m0();
                    this.f11000m = true;
                    if (t02 > 0) {
                        this.f10989b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion")) {
                    this.f11010w = jVar.m0();
                    this.f11000m = true;
                    if (t02 > 0) {
                        this.f10989b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion_GXI")) {
                    this.f11003p = jVar.m0();
                    this.f11000m = true;
                    if (t02 > 0) {
                        this.f10989b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Importetotal")) {
                    this.f10993f = h2.k.f(jVar.m0());
                    this.f11000m = true;
                    if (t02 > 0) {
                        this.f10989b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.f11004q = jVar.m0();
                    this.f11000m = true;
                    if (t02 > 0) {
                        this.f10989b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Nombre")) {
                    this.f11005r = jVar.m0();
                    this.f11000m = true;
                    if (t02 > 0) {
                        this.f10989b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Numtarjeta")) {
                    this.f11006s = jVar.m0();
                    this.f11000m = true;
                    if (t02 > 0) {
                        this.f10989b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Importe")) {
                    this.f10994g = h2.k.f(jVar.m0());
                    this.f11000m = true;
                    if (t02 > 0) {
                        this.f10989b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Saldo")) {
                    this.f10995h = h2.k.f(jVar.m0());
                    this.f11000m = true;
                    if (t02 > 0) {
                        this.f10989b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.f11007t = jVar.m0();
                    this.f11000m = true;
                    if (t02 > 0) {
                        this.f10989b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timercarrito")) {
                    this.f10992e = (int) getnumericvalue(jVar.m0());
                    this.f11000m = true;
                    if (t02 > 0) {
                        this.f10989b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Menuseccion")) {
                    this.f11008u = jVar.m0();
                    this.f11000m = true;
                    if (t02 > 0) {
                        this.f10989b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f11009v = jVar.m0();
                    this.f11000m = true;
                    if (t02 > 0) {
                        this.f10989b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Time")) {
                    this.f10996i = jVar.m0();
                    this.f11000m = true;
                    if (t02 > 0) {
                        this.f10989b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f10997j = jVar.m0();
                    this.f11000m = true;
                    if (t02 > 0) {
                        this.f10989b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f10998k = jVar.m0();
                    this.f11000m = true;
                    if (t02 > 0) {
                        this.f10989b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f11000m) {
                    this.f10989b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10990c = (short) (this.f10990c + 1);
                if (this.f10989b == 0 || this.f11001n) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10999l);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10990c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.e f10 = b2.a.f5233a.f();
        if (this.f11011x != null) {
            for (int i10 = 0; i10 < this.f11011x.size(); i10++) {
                SdtSDTSugerenciaBusqueda sdtSDTSugerenciaBusqueda = (SdtSDTSugerenciaBusqueda) this.f11011x.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTSugerenciaBusqueda", dVar, f10);
                sdtSDTSugerenciaBusqueda.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtsugerenciabusqueda", f10);
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f10991d, 8, 0)));
        dVar.b("Sucursalnombre", d0.trim(this.f11002o));
        String str = this.f11010w;
        dVar.b("Flechaseleccion", (str == null || str.length() != 0) ? d0.trim(this.f11010w) : h2.r.b(this.f11003p));
        dVar.b("Importetotal", d0.trim(d0.str(this.f10993f, 12, 2)));
        dVar.b("Titulo", d0.trim(this.f11004q));
        dVar.b("Nombre", d0.trim(this.f11005r));
        dVar.b("Numtarjeta", d0.trim(this.f11006s));
        dVar.b("Importe", d0.trim(d0.str(this.f10994g, 18, 2)));
        dVar.b("Saldo", d0.trim(d0.str(this.f10995h, 18, 2)));
        dVar.b("Campobusqueda", d0.trim(this.f11007t));
        dVar.b("Timercarrito", d0.trim(d0.str(this.f10992e, 6, 0)));
        dVar.b("Menuseccion", d0.trim(this.f11008u));
        dVar.b("Formatoseleccionado", d0.trim(this.f11009v));
        dVar.b("Time", d0.trim(this.f10996i));
        dVar.b("Pgmname", d0.trim(this.f10997j));
        dVar.b("Gxdynprop", d0.trim(this.f10998k));
    }

    public void setgxTv_SdtSDBoniSaldo_Level_DetailSdt_Campobusqueda(String str) {
        this.f10988a = (byte) 0;
        this.f11007t = str;
    }

    public void setgxTv_SdtSDBoniSaldo_Level_DetailSdt_Flechaseleccion(String str) {
        this.f10988a = (byte) 0;
        this.f11010w = str;
    }

    public void setgxTv_SdtSDBoniSaldo_Level_DetailSdt_Flechaseleccion_gxi(String str) {
        this.f10988a = (byte) 0;
        this.f11003p = str;
    }

    public void setgxTv_SdtSDBoniSaldo_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f10988a = (byte) 0;
        this.f11009v = str;
    }

    public void setgxTv_SdtSDBoniSaldo_Level_DetailSdt_Gxdynprop(String str) {
        this.f10988a = (byte) 0;
        this.f10998k = str;
    }

    public void setgxTv_SdtSDBoniSaldo_Level_DetailSdt_Importe(BigDecimal bigDecimal) {
        this.f10988a = (byte) 0;
        this.f10994g = bigDecimal;
    }

    public void setgxTv_SdtSDBoniSaldo_Level_DetailSdt_Importetotal(BigDecimal bigDecimal) {
        this.f10988a = (byte) 0;
        this.f10993f = bigDecimal;
    }

    public void setgxTv_SdtSDBoniSaldo_Level_DetailSdt_Menuseccion(String str) {
        this.f10988a = (byte) 0;
        this.f11008u = str;
    }

    public void setgxTv_SdtSDBoniSaldo_Level_DetailSdt_Nombre(String str) {
        this.f10988a = (byte) 0;
        this.f11005r = str;
    }

    public void setgxTv_SdtSDBoniSaldo_Level_DetailSdt_Numtarjeta(String str) {
        this.f10988a = (byte) 0;
        this.f11006s = str;
    }

    public void setgxTv_SdtSDBoniSaldo_Level_DetailSdt_Pgmname(String str) {
        this.f10988a = (byte) 0;
        this.f10997j = str;
    }

    public void setgxTv_SdtSDBoniSaldo_Level_DetailSdt_Saldo(BigDecimal bigDecimal) {
        this.f10988a = (byte) 0;
        this.f10995h = bigDecimal;
    }

    public void setgxTv_SdtSDBoniSaldo_Level_DetailSdt_Sdtsugerenciabusqueda(h2.p pVar) {
        this.f10988a = (byte) 0;
        this.f11011x = pVar;
    }

    public void setgxTv_SdtSDBoniSaldo_Level_DetailSdt_Sdtsugerenciabusqueda_SetNull() {
        this.f11011x = null;
    }

    public void setgxTv_SdtSDBoniSaldo_Level_DetailSdt_Sucursalnombre(String str) {
        this.f10988a = (byte) 0;
        this.f11002o = str;
    }

    public void setgxTv_SdtSDBoniSaldo_Level_DetailSdt_Time(String str) {
        this.f10988a = (byte) 0;
        this.f10996i = str;
    }

    public void setgxTv_SdtSDBoniSaldo_Level_DetailSdt_Timercarrito(int i10) {
        this.f10988a = (byte) 0;
        this.f10992e = i10;
    }

    public void setgxTv_SdtSDBoniSaldo_Level_DetailSdt_Titulo(String str) {
        this.f10988a = (byte) 0;
        this.f11004q = str;
    }

    public void setgxTv_SdtSDBoniSaldo_Level_DetailSdt_Totalarticulos(int i10) {
        this.f10988a = (byte) 0;
        this.f10991d = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDBoniSaldo_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f11011x != null) {
            this.f11011x.e0(kVar, "Sdtsugerenciabusqueda", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f10991d, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalnombre", this.f11002o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion", this.f11010w);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion_GXI", this.f11003p);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Importetotal", d0.trim(d0.strNoRound(this.f10993f, 12, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Titulo", this.f11004q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Nombre", this.f11005r);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Numtarjeta", this.f11006s);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Importe", d0.trim(d0.strNoRound(this.f10994g, 18, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Saldo", d0.trim(d0.strNoRound(this.f10995h, 18, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.f11007t);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timercarrito", d0.trim(d0.str(this.f10992e, 6, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Menuseccion", this.f11008u);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f11009v);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Time", this.f10996i);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f10997j);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f10998k);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDBoniSaldo_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDBoniSaldo_Level_DetailSdt");
        this.f11011x = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDBoniSaldo_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDBoniSaldo_Level_DetailSdt");
        this.f11011x = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.f11011x;
        if (pVar != null) {
            AddObjectProperty("Sdtsugerenciabusqueda", pVar, false, false);
        }
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f10991d), false, false);
        AddObjectProperty("Sucursalnombre", this.f11002o, false, false);
        AddObjectProperty("Flechaseleccion", this.f11010w, false, false);
        AddObjectProperty("Flechaseleccion_GXI", this.f11003p, false, false);
        AddObjectProperty("Importetotal", this.f10993f, false, false);
        AddObjectProperty("Titulo", this.f11004q, false, false);
        AddObjectProperty("Nombre", this.f11005r, false, false);
        AddObjectProperty("Numtarjeta", this.f11006s, false, false);
        AddObjectProperty("Importe", d0.ltrim(d0.strNoRound(this.f10994g, 18, 2)), false, false);
        AddObjectProperty("Saldo", d0.ltrim(d0.strNoRound(this.f10995h, 18, 2)), false, false);
        AddObjectProperty("Campobusqueda", this.f11007t, false, false);
        AddObjectProperty("Timercarrito", Integer.valueOf(this.f10992e), false, false);
        AddObjectProperty("Menuseccion", this.f11008u, false, false);
        AddObjectProperty("Formatoseleccionado", this.f11009v, false, false);
        AddObjectProperty("Time", this.f10996i, false, false);
        AddObjectProperty("Pgmname", this.f10997j, false, false);
        AddObjectProperty("Gxdynprop", this.f10998k, false, false);
    }
}
