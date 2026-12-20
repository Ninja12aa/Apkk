package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtPeticionActualiza extends com.genexus.xml.c {

    /* renamed from: o, reason: collision with root package name */
    private static HashMap f9944o = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f9945a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f9946b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f9947c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f9948d;

    /* renamed from: e, reason: collision with root package name */
    protected byte f9949e;

    /* renamed from: f, reason: collision with root package name */
    protected short f9950f;

    /* renamed from: g, reason: collision with root package name */
    protected short f9951g;

    /* renamed from: h, reason: collision with root package name */
    protected long f9952h;

    /* renamed from: i, reason: collision with root package name */
    protected String f9953i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f9954j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f9955k;

    /* renamed from: l, reason: collision with root package name */
    protected SdtPeticionActualiza_datosUsuario f9956l;

    /* renamed from: m, reason: collision with root package name */
    protected SdtPeticionActualiza_datosContacto f9957m;

    /* renamed from: n, reason: collision with root package name */
    protected SdtPeticionActualiza_beneficios f9958n;

    public SdtPeticionActualiza() {
        this(new u0(SdtPeticionActualiza.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f9944o.get(str);
    }

    public SdtPeticionActualiza_beneficios getgxTv_SdtPeticionActualiza_Beneficios() {
        if (this.f9958n == null) {
            this.f9958n = new SdtPeticionActualiza_beneficios(this.remoteHandle, this.context);
        }
        this.f9949e = (byte) 0;
        this.f9945a = (byte) 0;
        return this.f9958n;
    }

    public boolean getgxTv_SdtPeticionActualiza_Beneficios_IsNull() {
        return this.f9958n == null;
    }

    public byte getgxTv_SdtPeticionActualiza_Beneficios_N() {
        return this.f9949e;
    }

    public SdtPeticionActualiza_datosContacto getgxTv_SdtPeticionActualiza_Datoscontacto() {
        if (this.f9957m == null) {
            this.f9957m = new SdtPeticionActualiza_datosContacto(this.remoteHandle, this.context);
        }
        this.f9948d = (byte) 0;
        this.f9945a = (byte) 0;
        return this.f9957m;
    }

    public boolean getgxTv_SdtPeticionActualiza_Datoscontacto_IsNull() {
        return this.f9957m == null;
    }

    public byte getgxTv_SdtPeticionActualiza_Datoscontacto_N() {
        return this.f9948d;
    }

    public SdtPeticionActualiza_datosUsuario getgxTv_SdtPeticionActualiza_Datosusuario() {
        if (this.f9956l == null) {
            this.f9956l = new SdtPeticionActualiza_datosUsuario(this.remoteHandle, this.context);
        }
        this.f9947c = (byte) 0;
        this.f9945a = (byte) 0;
        return this.f9956l;
    }

    public boolean getgxTv_SdtPeticionActualiza_Datosusuario_IsNull() {
        return this.f9956l == null;
    }

    public byte getgxTv_SdtPeticionActualiza_Datosusuario_N() {
        return this.f9947c;
    }

    public long getgxTv_SdtPeticionActualiza_Idcliente() {
        return this.f9952h;
    }

    public byte getgxTv_SdtPeticionActualiza_Secactualizar() {
        return this.f9946b;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f9955k = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f9945a = (byte) 1;
        this.f9947c = (byte) 1;
        this.f9948d = (byte) 1;
        this.f9949e = (byte) 1;
        this.f9953i = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f9955k = false;
        this.f9953i = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f9951g = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f9953i) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f9950f = (short) 0;
                this.f9954j = false;
                if (d0.strcmp2(jVar.h0(), "idCliente")) {
                    this.f9952h = getnumericvalue(jVar.m0());
                    this.f9954j = true;
                    if (t02 > 0) {
                        this.f9950f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "secActualizar")) {
                    this.f9946b = (byte) getnumericvalue(jVar.m0());
                    this.f9954j = true;
                    if (t02 > 0) {
                        this.f9950f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "datosUsuario")) {
                    if (this.f9956l == null) {
                        this.f9956l = new SdtPeticionActualiza_datosUsuario(this.remoteHandle, this.context);
                    }
                    short readxml = this.f9956l.readxml(jVar, "datosUsuario");
                    this.f9954j = true;
                    if (readxml > 0) {
                        this.f9950f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "datosContacto")) {
                    if (this.f9957m == null) {
                        this.f9957m = new SdtPeticionActualiza_datosContacto(this.remoteHandle, this.context);
                    }
                    short readxml2 = this.f9957m.readxml(jVar, "datosContacto");
                    this.f9954j = true;
                    if (readxml2 > 0) {
                        this.f9950f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "beneficios")) {
                    if (this.f9958n == null) {
                        this.f9958n = new SdtPeticionActualiza_beneficios(this.remoteHandle, this.context);
                    }
                    short readxml3 = this.f9958n.readxml(jVar, "beneficios");
                    this.f9954j = true;
                    if (readxml3 > 0) {
                        this.f9950f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f9954j) {
                    this.f9950f = (short) 1;
                    t02 = jVar.t0();
                }
                this.f9951g = (short) (this.f9951g + 1);
                if (this.f9950f == 0 || this.f9955k) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f9953i);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f9951g * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtPeticionActualiza_Beneficios(SdtPeticionActualiza_beneficios sdtPeticionActualiza_beneficios) {
        this.f9949e = (byte) 0;
        this.f9945a = (byte) 0;
        this.f9958n = sdtPeticionActualiza_beneficios;
    }

    public void setgxTv_SdtPeticionActualiza_Beneficios_SetNull() {
        this.f9949e = (byte) 1;
        this.f9958n = null;
    }

    public void setgxTv_SdtPeticionActualiza_Datoscontacto(SdtPeticionActualiza_datosContacto sdtPeticionActualiza_datosContacto) {
        this.f9948d = (byte) 0;
        this.f9945a = (byte) 0;
        this.f9957m = sdtPeticionActualiza_datosContacto;
    }

    public void setgxTv_SdtPeticionActualiza_Datoscontacto_SetNull() {
        this.f9948d = (byte) 1;
        this.f9957m = null;
    }

    public void setgxTv_SdtPeticionActualiza_Datosusuario(SdtPeticionActualiza_datosUsuario sdtPeticionActualiza_datosUsuario) {
        this.f9947c = (byte) 0;
        this.f9945a = (byte) 0;
        this.f9956l = sdtPeticionActualiza_datosUsuario;
    }

    public void setgxTv_SdtPeticionActualiza_Datosusuario_SetNull() {
        this.f9947c = (byte) 1;
        this.f9956l = null;
    }

    public void setgxTv_SdtPeticionActualiza_Idcliente(long j10) {
        this.f9945a = (byte) 0;
        this.f9952h = j10;
    }

    public void setgxTv_SdtPeticionActualiza_Secactualizar(byte b10) {
        this.f9945a = (byte) 0;
        this.f9946b = b10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "PeticionActualiza";
        }
        if (d0.strcmp("", str2) == 0) {
            str2 = "LaComerApp_PerfHorario";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("idCliente", d0.trim(d0.str(this.f9952h, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("secActualizar", d0.trim(d0.str(this.f9946b, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f9956l != null) {
            this.f9956l.writexml(kVar, "datosUsuario", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        if (this.f9957m != null) {
            this.f9957m.writexml(kVar, "datosContacto", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        if (this.f9958n != null) {
            this.f9958n.writexml(kVar, "beneficios", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtPeticionActualiza(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtPeticionActualiza");
        this.f9956l = null;
        this.f9957m = null;
        this.f9958n = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtPeticionActualiza(u0 u0Var) {
        super(u0Var, "SdtPeticionActualiza");
        this.f9956l = null;
        this.f9957m = null;
        this.f9958n = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("idCliente", Long.valueOf(this.f9952h), false, false);
        AddObjectProperty("secActualizar", Byte.valueOf(this.f9946b), false, false);
        SdtPeticionActualiza_datosUsuario sdtPeticionActualiza_datosUsuario = this.f9956l;
        if (sdtPeticionActualiza_datosUsuario != null) {
            AddObjectProperty("datosUsuario", sdtPeticionActualiza_datosUsuario, false, false);
        } else {
            AddObjectProperty("datosUsuario", null, false, false);
        }
        SdtPeticionActualiza_datosContacto sdtPeticionActualiza_datosContacto = this.f9957m;
        if (sdtPeticionActualiza_datosContacto != null) {
            AddObjectProperty("datosContacto", sdtPeticionActualiza_datosContacto, false, false);
        } else {
            AddObjectProperty("datosContacto", null, false, false);
        }
        SdtPeticionActualiza_beneficios sdtPeticionActualiza_beneficios = this.f9958n;
        if (sdtPeticionActualiza_beneficios != null) {
            AddObjectProperty("beneficios", sdtPeticionActualiza_beneficios, false, false);
        } else {
            AddObjectProperty("beneficios", null, false, false);
        }
    }
}
