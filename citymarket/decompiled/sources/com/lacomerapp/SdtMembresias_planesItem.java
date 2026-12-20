package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtMembresias_planesItem extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f9765j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f9766a;

    /* renamed from: b, reason: collision with root package name */
    protected short f9767b;

    /* renamed from: c, reason: collision with root package name */
    protected short f9768c;

    /* renamed from: d, reason: collision with root package name */
    protected short f9769d;

    /* renamed from: e, reason: collision with root package name */
    protected short f9770e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f9771f;

    /* renamed from: g, reason: collision with root package name */
    protected String f9772g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f9773h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f9774i;

    public SdtMembresias_planesItem() {
        this(new u0(SdtMembresias_planesItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f9765j.get(str);
    }

    public short getgxTv_SdtMembresias_planesItem_Clave() {
        return this.f9768c;
    }

    public BigDecimal getgxTv_SdtMembresias_planesItem_Idmembresia() {
        return this.f9771f;
    }

    public short getgxTv_SdtMembresias_planesItem_Idtipoplan() {
        return this.f9767b;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f9774i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f9771f = h2.k.f28513a;
        this.f9766a = (byte) 1;
        this.f9772g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f9774i = false;
        this.f9772g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f9770e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f9772g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f9769d = (short) 0;
                this.f9773h = false;
                if (d0.strcmp2(jVar.h0(), "idMembresia")) {
                    this.f9771f = h2.k.f(jVar.m0());
                    this.f9773h = true;
                    if (t02 > 0) {
                        this.f9769d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "idTipoPlan")) {
                    this.f9767b = (short) getnumericvalue(jVar.m0());
                    this.f9773h = true;
                    if (t02 > 0) {
                        this.f9769d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "clave")) {
                    this.f9768c = (short) getnumericvalue(jVar.m0());
                    this.f9773h = true;
                    if (t02 > 0) {
                        this.f9769d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f9773h) {
                    this.f9769d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f9770e = (short) (this.f9770e + 1);
                if (this.f9769d == 0 || this.f9774i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f9772g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f9770e * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtMembresias_planesItem_Clave(short s10) {
        this.f9766a = (byte) 0;
        this.f9768c = s10;
    }

    public void setgxTv_SdtMembresias_planesItem_Idmembresia(BigDecimal bigDecimal) {
        this.f9766a = (byte) 0;
        this.f9771f = bigDecimal;
    }

    public void setgxTv_SdtMembresias_planesItem_Idtipoplan(short s10) {
        this.f9766a = (byte) 0;
        this.f9767b = s10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "Membresias.planesItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("idMembresia", d0.trim(d0.strNoRound(this.f9771f, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("idTipoPlan", d0.trim(d0.str(this.f9767b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("clave", d0.trim(d0.str(this.f9768c, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtMembresias_planesItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtMembresias_planesItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtMembresias_planesItem(u0 u0Var) {
        super(u0Var, "SdtMembresias_planesItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("idMembresia", this.f9771f, false, false);
        AddObjectProperty("idTipoPlan", Short.valueOf(this.f9767b), false, false);
        AddObjectProperty("clave", Short.valueOf(this.f9768c), false, false);
    }
}
