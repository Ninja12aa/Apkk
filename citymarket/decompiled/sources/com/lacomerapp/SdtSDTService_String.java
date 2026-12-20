package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTService_String extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f13978i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13979a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f13980b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13981c;

    /* renamed from: d, reason: collision with root package name */
    protected short f13982d;

    /* renamed from: e, reason: collision with root package name */
    protected String f13983e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f13984f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f13985g;

    /* renamed from: h, reason: collision with root package name */
    protected String f13986h;

    public SdtSDTService_String() {
        this(new u0(SdtSDTService_String.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtSDTService_String_Valor(dVar.k("Valor"));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13978i.get(str);
    }

    public String getgxTv_SdtSDTService_String_Valor() {
        return this.f13986h;
    }

    public byte getgxTv_SdtSDTService_String_Valor_N() {
        return this.f13979a;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13986h = "";
        this.f13979a = (byte) 1;
        this.f13980b = (byte) 1;
        this.f13983e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13985g = false;
        this.f13983e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13982d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13983e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13981c = (short) 0;
                this.f13984f = false;
                if (d0.strcmp2(jVar.h0(), "Valor")) {
                    this.f13986h = jVar.m0();
                    this.f13984f = true;
                    if (t02 > 0) {
                        this.f13981c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13984f) {
                    this.f13981c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13982d = (short) (this.f13982d + 1);
                if (this.f13981c == 0 || this.f13985g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13983e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13982d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Valor", d0.trim(this.f13986h));
    }

    public void setgxTv_SdtSDTService_String_Valor(String str) {
        this.f13979a = (byte) 0;
        this.f13980b = (byte) 0;
        this.f13986h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTService.String";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Valor", this.f13986h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTService_String(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTService_String");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTService_String(u0 u0Var) {
        super(u0Var, "SdtSDTService_String");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        if (this.f13979a != 1) {
            AddObjectProperty("Valor", this.f13986h, false, false);
        }
    }
}
