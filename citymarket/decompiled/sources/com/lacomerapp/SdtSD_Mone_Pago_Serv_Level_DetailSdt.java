package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSD_Mone_Pago_Serv_Level_DetailSdt extends com.genexus.xml.c {
    private static HashMap A = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f14961a;

    /* renamed from: b, reason: collision with root package name */
    protected short f14962b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14963c;

    /* renamed from: d, reason: collision with root package name */
    protected int f14964d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f14965e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f14966f;

    /* renamed from: g, reason: collision with root package name */
    protected String f14967g;

    /* renamed from: h, reason: collision with root package name */
    protected String f14968h;

    /* renamed from: i, reason: collision with root package name */
    protected String f14969i;

    /* renamed from: j, reason: collision with root package name */
    protected String f14970j;

    /* renamed from: k, reason: collision with root package name */
    protected String f14971k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f14972l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f14973m;

    /* renamed from: n, reason: collision with root package name */
    protected String f14974n;

    /* renamed from: o, reason: collision with root package name */
    protected String f14975o;

    /* renamed from: p, reason: collision with root package name */
    protected String f14976p;

    /* renamed from: q, reason: collision with root package name */
    protected String f14977q;

    /* renamed from: r, reason: collision with root package name */
    protected String f14978r;

    /* renamed from: s, reason: collision with root package name */
    protected String f14979s;

    /* renamed from: t, reason: collision with root package name */
    protected String f14980t;

    /* renamed from: u, reason: collision with root package name */
    protected String f14981u;

    /* renamed from: v, reason: collision with root package name */
    protected String f14982v;

    /* renamed from: w, reason: collision with root package name */
    protected String f14983w;

    /* renamed from: x, reason: collision with root package name */
    protected String f14984x;

    /* renamed from: y, reason: collision with root package name */
    protected String f14985y;

    /* renamed from: z, reason: collision with root package name */
    protected h2.p f14986z;

    public SdtSD_Mone_Pago_Serv_Level_DetailSdt() {
        this(new u0(SdtSD_Mone_Pago_Serv_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) A.get(str);
    }

    public String getgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Barcode() {
        return this.f14979s;
    }

    public String getgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Campobusqueda() {
        return this.f14981u;
    }

    @k0
    public String getgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Flechaseleccion() {
        return this.f14984x;
    }

    public String getgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Flechaseleccion_gxi() {
        return this.f14975o;
    }

    public String getgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Formatoseleccionado() {
        return this.f14983w;
    }

    public String getgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Gxdynprop() {
        return this.f14970j;
    }

    @k0
    public String getgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Img_tarjetav() {
        return this.f14985y;
    }

    public String getgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Img_tarjetav_gxi() {
        return this.f14977q;
    }

    public BigDecimal getgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Importetotal() {
        return this.f14965e;
    }

    public String getgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Menuseccion() {
        return this.f14982v;
    }

    public BigDecimal getgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Monto() {
        return this.f14966f;
    }

    public String getgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Nombrecuenta() {
        return this.f14980t;
    }

    public String getgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Numcuenta() {
        return this.f14978r;
    }

    public String getgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Pgmname() {
        return this.f14969i;
    }

    public String getgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Phone() {
        return this.f14967g;
    }

    public h2.p getgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Sdtsugerenciabusqueda() {
        if (this.f14986z == null) {
            this.f14986z = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f14961a = (byte) 0;
        return this.f14986z;
    }

    public boolean getgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Sdtsugerenciabusqueda_IsNull() {
        return this.f14986z == null;
    }

    public String getgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Sucursalnombre() {
        return this.f14974n;
    }

    public String getgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Time() {
        return this.f14968h;
    }

    public String getgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Titulo() {
        return this.f14976p;
    }

    public int getgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Totalarticulos() {
        return this.f14964d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f14973m = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14961a = (byte) 1;
        this.f14974n = "";
        this.f14984x = "";
        this.f14975o = "";
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f14965e = bigDecimal;
        this.f14976p = "";
        this.f14985y = "";
        this.f14977q = "";
        this.f14978r = "";
        this.f14979s = "";
        this.f14967g = "";
        this.f14980t = "";
        this.f14966f = bigDecimal;
        this.f14981u = "";
        this.f14982v = "";
        this.f14983w = "";
        this.f14968h = "";
        this.f14969i = "";
        this.f14970j = "";
        this.f14971k = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14973m = false;
        this.f14971k = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14963c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14971k) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14962b = (short) 0;
                this.f14972l = false;
                if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                    if (this.f14986z == null) {
                        this.f14986z = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f14986z.S(jVar, "Sdtsugerenciabusqueda");
                    }
                    this.f14972l = true;
                    if (t02 > 0) {
                        this.f14962b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f14964d = (int) getnumericvalue(jVar.m0());
                    this.f14972l = true;
                    if (t02 > 0) {
                        this.f14962b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalnombre")) {
                    this.f14974n = jVar.m0();
                    this.f14972l = true;
                    if (t02 > 0) {
                        this.f14962b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion")) {
                    this.f14984x = jVar.m0();
                    this.f14972l = true;
                    if (t02 > 0) {
                        this.f14962b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion_GXI")) {
                    this.f14975o = jVar.m0();
                    this.f14972l = true;
                    if (t02 > 0) {
                        this.f14962b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Importetotal")) {
                    this.f14965e = h2.k.f(jVar.m0());
                    this.f14972l = true;
                    if (t02 > 0) {
                        this.f14962b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.f14976p = jVar.m0();
                    this.f14972l = true;
                    if (t02 > 0) {
                        this.f14962b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Img_tarjetav")) {
                    this.f14985y = jVar.m0();
                    this.f14972l = true;
                    if (t02 > 0) {
                        this.f14962b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Img_tarjetav_GXI")) {
                    this.f14977q = jVar.m0();
                    this.f14972l = true;
                    if (t02 > 0) {
                        this.f14962b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Numcuenta")) {
                    this.f14978r = jVar.m0();
                    this.f14972l = true;
                    if (t02 > 0) {
                        this.f14962b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Barcode")) {
                    this.f14979s = jVar.m0();
                    this.f14972l = true;
                    if (t02 > 0) {
                        this.f14962b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Phone")) {
                    this.f14967g = jVar.m0();
                    this.f14972l = true;
                    if (t02 > 0) {
                        this.f14962b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Nombrecuenta")) {
                    this.f14980t = jVar.m0();
                    this.f14972l = true;
                    if (t02 > 0) {
                        this.f14962b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Monto")) {
                    this.f14966f = h2.k.f(jVar.m0());
                    this.f14972l = true;
                    if (t02 > 0) {
                        this.f14962b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.f14981u = jVar.m0();
                    this.f14972l = true;
                    if (t02 > 0) {
                        this.f14962b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Menuseccion")) {
                    this.f14982v = jVar.m0();
                    this.f14972l = true;
                    if (t02 > 0) {
                        this.f14962b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f14983w = jVar.m0();
                    this.f14972l = true;
                    if (t02 > 0) {
                        this.f14962b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Time")) {
                    this.f14968h = jVar.m0();
                    this.f14972l = true;
                    if (t02 > 0) {
                        this.f14962b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f14969i = jVar.m0();
                    this.f14972l = true;
                    if (t02 > 0) {
                        this.f14962b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f14970j = jVar.m0();
                    this.f14972l = true;
                    if (t02 > 0) {
                        this.f14962b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14972l) {
                    this.f14962b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14963c = (short) (this.f14963c + 1);
                if (this.f14962b == 0 || this.f14973m) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14971k);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14963c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.e f10 = b2.a.f5233a.f();
        if (this.f14986z != null) {
            for (int i10 = 0; i10 < this.f14986z.size(); i10++) {
                SdtSDTSugerenciaBusqueda sdtSDTSugerenciaBusqueda = (SdtSDTSugerenciaBusqueda) this.f14986z.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTSugerenciaBusqueda", dVar, f10);
                sdtSDTSugerenciaBusqueda.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtsugerenciabusqueda", f10);
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f14964d, 8, 0)));
        dVar.b("Sucursalnombre", d0.trim(this.f14974n));
        String str = this.f14984x;
        dVar.b("Flechaseleccion", (str == null || str.length() != 0) ? d0.trim(this.f14984x) : h2.r.b(this.f14975o));
        dVar.b("Importetotal", d0.trim(d0.str(this.f14965e, 12, 2)));
        dVar.b("Titulo", d0.trim(this.f14976p));
        String str2 = this.f14985y;
        dVar.b("Img_tarjetav", (str2 == null || str2.length() != 0) ? d0.trim(this.f14985y) : h2.r.b(this.f14977q));
        dVar.b("Numcuenta", d0.trim(this.f14978r));
        dVar.b("Barcode", d0.trim(this.f14979s));
        dVar.b("Phone", d0.trim(this.f14967g));
        dVar.b("Nombrecuenta", d0.trim(this.f14980t));
        dVar.b("Monto", d0.trim(d0.str(this.f14966f, 12, 2)));
        dVar.b("Campobusqueda", d0.trim(this.f14981u));
        dVar.b("Menuseccion", d0.trim(this.f14982v));
        dVar.b("Formatoseleccionado", d0.trim(this.f14983w));
        dVar.b("Time", d0.trim(this.f14968h));
        dVar.b("Pgmname", d0.trim(this.f14969i));
        dVar.b("Gxdynprop", d0.trim(this.f14970j));
    }

    public void setgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Barcode(String str) {
        this.f14961a = (byte) 0;
        this.f14979s = str;
    }

    public void setgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Campobusqueda(String str) {
        this.f14961a = (byte) 0;
        this.f14981u = str;
    }

    public void setgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Flechaseleccion(String str) {
        this.f14961a = (byte) 0;
        this.f14984x = str;
    }

    public void setgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Flechaseleccion_gxi(String str) {
        this.f14961a = (byte) 0;
        this.f14975o = str;
    }

    public void setgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f14961a = (byte) 0;
        this.f14983w = str;
    }

    public void setgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Gxdynprop(String str) {
        this.f14961a = (byte) 0;
        this.f14970j = str;
    }

    public void setgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Img_tarjetav(String str) {
        this.f14961a = (byte) 0;
        this.f14985y = str;
    }

    public void setgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Img_tarjetav_gxi(String str) {
        this.f14961a = (byte) 0;
        this.f14977q = str;
    }

    public void setgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Importetotal(BigDecimal bigDecimal) {
        this.f14961a = (byte) 0;
        this.f14965e = bigDecimal;
    }

    public void setgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Menuseccion(String str) {
        this.f14961a = (byte) 0;
        this.f14982v = str;
    }

    public void setgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Monto(BigDecimal bigDecimal) {
        this.f14961a = (byte) 0;
        this.f14966f = bigDecimal;
    }

    public void setgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Nombrecuenta(String str) {
        this.f14961a = (byte) 0;
        this.f14980t = str;
    }

    public void setgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Numcuenta(String str) {
        this.f14961a = (byte) 0;
        this.f14978r = str;
    }

    public void setgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Pgmname(String str) {
        this.f14961a = (byte) 0;
        this.f14969i = str;
    }

    public void setgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Phone(String str) {
        this.f14961a = (byte) 0;
        this.f14967g = str;
    }

    public void setgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Sdtsugerenciabusqueda(h2.p pVar) {
        this.f14961a = (byte) 0;
        this.f14986z = pVar;
    }

    public void setgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Sdtsugerenciabusqueda_SetNull() {
        this.f14986z = null;
    }

    public void setgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Sucursalnombre(String str) {
        this.f14961a = (byte) 0;
        this.f14974n = str;
    }

    public void setgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Time(String str) {
        this.f14961a = (byte) 0;
        this.f14968h = str;
    }

    public void setgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Titulo(String str) {
        this.f14961a = (byte) 0;
        this.f14976p = str;
    }

    public void setgxTv_SdtSD_Mone_Pago_Serv_Level_DetailSdt_Totalarticulos(int i10) {
        this.f14961a = (byte) 0;
        this.f14964d = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SD_Mone_Pago_Serv_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f14986z != null) {
            this.f14986z.e0(kVar, "Sdtsugerenciabusqueda", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f14964d, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalnombre", this.f14974n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion", this.f14984x);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion_GXI", this.f14975o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Importetotal", d0.trim(d0.strNoRound(this.f14965e, 12, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Titulo", this.f14976p);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Img_tarjetav", this.f14985y);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Img_tarjetav_GXI", this.f14977q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Numcuenta", this.f14978r);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Barcode", this.f14979s);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Phone", this.f14967g);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Nombrecuenta", this.f14980t);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Monto", d0.trim(d0.strNoRound(this.f14966f, 12, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.f14981u);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Menuseccion", this.f14982v);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f14983w);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Time", this.f14968h);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f14969i);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f14970j);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSD_Mone_Pago_Serv_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSD_Mone_Pago_Serv_Level_DetailSdt");
        this.f14986z = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSD_Mone_Pago_Serv_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSD_Mone_Pago_Serv_Level_DetailSdt");
        this.f14986z = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.f14986z;
        if (pVar != null) {
            AddObjectProperty("Sdtsugerenciabusqueda", pVar, false, false);
        }
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f14964d), false, false);
        AddObjectProperty("Sucursalnombre", this.f14974n, false, false);
        AddObjectProperty("Flechaseleccion", this.f14984x, false, false);
        AddObjectProperty("Flechaseleccion_GXI", this.f14975o, false, false);
        AddObjectProperty("Importetotal", this.f14965e, false, false);
        AddObjectProperty("Titulo", this.f14976p, false, false);
        AddObjectProperty("Img_tarjetav", this.f14985y, false, false);
        AddObjectProperty("Img_tarjetav_GXI", this.f14977q, false, false);
        AddObjectProperty("Numcuenta", this.f14978r, false, false);
        AddObjectProperty("Barcode", this.f14979s, false, false);
        AddObjectProperty("Phone", this.f14967g, false, false);
        AddObjectProperty("Nombrecuenta", this.f14980t, false, false);
        AddObjectProperty("Monto", this.f14966f, false, false);
        AddObjectProperty("Campobusqueda", this.f14981u, false, false);
        AddObjectProperty("Menuseccion", this.f14982v, false, false);
        AddObjectProperty("Formatoseleccionado", this.f14983w, false, false);
        AddObjectProperty("Time", this.f14968h, false, false);
        AddObjectProperty("Pgmname", this.f14969i, false, false);
        AddObjectProperty("Gxdynprop", this.f14970j, false, false);
    }
}
