package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtCuentaConfiguracion_OTP extends com.genexus.xml.c {

    /* renamed from: l, reason: collision with root package name */
    private static HashMap f9549l = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f9550a;

    /* renamed from: b, reason: collision with root package name */
    protected short f9551b;

    /* renamed from: c, reason: collision with root package name */
    protected short f9552c;

    /* renamed from: d, reason: collision with root package name */
    protected String f9553d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f9554e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f9555f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f9556g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f9557h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f9558i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f9559j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f9560k;

    public SdtCuentaConfiguracion_OTP() {
        this(new u0(SdtCuentaConfiguracion_OTP.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f9549l.get(str);
    }

    public boolean getgxTv_SdtCuentaConfiguracion_OTP_Celular() {
        return this.f9556g;
    }

    public boolean getgxTv_SdtCuentaConfiguracion_OTP_Correo() {
        return this.f9555f;
    }

    public boolean getgxTv_SdtCuentaConfiguracion_OTP_Inapam() {
        return this.f9558i;
    }

    public boolean getgxTv_SdtCuentaConfiguracion_OTP_Monedero() {
        return this.f9557h;
    }

    public boolean getgxTv_SdtCuentaConfiguracion_OTP_Nombre() {
        return this.f9554e;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f9550a = (byte) 1;
        this.f9553d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f9560k = false;
        this.f9553d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f9552c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f9553d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f9551b = (short) 0;
                this.f9559j = false;
                if (d0.strcmp2(jVar.h0(), "Nombre")) {
                    this.f9554e = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9559j = true;
                    if (t02 > 0) {
                        this.f9551b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Correo")) {
                    this.f9555f = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9559j = true;
                    if (t02 > 0) {
                        this.f9551b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Celular")) {
                    this.f9556g = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9559j = true;
                    if (t02 > 0) {
                        this.f9551b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Monedero")) {
                    this.f9557h = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9559j = true;
                    if (t02 > 0) {
                        this.f9551b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "INAPAM")) {
                    this.f9558i = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9559j = true;
                    if (t02 > 0) {
                        this.f9551b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f9559j) {
                    this.f9551b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f9552c = (short) (this.f9552c + 1);
                if (this.f9551b == 0 || this.f9560k) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f9553d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f9552c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtCuentaConfiguracion_OTP_Celular(boolean z10) {
        this.f9550a = (byte) 0;
        this.f9556g = z10;
    }

    public void setgxTv_SdtCuentaConfiguracion_OTP_Correo(boolean z10) {
        this.f9550a = (byte) 0;
        this.f9555f = z10;
    }

    public void setgxTv_SdtCuentaConfiguracion_OTP_Inapam(boolean z10) {
        this.f9550a = (byte) 0;
        this.f9558i = z10;
    }

    public void setgxTv_SdtCuentaConfiguracion_OTP_Monedero(boolean z10) {
        this.f9550a = (byte) 0;
        this.f9557h = z10;
    }

    public void setgxTv_SdtCuentaConfiguracion_OTP_Nombre(boolean z10) {
        this.f9550a = (byte) 0;
        this.f9554e = z10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtCuentaConfiguracion_OTP(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtCuentaConfiguracion_OTP");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "CuentaConfiguracion.OTP";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Nombre", d0.booltostr(this.f9554e));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Correo", d0.booltostr(this.f9555f));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Celular", d0.booltostr(this.f9556g));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Monedero", d0.booltostr(this.f9557h));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("INAPAM", d0.booltostr(this.f9558i));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtCuentaConfiguracion_OTP(u0 u0Var) {
        super(u0Var, "SdtCuentaConfiguracion_OTP");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Nombre", Boolean.valueOf(this.f9554e), false, false);
        AddObjectProperty("Correo", Boolean.valueOf(this.f9555f), false, false);
        AddObjectProperty("Celular", Boolean.valueOf(this.f9556g), false, false);
        AddObjectProperty("Monedero", Boolean.valueOf(this.f9557h), false, false);
        AddObjectProperty("INAPAM", Boolean.valueOf(this.f9558i), false, false);
    }
}
