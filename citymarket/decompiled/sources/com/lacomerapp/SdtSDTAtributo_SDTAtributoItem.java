package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTAtributo_SDTAtributoItem extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f12325i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12326a;

    /* renamed from: b, reason: collision with root package name */
    protected short f12327b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12328c;

    /* renamed from: d, reason: collision with root package name */
    protected String f12329d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f12330e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f12331f;

    /* renamed from: g, reason: collision with root package name */
    protected String f12332g;

    /* renamed from: h, reason: collision with root package name */
    protected String f12333h;

    public SdtSDTAtributo_SDTAtributoItem() {
        this(new u0(SdtSDTAtributo_SDTAtributoItem.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtSDTAtributo_SDTAtributoItem_Etiqueta(dVar.k("etiqueta"));
        setgxTv_SdtSDTAtributo_SDTAtributoItem_Valor(dVar.k("valor"));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12325i.get(str);
    }

    public String getgxTv_SdtSDTAtributo_SDTAtributoItem_Etiqueta() {
        return this.f12332g;
    }

    public String getgxTv_SdtSDTAtributo_SDTAtributoItem_Valor() {
        return this.f12333h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12332g = "";
        this.f12326a = (byte) 1;
        this.f12333h = "";
        this.f12329d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12331f = false;
        this.f12329d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12328c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12329d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12327b = (short) 0;
                this.f12330e = false;
                if (d0.strcmp2(jVar.h0(), "etiqueta")) {
                    this.f12332g = jVar.m0();
                    this.f12330e = true;
                    if (t02 > 0) {
                        this.f12327b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "valor")) {
                    this.f12333h = jVar.m0();
                    this.f12330e = true;
                    if (t02 > 0) {
                        this.f12327b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12330e) {
                    this.f12327b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12328c = (short) (this.f12328c + 1);
                if (this.f12327b == 0 || this.f12331f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12329d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12328c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("etiqueta", d0.trim(this.f12332g));
        dVar.b("valor", d0.trim(this.f12333h));
    }

    public void setgxTv_SdtSDTAtributo_SDTAtributoItem_Etiqueta(String str) {
        this.f12326a = (byte) 0;
        this.f12332g = str;
    }

    public void setgxTv_SdtSDTAtributo_SDTAtributoItem_Valor(String str) {
        this.f12326a = (byte) 0;
        this.f12333h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTAtributo.SDTAtributoItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("etiqueta", this.f12332g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("valor", this.f12333h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTAtributo_SDTAtributoItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTAtributo_SDTAtributoItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTAtributo_SDTAtributoItem(u0 u0Var) {
        super(u0Var, "SdtSDTAtributo_SDTAtributoItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("etiqueta", this.f12332g, false, false);
        AddObjectProperty("valor", this.f12333h, false, false);
    }
}
