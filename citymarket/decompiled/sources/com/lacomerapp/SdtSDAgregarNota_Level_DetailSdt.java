package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDAgregarNota_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f10790i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10791a;

    /* renamed from: b, reason: collision with root package name */
    protected short f10792b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10793c;

    /* renamed from: d, reason: collision with root package name */
    protected String f10794d;

    /* renamed from: e, reason: collision with root package name */
    protected String f10795e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f10796f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f10797g;

    /* renamed from: h, reason: collision with root package name */
    protected String f10798h;

    public SdtSDAgregarNota_Level_DetailSdt() {
        this(new u0(SdtSDAgregarNota_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10790i.get(str);
    }

    public String getgxTv_SdtSDAgregarNota_Level_DetailSdt_Carritoartobs() {
        return this.f10798h;
    }

    public String getgxTv_SdtSDAgregarNota_Level_DetailSdt_Time() {
        return this.f10794d;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10798h = "";
        this.f10791a = (byte) 1;
        this.f10794d = "";
        this.f10795e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10797g = false;
        this.f10795e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10793c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10795e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10792b = (short) 0;
                this.f10796f = false;
                if (d0.strcmp2(jVar.h0(), "Carritoartobs")) {
                    this.f10798h = jVar.m0();
                    this.f10796f = true;
                    if (t02 > 0) {
                        this.f10792b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Time")) {
                    this.f10794d = jVar.m0();
                    this.f10796f = true;
                    if (t02 > 0) {
                        this.f10792b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10796f) {
                    this.f10792b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10793c = (short) (this.f10793c + 1);
                if (this.f10792b == 0 || this.f10797g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10795e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10793c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Carritoartobs", d0.trim(this.f10798h));
        dVar.b("Time", d0.trim(this.f10794d));
    }

    public void setgxTv_SdtSDAgregarNota_Level_DetailSdt_Carritoartobs(String str) {
        this.f10791a = (byte) 0;
        this.f10798h = str;
    }

    public void setgxTv_SdtSDAgregarNota_Level_DetailSdt_Time(String str) {
        this.f10791a = (byte) 0;
        this.f10794d = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDAgregarNota_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Carritoartobs", this.f10798h);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Time", this.f10794d);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDAgregarNota_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDAgregarNota_Level_DetailSdt");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDAgregarNota_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDAgregarNota_Level_DetailSdt");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Carritoartobs", this.f10798h, false, false);
        AddObjectProperty("Time", this.f10794d, false, false);
    }
}
