package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtResponseFinishPayment3DS_gatewayResponse_transaction_acquirer extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f10496j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10497a;

    /* renamed from: b, reason: collision with root package name */
    protected short f10498b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10499c;

    /* renamed from: d, reason: collision with root package name */
    protected String f10500d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f10501e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f10502f;

    /* renamed from: g, reason: collision with root package name */
    protected String f10503g;

    /* renamed from: h, reason: collision with root package name */
    protected String f10504h;

    /* renamed from: i, reason: collision with root package name */
    protected String f10505i;

    public SdtResponseFinishPayment3DS_gatewayResponse_transaction_acquirer() {
        this(new u0(SdtResponseFinishPayment3DS_gatewayResponse_transaction_acquirer.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10496j.get(str);
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_transaction_acquirer_Batch() {
        return this.f10503g;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_transaction_acquirer_Id() {
        return this.f10504h;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_transaction_acquirer_Merchantid() {
        return this.f10505i;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10503g = "";
        this.f10497a = (byte) 1;
        this.f10504h = "";
        this.f10505i = "";
        this.f10500d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10502f = false;
        this.f10500d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10499c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10500d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10498b = (short) 0;
                this.f10501e = false;
                if (d0.strcmp2(jVar.h0(), "batch")) {
                    this.f10503g = jVar.m0();
                    this.f10501e = true;
                    if (t02 > 0) {
                        this.f10498b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "id")) {
                    this.f10504h = jVar.m0();
                    this.f10501e = true;
                    if (t02 > 0) {
                        this.f10498b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "merchantId")) {
                    this.f10505i = jVar.m0();
                    this.f10501e = true;
                    if (t02 > 0) {
                        this.f10498b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10501e) {
                    this.f10498b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10499c = (short) (this.f10499c + 1);
                if (this.f10498b == 0 || this.f10502f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10500d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10499c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_transaction_acquirer_Batch(String str) {
        this.f10497a = (byte) 0;
        this.f10503g = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_transaction_acquirer_Id(String str) {
        this.f10497a = (byte) 0;
        this.f10504h = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_transaction_acquirer_Merchantid(String str) {
        this.f10497a = (byte) 0;
        this.f10505i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_transaction_acquirer(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtResponseFinishPayment3DS_gatewayResponse_transaction_acquirer");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "ResponseFinishPayment3DS.gatewayResponse.transaction.acquirer";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("batch", this.f10503g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("id", this.f10504h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("merchantId", this.f10505i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_transaction_acquirer(u0 u0Var) {
        super(u0Var, "SdtResponseFinishPayment3DS_gatewayResponse_transaction_acquirer");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("batch", this.f10503g, false, false);
        AddObjectProperty("id", this.f10504h, false, false);
        AddObjectProperty("merchantId", this.f10505i, false, false);
    }
}
