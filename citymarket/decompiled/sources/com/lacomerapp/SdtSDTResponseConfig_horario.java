package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTResponseConfig_horario extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f13668j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13669a;

    /* renamed from: b, reason: collision with root package name */
    protected short f13670b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13671c;

    /* renamed from: d, reason: collision with root package name */
    protected String f13672d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f13673e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f13674f;

    /* renamed from: g, reason: collision with root package name */
    protected String f13675g;

    /* renamed from: h, reason: collision with root package name */
    protected String f13676h;

    /* renamed from: i, reason: collision with root package name */
    protected String f13677i;

    public SdtSDTResponseConfig_horario() {
        this(new u0(SdtSDTResponseConfig_horario.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13668j.get(str);
    }

    public String getgxTv_SdtSDTResponseConfig_horario_Fin() {
        return this.f13676h;
    }

    public String getgxTv_SdtSDTResponseConfig_horario_Hora() {
        return this.f13677i;
    }

    public String getgxTv_SdtSDTResponseConfig_horario_Inicio() {
        return this.f13675g;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13675g = "";
        this.f13669a = (byte) 1;
        this.f13676h = "";
        this.f13677i = "";
        this.f13672d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13674f = false;
        this.f13672d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13671c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13672d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13670b = (short) 0;
                this.f13673e = false;
                if (d0.strcmp2(jVar.h0(), "inicio")) {
                    this.f13675g = jVar.m0();
                    this.f13673e = true;
                    if (t02 > 0) {
                        this.f13670b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "fin")) {
                    this.f13676h = jVar.m0();
                    this.f13673e = true;
                    if (t02 > 0) {
                        this.f13670b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "hora")) {
                    this.f13677i = jVar.m0();
                    this.f13673e = true;
                    if (t02 > 0) {
                        this.f13670b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13673e) {
                    this.f13670b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13671c = (short) (this.f13671c + 1);
                if (this.f13670b == 0 || this.f13674f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13672d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13671c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTResponseConfig_horario_Fin(String str) {
        this.f13669a = (byte) 0;
        this.f13676h = str;
    }

    public void setgxTv_SdtSDTResponseConfig_horario_Hora(String str) {
        this.f13669a = (byte) 0;
        this.f13677i = str;
    }

    public void setgxTv_SdtSDTResponseConfig_horario_Inicio(String str) {
        this.f13669a = (byte) 0;
        this.f13675g = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtSDTResponseConfig_horario(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTResponseConfig_horario");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTResponseConfig.horario";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("inicio", this.f13675g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("fin", this.f13676h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("hora", this.f13677i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTResponseConfig_horario(u0 u0Var) {
        super(u0Var, "SdtSDTResponseConfig_horario");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("inicio", this.f13675g, false, false);
        AddObjectProperty("fin", this.f13676h, false, false);
        AddObjectProperty("hora", this.f13677i, false, false);
    }
}
