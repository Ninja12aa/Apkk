package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTResponseMostrarSugenerencia extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f13688j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13689a;

    /* renamed from: b, reason: collision with root package name */
    protected short f13690b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13691c;

    /* renamed from: d, reason: collision with root package name */
    protected String f13692d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f13693e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f13694f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f13695g;

    /* renamed from: h, reason: collision with root package name */
    protected String f13696h;

    /* renamed from: i, reason: collision with root package name */
    protected String f13697i;

    public SdtSDTResponseMostrarSugenerencia() {
        this(new u0(SdtSDTResponseMostrarSugenerencia.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13688j.get(str);
    }

    public String getgxTv_SdtSDTResponseMostrarSugenerencia_Estatus() {
        return this.f13697i;
    }

    public boolean getgxTv_SdtSDTResponseMostrarSugenerencia_Isencendido() {
        return this.f13693e;
    }

    public String getgxTv_SdtSDTResponseMostrarSugenerencia_Msg() {
        return this.f13696h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13696h = "";
        this.f13689a = (byte) 1;
        this.f13697i = "";
        this.f13692d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13695g = false;
        this.f13692d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13691c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13692d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13690b = (short) 0;
                this.f13694f = false;
                if (d0.strcmp2(jVar.h0(), "msg")) {
                    this.f13696h = jVar.m0();
                    this.f13694f = true;
                    if (t02 > 0) {
                        this.f13690b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "isEncendido")) {
                    this.f13693e = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f13694f = true;
                    if (t02 > 0) {
                        this.f13690b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "estatus")) {
                    this.f13697i = jVar.m0();
                    this.f13694f = true;
                    if (t02 > 0) {
                        this.f13690b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13694f) {
                    this.f13690b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13691c = (short) (this.f13691c + 1);
                if (this.f13690b == 0 || this.f13695g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13692d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13691c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTResponseMostrarSugenerencia_Estatus(String str) {
        this.f13689a = (byte) 0;
        this.f13697i = str;
    }

    public void setgxTv_SdtSDTResponseMostrarSugenerencia_Isencendido(boolean z10) {
        this.f13689a = (byte) 0;
        this.f13693e = z10;
    }

    public void setgxTv_SdtSDTResponseMostrarSugenerencia_Msg(String str) {
        this.f13689a = (byte) 0;
        this.f13696h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTResponseMostrarSugenerencia";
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
        kVar.s("msg", this.f13696h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("isEncendido", d0.booltostr(this.f13693e));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("estatus", this.f13697i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTResponseMostrarSugenerencia(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTResponseMostrarSugenerencia");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTResponseMostrarSugenerencia(u0 u0Var) {
        super(u0Var, "SdtSDTResponseMostrarSugenerencia");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("msg", this.f13696h, false, false);
        AddObjectProperty("isEncendido", Boolean.valueOf(this.f13693e), false, false);
        AddObjectProperty("estatus", this.f13697i, false, false);
    }
}
