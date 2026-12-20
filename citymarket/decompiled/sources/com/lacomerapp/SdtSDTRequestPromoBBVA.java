package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTRequestPromoBBVA extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f13539k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13540a;

    /* renamed from: b, reason: collision with root package name */
    protected short f13541b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13542c;

    /* renamed from: d, reason: collision with root package name */
    protected long f13543d;

    /* renamed from: e, reason: collision with root package name */
    protected long f13544e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f13545f;

    /* renamed from: g, reason: collision with root package name */
    protected String f13546g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f13547h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f13548i;

    /* renamed from: j, reason: collision with root package name */
    protected String f13549j;

    public SdtSDTRequestPromoBBVA() {
        this(new u0(SdtSDTRequestPromoBBVA.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13539k.get(str);
    }

    public long getgxTv_SdtSDTRequestPromoBBVA_Cliente() {
        return this.f13543d;
    }

    public String getgxTv_SdtSDTRequestPromoBBVA_Monedero() {
        return this.f13549j;
    }

    public BigDecimal getgxTv_SdtSDTRequestPromoBBVA_Monto() {
        return this.f13545f;
    }

    public long getgxTv_SdtSDTRequestPromoBBVA_Sucursal() {
        return this.f13544e;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f13548i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13545f = h2.k.f28513a;
        this.f13540a = (byte) 1;
        this.f13549j = "";
        this.f13546g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13548i = false;
        this.f13546g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13542c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13546g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13541b = (short) 0;
                this.f13547h = false;
                if (d0.strcmp2(jVar.h0(), "monto")) {
                    this.f13545f = h2.k.f(jVar.m0());
                    this.f13547h = true;
                    if (t02 > 0) {
                        this.f13541b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "cliente")) {
                    this.f13543d = getnumericvalue(jVar.m0());
                    this.f13547h = true;
                    if (t02 > 0) {
                        this.f13541b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "monedero")) {
                    this.f13549j = jVar.m0();
                    this.f13547h = true;
                    if (t02 > 0) {
                        this.f13541b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "sucursal")) {
                    this.f13544e = getnumericvalue(jVar.m0());
                    this.f13547h = true;
                    if (t02 > 0) {
                        this.f13541b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13547h) {
                    this.f13541b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13542c = (short) (this.f13542c + 1);
                if (this.f13541b == 0 || this.f13548i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13546g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13542c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTRequestPromoBBVA_Cliente(long j10) {
        this.f13540a = (byte) 0;
        this.f13543d = j10;
    }

    public void setgxTv_SdtSDTRequestPromoBBVA_Monedero(String str) {
        this.f13540a = (byte) 0;
        this.f13549j = str;
    }

    public void setgxTv_SdtSDTRequestPromoBBVA_Monto(BigDecimal bigDecimal) {
        this.f13540a = (byte) 0;
        this.f13545f = bigDecimal;
    }

    public void setgxTv_SdtSDTRequestPromoBBVA_Sucursal(long j10) {
        this.f13540a = (byte) 0;
        this.f13544e = j10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTRequestPromoBBVA";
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
        kVar.s("monto", d0.trim(d0.strNoRound(this.f13545f, 12, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("cliente", d0.trim(d0.str(this.f13543d, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("monedero", this.f13549j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("sucursal", d0.trim(d0.str(this.f13544e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTRequestPromoBBVA(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTRequestPromoBBVA");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTRequestPromoBBVA(u0 u0Var) {
        super(u0Var, "SdtSDTRequestPromoBBVA");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("monto", this.f13545f, false, false);
        AddObjectProperty("cliente", Long.valueOf(this.f13543d), false, false);
        AddObjectProperty("monedero", this.f13549j, false, false);
        AddObjectProperty("sucursal", Long.valueOf(this.f13544e), false, false);
    }
}
