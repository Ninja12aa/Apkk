package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.b0;
import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsdt_Suscripcion_actual_suscripcion extends com.genexus.xml.c {

    /* renamed from: x, reason: collision with root package name */
    private static HashMap f16708x = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16709a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f16710b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f16711c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f16712d;

    /* renamed from: e, reason: collision with root package name */
    protected short f16713e;

    /* renamed from: f, reason: collision with root package name */
    protected short f16714f;

    /* renamed from: g, reason: collision with root package name */
    protected long f16715g;

    /* renamed from: h, reason: collision with root package name */
    protected long f16716h;

    /* renamed from: i, reason: collision with root package name */
    protected long f16717i;

    /* renamed from: j, reason: collision with root package name */
    protected long f16718j;

    /* renamed from: k, reason: collision with root package name */
    protected BigDecimal f16719k;

    /* renamed from: l, reason: collision with root package name */
    protected String f16720l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f16721m;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f16722n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f16723o;

    /* renamed from: p, reason: collision with root package name */
    protected String f16724p;

    /* renamed from: q, reason: collision with root package name */
    protected String f16725q;

    /* renamed from: r, reason: collision with root package name */
    protected String f16726r;

    /* renamed from: s, reason: collision with root package name */
    protected String f16727s;

    /* renamed from: t, reason: collision with root package name */
    protected String f16728t;

    /* renamed from: u, reason: collision with root package name */
    protected b0 f16729u;

    /* renamed from: v, reason: collision with root package name */
    protected Sdtsdt_Suscripcion_actual_suscripcion_reglas f16730v;

    /* renamed from: w, reason: collision with root package name */
    protected Sdtsdt_Suscripcion_actual_suscripcion_periodo f16731w;

    public Sdtsdt_Suscripcion_actual_suscripcion() {
        this(new u0(Sdtsdt_Suscripcion_actual_suscripcion.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16708x.get(str);
    }

    public String getgxTv_Sdtsdt_Suscripcion_actual_suscripcion_Artdes() {
        return this.f16728t;
    }

    public String getgxTv_Sdtsdt_Suscripcion_actual_suscripcion_Artean() {
        return this.f16727s;
    }

    public String getgxTv_Sdtsdt_Suscripcion_actual_suscripcion_Artprlin() {
        return this.f16726r;
    }

    public b0 getgxTv_Sdtsdt_Suscripcion_actual_suscripcion_Beneficios() {
        if (this.f16729u == null) {
            this.f16729u = new b0(String.class, "internal", "");
        }
        this.f16712d = (byte) 0;
        this.f16709a = (byte) 0;
        return this.f16729u;
    }

    public boolean getgxTv_Sdtsdt_Suscripcion_actual_suscripcion_Beneficios_IsNull() {
        return this.f16729u == null;
    }

    public byte getgxTv_Sdtsdt_Suscripcion_actual_suscripcion_Beneficios_N() {
        return this.f16712d;
    }

    public long getgxTv_Sdtsdt_Suscripcion_actual_suscripcion_Diaspreviosrenovacion() {
        return this.f16718j;
    }

    public long getgxTv_Sdtsdt_Suscripcion_actual_suscripcion_Idsuscripcion() {
        return this.f16717i;
    }

    public boolean getgxTv_Sdtsdt_Suscripcion_actual_suscripcion_Isfree() {
        return this.f16721m;
    }

    public long getgxTv_Sdtsdt_Suscripcion_actual_suscripcion_Limitecancelacion() {
        return this.f16716h;
    }

    public Sdtsdt_Suscripcion_actual_suscripcion_periodo getgxTv_Sdtsdt_Suscripcion_actual_suscripcion_Periodo() {
        if (this.f16731w == null) {
            this.f16731w = new Sdtsdt_Suscripcion_actual_suscripcion_periodo(this.remoteHandle, this.context);
        }
        this.f16711c = (byte) 0;
        this.f16709a = (byte) 0;
        return this.f16731w;
    }

    public boolean getgxTv_Sdtsdt_Suscripcion_actual_suscripcion_Periodo_IsNull() {
        return this.f16731w == null;
    }

    public byte getgxTv_Sdtsdt_Suscripcion_actual_suscripcion_Periodo_N() {
        return this.f16711c;
    }

    public BigDecimal getgxTv_Sdtsdt_Suscripcion_actual_suscripcion_Precio() {
        return this.f16719k;
    }

    public Sdtsdt_Suscripcion_actual_suscripcion_reglas getgxTv_Sdtsdt_Suscripcion_actual_suscripcion_Reglas() {
        if (this.f16730v == null) {
            this.f16730v = new Sdtsdt_Suscripcion_actual_suscripcion_reglas(this.remoteHandle, this.context);
        }
        this.f16710b = (byte) 0;
        this.f16709a = (byte) 0;
        return this.f16730v;
    }

    public boolean getgxTv_Sdtsdt_Suscripcion_actual_suscripcion_Reglas_IsNull() {
        return this.f16730v == null;
    }

    public byte getgxTv_Sdtsdt_Suscripcion_actual_suscripcion_Reglas_N() {
        return this.f16710b;
    }

    public String getgxTv_Sdtsdt_Suscripcion_actual_suscripcion_Tipomembresia() {
        return this.f16724p;
    }

    public long getgxTv_Sdtsdt_Suscripcion_actual_suscripcion_Tiporecurrencia() {
        return this.f16715g;
    }

    public String getgxTv_Sdtsdt_Suscripcion_actual_suscripcion_Titulo() {
        return this.f16725q;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f16723o = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16719k = h2.k.f28513a;
        this.f16709a = (byte) 1;
        this.f16710b = (byte) 1;
        this.f16724p = "";
        this.f16711c = (byte) 1;
        this.f16725q = "";
        this.f16726r = "";
        this.f16727s = "";
        this.f16728t = "";
        this.f16712d = (byte) 1;
        this.f16720l = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16723o = false;
        this.f16720l = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16714f = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16720l) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16713e = (short) 0;
                this.f16722n = false;
                if (d0.strcmp2(jVar.h0(), "precio")) {
                    this.f16719k = h2.k.f(jVar.m0());
                    this.f16722n = true;
                    if (t02 > 0) {
                        this.f16713e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "reglas")) {
                    if (this.f16730v == null) {
                        this.f16730v = new Sdtsdt_Suscripcion_actual_suscripcion_reglas(this.remoteHandle, this.context);
                    }
                    short readxml = this.f16730v.readxml(jVar, "reglas");
                    this.f16722n = true;
                    if (readxml > 0) {
                        this.f16713e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipoMembresia")) {
                    this.f16724p = jVar.m0();
                    this.f16722n = true;
                    if (t02 > 0) {
                        this.f16713e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipoRecurrencia")) {
                    this.f16715g = getnumericvalue(jVar.m0());
                    this.f16722n = true;
                    if (t02 > 0) {
                        this.f16713e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "periodo")) {
                    if (this.f16731w == null) {
                        this.f16731w = new Sdtsdt_Suscripcion_actual_suscripcion_periodo(this.remoteHandle, this.context);
                    }
                    short readxml2 = this.f16731w.readxml(jVar, "periodo");
                    this.f16722n = true;
                    if (readxml2 > 0) {
                        this.f16713e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "limiteCancelacion")) {
                    this.f16716h = getnumericvalue(jVar.m0());
                    this.f16722n = true;
                    if (t02 > 0) {
                        this.f16713e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "idSuscripcion")) {
                    this.f16717i = getnumericvalue(jVar.m0());
                    this.f16722n = true;
                    if (t02 > 0) {
                        this.f16713e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "titulo")) {
                    this.f16725q = jVar.m0();
                    this.f16722n = true;
                    if (t02 > 0) {
                        this.f16713e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artPrlin")) {
                    this.f16726r = jVar.m0();
                    this.f16722n = true;
                    if (t02 > 0) {
                        this.f16713e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "diasPreviosRenovacion")) {
                    this.f16718j = getnumericvalue(jVar.m0());
                    this.f16722n = true;
                    if (t02 > 0) {
                        this.f16713e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artEan")) {
                    this.f16727s = jVar.m0();
                    this.f16722n = true;
                    if (t02 > 0) {
                        this.f16713e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artDes")) {
                    this.f16728t = jVar.m0();
                    this.f16722n = true;
                    if (t02 > 0) {
                        this.f16713e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "beneficios")) {
                    if (this.f16729u == null) {
                        this.f16729u = new b0(String.class, "internal", "");
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f16729u.T(jVar, "beneficios", "Item");
                    }
                    this.f16722n = true;
                    if (t02 > 0) {
                        this.f16713e = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "beneficios")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "isFree")) {
                    this.f16721m = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f16722n = true;
                    if (t02 > 0) {
                        this.f16713e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16722n) {
                    this.f16713e = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16714f = (short) (this.f16714f + 1);
                if (this.f16713e == 0 || this.f16723o) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16720l);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16714f * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("precio", d0.trim(d0.str(this.f16719k, 10, 2)));
        b2.d j10 = b2.a.f5233a.j("", "sdt_Suscripcion.actual.suscripcion.reglas", dVar);
        Sdtsdt_Suscripcion_actual_suscripcion_reglas sdtsdt_Suscripcion_actual_suscripcion_reglas = this.f16730v;
        if (sdtsdt_Suscripcion_actual_suscripcion_reglas != null) {
            sdtsdt_Suscripcion_actual_suscripcion_reglas.sdttoentity(j10);
        }
        dVar.b("reglas", j10);
        dVar.b("tipoMembresia", d0.trim(this.f16724p));
        dVar.b("tipoRecurrencia", d0.trim(d0.str(this.f16715g, 10, 0)));
        b2.d j11 = b2.a.f5233a.j("", "sdt_Suscripcion.actual.suscripcion.periodo", dVar);
        Sdtsdt_Suscripcion_actual_suscripcion_periodo sdtsdt_Suscripcion_actual_suscripcion_periodo = this.f16731w;
        if (sdtsdt_Suscripcion_actual_suscripcion_periodo != null) {
            sdtsdt_Suscripcion_actual_suscripcion_periodo.sdttoentity(j11);
        }
        dVar.b("periodo", j11);
        dVar.b("limiteCancelacion", d0.trim(d0.str(this.f16716h, 10, 0)));
        dVar.b("idSuscripcion", d0.trim(d0.str(this.f16717i, 10, 0)));
        dVar.b("titulo", d0.trim(this.f16725q));
        dVar.b("artPrlin", d0.trim(this.f16726r));
        dVar.b("diasPreviosRenovacion", d0.trim(d0.str(this.f16718j, 10, 0)));
        dVar.b("artEan", d0.trim(this.f16727s));
        dVar.b("artDes", d0.trim(this.f16728t));
        b0 b0Var = this.f16729u;
        if (b0Var != null) {
            dVar.b("beneficios", b0Var.W());
        }
        dVar.b("isFree", d0.trim(d0.booltostr(this.f16721m)));
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_suscripcion_Artdes(String str) {
        this.f16709a = (byte) 0;
        this.f16728t = str;
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_suscripcion_Artean(String str) {
        this.f16709a = (byte) 0;
        this.f16727s = str;
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_suscripcion_Artprlin(String str) {
        this.f16709a = (byte) 0;
        this.f16726r = str;
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_suscripcion_Beneficios(b0 b0Var) {
        this.f16712d = (byte) 0;
        this.f16709a = (byte) 0;
        this.f16729u = b0Var;
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_suscripcion_Beneficios_SetNull() {
        this.f16712d = (byte) 1;
        this.f16729u = null;
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_suscripcion_Diaspreviosrenovacion(long j10) {
        this.f16709a = (byte) 0;
        this.f16718j = j10;
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_suscripcion_Idsuscripcion(long j10) {
        this.f16709a = (byte) 0;
        this.f16717i = j10;
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_suscripcion_Isfree(boolean z10) {
        this.f16709a = (byte) 0;
        this.f16721m = z10;
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_suscripcion_Limitecancelacion(long j10) {
        this.f16709a = (byte) 0;
        this.f16716h = j10;
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_suscripcion_Periodo(Sdtsdt_Suscripcion_actual_suscripcion_periodo sdtsdt_Suscripcion_actual_suscripcion_periodo) {
        this.f16711c = (byte) 0;
        this.f16709a = (byte) 0;
        this.f16731w = sdtsdt_Suscripcion_actual_suscripcion_periodo;
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_suscripcion_Periodo_SetNull() {
        this.f16711c = (byte) 1;
        this.f16731w = null;
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_suscripcion_Precio(BigDecimal bigDecimal) {
        this.f16709a = (byte) 0;
        this.f16719k = bigDecimal;
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_suscripcion_Reglas(Sdtsdt_Suscripcion_actual_suscripcion_reglas sdtsdt_Suscripcion_actual_suscripcion_reglas) {
        this.f16710b = (byte) 0;
        this.f16709a = (byte) 0;
        this.f16730v = sdtsdt_Suscripcion_actual_suscripcion_reglas;
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_suscripcion_Reglas_SetNull() {
        this.f16710b = (byte) 1;
        this.f16730v = null;
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_suscripcion_Tipomembresia(String str) {
        this.f16709a = (byte) 0;
        this.f16724p = str;
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_suscripcion_Tiporecurrencia(long j10) {
        this.f16709a = (byte) 0;
        this.f16715g = j10;
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_suscripcion_Titulo(String str) {
        this.f16709a = (byte) 0;
        this.f16725q = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public Sdtsdt_Suscripcion_actual_suscripcion(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsdt_Suscripcion_actual_suscripcion");
        this.f16729u = null;
        this.f16730v = null;
        this.f16731w = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdt_Suscripcion.actual.suscripcion";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("precio", d0.trim(d0.strNoRound(this.f16719k, 10, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f16730v != null) {
            this.f16730v.writexml(kVar, "reglas", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.s("tipoMembresia", this.f16724p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipoRecurrencia", d0.trim(d0.str(this.f16715g, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f16731w != null) {
            this.f16731w.writexml(kVar, "periodo", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.s("limiteCancelacion", d0.trim(d0.str(this.f16716h, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("idSuscripcion", d0.trim(d0.str(this.f16717i, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("titulo", this.f16725q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artPrlin", this.f16726r);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("diasPreviosRenovacion", d0.trim(d0.str(this.f16718j, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artEan", this.f16727s);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artDes", this.f16728t);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f16729u != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f16729u.f0(kVar, "beneficios", str3, "Item", str3);
        }
        kVar.s("isFree", d0.booltostr(this.f16721m));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public Sdtsdt_Suscripcion_actual_suscripcion(u0 u0Var) {
        super(u0Var, "Sdtsdt_Suscripcion_actual_suscripcion");
        this.f16729u = null;
        this.f16730v = null;
        this.f16731w = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("precio", this.f16719k, false, false);
        Sdtsdt_Suscripcion_actual_suscripcion_reglas sdtsdt_Suscripcion_actual_suscripcion_reglas = this.f16730v;
        if (sdtsdt_Suscripcion_actual_suscripcion_reglas != null) {
            AddObjectProperty("reglas", sdtsdt_Suscripcion_actual_suscripcion_reglas, false, false);
        }
        AddObjectProperty("tipoMembresia", this.f16724p, false, false);
        AddObjectProperty("tipoRecurrencia", Long.valueOf(this.f16715g), false, false);
        Sdtsdt_Suscripcion_actual_suscripcion_periodo sdtsdt_Suscripcion_actual_suscripcion_periodo = this.f16731w;
        if (sdtsdt_Suscripcion_actual_suscripcion_periodo != null) {
            AddObjectProperty("periodo", sdtsdt_Suscripcion_actual_suscripcion_periodo, false, false);
        }
        AddObjectProperty("limiteCancelacion", Long.valueOf(this.f16716h), false, false);
        AddObjectProperty("idSuscripcion", Long.valueOf(this.f16717i), false, false);
        AddObjectProperty("titulo", this.f16725q, false, false);
        AddObjectProperty("artPrlin", this.f16726r, false, false);
        AddObjectProperty("diasPreviosRenovacion", Long.valueOf(this.f16718j), false, false);
        AddObjectProperty("artEan", this.f16727s, false, false);
        AddObjectProperty("artDes", this.f16728t, false, false);
        b0 b0Var = this.f16729u;
        if (b0Var != null) {
            AddObjectProperty("beneficios", b0Var, false, false);
        }
        AddObjectProperty("isFree", Boolean.valueOf(this.f16721m), false, false);
    }
}
