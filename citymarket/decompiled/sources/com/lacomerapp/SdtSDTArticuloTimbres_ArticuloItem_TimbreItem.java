package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTArticuloTimbres_ArticuloItem_TimbreItem extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f12268j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12269a;

    /* renamed from: b, reason: collision with root package name */
    protected short f12270b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12271c;

    /* renamed from: d, reason: collision with root package name */
    protected short f12272d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f12273e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f12274f;

    /* renamed from: g, reason: collision with root package name */
    protected String f12275g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f12276h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f12277i;

    public SdtSDTArticuloTimbres_ArticuloItem_TimbreItem() {
        this(new u0(SdtSDTArticuloTimbres_ArticuloItem_TimbreItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12268j.get(str);
    }

    public BigDecimal getgxTv_SdtSDTArticuloTimbres_ArticuloItem_TimbreItem_Precioespecial() {
        return this.f12273e;
    }

    public BigDecimal getgxTv_SdtSDTArticuloTimbres_ArticuloItem_TimbreItem_Precionormal() {
        return this.f12274f;
    }

    public short getgxTv_SdtSDTArticuloTimbres_ArticuloItem_TimbreItem_Timbres() {
        return this.f12270b;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f12277i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f12273e = bigDecimal;
        this.f12269a = (byte) 1;
        this.f12274f = bigDecimal;
        this.f12275g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12277i = false;
        this.f12275g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12272d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12275g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12271c = (short) 0;
                this.f12276h = false;
                if (d0.strcmp2(jVar.h0(), "PrecioEspecial")) {
                    this.f12273e = h2.k.f(jVar.m0());
                    this.f12276h = true;
                    if (t02 > 0) {
                        this.f12271c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PrecioNormal")) {
                    this.f12274f = h2.k.f(jVar.m0());
                    this.f12276h = true;
                    if (t02 > 0) {
                        this.f12271c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timbres")) {
                    this.f12270b = (short) getnumericvalue(jVar.m0());
                    this.f12276h = true;
                    if (t02 > 0) {
                        this.f12271c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12276h) {
                    this.f12271c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12272d = (short) (this.f12272d + 1);
                if (this.f12271c == 0 || this.f12277i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12275g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12272d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTArticuloTimbres_ArticuloItem_TimbreItem_Precioespecial(BigDecimal bigDecimal) {
        this.f12269a = (byte) 0;
        this.f12273e = bigDecimal;
    }

    public void setgxTv_SdtSDTArticuloTimbres_ArticuloItem_TimbreItem_Precionormal(BigDecimal bigDecimal) {
        this.f12269a = (byte) 0;
        this.f12274f = bigDecimal;
    }

    public void setgxTv_SdtSDTArticuloTimbres_ArticuloItem_TimbreItem_Timbres(short s10) {
        this.f12269a = (byte) 0;
        this.f12270b = s10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTArticuloTimbres.ArticuloItem.TimbreItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("PrecioEspecial", d0.trim(d0.strNoRound(this.f12273e, 12, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PrecioNormal", d0.trim(d0.strNoRound(this.f12274f, 12, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Timbres", d0.trim(d0.str(this.f12270b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTArticuloTimbres_ArticuloItem_TimbreItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTArticuloTimbres_ArticuloItem_TimbreItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTArticuloTimbres_ArticuloItem_TimbreItem(u0 u0Var) {
        super(u0Var, "SdtSDTArticuloTimbres_ArticuloItem_TimbreItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("PrecioEspecial", this.f12273e, false, false);
        AddObjectProperty("PrecioNormal", this.f12274f, false, false);
        AddObjectProperty("Timbres", Short.valueOf(this.f12270b), false, false);
    }
}
