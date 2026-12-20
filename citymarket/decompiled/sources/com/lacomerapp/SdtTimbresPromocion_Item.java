package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtTimbresPromocion_Item extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f15257i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15258a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f15259b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15260c;

    /* renamed from: d, reason: collision with root package name */
    protected short f15261d;

    /* renamed from: e, reason: collision with root package name */
    protected short f15262e;

    /* renamed from: f, reason: collision with root package name */
    protected String f15263f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f15264g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f15265h;

    public SdtTimbresPromocion_Item() {
        this(new u0(SdtTimbresPromocion_Item.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15257i.get(str);
    }

    public byte getgxTv_SdtTimbresPromocion_Item_Promocion() {
        return this.f15258a;
    }

    public short getgxTv_SdtTimbresPromocion_Item_Timbres() {
        return this.f15260c;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f15265h = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15259b = (byte) 1;
        this.f15263f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15265h = false;
        this.f15263f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15262e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15263f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15261d = (short) 0;
                this.f15264g = false;
                if (d0.strcmp2(jVar.h0(), "Promocion")) {
                    this.f15258a = (byte) getnumericvalue(jVar.m0());
                    this.f15264g = true;
                    if (t02 > 0) {
                        this.f15261d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timbres")) {
                    this.f15260c = (short) getnumericvalue(jVar.m0());
                    this.f15264g = true;
                    if (t02 > 0) {
                        this.f15261d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15264g) {
                    this.f15261d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15262e = (short) (this.f15262e + 1);
                if (this.f15261d == 0 || this.f15265h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15263f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15262e * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtTimbresPromocion_Item_Promocion(byte b10) {
        this.f15259b = (byte) 0;
        this.f15258a = b10;
    }

    public void setgxTv_SdtTimbresPromocion_Item_Timbres(short s10) {
        this.f15259b = (byte) 0;
        this.f15260c = s10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "TimbresPromocion.Item";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Promocion", d0.trim(d0.str(this.f15258a, 2, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Timbres", d0.trim(d0.str(this.f15260c, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtTimbresPromocion_Item(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtTimbresPromocion_Item");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtTimbresPromocion_Item(u0 u0Var) {
        super(u0Var, "SdtTimbresPromocion_Item");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Promocion", Byte.valueOf(this.f15258a), false, false);
        AddObjectProperty("Timbres", Short.valueOf(this.f15260c), false, false);
    }
}
