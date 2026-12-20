package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDT_Mone_Response_TipoPromociones_listPromoVOItem extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f14417i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f14418a;

    /* renamed from: b, reason: collision with root package name */
    protected short f14419b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14420c;

    /* renamed from: d, reason: collision with root package name */
    protected BigDecimal f14421d;

    /* renamed from: e, reason: collision with root package name */
    protected String f14422e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f14423f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f14424g;

    /* renamed from: h, reason: collision with root package name */
    protected String f14425h;

    public SdtSDT_Mone_Response_TipoPromociones_listPromoVOItem() {
        this(new u0(SdtSDT_Mone_Response_TipoPromociones_listPromoVOItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f14417i.get(str);
    }

    public String getgxTv_SdtSDT_Mone_Response_TipoPromociones_listPromoVOItem_Promocion() {
        return this.f14425h;
    }

    public BigDecimal getgxTv_SdtSDT_Mone_Response_TipoPromociones_listPromoVOItem_Tipopromocion() {
        return this.f14421d;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14425h = "";
        this.f14418a = (byte) 1;
        this.f14421d = h2.k.f28513a;
        this.f14422e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14424g = false;
        this.f14422e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14420c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14422e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14419b = (short) 0;
                this.f14423f = false;
                if (d0.strcmp2(jVar.h0(), "promocion")) {
                    this.f14425h = jVar.m0();
                    this.f14423f = true;
                    if (t02 > 0) {
                        this.f14419b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipoPromocion")) {
                    this.f14421d = h2.k.f(jVar.m0());
                    this.f14423f = true;
                    if (t02 > 0) {
                        this.f14419b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14423f) {
                    this.f14419b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14420c = (short) (this.f14420c + 1);
                if (this.f14419b == 0 || this.f14424g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14422e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14420c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDT_Mone_Response_TipoPromociones_listPromoVOItem_Promocion(String str) {
        this.f14418a = (byte) 0;
        this.f14425h = str;
    }

    public void setgxTv_SdtSDT_Mone_Response_TipoPromociones_listPromoVOItem_Tipopromocion(BigDecimal bigDecimal) {
        this.f14418a = (byte) 0;
        this.f14421d = bigDecimal;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDT_Mone_Response_TipoPromociones.listPromoVOItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("promocion", this.f14425h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipoPromocion", d0.trim(d0.strNoRound(this.f14421d, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDT_Mone_Response_TipoPromociones_listPromoVOItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDT_Mone_Response_TipoPromociones_listPromoVOItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDT_Mone_Response_TipoPromociones_listPromoVOItem(u0 u0Var) {
        super(u0Var, "SdtSDT_Mone_Response_TipoPromociones_listPromoVOItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("promocion", this.f14425h, false, false);
        AddObjectProperty("tipoPromocion", this.f14421d, false, false);
    }
}
