package com.lacomerapp;

import h2.b0;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTObtieneMunEdo extends com.genexus.xml.c {

    /* renamed from: l, reason: collision with root package name */
    private static HashMap f13115l = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13116a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f13117b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13118c;

    /* renamed from: d, reason: collision with root package name */
    protected short f13119d;

    /* renamed from: e, reason: collision with root package name */
    protected String f13120e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f13121f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f13122g;

    /* renamed from: h, reason: collision with root package name */
    protected String f13123h;

    /* renamed from: i, reason: collision with root package name */
    protected String f13124i;

    /* renamed from: j, reason: collision with root package name */
    protected String f13125j;

    /* renamed from: k, reason: collision with root package name */
    protected b0 f13126k;

    public SdtSDTObtieneMunEdo() {
        this(new u0(SdtSDTObtieneMunEdo.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13115l.get(str);
    }

    public String getgxTv_SdtSDTObtieneMunEdo_Codigo_postal() {
        return this.f13123h;
    }

    public b0 getgxTv_SdtSDTObtieneMunEdo_Colonias() {
        if (this.f13126k == null) {
            this.f13126k = new b0(String.class, "internal", "");
        }
        this.f13117b = (byte) 0;
        this.f13116a = (byte) 0;
        return this.f13126k;
    }

    public boolean getgxTv_SdtSDTObtieneMunEdo_Colonias_IsNull() {
        return this.f13126k == null;
    }

    public byte getgxTv_SdtSDTObtieneMunEdo_Colonias_N() {
        return this.f13117b;
    }

    public String getgxTv_SdtSDTObtieneMunEdo_Estado() {
        return this.f13125j;
    }

    public String getgxTv_SdtSDTObtieneMunEdo_Municipio() {
        return this.f13124i;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13123h = "";
        this.f13116a = (byte) 1;
        this.f13124i = "";
        this.f13125j = "";
        this.f13117b = (byte) 1;
        this.f13120e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13122g = false;
        this.f13120e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13119d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13120e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13118c = (short) 0;
                this.f13121f = false;
                if (d0.strcmp2(jVar.h0(), "codigo_postal")) {
                    this.f13123h = jVar.m0();
                    this.f13121f = true;
                    if (t02 > 0) {
                        this.f13118c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "municipio")) {
                    this.f13124i = jVar.m0();
                    this.f13121f = true;
                    if (t02 > 0) {
                        this.f13118c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "estado")) {
                    this.f13125j = jVar.m0();
                    this.f13121f = true;
                    if (t02 > 0) {
                        this.f13118c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "colonias")) {
                    if (this.f13126k == null) {
                        this.f13126k = new b0(String.class, "internal", "");
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f13126k.T(jVar, "colonias", "Item");
                    }
                    this.f13121f = true;
                    if (t02 > 0) {
                        this.f13118c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "colonias")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f13121f) {
                    this.f13118c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13119d = (short) (this.f13119d + 1);
                if (this.f13118c == 0 || this.f13122g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13120e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13119d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTObtieneMunEdo_Codigo_postal(String str) {
        this.f13116a = (byte) 0;
        this.f13123h = str;
    }

    public void setgxTv_SdtSDTObtieneMunEdo_Colonias(b0 b0Var) {
        this.f13117b = (byte) 0;
        this.f13116a = (byte) 0;
        this.f13126k = b0Var;
    }

    public void setgxTv_SdtSDTObtieneMunEdo_Colonias_SetNull() {
        this.f13117b = (byte) 1;
        this.f13126k = null;
    }

    public void setgxTv_SdtSDTObtieneMunEdo_Estado(String str) {
        this.f13116a = (byte) 0;
        this.f13125j = str;
    }

    public void setgxTv_SdtSDTObtieneMunEdo_Municipio(String str) {
        this.f13116a = (byte) 0;
        this.f13124i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTObtieneMunEdo";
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
        kVar.s("codigo_postal", this.f13123h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("municipio", this.f13124i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("estado", this.f13125j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f13126k != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f13126k.f0(kVar, "colonias", str3, "Item", str3);
        }
        kVar.t();
    }

    public SdtSDTObtieneMunEdo(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTObtieneMunEdo");
        this.f13126k = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTObtieneMunEdo(u0 u0Var) {
        super(u0Var, "SdtSDTObtieneMunEdo");
        this.f13126k = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("codigo_postal", this.f13123h, false, false);
        AddObjectProperty("municipio", this.f13124i, false, false);
        AddObjectProperty("estado", this.f13125j, false, false);
        b0 b0Var = this.f13126k;
        if (b0Var != null) {
            AddObjectProperty("colonias", b0Var, false, false);
        }
    }
}
