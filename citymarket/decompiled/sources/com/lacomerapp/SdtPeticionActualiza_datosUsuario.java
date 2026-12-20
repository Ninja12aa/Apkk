package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtPeticionActualiza_datosUsuario extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f9981k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f9982a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f9983b;

    /* renamed from: c, reason: collision with root package name */
    protected short f9984c;

    /* renamed from: d, reason: collision with root package name */
    protected short f9985d;

    /* renamed from: e, reason: collision with root package name */
    protected String f9986e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f9987f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f9988g;

    /* renamed from: h, reason: collision with root package name */
    protected String f9989h;

    /* renamed from: i, reason: collision with root package name */
    protected String f9990i;

    /* renamed from: j, reason: collision with root package name */
    protected String f9991j;

    public SdtPeticionActualiza_datosUsuario() {
        this(new u0(SdtPeticionActualiza_datosUsuario.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f9981k.get(str);
    }

    public String getgxTv_SdtPeticionActualiza_datosUsuario_Apmaterno() {
        return this.f9991j;
    }

    public String getgxTv_SdtPeticionActualiza_datosUsuario_Appaterno() {
        return this.f9990i;
    }

    public String getgxTv_SdtPeticionActualiza_datosUsuario_Nombre() {
        return this.f9989h;
    }

    public byte getgxTv_SdtPeticionActualiza_datosUsuario_Sexo() {
        return this.f9983b;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f9988g = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f9989h = "";
        this.f9982a = (byte) 1;
        this.f9990i = "";
        this.f9991j = "";
        this.f9986e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f9988g = false;
        this.f9986e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f9985d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f9986e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f9984c = (short) 0;
                this.f9987f = false;
                if (d0.strcmp2(jVar.h0(), "nombre")) {
                    this.f9989h = jVar.m0();
                    this.f9987f = true;
                    if (t02 > 0) {
                        this.f9984c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "apPaterno")) {
                    this.f9990i = jVar.m0();
                    this.f9987f = true;
                    if (t02 > 0) {
                        this.f9984c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "apMaterno")) {
                    this.f9991j = jVar.m0();
                    this.f9987f = true;
                    if (t02 > 0) {
                        this.f9984c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "sexo")) {
                    this.f9983b = (byte) getnumericvalue(jVar.m0());
                    this.f9987f = true;
                    if (t02 > 0) {
                        this.f9984c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f9987f) {
                    this.f9984c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f9985d = (short) (this.f9985d + 1);
                if (this.f9984c == 0 || this.f9988g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f9986e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f9985d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtPeticionActualiza_datosUsuario_Apmaterno(String str) {
        this.f9982a = (byte) 0;
        this.f9991j = str;
    }

    public void setgxTv_SdtPeticionActualiza_datosUsuario_Appaterno(String str) {
        this.f9982a = (byte) 0;
        this.f9990i = str;
    }

    public void setgxTv_SdtPeticionActualiza_datosUsuario_Nombre(String str) {
        this.f9982a = (byte) 0;
        this.f9989h = str;
    }

    public void setgxTv_SdtPeticionActualiza_datosUsuario_Sexo(byte b10) {
        this.f9982a = (byte) 0;
        this.f9983b = b10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtPeticionActualiza_datosUsuario(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtPeticionActualiza_datosUsuario");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "PeticionActualiza.datosUsuario";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("nombre", this.f9989h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("apPaterno", this.f9990i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("apMaterno", this.f9991j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("sexo", d0.trim(d0.str(this.f9983b, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtPeticionActualiza_datosUsuario(u0 u0Var) {
        super(u0Var, "SdtPeticionActualiza_datosUsuario");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("nombre", this.f9989h, false, false);
        AddObjectProperty("apPaterno", this.f9990i, false, false);
        AddObjectProperty("apMaterno", this.f9991j, false, false);
        AddObjectProperty("sexo", Byte.valueOf(this.f9983b), false, false);
    }
}
