package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.b0;
import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsdt_Suscripciones_suscripcionesItem extends com.genexus.xml.c {

    /* renamed from: w, reason: collision with root package name */
    private static HashMap f16772w = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16773a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f16774b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f16775c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f16776d;

    /* renamed from: e, reason: collision with root package name */
    protected short f16777e;

    /* renamed from: f, reason: collision with root package name */
    protected short f16778f;

    /* renamed from: g, reason: collision with root package name */
    protected short f16779g;

    /* renamed from: h, reason: collision with root package name */
    protected short f16780h;

    /* renamed from: i, reason: collision with root package name */
    protected short f16781i;

    /* renamed from: j, reason: collision with root package name */
    protected short f16782j;

    /* renamed from: k, reason: collision with root package name */
    protected BigDecimal f16783k;

    /* renamed from: l, reason: collision with root package name */
    protected BigDecimal f16784l;

    /* renamed from: m, reason: collision with root package name */
    protected String f16785m;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f16786n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f16787o;

    /* renamed from: p, reason: collision with root package name */
    protected boolean f16788p;

    /* renamed from: q, reason: collision with root package name */
    protected String f16789q;

    /* renamed from: r, reason: collision with root package name */
    protected String f16790r;

    /* renamed from: s, reason: collision with root package name */
    protected String f16791s;

    /* renamed from: t, reason: collision with root package name */
    protected b0 f16792t;

    /* renamed from: u, reason: collision with root package name */
    protected Sdtsdt_Suscripciones_suscripcionesItem_reglas f16793u;

    /* renamed from: v, reason: collision with root package name */
    protected Sdtsdt_Suscripciones_suscripcionesItem_periodo f16794v;

    public Sdtsdt_Suscripciones_suscripcionesItem() {
        this(new u0(Sdtsdt_Suscripciones_suscripcionesItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16772w.get(str);
    }

    public String getgxTv_Sdtsdt_Suscripciones_suscripcionesItem_Artdes() {
        return this.f16791s;
    }

    public String getgxTv_Sdtsdt_Suscripciones_suscripcionesItem_Artean() {
        return this.f16790r;
    }

    public BigDecimal getgxTv_Sdtsdt_Suscripciones_suscripcionesItem_Artprlin() {
        return this.f16784l;
    }

    public b0 getgxTv_Sdtsdt_Suscripciones_suscripcionesItem_Beneficios() {
        if (this.f16792t == null) {
            this.f16792t = new b0(String.class, "internal", "");
        }
        this.f16776d = (byte) 0;
        this.f16773a = (byte) 0;
        return this.f16792t;
    }

    public boolean getgxTv_Sdtsdt_Suscripciones_suscripcionesItem_Beneficios_IsNull() {
        return this.f16792t == null;
    }

    public byte getgxTv_Sdtsdt_Suscripciones_suscripcionesItem_Beneficios_N() {
        return this.f16776d;
    }

    public short getgxTv_Sdtsdt_Suscripciones_suscripcionesItem_Diaspreviosrenovacion() {
        return this.f16780h;
    }

    public short getgxTv_Sdtsdt_Suscripciones_suscripcionesItem_Idsuscripcion() {
        return this.f16779g;
    }

    public boolean getgxTv_Sdtsdt_Suscripciones_suscripcionesItem_Isfree() {
        return this.f16786n;
    }

    public short getgxTv_Sdtsdt_Suscripciones_suscripcionesItem_Limitecancelacion() {
        return this.f16778f;
    }

    public Sdtsdt_Suscripciones_suscripcionesItem_periodo getgxTv_Sdtsdt_Suscripciones_suscripcionesItem_Periodo() {
        if (this.f16794v == null) {
            this.f16794v = new Sdtsdt_Suscripciones_suscripcionesItem_periodo(this.remoteHandle, this.context);
        }
        this.f16775c = (byte) 0;
        this.f16773a = (byte) 0;
        return this.f16794v;
    }

    public boolean getgxTv_Sdtsdt_Suscripciones_suscripcionesItem_Periodo_IsNull() {
        return this.f16794v == null;
    }

    public byte getgxTv_Sdtsdt_Suscripciones_suscripcionesItem_Periodo_N() {
        return this.f16775c;
    }

    public BigDecimal getgxTv_Sdtsdt_Suscripciones_suscripcionesItem_Precio() {
        return this.f16783k;
    }

    public Sdtsdt_Suscripciones_suscripcionesItem_reglas getgxTv_Sdtsdt_Suscripciones_suscripcionesItem_Reglas() {
        if (this.f16793u == null) {
            this.f16793u = new Sdtsdt_Suscripciones_suscripcionesItem_reglas(this.remoteHandle, this.context);
        }
        this.f16774b = (byte) 0;
        this.f16773a = (byte) 0;
        return this.f16793u;
    }

    public boolean getgxTv_Sdtsdt_Suscripciones_suscripcionesItem_Reglas_IsNull() {
        return this.f16793u == null;
    }

    public byte getgxTv_Sdtsdt_Suscripciones_suscripcionesItem_Reglas_N() {
        return this.f16774b;
    }

    public short getgxTv_Sdtsdt_Suscripciones_suscripcionesItem_Tiporecurrencia() {
        return this.f16777e;
    }

    public String getgxTv_Sdtsdt_Suscripciones_suscripcionesItem_Titulo() {
        return this.f16789q;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f16788p = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f16783k = bigDecimal;
        this.f16773a = (byte) 1;
        this.f16774b = (byte) 1;
        this.f16775c = (byte) 1;
        this.f16789q = "";
        this.f16784l = bigDecimal;
        this.f16790r = "";
        this.f16791s = "";
        this.f16776d = (byte) 1;
        this.f16785m = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16788p = false;
        this.f16785m = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16782j = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16785m) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16781i = (short) 0;
                this.f16787o = false;
                if (d0.strcmp2(jVar.h0(), "precio")) {
                    this.f16783k = h2.k.f(jVar.m0());
                    this.f16787o = true;
                    if (t02 > 0) {
                        this.f16781i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "reglas")) {
                    if (this.f16793u == null) {
                        this.f16793u = new Sdtsdt_Suscripciones_suscripcionesItem_reglas(this.remoteHandle, this.context);
                    }
                    short readxml = this.f16793u.readxml(jVar, "reglas");
                    this.f16787o = true;
                    if (readxml > 0) {
                        this.f16781i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipoRecurrencia")) {
                    this.f16777e = (short) getnumericvalue(jVar.m0());
                    this.f16787o = true;
                    if (t02 > 0) {
                        this.f16781i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "periodo")) {
                    if (this.f16794v == null) {
                        this.f16794v = new Sdtsdt_Suscripciones_suscripcionesItem_periodo(this.remoteHandle, this.context);
                    }
                    short readxml2 = this.f16794v.readxml(jVar, "periodo");
                    this.f16787o = true;
                    if (readxml2 > 0) {
                        this.f16781i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "limiteCancelacion")) {
                    this.f16778f = (short) getnumericvalue(jVar.m0());
                    this.f16787o = true;
                    if (t02 > 0) {
                        this.f16781i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "idSuscripcion")) {
                    this.f16779g = (short) getnumericvalue(jVar.m0());
                    this.f16787o = true;
                    if (t02 > 0) {
                        this.f16781i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "titulo")) {
                    this.f16789q = jVar.m0();
                    this.f16787o = true;
                    if (t02 > 0) {
                        this.f16781i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artPrlin")) {
                    this.f16784l = h2.k.f(jVar.m0());
                    this.f16787o = true;
                    if (t02 > 0) {
                        this.f16781i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "diasPreviosRenovacion")) {
                    this.f16780h = (short) getnumericvalue(jVar.m0());
                    this.f16787o = true;
                    if (t02 > 0) {
                        this.f16781i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artEan")) {
                    this.f16790r = jVar.m0();
                    this.f16787o = true;
                    if (t02 > 0) {
                        this.f16781i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artDes")) {
                    this.f16791s = jVar.m0();
                    this.f16787o = true;
                    if (t02 > 0) {
                        this.f16781i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "beneficios")) {
                    if (this.f16792t == null) {
                        this.f16792t = new b0(String.class, "internal", "");
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f16792t.T(jVar, "beneficios", "Item");
                    }
                    this.f16787o = true;
                    if (t02 > 0) {
                        this.f16781i = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "beneficios")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "isFree")) {
                    this.f16786n = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f16787o = true;
                    if (t02 > 0) {
                        this.f16781i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16787o) {
                    this.f16781i = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16782j = (short) (this.f16782j + 1);
                if (this.f16781i == 0 || this.f16788p) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16785m);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16782j * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_Sdtsdt_Suscripciones_suscripcionesItem_Artdes(String str) {
        this.f16773a = (byte) 0;
        this.f16791s = str;
    }

    public void setgxTv_Sdtsdt_Suscripciones_suscripcionesItem_Artean(String str) {
        this.f16773a = (byte) 0;
        this.f16790r = str;
    }

    public void setgxTv_Sdtsdt_Suscripciones_suscripcionesItem_Artprlin(BigDecimal bigDecimal) {
        this.f16773a = (byte) 0;
        this.f16784l = bigDecimal;
    }

    public void setgxTv_Sdtsdt_Suscripciones_suscripcionesItem_Beneficios(b0 b0Var) {
        this.f16776d = (byte) 0;
        this.f16773a = (byte) 0;
        this.f16792t = b0Var;
    }

    public void setgxTv_Sdtsdt_Suscripciones_suscripcionesItem_Beneficios_SetNull() {
        this.f16776d = (byte) 1;
        this.f16792t = null;
    }

    public void setgxTv_Sdtsdt_Suscripciones_suscripcionesItem_Diaspreviosrenovacion(short s10) {
        this.f16773a = (byte) 0;
        this.f16780h = s10;
    }

    public void setgxTv_Sdtsdt_Suscripciones_suscripcionesItem_Idsuscripcion(short s10) {
        this.f16773a = (byte) 0;
        this.f16779g = s10;
    }

    public void setgxTv_Sdtsdt_Suscripciones_suscripcionesItem_Isfree(boolean z10) {
        this.f16773a = (byte) 0;
        this.f16786n = z10;
    }

    public void setgxTv_Sdtsdt_Suscripciones_suscripcionesItem_Limitecancelacion(short s10) {
        this.f16773a = (byte) 0;
        this.f16778f = s10;
    }

    public void setgxTv_Sdtsdt_Suscripciones_suscripcionesItem_Periodo(Sdtsdt_Suscripciones_suscripcionesItem_periodo sdtsdt_Suscripciones_suscripcionesItem_periodo) {
        this.f16775c = (byte) 0;
        this.f16773a = (byte) 0;
        this.f16794v = sdtsdt_Suscripciones_suscripcionesItem_periodo;
    }

    public void setgxTv_Sdtsdt_Suscripciones_suscripcionesItem_Periodo_SetNull() {
        this.f16775c = (byte) 1;
        this.f16794v = null;
    }

    public void setgxTv_Sdtsdt_Suscripciones_suscripcionesItem_Precio(BigDecimal bigDecimal) {
        this.f16773a = (byte) 0;
        this.f16783k = bigDecimal;
    }

    public void setgxTv_Sdtsdt_Suscripciones_suscripcionesItem_Reglas(Sdtsdt_Suscripciones_suscripcionesItem_reglas sdtsdt_Suscripciones_suscripcionesItem_reglas) {
        this.f16774b = (byte) 0;
        this.f16773a = (byte) 0;
        this.f16793u = sdtsdt_Suscripciones_suscripcionesItem_reglas;
    }

    public void setgxTv_Sdtsdt_Suscripciones_suscripcionesItem_Reglas_SetNull() {
        this.f16774b = (byte) 1;
        this.f16793u = null;
    }

    public void setgxTv_Sdtsdt_Suscripciones_suscripcionesItem_Tiporecurrencia(short s10) {
        this.f16773a = (byte) 0;
        this.f16777e = s10;
    }

    public void setgxTv_Sdtsdt_Suscripciones_suscripcionesItem_Titulo(String str) {
        this.f16773a = (byte) 0;
        this.f16789q = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdt_Suscripciones.suscripcionesItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("precio", d0.trim(d0.strNoRound(this.f16783k, 10, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f16793u != null) {
            this.f16793u.writexml(kVar, "reglas", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.s("tipoRecurrencia", d0.trim(d0.str(this.f16777e, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f16794v != null) {
            this.f16794v.writexml(kVar, "periodo", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.s("limiteCancelacion", d0.trim(d0.str(this.f16778f, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("idSuscripcion", d0.trim(d0.str(this.f16779g, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("titulo", this.f16789q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artPrlin", d0.trim(d0.strNoRound(this.f16784l, 10, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("diasPreviosRenovacion", d0.trim(d0.str(this.f16780h, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artEan", this.f16790r);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artDes", this.f16791s);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f16792t != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f16792t.f0(kVar, "beneficios", str3, "Item", str3);
        }
        kVar.s("isFree", d0.booltostr(this.f16786n));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public Sdtsdt_Suscripciones_suscripcionesItem(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsdt_Suscripciones_suscripcionesItem");
        this.f16792t = null;
        this.f16793u = null;
        this.f16794v = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public Sdtsdt_Suscripciones_suscripcionesItem(u0 u0Var) {
        super(u0Var, "Sdtsdt_Suscripciones_suscripcionesItem");
        this.f16792t = null;
        this.f16793u = null;
        this.f16794v = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("precio", this.f16783k, false, false);
        Sdtsdt_Suscripciones_suscripcionesItem_reglas sdtsdt_Suscripciones_suscripcionesItem_reglas = this.f16793u;
        if (sdtsdt_Suscripciones_suscripcionesItem_reglas != null) {
            AddObjectProperty("reglas", sdtsdt_Suscripciones_suscripcionesItem_reglas, false, false);
        }
        AddObjectProperty("tipoRecurrencia", Short.valueOf(this.f16777e), false, false);
        Sdtsdt_Suscripciones_suscripcionesItem_periodo sdtsdt_Suscripciones_suscripcionesItem_periodo = this.f16794v;
        if (sdtsdt_Suscripciones_suscripcionesItem_periodo != null) {
            AddObjectProperty("periodo", sdtsdt_Suscripciones_suscripcionesItem_periodo, false, false);
        }
        AddObjectProperty("limiteCancelacion", Short.valueOf(this.f16778f), false, false);
        AddObjectProperty("idSuscripcion", Short.valueOf(this.f16779g), false, false);
        AddObjectProperty("titulo", this.f16789q, false, false);
        AddObjectProperty("artPrlin", this.f16784l, false, false);
        AddObjectProperty("diasPreviosRenovacion", Short.valueOf(this.f16780h), false, false);
        AddObjectProperty("artEan", this.f16790r, false, false);
        AddObjectProperty("artDes", this.f16791s, false, false);
        b0 b0Var = this.f16792t;
        if (b0Var != null) {
            AddObjectProperty("beneficios", b0Var, false, false);
        }
        AddObjectProperty("isFree", Boolean.valueOf(this.f16786n), false, false);
    }
}
