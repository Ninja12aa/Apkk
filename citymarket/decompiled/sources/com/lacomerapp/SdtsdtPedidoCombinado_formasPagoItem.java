package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtPedidoCombinado_formasPagoItem extends com.genexus.xml.c {

    /* renamed from: o, reason: collision with root package name */
    private static HashMap f16174o = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16175a;

    /* renamed from: b, reason: collision with root package name */
    protected short f16176b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16177c;

    /* renamed from: d, reason: collision with root package name */
    protected short f16178d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f16179e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f16180f;

    /* renamed from: g, reason: collision with root package name */
    protected String f16181g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f16182h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f16183i;

    /* renamed from: j, reason: collision with root package name */
    protected String f16184j;

    /* renamed from: k, reason: collision with root package name */
    protected String f16185k;

    /* renamed from: l, reason: collision with root package name */
    protected String f16186l;

    /* renamed from: m, reason: collision with root package name */
    protected String f16187m;

    /* renamed from: n, reason: collision with root package name */
    protected String f16188n;

    public SdtsdtPedidoCombinado_formasPagoItem() {
        this(new u0(SdtsdtPedidoCombinado_formasPagoItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16174o.get(str);
    }

    public String getgxTv_SdtsdtPedidoCombinado_formasPagoItem_Estatuscode() {
        return this.f16187m;
    }

    public String getgxTv_SdtsdtPedidoCombinado_formasPagoItem_Estatustransaction() {
        return this.f16186l;
    }

    public String getgxTv_SdtsdtPedidoCombinado_formasPagoItem_Merchanttransaction() {
        return this.f16188n;
    }

    public String getgxTv_SdtsdtPedidoCombinado_formasPagoItem_Notarjeta() {
        return this.f16185k;
    }

    public BigDecimal getgxTv_SdtsdtPedidoCombinado_formasPagoItem_Pedicimtot() {
        return this.f16180f;
    }

    public BigDecimal getgxTv_SdtsdtPedidoCombinado_formasPagoItem_Pedireservtot() {
        return this.f16179e;
    }

    public short getgxTv_SdtsdtPedidoCombinado_formasPagoItem_Tipotar() {
        return this.f16176b;
    }

    public String getgxTv_SdtsdtPedidoCombinado_formasPagoItem_Tranidautoriza() {
        return this.f16184j;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f16183i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16175a = (byte) 1;
        this.f16184j = "";
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f16179e = bigDecimal;
        this.f16180f = bigDecimal;
        this.f16185k = "";
        this.f16186l = "";
        this.f16187m = "";
        this.f16188n = "";
        this.f16181g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16183i = false;
        this.f16181g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16178d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16181g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16177c = (short) 0;
                this.f16182h = false;
                if (d0.strcmp2(jVar.h0(), "tipoTar")) {
                    this.f16176b = (short) getnumericvalue(jVar.m0());
                    this.f16182h = true;
                    if (t02 > 0) {
                        this.f16177c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tranIdAutoriza")) {
                    this.f16184j = jVar.m0();
                    this.f16182h = true;
                    if (t02 > 0) {
                        this.f16177c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediReservTot")) {
                    this.f16179e = h2.k.f(jVar.m0());
                    this.f16182h = true;
                    if (t02 > 0) {
                        this.f16177c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediCimTot")) {
                    this.f16180f = h2.k.f(jVar.m0());
                    this.f16182h = true;
                    if (t02 > 0) {
                        this.f16177c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "noTarjeta")) {
                    this.f16185k = jVar.m0();
                    this.f16182h = true;
                    if (t02 > 0) {
                        this.f16177c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "estatusTransaction")) {
                    this.f16186l = jVar.m0();
                    this.f16182h = true;
                    if (t02 > 0) {
                        this.f16177c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "estatusCode")) {
                    this.f16187m = jVar.m0();
                    this.f16182h = true;
                    if (t02 > 0) {
                        this.f16177c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "merchantTransaction")) {
                    this.f16188n = jVar.m0();
                    this.f16182h = true;
                    if (t02 > 0) {
                        this.f16177c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16182h) {
                    this.f16177c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16178d = (short) (this.f16178d + 1);
                if (this.f16177c == 0 || this.f16183i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16181g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16178d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtsdtPedidoCombinado_formasPagoItem_Estatuscode(String str) {
        this.f16175a = (byte) 0;
        this.f16187m = str;
    }

    public void setgxTv_SdtsdtPedidoCombinado_formasPagoItem_Estatustransaction(String str) {
        this.f16175a = (byte) 0;
        this.f16186l = str;
    }

    public void setgxTv_SdtsdtPedidoCombinado_formasPagoItem_Merchanttransaction(String str) {
        this.f16175a = (byte) 0;
        this.f16188n = str;
    }

    public void setgxTv_SdtsdtPedidoCombinado_formasPagoItem_Notarjeta(String str) {
        this.f16175a = (byte) 0;
        this.f16185k = str;
    }

    public void setgxTv_SdtsdtPedidoCombinado_formasPagoItem_Pedicimtot(BigDecimal bigDecimal) {
        this.f16175a = (byte) 0;
        this.f16180f = bigDecimal;
    }

    public void setgxTv_SdtsdtPedidoCombinado_formasPagoItem_Pedireservtot(BigDecimal bigDecimal) {
        this.f16175a = (byte) 0;
        this.f16179e = bigDecimal;
    }

    public void setgxTv_SdtsdtPedidoCombinado_formasPagoItem_Tipotar(short s10) {
        this.f16175a = (byte) 0;
        this.f16176b = s10;
    }

    public void setgxTv_SdtsdtPedidoCombinado_formasPagoItem_Tranidautoriza(String str) {
        this.f16175a = (byte) 0;
        this.f16184j = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtPedidoCombinado.formasPagoItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("tipoTar", d0.trim(d0.str(this.f16176b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tranIdAutoriza", this.f16184j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediReservTot", d0.trim(d0.strNoRound(this.f16179e, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediCimTot", d0.trim(d0.strNoRound(this.f16180f, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("noTarjeta", this.f16185k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("estatusTransaction", this.f16186l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("estatusCode", this.f16187m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("merchantTransaction", this.f16188n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtPedidoCombinado_formasPagoItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtPedidoCombinado_formasPagoItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtPedidoCombinado_formasPagoItem(u0 u0Var) {
        super(u0Var, "SdtsdtPedidoCombinado_formasPagoItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("tipoTar", Short.valueOf(this.f16176b), false, false);
        AddObjectProperty("tranIdAutoriza", this.f16184j, false, false);
        AddObjectProperty("pediReservTot", d0.ltrim(d0.strNoRound(this.f16179e, 18, 2)), false, false);
        AddObjectProperty("pediCimTot", d0.ltrim(d0.strNoRound(this.f16180f, 18, 2)), false, false);
        AddObjectProperty("noTarjeta", this.f16185k, false, false);
        AddObjectProperty("estatusTransaction", this.f16186l, false, false);
        AddObjectProperty("estatusCode", this.f16187m, false, false);
        AddObjectProperty("merchantTransaction", this.f16188n, false, false);
    }
}
