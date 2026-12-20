package com.lacomerapp;

import h2.b0;
import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsd_PagoSuscripcion_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: x, reason: collision with root package name */
    private static HashMap f15658x = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15659a;

    /* renamed from: b, reason: collision with root package name */
    protected short f15660b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15661c;

    /* renamed from: d, reason: collision with root package name */
    protected int f15662d;

    /* renamed from: e, reason: collision with root package name */
    protected int f15663e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f15664f;

    /* renamed from: g, reason: collision with root package name */
    protected String f15665g;

    /* renamed from: h, reason: collision with root package name */
    protected String f15666h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f15667i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f15668j;

    /* renamed from: k, reason: collision with root package name */
    protected String f15669k;

    /* renamed from: l, reason: collision with root package name */
    protected String f15670l;

    /* renamed from: m, reason: collision with root package name */
    protected String f15671m;

    /* renamed from: n, reason: collision with root package name */
    protected String f15672n;

    /* renamed from: o, reason: collision with root package name */
    protected String f15673o;

    /* renamed from: p, reason: collision with root package name */
    protected String f15674p;

    /* renamed from: q, reason: collision with root package name */
    protected String f15675q;

    /* renamed from: r, reason: collision with root package name */
    protected String f15676r;

    /* renamed from: s, reason: collision with root package name */
    protected String f15677s;

    /* renamed from: t, reason: collision with root package name */
    protected b0 f15678t;

    /* renamed from: u, reason: collision with root package name */
    protected h2.p f15679u;

    /* renamed from: v, reason: collision with root package name */
    protected h2.p f15680v;

    /* renamed from: w, reason: collision with root package name */
    protected SdtcSuscripciones f15681w;

    public Sdtsd_PagoSuscripcion_Level_DetailSdt() {
        this(new u0(Sdtsd_PagoSuscripcion_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15658x.get(str);
    }

    public String getgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Campobusqueda() {
        return this.f15674p;
    }

    public b0 getgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Cbeneficios() {
        if (this.f15678t == null) {
            this.f15678t = new b0(String.class, "internal", "");
        }
        this.f15659a = (byte) 0;
        return this.f15678t;
    }

    public boolean getgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Cbeneficios_IsNull() {
        return this.f15678t == null;
    }

    public String getgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Component() {
        return this.f15672n;
    }

    public SdtcSuscripciones getgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Csuscripciones() {
        if (this.f15681w == null) {
            this.f15681w = new SdtcSuscripciones(this.remoteHandle, this.context);
        }
        this.f15659a = (byte) 0;
        return this.f15681w;
    }

    public boolean getgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Csuscripciones_IsNull() {
        return this.f15681w == null;
    }

    public String getgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Descripcionmensaje() {
        return this.f15673o;
    }

    @k0
    public String getgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Flechaseleccion() {
        return this.f15677s;
    }

    public String getgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Flechaseleccion_gxi() {
        return this.f15670l;
    }

    public String getgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Formatoseleccionado() {
        return this.f15675q;
    }

    public BigDecimal getgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Importetotal() {
        return this.f15664f;
    }

    public String getgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Menuseccion() {
        return this.f15676r;
    }

    public String getgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Pgmname() {
        return this.f15665g;
    }

    public h2.p getgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Sdt_opcionespago() {
        if (this.f15679u == null) {
            this.f15679u = new h2.p(Sdtsdt_OpcionesPago_sdt_OpcionesPagoItem.class, "sdt_OpcionesPagoItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f15659a = (byte) 0;
        return this.f15679u;
    }

    public boolean getgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Sdt_opcionespago_IsNull() {
        return this.f15679u == null;
    }

    public h2.p getgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Sdtsugerenciabusqueda() {
        if (this.f15680v == null) {
            this.f15680v = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f15659a = (byte) 0;
        return this.f15680v;
    }

    public boolean getgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Sdtsugerenciabusqueda_IsNull() {
        return this.f15680v == null;
    }

    public String getgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Sucursalnombre() {
        return this.f15669k;
    }

    public int getgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Timercarrito() {
        return this.f15663e;
    }

    public String getgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Titulo() {
        return this.f15671m;
    }

    public int getgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Totalarticulos() {
        return this.f15662d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f15668j = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15659a = (byte) 1;
        this.f15669k = "";
        this.f15677s = "";
        this.f15670l = "";
        this.f15664f = h2.k.f28513a;
        this.f15671m = "";
        this.f15672n = "";
        this.f15673o = "";
        this.f15674p = "";
        this.f15675q = "";
        this.f15676r = "";
        this.f15665g = "";
        this.f15666h = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15668j = false;
        this.f15666h = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15661c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15666h) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15660b = (short) 0;
                this.f15667i = false;
                if (d0.strcmp2(jVar.h0(), "Cbeneficios")) {
                    if (this.f15678t == null) {
                        this.f15678t = new b0(String.class, "internal", "");
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f15678t.S(jVar, "Cbeneficios");
                    }
                    this.f15667i = true;
                    if (t02 > 0) {
                        this.f15660b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Cbeneficios")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Sdt_opcionespago")) {
                    if (this.f15679u == null) {
                        this.f15679u = new h2.p(Sdtsdt_OpcionesPago_sdt_OpcionesPagoItem.class, "sdt_OpcionesPagoItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f15679u.S(jVar, "Sdt_opcionespago");
                    }
                    this.f15667i = true;
                    if (t02 > 0) {
                        this.f15660b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdt_opcionespago")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                    if (this.f15680v == null) {
                        this.f15680v = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f15680v.S(jVar, "Sdtsugerenciabusqueda");
                    }
                    this.f15667i = true;
                    if (t02 > 0) {
                        this.f15660b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f15662d = (int) getnumericvalue(jVar.m0());
                    this.f15667i = true;
                    if (t02 > 0) {
                        this.f15660b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalnombre")) {
                    this.f15669k = jVar.m0();
                    this.f15667i = true;
                    if (t02 > 0) {
                        this.f15660b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion")) {
                    this.f15677s = jVar.m0();
                    this.f15667i = true;
                    if (t02 > 0) {
                        this.f15660b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion_GXI")) {
                    this.f15670l = jVar.m0();
                    this.f15667i = true;
                    if (t02 > 0) {
                        this.f15660b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Importetotal")) {
                    this.f15664f = h2.k.f(jVar.m0());
                    this.f15667i = true;
                    if (t02 > 0) {
                        this.f15660b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.f15671m = jVar.m0();
                    this.f15667i = true;
                    if (t02 > 0) {
                        this.f15660b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Csuscripciones")) {
                    if (this.f15681w == null) {
                        this.f15681w = new SdtcSuscripciones(this.remoteHandle, this.context);
                    }
                    short readxml = this.f15681w.readxml(jVar, "Csuscripciones");
                    this.f15667i = true;
                    if (readxml > 0) {
                        this.f15660b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Component")) {
                    this.f15672n = jVar.m0();
                    this.f15667i = true;
                    if (t02 > 0) {
                        this.f15660b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Descripcionmensaje")) {
                    this.f15673o = jVar.m0();
                    this.f15667i = true;
                    if (t02 > 0) {
                        this.f15660b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.f15674p = jVar.m0();
                    this.f15667i = true;
                    if (t02 > 0) {
                        this.f15660b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timercarrito")) {
                    this.f15663e = (int) getnumericvalue(jVar.m0());
                    this.f15667i = true;
                    if (t02 > 0) {
                        this.f15660b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f15675q = jVar.m0();
                    this.f15667i = true;
                    if (t02 > 0) {
                        this.f15660b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Menuseccion")) {
                    this.f15676r = jVar.m0();
                    this.f15667i = true;
                    if (t02 > 0) {
                        this.f15660b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f15665g = jVar.m0();
                    this.f15667i = true;
                    if (t02 > 0) {
                        this.f15660b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15667i) {
                    this.f15660b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15661c = (short) (this.f15661c + 1);
                if (this.f15660b == 0 || this.f15668j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15666h);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15661c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b0 b0Var = this.f15678t;
        if (b0Var != null) {
            dVar.b("Cbeneficios", b0Var.W());
        }
        b2.e f10 = b2.a.f5233a.f();
        if (this.f15679u != null) {
            for (int i10 = 0; i10 < this.f15679u.size(); i10++) {
                Sdtsdt_OpcionesPago_sdt_OpcionesPagoItem sdtsdt_OpcionesPago_sdt_OpcionesPagoItem = (Sdtsdt_OpcionesPago_sdt_OpcionesPagoItem) this.f15679u.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "sdt_OpcionesPago.sdt_OpcionesPagoItem", dVar, f10);
                sdtsdt_OpcionesPago_sdt_OpcionesPagoItem.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdt_opcionespago", f10);
        b2.e f11 = b2.a.f5233a.f();
        if (this.f15680v != null) {
            for (int i11 = 0; i11 < this.f15680v.size(); i11++) {
                SdtSDTSugerenciaBusqueda sdtSDTSugerenciaBusqueda = (SdtSDTSugerenciaBusqueda) this.f15680v.elementAt(i11);
                b2.d b11 = b2.a.f5233a.b("", "SDTSugerenciaBusqueda", dVar, f11);
                sdtSDTSugerenciaBusqueda.sdttoentity(b11);
                f11.l(b11);
            }
        }
        dVar.b("Sdtsugerenciabusqueda", f11);
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f15662d, 8, 0)));
        dVar.b("Sucursalnombre", d0.trim(this.f15669k));
        String str = this.f15677s;
        dVar.b("Flechaseleccion", (str == null || str.length() != 0) ? d0.trim(this.f15677s) : h2.r.b(this.f15670l));
        dVar.b("Importetotal", d0.trim(d0.str(this.f15664f, 12, 2)));
        dVar.b("Titulo", d0.trim(this.f15671m));
        b2.d j10 = b2.a.f5233a.j("", "cSuscripciones", dVar);
        SdtcSuscripciones sdtcSuscripciones = this.f15681w;
        if (sdtcSuscripciones != null) {
            sdtcSuscripciones.sdttoentity(j10);
        }
        dVar.b("Csuscripciones", j10);
        dVar.b("Component", d0.trim(this.f15672n));
        dVar.b("Descripcionmensaje", d0.trim(this.f15673o));
        dVar.b("Campobusqueda", d0.trim(this.f15674p));
        dVar.b("Timercarrito", d0.trim(d0.str(this.f15663e, 6, 0)));
        dVar.b("Formatoseleccionado", d0.trim(this.f15675q));
        dVar.b("Menuseccion", d0.trim(this.f15676r));
        dVar.b("Pgmname", d0.trim(this.f15665g));
    }

    public void setgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Campobusqueda(String str) {
        this.f15659a = (byte) 0;
        this.f15674p = str;
    }

    public void setgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Cbeneficios(b0 b0Var) {
        this.f15659a = (byte) 0;
        this.f15678t = b0Var;
    }

    public void setgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Cbeneficios_SetNull() {
        this.f15678t = null;
    }

    public void setgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Component(String str) {
        this.f15659a = (byte) 0;
        this.f15672n = str;
    }

    public void setgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Csuscripciones(SdtcSuscripciones sdtcSuscripciones) {
        this.f15659a = (byte) 0;
        this.f15681w = sdtcSuscripciones;
    }

    public void setgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Csuscripciones_SetNull() {
        this.f15681w = null;
    }

    public void setgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Descripcionmensaje(String str) {
        this.f15659a = (byte) 0;
        this.f15673o = str;
    }

    public void setgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Flechaseleccion(String str) {
        this.f15659a = (byte) 0;
        this.f15677s = str;
    }

    public void setgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Flechaseleccion_gxi(String str) {
        this.f15659a = (byte) 0;
        this.f15670l = str;
    }

    public void setgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f15659a = (byte) 0;
        this.f15675q = str;
    }

    public void setgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Importetotal(BigDecimal bigDecimal) {
        this.f15659a = (byte) 0;
        this.f15664f = bigDecimal;
    }

    public void setgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Menuseccion(String str) {
        this.f15659a = (byte) 0;
        this.f15676r = str;
    }

    public void setgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Pgmname(String str) {
        this.f15659a = (byte) 0;
        this.f15665g = str;
    }

    public void setgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Sdt_opcionespago(h2.p pVar) {
        this.f15659a = (byte) 0;
        this.f15679u = pVar;
    }

    public void setgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Sdt_opcionespago_SetNull() {
        this.f15679u = null;
    }

    public void setgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Sdtsugerenciabusqueda(h2.p pVar) {
        this.f15659a = (byte) 0;
        this.f15680v = pVar;
    }

    public void setgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Sdtsugerenciabusqueda_SetNull() {
        this.f15680v = null;
    }

    public void setgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Sucursalnombre(String str) {
        this.f15659a = (byte) 0;
        this.f15669k = str;
    }

    public void setgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Timercarrito(int i10) {
        this.f15659a = (byte) 0;
        this.f15663e = i10;
    }

    public void setgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Titulo(String str) {
        this.f15659a = (byte) 0;
        this.f15671m = str;
    }

    public void setgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Totalarticulos(int i10) {
        this.f15659a = (byte) 0;
        this.f15662d = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sd_PagoSuscripcion_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f15678t != null) {
            this.f15678t.e0(kVar, "Cbeneficios", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        if (this.f15679u != null) {
            this.f15679u.e0(kVar, "Sdt_opcionespago", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        if (this.f15680v != null) {
            this.f15680v.e0(kVar, "Sdtsugerenciabusqueda", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f15662d, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalnombre", this.f15669k);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion", this.f15677s);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion_GXI", this.f15670l);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Importetotal", d0.trim(d0.strNoRound(this.f15664f, 12, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Titulo", this.f15671m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        if (this.f15681w != null) {
            this.f15681w.writexml(kVar, "Csuscripciones", d0.strcmp(str2, "http://tempuri.org/") != 0 ? "http://tempuri.org/" : "[*:nosend]http://tempuri.org/");
        }
        kVar.s("Component", this.f15672n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Descripcionmensaje", this.f15673o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.f15674p);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timercarrito", d0.trim(d0.str(this.f15663e, 6, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f15675q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Menuseccion", this.f15676r);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f15665g);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public Sdtsd_PagoSuscripcion_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsd_PagoSuscripcion_Level_DetailSdt");
        this.f15678t = null;
        this.f15679u = null;
        this.f15680v = null;
        this.f15681w = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public Sdtsd_PagoSuscripcion_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "Sdtsd_PagoSuscripcion_Level_DetailSdt");
        this.f15678t = null;
        this.f15679u = null;
        this.f15680v = null;
        this.f15681w = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        b0 b0Var = this.f15678t;
        if (b0Var != null) {
            AddObjectProperty("Cbeneficios", b0Var, false, false);
        }
        h2.p pVar = this.f15679u;
        if (pVar != null) {
            AddObjectProperty("Sdt_opcionespago", pVar, false, false);
        }
        h2.p pVar2 = this.f15680v;
        if (pVar2 != null) {
            AddObjectProperty("Sdtsugerenciabusqueda", pVar2, false, false);
        }
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f15662d), false, false);
        AddObjectProperty("Sucursalnombre", this.f15669k, false, false);
        AddObjectProperty("Flechaseleccion", this.f15677s, false, false);
        AddObjectProperty("Flechaseleccion_GXI", this.f15670l, false, false);
        AddObjectProperty("Importetotal", this.f15664f, false, false);
        AddObjectProperty("Titulo", this.f15671m, false, false);
        SdtcSuscripciones sdtcSuscripciones = this.f15681w;
        if (sdtcSuscripciones != null) {
            AddObjectProperty("Csuscripciones", sdtcSuscripciones, false, false);
        }
        AddObjectProperty("Component", this.f15672n, false, false);
        AddObjectProperty("Descripcionmensaje", this.f15673o, false, false);
        AddObjectProperty("Campobusqueda", this.f15674p, false, false);
        AddObjectProperty("Timercarrito", Integer.valueOf(this.f15663e), false, false);
        AddObjectProperty("Formatoseleccionado", this.f15675q, false, false);
        AddObjectProperty("Menuseccion", this.f15676r, false, false);
        AddObjectProperty("Pgmname", this.f15665g, false, false);
    }
}
