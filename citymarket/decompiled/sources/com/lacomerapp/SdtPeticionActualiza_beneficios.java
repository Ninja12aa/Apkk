package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtPeticionActualiza_beneficios extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f9959k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f9960a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f9961b;

    /* renamed from: c, reason: collision with root package name */
    protected short f9962c;

    /* renamed from: d, reason: collision with root package name */
    protected short f9963d;

    /* renamed from: e, reason: collision with root package name */
    protected String f9964e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f9965f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f9966g;

    /* renamed from: h, reason: collision with root package name */
    protected String f9967h;

    /* renamed from: i, reason: collision with root package name */
    protected String f9968i;

    /* renamed from: j, reason: collision with root package name */
    protected String f9969j;

    public SdtPeticionActualiza_beneficios() {
        this(new u0(SdtPeticionActualiza_beneficios.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f9959k.get(str);
    }

    public byte getgxTv_SdtPeticionActualiza_beneficios_Actulizatarjeta() {
        return this.f9961b;
    }

    public String getgxTv_SdtPeticionActualiza_beneficios_Bonificacion() {
        return this.f9969j;
    }

    public String getgxTv_SdtPeticionActualiza_beneficios_Inapam() {
        return this.f9968i;
    }

    public String getgxTv_SdtPeticionActualiza_beneficios_Monedero() {
        return this.f9967h;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f9966g = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f9967h = "";
        this.f9960a = (byte) 1;
        this.f9968i = "";
        this.f9969j = "";
        this.f9964e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f9966g = false;
        this.f9964e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f9963d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f9964e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f9962c = (short) 0;
                this.f9965f = false;
                if (d0.strcmp2(jVar.h0(), "monedero")) {
                    this.f9967h = jVar.m0();
                    this.f9965f = true;
                    if (t02 > 0) {
                        this.f9962c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "inapam")) {
                    this.f9968i = jVar.m0();
                    this.f9965f = true;
                    if (t02 > 0) {
                        this.f9962c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "bonificacion")) {
                    this.f9969j = jVar.m0();
                    this.f9965f = true;
                    if (t02 > 0) {
                        this.f9962c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "actulizaTarjeta")) {
                    this.f9961b = (byte) getnumericvalue(jVar.m0());
                    this.f9965f = true;
                    if (t02 > 0) {
                        this.f9962c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f9965f) {
                    this.f9962c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f9963d = (short) (this.f9963d + 1);
                if (this.f9962c == 0 || this.f9966g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f9964e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f9963d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtPeticionActualiza_beneficios_Actulizatarjeta(byte b10) {
        this.f9960a = (byte) 0;
        this.f9961b = b10;
    }

    public void setgxTv_SdtPeticionActualiza_beneficios_Bonificacion(String str) {
        this.f9960a = (byte) 0;
        this.f9969j = str;
    }

    public void setgxTv_SdtPeticionActualiza_beneficios_Inapam(String str) {
        this.f9960a = (byte) 0;
        this.f9968i = str;
    }

    public void setgxTv_SdtPeticionActualiza_beneficios_Monedero(String str) {
        this.f9960a = (byte) 0;
        this.f9967h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtPeticionActualiza_beneficios(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtPeticionActualiza_beneficios");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "PeticionActualiza.beneficios";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("monedero", this.f9967h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("inapam", this.f9968i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("bonificacion", this.f9969j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("actulizaTarjeta", d0.trim(d0.str(this.f9961b, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtPeticionActualiza_beneficios(u0 u0Var) {
        super(u0Var, "SdtPeticionActualiza_beneficios");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("monedero", this.f9967h, false, false);
        AddObjectProperty("inapam", this.f9968i, false, false);
        AddObjectProperty("bonificacion", this.f9969j, false, false);
        AddObjectProperty("actulizaTarjeta", Byte.valueOf(this.f9961b), false, false);
    }
}
