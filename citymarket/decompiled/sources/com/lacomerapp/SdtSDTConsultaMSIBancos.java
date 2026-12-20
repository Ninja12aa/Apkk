package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTConsultaMSIBancos extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f12456i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12457a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f12458b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12459c;

    /* renamed from: d, reason: collision with root package name */
    protected short f12460d;

    /* renamed from: e, reason: collision with root package name */
    protected String f12461e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f12462f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f12463g;

    /* renamed from: h, reason: collision with root package name */
    protected h2.p f12464h;

    public SdtSDTConsultaMSIBancos() {
        this(new u0(SdtSDTConsultaMSIBancos.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12456i.get(str);
    }

    public h2.p getgxTv_SdtSDTConsultaMSIBancos_Listabancosvo() {
        if (this.f12464h == null) {
            this.f12464h = new h2.p(SdtSDTConsultaMSIBancos_listaBancosVOItem.class, "SDTConsultaMSIBancos.listaBancosVOItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f12457a = (byte) 0;
        this.f12458b = (byte) 0;
        return this.f12464h;
    }

    public boolean getgxTv_SdtSDTConsultaMSIBancos_Listabancosvo_IsNull() {
        return this.f12464h == null;
    }

    public byte getgxTv_SdtSDTConsultaMSIBancos_Listabancosvo_N() {
        return this.f12457a;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12457a = (byte) 1;
        this.f12458b = (byte) 1;
        this.f12461e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12463g = false;
        this.f12461e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12460d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12461e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12459c = (short) 0;
                this.f12462f = false;
                if (d0.strcmp2(jVar.h0(), "listaBancosVO")) {
                    if (this.f12464h == null) {
                        this.f12464h = new h2.p(SdtSDTConsultaMSIBancos_listaBancosVOItem.class, "SDTConsultaMSIBancos.listaBancosVOItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f12464h.T(jVar, "listaBancosVO", "listaBancosVOItem");
                    }
                    this.f12462f = true;
                    if (t02 > 0) {
                        this.f12459c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "listaBancosVO")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f12462f) {
                    this.f12459c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12460d = (short) (this.f12460d + 1);
                if (this.f12459c == 0 || this.f12463g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12461e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12460d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTConsultaMSIBancos_Listabancosvo(h2.p pVar) {
        this.f12457a = (byte) 0;
        this.f12458b = (byte) 0;
        this.f12464h = pVar;
    }

    public void setgxTv_SdtSDTConsultaMSIBancos_Listabancosvo_SetNull() {
        this.f12457a = (byte) 1;
        this.f12464h = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTConsultaMSIBancos";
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
        if (this.f12464h != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f12464h.f0(kVar, "listaBancosVO", str3, "listaBancosVOItem", str3);
        }
        kVar.t();
    }

    public SdtSDTConsultaMSIBancos(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTConsultaMSIBancos");
        this.f12464h = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTConsultaMSIBancos(u0 u0Var) {
        super(u0Var, "SdtSDTConsultaMSIBancos");
        this.f12464h = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.f12464h;
        if (pVar != null) {
            AddObjectProperty("listaBancosVO", pVar, false, false);
        }
    }
}
