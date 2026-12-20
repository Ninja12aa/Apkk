package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtRespuestaValidaTarjeta extends com.genexus.xml.c {

    /* renamed from: h, reason: collision with root package name */
    private static HashMap f10704h = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10705a;

    /* renamed from: b, reason: collision with root package name */
    protected short f10706b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10707c;

    /* renamed from: d, reason: collision with root package name */
    protected String f10708d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f10709e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f10710f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f10711g;

    public SdtRespuestaValidaTarjeta() {
        this(new u0(SdtRespuestaValidaTarjeta.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10704h.get(str);
    }

    public boolean getgxTv_SdtRespuestaValidaTarjeta_Isvalid() {
        return this.f10709e;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10705a = (byte) 1;
        this.f10708d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10711g = false;
        this.f10708d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10707c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10708d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10706b = (short) 0;
                this.f10710f = false;
                if (d0.strcmp2(jVar.h0(), "isValid")) {
                    this.f10709e = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f10710f = true;
                    if (t02 > 0) {
                        this.f10706b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10710f) {
                    this.f10706b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10707c = (short) (this.f10707c + 1);
                if (this.f10706b == 0 || this.f10711g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10708d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10707c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtRespuestaValidaTarjeta_Isvalid(boolean z10) {
        this.f10705a = (byte) 0;
        this.f10709e = z10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "RespuestaValidaTarjeta";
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
        kVar.s("isValid", d0.booltostr(this.f10709e));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtRespuestaValidaTarjeta(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtRespuestaValidaTarjeta");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtRespuestaValidaTarjeta(u0 u0Var) {
        super(u0Var, "SdtRespuestaValidaTarjeta");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("isValid", Boolean.valueOf(this.f10709e), false, false);
    }
}
