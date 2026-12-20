package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSdtConsultaCtaBoni_movimientosBoniVOItem extends com.genexus.xml.c {

    /* renamed from: m, reason: collision with root package name */
    private static HashMap f15115m = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15116a;

    /* renamed from: b, reason: collision with root package name */
    protected short f15117b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15118c;

    /* renamed from: d, reason: collision with root package name */
    protected long f15119d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f15120e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f15121f;

    /* renamed from: g, reason: collision with root package name */
    protected String f15122g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f15123h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f15124i;

    /* renamed from: j, reason: collision with root package name */
    protected String f15125j;

    /* renamed from: k, reason: collision with root package name */
    protected String f15126k;

    /* renamed from: l, reason: collision with root package name */
    protected String f15127l;

    public SdtSdtConsultaCtaBoni_movimientosBoniVOItem() {
        this(new u0(SdtSdtConsultaCtaBoni_movimientosBoniVOItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15115m.get(str);
    }

    public long getgxTv_SdtSdtConsultaCtaBoni_movimientosBoniVOItem_Fechamov() {
        return this.f15119d;
    }

    public BigDecimal getgxTv_SdtSdtConsultaCtaBoni_movimientosBoniVOItem_Importe() {
        return this.f15120e;
    }

    public String getgxTv_SdtSdtConsultaCtaBoni_movimientosBoniVOItem_Movimiento() {
        return this.f15126k;
    }

    public BigDecimal getgxTv_SdtSdtConsultaCtaBoni_movimientosBoniVOItem_Saldo() {
        return this.f15121f;
    }

    public String getgxTv_SdtSdtConsultaCtaBoni_movimientosBoniVOItem_Sucursal() {
        return this.f15125j;
    }

    public String getgxTv_SdtSdtConsultaCtaBoni_movimientosBoniVOItem_Tarjeta() {
        return this.f15127l;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f15124i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f15120e = bigDecimal;
        this.f15116a = (byte) 1;
        this.f15125j = "";
        this.f15126k = "";
        this.f15121f = bigDecimal;
        this.f15127l = "";
        this.f15122g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15124i = false;
        this.f15122g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15118c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15122g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15117b = (short) 0;
                this.f15123h = false;
                if (d0.strcmp2(jVar.h0(), "importe")) {
                    this.f15120e = h2.k.f(jVar.m0());
                    this.f15123h = true;
                    if (t02 > 0) {
                        this.f15117b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "sucursal")) {
                    this.f15125j = jVar.m0();
                    this.f15123h = true;
                    if (t02 > 0) {
                        this.f15117b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "movimiento")) {
                    this.f15126k = jVar.m0();
                    this.f15123h = true;
                    if (t02 > 0) {
                        this.f15117b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "fechaMov")) {
                    this.f15119d = getnumericvalue(jVar.m0());
                    this.f15123h = true;
                    if (t02 > 0) {
                        this.f15117b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "saldo")) {
                    this.f15121f = h2.k.f(jVar.m0());
                    this.f15123h = true;
                    if (t02 > 0) {
                        this.f15117b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tarjeta")) {
                    this.f15127l = jVar.m0();
                    this.f15123h = true;
                    if (t02 > 0) {
                        this.f15117b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15123h) {
                    this.f15117b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15118c = (short) (this.f15118c + 1);
                if (this.f15117b == 0 || this.f15124i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15122g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15118c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("importe", d0.trim(d0.str(this.f15120e, 18, 2)));
        dVar.b("sucursal", d0.trim(this.f15125j));
        dVar.b("movimiento", d0.trim(this.f15126k));
        dVar.b("fechaMov", d0.trim(d0.str(this.f15119d, 10, 0)));
        dVar.b("saldo", d0.trim(d0.str(this.f15121f, 18, 2)));
        dVar.b("tarjeta", d0.trim(this.f15127l));
    }

    public void setgxTv_SdtSdtConsultaCtaBoni_movimientosBoniVOItem_Fechamov(long j10) {
        this.f15116a = (byte) 0;
        this.f15119d = j10;
    }

    public void setgxTv_SdtSdtConsultaCtaBoni_movimientosBoniVOItem_Importe(BigDecimal bigDecimal) {
        this.f15116a = (byte) 0;
        this.f15120e = bigDecimal;
    }

    public void setgxTv_SdtSdtConsultaCtaBoni_movimientosBoniVOItem_Movimiento(String str) {
        this.f15116a = (byte) 0;
        this.f15126k = str;
    }

    public void setgxTv_SdtSdtConsultaCtaBoni_movimientosBoniVOItem_Saldo(BigDecimal bigDecimal) {
        this.f15116a = (byte) 0;
        this.f15121f = bigDecimal;
    }

    public void setgxTv_SdtSdtConsultaCtaBoni_movimientosBoniVOItem_Sucursal(String str) {
        this.f15116a = (byte) 0;
        this.f15125j = str;
    }

    public void setgxTv_SdtSdtConsultaCtaBoni_movimientosBoniVOItem_Tarjeta(String str) {
        this.f15116a = (byte) 0;
        this.f15127l = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SdtConsultaCtaBoni.movimientosBoniVOItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("importe", d0.trim(d0.strNoRound(this.f15120e, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("sucursal", this.f15125j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("movimiento", this.f15126k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("fechaMov", d0.trim(d0.str(this.f15119d, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("saldo", d0.trim(d0.strNoRound(this.f15121f, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tarjeta", this.f15127l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSdtConsultaCtaBoni_movimientosBoniVOItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSdtConsultaCtaBoni_movimientosBoniVOItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSdtConsultaCtaBoni_movimientosBoniVOItem(u0 u0Var) {
        super(u0Var, "SdtSdtConsultaCtaBoni_movimientosBoniVOItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("importe", d0.ltrim(d0.strNoRound(this.f15120e, 18, 2)), false, false);
        AddObjectProperty("sucursal", this.f15125j, false, false);
        AddObjectProperty("movimiento", this.f15126k, false, false);
        AddObjectProperty("fechaMov", Long.valueOf(this.f15119d), false, false);
        AddObjectProperty("saldo", d0.ltrim(d0.strNoRound(this.f15121f, 18, 2)), false, false);
        AddObjectProperty("tarjeta", this.f15127l, false, false);
    }
}
