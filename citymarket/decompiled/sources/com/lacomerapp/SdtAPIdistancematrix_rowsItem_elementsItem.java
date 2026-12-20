package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtAPIdistancematrix_rowsItem_elementsItem extends com.genexus.xml.c {

    /* renamed from: l, reason: collision with root package name */
    private static HashMap f8988l = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8989a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f8990b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f8991c;

    /* renamed from: d, reason: collision with root package name */
    protected short f8992d;

    /* renamed from: e, reason: collision with root package name */
    protected short f8993e;

    /* renamed from: f, reason: collision with root package name */
    protected String f8994f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f8995g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f8996h;

    /* renamed from: i, reason: collision with root package name */
    protected String f8997i;

    /* renamed from: j, reason: collision with root package name */
    protected SdtAPIdistancematrix_rowsItem_elementsItem_distance f8998j;

    /* renamed from: k, reason: collision with root package name */
    protected SdtAPIdistancematrix_rowsItem_elementsItem_duration f8999k;

    public SdtAPIdistancematrix_rowsItem_elementsItem() {
        this(new u0(SdtAPIdistancematrix_rowsItem_elementsItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8988l.get(str);
    }

    public SdtAPIdistancematrix_rowsItem_elementsItem_distance getgxTv_SdtAPIdistancematrix_rowsItem_elementsItem_Distance() {
        if (this.f8998j == null) {
            this.f8998j = new SdtAPIdistancematrix_rowsItem_elementsItem_distance(this.remoteHandle, this.context);
        }
        this.f8989a = (byte) 0;
        this.f8990b = (byte) 0;
        return this.f8998j;
    }

    public boolean getgxTv_SdtAPIdistancematrix_rowsItem_elementsItem_Distance_IsNull() {
        return this.f8998j == null;
    }

    public byte getgxTv_SdtAPIdistancematrix_rowsItem_elementsItem_Distance_N() {
        return this.f8989a;
    }

    public SdtAPIdistancematrix_rowsItem_elementsItem_duration getgxTv_SdtAPIdistancematrix_rowsItem_elementsItem_Duration() {
        if (this.f8999k == null) {
            this.f8999k = new SdtAPIdistancematrix_rowsItem_elementsItem_duration(this.remoteHandle, this.context);
        }
        this.f8991c = (byte) 0;
        this.f8990b = (byte) 0;
        return this.f8999k;
    }

    public boolean getgxTv_SdtAPIdistancematrix_rowsItem_elementsItem_Duration_IsNull() {
        return this.f8999k == null;
    }

    public byte getgxTv_SdtAPIdistancematrix_rowsItem_elementsItem_Duration_N() {
        return this.f8991c;
    }

    public String getgxTv_SdtAPIdistancematrix_rowsItem_elementsItem_Status() {
        return this.f8997i;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8989a = (byte) 1;
        this.f8990b = (byte) 1;
        this.f8991c = (byte) 1;
        this.f8997i = "";
        this.f8994f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f8996h = false;
        this.f8994f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8993e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8994f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8992d = (short) 0;
                this.f8995g = false;
                if (d0.strcmp2(jVar.h0(), "distance")) {
                    if (this.f8998j == null) {
                        this.f8998j = new SdtAPIdistancematrix_rowsItem_elementsItem_distance(this.remoteHandle, this.context);
                    }
                    short readxml = this.f8998j.readxml(jVar, "distance");
                    this.f8995g = true;
                    if (readxml > 0) {
                        this.f8992d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "duration")) {
                    if (this.f8999k == null) {
                        this.f8999k = new SdtAPIdistancematrix_rowsItem_elementsItem_duration(this.remoteHandle, this.context);
                    }
                    short readxml2 = this.f8999k.readxml(jVar, "duration");
                    this.f8995g = true;
                    if (readxml2 > 0) {
                        this.f8992d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "status")) {
                    this.f8997i = jVar.m0();
                    this.f8995g = true;
                    if (t02 > 0) {
                        this.f8992d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8995g) {
                    this.f8992d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8993e = (short) (this.f8993e + 1);
                if (this.f8992d == 0 || this.f8996h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8994f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8993e * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtAPIdistancematrix_rowsItem_elementsItem_Distance(SdtAPIdistancematrix_rowsItem_elementsItem_distance sdtAPIdistancematrix_rowsItem_elementsItem_distance) {
        this.f8989a = (byte) 0;
        this.f8990b = (byte) 0;
        this.f8998j = sdtAPIdistancematrix_rowsItem_elementsItem_distance;
    }

    public void setgxTv_SdtAPIdistancematrix_rowsItem_elementsItem_Distance_SetNull() {
        this.f8989a = (byte) 1;
        this.f8998j = null;
    }

    public void setgxTv_SdtAPIdistancematrix_rowsItem_elementsItem_Duration(SdtAPIdistancematrix_rowsItem_elementsItem_duration sdtAPIdistancematrix_rowsItem_elementsItem_duration) {
        this.f8991c = (byte) 0;
        this.f8990b = (byte) 0;
        this.f8999k = sdtAPIdistancematrix_rowsItem_elementsItem_duration;
    }

    public void setgxTv_SdtAPIdistancematrix_rowsItem_elementsItem_Duration_SetNull() {
        this.f8991c = (byte) 1;
        this.f8999k = null;
    }

    public void setgxTv_SdtAPIdistancematrix_rowsItem_elementsItem_Status(String str) {
        this.f8990b = (byte) 0;
        this.f8997i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "APIdistancematrix.rowsItem.elementsItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f8998j != null) {
            this.f8998j.writexml(kVar, "distance", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        if (this.f8999k != null) {
            this.f8999k.writexml(kVar, "duration", d0.strcmp(str2, "LaComerApp_PerfHorario") != 0 ? "LaComerApp_PerfHorario" : "[*:nosend]LaComerApp_PerfHorario");
        }
        kVar.s("status", this.f8997i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtAPIdistancematrix_rowsItem_elementsItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtAPIdistancematrix_rowsItem_elementsItem");
        this.f8998j = null;
        this.f8999k = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtAPIdistancematrix_rowsItem_elementsItem(u0 u0Var) {
        super(u0Var, "SdtAPIdistancematrix_rowsItem_elementsItem");
        this.f8998j = null;
        this.f8999k = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        SdtAPIdistancematrix_rowsItem_elementsItem_distance sdtAPIdistancematrix_rowsItem_elementsItem_distance = this.f8998j;
        if (sdtAPIdistancematrix_rowsItem_elementsItem_distance != null) {
            AddObjectProperty("distance", sdtAPIdistancematrix_rowsItem_elementsItem_distance, false, false);
        }
        SdtAPIdistancematrix_rowsItem_elementsItem_duration sdtAPIdistancematrix_rowsItem_elementsItem_duration = this.f8999k;
        if (sdtAPIdistancematrix_rowsItem_elementsItem_duration != null) {
            AddObjectProperty("duration", sdtAPIdistancematrix_rowsItem_elementsItem_duration, false, false);
        }
        AddObjectProperty("status", this.f8997i, false, false);
    }
}
