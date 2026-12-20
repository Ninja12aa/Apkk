package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTRespuestaPromocionesCarrusel_Item_reglasItem extends com.genexus.xml.c {

    /* renamed from: o, reason: collision with root package name */
    private static HashMap f13768o = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13769a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f13770b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13771c;

    /* renamed from: d, reason: collision with root package name */
    protected short f13772d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f13773e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f13774f;

    /* renamed from: g, reason: collision with root package name */
    protected BigDecimal f13775g;

    /* renamed from: h, reason: collision with root package name */
    protected BigDecimal f13776h;

    /* renamed from: i, reason: collision with root package name */
    protected BigDecimal f13777i;

    /* renamed from: j, reason: collision with root package name */
    protected BigDecimal f13778j;

    /* renamed from: k, reason: collision with root package name */
    protected String f13779k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f13780l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f13781m;

    /* renamed from: n, reason: collision with root package name */
    protected h2.p f13782n;

    public SdtSDTRespuestaPromocionesCarrusel_Item_reglasItem() {
        this(new u0(SdtSDTRespuestaPromocionesCarrusel_Item_reglasItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13768o.get(str);
    }

    public BigDecimal getgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_reglasItem_Descuento() {
        return this.f13773e;
    }

    public h2.p getgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_reglasItem_Filtros() {
        if (this.f13782n == null) {
            this.f13782n = new h2.p(SdtSDTRespuestaPromocionesCarrusel_Item_reglasItem_filtrosItem.class, "SDTRespuestaPromocionesCarrusel.Item.reglasItem.filtrosItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f13770b = (byte) 0;
        this.f13769a = (byte) 0;
        return this.f13782n;
    }

    public boolean getgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_reglasItem_Filtros_IsNull() {
        return this.f13782n == null;
    }

    public byte getgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_reglasItem_Filtros_N() {
        return this.f13770b;
    }

    public BigDecimal getgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_reglasItem_Id() {
        return this.f13777i;
    }

    public BigDecimal getgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_reglasItem_Idcoberturadescuento() {
        return this.f13778j;
    }

    public BigDecimal getgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_reglasItem_Idtipodescuento() {
        return this.f13774f;
    }

    public BigDecimal getgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_reglasItem_Minimoarticulos() {
        return this.f13775g;
    }

    public BigDecimal getgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_reglasItem_Minimomonto() {
        return this.f13776h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f13773e = bigDecimal;
        this.f13769a = (byte) 1;
        this.f13774f = bigDecimal;
        this.f13775g = bigDecimal;
        this.f13776h = bigDecimal;
        this.f13770b = (byte) 1;
        this.f13777i = bigDecimal;
        this.f13778j = bigDecimal;
        this.f13779k = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13781m = false;
        this.f13779k = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13772d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13779k) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13771c = (short) 0;
                this.f13780l = false;
                if (d0.strcmp2(jVar.h0(), "descuento")) {
                    this.f13773e = h2.k.f(jVar.m0());
                    this.f13780l = true;
                    if (t02 > 0) {
                        this.f13771c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "idTipoDescuento")) {
                    this.f13774f = h2.k.f(jVar.m0());
                    this.f13780l = true;
                    if (t02 > 0) {
                        this.f13771c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "minimoArticulos")) {
                    this.f13775g = h2.k.f(jVar.m0());
                    this.f13780l = true;
                    if (t02 > 0) {
                        this.f13771c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "minimoMonto")) {
                    this.f13776h = h2.k.f(jVar.m0());
                    this.f13780l = true;
                    if (t02 > 0) {
                        this.f13771c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "filtros")) {
                    if (this.f13782n == null) {
                        this.f13782n = new h2.p(SdtSDTRespuestaPromocionesCarrusel_Item_reglasItem_filtrosItem.class, "SDTRespuestaPromocionesCarrusel.Item.reglasItem.filtrosItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f13782n.T(jVar, "filtros", "filtrosItem");
                    }
                    this.f13780l = true;
                    if (t02 > 0) {
                        this.f13771c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "filtros")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "id")) {
                    this.f13777i = h2.k.f(jVar.m0());
                    this.f13780l = true;
                    if (t02 > 0) {
                        this.f13771c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "idCoberturaDescuento")) {
                    this.f13778j = h2.k.f(jVar.m0());
                    this.f13780l = true;
                    if (t02 > 0) {
                        this.f13771c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13780l) {
                    this.f13771c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13772d = (short) (this.f13772d + 1);
                if (this.f13771c == 0 || this.f13781m) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13779k);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13772d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_reglasItem_Descuento(BigDecimal bigDecimal) {
        this.f13769a = (byte) 0;
        this.f13773e = bigDecimal;
    }

    public void setgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_reglasItem_Filtros(h2.p pVar) {
        this.f13770b = (byte) 0;
        this.f13769a = (byte) 0;
        this.f13782n = pVar;
    }

    public void setgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_reglasItem_Filtros_SetNull() {
        this.f13770b = (byte) 1;
        this.f13782n = null;
    }

    public void setgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_reglasItem_Id(BigDecimal bigDecimal) {
        this.f13769a = (byte) 0;
        this.f13777i = bigDecimal;
    }

    public void setgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_reglasItem_Idcoberturadescuento(BigDecimal bigDecimal) {
        this.f13769a = (byte) 0;
        this.f13778j = bigDecimal;
    }

    public void setgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_reglasItem_Idtipodescuento(BigDecimal bigDecimal) {
        this.f13769a = (byte) 0;
        this.f13774f = bigDecimal;
    }

    public void setgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_reglasItem_Minimoarticulos(BigDecimal bigDecimal) {
        this.f13769a = (byte) 0;
        this.f13775g = bigDecimal;
    }

    public void setgxTv_SdtSDTRespuestaPromocionesCarrusel_Item_reglasItem_Minimomonto(BigDecimal bigDecimal) {
        this.f13769a = (byte) 0;
        this.f13776h = bigDecimal;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTRespuestaPromocionesCarrusel.Item.reglasItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("descuento", d0.trim(d0.strNoRound(this.f13773e, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("idTipoDescuento", d0.trim(d0.strNoRound(this.f13774f, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("minimoArticulos", d0.trim(d0.strNoRound(this.f13775g, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("minimoMonto", d0.trim(d0.strNoRound(this.f13776h, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f13782n != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f13782n.f0(kVar, "filtros", str3, "filtrosItem", str3);
        }
        kVar.s("id", d0.trim(d0.strNoRound(this.f13777i, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("idCoberturaDescuento", d0.trim(d0.strNoRound(this.f13778j, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTRespuestaPromocionesCarrusel_Item_reglasItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTRespuestaPromocionesCarrusel_Item_reglasItem");
        this.f13782n = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTRespuestaPromocionesCarrusel_Item_reglasItem(u0 u0Var) {
        super(u0Var, "SdtSDTRespuestaPromocionesCarrusel_Item_reglasItem");
        this.f13782n = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("descuento", this.f13773e, false, false);
        AddObjectProperty("idTipoDescuento", this.f13774f, false, false);
        AddObjectProperty("minimoArticulos", this.f13775g, false, false);
        AddObjectProperty("minimoMonto", this.f13776h, false, false);
        h2.p pVar = this.f13782n;
        if (pVar != null) {
            AddObjectProperty("filtros", pVar, false, false);
        }
        AddObjectProperty("id", this.f13777i, false, false);
        AddObjectProperty("idCoberturaDescuento", this.f13778j, false, false);
    }
}
