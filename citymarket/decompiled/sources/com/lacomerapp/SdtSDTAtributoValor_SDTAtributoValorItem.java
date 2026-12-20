package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTAtributoValor_SDTAtributoValorItem extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f12315j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12316a;

    /* renamed from: b, reason: collision with root package name */
    protected short f12317b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12318c;

    /* renamed from: d, reason: collision with root package name */
    protected short f12319d;

    /* renamed from: e, reason: collision with root package name */
    protected String f12320e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f12321f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f12322g;

    /* renamed from: h, reason: collision with root package name */
    protected String f12323h;

    /* renamed from: i, reason: collision with root package name */
    protected String f12324i;

    public SdtSDTAtributoValor_SDTAtributoValorItem() {
        this(new u0(SdtSDTAtributoValor_SDTAtributoValorItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12315j.get(str);
    }

    public String getgxTv_SdtSDTAtributoValor_SDTAtributoValorItem_Concepto() {
        return this.f12324i;
    }

    public String getgxTv_SdtSDTAtributoValor_SDTAtributoValorItem_Descripcionconcepto() {
        return this.f12323h;
    }

    public short getgxTv_SdtSDTAtributoValor_SDTAtributoValorItem_Orden() {
        return this.f12317b;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f12322g = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12324i = "";
        this.f12316a = (byte) 1;
        this.f12323h = "";
        this.f12320e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12322g = false;
        this.f12320e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12319d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12320e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12318c = (short) 0;
                this.f12321f = false;
                if (d0.strcmp2(jVar.h0(), "concepto")) {
                    this.f12324i = jVar.m0();
                    this.f12321f = true;
                    if (t02 > 0) {
                        this.f12318c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "descripcionConcepto")) {
                    this.f12323h = jVar.m0();
                    this.f12321f = true;
                    if (t02 > 0) {
                        this.f12318c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "orden")) {
                    this.f12317b = (short) getnumericvalue(jVar.m0());
                    this.f12321f = true;
                    if (t02 > 0) {
                        this.f12318c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12321f) {
                    this.f12318c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12319d = (short) (this.f12319d + 1);
                if (this.f12318c == 0 || this.f12322g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12320e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12319d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("concepto", d0.trim(this.f12324i));
        dVar.b("descripcionConcepto", d0.trim(this.f12323h));
        dVar.b("orden", d0.trim(d0.str(this.f12317b, 4, 0)));
    }

    public void setgxTv_SdtSDTAtributoValor_SDTAtributoValorItem_Concepto(String str) {
        this.f12316a = (byte) 0;
        this.f12324i = str;
    }

    public void setgxTv_SdtSDTAtributoValor_SDTAtributoValorItem_Descripcionconcepto(String str) {
        this.f12316a = (byte) 0;
        this.f12323h = str;
    }

    public void setgxTv_SdtSDTAtributoValor_SDTAtributoValorItem_Orden(short s10) {
        this.f12316a = (byte) 0;
        this.f12317b = s10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTAtributoValor.SDTAtributoValorItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("concepto", this.f12324i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("descripcionConcepto", this.f12323h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("orden", d0.trim(d0.str(this.f12317b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTAtributoValor_SDTAtributoValorItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTAtributoValor_SDTAtributoValorItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTAtributoValor_SDTAtributoValorItem(u0 u0Var) {
        super(u0Var, "SdtSDTAtributoValor_SDTAtributoValorItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("concepto", this.f12324i, false, false);
        AddObjectProperty("descripcionConcepto", this.f12323h, false, false);
        AddObjectProperty("orden", Short.valueOf(this.f12317b), false, false);
    }
}
