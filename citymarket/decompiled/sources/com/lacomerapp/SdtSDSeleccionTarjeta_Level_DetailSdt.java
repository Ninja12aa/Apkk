package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDSeleccionTarjeta_Level_DetailSdt extends com.genexus.xml.c {
    private static HashMap J = new HashMap();
    protected String A;
    protected String B;
    protected String C;
    protected String D;
    protected String E;
    protected String F;
    protected h2.p G;
    protected h2.p H;
    protected SdtSDTInfoDispositivo I;

    /* renamed from: a, reason: collision with root package name */
    protected byte f12146a;

    /* renamed from: b, reason: collision with root package name */
    protected short f12147b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12148c;

    /* renamed from: d, reason: collision with root package name */
    protected int f12149d;

    /* renamed from: e, reason: collision with root package name */
    protected int f12150e;

    /* renamed from: f, reason: collision with root package name */
    protected long f12151f;

    /* renamed from: g, reason: collision with root package name */
    protected BigDecimal f12152g;

    /* renamed from: h, reason: collision with root package name */
    protected String f12153h;

    /* renamed from: i, reason: collision with root package name */
    protected String f12154i;

    /* renamed from: j, reason: collision with root package name */
    protected String f12155j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f12156k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f12157l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f12158m;

    /* renamed from: n, reason: collision with root package name */
    protected String f12159n;

    /* renamed from: o, reason: collision with root package name */
    protected String f12160o;

    /* renamed from: p, reason: collision with root package name */
    protected String f12161p;

    /* renamed from: q, reason: collision with root package name */
    protected String f12162q;

    /* renamed from: r, reason: collision with root package name */
    protected String f12163r;

    /* renamed from: s, reason: collision with root package name */
    protected String f12164s;

    /* renamed from: t, reason: collision with root package name */
    protected String f12165t;

    /* renamed from: u, reason: collision with root package name */
    protected String f12166u;

    /* renamed from: v, reason: collision with root package name */
    protected String f12167v;

    /* renamed from: w, reason: collision with root package name */
    protected String f12168w;

    /* renamed from: x, reason: collision with root package name */
    protected String f12169x;

    /* renamed from: y, reason: collision with root package name */
    protected String f12170y;

    /* renamed from: z, reason: collision with root package name */
    protected String f12171z;

    public SdtSDSeleccionTarjeta_Level_DetailSdt() {
        this(new u0(SdtSDSeleccionTarjeta_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) J.get(str);
    }

    @k0
    public String getgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Alwayson() {
        return this.F;
    }

    public String getgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Alwayson_gxi() {
        return this.f12166u;
    }

    public String getgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Autbinw() {
        return this.B;
    }

    public String getgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Campobusqueda() {
        return this.f12162q;
    }

    public long getgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Clieid() {
        return this.f12151f;
    }

    public String getgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Codigovermn() {
        return this.f12165t;
    }

    public String getgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Correoelectronico() {
        return this.f12171z;
    }

    public String getgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Descripcionmensaje() {
        return this.f12163r;
    }

    @k0
    public String getgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Flechaseleccion() {
        return this.D;
    }

    public String getgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Flechaseleccion_gxi() {
        return this.f12160o;
    }

    public String getgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Formatoseleccionado() {
        return this.f12168w;
    }

    public BigDecimal getgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Importetotal() {
        return this.f12152g;
    }

    public boolean getgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Ispanel() {
        return this.f12156k;
    }

    @k0
    public String getgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Logo() {
        return this.E;
    }

    public String getgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Logo_gxi() {
        return this.f12164s;
    }

    public String getgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Menuseccion() {
        return this.f12167v;
    }

    public String getgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Origenotp() {
        return this.f12169x;
    }

    public String getgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Pgmname() {
        return this.f12153h;
    }

    public SdtSDTInfoDispositivo getgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Sdtinfodispositivo() {
        if (this.I == null) {
            this.I = new SdtSDTInfoDispositivo(this.remoteHandle, this.context);
        }
        this.f12146a = (byte) 0;
        return this.I;
    }

    public boolean getgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Sdtinfodispositivo_IsNull() {
        return this.I == null;
    }

    public h2.p getgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Sdtsugerenciabusqueda() {
        if (this.H == null) {
            this.H = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f12146a = (byte) 0;
        return this.H;
    }

    public boolean getgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Sdtsugerenciabusqueda_IsNull() {
        return this.H == null;
    }

    public h2.p getgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Sdttarjetae() {
        if (this.G == null) {
            this.G = new h2.p(SdtSDTTarjetaP.class, "SDTTarjetaP", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f12146a = (byte) 0;
        return this.G;
    }

    public boolean getgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Sdttarjetae_IsNull() {
        return this.G == null;
    }

    public String getgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Servjson() {
        return this.C;
    }

    public String getgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Strclieid() {
        return this.A;
    }

    public String getgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Sucursalnombre() {
        return this.f12159n;
    }

    public String getgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Time() {
        return this.f12154i;
    }

    public int getgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Timercarrito() {
        return this.f12150e;
    }

    public String getgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Titulo() {
        return this.f12161p;
    }

    public String getgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Tokenorigen() {
        return this.f12170y;
    }

    public int getgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Totalarticulos() {
        return this.f12149d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f12158m = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12146a = (byte) 1;
        this.f12159n = "";
        this.D = "";
        this.f12160o = "";
        this.f12152g = h2.k.f28513a;
        this.f12161p = "";
        this.f12162q = "";
        this.f12163r = "";
        this.E = "";
        this.f12164s = "";
        this.f12165t = "";
        this.F = "";
        this.f12166u = "";
        this.f12167v = "";
        this.f12168w = "";
        this.f12169x = "";
        this.f12170y = "";
        this.f12153h = "";
        this.f12171z = "";
        this.A = "";
        this.f12154i = "";
        this.B = "";
        this.C = "";
        this.f12155j = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12158m = false;
        this.f12155j = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12148c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12155j) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12147b = (short) 0;
                this.f12157l = false;
                if (d0.strcmp2(jVar.h0(), "Sdttarjetae")) {
                    if (this.G == null) {
                        this.G = new h2.p(SdtSDTTarjetaP.class, "SDTTarjetaP", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.G.S(jVar, "Sdttarjetae");
                    }
                    this.f12157l = true;
                    if (t02 > 0) {
                        this.f12147b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdttarjetae")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                    if (this.H == null) {
                        this.H = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.H.S(jVar, "Sdtsugerenciabusqueda");
                    }
                    this.f12157l = true;
                    if (t02 > 0) {
                        this.f12147b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f12149d = (int) getnumericvalue(jVar.m0());
                    this.f12157l = true;
                    if (t02 > 0) {
                        this.f12147b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalnombre")) {
                    this.f12159n = jVar.m0();
                    this.f12157l = true;
                    if (t02 > 0) {
                        this.f12147b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion")) {
                    this.D = jVar.m0();
                    this.f12157l = true;
                    if (t02 > 0) {
                        this.f12147b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion_GXI")) {
                    this.f12160o = jVar.m0();
                    this.f12157l = true;
                    if (t02 > 0) {
                        this.f12147b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Importetotal")) {
                    this.f12152g = h2.k.f(jVar.m0());
                    this.f12157l = true;
                    if (t02 > 0) {
                        this.f12147b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.f12161p = jVar.m0();
                    this.f12157l = true;
                    if (t02 > 0) {
                        this.f12147b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.f12162q = jVar.m0();
                    this.f12157l = true;
                    if (t02 > 0) {
                        this.f12147b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Descripcionmensaje")) {
                    this.f12163r = jVar.m0();
                    this.f12157l = true;
                    if (t02 > 0) {
                        this.f12147b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Logo")) {
                    this.E = jVar.m0();
                    this.f12157l = true;
                    if (t02 > 0) {
                        this.f12147b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Logo_GXI")) {
                    this.f12164s = jVar.m0();
                    this.f12157l = true;
                    if (t02 > 0) {
                        this.f12147b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Codigovermn")) {
                    this.f12165t = jVar.m0();
                    this.f12157l = true;
                    if (t02 > 0) {
                        this.f12147b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Alwayson")) {
                    this.F = jVar.m0();
                    this.f12157l = true;
                    if (t02 > 0) {
                        this.f12147b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Alwayson_GXI")) {
                    this.f12166u = jVar.m0();
                    this.f12157l = true;
                    if (t02 > 0) {
                        this.f12147b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timercarrito")) {
                    this.f12150e = (int) getnumericvalue(jVar.m0());
                    this.f12157l = true;
                    if (t02 > 0) {
                        this.f12147b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Menuseccion")) {
                    this.f12167v = jVar.m0();
                    this.f12157l = true;
                    if (t02 > 0) {
                        this.f12147b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f12168w = jVar.m0();
                    this.f12157l = true;
                    if (t02 > 0) {
                        this.f12147b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Origenotp")) {
                    this.f12169x = jVar.m0();
                    this.f12157l = true;
                    if (t02 > 0) {
                        this.f12147b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Tokenorigen")) {
                    this.f12170y = jVar.m0();
                    this.f12157l = true;
                    if (t02 > 0) {
                        this.f12147b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Clieid")) {
                    this.f12151f = getnumericvalue(jVar.m0());
                    this.f12157l = true;
                    if (t02 > 0) {
                        this.f12147b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f12153h = jVar.m0();
                    this.f12157l = true;
                    if (t02 > 0) {
                        this.f12147b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Ispanel")) {
                    this.f12156k = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f12157l = true;
                    if (t02 > 0) {
                        this.f12147b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Correoelectronico")) {
                    this.f12171z = jVar.m0();
                    this.f12157l = true;
                    if (t02 > 0) {
                        this.f12147b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Strclieid")) {
                    this.A = jVar.m0();
                    this.f12157l = true;
                    if (t02 > 0) {
                        this.f12147b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Time")) {
                    this.f12154i = jVar.m0();
                    this.f12157l = true;
                    if (t02 > 0) {
                        this.f12147b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sdtinfodispositivo")) {
                    if (this.I == null) {
                        this.I = new SdtSDTInfoDispositivo(this.remoteHandle, this.context);
                    }
                    short readxml = this.I.readxml(jVar, "Sdtinfodispositivo");
                    this.f12157l = true;
                    if (readxml > 0) {
                        this.f12147b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Autbinw")) {
                    this.B = jVar.m0();
                    this.f12157l = true;
                    if (t02 > 0) {
                        this.f12147b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Servjson")) {
                    this.C = jVar.m0();
                    this.f12157l = true;
                    if (t02 > 0) {
                        this.f12147b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12157l) {
                    this.f12147b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12148c = (short) (this.f12148c + 1);
                if (this.f12147b == 0 || this.f12158m) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12155j);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12148c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.e f10 = b2.a.f5233a.f();
        if (this.G != null) {
            for (int i10 = 0; i10 < this.G.size(); i10++) {
                SdtSDTTarjetaP sdtSDTTarjetaP = (SdtSDTTarjetaP) this.G.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTTarjetaP", dVar, f10);
                sdtSDTTarjetaP.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdttarjetae", f10);
        b2.e f11 = b2.a.f5233a.f();
        if (this.H != null) {
            for (int i11 = 0; i11 < this.H.size(); i11++) {
                SdtSDTSugerenciaBusqueda sdtSDTSugerenciaBusqueda = (SdtSDTSugerenciaBusqueda) this.H.elementAt(i11);
                b2.d b11 = b2.a.f5233a.b("", "SDTSugerenciaBusqueda", dVar, f11);
                sdtSDTSugerenciaBusqueda.sdttoentity(b11);
                f11.l(b11);
            }
        }
        dVar.b("Sdtsugerenciabusqueda", f11);
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f12149d, 8, 0)));
        dVar.b("Sucursalnombre", d0.trim(this.f12159n));
        String str = this.D;
        dVar.b("Flechaseleccion", (str == null || str.length() != 0) ? d0.trim(this.D) : h2.r.b(this.f12160o));
        dVar.b("Importetotal", d0.trim(d0.str(this.f12152g, 12, 2)));
        dVar.b("Titulo", d0.trim(this.f12161p));
        dVar.b("Campobusqueda", d0.trim(this.f12162q));
        dVar.b("Descripcionmensaje", d0.trim(this.f12163r));
        String str2 = this.E;
        dVar.b("Logo", (str2 == null || str2.length() != 0) ? d0.trim(this.E) : h2.r.b(this.f12164s));
        dVar.b("Codigovermn", d0.trim(this.f12165t));
        String str3 = this.F;
        dVar.b("Alwayson", (str3 == null || str3.length() != 0) ? d0.trim(this.F) : h2.r.b(this.f12166u));
        dVar.b("Timercarrito", d0.trim(d0.str(this.f12150e, 6, 0)));
        dVar.b("Menuseccion", d0.trim(this.f12167v));
        dVar.b("Formatoseleccionado", d0.trim(this.f12168w));
        dVar.b("Origenotp", d0.trim(this.f12169x));
        dVar.b("Tokenorigen", d0.trim(this.f12170y));
        dVar.b("Clieid", d0.trim(d0.str(this.f12151f, 12, 0)));
        dVar.b("Pgmname", d0.trim(this.f12153h));
        dVar.b("Ispanel", d0.trim(d0.booltostr(this.f12156k)));
        dVar.b("Correoelectronico", d0.trim(this.f12171z));
        dVar.b("Strclieid", d0.trim(this.A));
        dVar.b("Time", d0.trim(this.f12154i));
        b2.d j10 = b2.a.f5233a.j("", "SDTInfoDispositivo", dVar);
        SdtSDTInfoDispositivo sdtSDTInfoDispositivo = this.I;
        if (sdtSDTInfoDispositivo != null) {
            sdtSDTInfoDispositivo.sdttoentity(j10);
        }
        dVar.b("Sdtinfodispositivo", j10);
        dVar.b("Autbinw", d0.trim(this.B));
        dVar.b("Servjson", d0.trim(this.C));
    }

    public void setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Alwayson(String str) {
        this.f12146a = (byte) 0;
        this.F = str;
    }

    public void setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Alwayson_gxi(String str) {
        this.f12146a = (byte) 0;
        this.f12166u = str;
    }

    public void setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Autbinw(String str) {
        this.f12146a = (byte) 0;
        this.B = str;
    }

    public void setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Campobusqueda(String str) {
        this.f12146a = (byte) 0;
        this.f12162q = str;
    }

    public void setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Clieid(long j10) {
        this.f12146a = (byte) 0;
        this.f12151f = j10;
    }

    public void setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Codigovermn(String str) {
        this.f12146a = (byte) 0;
        this.f12165t = str;
    }

    public void setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Correoelectronico(String str) {
        this.f12146a = (byte) 0;
        this.f12171z = str;
    }

    public void setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Descripcionmensaje(String str) {
        this.f12146a = (byte) 0;
        this.f12163r = str;
    }

    public void setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Flechaseleccion(String str) {
        this.f12146a = (byte) 0;
        this.D = str;
    }

    public void setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Flechaseleccion_gxi(String str) {
        this.f12146a = (byte) 0;
        this.f12160o = str;
    }

    public void setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f12146a = (byte) 0;
        this.f12168w = str;
    }

    public void setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Importetotal(BigDecimal bigDecimal) {
        this.f12146a = (byte) 0;
        this.f12152g = bigDecimal;
    }

    public void setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Ispanel(boolean z10) {
        this.f12146a = (byte) 0;
        this.f12156k = z10;
    }

    public void setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Logo(String str) {
        this.f12146a = (byte) 0;
        this.E = str;
    }

    public void setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Logo_gxi(String str) {
        this.f12146a = (byte) 0;
        this.f12164s = str;
    }

    public void setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Menuseccion(String str) {
        this.f12146a = (byte) 0;
        this.f12167v = str;
    }

    public void setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Origenotp(String str) {
        this.f12146a = (byte) 0;
        this.f12169x = str;
    }

    public void setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Pgmname(String str) {
        this.f12146a = (byte) 0;
        this.f12153h = str;
    }

    public void setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Sdtinfodispositivo(SdtSDTInfoDispositivo sdtSDTInfoDispositivo) {
        this.f12146a = (byte) 0;
        this.I = sdtSDTInfoDispositivo;
    }

    public void setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Sdtinfodispositivo_SetNull() {
        this.I = null;
    }

    public void setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Sdtsugerenciabusqueda(h2.p pVar) {
        this.f12146a = (byte) 0;
        this.H = pVar;
    }

    public void setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Sdtsugerenciabusqueda_SetNull() {
        this.H = null;
    }

    public void setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Sdttarjetae(h2.p pVar) {
        this.f12146a = (byte) 0;
        this.G = pVar;
    }

    public void setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Sdttarjetae_SetNull() {
        this.G = null;
    }

    public void setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Servjson(String str) {
        this.f12146a = (byte) 0;
        this.C = str;
    }

    public void setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Strclieid(String str) {
        this.f12146a = (byte) 0;
        this.A = str;
    }

    public void setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Sucursalnombre(String str) {
        this.f12146a = (byte) 0;
        this.f12159n = str;
    }

    public void setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Time(String str) {
        this.f12146a = (byte) 0;
        this.f12154i = str;
    }

    public void setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Timercarrito(int i10) {
        this.f12146a = (byte) 0;
        this.f12150e = i10;
    }

    public void setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Titulo(String str) {
        this.f12146a = (byte) 0;
        this.f12161p = str;
    }

    public void setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Tokenorigen(String str) {
        this.f12146a = (byte) 0;
        this.f12170y = str;
    }

    public void setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Totalarticulos(int i10) {
        this.f12146a = (byte) 0;
        this.f12149d = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDSeleccionTarjeta_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.G != null) {
            this.G.e0(kVar, "Sdttarjetae", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        if (this.H != null) {
            this.H.e0(kVar, "Sdtsugerenciabusqueda", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f12149d, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalnombre", this.f12159n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion", this.D);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion_GXI", this.f12160o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Importetotal", d0.trim(d0.strNoRound(this.f12152g, 12, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Titulo", this.f12161p);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.f12162q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Descripcionmensaje", this.f12163r);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Logo", this.E);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Logo_GXI", this.f12164s);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Codigovermn", this.f12165t);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Alwayson", this.F);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Alwayson_GXI", this.f12166u);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timercarrito", d0.trim(d0.str(this.f12150e, 6, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Menuseccion", this.f12167v);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f12168w);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Origenotp", this.f12169x);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Tokenorigen", this.f12170y);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Clieid", d0.trim(d0.str(this.f12151f, 12, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f12153h);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Ispanel", d0.booltostr(this.f12156k));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Correoelectronico", this.f12171z);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Strclieid", this.A);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Time", this.f12154i);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        if (this.I != null) {
            this.I.writexml(kVar, "Sdtinfodispositivo", d0.strcmp(str2, "http://tempuri.org/") != 0 ? "http://tempuri.org/" : "[*:nosend]http://tempuri.org/");
        }
        kVar.s("Autbinw", this.B);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Servjson", this.C);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDSeleccionTarjeta_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDSeleccionTarjeta_Level_DetailSdt");
        this.G = null;
        this.H = null;
        this.I = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDSeleccionTarjeta_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDSeleccionTarjeta_Level_DetailSdt");
        this.G = null;
        this.H = null;
        this.I = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.G;
        if (pVar != null) {
            AddObjectProperty("Sdttarjetae", pVar, false, false);
        }
        h2.p pVar2 = this.H;
        if (pVar2 != null) {
            AddObjectProperty("Sdtsugerenciabusqueda", pVar2, false, false);
        }
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f12149d), false, false);
        AddObjectProperty("Sucursalnombre", this.f12159n, false, false);
        AddObjectProperty("Flechaseleccion", this.D, false, false);
        AddObjectProperty("Flechaseleccion_GXI", this.f12160o, false, false);
        AddObjectProperty("Importetotal", this.f12152g, false, false);
        AddObjectProperty("Titulo", this.f12161p, false, false);
        AddObjectProperty("Campobusqueda", this.f12162q, false, false);
        AddObjectProperty("Descripcionmensaje", this.f12163r, false, false);
        AddObjectProperty("Logo", this.E, false, false);
        AddObjectProperty("Logo_GXI", this.f12164s, false, false);
        AddObjectProperty("Codigovermn", this.f12165t, false, false);
        AddObjectProperty("Alwayson", this.F, false, false);
        AddObjectProperty("Alwayson_GXI", this.f12166u, false, false);
        AddObjectProperty("Timercarrito", Integer.valueOf(this.f12150e), false, false);
        AddObjectProperty("Menuseccion", this.f12167v, false, false);
        AddObjectProperty("Formatoseleccionado", this.f12168w, false, false);
        AddObjectProperty("Origenotp", this.f12169x, false, false);
        AddObjectProperty("Tokenorigen", this.f12170y, false, false);
        AddObjectProperty("Clieid", Long.valueOf(this.f12151f), false, false);
        AddObjectProperty("Pgmname", this.f12153h, false, false);
        AddObjectProperty("Ispanel", Boolean.valueOf(this.f12156k), false, false);
        AddObjectProperty("Correoelectronico", this.f12171z, false, false);
        AddObjectProperty("Strclieid", this.A, false, false);
        AddObjectProperty("Time", this.f12154i, false, false);
        SdtSDTInfoDispositivo sdtSDTInfoDispositivo = this.I;
        if (sdtSDTInfoDispositivo != null) {
            AddObjectProperty("Sdtinfodispositivo", sdtSDTInfoDispositivo, false, false);
        }
        AddObjectProperty("Autbinw", this.B, false, false);
        AddObjectProperty("Servjson", this.C, false, false);
    }
}
