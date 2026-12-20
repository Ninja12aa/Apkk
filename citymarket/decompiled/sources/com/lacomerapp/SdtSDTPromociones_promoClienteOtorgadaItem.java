package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTPromociones_promoClienteOtorgadaItem extends com.genexus.xml.c {

    /* renamed from: l, reason: collision with root package name */
    private static HashMap f13414l = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13415a;

    /* renamed from: b, reason: collision with root package name */
    protected short f13416b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13417c;

    /* renamed from: d, reason: collision with root package name */
    protected BigDecimal f13418d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f13419e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f13420f;

    /* renamed from: g, reason: collision with root package name */
    protected BigDecimal f13421g;

    /* renamed from: h, reason: collision with root package name */
    protected String f13422h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f13423i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f13424j;

    /* renamed from: k, reason: collision with root package name */
    protected String f13425k;

    public SdtSDTPromociones_promoClienteOtorgadaItem() {
        this(new u0(SdtSDTPromociones_promoClienteOtorgadaItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13414l.get(str);
    }

    public BigDecimal getgxTv_SdtSDTPromociones_promoClienteOtorgadaItem_Almonedero() {
        return this.f13419e;
    }

    public BigDecimal getgxTv_SdtSDTPromociones_promoClienteOtorgadaItem_Folio() {
        return this.f13420f;
    }

    public BigDecimal getgxTv_SdtSDTPromociones_promoClienteOtorgadaItem_Importe() {
        return this.f13418d;
    }

    public String getgxTv_SdtSDTPromociones_promoClienteOtorgadaItem_Leyenda() {
        return this.f13425k;
    }

    public BigDecimal getgxTv_SdtSDTPromociones_promoClienteOtorgadaItem_Payback() {
        return this.f13421g;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f13418d = bigDecimal;
        this.f13415a = (byte) 1;
        this.f13419e = bigDecimal;
        this.f13420f = bigDecimal;
        this.f13425k = "";
        this.f13421g = bigDecimal;
        this.f13422h = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13424j = false;
        this.f13422h = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13417c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13422h) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13416b = (short) 0;
                this.f13423i = false;
                if (d0.strcmp2(jVar.h0(), "importe")) {
                    this.f13418d = h2.k.f(jVar.m0());
                    this.f13423i = true;
                    if (t02 > 0) {
                        this.f13416b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "alMonedero")) {
                    this.f13419e = h2.k.f(jVar.m0());
                    this.f13423i = true;
                    if (t02 > 0) {
                        this.f13416b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "folio")) {
                    this.f13420f = h2.k.f(jVar.m0());
                    this.f13423i = true;
                    if (t02 > 0) {
                        this.f13416b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "leyenda")) {
                    this.f13425k = jVar.m0();
                    this.f13423i = true;
                    if (t02 > 0) {
                        this.f13416b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "payback")) {
                    this.f13421g = h2.k.f(jVar.m0());
                    this.f13423i = true;
                    if (t02 > 0) {
                        this.f13416b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13423i) {
                    this.f13416b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13417c = (short) (this.f13417c + 1);
                if (this.f13416b == 0 || this.f13424j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13422h);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13417c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTPromociones_promoClienteOtorgadaItem_Almonedero(BigDecimal bigDecimal) {
        this.f13415a = (byte) 0;
        this.f13419e = bigDecimal;
    }

    public void setgxTv_SdtSDTPromociones_promoClienteOtorgadaItem_Folio(BigDecimal bigDecimal) {
        this.f13415a = (byte) 0;
        this.f13420f = bigDecimal;
    }

    public void setgxTv_SdtSDTPromociones_promoClienteOtorgadaItem_Importe(BigDecimal bigDecimal) {
        this.f13415a = (byte) 0;
        this.f13418d = bigDecimal;
    }

    public void setgxTv_SdtSDTPromociones_promoClienteOtorgadaItem_Leyenda(String str) {
        this.f13415a = (byte) 0;
        this.f13425k = str;
    }

    public void setgxTv_SdtSDTPromociones_promoClienteOtorgadaItem_Payback(BigDecimal bigDecimal) {
        this.f13415a = (byte) 0;
        this.f13421g = bigDecimal;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTPromociones.promoClienteOtorgadaItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("importe", d0.trim(d0.strNoRound(this.f13418d, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("alMonedero", d0.trim(d0.strNoRound(this.f13419e, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("folio", d0.trim(d0.strNoRound(this.f13420f, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("leyenda", this.f13425k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("payback", d0.trim(d0.strNoRound(this.f13421g, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTPromociones_promoClienteOtorgadaItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTPromociones_promoClienteOtorgadaItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTPromociones_promoClienteOtorgadaItem(u0 u0Var) {
        super(u0Var, "SdtSDTPromociones_promoClienteOtorgadaItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("importe", this.f13418d, false, false);
        AddObjectProperty("alMonedero", this.f13419e, false, false);
        AddObjectProperty("folio", this.f13420f, false, false);
        AddObjectProperty("leyenda", this.f13425k, false, false);
        AddObjectProperty("payback", this.f13421g, false, false);
    }
}
