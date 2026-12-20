package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtCuentaConfiguracion extends com.genexus.xml.c {

    /* renamed from: m, reason: collision with root package name */
    private static HashMap f9512m = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f9513a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f9514b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f9515c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f9516d;

    /* renamed from: e, reason: collision with root package name */
    protected short f9517e;

    /* renamed from: f, reason: collision with root package name */
    protected short f9518f;

    /* renamed from: g, reason: collision with root package name */
    protected String f9519g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f9520h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f9521i;

    /* renamed from: j, reason: collision with root package name */
    protected SdtCuentaConfiguracion_OTP f9522j;

    /* renamed from: k, reason: collision with root package name */
    protected SdtCuentaConfiguracion_Edita f9523k;

    /* renamed from: l, reason: collision with root package name */
    protected SdtCuentaConfiguracion_BIO f9524l;

    public SdtCuentaConfiguracion() {
        this(new u0(SdtCuentaConfiguracion.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f9512m.get(str);
    }

    public SdtCuentaConfiguracion_BIO getgxTv_SdtCuentaConfiguracion_Bio() {
        if (this.f9524l == null) {
            this.f9524l = new SdtCuentaConfiguracion_BIO(this.remoteHandle, this.context);
        }
        this.f9516d = (byte) 0;
        this.f9514b = (byte) 0;
        return this.f9524l;
    }

    public boolean getgxTv_SdtCuentaConfiguracion_Bio_IsNull() {
        return this.f9524l == null;
    }

    public byte getgxTv_SdtCuentaConfiguracion_Bio_N() {
        return this.f9516d;
    }

    public SdtCuentaConfiguracion_Edita getgxTv_SdtCuentaConfiguracion_Edita() {
        if (this.f9523k == null) {
            this.f9523k = new SdtCuentaConfiguracion_Edita(this.remoteHandle, this.context);
        }
        this.f9515c = (byte) 0;
        this.f9514b = (byte) 0;
        return this.f9523k;
    }

    public boolean getgxTv_SdtCuentaConfiguracion_Edita_IsNull() {
        return this.f9523k == null;
    }

    public byte getgxTv_SdtCuentaConfiguracion_Edita_N() {
        return this.f9515c;
    }

    public SdtCuentaConfiguracion_OTP getgxTv_SdtCuentaConfiguracion_Otp() {
        if (this.f9522j == null) {
            this.f9522j = new SdtCuentaConfiguracion_OTP(this.remoteHandle, this.context);
        }
        this.f9513a = (byte) 0;
        this.f9514b = (byte) 0;
        return this.f9522j;
    }

    public boolean getgxTv_SdtCuentaConfiguracion_Otp_IsNull() {
        return this.f9522j == null;
    }

    public byte getgxTv_SdtCuentaConfiguracion_Otp_N() {
        return this.f9513a;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f9513a = (byte) 1;
        this.f9514b = (byte) 1;
        this.f9515c = (byte) 1;
        this.f9516d = (byte) 1;
        this.f9519g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f9521i = false;
        this.f9519g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f9518f = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f9519g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f9517e = (short) 0;
                this.f9520h = false;
                if (d0.strcmp2(jVar.h0(), "OTP")) {
                    if (this.f9522j == null) {
                        this.f9522j = new SdtCuentaConfiguracion_OTP(this.remoteHandle, this.context);
                    }
                    short readxml = this.f9522j.readxml(jVar, "OTP");
                    this.f9520h = true;
                    if (readxml > 0) {
                        this.f9517e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Edita")) {
                    if (this.f9523k == null) {
                        this.f9523k = new SdtCuentaConfiguracion_Edita(this.remoteHandle, this.context);
                    }
                    short readxml2 = this.f9523k.readxml(jVar, "Edita");
                    this.f9520h = true;
                    if (readxml2 > 0) {
                        this.f9517e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "BIO")) {
                    if (this.f9524l == null) {
                        this.f9524l = new SdtCuentaConfiguracion_BIO(this.remoteHandle, this.context);
                    }
                    short readxml3 = this.f9524l.readxml(jVar, "BIO");
                    this.f9520h = true;
                    if (readxml3 > 0) {
                        this.f9517e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f9520h) {
                    this.f9517e = (short) 1;
                    t02 = jVar.t0();
                }
                this.f9518f = (short) (this.f9518f + 1);
                if (this.f9517e == 0 || this.f9521i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f9519g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f9518f * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtCuentaConfiguracion_Bio(SdtCuentaConfiguracion_BIO sdtCuentaConfiguracion_BIO) {
        this.f9516d = (byte) 0;
        this.f9514b = (byte) 0;
        this.f9524l = sdtCuentaConfiguracion_BIO;
    }

    public void setgxTv_SdtCuentaConfiguracion_Bio_SetNull() {
        this.f9516d = (byte) 1;
        this.f9524l = null;
    }

    public void setgxTv_SdtCuentaConfiguracion_Edita(SdtCuentaConfiguracion_Edita sdtCuentaConfiguracion_Edita) {
        this.f9515c = (byte) 0;
        this.f9514b = (byte) 0;
        this.f9523k = sdtCuentaConfiguracion_Edita;
    }

    public void setgxTv_SdtCuentaConfiguracion_Edita_SetNull() {
        this.f9515c = (byte) 1;
        this.f9523k = null;
    }

    public void setgxTv_SdtCuentaConfiguracion_Otp(SdtCuentaConfiguracion_OTP sdtCuentaConfiguracion_OTP) {
        this.f9513a = (byte) 0;
        this.f9514b = (byte) 0;
        this.f9522j = sdtCuentaConfiguracion_OTP;
    }

    public void setgxTv_SdtCuentaConfiguracion_Otp_SetNull() {
        this.f9513a = (byte) 1;
        this.f9522j = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "CuentaConfiguracion";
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
        if (this.f9522j != null) {
            this.f9522j.writexml(kVar, "OTP", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        if (this.f9523k != null) {
            this.f9523k.writexml(kVar, "Edita", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        if (this.f9524l != null) {
            this.f9524l.writexml(kVar, "BIO", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtCuentaConfiguracion(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtCuentaConfiguracion");
        this.f9522j = null;
        this.f9523k = null;
        this.f9524l = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtCuentaConfiguracion(u0 u0Var) {
        super(u0Var, "SdtCuentaConfiguracion");
        this.f9522j = null;
        this.f9523k = null;
        this.f9524l = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        SdtCuentaConfiguracion_OTP sdtCuentaConfiguracion_OTP = this.f9522j;
        if (sdtCuentaConfiguracion_OTP != null) {
            AddObjectProperty("OTP", sdtCuentaConfiguracion_OTP, false, false);
        }
        SdtCuentaConfiguracion_Edita sdtCuentaConfiguracion_Edita = this.f9523k;
        if (sdtCuentaConfiguracion_Edita != null) {
            AddObjectProperty("Edita", sdtCuentaConfiguracion_Edita, false, false);
        }
        SdtCuentaConfiguracion_BIO sdtCuentaConfiguracion_BIO = this.f9524l;
        if (sdtCuentaConfiguracion_BIO != null) {
            AddObjectProperty("BIO", sdtCuentaConfiguracion_BIO, false, false);
        }
    }
}
