package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtAPIdistancematrix_rowsItem_elementsItem_distance extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f9000i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f9001a;

    /* renamed from: b, reason: collision with root package name */
    protected short f9002b;

    /* renamed from: c, reason: collision with root package name */
    protected short f9003c;

    /* renamed from: d, reason: collision with root package name */
    protected BigDecimal f9004d;

    /* renamed from: e, reason: collision with root package name */
    protected String f9005e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f9006f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f9007g;

    /* renamed from: h, reason: collision with root package name */
    protected String f9008h;

    public SdtAPIdistancematrix_rowsItem_elementsItem_distance() {
        this(new u0(SdtAPIdistancematrix_rowsItem_elementsItem_distance.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f9000i.get(str);
    }

    public String getgxTv_SdtAPIdistancematrix_rowsItem_elementsItem_distance_Text() {
        return this.f9008h;
    }

    public BigDecimal getgxTv_SdtAPIdistancematrix_rowsItem_elementsItem_distance_Value() {
        return this.f9004d;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f9008h = "";
        this.f9001a = (byte) 1;
        this.f9004d = h2.k.f28513a;
        this.f9005e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f9007g = false;
        this.f9005e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f9003c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f9005e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f9002b = (short) 0;
                this.f9006f = false;
                if (d0.strcmp2(jVar.h0(), "text")) {
                    this.f9008h = jVar.m0();
                    this.f9006f = true;
                    if (t02 > 0) {
                        this.f9002b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "value")) {
                    this.f9004d = h2.k.f(jVar.m0());
                    this.f9006f = true;
                    if (t02 > 0) {
                        this.f9002b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f9006f) {
                    this.f9002b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f9003c = (short) (this.f9003c + 1);
                if (this.f9002b == 0 || this.f9007g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f9005e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f9003c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtAPIdistancematrix_rowsItem_elementsItem_distance_Text(String str) {
        this.f9001a = (byte) 0;
        this.f9008h = str;
    }

    public void setgxTv_SdtAPIdistancematrix_rowsItem_elementsItem_distance_Value(BigDecimal bigDecimal) {
        this.f9001a = (byte) 0;
        this.f9004d = bigDecimal;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtAPIdistancematrix_rowsItem_elementsItem_distance(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtAPIdistancematrix_rowsItem_elementsItem_distance");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "APIdistancematrix.rowsItem.elementsItem.distance";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("text", this.f9008h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("value", d0.trim(d0.strNoRound(this.f9004d, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtAPIdistancematrix_rowsItem_elementsItem_distance(u0 u0Var) {
        super(u0Var, "SdtAPIdistancematrix_rowsItem_elementsItem_distance");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("text", this.f9008h, false, false);
        AddObjectProperty("value", this.f9004d, false, false);
    }
}
