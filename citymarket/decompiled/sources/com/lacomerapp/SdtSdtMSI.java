package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSdtMSI extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f15177i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15178a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f15179b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15180c;

    /* renamed from: d, reason: collision with root package name */
    protected short f15181d;

    /* renamed from: e, reason: collision with root package name */
    protected String f15182e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f15183f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f15184g;

    /* renamed from: h, reason: collision with root package name */
    protected h2.p f15185h;

    public SdtSdtMSI() {
        this(new u0(SdtSdtMSI.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15177i.get(str);
    }

    public h2.p getgxTv_SdtSdtMSI_Listamesesvo() {
        if (this.f15185h == null) {
            this.f15185h = new h2.p(SdtSdtMSI_listaMesesVOItem.class, "SdtMSI.listaMesesVOItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f15178a = (byte) 0;
        this.f15179b = (byte) 0;
        return this.f15185h;
    }

    public boolean getgxTv_SdtSdtMSI_Listamesesvo_IsNull() {
        return this.f15185h == null;
    }

    public byte getgxTv_SdtSdtMSI_Listamesesvo_N() {
        return this.f15178a;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15178a = (byte) 1;
        this.f15179b = (byte) 1;
        this.f15182e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15184g = false;
        this.f15182e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15181d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15182e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15180c = (short) 0;
                this.f15183f = false;
                if (d0.strcmp2(jVar.h0(), "listaMesesVO")) {
                    if (this.f15185h == null) {
                        this.f15185h = new h2.p(SdtSdtMSI_listaMesesVOItem.class, "SdtMSI.listaMesesVOItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f15185h.T(jVar, "listaMesesVO", "listaMesesVOItem");
                    }
                    this.f15183f = true;
                    if (t02 > 0) {
                        this.f15180c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "listaMesesVO")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f15183f) {
                    this.f15180c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15181d = (short) (this.f15181d + 1);
                if (this.f15180c == 0 || this.f15184g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15182e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15181d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSdtMSI_Listamesesvo(h2.p pVar) {
        this.f15178a = (byte) 0;
        this.f15179b = (byte) 0;
        this.f15185h = pVar;
    }

    public void setgxTv_SdtSdtMSI_Listamesesvo_SetNull() {
        this.f15178a = (byte) 1;
        this.f15185h = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SdtMSI";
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
        if (this.f15185h != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f15185h.f0(kVar, "listaMesesVO", str3, "listaMesesVOItem", str3);
        }
        kVar.t();
    }

    public SdtSdtMSI(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSdtMSI");
        this.f15185h = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSdtMSI(u0 u0Var) {
        super(u0Var, "SdtSdtMSI");
        this.f15185h = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.f15185h;
        if (pVar != null) {
            AddObjectProperty("listaMesesVO", pVar, false, false);
        }
    }
}
