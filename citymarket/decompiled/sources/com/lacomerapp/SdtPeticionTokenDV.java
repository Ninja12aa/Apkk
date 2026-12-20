package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtPeticionTokenDV extends com.genexus.xml.c {

    /* renamed from: l, reason: collision with root package name */
    private static HashMap f10023l = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10024a;

    /* renamed from: b, reason: collision with root package name */
    protected short f10025b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10026c;

    /* renamed from: d, reason: collision with root package name */
    protected short f10027d;

    /* renamed from: e, reason: collision with root package name */
    protected String f10028e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f10029f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f10030g;

    /* renamed from: h, reason: collision with root package name */
    protected String f10031h;

    /* renamed from: i, reason: collision with root package name */
    protected String f10032i;

    /* renamed from: j, reason: collision with root package name */
    protected String f10033j;

    /* renamed from: k, reason: collision with root package name */
    protected String f10034k;

    public SdtPeticionTokenDV() {
        this(new u0(SdtPeticionTokenDV.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10023l.get(str);
    }

    public String getgxTv_SdtPeticionTokenDV_Iddispositivo() {
        return this.f10033j;
    }

    public String getgxTv_SdtPeticionTokenDV_Password() {
        return this.f10032i;
    }

    public String getgxTv_SdtPeticionTokenDV_Pem() {
        return this.f10034k;
    }

    public short getgxTv_SdtPeticionTokenDV_Tipoauth() {
        return this.f10025b;
    }

    public String getgxTv_SdtPeticionTokenDV_Usuario() {
        return this.f10031h;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f10030g = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10031h = "";
        this.f10024a = (byte) 1;
        this.f10032i = "";
        this.f10033j = "";
        this.f10034k = "";
        this.f10028e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10030g = false;
        this.f10028e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10027d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10028e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10026c = (short) 0;
                this.f10029f = false;
                if (d0.strcmp2(jVar.h0(), "usuario")) {
                    this.f10031h = jVar.m0();
                    this.f10029f = true;
                    if (t02 > 0) {
                        this.f10026c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "password")) {
                    this.f10032i = jVar.m0();
                    this.f10029f = true;
                    if (t02 > 0) {
                        this.f10026c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "idDispositivo")) {
                    this.f10033j = jVar.m0();
                    this.f10029f = true;
                    if (t02 > 0) {
                        this.f10026c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pem")) {
                    this.f10034k = jVar.m0();
                    this.f10029f = true;
                    if (t02 > 0) {
                        this.f10026c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipoAuth")) {
                    this.f10025b = (short) getnumericvalue(jVar.m0());
                    this.f10029f = true;
                    if (t02 > 0) {
                        this.f10026c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10029f) {
                    this.f10026c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10027d = (short) (this.f10027d + 1);
                if (this.f10026c == 0 || this.f10030g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10028e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10027d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtPeticionTokenDV_Iddispositivo(String str) {
        this.f10024a = (byte) 0;
        this.f10033j = str;
    }

    public void setgxTv_SdtPeticionTokenDV_Password(String str) {
        this.f10024a = (byte) 0;
        this.f10032i = str;
    }

    public void setgxTv_SdtPeticionTokenDV_Pem(String str) {
        this.f10024a = (byte) 0;
        this.f10034k = str;
    }

    public void setgxTv_SdtPeticionTokenDV_Tipoauth(short s10) {
        this.f10024a = (byte) 0;
        this.f10025b = s10;
    }

    public void setgxTv_SdtPeticionTokenDV_Usuario(String str) {
        this.f10024a = (byte) 0;
        this.f10031h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "PeticionTokenDV";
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
        kVar.s("usuario", this.f10031h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("password", this.f10032i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("idDispositivo", this.f10033j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Pem", this.f10034k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipoAuth", d0.trim(d0.str(this.f10025b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtPeticionTokenDV(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtPeticionTokenDV");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtPeticionTokenDV(u0 u0Var) {
        super(u0Var, "SdtPeticionTokenDV");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("usuario", this.f10031h, false, false);
        AddObjectProperty("password", this.f10032i, false, false);
        AddObjectProperty("idDispositivo", this.f10033j, false, false);
        AddObjectProperty("Pem", this.f10034k, false, false);
        AddObjectProperty("tipoAuth", Short.valueOf(this.f10025b), false, false);
    }
}
