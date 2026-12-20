package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtPeticionCodigoVerificacion extends com.genexus.xml.c {

    /* renamed from: n, reason: collision with root package name */
    private static HashMap f9992n = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f9993a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f9994b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f9995c;

    /* renamed from: d, reason: collision with root package name */
    protected short f9996d;

    /* renamed from: e, reason: collision with root package name */
    protected short f9997e;

    /* renamed from: f, reason: collision with root package name */
    protected long f9998f;

    /* renamed from: g, reason: collision with root package name */
    protected long f9999g;

    /* renamed from: h, reason: collision with root package name */
    protected String f10000h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f10001i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f10002j;

    /* renamed from: k, reason: collision with root package name */
    protected String f10003k;

    /* renamed from: l, reason: collision with root package name */
    protected String f10004l;

    /* renamed from: m, reason: collision with root package name */
    protected String f10005m;

    public SdtPeticionCodigoVerificacion() {
        this(new u0(SdtPeticionCodigoVerificacion.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f9992n.get(str);
    }

    public long getgxTv_SdtPeticionCodigoVerificacion_Celular() {
        return this.f9999g;
    }

    public String getgxTv_SdtPeticionCodigoVerificacion_Correo() {
        return this.f10005m;
    }

    public String getgxTv_SdtPeticionCodigoVerificacion_Fecha() {
        return this.f10004l;
    }

    public long getgxTv_SdtPeticionCodigoVerificacion_Idcliente() {
        return this.f9998f;
    }

    public String getgxTv_SdtPeticionCodigoVerificacion_Nomonedero() {
        return this.f10003k;
    }

    public byte getgxTv_SdtPeticionCodigoVerificacion_Origen() {
        return this.f9995c;
    }

    public byte getgxTv_SdtPeticionCodigoVerificacion_Tipocodigo() {
        return this.f9994b;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f10002j = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f9993a = (byte) 1;
        this.f10003k = "";
        this.f10004l = "";
        this.f10005m = "";
        this.f10000h = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10002j = false;
        this.f10000h = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f9997e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10000h) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f9996d = (short) 0;
                this.f10001i = false;
                if (d0.strcmp2(jVar.h0(), "idCliente")) {
                    this.f9998f = getnumericvalue(jVar.m0());
                    this.f10001i = true;
                    if (t02 > 0) {
                        this.f9996d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "noMonedero")) {
                    this.f10003k = jVar.m0();
                    this.f10001i = true;
                    if (t02 > 0) {
                        this.f9996d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipoCodigo")) {
                    this.f9994b = (byte) getnumericvalue(jVar.m0());
                    this.f10001i = true;
                    if (t02 > 0) {
                        this.f9996d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "fecha")) {
                    this.f10004l = jVar.m0();
                    this.f10001i = true;
                    if (t02 > 0) {
                        this.f9996d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "origen")) {
                    this.f9995c = (byte) getnumericvalue(jVar.m0());
                    this.f10001i = true;
                    if (t02 > 0) {
                        this.f9996d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "correo")) {
                    this.f10005m = jVar.m0();
                    this.f10001i = true;
                    if (t02 > 0) {
                        this.f9996d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "celular")) {
                    this.f9999g = getnumericvalue(jVar.m0());
                    this.f10001i = true;
                    if (t02 > 0) {
                        this.f9996d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10001i) {
                    this.f9996d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f9997e = (short) (this.f9997e + 1);
                if (this.f9996d == 0 || this.f10002j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10000h);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f9997e * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtPeticionCodigoVerificacion_Celular(long j10) {
        this.f9993a = (byte) 0;
        this.f9999g = j10;
    }

    public void setgxTv_SdtPeticionCodigoVerificacion_Correo(String str) {
        this.f9993a = (byte) 0;
        this.f10005m = str;
    }

    public void setgxTv_SdtPeticionCodigoVerificacion_Fecha(String str) {
        this.f9993a = (byte) 0;
        this.f10004l = str;
    }

    public void setgxTv_SdtPeticionCodigoVerificacion_Idcliente(long j10) {
        this.f9993a = (byte) 0;
        this.f9998f = j10;
    }

    public void setgxTv_SdtPeticionCodigoVerificacion_Nomonedero(String str) {
        this.f9993a = (byte) 0;
        this.f10003k = str;
    }

    public void setgxTv_SdtPeticionCodigoVerificacion_Origen(byte b10) {
        this.f9993a = (byte) 0;
        this.f9995c = b10;
    }

    public void setgxTv_SdtPeticionCodigoVerificacion_Tipocodigo(byte b10) {
        this.f9993a = (byte) 0;
        this.f9994b = b10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "PeticionCodigoVerificacion";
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
        kVar.s("idCliente", d0.trim(d0.str(this.f9998f, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("noMonedero", this.f10003k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipoCodigo", d0.trim(d0.str(this.f9994b, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("fecha", this.f10004l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("origen", d0.trim(d0.str(this.f9995c, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("correo", this.f10005m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("celular", d0.trim(d0.str(this.f9999g, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtPeticionCodigoVerificacion(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtPeticionCodigoVerificacion");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtPeticionCodigoVerificacion(u0 u0Var) {
        super(u0Var, "SdtPeticionCodigoVerificacion");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("idCliente", Long.valueOf(this.f9998f), false, false);
        AddObjectProperty("noMonedero", this.f10003k, false, false);
        AddObjectProperty("tipoCodigo", Byte.valueOf(this.f9994b), false, false);
        AddObjectProperty("fecha", this.f10004l, false, false);
        AddObjectProperty("origen", Byte.valueOf(this.f9995c), false, false);
        AddObjectProperty("correo", this.f10005m, false, false);
        AddObjectProperty("celular", Long.valueOf(this.f9999g), false, false);
    }
}
