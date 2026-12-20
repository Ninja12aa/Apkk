package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtEnrollMonedero extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f15957k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15958a;

    /* renamed from: b, reason: collision with root package name */
    protected short f15959b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15960c;

    /* renamed from: d, reason: collision with root package name */
    protected long f15961d;

    /* renamed from: e, reason: collision with root package name */
    protected String f15962e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f15963f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f15964g;

    /* renamed from: h, reason: collision with root package name */
    protected String f15965h;

    /* renamed from: i, reason: collision with root package name */
    protected String f15966i;

    /* renamed from: j, reason: collision with root package name */
    protected String f15967j;

    public SdtsdtEnrollMonedero() {
        this(new u0(SdtsdtEnrollMonedero.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15957k.get(str);
    }

    public long getgxTv_SdtsdtEnrollMonedero_Clienteid() {
        return this.f15961d;
    }

    public String getgxTv_SdtsdtEnrollMonedero_Cuentaemail() {
        return this.f15966i;
    }

    public String getgxTv_SdtsdtEnrollMonedero_Cuentamonedero() {
        return this.f15965h;
    }

    public String getgxTv_SdtsdtEnrollMonedero_Fechanacimiento() {
        return this.f15967j;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f15964g = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15958a = (byte) 1;
        this.f15965h = "";
        this.f15966i = "";
        this.f15967j = "";
        this.f15962e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15964g = false;
        this.f15962e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15960c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15962e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15959b = (short) 0;
                this.f15963f = false;
                if (d0.strcmp2(jVar.h0(), "ClienteID")) {
                    this.f15961d = getnumericvalue(jVar.m0());
                    this.f15963f = true;
                    if (t02 > 0) {
                        this.f15959b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CuentaMonedero")) {
                    this.f15965h = jVar.m0();
                    this.f15963f = true;
                    if (t02 > 0) {
                        this.f15959b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CuentaEmail")) {
                    this.f15966i = jVar.m0();
                    this.f15963f = true;
                    if (t02 > 0) {
                        this.f15959b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "FechaNacimiento")) {
                    this.f15967j = jVar.m0();
                    this.f15963f = true;
                    if (t02 > 0) {
                        this.f15959b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15963f) {
                    this.f15959b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15960c = (short) (this.f15960c + 1);
                if (this.f15959b == 0 || this.f15964g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15962e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15960c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtsdtEnrollMonedero_Clienteid(long j10) {
        this.f15958a = (byte) 0;
        this.f15961d = j10;
    }

    public void setgxTv_SdtsdtEnrollMonedero_Cuentaemail(String str) {
        this.f15958a = (byte) 0;
        this.f15966i = str;
    }

    public void setgxTv_SdtsdtEnrollMonedero_Cuentamonedero(String str) {
        this.f15958a = (byte) 0;
        this.f15965h = str;
    }

    public void setgxTv_SdtsdtEnrollMonedero_Fechanacimiento(String str) {
        this.f15958a = (byte) 0;
        this.f15967j = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtEnrollMonedero";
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
        kVar.s("ClienteID", d0.trim(d0.str(this.f15961d, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CuentaMonedero", this.f15965h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CuentaEmail", this.f15966i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("FechaNacimiento", this.f15967j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtEnrollMonedero(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtEnrollMonedero");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtEnrollMonedero(u0 u0Var) {
        super(u0Var, "SdtsdtEnrollMonedero");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("ClienteID", Long.valueOf(this.f15961d), false, false);
        AddObjectProperty("CuentaMonedero", this.f15965h, false, false);
        AddObjectProperty("CuentaEmail", this.f15966i, false, false);
        AddObjectProperty("FechaNacimiento", this.f15967j, false, false);
    }
}
