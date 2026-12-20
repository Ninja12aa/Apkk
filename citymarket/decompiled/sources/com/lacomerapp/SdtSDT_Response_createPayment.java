package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDT_Response_createPayment extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f14516j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f14517a;

    /* renamed from: b, reason: collision with root package name */
    protected short f14518b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14519c;

    /* renamed from: d, reason: collision with root package name */
    protected short f14520d;

    /* renamed from: e, reason: collision with root package name */
    protected String f14521e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f14522f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f14523g;

    /* renamed from: h, reason: collision with root package name */
    protected String f14524h;

    /* renamed from: i, reason: collision with root package name */
    protected String f14525i;

    public SdtSDT_Response_createPayment() {
        this(new u0(SdtSDT_Response_createPayment.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f14516j.get(str);
    }

    public short getgxTv_SdtSDT_Response_createPayment_Responsecode() {
        return this.f14518b;
    }

    public String getgxTv_SdtSDT_Response_createPayment_Responsemessage() {
        return this.f14524h;
    }

    public String getgxTv_SdtSDT_Response_createPayment_Transaccionid() {
        return this.f14525i;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f14523g = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14517a = (byte) 1;
        this.f14524h = "";
        this.f14525i = "";
        this.f14521e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14523g = false;
        this.f14521e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14520d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14521e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14519c = (short) 0;
                this.f14522f = false;
                if (d0.strcmp2(jVar.h0(), "responseCode")) {
                    this.f14518b = (short) getnumericvalue(jVar.m0());
                    this.f14522f = true;
                    if (t02 > 0) {
                        this.f14519c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "responseMessage")) {
                    this.f14524h = jVar.m0();
                    this.f14522f = true;
                    if (t02 > 0) {
                        this.f14519c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "transaccionId")) {
                    this.f14525i = jVar.m0();
                    this.f14522f = true;
                    if (t02 > 0) {
                        this.f14519c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14522f) {
                    this.f14519c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14520d = (short) (this.f14520d + 1);
                if (this.f14519c == 0 || this.f14523g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14521e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14520d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDT_Response_createPayment_Responsecode(short s10) {
        this.f14517a = (byte) 0;
        this.f14518b = s10;
    }

    public void setgxTv_SdtSDT_Response_createPayment_Responsemessage(String str) {
        this.f14517a = (byte) 0;
        this.f14524h = str;
    }

    public void setgxTv_SdtSDT_Response_createPayment_Transaccionid(String str) {
        this.f14517a = (byte) 0;
        this.f14525i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDT_Response_createPayment";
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
        kVar.s("responseCode", d0.trim(d0.str(this.f14518b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("responseMessage", this.f14524h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("transaccionId", this.f14525i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDT_Response_createPayment(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDT_Response_createPayment");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDT_Response_createPayment(u0 u0Var) {
        super(u0Var, "SdtSDT_Response_createPayment");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("responseCode", Short.valueOf(this.f14518b), false, false);
        AddObjectProperty("responseMessage", this.f14524h, false, false);
        AddObjectProperty("transaccionId", this.f14525i, false, false);
    }
}
