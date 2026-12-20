package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtPeticionToken extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f10014i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10015a;

    /* renamed from: b, reason: collision with root package name */
    protected short f10016b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10017c;

    /* renamed from: d, reason: collision with root package name */
    protected String f10018d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f10019e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f10020f;

    /* renamed from: g, reason: collision with root package name */
    protected String f10021g;

    /* renamed from: h, reason: collision with root package name */
    protected String f10022h;

    public SdtPeticionToken() {
        this(new u0(SdtPeticionToken.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10014i.get(str);
    }

    public String getgxTv_SdtPeticionToken_Password() {
        return this.f10022h;
    }

    public String getgxTv_SdtPeticionToken_Username() {
        return this.f10021g;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10021g = "";
        this.f10015a = (byte) 1;
        this.f10022h = "";
        this.f10018d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10020f = false;
        this.f10018d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10017c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10018d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10016b = (short) 0;
                this.f10019e = false;
                if (d0.strcmp2(jVar.h0(), "username")) {
                    this.f10021g = jVar.m0();
                    this.f10019e = true;
                    if (t02 > 0) {
                        this.f10016b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "password")) {
                    this.f10022h = jVar.m0();
                    this.f10019e = true;
                    if (t02 > 0) {
                        this.f10016b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10019e) {
                    this.f10016b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10017c = (short) (this.f10017c + 1);
                if (this.f10016b == 0 || this.f10020f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10018d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10017c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtPeticionToken_Password(String str) {
        this.f10015a = (byte) 0;
        this.f10022h = str;
    }

    public void setgxTv_SdtPeticionToken_Username(String str) {
        this.f10015a = (byte) 0;
        this.f10021g = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "PeticionToken";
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
        kVar.s("username", this.f10021g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("password", this.f10022h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtPeticionToken(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtPeticionToken");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtPeticionToken(u0 u0Var) {
        super(u0Var, "SdtPeticionToken");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("username", this.f10021g, false, false);
        AddObjectProperty("password", this.f10022h, false, false);
    }
}
