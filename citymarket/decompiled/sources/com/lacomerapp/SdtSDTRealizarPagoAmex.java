package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTRealizarPagoAmex extends com.genexus.xml.c {

    /* renamed from: u, reason: collision with root package name */
    private static HashMap f13458u = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13459a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f13460b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f13461c;

    /* renamed from: d, reason: collision with root package name */
    protected short f13462d;

    /* renamed from: e, reason: collision with root package name */
    protected short f13463e;

    /* renamed from: f, reason: collision with root package name */
    protected short f13464f;

    /* renamed from: g, reason: collision with root package name */
    protected BigDecimal f13465g;

    /* renamed from: h, reason: collision with root package name */
    protected String f13466h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f13467i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f13468j;

    /* renamed from: k, reason: collision with root package name */
    protected String f13469k;

    /* renamed from: l, reason: collision with root package name */
    protected String f13470l;

    /* renamed from: m, reason: collision with root package name */
    protected String f13471m;

    /* renamed from: n, reason: collision with root package name */
    protected String f13472n;

    /* renamed from: o, reason: collision with root package name */
    protected String f13473o;

    /* renamed from: p, reason: collision with root package name */
    protected String f13474p;

    /* renamed from: q, reason: collision with root package name */
    protected String f13475q;

    /* renamed from: r, reason: collision with root package name */
    protected String f13476r;

    /* renamed from: s, reason: collision with root package name */
    protected String f13477s;

    /* renamed from: t, reason: collision with root package name */
    protected String f13478t;

    public SdtSDTRealizarPagoAmex() {
        this(new u0(SdtSDTRealizarPagoAmex.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13458u.get(str);
    }

    public String getgxTv_SdtSDTRealizarPagoAmex_Codigotarjeta() {
        return this.f13472n;
    }

    public String getgxTv_SdtSDTRealizarPagoAmex_Correo() {
        return this.f13477s;
    }

    public short getgxTv_SdtSDTRealizarPagoAmex_Meses() {
        return this.f13462d;
    }

    public String getgxTv_SdtSDTRealizarPagoAmex_Moneda() {
        return this.f13469k;
    }

    public BigDecimal getgxTv_SdtSDTRealizarPagoAmex_Monto() {
        return this.f13465g;
    }

    public String getgxTv_SdtSDTRealizarPagoAmex_Nombretitular() {
        return this.f13474p;
    }

    public String getgxTv_SdtSDTRealizarPagoAmex_Orden() {
        return this.f13475q;
    }

    public String getgxTv_SdtSDTRealizarPagoAmex_Plan() {
        return this.f13478t;
    }

    public String getgxTv_SdtSDTRealizarPagoAmex_Referencia() {
        return this.f13473o;
    }

    public String getgxTv_SdtSDTRealizarPagoAmex_Telefono() {
        return this.f13476r;
    }

    public String getgxTv_SdtSDTRealizarPagoAmex_Tipotarjeta() {
        return this.f13471m;
    }

    public String getgxTv_SdtSDTRealizarPagoAmex_Token() {
        return this.f13470l;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f13468j = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13465g = h2.k.f28513a;
        this.f13459a = (byte) 1;
        this.f13469k = "";
        this.f13470l = "";
        this.f13471m = "";
        this.f13472n = "";
        this.f13473o = "";
        this.f13474p = "";
        this.f13475q = "";
        this.f13476r = "";
        this.f13460b = (byte) 1;
        this.f13477s = "";
        this.f13461c = (byte) 1;
        this.f13478t = "";
        this.f13466h = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13468j = false;
        this.f13466h = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13464f = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13466h) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13463e = (short) 0;
                this.f13467i = false;
                if (d0.strcmp2(jVar.h0(), "monto")) {
                    this.f13465g = h2.k.f(jVar.m0());
                    this.f13467i = true;
                    if (t02 > 0) {
                        this.f13463e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "moneda")) {
                    this.f13469k = jVar.m0();
                    this.f13467i = true;
                    if (t02 > 0) {
                        this.f13463e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "token")) {
                    this.f13470l = jVar.m0();
                    this.f13467i = true;
                    if (t02 > 0) {
                        this.f13463e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipoTarjeta")) {
                    this.f13471m = jVar.m0();
                    this.f13467i = true;
                    if (t02 > 0) {
                        this.f13463e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "codigoTarjeta")) {
                    this.f13472n = jVar.m0();
                    this.f13467i = true;
                    if (t02 > 0) {
                        this.f13463e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "referencia")) {
                    this.f13473o = jVar.m0();
                    this.f13467i = true;
                    if (t02 > 0) {
                        this.f13463e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "nombreTitular")) {
                    this.f13474p = jVar.m0();
                    this.f13467i = true;
                    if (t02 > 0) {
                        this.f13463e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "orden")) {
                    this.f13475q = jVar.m0();
                    this.f13467i = true;
                    if (t02 > 0) {
                        this.f13463e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "telefono")) {
                    this.f13476r = jVar.m0();
                    this.f13460b = (byte) 0;
                    this.f13467i = true;
                    if (t02 > 0) {
                        this.f13463e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "correo")) {
                    this.f13477s = jVar.m0();
                    this.f13461c = (byte) 0;
                    this.f13467i = true;
                    if (t02 > 0) {
                        this.f13463e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "meses")) {
                    this.f13462d = (short) getnumericvalue(jVar.m0());
                    this.f13467i = true;
                    if (t02 > 0) {
                        this.f13463e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "plan")) {
                    this.f13478t = jVar.m0();
                    this.f13467i = true;
                    if (t02 > 0) {
                        this.f13463e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13467i) {
                    this.f13463e = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13464f = (short) (this.f13464f + 1);
                if (this.f13463e == 0 || this.f13468j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13466h);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13464f * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTRealizarPagoAmex_Codigotarjeta(String str) {
        this.f13459a = (byte) 0;
        this.f13472n = str;
    }

    public void setgxTv_SdtSDTRealizarPagoAmex_Correo(String str) {
        this.f13461c = (byte) 0;
        this.f13459a = (byte) 0;
        this.f13477s = str;
    }

    public void setgxTv_SdtSDTRealizarPagoAmex_Meses(short s10) {
        this.f13459a = (byte) 0;
        this.f13462d = s10;
    }

    public void setgxTv_SdtSDTRealizarPagoAmex_Moneda(String str) {
        this.f13459a = (byte) 0;
        this.f13469k = str;
    }

    public void setgxTv_SdtSDTRealizarPagoAmex_Monto(BigDecimal bigDecimal) {
        this.f13459a = (byte) 0;
        this.f13465g = bigDecimal;
    }

    public void setgxTv_SdtSDTRealizarPagoAmex_Nombretitular(String str) {
        this.f13459a = (byte) 0;
        this.f13474p = str;
    }

    public void setgxTv_SdtSDTRealizarPagoAmex_Orden(String str) {
        this.f13459a = (byte) 0;
        this.f13475q = str;
    }

    public void setgxTv_SdtSDTRealizarPagoAmex_Plan(String str) {
        this.f13459a = (byte) 0;
        this.f13478t = str;
    }

    public void setgxTv_SdtSDTRealizarPagoAmex_Referencia(String str) {
        this.f13459a = (byte) 0;
        this.f13473o = str;
    }

    public void setgxTv_SdtSDTRealizarPagoAmex_Telefono(String str) {
        this.f13460b = (byte) 0;
        this.f13459a = (byte) 0;
        this.f13476r = str;
    }

    public void setgxTv_SdtSDTRealizarPagoAmex_Tipotarjeta(String str) {
        this.f13459a = (byte) 0;
        this.f13471m = str;
    }

    public void setgxTv_SdtSDTRealizarPagoAmex_Token(String str) {
        this.f13459a = (byte) 0;
        this.f13470l = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTRealizarPagoAmex";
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
        kVar.s("monto", d0.trim(d0.strNoRound(this.f13465g, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("moneda", this.f13469k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("token", this.f13470l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipoTarjeta", this.f13471m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("codigoTarjeta", this.f13472n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("referencia", this.f13473o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("nombreTitular", this.f13474p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("orden", this.f13475q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (d0.strcmp("", this.f13476r) != 0 || this.f13460b != 1) {
            kVar.s("telefono", this.f13476r);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        if (d0.strcmp("", this.f13477s) != 0 || this.f13461c != 1) {
            kVar.s("correo", this.f13477s);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        kVar.s("meses", d0.trim(d0.str(this.f13462d, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("plan", this.f13478t);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTRealizarPagoAmex(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTRealizarPagoAmex");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTRealizarPagoAmex(u0 u0Var) {
        super(u0Var, "SdtSDTRealizarPagoAmex");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("monto", d0.ltrim(d0.strNoRound(this.f13465g, 18, 2)), false, false);
        AddObjectProperty("moneda", this.f13469k, false, false);
        AddObjectProperty("token", this.f13470l, false, false);
        AddObjectProperty("tipoTarjeta", this.f13471m, false, false);
        AddObjectProperty("codigoTarjeta", this.f13472n, false, false);
        AddObjectProperty("referencia", this.f13473o, false, false);
        AddObjectProperty("nombreTitular", this.f13474p, false, false);
        AddObjectProperty("orden", this.f13475q, false, false);
        AddObjectProperty("telefono", this.f13476r, false, false);
        AddObjectProperty("correo", this.f13477s, false, false);
        AddObjectProperty("meses", Short.valueOf(this.f13462d), false, false);
        AddObjectProperty("plan", this.f13478t, false, false);
    }
}
