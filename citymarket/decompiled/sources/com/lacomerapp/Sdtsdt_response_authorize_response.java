package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsdt_response_authorize_response extends com.genexus.xml.c {

    /* renamed from: m, reason: collision with root package name */
    private static HashMap f16953m = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16954a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f16955b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16956c;

    /* renamed from: d, reason: collision with root package name */
    protected short f16957d;

    /* renamed from: e, reason: collision with root package name */
    protected String f16958e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f16959f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f16960g;

    /* renamed from: h, reason: collision with root package name */
    protected String f16961h;

    /* renamed from: i, reason: collision with root package name */
    protected String f16962i;

    /* renamed from: j, reason: collision with root package name */
    protected String f16963j;

    /* renamed from: k, reason: collision with root package name */
    protected String f16964k;

    /* renamed from: l, reason: collision with root package name */
    protected Sdtsdt_response_authorize_response_cardSecurityCode f16965l;

    public Sdtsdt_response_authorize_response() {
        this(new u0(Sdtsdt_response_authorize_response.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16953m.get(str);
    }

    public String getgxTv_Sdtsdt_response_authorize_response_Acquirercode() {
        return this.f16961h;
    }

    public String getgxTv_Sdtsdt_response_authorize_response_Acquirermessage() {
        return this.f16962i;
    }

    public Sdtsdt_response_authorize_response_cardSecurityCode getgxTv_Sdtsdt_response_authorize_response_Cardsecuritycode() {
        if (this.f16965l == null) {
            this.f16965l = new Sdtsdt_response_authorize_response_cardSecurityCode(this.remoteHandle, this.context);
        }
        this.f16955b = (byte) 0;
        this.f16954a = (byte) 0;
        return this.f16965l;
    }

    public boolean getgxTv_Sdtsdt_response_authorize_response_Cardsecuritycode_IsNull() {
        return this.f16965l == null;
    }

    public byte getgxTv_Sdtsdt_response_authorize_response_Cardsecuritycode_N() {
        return this.f16955b;
    }

    public String getgxTv_Sdtsdt_response_authorize_response_Gatewaycode() {
        return this.f16963j;
    }

    public String getgxTv_Sdtsdt_response_authorize_response_Gatewayrecommendation() {
        return this.f16964k;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16961h = "";
        this.f16954a = (byte) 1;
        this.f16962i = "";
        this.f16955b = (byte) 1;
        this.f16963j = "";
        this.f16964k = "";
        this.f16958e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16960g = false;
        this.f16958e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16957d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16958e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16956c = (short) 0;
                this.f16959f = false;
                if (d0.strcmp2(jVar.h0(), "acquirerCode")) {
                    this.f16961h = jVar.m0();
                    this.f16959f = true;
                    if (t02 > 0) {
                        this.f16956c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "acquirerMessage")) {
                    this.f16962i = jVar.m0();
                    this.f16959f = true;
                    if (t02 > 0) {
                        this.f16956c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "cardSecurityCode")) {
                    if (this.f16965l == null) {
                        this.f16965l = new Sdtsdt_response_authorize_response_cardSecurityCode(this.remoteHandle, this.context);
                    }
                    short readxml = this.f16965l.readxml(jVar, "cardSecurityCode");
                    this.f16959f = true;
                    if (readxml > 0) {
                        this.f16956c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "gatewayCode")) {
                    this.f16963j = jVar.m0();
                    this.f16959f = true;
                    if (t02 > 0) {
                        this.f16956c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "gatewayRecommendation")) {
                    this.f16964k = jVar.m0();
                    this.f16959f = true;
                    if (t02 > 0) {
                        this.f16956c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16959f) {
                    this.f16956c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16957d = (short) (this.f16957d + 1);
                if (this.f16956c == 0 || this.f16960g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16958e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16957d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("acquirerCode", d0.trim(this.f16961h));
        dVar.b("acquirerMessage", d0.trim(this.f16962i));
        b2.d j10 = b2.a.f5233a.j("", "sdt_response_authorize.response.cardSecurityCode", dVar);
        Sdtsdt_response_authorize_response_cardSecurityCode sdtsdt_response_authorize_response_cardSecurityCode = this.f16965l;
        if (sdtsdt_response_authorize_response_cardSecurityCode != null) {
            sdtsdt_response_authorize_response_cardSecurityCode.sdttoentity(j10);
        }
        dVar.b("cardSecurityCode", j10);
        dVar.b("gatewayCode", d0.trim(this.f16963j));
        dVar.b("gatewayRecommendation", d0.trim(this.f16964k));
    }

    public void setgxTv_Sdtsdt_response_authorize_response_Acquirercode(String str) {
        this.f16954a = (byte) 0;
        this.f16961h = str;
    }

    public void setgxTv_Sdtsdt_response_authorize_response_Acquirermessage(String str) {
        this.f16954a = (byte) 0;
        this.f16962i = str;
    }

    public void setgxTv_Sdtsdt_response_authorize_response_Cardsecuritycode(Sdtsdt_response_authorize_response_cardSecurityCode sdtsdt_response_authorize_response_cardSecurityCode) {
        this.f16955b = (byte) 0;
        this.f16954a = (byte) 0;
        this.f16965l = sdtsdt_response_authorize_response_cardSecurityCode;
    }

    public void setgxTv_Sdtsdt_response_authorize_response_Cardsecuritycode_SetNull() {
        this.f16955b = (byte) 1;
        this.f16965l = null;
    }

    public void setgxTv_Sdtsdt_response_authorize_response_Gatewaycode(String str) {
        this.f16954a = (byte) 0;
        this.f16963j = str;
    }

    public void setgxTv_Sdtsdt_response_authorize_response_Gatewayrecommendation(String str) {
        this.f16954a = (byte) 0;
        this.f16964k = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public Sdtsdt_response_authorize_response(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsdt_response_authorize_response");
        this.f16965l = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdt_response_authorize.response";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("acquirerCode", this.f16961h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("acquirerMessage", this.f16962i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f16965l != null) {
            this.f16965l.writexml(kVar, "cardSecurityCode", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.s("gatewayCode", this.f16963j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("gatewayRecommendation", this.f16964k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public Sdtsdt_response_authorize_response(u0 u0Var) {
        super(u0Var, "Sdtsdt_response_authorize_response");
        this.f16965l = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("acquirerCode", this.f16961h, false, false);
        AddObjectProperty("acquirerMessage", this.f16962i, false, false);
        Sdtsdt_response_authorize_response_cardSecurityCode sdtsdt_response_authorize_response_cardSecurityCode = this.f16965l;
        if (sdtsdt_response_authorize_response_cardSecurityCode != null) {
            AddObjectProperty("cardSecurityCode", sdtsdt_response_authorize_response_cardSecurityCode, false, false);
        }
        AddObjectProperty("gatewayCode", this.f16963j, false, false);
        AddObjectProperty("gatewayRecommendation", this.f16964k, false, false);
    }
}
