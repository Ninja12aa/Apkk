package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTPromociones_cuadroAhorroItem extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f13405i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13406a;

    /* renamed from: b, reason: collision with root package name */
    protected short f13407b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13408c;

    /* renamed from: d, reason: collision with root package name */
    protected BigDecimal f13409d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f13410e;

    /* renamed from: f, reason: collision with root package name */
    protected String f13411f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f13412g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f13413h;

    public SdtSDTPromociones_cuadroAhorroItem() {
        this(new u0(SdtSDTPromociones_cuadroAhorroItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13405i.get(str);
    }

    public BigDecimal getgxTv_SdtSDTPromociones_cuadroAhorroItem_Importe() {
        return this.f13409d;
    }

    public BigDecimal getgxTv_SdtSDTPromociones_cuadroAhorroItem_Tipo() {
        return this.f13410e;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f13409d = bigDecimal;
        this.f13406a = (byte) 1;
        this.f13410e = bigDecimal;
        this.f13411f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13413h = false;
        this.f13411f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13408c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13411f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13407b = (short) 0;
                this.f13412g = false;
                if (d0.strcmp2(jVar.h0(), "importe")) {
                    this.f13409d = h2.k.f(jVar.m0());
                    this.f13412g = true;
                    if (t02 > 0) {
                        this.f13407b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipo")) {
                    this.f13410e = h2.k.f(jVar.m0());
                    this.f13412g = true;
                    if (t02 > 0) {
                        this.f13407b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13412g) {
                    this.f13407b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13408c = (short) (this.f13408c + 1);
                if (this.f13407b == 0 || this.f13413h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13411f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13408c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTPromociones_cuadroAhorroItem_Importe(BigDecimal bigDecimal) {
        this.f13406a = (byte) 0;
        this.f13409d = bigDecimal;
    }

    public void setgxTv_SdtSDTPromociones_cuadroAhorroItem_Tipo(BigDecimal bigDecimal) {
        this.f13406a = (byte) 0;
        this.f13410e = bigDecimal;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTPromociones.cuadroAhorroItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("importe", d0.trim(d0.strNoRound(this.f13409d, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipo", d0.trim(d0.strNoRound(this.f13410e, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTPromociones_cuadroAhorroItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTPromociones_cuadroAhorroItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTPromociones_cuadroAhorroItem(u0 u0Var) {
        super(u0Var, "SdtSDTPromociones_cuadroAhorroItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("importe", this.f13409d, false, false);
        AddObjectProperty("tipo", this.f13410e, false, false);
    }
}
