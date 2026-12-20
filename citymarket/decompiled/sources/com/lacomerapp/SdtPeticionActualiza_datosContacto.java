package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtPeticionActualiza_datosContacto extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f9970k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f9971a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f9972b;

    /* renamed from: c, reason: collision with root package name */
    protected short f9973c;

    /* renamed from: d, reason: collision with root package name */
    protected short f9974d;

    /* renamed from: e, reason: collision with root package name */
    protected String f9975e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f9976f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f9977g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f9978h;

    /* renamed from: i, reason: collision with root package name */
    protected String f9979i;

    /* renamed from: j, reason: collision with root package name */
    protected String f9980j;

    public SdtPeticionActualiza_datosContacto() {
        this(new u0(SdtPeticionActualiza_datosContacto.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f9970k.get(str);
    }

    public String getgxTv_SdtPeticionActualiza_datosContacto_Celular() {
        return this.f9980j;
    }

    public String getgxTv_SdtPeticionActualiza_datosContacto_Correo() {
        return this.f9979i;
    }

    public byte getgxTv_SdtPeticionActualiza_datosContacto_Datoactualizar() {
        return this.f9972b;
    }

    public boolean getgxTv_SdtPeticionActualiza_datosContacto_Ofertas() {
        return this.f9976f;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f9978h = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f9979i = "";
        this.f9971a = (byte) 1;
        this.f9980j = "";
        this.f9975e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f9978h = false;
        this.f9975e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f9974d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f9975e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f9973c = (short) 0;
                this.f9977g = false;
                if (d0.strcmp2(jVar.h0(), "correo")) {
                    this.f9979i = jVar.m0();
                    this.f9977g = true;
                    if (t02 > 0) {
                        this.f9973c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "celular")) {
                    this.f9980j = jVar.m0();
                    this.f9977g = true;
                    if (t02 > 0) {
                        this.f9973c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ofertas")) {
                    this.f9976f = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9977g = true;
                    if (t02 > 0) {
                        this.f9973c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "datoActualizar")) {
                    this.f9972b = (byte) getnumericvalue(jVar.m0());
                    this.f9977g = true;
                    if (t02 > 0) {
                        this.f9973c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f9977g) {
                    this.f9973c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f9974d = (short) (this.f9974d + 1);
                if (this.f9973c == 0 || this.f9978h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f9975e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f9974d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtPeticionActualiza_datosContacto_Celular(String str) {
        this.f9971a = (byte) 0;
        this.f9980j = str;
    }

    public void setgxTv_SdtPeticionActualiza_datosContacto_Correo(String str) {
        this.f9971a = (byte) 0;
        this.f9979i = str;
    }

    public void setgxTv_SdtPeticionActualiza_datosContacto_Datoactualizar(byte b10) {
        this.f9971a = (byte) 0;
        this.f9972b = b10;
    }

    public void setgxTv_SdtPeticionActualiza_datosContacto_Ofertas(boolean z10) {
        this.f9971a = (byte) 0;
        this.f9976f = z10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtPeticionActualiza_datosContacto(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtPeticionActualiza_datosContacto");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "PeticionActualiza.datosContacto";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("correo", this.f9979i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("celular", this.f9980j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ofertas", d0.booltostr(this.f9976f));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("datoActualizar", d0.trim(d0.str(this.f9972b, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtPeticionActualiza_datosContacto(u0 u0Var) {
        super(u0Var, "SdtPeticionActualiza_datosContacto");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("correo", this.f9979i, false, false);
        AddObjectProperty("celular", this.f9980j, false, false);
        AddObjectProperty("ofertas", Boolean.valueOf(this.f9976f), false, false);
        AddObjectProperty("datoActualizar", Byte.valueOf(this.f9972b), false, false);
    }
}
