package com.lacomerapp;

import com.google.android.gms.common.Scopes;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsdt_requestAuthorize_customer extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f16865i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16866a;

    /* renamed from: b, reason: collision with root package name */
    protected short f16867b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16868c;

    /* renamed from: d, reason: collision with root package name */
    protected String f16869d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f16870e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f16871f;

    /* renamed from: g, reason: collision with root package name */
    protected String f16872g;

    /* renamed from: h, reason: collision with root package name */
    protected String f16873h;

    public Sdtsdt_requestAuthorize_customer() {
        this(new u0(Sdtsdt_requestAuthorize_customer.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16865i.get(str);
    }

    public String getgxTv_Sdtsdt_requestAuthorize_customer_Email() {
        return this.f16872g;
    }

    public String getgxTv_Sdtsdt_requestAuthorize_customer_Phone() {
        return this.f16873h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16872g = "";
        this.f16866a = (byte) 1;
        this.f16873h = "";
        this.f16869d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16871f = false;
        this.f16869d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16868c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16869d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16867b = (short) 0;
                this.f16870e = false;
                if (d0.strcmp2(jVar.h0(), Scopes.EMAIL)) {
                    this.f16872g = jVar.m0();
                    this.f16870e = true;
                    if (t02 > 0) {
                        this.f16867b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "phone")) {
                    this.f16873h = jVar.m0();
                    this.f16870e = true;
                    if (t02 > 0) {
                        this.f16867b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16870e) {
                    this.f16867b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16868c = (short) (this.f16868c + 1);
                if (this.f16867b == 0 || this.f16871f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16869d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16868c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_Sdtsdt_requestAuthorize_customer_Email(String str) {
        this.f16866a = (byte) 0;
        this.f16872g = str;
    }

    public void setgxTv_Sdtsdt_requestAuthorize_customer_Phone(String str) {
        this.f16866a = (byte) 0;
        this.f16873h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public Sdtsdt_requestAuthorize_customer(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsdt_requestAuthorize_customer");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdt_requestAuthorize.customer";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s(Scopes.EMAIL, this.f16872g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("phone", this.f16873h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public Sdtsdt_requestAuthorize_customer(u0 u0Var) {
        super(u0Var, "Sdtsdt_requestAuthorize_customer");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty(Scopes.EMAIL, this.f16872g, false, false);
        AddObjectProperty("phone", this.f16873h, false, false);
    }
}
