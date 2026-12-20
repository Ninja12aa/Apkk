package com.lacomerapp;

import h2.b0;
import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtResponse_Membresias_Response_MembresiasItem extends com.genexus.xml.c {

    /* renamed from: v, reason: collision with root package name */
    private static HashMap f10506v = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10507a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f10508b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f10509c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f10510d;

    /* renamed from: e, reason: collision with root package name */
    protected short f10511e;

    /* renamed from: f, reason: collision with root package name */
    protected short f10512f;

    /* renamed from: g, reason: collision with root package name */
    protected short f10513g;

    /* renamed from: h, reason: collision with root package name */
    protected short f10514h;

    /* renamed from: i, reason: collision with root package name */
    protected short f10515i;

    /* renamed from: j, reason: collision with root package name */
    protected short f10516j;

    /* renamed from: k, reason: collision with root package name */
    protected BigDecimal f10517k;

    /* renamed from: l, reason: collision with root package name */
    protected BigDecimal f10518l;

    /* renamed from: m, reason: collision with root package name */
    protected String f10519m;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f10520n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f10521o;

    /* renamed from: p, reason: collision with root package name */
    protected String f10522p;

    /* renamed from: q, reason: collision with root package name */
    protected String f10523q;

    /* renamed from: r, reason: collision with root package name */
    protected String f10524r;

    /* renamed from: s, reason: collision with root package name */
    protected b0 f10525s;

    /* renamed from: t, reason: collision with root package name */
    protected SdtResponse_Membresias_Response_MembresiasItem_reglas f10526t;

    /* renamed from: u, reason: collision with root package name */
    protected SdtResponse_Membresias_Response_MembresiasItem_periodo f10527u;

    public SdtResponse_Membresias_Response_MembresiasItem() {
        this(new u0(SdtResponse_Membresias_Response_MembresiasItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10506v.get(str);
    }

    public String getgxTv_SdtResponse_Membresias_Response_MembresiasItem_Artdes() {
        return this.f10524r;
    }

    public String getgxTv_SdtResponse_Membresias_Response_MembresiasItem_Artean() {
        return this.f10523q;
    }

    public BigDecimal getgxTv_SdtResponse_Membresias_Response_MembresiasItem_Artprlin() {
        return this.f10518l;
    }

    public b0 getgxTv_SdtResponse_Membresias_Response_MembresiasItem_Beneficios() {
        if (this.f10525s == null) {
            this.f10525s = new b0(String.class, "internal", "");
        }
        this.f10510d = (byte) 0;
        this.f10507a = (byte) 0;
        return this.f10525s;
    }

    public boolean getgxTv_SdtResponse_Membresias_Response_MembresiasItem_Beneficios_IsNull() {
        return this.f10525s == null;
    }

    public byte getgxTv_SdtResponse_Membresias_Response_MembresiasItem_Beneficios_N() {
        return this.f10510d;
    }

    public short getgxTv_SdtResponse_Membresias_Response_MembresiasItem_Diaspreviosrenovacion() {
        return this.f10514h;
    }

    public short getgxTv_SdtResponse_Membresias_Response_MembresiasItem_Idsuscripcion() {
        return this.f10513g;
    }

    public short getgxTv_SdtResponse_Membresias_Response_MembresiasItem_Limitecancelacion() {
        return this.f10512f;
    }

    public SdtResponse_Membresias_Response_MembresiasItem_periodo getgxTv_SdtResponse_Membresias_Response_MembresiasItem_Periodo() {
        if (this.f10527u == null) {
            this.f10527u = new SdtResponse_Membresias_Response_MembresiasItem_periodo(this.remoteHandle, this.context);
        }
        this.f10509c = (byte) 0;
        this.f10507a = (byte) 0;
        return this.f10527u;
    }

    public boolean getgxTv_SdtResponse_Membresias_Response_MembresiasItem_Periodo_IsNull() {
        return this.f10527u == null;
    }

    public byte getgxTv_SdtResponse_Membresias_Response_MembresiasItem_Periodo_N() {
        return this.f10509c;
    }

    public BigDecimal getgxTv_SdtResponse_Membresias_Response_MembresiasItem_Precio() {
        return this.f10517k;
    }

    public SdtResponse_Membresias_Response_MembresiasItem_reglas getgxTv_SdtResponse_Membresias_Response_MembresiasItem_Reglas() {
        if (this.f10526t == null) {
            this.f10526t = new SdtResponse_Membresias_Response_MembresiasItem_reglas(this.remoteHandle, this.context);
        }
        this.f10508b = (byte) 0;
        this.f10507a = (byte) 0;
        return this.f10526t;
    }

    public boolean getgxTv_SdtResponse_Membresias_Response_MembresiasItem_Reglas_IsNull() {
        return this.f10526t == null;
    }

    public byte getgxTv_SdtResponse_Membresias_Response_MembresiasItem_Reglas_N() {
        return this.f10508b;
    }

    public short getgxTv_SdtResponse_Membresias_Response_MembresiasItem_Tiporecurrencia() {
        return this.f10511e;
    }

    public String getgxTv_SdtResponse_Membresias_Response_MembresiasItem_Titulo() {
        return this.f10522p;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f10521o = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f10517k = bigDecimal;
        this.f10507a = (byte) 1;
        this.f10508b = (byte) 1;
        this.f10509c = (byte) 1;
        this.f10522p = "";
        this.f10518l = bigDecimal;
        this.f10523q = "";
        this.f10524r = "";
        this.f10510d = (byte) 1;
        this.f10519m = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10521o = false;
        this.f10519m = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10516j = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10519m) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10515i = (short) 0;
                this.f10520n = false;
                if (d0.strcmp2(jVar.h0(), "precio")) {
                    this.f10517k = h2.k.f(jVar.m0());
                    this.f10520n = true;
                    if (t02 > 0) {
                        this.f10515i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "reglas")) {
                    if (this.f10526t == null) {
                        this.f10526t = new SdtResponse_Membresias_Response_MembresiasItem_reglas(this.remoteHandle, this.context);
                    }
                    short readxml = this.f10526t.readxml(jVar, "reglas");
                    this.f10520n = true;
                    if (readxml > 0) {
                        this.f10515i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipoRecurrencia")) {
                    this.f10511e = (short) getnumericvalue(jVar.m0());
                    this.f10520n = true;
                    if (t02 > 0) {
                        this.f10515i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "periodo")) {
                    if (this.f10527u == null) {
                        this.f10527u = new SdtResponse_Membresias_Response_MembresiasItem_periodo(this.remoteHandle, this.context);
                    }
                    short readxml2 = this.f10527u.readxml(jVar, "periodo");
                    this.f10520n = true;
                    if (readxml2 > 0) {
                        this.f10515i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "limiteCancelacion")) {
                    this.f10512f = (short) getnumericvalue(jVar.m0());
                    this.f10520n = true;
                    if (t02 > 0) {
                        this.f10515i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "idSuscripcion")) {
                    this.f10513g = (short) getnumericvalue(jVar.m0());
                    this.f10520n = true;
                    if (t02 > 0) {
                        this.f10515i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "titulo")) {
                    this.f10522p = jVar.m0();
                    this.f10520n = true;
                    if (t02 > 0) {
                        this.f10515i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artPrlin")) {
                    this.f10518l = h2.k.f(jVar.m0());
                    this.f10520n = true;
                    if (t02 > 0) {
                        this.f10515i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "diasPreviosRenovacion")) {
                    this.f10514h = (short) getnumericvalue(jVar.m0());
                    this.f10520n = true;
                    if (t02 > 0) {
                        this.f10515i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artEan")) {
                    this.f10523q = jVar.m0();
                    this.f10520n = true;
                    if (t02 > 0) {
                        this.f10515i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artDes")) {
                    this.f10524r = jVar.m0();
                    this.f10520n = true;
                    if (t02 > 0) {
                        this.f10515i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "beneficios")) {
                    if (this.f10525s == null) {
                        this.f10525s = new b0(String.class, "internal", "");
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f10525s.T(jVar, "beneficios", "Item");
                    }
                    this.f10520n = true;
                    if (t02 > 0) {
                        this.f10515i = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "beneficios")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f10520n) {
                    this.f10515i = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10516j = (short) (this.f10516j + 1);
                if (this.f10515i == 0 || this.f10521o) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10519m);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10516j * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtResponse_Membresias_Response_MembresiasItem_Artdes(String str) {
        this.f10507a = (byte) 0;
        this.f10524r = str;
    }

    public void setgxTv_SdtResponse_Membresias_Response_MembresiasItem_Artean(String str) {
        this.f10507a = (byte) 0;
        this.f10523q = str;
    }

    public void setgxTv_SdtResponse_Membresias_Response_MembresiasItem_Artprlin(BigDecimal bigDecimal) {
        this.f10507a = (byte) 0;
        this.f10518l = bigDecimal;
    }

    public void setgxTv_SdtResponse_Membresias_Response_MembresiasItem_Beneficios(b0 b0Var) {
        this.f10510d = (byte) 0;
        this.f10507a = (byte) 0;
        this.f10525s = b0Var;
    }

    public void setgxTv_SdtResponse_Membresias_Response_MembresiasItem_Beneficios_SetNull() {
        this.f10510d = (byte) 1;
        this.f10525s = null;
    }

    public void setgxTv_SdtResponse_Membresias_Response_MembresiasItem_Diaspreviosrenovacion(short s10) {
        this.f10507a = (byte) 0;
        this.f10514h = s10;
    }

    public void setgxTv_SdtResponse_Membresias_Response_MembresiasItem_Idsuscripcion(short s10) {
        this.f10507a = (byte) 0;
        this.f10513g = s10;
    }

    public void setgxTv_SdtResponse_Membresias_Response_MembresiasItem_Limitecancelacion(short s10) {
        this.f10507a = (byte) 0;
        this.f10512f = s10;
    }

    public void setgxTv_SdtResponse_Membresias_Response_MembresiasItem_Periodo(SdtResponse_Membresias_Response_MembresiasItem_periodo sdtResponse_Membresias_Response_MembresiasItem_periodo) {
        this.f10509c = (byte) 0;
        this.f10507a = (byte) 0;
        this.f10527u = sdtResponse_Membresias_Response_MembresiasItem_periodo;
    }

    public void setgxTv_SdtResponse_Membresias_Response_MembresiasItem_Periodo_SetNull() {
        this.f10509c = (byte) 1;
        this.f10527u = null;
    }

    public void setgxTv_SdtResponse_Membresias_Response_MembresiasItem_Precio(BigDecimal bigDecimal) {
        this.f10507a = (byte) 0;
        this.f10517k = bigDecimal;
    }

    public void setgxTv_SdtResponse_Membresias_Response_MembresiasItem_Reglas(SdtResponse_Membresias_Response_MembresiasItem_reglas sdtResponse_Membresias_Response_MembresiasItem_reglas) {
        this.f10508b = (byte) 0;
        this.f10507a = (byte) 0;
        this.f10526t = sdtResponse_Membresias_Response_MembresiasItem_reglas;
    }

    public void setgxTv_SdtResponse_Membresias_Response_MembresiasItem_Reglas_SetNull() {
        this.f10508b = (byte) 1;
        this.f10526t = null;
    }

    public void setgxTv_SdtResponse_Membresias_Response_MembresiasItem_Tiporecurrencia(short s10) {
        this.f10507a = (byte) 0;
        this.f10511e = s10;
    }

    public void setgxTv_SdtResponse_Membresias_Response_MembresiasItem_Titulo(String str) {
        this.f10507a = (byte) 0;
        this.f10522p = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "Response_Membresias.Response_MembresiasItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("precio", d0.trim(d0.strNoRound(this.f10517k, 10, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f10526t != null) {
            this.f10526t.writexml(kVar, "reglas", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.s("tipoRecurrencia", d0.trim(d0.str(this.f10511e, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f10527u != null) {
            this.f10527u.writexml(kVar, "periodo", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.s("limiteCancelacion", d0.trim(d0.str(this.f10512f, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("idSuscripcion", d0.trim(d0.str(this.f10513g, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("titulo", this.f10522p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artPrlin", d0.trim(d0.strNoRound(this.f10518l, 10, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("diasPreviosRenovacion", d0.trim(d0.str(this.f10514h, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artEan", this.f10523q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artDes", this.f10524r);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f10525s != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f10525s.f0(kVar, "beneficios", str3, "Item", str3);
        }
        kVar.t();
    }

    public SdtResponse_Membresias_Response_MembresiasItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtResponse_Membresias_Response_MembresiasItem");
        this.f10525s = null;
        this.f10526t = null;
        this.f10527u = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtResponse_Membresias_Response_MembresiasItem(u0 u0Var) {
        super(u0Var, "SdtResponse_Membresias_Response_MembresiasItem");
        this.f10525s = null;
        this.f10526t = null;
        this.f10527u = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("precio", this.f10517k, false, false);
        SdtResponse_Membresias_Response_MembresiasItem_reglas sdtResponse_Membresias_Response_MembresiasItem_reglas = this.f10526t;
        if (sdtResponse_Membresias_Response_MembresiasItem_reglas != null) {
            AddObjectProperty("reglas", sdtResponse_Membresias_Response_MembresiasItem_reglas, false, false);
        }
        AddObjectProperty("tipoRecurrencia", Short.valueOf(this.f10511e), false, false);
        SdtResponse_Membresias_Response_MembresiasItem_periodo sdtResponse_Membresias_Response_MembresiasItem_periodo = this.f10527u;
        if (sdtResponse_Membresias_Response_MembresiasItem_periodo != null) {
            AddObjectProperty("periodo", sdtResponse_Membresias_Response_MembresiasItem_periodo, false, false);
        }
        AddObjectProperty("limiteCancelacion", Short.valueOf(this.f10512f), false, false);
        AddObjectProperty("idSuscripcion", Short.valueOf(this.f10513g), false, false);
        AddObjectProperty("titulo", this.f10522p, false, false);
        AddObjectProperty("artPrlin", this.f10518l, false, false);
        AddObjectProperty("diasPreviosRenovacion", Short.valueOf(this.f10514h), false, false);
        AddObjectProperty("artEan", this.f10523q, false, false);
        AddObjectProperty("artDes", this.f10524r, false, false);
        b0 b0Var = this.f10525s;
        if (b0Var != null) {
            AddObjectProperty("beneficios", b0Var, false, false);
        }
    }
}
