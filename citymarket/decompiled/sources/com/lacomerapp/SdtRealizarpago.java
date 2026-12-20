package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtRealizarpago extends com.genexus.xml.c {

    /* renamed from: s, reason: collision with root package name */
    private static HashMap f10054s = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10055a;

    /* renamed from: b, reason: collision with root package name */
    protected short f10056b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10057c;

    /* renamed from: d, reason: collision with root package name */
    protected short f10058d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f10059e;

    /* renamed from: f, reason: collision with root package name */
    protected String f10060f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f10061g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f10062h;

    /* renamed from: i, reason: collision with root package name */
    protected String f10063i;

    /* renamed from: j, reason: collision with root package name */
    protected String f10064j;

    /* renamed from: k, reason: collision with root package name */
    protected String f10065k;

    /* renamed from: l, reason: collision with root package name */
    protected String f10066l;

    /* renamed from: m, reason: collision with root package name */
    protected String f10067m;

    /* renamed from: n, reason: collision with root package name */
    protected String f10068n;

    /* renamed from: o, reason: collision with root package name */
    protected String f10069o;

    /* renamed from: p, reason: collision with root package name */
    protected String f10070p;

    /* renamed from: q, reason: collision with root package name */
    protected String f10071q;

    /* renamed from: r, reason: collision with root package name */
    protected String f10072r;

    public SdtRealizarpago() {
        this(new u0(SdtRealizarpago.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10054s.get(str);
    }

    public String getgxTv_SdtRealizarpago_Codigotarjeta() {
        return this.f10066l;
    }

    public String getgxTv_SdtRealizarpago_Correo() {
        return this.f10072r;
    }

    public short getgxTv_SdtRealizarpago_Meses() {
        return this.f10056b;
    }

    public String getgxTv_SdtRealizarpago_Moneda() {
        return this.f10063i;
    }

    public BigDecimal getgxTv_SdtRealizarpago_Monto() {
        return this.f10059e;
    }

    public String getgxTv_SdtRealizarpago_Nombretitular() {
        return this.f10068n;
    }

    public String getgxTv_SdtRealizarpago_Orden() {
        return this.f10069o;
    }

    public String getgxTv_SdtRealizarpago_Plan() {
        return this.f10070p;
    }

    public String getgxTv_SdtRealizarpago_Referencia() {
        return this.f10067m;
    }

    public String getgxTv_SdtRealizarpago_Telefono() {
        return this.f10071q;
    }

    public String getgxTv_SdtRealizarpago_Tipotarjeta() {
        return this.f10065k;
    }

    public String getgxTv_SdtRealizarpago_Token() {
        return this.f10064j;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f10062h = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10059e = h2.k.f28513a;
        this.f10055a = (byte) 1;
        this.f10063i = "";
        this.f10064j = "";
        this.f10065k = "";
        this.f10066l = "";
        this.f10067m = "";
        this.f10068n = "";
        this.f10069o = "";
        this.f10070p = "";
        this.f10071q = "";
        this.f10072r = "";
        this.f10060f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10062h = false;
        this.f10060f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10058d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10060f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10057c = (short) 0;
                this.f10061g = false;
                if (d0.strcmp2(jVar.h0(), "monto")) {
                    this.f10059e = h2.k.f(jVar.m0());
                    this.f10061g = true;
                    if (t02 > 0) {
                        this.f10057c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "moneda")) {
                    this.f10063i = jVar.m0();
                    this.f10061g = true;
                    if (t02 > 0) {
                        this.f10057c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "token")) {
                    this.f10064j = jVar.m0();
                    this.f10061g = true;
                    if (t02 > 0) {
                        this.f10057c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipoTarjeta")) {
                    this.f10065k = jVar.m0();
                    this.f10061g = true;
                    if (t02 > 0) {
                        this.f10057c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "codigoTarjeta")) {
                    this.f10066l = jVar.m0();
                    this.f10061g = true;
                    if (t02 > 0) {
                        this.f10057c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "referencia")) {
                    this.f10067m = jVar.m0();
                    this.f10061g = true;
                    if (t02 > 0) {
                        this.f10057c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "nombreTitular")) {
                    this.f10068n = jVar.m0();
                    this.f10061g = true;
                    if (t02 > 0) {
                        this.f10057c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "orden")) {
                    this.f10069o = jVar.m0();
                    this.f10061g = true;
                    if (t02 > 0) {
                        this.f10057c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "meses")) {
                    this.f10056b = (short) getnumericvalue(jVar.m0());
                    this.f10061g = true;
                    if (t02 > 0) {
                        this.f10057c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "plan")) {
                    this.f10070p = jVar.m0();
                    this.f10061g = true;
                    if (t02 > 0) {
                        this.f10057c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "telefono")) {
                    this.f10071q = jVar.m0();
                    this.f10061g = true;
                    if (t02 > 0) {
                        this.f10057c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "correo")) {
                    this.f10072r = jVar.m0();
                    this.f10061g = true;
                    if (t02 > 0) {
                        this.f10057c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10061g) {
                    this.f10057c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10058d = (short) (this.f10058d + 1);
                if (this.f10057c == 0 || this.f10062h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10060f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10058d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtRealizarpago_Codigotarjeta(String str) {
        this.f10055a = (byte) 0;
        this.f10066l = str;
    }

    public void setgxTv_SdtRealizarpago_Correo(String str) {
        this.f10055a = (byte) 0;
        this.f10072r = str;
    }

    public void setgxTv_SdtRealizarpago_Meses(short s10) {
        this.f10055a = (byte) 0;
        this.f10056b = s10;
    }

    public void setgxTv_SdtRealizarpago_Moneda(String str) {
        this.f10055a = (byte) 0;
        this.f10063i = str;
    }

    public void setgxTv_SdtRealizarpago_Monto(BigDecimal bigDecimal) {
        this.f10055a = (byte) 0;
        this.f10059e = bigDecimal;
    }

    public void setgxTv_SdtRealizarpago_Nombretitular(String str) {
        this.f10055a = (byte) 0;
        this.f10068n = str;
    }

    public void setgxTv_SdtRealizarpago_Orden(String str) {
        this.f10055a = (byte) 0;
        this.f10069o = str;
    }

    public void setgxTv_SdtRealizarpago_Plan(String str) {
        this.f10055a = (byte) 0;
        this.f10070p = str;
    }

    public void setgxTv_SdtRealizarpago_Referencia(String str) {
        this.f10055a = (byte) 0;
        this.f10067m = str;
    }

    public void setgxTv_SdtRealizarpago_Telefono(String str) {
        this.f10055a = (byte) 0;
        this.f10071q = str;
    }

    public void setgxTv_SdtRealizarpago_Tipotarjeta(String str) {
        this.f10055a = (byte) 0;
        this.f10065k = str;
    }

    public void setgxTv_SdtRealizarpago_Token(String str) {
        this.f10055a = (byte) 0;
        this.f10064j = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "Realizarpago";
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
        kVar.s("monto", d0.trim(d0.strNoRound(this.f10059e, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("moneda", this.f10063i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("token", this.f10064j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipoTarjeta", this.f10065k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("codigoTarjeta", this.f10066l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("referencia", this.f10067m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("nombreTitular", this.f10068n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("orden", this.f10069o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("meses", d0.trim(d0.str(this.f10056b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("plan", this.f10070p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("telefono", this.f10071q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("correo", this.f10072r);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtRealizarpago(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtRealizarpago");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtRealizarpago(u0 u0Var) {
        super(u0Var, "SdtRealizarpago");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("monto", d0.ltrim(d0.strNoRound(this.f10059e, 18, 2)), false, false);
        AddObjectProperty("moneda", this.f10063i, false, false);
        AddObjectProperty("token", this.f10064j, false, false);
        AddObjectProperty("tipoTarjeta", this.f10065k, false, false);
        AddObjectProperty("codigoTarjeta", this.f10066l, false, false);
        AddObjectProperty("referencia", this.f10067m, false, false);
        AddObjectProperty("nombreTitular", this.f10068n, false, false);
        AddObjectProperty("orden", this.f10069o, false, false);
        AddObjectProperty("meses", Short.valueOf(this.f10056b), false, false);
        AddObjectProperty("plan", this.f10070p, false, false);
        AddObjectProperty("telefono", this.f10071q, false, false);
        AddObjectProperty("correo", this.f10072r, false, false);
    }
}
