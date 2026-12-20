package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTRequestMostrarSugerencia extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f13529j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13530a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f13531b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13532c;

    /* renamed from: d, reason: collision with root package name */
    protected short f13533d;

    /* renamed from: e, reason: collision with root package name */
    protected long f13534e;

    /* renamed from: f, reason: collision with root package name */
    protected String f13535f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f13536g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f13537h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f13538i;

    public SdtSDTRequestMostrarSugerencia() {
        this(new u0(SdtSDTRequestMostrarSugerencia.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13529j.get(str);
    }

    public long getgxTv_SdtSDTRequestMostrarSugerencia_Clieid() {
        return this.f13534e;
    }

    public boolean getgxTv_SdtSDTRequestMostrarSugerencia_Encender() {
        return this.f13536g;
    }

    public byte getgxTv_SdtSDTRequestMostrarSugerencia_Idtipooperacion() {
        return this.f13530a;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f13538i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13531b = (byte) 1;
        this.f13535f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13538i = false;
        this.f13535f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13533d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13535f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13532c = (short) 0;
                this.f13537h = false;
                if (d0.strcmp2(jVar.h0(), "idTipoOperacion")) {
                    this.f13530a = (byte) getnumericvalue(jVar.m0());
                    this.f13537h = true;
                    if (t02 > 0) {
                        this.f13532c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "clieId")) {
                    this.f13534e = getnumericvalue(jVar.m0());
                    this.f13537h = true;
                    if (t02 > 0) {
                        this.f13532c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "encender")) {
                    this.f13536g = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f13537h = true;
                    if (t02 > 0) {
                        this.f13532c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13537h) {
                    this.f13532c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13533d = (short) (this.f13533d + 1);
                if (this.f13532c == 0 || this.f13538i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13535f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13533d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTRequestMostrarSugerencia_Clieid(long j10) {
        this.f13531b = (byte) 0;
        this.f13534e = j10;
    }

    public void setgxTv_SdtSDTRequestMostrarSugerencia_Encender(boolean z10) {
        this.f13531b = (byte) 0;
        this.f13536g = z10;
    }

    public void setgxTv_SdtSDTRequestMostrarSugerencia_Idtipooperacion(byte b10) {
        this.f13531b = (byte) 0;
        this.f13530a = b10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTRequestMostrarSugerencia";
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
        kVar.s("idTipoOperacion", d0.trim(d0.str(this.f13530a, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("clieId", d0.trim(d0.str(this.f13534e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("encender", d0.booltostr(this.f13536g));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTRequestMostrarSugerencia(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTRequestMostrarSugerencia");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTRequestMostrarSugerencia(u0 u0Var) {
        super(u0Var, "SdtSDTRequestMostrarSugerencia");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("idTipoOperacion", Byte.valueOf(this.f13530a), false, false);
        AddObjectProperty("clieId", Long.valueOf(this.f13534e), false, false);
        AddObjectProperty("encender", Boolean.valueOf(this.f13536g), false, false);
    }
}
