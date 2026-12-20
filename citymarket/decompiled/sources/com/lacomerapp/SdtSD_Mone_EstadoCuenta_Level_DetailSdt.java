package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSD_Mone_EstadoCuenta_Level_DetailSdt extends com.genexus.xml.c {
    private static HashMap G = new HashMap();
    protected String A;
    protected String B;
    protected h2.p C;
    protected h2.p D;
    protected h2.p E;
    protected SdtSDT_Mone_Saldo_Header F;

    /* renamed from: a, reason: collision with root package name */
    protected byte f14885a;

    /* renamed from: b, reason: collision with root package name */
    protected short f14886b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14887c;

    /* renamed from: d, reason: collision with root package name */
    protected int f14888d;

    /* renamed from: e, reason: collision with root package name */
    protected int f14889e;

    /* renamed from: f, reason: collision with root package name */
    protected long f14890f;

    /* renamed from: g, reason: collision with root package name */
    protected BigDecimal f14891g;

    /* renamed from: h, reason: collision with root package name */
    protected String f14892h;

    /* renamed from: i, reason: collision with root package name */
    protected String f14893i;

    /* renamed from: j, reason: collision with root package name */
    protected String f14894j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f14895k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f14896l;

    /* renamed from: m, reason: collision with root package name */
    protected String f14897m;

    /* renamed from: n, reason: collision with root package name */
    protected String f14898n;

    /* renamed from: o, reason: collision with root package name */
    protected String f14899o;

    /* renamed from: p, reason: collision with root package name */
    protected String f14900p;

    /* renamed from: q, reason: collision with root package name */
    protected String f14901q;

    /* renamed from: r, reason: collision with root package name */
    protected String f14902r;

    /* renamed from: s, reason: collision with root package name */
    protected String f14903s;

    /* renamed from: t, reason: collision with root package name */
    protected String f14904t;

    /* renamed from: u, reason: collision with root package name */
    protected String f14905u;

    /* renamed from: v, reason: collision with root package name */
    protected String f14906v;

    /* renamed from: w, reason: collision with root package name */
    protected String f14907w;

    /* renamed from: x, reason: collision with root package name */
    protected String f14908x;

    /* renamed from: y, reason: collision with root package name */
    protected String f14909y;

    /* renamed from: z, reason: collision with root package name */
    protected String f14910z;

    public SdtSD_Mone_EstadoCuenta_Level_DetailSdt() {
        this(new u0(SdtSD_Mone_EstadoCuenta_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) G.get(str);
    }

    @k0
    public String getgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Alwayson() {
        return this.B;
    }

    public String getgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Alwayson_gxi() {
        return this.f14904t;
    }

    public h2.p getgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Arr_sdt_mone_estadocuenta_linea() {
        if (this.C == null) {
            this.C = new h2.p(SdtSDT_Mone_EstadoCuenta_Linea.class, "SDT_Mone_EstadoCuenta_Linea", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f14885a = (byte) 0;
        return this.C;
    }

    public boolean getgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Arr_sdt_mone_estadocuenta_linea_IsNull() {
        return this.C == null;
    }

    public String getgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Autbinw() {
        return this.f14907w;
    }

    public String getgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Campobusqueda() {
        return this.f14903s;
    }

    public long getgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Clienteid() {
        return this.f14890f;
    }

    public String getgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Cuentaemail() {
        return this.f14909y;
    }

    public String getgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Cuentamonedero() {
        return this.f14908x;
    }

    @k0
    public String getgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Flechaseleccion() {
        return this.f14910z;
    }

    public String getgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Flechaseleccion_gxi() {
        return this.f14898n;
    }

    public String getgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Formatoseleccionado() {
        return this.f14906v;
    }

    @k0
    public String getgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Img_estadocta() {
        return this.A;
    }

    public String getgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Img_estadocta_gxi() {
        return this.f14900p;
    }

    public BigDecimal getgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Importetotal() {
        return this.f14891g;
    }

    public String getgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Menuseccion() {
        return this.f14905u;
    }

    public String getgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Nota() {
        return this.f14902r;
    }

    public String getgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Pgmname() {
        return this.f14893i;
    }

    public SdtSDT_Mone_Saldo_Header getgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Sdt_mone_saldo_header() {
        if (this.F == null) {
            this.F = new SdtSDT_Mone_Saldo_Header(this.remoteHandle, this.context);
        }
        this.f14885a = (byte) 0;
        return this.F;
    }

    public boolean getgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Sdt_mone_saldo_header_IsNull() {
        return this.F == null;
    }

    public h2.p getgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Sdtlistaseleccion() {
        if (this.E == null) {
            this.E = new h2.p(SdtsdtListaSeleccion_sdtListaSeleccionItem.class, "sdtListaSeleccionItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f14885a = (byte) 0;
        return this.E;
    }

    public boolean getgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Sdtlistaseleccion_IsNull() {
        return this.E == null;
    }

    public h2.p getgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Sdtsugerenciabusqueda() {
        if (this.D == null) {
            this.D = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f14885a = (byte) 0;
        return this.D;
    }

    public boolean getgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Sdtsugerenciabusqueda_IsNull() {
        return this.D == null;
    }

    public String getgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Sucursalnombre() {
        return this.f14897m;
    }

    public String getgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Time() {
        return this.f14892h;
    }

    public int getgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Timercarrito() {
        return this.f14889e;
    }

    public String getgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Tipopromocion() {
        return this.f14901q;
    }

    public String getgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Titulo() {
        return this.f14899o;
    }

    public int getgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Totalarticulos() {
        return this.f14888d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f14896l = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14885a = (byte) 1;
        this.f14897m = "";
        this.f14910z = "";
        this.f14898n = "";
        this.f14891g = h2.k.f28513a;
        this.f14899o = "";
        this.A = "";
        this.f14900p = "";
        this.f14901q = "";
        this.f14902r = "";
        this.f14903s = "";
        this.B = "";
        this.f14904t = "";
        this.f14905u = "";
        this.f14906v = "";
        this.f14892h = "";
        this.f14893i = "";
        this.f14907w = "";
        this.f14908x = "";
        this.f14909y = "";
        this.f14894j = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14896l = false;
        this.f14894j = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14887c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14894j) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14886b = (short) 0;
                this.f14895k = false;
                if (d0.strcmp2(jVar.h0(), "Arr_sdt_mone_estadocuenta_linea")) {
                    if (this.C == null) {
                        this.C = new h2.p(SdtSDT_Mone_EstadoCuenta_Linea.class, "SDT_Mone_EstadoCuenta_Linea", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.C.S(jVar, "Arr_sdt_mone_estadocuenta_linea");
                    }
                    this.f14895k = true;
                    if (t02 > 0) {
                        this.f14886b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Arr_sdt_mone_estadocuenta_linea")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                    if (this.D == null) {
                        this.D = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.D.S(jVar, "Sdtsugerenciabusqueda");
                    }
                    this.f14895k = true;
                    if (t02 > 0) {
                        this.f14886b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Sdtlistaseleccion")) {
                    if (this.E == null) {
                        this.E = new h2.p(SdtsdtListaSeleccion_sdtListaSeleccionItem.class, "sdtListaSeleccionItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.E.S(jVar, "Sdtlistaseleccion");
                    }
                    this.f14895k = true;
                    if (t02 > 0) {
                        this.f14886b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtlistaseleccion")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f14888d = (int) getnumericvalue(jVar.m0());
                    this.f14895k = true;
                    if (t02 > 0) {
                        this.f14886b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalnombre")) {
                    this.f14897m = jVar.m0();
                    this.f14895k = true;
                    if (t02 > 0) {
                        this.f14886b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion")) {
                    this.f14910z = jVar.m0();
                    this.f14895k = true;
                    if (t02 > 0) {
                        this.f14886b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion_GXI")) {
                    this.f14898n = jVar.m0();
                    this.f14895k = true;
                    if (t02 > 0) {
                        this.f14886b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Importetotal")) {
                    this.f14891g = h2.k.f(jVar.m0());
                    this.f14895k = true;
                    if (t02 > 0) {
                        this.f14886b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.f14899o = jVar.m0();
                    this.f14895k = true;
                    if (t02 > 0) {
                        this.f14886b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Img_estadocta")) {
                    this.A = jVar.m0();
                    this.f14895k = true;
                    if (t02 > 0) {
                        this.f14886b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Img_estadocta_GXI")) {
                    this.f14900p = jVar.m0();
                    this.f14895k = true;
                    if (t02 > 0) {
                        this.f14886b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sdt_mone_saldo_header")) {
                    if (this.F == null) {
                        this.F = new SdtSDT_Mone_Saldo_Header(this.remoteHandle, this.context);
                    }
                    short readxml = this.F.readxml(jVar, "Sdt_mone_saldo_header");
                    this.f14895k = true;
                    if (readxml > 0) {
                        this.f14886b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Tipopromocion")) {
                    this.f14901q = jVar.m0();
                    this.f14895k = true;
                    if (t02 > 0) {
                        this.f14886b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Nota")) {
                    this.f14902r = jVar.m0();
                    this.f14895k = true;
                    if (t02 > 0) {
                        this.f14886b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.f14903s = jVar.m0();
                    this.f14895k = true;
                    if (t02 > 0) {
                        this.f14886b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Alwayson")) {
                    this.B = jVar.m0();
                    this.f14895k = true;
                    if (t02 > 0) {
                        this.f14886b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Alwayson_GXI")) {
                    this.f14904t = jVar.m0();
                    this.f14895k = true;
                    if (t02 > 0) {
                        this.f14886b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timercarrito")) {
                    this.f14889e = (int) getnumericvalue(jVar.m0());
                    this.f14895k = true;
                    if (t02 > 0) {
                        this.f14886b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Menuseccion")) {
                    this.f14905u = jVar.m0();
                    this.f14895k = true;
                    if (t02 > 0) {
                        this.f14886b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f14906v = jVar.m0();
                    this.f14895k = true;
                    if (t02 > 0) {
                        this.f14886b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Time")) {
                    this.f14892h = jVar.m0();
                    this.f14895k = true;
                    if (t02 > 0) {
                        this.f14886b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Clienteid")) {
                    this.f14890f = getnumericvalue(jVar.m0());
                    this.f14895k = true;
                    if (t02 > 0) {
                        this.f14886b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f14893i = jVar.m0();
                    this.f14895k = true;
                    if (t02 > 0) {
                        this.f14886b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Autbinw")) {
                    this.f14907w = jVar.m0();
                    this.f14895k = true;
                    if (t02 > 0) {
                        this.f14886b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Cuentamonedero")) {
                    this.f14908x = jVar.m0();
                    this.f14895k = true;
                    if (t02 > 0) {
                        this.f14886b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Cuentaemail")) {
                    this.f14909y = jVar.m0();
                    this.f14895k = true;
                    if (t02 > 0) {
                        this.f14886b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14895k) {
                    this.f14886b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14887c = (short) (this.f14887c + 1);
                if (this.f14886b == 0 || this.f14896l) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14894j);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14887c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.e f10 = b2.a.f5233a.f();
        if (this.C != null) {
            for (int i10 = 0; i10 < this.C.size(); i10++) {
                SdtSDT_Mone_EstadoCuenta_Linea sdtSDT_Mone_EstadoCuenta_Linea = (SdtSDT_Mone_EstadoCuenta_Linea) this.C.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDT_Mone_EstadoCuenta_Linea", dVar, f10);
                sdtSDT_Mone_EstadoCuenta_Linea.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Arr_sdt_mone_estadocuenta_linea", f10);
        b2.e f11 = b2.a.f5233a.f();
        if (this.D != null) {
            for (int i11 = 0; i11 < this.D.size(); i11++) {
                SdtSDTSugerenciaBusqueda sdtSDTSugerenciaBusqueda = (SdtSDTSugerenciaBusqueda) this.D.elementAt(i11);
                b2.d b11 = b2.a.f5233a.b("", "SDTSugerenciaBusqueda", dVar, f11);
                sdtSDTSugerenciaBusqueda.sdttoentity(b11);
                f11.l(b11);
            }
        }
        dVar.b("Sdtsugerenciabusqueda", f11);
        b2.e f12 = b2.a.f5233a.f();
        if (this.E != null) {
            for (int i12 = 0; i12 < this.E.size(); i12++) {
                SdtsdtListaSeleccion_sdtListaSeleccionItem sdtsdtListaSeleccion_sdtListaSeleccionItem = (SdtsdtListaSeleccion_sdtListaSeleccionItem) this.E.elementAt(i12);
                b2.d b12 = b2.a.f5233a.b("", "sdtListaSeleccion.sdtListaSeleccionItem", dVar, f12);
                sdtsdtListaSeleccion_sdtListaSeleccionItem.sdttoentity(b12);
                f12.l(b12);
            }
        }
        dVar.b("Sdtlistaseleccion", f12);
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f14888d, 8, 0)));
        dVar.b("Sucursalnombre", d0.trim(this.f14897m));
        String str = this.f14910z;
        dVar.b("Flechaseleccion", (str == null || str.length() != 0) ? d0.trim(this.f14910z) : h2.r.b(this.f14898n));
        dVar.b("Importetotal", d0.trim(d0.str(this.f14891g, 12, 2)));
        dVar.b("Titulo", d0.trim(this.f14899o));
        String str2 = this.A;
        dVar.b("Img_estadocta", (str2 == null || str2.length() != 0) ? d0.trim(this.A) : h2.r.b(this.f14900p));
        b2.d j10 = b2.a.f5233a.j("", "SDT_Mone_Saldo_Header", dVar);
        SdtSDT_Mone_Saldo_Header sdtSDT_Mone_Saldo_Header = this.F;
        if (sdtSDT_Mone_Saldo_Header != null) {
            sdtSDT_Mone_Saldo_Header.sdttoentity(j10);
        }
        dVar.b("Sdt_mone_saldo_header", j10);
        dVar.b("Tipopromocion", d0.trim(this.f14901q));
        dVar.b("Nota", d0.trim(this.f14902r));
        dVar.b("Campobusqueda", d0.trim(this.f14903s));
        String str3 = this.B;
        dVar.b("Alwayson", (str3 == null || str3.length() != 0) ? d0.trim(this.B) : h2.r.b(this.f14904t));
        dVar.b("Timercarrito", d0.trim(d0.str(this.f14889e, 6, 0)));
        dVar.b("Menuseccion", d0.trim(this.f14905u));
        dVar.b("Formatoseleccionado", d0.trim(this.f14906v));
        dVar.b("Time", d0.trim(this.f14892h));
        dVar.b("Clienteid", d0.trim(d0.str(this.f14890f, 10, 0)));
        dVar.b("Pgmname", d0.trim(this.f14893i));
        dVar.b("Autbinw", d0.trim(this.f14907w));
        dVar.b("Cuentamonedero", d0.trim(this.f14908x));
        dVar.b("Cuentaemail", d0.trim(this.f14909y));
    }

    public void setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Alwayson(String str) {
        this.f14885a = (byte) 0;
        this.B = str;
    }

    public void setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Alwayson_gxi(String str) {
        this.f14885a = (byte) 0;
        this.f14904t = str;
    }

    public void setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Arr_sdt_mone_estadocuenta_linea(h2.p pVar) {
        this.f14885a = (byte) 0;
        this.C = pVar;
    }

    public void setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Arr_sdt_mone_estadocuenta_linea_SetNull() {
        this.C = null;
    }

    public void setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Autbinw(String str) {
        this.f14885a = (byte) 0;
        this.f14907w = str;
    }

    public void setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Campobusqueda(String str) {
        this.f14885a = (byte) 0;
        this.f14903s = str;
    }

    public void setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Clienteid(long j10) {
        this.f14885a = (byte) 0;
        this.f14890f = j10;
    }

    public void setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Cuentaemail(String str) {
        this.f14885a = (byte) 0;
        this.f14909y = str;
    }

    public void setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Cuentamonedero(String str) {
        this.f14885a = (byte) 0;
        this.f14908x = str;
    }

    public void setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Flechaseleccion(String str) {
        this.f14885a = (byte) 0;
        this.f14910z = str;
    }

    public void setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Flechaseleccion_gxi(String str) {
        this.f14885a = (byte) 0;
        this.f14898n = str;
    }

    public void setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f14885a = (byte) 0;
        this.f14906v = str;
    }

    public void setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Img_estadocta(String str) {
        this.f14885a = (byte) 0;
        this.A = str;
    }

    public void setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Img_estadocta_gxi(String str) {
        this.f14885a = (byte) 0;
        this.f14900p = str;
    }

    public void setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Importetotal(BigDecimal bigDecimal) {
        this.f14885a = (byte) 0;
        this.f14891g = bigDecimal;
    }

    public void setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Menuseccion(String str) {
        this.f14885a = (byte) 0;
        this.f14905u = str;
    }

    public void setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Nota(String str) {
        this.f14885a = (byte) 0;
        this.f14902r = str;
    }

    public void setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Pgmname(String str) {
        this.f14885a = (byte) 0;
        this.f14893i = str;
    }

    public void setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Sdt_mone_saldo_header(SdtSDT_Mone_Saldo_Header sdtSDT_Mone_Saldo_Header) {
        this.f14885a = (byte) 0;
        this.F = sdtSDT_Mone_Saldo_Header;
    }

    public void setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Sdt_mone_saldo_header_SetNull() {
        this.F = null;
    }

    public void setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Sdtlistaseleccion(h2.p pVar) {
        this.f14885a = (byte) 0;
        this.E = pVar;
    }

    public void setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Sdtlistaseleccion_SetNull() {
        this.E = null;
    }

    public void setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Sdtsugerenciabusqueda(h2.p pVar) {
        this.f14885a = (byte) 0;
        this.D = pVar;
    }

    public void setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Sdtsugerenciabusqueda_SetNull() {
        this.D = null;
    }

    public void setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Sucursalnombre(String str) {
        this.f14885a = (byte) 0;
        this.f14897m = str;
    }

    public void setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Time(String str) {
        this.f14885a = (byte) 0;
        this.f14892h = str;
    }

    public void setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Timercarrito(int i10) {
        this.f14885a = (byte) 0;
        this.f14889e = i10;
    }

    public void setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Tipopromocion(String str) {
        this.f14885a = (byte) 0;
        this.f14901q = str;
    }

    public void setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Titulo(String str) {
        this.f14885a = (byte) 0;
        this.f14899o = str;
    }

    public void setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Totalarticulos(int i10) {
        this.f14885a = (byte) 0;
        this.f14888d = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SD_Mone_EstadoCuenta_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.C != null) {
            this.C.e0(kVar, "Arr_sdt_mone_estadocuenta_linea", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        if (this.D != null) {
            this.D.e0(kVar, "Sdtsugerenciabusqueda", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        if (this.E != null) {
            this.E.e0(kVar, "Sdtlistaseleccion", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f14888d, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalnombre", this.f14897m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion", this.f14910z);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion_GXI", this.f14898n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Importetotal", d0.trim(d0.strNoRound(this.f14891g, 12, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Titulo", this.f14899o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Img_estadocta", this.A);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Img_estadocta_GXI", this.f14900p);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        if (this.F != null) {
            this.F.writexml(kVar, "Sdt_mone_saldo_header", d0.strcmp(str2, "http://tempuri.org/") != 0 ? "http://tempuri.org/" : "[*:nosend]http://tempuri.org/");
        }
        kVar.s("Tipopromocion", this.f14901q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Nota", this.f14902r);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.f14903s);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Alwayson", this.B);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Alwayson_GXI", this.f14904t);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timercarrito", d0.trim(d0.str(this.f14889e, 6, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Menuseccion", this.f14905u);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f14906v);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Time", this.f14892h);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Clienteid", d0.trim(d0.str(this.f14890f, 10, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f14893i);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Autbinw", this.f14907w);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Cuentamonedero", this.f14908x);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Cuentaemail", this.f14909y);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSD_Mone_EstadoCuenta_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSD_Mone_EstadoCuenta_Level_DetailSdt");
        this.C = null;
        this.D = null;
        this.E = null;
        this.F = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSD_Mone_EstadoCuenta_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSD_Mone_EstadoCuenta_Level_DetailSdt");
        this.C = null;
        this.D = null;
        this.E = null;
        this.F = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.C;
        if (pVar != null) {
            AddObjectProperty("Arr_sdt_mone_estadocuenta_linea", pVar, false, false);
        }
        h2.p pVar2 = this.D;
        if (pVar2 != null) {
            AddObjectProperty("Sdtsugerenciabusqueda", pVar2, false, false);
        }
        h2.p pVar3 = this.E;
        if (pVar3 != null) {
            AddObjectProperty("Sdtlistaseleccion", pVar3, false, false);
        }
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f14888d), false, false);
        AddObjectProperty("Sucursalnombre", this.f14897m, false, false);
        AddObjectProperty("Flechaseleccion", this.f14910z, false, false);
        AddObjectProperty("Flechaseleccion_GXI", this.f14898n, false, false);
        AddObjectProperty("Importetotal", this.f14891g, false, false);
        AddObjectProperty("Titulo", this.f14899o, false, false);
        AddObjectProperty("Img_estadocta", this.A, false, false);
        AddObjectProperty("Img_estadocta_GXI", this.f14900p, false, false);
        SdtSDT_Mone_Saldo_Header sdtSDT_Mone_Saldo_Header = this.F;
        if (sdtSDT_Mone_Saldo_Header != null) {
            AddObjectProperty("Sdt_mone_saldo_header", sdtSDT_Mone_Saldo_Header, false, false);
        }
        AddObjectProperty("Tipopromocion", this.f14901q, false, false);
        AddObjectProperty("Nota", this.f14902r, false, false);
        AddObjectProperty("Campobusqueda", this.f14903s, false, false);
        AddObjectProperty("Alwayson", this.B, false, false);
        AddObjectProperty("Alwayson_GXI", this.f14904t, false, false);
        AddObjectProperty("Timercarrito", Integer.valueOf(this.f14889e), false, false);
        AddObjectProperty("Menuseccion", this.f14905u, false, false);
        AddObjectProperty("Formatoseleccionado", this.f14906v, false, false);
        AddObjectProperty("Time", this.f14892h, false, false);
        AddObjectProperty("Clienteid", Long.valueOf(this.f14890f), false, false);
        AddObjectProperty("Pgmname", this.f14893i, false, false);
        AddObjectProperty("Autbinw", this.f14907w, false, false);
        AddObjectProperty("Cuentamonedero", this.f14908x, false, false);
        AddObjectProperty("Cuentaemail", this.f14909y, false, false);
    }
}
