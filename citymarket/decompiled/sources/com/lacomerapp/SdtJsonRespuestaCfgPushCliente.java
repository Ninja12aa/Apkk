package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtJsonRespuestaCfgPushCliente extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f9695k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f9696a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f9697b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f9698c;

    /* renamed from: d, reason: collision with root package name */
    protected short f9699d;

    /* renamed from: e, reason: collision with root package name */
    protected short f9700e;

    /* renamed from: f, reason: collision with root package name */
    protected long f9701f;

    /* renamed from: g, reason: collision with root package name */
    protected String f9702g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f9703h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f9704i;

    /* renamed from: j, reason: collision with root package name */
    protected String f9705j;

    public SdtJsonRespuestaCfgPushCliente() {
        this(new u0(SdtJsonRespuestaCfgPushCliente.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f9695k.get(str);
    }

    public long getgxTv_SdtJsonRespuestaCfgPushCliente_Clieid() {
        return this.f9701f;
    }

    public byte getgxTv_SdtJsonRespuestaCfgPushCliente_Estatus() {
        return this.f9696a;
    }

    public String getgxTv_SdtJsonRespuestaCfgPushCliente_Mensaje() {
        return this.f9705j;
    }

    public byte getgxTv_SdtJsonRespuestaCfgPushCliente_Pushnotiest() {
        return this.f9698c;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f9704i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f9697b = (byte) 1;
        this.f9705j = "";
        this.f9702g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f9704i = false;
        this.f9702g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f9700e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f9702g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f9699d = (short) 0;
                this.f9703h = false;
                if (d0.strcmp2(jVar.h0(), "estatus")) {
                    this.f9696a = (byte) getnumericvalue(jVar.m0());
                    this.f9703h = true;
                    if (t02 > 0) {
                        this.f9699d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "mensaje")) {
                    this.f9705j = jVar.m0();
                    this.f9703h = true;
                    if (t02 > 0) {
                        this.f9699d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "clieId")) {
                    this.f9701f = getnumericvalue(jVar.m0());
                    this.f9703h = true;
                    if (t02 > 0) {
                        this.f9699d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pushNotiEst")) {
                    this.f9698c = (byte) getnumericvalue(jVar.m0());
                    this.f9703h = true;
                    if (t02 > 0) {
                        this.f9699d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f9703h) {
                    this.f9699d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f9700e = (short) (this.f9700e + 1);
                if (this.f9699d == 0 || this.f9704i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f9702g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f9700e * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtJsonRespuestaCfgPushCliente_Clieid(long j10) {
        this.f9697b = (byte) 0;
        this.f9701f = j10;
    }

    public void setgxTv_SdtJsonRespuestaCfgPushCliente_Estatus(byte b10) {
        this.f9697b = (byte) 0;
        this.f9696a = b10;
    }

    public void setgxTv_SdtJsonRespuestaCfgPushCliente_Mensaje(String str) {
        this.f9697b = (byte) 0;
        this.f9705j = str;
    }

    public void setgxTv_SdtJsonRespuestaCfgPushCliente_Pushnotiest(byte b10) {
        this.f9697b = (byte) 0;
        this.f9698c = b10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "JsonRespuestaCfgPushCliente";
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
        kVar.s("estatus", d0.trim(d0.str(this.f9696a, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("mensaje", this.f9705j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("clieId", d0.trim(d0.str(this.f9701f, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pushNotiEst", d0.trim(d0.str(this.f9698c, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtJsonRespuestaCfgPushCliente(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtJsonRespuestaCfgPushCliente");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtJsonRespuestaCfgPushCliente(u0 u0Var) {
        super(u0Var, "SdtJsonRespuestaCfgPushCliente");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("estatus", Byte.valueOf(this.f9696a), false, false);
        AddObjectProperty("mensaje", this.f9705j, false, false);
        AddObjectProperty("clieId", Long.valueOf(this.f9701f), false, false);
        AddObjectProperty("pushNotiEst", Byte.valueOf(this.f9698c), false, false);
    }
}
