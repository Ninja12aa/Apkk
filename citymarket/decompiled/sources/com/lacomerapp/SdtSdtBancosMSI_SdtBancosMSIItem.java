package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSdtBancosMSI_SdtBancosMSIItem extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f15039k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15040a;

    /* renamed from: b, reason: collision with root package name */
    protected short f15041b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15042c;

    /* renamed from: d, reason: collision with root package name */
    protected int f15043d;

    /* renamed from: e, reason: collision with root package name */
    protected String f15044e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f15045f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f15046g;

    /* renamed from: h, reason: collision with root package name */
    protected String f15047h;

    /* renamed from: i, reason: collision with root package name */
    protected String f15048i;

    /* renamed from: j, reason: collision with root package name */
    protected String f15049j;

    public SdtSdtBancosMSI_SdtBancosMSIItem() {
        this(new u0(SdtSdtBancosMSI_SdtBancosMSIItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15039k.get(str);
    }

    public int getgxTv_SdtSdtBancosMSI_SdtBancosMSIItem_Id() {
        return this.f15043d;
    }

    public String getgxTv_SdtSdtBancosMSI_SdtBancosMSIItem_Nombre() {
        return this.f15047h;
    }

    @k0
    public String getgxTv_SdtSdtBancosMSI_SdtBancosMSIItem_Selimage() {
        return this.f15049j;
    }

    public String getgxTv_SdtSdtBancosMSI_SdtBancosMSIItem_Selimage_gxi() {
        return this.f15048i;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f15046g = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15047h = "";
        this.f15040a = (byte) 1;
        this.f15049j = "";
        this.f15048i = "";
        this.f15044e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15046g = false;
        this.f15044e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15042c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15044e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15041b = (short) 0;
                this.f15045f = false;
                if (d0.strcmp2(jVar.h0(), "Nombre")) {
                    this.f15047h = jVar.m0();
                    this.f15045f = true;
                    if (t02 > 0) {
                        this.f15041b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Id")) {
                    this.f15043d = (int) getnumericvalue(jVar.m0());
                    this.f15045f = true;
                    if (t02 > 0) {
                        this.f15041b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SelImage")) {
                    this.f15049j = jVar.m0();
                    this.f15045f = true;
                    if (t02 > 0) {
                        this.f15041b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SelImage_GXI")) {
                    this.f15048i = jVar.m0();
                    this.f15045f = true;
                    if (t02 > 0) {
                        this.f15041b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15045f) {
                    this.f15041b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15042c = (short) (this.f15042c + 1);
                if (this.f15041b == 0 || this.f15046g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15044e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15042c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Nombre", d0.trim(this.f15047h));
        dVar.b("Id", d0.trim(d0.str(this.f15043d, 8, 0)));
        String str = this.f15049j;
        dVar.b("SelImage", (str == null || str.length() != 0) ? d0.trim(this.f15049j) : h2.r.b(this.f15048i));
    }

    public void setgxTv_SdtSdtBancosMSI_SdtBancosMSIItem_Id(int i10) {
        this.f15040a = (byte) 0;
        this.f15043d = i10;
    }

    public void setgxTv_SdtSdtBancosMSI_SdtBancosMSIItem_Nombre(String str) {
        this.f15040a = (byte) 0;
        this.f15047h = str;
    }

    public void setgxTv_SdtSdtBancosMSI_SdtBancosMSIItem_Selimage(String str) {
        this.f15040a = (byte) 0;
        this.f15049j = str;
    }

    public void setgxTv_SdtSdtBancosMSI_SdtBancosMSIItem_Selimage_gxi(String str) {
        this.f15040a = (byte) 0;
        this.f15048i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SdtBancosMSI.SdtBancosMSIItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Nombre", this.f15047h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Id", d0.trim(d0.str(this.f15043d, 8, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SelImage", this.f15049j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SelImage_GXI", this.f15048i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSdtBancosMSI_SdtBancosMSIItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSdtBancosMSI_SdtBancosMSIItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSdtBancosMSI_SdtBancosMSIItem(u0 u0Var) {
        super(u0Var, "SdtSdtBancosMSI_SdtBancosMSIItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Nombre", this.f15047h, false, false);
        AddObjectProperty("Id", Integer.valueOf(this.f15043d), false, false);
        AddObjectProperty("SelImage", this.f15049j, false, false);
        AddObjectProperty("SelImage_GXI", this.f15048i, false, false);
    }
}
