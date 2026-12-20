package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSuccAlternas_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: m, reason: collision with root package name */
    private static HashMap f15233m = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15234a;

    /* renamed from: b, reason: collision with root package name */
    protected short f15235b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15236c;

    /* renamed from: d, reason: collision with root package name */
    protected int f15237d;

    /* renamed from: e, reason: collision with root package name */
    protected String f15238e;

    /* renamed from: f, reason: collision with root package name */
    protected String f15239f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f15240g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f15241h;

    /* renamed from: i, reason: collision with root package name */
    protected String f15242i;

    /* renamed from: j, reason: collision with root package name */
    protected String f15243j;

    /* renamed from: k, reason: collision with root package name */
    protected String f15244k;

    /* renamed from: l, reason: collision with root package name */
    protected h2.p f15245l;

    public SdtSuccAlternas_Level_DetailSdt() {
        this(new u0(SdtSuccAlternas_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15233m.get(str);
    }

    public String getgxTv_SdtSuccAlternas_Level_DetailSdt_Formato() {
        return this.f15243j;
    }

    public String getgxTv_SdtSuccAlternas_Level_DetailSdt_Gxprops_succselectalternas() {
        return this.f15238e;
    }

    public String getgxTv_SdtSuccAlternas_Level_DetailSdt_Pantallaorigen() {
        return this.f15242i;
    }

    public h2.p getgxTv_SdtSuccAlternas_Level_DetailSdt_Succselectalternas() {
        if (this.f15245l == null) {
            this.f15245l = new h2.p(SdtSuccSelectAlternas_succAlternasVO.class, "succAlternasVO", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f15234a = (byte) 0;
        return this.f15245l;
    }

    public boolean getgxTv_SdtSuccAlternas_Level_DetailSdt_Succselectalternas_IsNull() {
        return this.f15245l == null;
    }

    public String getgxTv_SdtSuccAlternas_Level_DetailSdt_Token() {
        return this.f15244k;
    }

    public int getgxTv_SdtSuccAlternas_Level_DetailSdt_Totalarticulos() {
        return this.f15237d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f15241h = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15238e = "";
        this.f15234a = (byte) 1;
        this.f15242i = "";
        this.f15243j = "";
        this.f15244k = "";
        this.f15239f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15241h = false;
        this.f15239f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15236c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15239f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15235b = (short) 0;
                this.f15240g = false;
                if (d0.strcmp2(jVar.h0(), "Gxprops_succselectalternas")) {
                    this.f15238e = jVar.m0();
                    this.f15240g = true;
                    if (t02 > 0) {
                        this.f15235b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Succselectalternas")) {
                    if (this.f15245l == null) {
                        this.f15245l = new h2.p(SdtSuccSelectAlternas_succAlternasVO.class, "succAlternasVO", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f15245l.S(jVar, "Succselectalternas");
                    }
                    this.f15240g = true;
                    if (t02 > 0) {
                        this.f15235b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Succselectalternas")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Pantallaorigen")) {
                    this.f15242i = jVar.m0();
                    this.f15240g = true;
                    if (t02 > 0) {
                        this.f15235b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f15237d = (int) getnumericvalue(jVar.m0());
                    this.f15240g = true;
                    if (t02 > 0) {
                        this.f15235b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formato")) {
                    this.f15243j = jVar.m0();
                    this.f15240g = true;
                    if (t02 > 0) {
                        this.f15235b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Token")) {
                    this.f15244k = jVar.m0();
                    this.f15240g = true;
                    if (t02 > 0) {
                        this.f15235b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15240g) {
                    this.f15235b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15236c = (short) (this.f15236c + 1);
                if (this.f15235b == 0 || this.f15241h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15239f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15236c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Gxprops_succselectalternas", d0.trim(this.f15238e));
        b2.e f10 = b2.a.f5233a.f();
        if (this.f15245l != null) {
            for (int i10 = 0; i10 < this.f15245l.size(); i10++) {
                SdtSuccSelectAlternas_succAlternasVO sdtSuccSelectAlternas_succAlternasVO = (SdtSuccSelectAlternas_succAlternasVO) this.f15245l.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SuccSelectAlternas.succAlternasVO", dVar, f10);
                sdtSuccSelectAlternas_succAlternasVO.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Succselectalternas", f10);
        dVar.b("Pantallaorigen", d0.trim(this.f15242i));
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f15237d, 8, 0)));
        dVar.b("Formato", d0.trim(this.f15243j));
        dVar.b("Token", d0.trim(this.f15244k));
    }

    public void setgxTv_SdtSuccAlternas_Level_DetailSdt_Formato(String str) {
        this.f15234a = (byte) 0;
        this.f15243j = str;
    }

    public void setgxTv_SdtSuccAlternas_Level_DetailSdt_Gxprops_succselectalternas(String str) {
        this.f15234a = (byte) 0;
        this.f15238e = str;
    }

    public void setgxTv_SdtSuccAlternas_Level_DetailSdt_Pantallaorigen(String str) {
        this.f15234a = (byte) 0;
        this.f15242i = str;
    }

    public void setgxTv_SdtSuccAlternas_Level_DetailSdt_Succselectalternas(h2.p pVar) {
        this.f15234a = (byte) 0;
        this.f15245l = pVar;
    }

    public void setgxTv_SdtSuccAlternas_Level_DetailSdt_Succselectalternas_SetNull() {
        this.f15245l = null;
    }

    public void setgxTv_SdtSuccAlternas_Level_DetailSdt_Token(String str) {
        this.f15234a = (byte) 0;
        this.f15244k = str;
    }

    public void setgxTv_SdtSuccAlternas_Level_DetailSdt_Totalarticulos(int i10) {
        this.f15234a = (byte) 0;
        this.f15237d = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SuccAlternas_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Gxprops_succselectalternas", this.f15238e);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        if (this.f15245l != null) {
            this.f15245l.e0(kVar, "Succselectalternas", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Pantallaorigen", this.f15242i);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f15237d, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formato", this.f15243j);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Token", this.f15244k);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSuccAlternas_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSuccAlternas_Level_DetailSdt");
        this.f15245l = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSuccAlternas_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSuccAlternas_Level_DetailSdt");
        this.f15245l = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Gxprops_succselectalternas", this.f15238e, false, false);
        h2.p pVar = this.f15245l;
        if (pVar != null) {
            AddObjectProperty("Succselectalternas", pVar, false, false);
        }
        AddObjectProperty("Pantallaorigen", this.f15242i, false, false);
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f15237d), false, false);
        AddObjectProperty("Formato", this.f15243j, false, false);
        AddObjectProperty("Token", this.f15244k, false, false);
    }
}
