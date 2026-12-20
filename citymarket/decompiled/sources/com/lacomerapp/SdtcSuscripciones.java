package com.lacomerapp;

import h2.b0;
import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtcSuscripciones extends com.genexus.xml.c {

    /* renamed from: v, reason: collision with root package name */
    private static HashMap f15299v = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15300a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f15301b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f15302c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f15303d;

    /* renamed from: e, reason: collision with root package name */
    protected short f15304e;

    /* renamed from: f, reason: collision with root package name */
    protected short f15305f;

    /* renamed from: g, reason: collision with root package name */
    protected short f15306g;

    /* renamed from: h, reason: collision with root package name */
    protected short f15307h;

    /* renamed from: i, reason: collision with root package name */
    protected short f15308i;

    /* renamed from: j, reason: collision with root package name */
    protected short f15309j;

    /* renamed from: k, reason: collision with root package name */
    protected BigDecimal f15310k;

    /* renamed from: l, reason: collision with root package name */
    protected BigDecimal f15311l;

    /* renamed from: m, reason: collision with root package name */
    protected String f15312m;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f15313n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f15314o;

    /* renamed from: p, reason: collision with root package name */
    protected String f15315p;

    /* renamed from: q, reason: collision with root package name */
    protected String f15316q;

    /* renamed from: r, reason: collision with root package name */
    protected String f15317r;

    /* renamed from: s, reason: collision with root package name */
    protected b0 f15318s;

    /* renamed from: t, reason: collision with root package name */
    protected SdtcSuscripciones_reglas f15319t;

    /* renamed from: u, reason: collision with root package name */
    protected SdtcSuscripciones_periodo f15320u;

    public SdtcSuscripciones() {
        this(new u0(SdtcSuscripciones.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15299v.get(str);
    }

    public String getgxTv_SdtcSuscripciones_Artdes() {
        return this.f15317r;
    }

    public String getgxTv_SdtcSuscripciones_Artean() {
        return this.f15316q;
    }

    public BigDecimal getgxTv_SdtcSuscripciones_Artprlin() {
        return this.f15311l;
    }

    public b0 getgxTv_SdtcSuscripciones_Beneficios() {
        if (this.f15318s == null) {
            this.f15318s = new b0(String.class, "internal", "");
        }
        this.f15303d = (byte) 0;
        this.f15300a = (byte) 0;
        return this.f15318s;
    }

    public boolean getgxTv_SdtcSuscripciones_Beneficios_IsNull() {
        return this.f15318s == null;
    }

    public byte getgxTv_SdtcSuscripciones_Beneficios_N() {
        return this.f15303d;
    }

    public short getgxTv_SdtcSuscripciones_Diaspreviosrenovacion() {
        return this.f15307h;
    }

    public short getgxTv_SdtcSuscripciones_Idsuscripcion() {
        return this.f15306g;
    }

    public short getgxTv_SdtcSuscripciones_Limitecancelacion() {
        return this.f15305f;
    }

    public SdtcSuscripciones_periodo getgxTv_SdtcSuscripciones_Periodo() {
        if (this.f15320u == null) {
            this.f15320u = new SdtcSuscripciones_periodo(this.remoteHandle, this.context);
        }
        this.f15302c = (byte) 0;
        this.f15300a = (byte) 0;
        return this.f15320u;
    }

    public boolean getgxTv_SdtcSuscripciones_Periodo_IsNull() {
        return this.f15320u == null;
    }

    public byte getgxTv_SdtcSuscripciones_Periodo_N() {
        return this.f15302c;
    }

    public BigDecimal getgxTv_SdtcSuscripciones_Precio() {
        return this.f15310k;
    }

    public SdtcSuscripciones_reglas getgxTv_SdtcSuscripciones_Reglas() {
        if (this.f15319t == null) {
            this.f15319t = new SdtcSuscripciones_reglas(this.remoteHandle, this.context);
        }
        this.f15301b = (byte) 0;
        this.f15300a = (byte) 0;
        return this.f15319t;
    }

    public boolean getgxTv_SdtcSuscripciones_Reglas_IsNull() {
        return this.f15319t == null;
    }

    public byte getgxTv_SdtcSuscripciones_Reglas_N() {
        return this.f15301b;
    }

    public short getgxTv_SdtcSuscripciones_Tiporecurrencia() {
        return this.f15304e;
    }

    public String getgxTv_SdtcSuscripciones_Titulo() {
        return this.f15315p;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f15314o = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f15310k = bigDecimal;
        this.f15300a = (byte) 1;
        this.f15301b = (byte) 1;
        this.f15302c = (byte) 1;
        this.f15315p = "";
        this.f15311l = bigDecimal;
        this.f15316q = "";
        this.f15317r = "";
        this.f15303d = (byte) 1;
        this.f15312m = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15314o = false;
        this.f15312m = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15309j = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15312m) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15308i = (short) 0;
                this.f15313n = false;
                if (d0.strcmp2(jVar.h0(), "precio")) {
                    this.f15310k = h2.k.f(jVar.m0());
                    this.f15313n = true;
                    if (t02 > 0) {
                        this.f15308i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "reglas")) {
                    if (this.f15319t == null) {
                        this.f15319t = new SdtcSuscripciones_reglas(this.remoteHandle, this.context);
                    }
                    short readxml = this.f15319t.readxml(jVar, "reglas");
                    this.f15313n = true;
                    if (readxml > 0) {
                        this.f15308i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipoRecurrencia")) {
                    this.f15304e = (short) getnumericvalue(jVar.m0());
                    this.f15313n = true;
                    if (t02 > 0) {
                        this.f15308i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "periodo")) {
                    if (this.f15320u == null) {
                        this.f15320u = new SdtcSuscripciones_periodo(this.remoteHandle, this.context);
                    }
                    short readxml2 = this.f15320u.readxml(jVar, "periodo");
                    this.f15313n = true;
                    if (readxml2 > 0) {
                        this.f15308i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "limiteCancelacion")) {
                    this.f15305f = (short) getnumericvalue(jVar.m0());
                    this.f15313n = true;
                    if (t02 > 0) {
                        this.f15308i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "idSuscripcion")) {
                    this.f15306g = (short) getnumericvalue(jVar.m0());
                    this.f15313n = true;
                    if (t02 > 0) {
                        this.f15308i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "titulo")) {
                    this.f15315p = jVar.m0();
                    this.f15313n = true;
                    if (t02 > 0) {
                        this.f15308i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artPrlin")) {
                    this.f15311l = h2.k.f(jVar.m0());
                    this.f15313n = true;
                    if (t02 > 0) {
                        this.f15308i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "diasPreviosRenovacion")) {
                    this.f15307h = (short) getnumericvalue(jVar.m0());
                    this.f15313n = true;
                    if (t02 > 0) {
                        this.f15308i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artEan")) {
                    this.f15316q = jVar.m0();
                    this.f15313n = true;
                    if (t02 > 0) {
                        this.f15308i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artDes")) {
                    this.f15317r = jVar.m0();
                    this.f15313n = true;
                    if (t02 > 0) {
                        this.f15308i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "beneficios")) {
                    if (this.f15318s == null) {
                        this.f15318s = new b0(String.class, "internal", "");
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f15318s.T(jVar, "beneficios", "Item");
                    }
                    this.f15313n = true;
                    if (t02 > 0) {
                        this.f15308i = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "beneficios")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f15313n) {
                    this.f15308i = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15309j = (short) (this.f15309j + 1);
                if (this.f15308i == 0 || this.f15314o) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15312m);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15309j * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("precio", d0.trim(d0.str(this.f15310k, 10, 2)));
        b2.d j10 = b2.a.f5233a.j("", "cSuscripciones.reglas", dVar);
        SdtcSuscripciones_reglas sdtcSuscripciones_reglas = this.f15319t;
        if (sdtcSuscripciones_reglas != null) {
            sdtcSuscripciones_reglas.sdttoentity(j10);
        }
        dVar.b("reglas", j10);
        dVar.b("tipoRecurrencia", d0.trim(d0.str(this.f15304e, 4, 0)));
        b2.d j11 = b2.a.f5233a.j("", "cSuscripciones.periodo", dVar);
        SdtcSuscripciones_periodo sdtcSuscripciones_periodo = this.f15320u;
        if (sdtcSuscripciones_periodo != null) {
            sdtcSuscripciones_periodo.sdttoentity(j11);
        }
        dVar.b("periodo", j11);
        dVar.b("limiteCancelacion", d0.trim(d0.str(this.f15305f, 4, 0)));
        dVar.b("idSuscripcion", d0.trim(d0.str(this.f15306g, 4, 0)));
        dVar.b("titulo", d0.trim(this.f15315p));
        dVar.b("artPrlin", d0.trim(d0.str(this.f15311l, 10, 2)));
        dVar.b("diasPreviosRenovacion", d0.trim(d0.str(this.f15307h, 4, 0)));
        dVar.b("artEan", d0.trim(this.f15316q));
        dVar.b("artDes", d0.trim(this.f15317r));
        b0 b0Var = this.f15318s;
        if (b0Var != null) {
            dVar.b("beneficios", b0Var.W());
        }
    }

    public void setgxTv_SdtcSuscripciones_Artdes(String str) {
        this.f15300a = (byte) 0;
        this.f15317r = str;
    }

    public void setgxTv_SdtcSuscripciones_Artean(String str) {
        this.f15300a = (byte) 0;
        this.f15316q = str;
    }

    public void setgxTv_SdtcSuscripciones_Artprlin(BigDecimal bigDecimal) {
        this.f15300a = (byte) 0;
        this.f15311l = bigDecimal;
    }

    public void setgxTv_SdtcSuscripciones_Beneficios(b0 b0Var) {
        this.f15303d = (byte) 0;
        this.f15300a = (byte) 0;
        this.f15318s = b0Var;
    }

    public void setgxTv_SdtcSuscripciones_Beneficios_SetNull() {
        this.f15303d = (byte) 1;
        this.f15318s = null;
    }

    public void setgxTv_SdtcSuscripciones_Diaspreviosrenovacion(short s10) {
        this.f15300a = (byte) 0;
        this.f15307h = s10;
    }

    public void setgxTv_SdtcSuscripciones_Idsuscripcion(short s10) {
        this.f15300a = (byte) 0;
        this.f15306g = s10;
    }

    public void setgxTv_SdtcSuscripciones_Limitecancelacion(short s10) {
        this.f15300a = (byte) 0;
        this.f15305f = s10;
    }

    public void setgxTv_SdtcSuscripciones_Periodo(SdtcSuscripciones_periodo sdtcSuscripciones_periodo) {
        this.f15302c = (byte) 0;
        this.f15300a = (byte) 0;
        this.f15320u = sdtcSuscripciones_periodo;
    }

    public void setgxTv_SdtcSuscripciones_Periodo_SetNull() {
        this.f15302c = (byte) 1;
        this.f15320u = null;
    }

    public void setgxTv_SdtcSuscripciones_Precio(BigDecimal bigDecimal) {
        this.f15300a = (byte) 0;
        this.f15310k = bigDecimal;
    }

    public void setgxTv_SdtcSuscripciones_Reglas(SdtcSuscripciones_reglas sdtcSuscripciones_reglas) {
        this.f15301b = (byte) 0;
        this.f15300a = (byte) 0;
        this.f15319t = sdtcSuscripciones_reglas;
    }

    public void setgxTv_SdtcSuscripciones_Reglas_SetNull() {
        this.f15301b = (byte) 1;
        this.f15319t = null;
    }

    public void setgxTv_SdtcSuscripciones_Tiporecurrencia(short s10) {
        this.f15300a = (byte) 0;
        this.f15304e = s10;
    }

    public void setgxTv_SdtcSuscripciones_Titulo(String str) {
        this.f15300a = (byte) 0;
        this.f15315p = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtcSuscripciones(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtcSuscripciones");
        this.f15318s = null;
        this.f15319t = null;
        this.f15320u = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "cSuscripciones";
        }
        if (d0.strcmp("", str2) == 0) {
            str2 = "LaComerApp_PerfHorario";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("precio", d0.trim(d0.strNoRound(this.f15310k, 10, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f15319t != null) {
            this.f15319t.writexml(kVar, "reglas", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.s("tipoRecurrencia", d0.trim(d0.str(this.f15304e, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f15320u != null) {
            this.f15320u.writexml(kVar, "periodo", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.s("limiteCancelacion", d0.trim(d0.str(this.f15305f, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("idSuscripcion", d0.trim(d0.str(this.f15306g, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("titulo", this.f15315p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artPrlin", d0.trim(d0.strNoRound(this.f15311l, 10, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("diasPreviosRenovacion", d0.trim(d0.str(this.f15307h, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artEan", this.f15316q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artDes", this.f15317r);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f15318s != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f15318s.f0(kVar, "beneficios", str3, "Item", str3);
        }
        kVar.t();
    }

    public SdtcSuscripciones(u0 u0Var) {
        super(u0Var, "SdtcSuscripciones");
        this.f15318s = null;
        this.f15319t = null;
        this.f15320u = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("precio", this.f15310k, false, false);
        SdtcSuscripciones_reglas sdtcSuscripciones_reglas = this.f15319t;
        if (sdtcSuscripciones_reglas != null) {
            AddObjectProperty("reglas", sdtcSuscripciones_reglas, false, false);
        }
        AddObjectProperty("tipoRecurrencia", Short.valueOf(this.f15304e), false, false);
        SdtcSuscripciones_periodo sdtcSuscripciones_periodo = this.f15320u;
        if (sdtcSuscripciones_periodo != null) {
            AddObjectProperty("periodo", sdtcSuscripciones_periodo, false, false);
        }
        AddObjectProperty("limiteCancelacion", Short.valueOf(this.f15305f), false, false);
        AddObjectProperty("idSuscripcion", Short.valueOf(this.f15306g), false, false);
        AddObjectProperty("titulo", this.f15315p, false, false);
        AddObjectProperty("artPrlin", this.f15311l, false, false);
        AddObjectProperty("diasPreviosRenovacion", Short.valueOf(this.f15307h), false, false);
        AddObjectProperty("artEan", this.f15316q, false, false);
        AddObjectProperty("artDes", this.f15317r, false, false);
        b0 b0Var = this.f15318s;
        if (b0Var != null) {
            AddObjectProperty("beneficios", b0Var, false, false);
        }
    }
}
