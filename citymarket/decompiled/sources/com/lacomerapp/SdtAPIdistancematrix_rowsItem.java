package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtAPIdistancematrix_rowsItem extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f8979i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8980a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f8981b;

    /* renamed from: c, reason: collision with root package name */
    protected short f8982c;

    /* renamed from: d, reason: collision with root package name */
    protected short f8983d;

    /* renamed from: e, reason: collision with root package name */
    protected String f8984e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f8985f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f8986g;

    /* renamed from: h, reason: collision with root package name */
    protected h2.p f8987h;

    public SdtAPIdistancematrix_rowsItem() {
        this(new u0(SdtAPIdistancematrix_rowsItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8979i.get(str);
    }

    public h2.p getgxTv_SdtAPIdistancematrix_rowsItem_Elements() {
        if (this.f8987h == null) {
            this.f8987h = new h2.p(SdtAPIdistancematrix_rowsItem_elementsItem.class, "APIdistancematrix.rowsItem.elementsItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f8980a = (byte) 0;
        this.f8981b = (byte) 0;
        return this.f8987h;
    }

    public boolean getgxTv_SdtAPIdistancematrix_rowsItem_Elements_IsNull() {
        return this.f8987h == null;
    }

    public byte getgxTv_SdtAPIdistancematrix_rowsItem_Elements_N() {
        return this.f8980a;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8980a = (byte) 1;
        this.f8981b = (byte) 1;
        this.f8984e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f8986g = false;
        this.f8984e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8983d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8984e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8982c = (short) 0;
                this.f8985f = false;
                if (d0.strcmp2(jVar.h0(), "elements")) {
                    if (this.f8987h == null) {
                        this.f8987h = new h2.p(SdtAPIdistancematrix_rowsItem_elementsItem.class, "APIdistancematrix.rowsItem.elementsItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f8987h.T(jVar, "elements", "elementsItem");
                    }
                    this.f8985f = true;
                    if (t02 > 0) {
                        this.f8982c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "elements")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f8985f) {
                    this.f8982c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8983d = (short) (this.f8983d + 1);
                if (this.f8982c == 0 || this.f8986g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8984e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8983d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtAPIdistancematrix_rowsItem_Elements(h2.p pVar) {
        this.f8980a = (byte) 0;
        this.f8981b = (byte) 0;
        this.f8987h = pVar;
    }

    public void setgxTv_SdtAPIdistancematrix_rowsItem_Elements_SetNull() {
        this.f8980a = (byte) 1;
        this.f8987h = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "APIdistancematrix.rowsItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f8987h != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f8987h.f0(kVar, "elements", str3, "elementsItem", str3);
        }
        kVar.t();
    }

    public SdtAPIdistancematrix_rowsItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtAPIdistancematrix_rowsItem");
        this.f8987h = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtAPIdistancematrix_rowsItem(u0 u0Var) {
        super(u0Var, "SdtAPIdistancematrix_rowsItem");
        this.f8987h = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.f8987h;
        if (pVar != null) {
            AddObjectProperty("elements", pVar, false, false);
        }
    }
}
