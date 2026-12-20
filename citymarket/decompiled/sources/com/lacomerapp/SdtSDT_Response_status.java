package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDT_Response_status extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f14545i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f14546a;

    /* renamed from: b, reason: collision with root package name */
    protected short f14547b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14548c;

    /* renamed from: d, reason: collision with root package name */
    protected int f14549d;

    /* renamed from: e, reason: collision with root package name */
    protected String f14550e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f14551f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f14552g;

    /* renamed from: h, reason: collision with root package name */
    protected String f14553h;

    public SdtSDT_Response_status() {
        this(new u0(SdtSDT_Response_status.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f14545i.get(str);
    }

    public String getgxTv_SdtSDT_Response_status_Mensaje() {
        return this.f14553h;
    }

    public int getgxTv_SdtSDT_Response_status_Status() {
        return this.f14549d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f14552g = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14546a = (byte) 1;
        this.f14553h = "";
        this.f14550e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14552g = false;
        this.f14550e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14548c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14550e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14547b = (short) 0;
                this.f14551f = false;
                if (d0.strcmp2(jVar.h0(), "status")) {
                    this.f14549d = (int) getnumericvalue(jVar.m0());
                    this.f14551f = true;
                    if (t02 > 0) {
                        this.f14547b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "mensaje")) {
                    this.f14553h = jVar.m0();
                    this.f14551f = true;
                    if (t02 > 0) {
                        this.f14547b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14551f) {
                    this.f14547b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14548c = (short) (this.f14548c + 1);
                if (this.f14547b == 0 || this.f14552g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14550e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14548c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDT_Response_status_Mensaje(String str) {
        this.f14546a = (byte) 0;
        this.f14553h = str;
    }

    public void setgxTv_SdtSDT_Response_status_Status(int i10) {
        this.f14546a = (byte) 0;
        this.f14549d = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDT_Response_status";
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
        kVar.s("status", d0.trim(d0.str(this.f14549d, 5, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("mensaje", this.f14553h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDT_Response_status(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDT_Response_status");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDT_Response_status(u0 u0Var) {
        super(u0Var, "SdtSDT_Response_status");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("status", Integer.valueOf(this.f14549d), false, false);
        AddObjectProperty("mensaje", this.f14553h, false, false);
    }
}
