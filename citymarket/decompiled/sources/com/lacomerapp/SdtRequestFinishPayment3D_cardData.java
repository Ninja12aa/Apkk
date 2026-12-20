package com.lacomerapp;

import com.google.android.gms.common.Scopes;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtRequestFinishPayment3D_cardData extends com.genexus.xml.c {

    /* renamed from: o, reason: collision with root package name */
    private static HashMap f10122o = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10123a;

    /* renamed from: b, reason: collision with root package name */
    protected short f10124b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10125c;

    /* renamed from: d, reason: collision with root package name */
    protected String f10126d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f10127e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f10128f;

    /* renamed from: g, reason: collision with root package name */
    protected String f10129g;

    /* renamed from: h, reason: collision with root package name */
    protected String f10130h;

    /* renamed from: i, reason: collision with root package name */
    protected String f10131i;

    /* renamed from: j, reason: collision with root package name */
    protected String f10132j;

    /* renamed from: k, reason: collision with root package name */
    protected String f10133k;

    /* renamed from: l, reason: collision with root package name */
    protected String f10134l;

    /* renamed from: m, reason: collision with root package name */
    protected String f10135m;

    /* renamed from: n, reason: collision with root package name */
    protected String f10136n;

    public SdtRequestFinishPayment3D_cardData() {
        this(new u0(SdtRequestFinishPayment3D_cardData.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10122o.get(str);
    }

    public String getgxTv_SdtRequestFinishPayment3D_cardData_Email() {
        return this.f10136n;
    }

    public String getgxTv_SdtRequestFinishPayment3D_cardData_Months() {
        return this.f10133k;
    }

    public String getgxTv_SdtRequestFinishPayment3D_cardData_Nameoncard() {
        return this.f10132j;
    }

    public String getgxTv_SdtRequestFinishPayment3D_cardData_Phone() {
        return this.f10135m;
    }

    public String getgxTv_SdtRequestFinishPayment3D_cardData_Plan() {
        return this.f10134l;
    }

    public String getgxTv_SdtRequestFinishPayment3D_cardData_Securitycode() {
        return this.f10131i;
    }

    public String getgxTv_SdtRequestFinishPayment3D_cardData_Token() {
        return this.f10129g;
    }

    public String getgxTv_SdtRequestFinishPayment3D_cardData_Type() {
        return this.f10130h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10129g = "";
        this.f10123a = (byte) 1;
        this.f10130h = "";
        this.f10131i = "";
        this.f10132j = "";
        this.f10133k = "";
        this.f10134l = "";
        this.f10135m = "";
        this.f10136n = "";
        this.f10126d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10128f = false;
        this.f10126d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10125c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10126d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10124b = (short) 0;
                this.f10127e = false;
                if (d0.strcmp2(jVar.h0(), "token")) {
                    this.f10129g = jVar.m0();
                    this.f10127e = true;
                    if (t02 > 0) {
                        this.f10124b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "type")) {
                    this.f10130h = jVar.m0();
                    this.f10127e = true;
                    if (t02 > 0) {
                        this.f10124b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "securityCode")) {
                    this.f10131i = jVar.m0();
                    this.f10127e = true;
                    if (t02 > 0) {
                        this.f10124b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "nameOnCard")) {
                    this.f10132j = jVar.m0();
                    this.f10127e = true;
                    if (t02 > 0) {
                        this.f10124b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "months")) {
                    this.f10133k = jVar.m0();
                    this.f10127e = true;
                    if (t02 > 0) {
                        this.f10124b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "plan")) {
                    this.f10134l = jVar.m0();
                    this.f10127e = true;
                    if (t02 > 0) {
                        this.f10124b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "phone")) {
                    this.f10135m = jVar.m0();
                    this.f10127e = true;
                    if (t02 > 0) {
                        this.f10124b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), Scopes.EMAIL)) {
                    this.f10136n = jVar.m0();
                    this.f10127e = true;
                    if (t02 > 0) {
                        this.f10124b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10127e) {
                    this.f10124b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10125c = (short) (this.f10125c + 1);
                if (this.f10124b == 0 || this.f10128f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10126d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10125c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtRequestFinishPayment3D_cardData_Email(String str) {
        this.f10123a = (byte) 0;
        this.f10136n = str;
    }

    public void setgxTv_SdtRequestFinishPayment3D_cardData_Months(String str) {
        this.f10123a = (byte) 0;
        this.f10133k = str;
    }

    public void setgxTv_SdtRequestFinishPayment3D_cardData_Nameoncard(String str) {
        this.f10123a = (byte) 0;
        this.f10132j = str;
    }

    public void setgxTv_SdtRequestFinishPayment3D_cardData_Phone(String str) {
        this.f10123a = (byte) 0;
        this.f10135m = str;
    }

    public void setgxTv_SdtRequestFinishPayment3D_cardData_Plan(String str) {
        this.f10123a = (byte) 0;
        this.f10134l = str;
    }

    public void setgxTv_SdtRequestFinishPayment3D_cardData_Securitycode(String str) {
        this.f10123a = (byte) 0;
        this.f10131i = str;
    }

    public void setgxTv_SdtRequestFinishPayment3D_cardData_Token(String str) {
        this.f10123a = (byte) 0;
        this.f10129g = str;
    }

    public void setgxTv_SdtRequestFinishPayment3D_cardData_Type(String str) {
        this.f10123a = (byte) 0;
        this.f10130h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtRequestFinishPayment3D_cardData(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtRequestFinishPayment3D_cardData");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "RequestFinishPayment3D.cardData";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("token", this.f10129g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("type", this.f10130h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("securityCode", this.f10131i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("nameOnCard", this.f10132j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("months", this.f10133k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("plan", this.f10134l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("phone", this.f10135m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s(Scopes.EMAIL, this.f10136n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtRequestFinishPayment3D_cardData(u0 u0Var) {
        super(u0Var, "SdtRequestFinishPayment3D_cardData");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("token", this.f10129g, false, false);
        AddObjectProperty("type", this.f10130h, false, false);
        AddObjectProperty("securityCode", this.f10131i, false, false);
        AddObjectProperty("nameOnCard", this.f10132j, false, false);
        AddObjectProperty("months", this.f10133k, false, false);
        AddObjectProperty("plan", this.f10134l, false, false);
        AddObjectProperty("phone", this.f10135m, false, false);
        AddObjectProperty(Scopes.EMAIL, this.f10136n, false, false);
    }
}
