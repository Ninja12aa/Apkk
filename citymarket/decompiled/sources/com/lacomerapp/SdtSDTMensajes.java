package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTMensajes extends com.genexus.xml.c {

    /* renamed from: p, reason: collision with root package name */
    private static HashMap f13099p = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13100a;

    /* renamed from: b, reason: collision with root package name */
    protected short f13101b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13102c;

    /* renamed from: d, reason: collision with root package name */
    protected String f13103d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f13104e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f13105f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f13106g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f13107h;

    /* renamed from: i, reason: collision with root package name */
    protected String f13108i;

    /* renamed from: j, reason: collision with root package name */
    protected String f13109j;

    /* renamed from: k, reason: collision with root package name */
    protected String f13110k;

    /* renamed from: l, reason: collision with root package name */
    protected String f13111l;

    /* renamed from: m, reason: collision with root package name */
    protected String f13112m;

    /* renamed from: n, reason: collision with root package name */
    protected String f13113n;

    /* renamed from: o, reason: collision with root package name */
    protected String f13114o;

    public SdtSDTMensajes() {
        this(new u0(SdtSDTMensajes.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13099p.get(str);
    }

    @k0
    public String getgxTv_SdtSDTMensajes_Icono() {
        return this.f13114o;
    }

    public String getgxTv_SdtSDTMensajes_Icono_gxi() {
        return this.f13108i;
    }

    public String getgxTv_SdtSDTMensajes_Mensaje() {
        return this.f13110k;
    }

    public boolean getgxTv_SdtSDTMensajes_Mostrarbotoncancelar() {
        return this.f13104e;
    }

    public boolean getgxTv_SdtSDTMensajes_Mostrarbotonconfirmar() {
        return this.f13105f;
    }

    public String getgxTv_SdtSDTMensajes_Respuesta() {
        return this.f13113n;
    }

    public String getgxTv_SdtSDTMensajes_Textobotoncancelar() {
        return this.f13112m;
    }

    public String getgxTv_SdtSDTMensajes_Textobotonconfirmar() {
        return this.f13111l;
    }

    public String getgxTv_SdtSDTMensajes_Titulo() {
        return this.f13109j;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13114o = "";
        this.f13100a = (byte) 1;
        this.f13108i = "";
        this.f13109j = "";
        this.f13110k = "";
        this.f13111l = "";
        this.f13112m = "";
        this.f13113n = "";
        this.f13103d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13107h = false;
        this.f13103d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13102c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13103d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13101b = (short) 0;
                this.f13106g = false;
                if (d0.strcmp2(jVar.h0(), "icono")) {
                    this.f13114o = jVar.m0();
                    this.f13106g = true;
                    if (t02 > 0) {
                        this.f13101b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "icono_GXI")) {
                    this.f13108i = jVar.m0();
                    this.f13106g = true;
                    if (t02 > 0) {
                        this.f13101b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.f13109j = jVar.m0();
                    this.f13106g = true;
                    if (t02 > 0) {
                        this.f13101b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Mensaje")) {
                    this.f13110k = jVar.m0();
                    this.f13106g = true;
                    if (t02 > 0) {
                        this.f13101b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "MostrarBotonCancelar")) {
                    this.f13104e = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f13106g = true;
                    if (t02 > 0) {
                        this.f13101b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "MostrarBotonConfirmar")) {
                    this.f13105f = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f13106g = true;
                    if (t02 > 0) {
                        this.f13101b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TextoBotonConfirmar")) {
                    this.f13111l = jVar.m0();
                    this.f13106g = true;
                    if (t02 > 0) {
                        this.f13101b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TextoBotonCancelar")) {
                    this.f13112m = jVar.m0();
                    this.f13106g = true;
                    if (t02 > 0) {
                        this.f13101b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Respuesta")) {
                    this.f13113n = jVar.m0();
                    this.f13106g = true;
                    if (t02 > 0) {
                        this.f13101b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13106g) {
                    this.f13101b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13102c = (short) (this.f13102c + 1);
                if (this.f13101b == 0 || this.f13107h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13103d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13102c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTMensajes_Icono(String str) {
        this.f13100a = (byte) 0;
        this.f13114o = str;
    }

    public void setgxTv_SdtSDTMensajes_Icono_gxi(String str) {
        this.f13100a = (byte) 0;
        this.f13108i = str;
    }

    public void setgxTv_SdtSDTMensajes_Mensaje(String str) {
        this.f13100a = (byte) 0;
        this.f13110k = str;
    }

    public void setgxTv_SdtSDTMensajes_Mostrarbotoncancelar(boolean z10) {
        this.f13100a = (byte) 0;
        this.f13104e = z10;
    }

    public void setgxTv_SdtSDTMensajes_Mostrarbotonconfirmar(boolean z10) {
        this.f13100a = (byte) 0;
        this.f13105f = z10;
    }

    public void setgxTv_SdtSDTMensajes_Respuesta(String str) {
        this.f13100a = (byte) 0;
        this.f13113n = str;
    }

    public void setgxTv_SdtSDTMensajes_Textobotoncancelar(String str) {
        this.f13100a = (byte) 0;
        this.f13112m = str;
    }

    public void setgxTv_SdtSDTMensajes_Textobotonconfirmar(String str) {
        this.f13100a = (byte) 0;
        this.f13111l = str;
    }

    public void setgxTv_SdtSDTMensajes_Titulo(String str) {
        this.f13100a = (byte) 0;
        this.f13109j = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTMensajes";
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
        kVar.s("icono", this.f13114o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("icono_GXI", this.f13108i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Titulo", this.f13109j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Mensaje", this.f13110k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("MostrarBotonCancelar", d0.booltostr(this.f13104e));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("MostrarBotonConfirmar", d0.booltostr(this.f13105f));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("TextoBotonConfirmar", this.f13111l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("TextoBotonCancelar", this.f13112m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Respuesta", this.f13113n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTMensajes(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTMensajes");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTMensajes(u0 u0Var) {
        super(u0Var, "SdtSDTMensajes");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("icono", this.f13114o, false, false);
        AddObjectProperty("icono_GXI", this.f13108i, false, false);
        AddObjectProperty("Titulo", this.f13109j, false, false);
        AddObjectProperty("Mensaje", this.f13110k, false, false);
        AddObjectProperty("MostrarBotonCancelar", Boolean.valueOf(this.f13104e), false, false);
        AddObjectProperty("MostrarBotonConfirmar", Boolean.valueOf(this.f13105f), false, false);
        AddObjectProperty("TextoBotonConfirmar", this.f13111l, false, false);
        AddObjectProperty("TextoBotonCancelar", this.f13112m, false, false);
        AddObjectProperty("Respuesta", this.f13113n, false, false);
    }
}
