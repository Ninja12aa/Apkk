package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTCombinadoPaypal_paymentListItem extends com.genexus.xml.c {

    /* renamed from: o, reason: collision with root package name */
    private static HashMap f12409o = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12410a;

    /* renamed from: b, reason: collision with root package name */
    protected short f12411b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12412c;

    /* renamed from: d, reason: collision with root package name */
    protected short f12413d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f12414e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f12415f;

    /* renamed from: g, reason: collision with root package name */
    protected String f12416g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f12417h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f12418i;

    /* renamed from: j, reason: collision with root package name */
    protected String f12419j;

    /* renamed from: k, reason: collision with root package name */
    protected String f12420k;

    /* renamed from: l, reason: collision with root package name */
    protected String f12421l;

    /* renamed from: m, reason: collision with root package name */
    protected String f12422m;

    /* renamed from: n, reason: collision with root package name */
    protected String f12423n;

    public SdtSDTCombinadoPaypal_paymentListItem() {
        this(new u0(SdtSDTCombinadoPaypal_paymentListItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12409o.get(str);
    }

    public String getgxTv_SdtSDTCombinadoPaypal_paymentListItem_Estatuscode() {
        return this.f12422m;
    }

    public String getgxTv_SdtSDTCombinadoPaypal_paymentListItem_Estatustransaction() {
        return this.f12421l;
    }

    public String getgxTv_SdtSDTCombinadoPaypal_paymentListItem_Marchanttransaction() {
        return this.f12423n;
    }

    public String getgxTv_SdtSDTCombinadoPaypal_paymentListItem_Notarjeta() {
        return this.f12420k;
    }

    public BigDecimal getgxTv_SdtSDTCombinadoPaypal_paymentListItem_Pedicimtot() {
        return this.f12415f;
    }

    public BigDecimal getgxTv_SdtSDTCombinadoPaypal_paymentListItem_Pedireservtot() {
        return this.f12414e;
    }

    public short getgxTv_SdtSDTCombinadoPaypal_paymentListItem_Tipotar() {
        return this.f12411b;
    }

    public String getgxTv_SdtSDTCombinadoPaypal_paymentListItem_Tranidautoriza() {
        return this.f12419j;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f12418i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12410a = (byte) 1;
        this.f12419j = "";
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f12414e = bigDecimal;
        this.f12415f = bigDecimal;
        this.f12420k = "";
        this.f12421l = "";
        this.f12422m = "";
        this.f12423n = "";
        this.f12416g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12418i = false;
        this.f12416g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12413d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12416g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12412c = (short) 0;
                this.f12417h = false;
                if (d0.strcmp2(jVar.h0(), "tipoTar")) {
                    this.f12411b = (short) getnumericvalue(jVar.m0());
                    this.f12417h = true;
                    if (t02 > 0) {
                        this.f12412c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tranIdAutoriza")) {
                    this.f12419j = jVar.m0();
                    this.f12417h = true;
                    if (t02 > 0) {
                        this.f12412c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediReservTot")) {
                    this.f12414e = h2.k.f(jVar.m0());
                    this.f12417h = true;
                    if (t02 > 0) {
                        this.f12412c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediCimTot")) {
                    this.f12415f = h2.k.f(jVar.m0());
                    this.f12417h = true;
                    if (t02 > 0) {
                        this.f12412c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "noTarjeta")) {
                    this.f12420k = jVar.m0();
                    this.f12417h = true;
                    if (t02 > 0) {
                        this.f12412c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "estatusTransaction")) {
                    this.f12421l = jVar.m0();
                    this.f12417h = true;
                    if (t02 > 0) {
                        this.f12412c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "estatusCode")) {
                    this.f12422m = jVar.m0();
                    this.f12417h = true;
                    if (t02 > 0) {
                        this.f12412c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "marchantTransaction")) {
                    this.f12423n = jVar.m0();
                    this.f12417h = true;
                    if (t02 > 0) {
                        this.f12412c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12417h) {
                    this.f12412c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12413d = (short) (this.f12413d + 1);
                if (this.f12412c == 0 || this.f12418i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12416g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12413d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTCombinadoPaypal_paymentListItem_Estatuscode(String str) {
        this.f12410a = (byte) 0;
        this.f12422m = str;
    }

    public void setgxTv_SdtSDTCombinadoPaypal_paymentListItem_Estatustransaction(String str) {
        this.f12410a = (byte) 0;
        this.f12421l = str;
    }

    public void setgxTv_SdtSDTCombinadoPaypal_paymentListItem_Marchanttransaction(String str) {
        this.f12410a = (byte) 0;
        this.f12423n = str;
    }

    public void setgxTv_SdtSDTCombinadoPaypal_paymentListItem_Notarjeta(String str) {
        this.f12410a = (byte) 0;
        this.f12420k = str;
    }

    public void setgxTv_SdtSDTCombinadoPaypal_paymentListItem_Pedicimtot(BigDecimal bigDecimal) {
        this.f12410a = (byte) 0;
        this.f12415f = bigDecimal;
    }

    public void setgxTv_SdtSDTCombinadoPaypal_paymentListItem_Pedireservtot(BigDecimal bigDecimal) {
        this.f12410a = (byte) 0;
        this.f12414e = bigDecimal;
    }

    public void setgxTv_SdtSDTCombinadoPaypal_paymentListItem_Tipotar(short s10) {
        this.f12410a = (byte) 0;
        this.f12411b = s10;
    }

    public void setgxTv_SdtSDTCombinadoPaypal_paymentListItem_Tranidautoriza(String str) {
        this.f12410a = (byte) 0;
        this.f12419j = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTCombinadoPaypal.paymentListItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("tipoTar", d0.trim(d0.str(this.f12411b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tranIdAutoriza", this.f12419j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediReservTot", d0.trim(d0.strNoRound(this.f12414e, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediCimTot", d0.trim(d0.strNoRound(this.f12415f, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("noTarjeta", this.f12420k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("estatusTransaction", this.f12421l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("estatusCode", this.f12422m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("marchantTransaction", this.f12423n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTCombinadoPaypal_paymentListItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTCombinadoPaypal_paymentListItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTCombinadoPaypal_paymentListItem(u0 u0Var) {
        super(u0Var, "SdtSDTCombinadoPaypal_paymentListItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("tipoTar", Short.valueOf(this.f12411b), false, false);
        AddObjectProperty("tranIdAutoriza", this.f12419j, false, false);
        AddObjectProperty("pediReservTot", d0.ltrim(d0.strNoRound(this.f12414e, 18, 2)), false, false);
        AddObjectProperty("pediCimTot", d0.ltrim(d0.strNoRound(this.f12415f, 18, 2)), false, false);
        AddObjectProperty("noTarjeta", this.f12420k, false, false);
        AddObjectProperty("estatusTransaction", this.f12421l, false, false);
        AddObjectProperty("estatusCode", this.f12422m, false, false);
        AddObjectProperty("marchantTransaction", this.f12423n, false, false);
    }
}
