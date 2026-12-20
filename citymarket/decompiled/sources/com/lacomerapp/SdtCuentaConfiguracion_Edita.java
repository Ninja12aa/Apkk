package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtCuentaConfiguracion_Edita extends com.genexus.xml.c {

    /* renamed from: l, reason: collision with root package name */
    private static HashMap f9537l = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f9538a;

    /* renamed from: b, reason: collision with root package name */
    protected short f9539b;

    /* renamed from: c, reason: collision with root package name */
    protected short f9540c;

    /* renamed from: d, reason: collision with root package name */
    protected String f9541d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f9542e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f9543f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f9544g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f9545h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f9546i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f9547j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f9548k;

    public SdtCuentaConfiguracion_Edita() {
        this(new u0(SdtCuentaConfiguracion_Edita.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f9537l.get(str);
    }

    public boolean getgxTv_SdtCuentaConfiguracion_Edita_Celular() {
        return this.f9544g;
    }

    public boolean getgxTv_SdtCuentaConfiguracion_Edita_Correo() {
        return this.f9543f;
    }

    public boolean getgxTv_SdtCuentaConfiguracion_Edita_Inapam() {
        return this.f9546i;
    }

    public boolean getgxTv_SdtCuentaConfiguracion_Edita_Monedero() {
        return this.f9545h;
    }

    public boolean getgxTv_SdtCuentaConfiguracion_Edita_Nombre() {
        return this.f9542e;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f9538a = (byte) 1;
        this.f9541d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f9548k = false;
        this.f9541d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f9540c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f9541d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f9539b = (short) 0;
                this.f9547j = false;
                if (d0.strcmp2(jVar.h0(), "Nombre")) {
                    this.f9542e = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9547j = true;
                    if (t02 > 0) {
                        this.f9539b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Correo")) {
                    this.f9543f = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9547j = true;
                    if (t02 > 0) {
                        this.f9539b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Celular")) {
                    this.f9544g = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9547j = true;
                    if (t02 > 0) {
                        this.f9539b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Monedero")) {
                    this.f9545h = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9547j = true;
                    if (t02 > 0) {
                        this.f9539b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "INAPAM")) {
                    this.f9546i = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9547j = true;
                    if (t02 > 0) {
                        this.f9539b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f9547j) {
                    this.f9539b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f9540c = (short) (this.f9540c + 1);
                if (this.f9539b == 0 || this.f9548k) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f9541d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f9540c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtCuentaConfiguracion_Edita_Celular(boolean z10) {
        this.f9538a = (byte) 0;
        this.f9544g = z10;
    }

    public void setgxTv_SdtCuentaConfiguracion_Edita_Correo(boolean z10) {
        this.f9538a = (byte) 0;
        this.f9543f = z10;
    }

    public void setgxTv_SdtCuentaConfiguracion_Edita_Inapam(boolean z10) {
        this.f9538a = (byte) 0;
        this.f9546i = z10;
    }

    public void setgxTv_SdtCuentaConfiguracion_Edita_Monedero(boolean z10) {
        this.f9538a = (byte) 0;
        this.f9545h = z10;
    }

    public void setgxTv_SdtCuentaConfiguracion_Edita_Nombre(boolean z10) {
        this.f9538a = (byte) 0;
        this.f9542e = z10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtCuentaConfiguracion_Edita(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtCuentaConfiguracion_Edita");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "CuentaConfiguracion.Edita";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Nombre", d0.booltostr(this.f9542e));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Correo", d0.booltostr(this.f9543f));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Celular", d0.booltostr(this.f9544g));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Monedero", d0.booltostr(this.f9545h));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("INAPAM", d0.booltostr(this.f9546i));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtCuentaConfiguracion_Edita(u0 u0Var) {
        super(u0Var, "SdtCuentaConfiguracion_Edita");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Nombre", Boolean.valueOf(this.f9542e), false, false);
        AddObjectProperty("Correo", Boolean.valueOf(this.f9543f), false, false);
        AddObjectProperty("Celular", Boolean.valueOf(this.f9544g), false, false);
        AddObjectProperty("Monedero", Boolean.valueOf(this.f9545h), false, false);
        AddObjectProperty("INAPAM", Boolean.valueOf(this.f9546i), false, false);
    }
}
