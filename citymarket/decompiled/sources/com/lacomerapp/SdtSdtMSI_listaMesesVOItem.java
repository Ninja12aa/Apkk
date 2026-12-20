package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSdtMSI_listaMesesVOItem extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f15186k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15187a;

    /* renamed from: b, reason: collision with root package name */
    protected short f15188b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15189c;

    /* renamed from: d, reason: collision with root package name */
    protected long f15190d;

    /* renamed from: e, reason: collision with root package name */
    protected long f15191e;

    /* renamed from: f, reason: collision with root package name */
    protected String f15192f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f15193g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f15194h;

    /* renamed from: i, reason: collision with root package name */
    protected String f15195i;

    /* renamed from: j, reason: collision with root package name */
    protected String f15196j;

    public SdtSdtMSI_listaMesesVOItem() {
        this(new u0(SdtSdtMSI_listaMesesVOItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15186k.get(str);
    }

    public String getgxTv_SdtSdtMSI_listaMesesVOItem_Plandes() {
        return this.f15196j;
    }

    public long getgxTv_SdtSdtMSI_listaMesesVOItem_Planid() {
        return this.f15191e;
    }

    public long getgxTv_SdtSdtMSI_listaMesesVOItem_Planmes() {
        return this.f15190d;
    }

    public String getgxTv_SdtSdtMSI_listaMesesVOItem_Planmsiid() {
        return this.f15195i;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f15194h = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15195i = "";
        this.f15187a = (byte) 1;
        this.f15196j = "";
        this.f15192f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15194h = false;
        this.f15192f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15189c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15192f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15188b = (short) 0;
                this.f15193g = false;
                if (d0.strcmp2(jVar.h0(), "planMsiId")) {
                    this.f15195i = jVar.m0();
                    this.f15193g = true;
                    if (t02 > 0) {
                        this.f15188b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "planMes")) {
                    this.f15190d = getnumericvalue(jVar.m0());
                    this.f15193g = true;
                    if (t02 > 0) {
                        this.f15188b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "planId")) {
                    this.f15191e = getnumericvalue(jVar.m0());
                    this.f15193g = true;
                    if (t02 > 0) {
                        this.f15188b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "planDes")) {
                    this.f15196j = jVar.m0();
                    this.f15193g = true;
                    if (t02 > 0) {
                        this.f15188b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15193g) {
                    this.f15188b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15189c = (short) (this.f15189c + 1);
                if (this.f15188b == 0 || this.f15194h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15192f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15189c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSdtMSI_listaMesesVOItem_Plandes(String str) {
        this.f15187a = (byte) 0;
        this.f15196j = str;
    }

    public void setgxTv_SdtSdtMSI_listaMesesVOItem_Planid(long j10) {
        this.f15187a = (byte) 0;
        this.f15191e = j10;
    }

    public void setgxTv_SdtSdtMSI_listaMesesVOItem_Planmes(long j10) {
        this.f15187a = (byte) 0;
        this.f15190d = j10;
    }

    public void setgxTv_SdtSdtMSI_listaMesesVOItem_Planmsiid(String str) {
        this.f15187a = (byte) 0;
        this.f15195i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SdtMSI.listaMesesVOItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("planMsiId", this.f15195i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("planMes", d0.trim(d0.str(this.f15190d, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("planId", d0.trim(d0.str(this.f15191e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("planDes", this.f15196j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSdtMSI_listaMesesVOItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSdtMSI_listaMesesVOItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSdtMSI_listaMesesVOItem(u0 u0Var) {
        super(u0Var, "SdtSdtMSI_listaMesesVOItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("planMsiId", this.f15195i, false, false);
        AddObjectProperty("planMes", Long.valueOf(this.f15190d), false, false);
        AddObjectProperty("planId", Long.valueOf(this.f15191e), false, false);
        AddObjectProperty("planDes", this.f15196j, false, false);
    }
}
