package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTPagoBoni extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f13149k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13150a;

    /* renamed from: b, reason: collision with root package name */
    protected short f13151b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13152c;

    /* renamed from: d, reason: collision with root package name */
    protected long f13153d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f13154e;

    /* renamed from: f, reason: collision with root package name */
    protected String f13155f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f13156g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f13157h;

    /* renamed from: i, reason: collision with root package name */
    protected String f13158i;

    /* renamed from: j, reason: collision with root package name */
    protected String f13159j;

    public SdtSDTPagoBoni() {
        this(new u0(SdtSDTPagoBoni.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13149k.get(str);
    }

    public long getgxTv_SdtSDTPagoBoni_Idcliente() {
        return this.f13153d;
    }

    public BigDecimal getgxTv_SdtSDTPagoBoni_Monto() {
        return this.f13154e;
    }

    public String getgxTv_SdtSDTPagoBoni_Notarjeta() {
        return this.f13158i;
    }

    public String getgxTv_SdtSDTPagoBoni_Password() {
        return this.f13159j;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f13157h = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13154e = h2.k.f28513a;
        this.f13150a = (byte) 1;
        this.f13158i = "";
        this.f13159j = "";
        this.f13155f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13157h = false;
        this.f13155f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13152c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13155f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13151b = (short) 0;
                this.f13156g = false;
                if (d0.strcmp2(jVar.h0(), "monto")) {
                    this.f13154e = h2.k.f(jVar.m0());
                    this.f13156g = true;
                    if (t02 > 0) {
                        this.f13151b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "noTarjeta")) {
                    this.f13158i = jVar.m0();
                    this.f13156g = true;
                    if (t02 > 0) {
                        this.f13151b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "password")) {
                    this.f13159j = jVar.m0();
                    this.f13156g = true;
                    if (t02 > 0) {
                        this.f13151b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "idCliente")) {
                    this.f13153d = getnumericvalue(jVar.m0());
                    this.f13156g = true;
                    if (t02 > 0) {
                        this.f13151b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13156g) {
                    this.f13151b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13152c = (short) (this.f13152c + 1);
                if (this.f13151b == 0 || this.f13157h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13155f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13152c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTPagoBoni_Idcliente(long j10) {
        this.f13150a = (byte) 0;
        this.f13153d = j10;
    }

    public void setgxTv_SdtSDTPagoBoni_Monto(BigDecimal bigDecimal) {
        this.f13150a = (byte) 0;
        this.f13154e = bigDecimal;
    }

    public void setgxTv_SdtSDTPagoBoni_Notarjeta(String str) {
        this.f13150a = (byte) 0;
        this.f13158i = str;
    }

    public void setgxTv_SdtSDTPagoBoni_Password(String str) {
        this.f13150a = (byte) 0;
        this.f13159j = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTPagoBoni";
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
        kVar.s("monto", d0.trim(d0.strNoRound(this.f13154e, 15, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("noTarjeta", this.f13158i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("password", this.f13159j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("idCliente", d0.trim(d0.str(this.f13153d, 18, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTPagoBoni(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTPagoBoni");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTPagoBoni(u0 u0Var) {
        super(u0Var, "SdtSDTPagoBoni");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("monto", this.f13154e, false, false);
        AddObjectProperty("noTarjeta", this.f13158i, false, false);
        AddObjectProperty("password", this.f13159j, false, false);
        AddObjectProperty("idCliente", d0.ltrim(d0.str(this.f13153d, 18, 0)), false, false);
    }
}
