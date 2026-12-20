package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTPromociones_articulosRegaloItem extends com.genexus.xml.c {

    /* renamed from: l, reason: collision with root package name */
    private static HashMap f13374l = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13375a;

    /* renamed from: b, reason: collision with root package name */
    protected short f13376b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13377c;

    /* renamed from: d, reason: collision with root package name */
    protected BigDecimal f13378d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f13379e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f13380f;

    /* renamed from: g, reason: collision with root package name */
    protected BigDecimal f13381g;

    /* renamed from: h, reason: collision with root package name */
    protected String f13382h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f13383i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f13384j;

    /* renamed from: k, reason: collision with root package name */
    protected String f13385k;

    public SdtSDTPromociones_articulosRegaloItem() {
        this(new u0(SdtSDTPromociones_articulosRegaloItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13374l.get(str);
    }

    public BigDecimal getgxTv_SdtSDTPromociones_articulosRegaloItem_Cantidad() {
        return this.f13381g;
    }

    public BigDecimal getgxTv_SdtSDTPromociones_articulosRegaloItem_Folio() {
        return this.f13379e;
    }

    public BigDecimal getgxTv_SdtSDTPromociones_articulosRegaloItem_Tipo() {
        return this.f13380f;
    }

    public BigDecimal getgxTv_SdtSDTPromociones_articulosRegaloItem_Total() {
        return this.f13378d;
    }

    public String getgxTv_SdtSDTPromociones_articulosRegaloItem_Upc() {
        return this.f13385k;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f13378d = bigDecimal;
        this.f13375a = (byte) 1;
        this.f13379e = bigDecimal;
        this.f13380f = bigDecimal;
        this.f13381g = bigDecimal;
        this.f13385k = "";
        this.f13382h = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13384j = false;
        this.f13382h = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13377c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13382h) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13376b = (short) 0;
                this.f13383i = false;
                if (d0.strcmp2(jVar.h0(), "total")) {
                    this.f13378d = h2.k.f(jVar.m0());
                    this.f13383i = true;
                    if (t02 > 0) {
                        this.f13376b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "folio")) {
                    this.f13379e = h2.k.f(jVar.m0());
                    this.f13383i = true;
                    if (t02 > 0) {
                        this.f13376b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipo")) {
                    this.f13380f = h2.k.f(jVar.m0());
                    this.f13383i = true;
                    if (t02 > 0) {
                        this.f13376b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "cantidad")) {
                    this.f13381g = h2.k.f(jVar.m0());
                    this.f13383i = true;
                    if (t02 > 0) {
                        this.f13376b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "upc")) {
                    this.f13385k = jVar.m0();
                    this.f13383i = true;
                    if (t02 > 0) {
                        this.f13376b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13383i) {
                    this.f13376b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13377c = (short) (this.f13377c + 1);
                if (this.f13376b == 0 || this.f13384j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13382h);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13377c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTPromociones_articulosRegaloItem_Cantidad(BigDecimal bigDecimal) {
        this.f13375a = (byte) 0;
        this.f13381g = bigDecimal;
    }

    public void setgxTv_SdtSDTPromociones_articulosRegaloItem_Folio(BigDecimal bigDecimal) {
        this.f13375a = (byte) 0;
        this.f13379e = bigDecimal;
    }

    public void setgxTv_SdtSDTPromociones_articulosRegaloItem_Tipo(BigDecimal bigDecimal) {
        this.f13375a = (byte) 0;
        this.f13380f = bigDecimal;
    }

    public void setgxTv_SdtSDTPromociones_articulosRegaloItem_Total(BigDecimal bigDecimal) {
        this.f13375a = (byte) 0;
        this.f13378d = bigDecimal;
    }

    public void setgxTv_SdtSDTPromociones_articulosRegaloItem_Upc(String str) {
        this.f13375a = (byte) 0;
        this.f13385k = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTPromociones.articulosRegaloItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("total", d0.trim(d0.strNoRound(this.f13378d, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("folio", d0.trim(d0.strNoRound(this.f13379e, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipo", d0.trim(d0.strNoRound(this.f13380f, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("cantidad", d0.trim(d0.strNoRound(this.f13381g, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("upc", this.f13385k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTPromociones_articulosRegaloItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTPromociones_articulosRegaloItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTPromociones_articulosRegaloItem(u0 u0Var) {
        super(u0Var, "SdtSDTPromociones_articulosRegaloItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("total", this.f13378d, false, false);
        AddObjectProperty("folio", this.f13379e, false, false);
        AddObjectProperty("tipo", this.f13380f, false, false);
        AddObjectProperty("cantidad", this.f13381g, false, false);
        AddObjectProperty("upc", this.f13385k, false, false);
    }
}
