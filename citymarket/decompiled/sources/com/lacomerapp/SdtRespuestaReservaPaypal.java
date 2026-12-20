package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtRespuestaReservaPaypal extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f10646k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10647a;

    /* renamed from: b, reason: collision with root package name */
    protected short f10648b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10649c;

    /* renamed from: d, reason: collision with root package name */
    protected short f10650d;

    /* renamed from: e, reason: collision with root package name */
    protected String f10651e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f10652f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f10653g;

    /* renamed from: h, reason: collision with root package name */
    protected String f10654h;

    /* renamed from: i, reason: collision with root package name */
    protected String f10655i;

    /* renamed from: j, reason: collision with root package name */
    protected String f10656j;

    public SdtRespuestaReservaPaypal() {
        this(new u0(SdtRespuestaReservaPaypal.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10646k.get(str);
    }

    public String getgxTv_SdtRespuestaReservaPaypal_Id() {
        return this.f10656j;
    }

    public short getgxTv_SdtRespuestaReservaPaypal_Responsecode() {
        return this.f10648b;
    }

    public String getgxTv_SdtRespuestaReservaPaypal_Responsemessage() {
        return this.f10654h;
    }

    public String getgxTv_SdtRespuestaReservaPaypal_Transaccionid() {
        return this.f10655i;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f10653g = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10647a = (byte) 1;
        this.f10654h = "";
        this.f10655i = "";
        this.f10656j = "";
        this.f10651e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10653g = false;
        this.f10651e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10650d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10651e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10649c = (short) 0;
                this.f10652f = false;
                if (d0.strcmp2(jVar.h0(), "responseCode")) {
                    this.f10648b = (short) getnumericvalue(jVar.m0());
                    this.f10652f = true;
                    if (t02 > 0) {
                        this.f10649c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "responseMessage")) {
                    this.f10654h = jVar.m0();
                    this.f10652f = true;
                    if (t02 > 0) {
                        this.f10649c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "transaccionId")) {
                    this.f10655i = jVar.m0();
                    this.f10652f = true;
                    if (t02 > 0) {
                        this.f10649c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "id")) {
                    this.f10656j = jVar.m0();
                    this.f10652f = true;
                    if (t02 > 0) {
                        this.f10649c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10652f) {
                    this.f10649c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10650d = (short) (this.f10650d + 1);
                if (this.f10649c == 0 || this.f10653g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10651e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10650d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtRespuestaReservaPaypal_Id(String str) {
        this.f10647a = (byte) 0;
        this.f10656j = str;
    }

    public void setgxTv_SdtRespuestaReservaPaypal_Responsecode(short s10) {
        this.f10647a = (byte) 0;
        this.f10648b = s10;
    }

    public void setgxTv_SdtRespuestaReservaPaypal_Responsemessage(String str) {
        this.f10647a = (byte) 0;
        this.f10654h = str;
    }

    public void setgxTv_SdtRespuestaReservaPaypal_Transaccionid(String str) {
        this.f10647a = (byte) 0;
        this.f10655i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "RespuestaReservaPaypal";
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
        kVar.s("responseCode", d0.trim(d0.str(this.f10648b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("responseMessage", this.f10654h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("transaccionId", this.f10655i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("id", this.f10656j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtRespuestaReservaPaypal(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtRespuestaReservaPaypal");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtRespuestaReservaPaypal(u0 u0Var) {
        super(u0Var, "SdtRespuestaReservaPaypal");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("responseCode", Short.valueOf(this.f10648b), false, false);
        AddObjectProperty("responseMessage", this.f10654h, false, false);
        AddObjectProperty("transaccionId", this.f10655i, false, false);
        AddObjectProperty("id", this.f10656j, false, false);
    }
}
