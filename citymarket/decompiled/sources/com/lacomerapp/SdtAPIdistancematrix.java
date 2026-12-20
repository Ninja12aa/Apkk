package com.lacomerapp;

import h2.b0;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtAPIdistancematrix extends com.genexus.xml.c {

    /* renamed from: n, reason: collision with root package name */
    private static HashMap f8965n = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8966a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f8967b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f8968c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f8969d;

    /* renamed from: e, reason: collision with root package name */
    protected short f8970e;

    /* renamed from: f, reason: collision with root package name */
    protected short f8971f;

    /* renamed from: g, reason: collision with root package name */
    protected String f8972g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f8973h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f8974i;

    /* renamed from: j, reason: collision with root package name */
    protected String f8975j;

    /* renamed from: k, reason: collision with root package name */
    protected b0 f8976k;

    /* renamed from: l, reason: collision with root package name */
    protected b0 f8977l;

    /* renamed from: m, reason: collision with root package name */
    protected h2.p f8978m;

    public SdtAPIdistancematrix() {
        this(new u0(SdtAPIdistancematrix.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8965n.get(str);
    }

    public b0 getgxTv_SdtAPIdistancematrix_Destination_addresses() {
        if (this.f8976k == null) {
            this.f8976k = new b0(String.class, "internal", "");
        }
        this.f8966a = (byte) 0;
        this.f8967b = (byte) 0;
        return this.f8976k;
    }

    public boolean getgxTv_SdtAPIdistancematrix_Destination_addresses_IsNull() {
        return this.f8976k == null;
    }

    public byte getgxTv_SdtAPIdistancematrix_Destination_addresses_N() {
        return this.f8966a;
    }

    public b0 getgxTv_SdtAPIdistancematrix_Origin_addresses() {
        if (this.f8977l == null) {
            this.f8977l = new b0(String.class, "internal", "");
        }
        this.f8968c = (byte) 0;
        this.f8967b = (byte) 0;
        return this.f8977l;
    }

    public boolean getgxTv_SdtAPIdistancematrix_Origin_addresses_IsNull() {
        return this.f8977l == null;
    }

    public byte getgxTv_SdtAPIdistancematrix_Origin_addresses_N() {
        return this.f8968c;
    }

    public h2.p getgxTv_SdtAPIdistancematrix_Rows() {
        if (this.f8978m == null) {
            this.f8978m = new h2.p(SdtAPIdistancematrix_rowsItem.class, "APIdistancematrix.rowsItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f8969d = (byte) 0;
        this.f8967b = (byte) 0;
        return this.f8978m;
    }

    public boolean getgxTv_SdtAPIdistancematrix_Rows_IsNull() {
        return this.f8978m == null;
    }

    public byte getgxTv_SdtAPIdistancematrix_Rows_N() {
        return this.f8969d;
    }

    public String getgxTv_SdtAPIdistancematrix_Status() {
        return this.f8975j;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8966a = (byte) 1;
        this.f8967b = (byte) 1;
        this.f8968c = (byte) 1;
        this.f8969d = (byte) 1;
        this.f8975j = "";
        this.f8972g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f8974i = false;
        this.f8972g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8971f = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8972g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8970e = (short) 0;
                this.f8973h = false;
                if (d0.strcmp2(jVar.h0(), "destination_addresses")) {
                    if (this.f8976k == null) {
                        this.f8976k = new b0(String.class, "internal", "");
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f8976k.T(jVar, "destination_addresses", "Item");
                    }
                    this.f8973h = true;
                    if (t02 > 0) {
                        this.f8970e = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "destination_addresses")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "origin_addresses")) {
                    if (this.f8977l == null) {
                        this.f8977l = new b0(String.class, "internal", "");
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f8977l.T(jVar, "origin_addresses", "Item");
                    }
                    this.f8973h = true;
                    if (t02 > 0) {
                        this.f8970e = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "origin_addresses")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "rows")) {
                    if (this.f8978m == null) {
                        this.f8978m = new h2.p(SdtAPIdistancematrix_rowsItem.class, "APIdistancematrix.rowsItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f8978m.T(jVar, "rows", "rowsItem");
                    }
                    this.f8973h = true;
                    if (t02 > 0) {
                        this.f8970e = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "rows")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "status")) {
                    this.f8975j = jVar.m0();
                    this.f8973h = true;
                    if (t02 > 0) {
                        this.f8970e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8973h) {
                    this.f8970e = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8971f = (short) (this.f8971f + 1);
                if (this.f8970e == 0 || this.f8974i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8972g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8971f * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtAPIdistancematrix_Destination_addresses(b0 b0Var) {
        this.f8966a = (byte) 0;
        this.f8967b = (byte) 0;
        this.f8976k = b0Var;
    }

    public void setgxTv_SdtAPIdistancematrix_Destination_addresses_SetNull() {
        this.f8966a = (byte) 1;
        this.f8976k = null;
    }

    public void setgxTv_SdtAPIdistancematrix_Origin_addresses(b0 b0Var) {
        this.f8968c = (byte) 0;
        this.f8967b = (byte) 0;
        this.f8977l = b0Var;
    }

    public void setgxTv_SdtAPIdistancematrix_Origin_addresses_SetNull() {
        this.f8968c = (byte) 1;
        this.f8977l = null;
    }

    public void setgxTv_SdtAPIdistancematrix_Rows(h2.p pVar) {
        this.f8969d = (byte) 0;
        this.f8967b = (byte) 0;
        this.f8978m = pVar;
    }

    public void setgxTv_SdtAPIdistancematrix_Rows_SetNull() {
        this.f8969d = (byte) 1;
        this.f8978m = null;
    }

    public void setgxTv_SdtAPIdistancematrix_Status(String str) {
        this.f8967b = (byte) 0;
        this.f8975j = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "APIdistancematrix";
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
        if (this.f8976k != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f8976k.f0(kVar, "destination_addresses", str3, "Item", str3);
        }
        if (this.f8977l != null) {
            String str4 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f8977l.f0(kVar, "origin_addresses", str4, "Item", str4);
        }
        if (this.f8978m != null) {
            String str5 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f8978m.f0(kVar, "rows", str5, "rowsItem", str5);
        }
        kVar.s("status", this.f8975j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtAPIdistancematrix(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtAPIdistancematrix");
        this.f8976k = null;
        this.f8977l = null;
        this.f8978m = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtAPIdistancematrix(u0 u0Var) {
        super(u0Var, "SdtAPIdistancematrix");
        this.f8976k = null;
        this.f8977l = null;
        this.f8978m = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        b0 b0Var = this.f8976k;
        if (b0Var != null) {
            AddObjectProperty("destination_addresses", b0Var, false, false);
        }
        b0 b0Var2 = this.f8977l;
        if (b0Var2 != null) {
            AddObjectProperty("origin_addresses", b0Var2, false, false);
        }
        h2.p pVar = this.f8978m;
        if (pVar != null) {
            AddObjectProperty("rows", pVar, false, false);
        }
        AddObjectProperty("status", this.f8975j, false, false);
    }
}
