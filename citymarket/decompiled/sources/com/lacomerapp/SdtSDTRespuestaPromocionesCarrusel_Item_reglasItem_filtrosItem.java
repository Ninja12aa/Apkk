package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTRespuestaPromocionesCarrusel_Item_reglasItem_filtrosItem extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f13783i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13784a;

    /* renamed from: b, reason: collision with root package name */
    protected short f13785b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13786c;

    /* renamed from: d, reason: collision with root package name */
    protected BigDecimal f13787d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f13788e;

    /* renamed from: f, reason: collision with root package name */
    protected String f13789f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f13790g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f13791h;

    public SdtSDTRespuestaPromocionesCarrusel_Item_reglasItem_filtrosItem() {
        this(new u0(SdtSDTRespuestaPromocionesCarrusel_Item_reglasItem_filtrosItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13783i.get(str);
    }

    public BigDecimal getgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_reglasItem_filtrosItem_Id() {
        return this.f13788e;
    }

    public BigDecimal getgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_reglasItem_filtrosItem_Tipo() {
        return this.f13787d;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f13787d = bigDecimal;
        this.f13784a = (byte) 1;
        this.f13788e = bigDecimal;
        this.f13789f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13791h = false;
        this.f13789f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13786c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13789f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13785b = (short) 0;
                this.f13790g = false;
                if (d0.strcmp2(jVar.h0(), "tipo")) {
                    this.f13787d = h2.k.f(jVar.m0());
                    this.f13790g = true;
                    if (t02 > 0) {
                        this.f13785b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "id")) {
                    this.f13788e = h2.k.f(jVar.m0());
                    this.f13790g = true;
                    if (t02 > 0) {
                        this.f13785b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13790g) {
                    this.f13785b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13786c = (short) (this.f13786c + 1);
                if (this.f13785b == 0 || this.f13791h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13789f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13786c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_reglasItem_filtrosItem_Id(BigDecimal bigDecimal) {
        this.f13784a = (byte) 0;
        this.f13788e = bigDecimal;
    }

    public void setgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_reglasItem_filtrosItem_Tipo(BigDecimal bigDecimal) {
        this.f13784a = (byte) 0;
        this.f13787d = bigDecimal;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTRespuestaPromocionesCarrusel.Item.reglasItem.filtrosItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("tipo", d0.trim(d0.strNoRound(this.f13787d, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("id", d0.trim(d0.strNoRound(this.f13788e, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTRespuestaPromocionesCarrusel_Item_reglasItem_filtrosItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTRespuestaPromocionesCarrusel_Item_reglasItem_filtrosItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTRespuestaPromocionesCarrusel_Item_reglasItem_filtrosItem(u0 u0Var) {
        super(u0Var, "SdtSDTRespuestaPromocionesCarrusel_Item_reglasItem_filtrosItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("tipo", this.f13787d, false, false);
        AddObjectProperty("id", this.f13788e, false, false);
    }
}
