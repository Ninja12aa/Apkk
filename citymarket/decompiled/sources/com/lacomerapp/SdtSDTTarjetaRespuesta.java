package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTTarjetaRespuesta extends com.genexus.xml.c {

    /* renamed from: q, reason: collision with root package name */
    private static HashMap f14150q = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f14151a;

    /* renamed from: b, reason: collision with root package name */
    protected short f14152b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14153c;

    /* renamed from: d, reason: collision with root package name */
    protected String f14154d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f14155e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f14156f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f14157g;

    /* renamed from: h, reason: collision with root package name */
    protected String f14158h;

    /* renamed from: i, reason: collision with root package name */
    protected String f14159i;

    /* renamed from: j, reason: collision with root package name */
    protected String f14160j;

    /* renamed from: k, reason: collision with root package name */
    protected String f14161k;

    /* renamed from: l, reason: collision with root package name */
    protected String f14162l;

    /* renamed from: m, reason: collision with root package name */
    protected String f14163m;

    /* renamed from: n, reason: collision with root package name */
    protected String f14164n;

    /* renamed from: o, reason: collision with root package name */
    protected String f14165o;

    /* renamed from: p, reason: collision with root package name */
    protected String f14166p;

    public SdtSDTTarjetaRespuesta() {
        this(new u0(SdtSDTTarjetaRespuesta.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f14150q.get(str);
    }

    public String getgxTv_SdtSDTTarjetaRespuesta_Codigoadquiriente() {
        return this.f14158h;
    }

    public String getgxTv_SdtSDTTarjetaRespuesta_Codigoenlace() {
        return this.f14159i;
    }

    public String getgxTv_SdtSDTTarjetaRespuesta_Estatustransaccion() {
        return this.f14165o;
    }

    public boolean getgxTv_SdtSDTTarjetaRespuesta_Existeerrores() {
        return this.f14155e;
    }

    public String getgxTv_SdtSDTTarjetaRespuesta_Idoperacion() {
        return this.f14161k;
    }

    public String getgxTv_SdtSDTTarjetaRespuesta_Idtransaccion() {
        return this.f14160j;
    }

    public String getgxTv_SdtSDTTarjetaRespuesta_Mensajeserror() {
        return this.f14162l;
    }

    public String getgxTv_SdtSDTTarjetaRespuesta_Merchant() {
        return this.f14163m;
    }

    public String getgxTv_SdtSDTTarjetaRespuesta_Numeroautorizacion() {
        return this.f14166p;
    }

    public String getgxTv_SdtSDTTarjetaRespuesta_Tarjeta() {
        return this.f14164n;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14151a = (byte) 1;
        this.f14158h = "";
        this.f14159i = "";
        this.f14160j = "";
        this.f14161k = "";
        this.f14162l = "";
        this.f14163m = "";
        this.f14164n = "";
        this.f14165o = "";
        this.f14166p = "";
        this.f14154d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14157g = false;
        this.f14154d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14153c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14154d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14152b = (short) 0;
                this.f14156f = false;
                if (d0.strcmp2(jVar.h0(), "existeErrores")) {
                    this.f14155e = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f14156f = true;
                    if (t02 > 0) {
                        this.f14152b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "codigoAdquiriente")) {
                    this.f14158h = jVar.m0();
                    this.f14156f = true;
                    if (t02 > 0) {
                        this.f14152b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "codigoEnlace")) {
                    this.f14159i = jVar.m0();
                    this.f14156f = true;
                    if (t02 > 0) {
                        this.f14152b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "idTransaccion")) {
                    this.f14160j = jVar.m0();
                    this.f14156f = true;
                    if (t02 > 0) {
                        this.f14152b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "idOperacion")) {
                    this.f14161k = jVar.m0();
                    this.f14156f = true;
                    if (t02 > 0) {
                        this.f14152b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "mensajesError")) {
                    this.f14162l = jVar.m0();
                    this.f14156f = true;
                    if (t02 > 0) {
                        this.f14152b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "merchant")) {
                    this.f14163m = jVar.m0();
                    this.f14156f = true;
                    if (t02 > 0) {
                        this.f14152b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tarjeta")) {
                    this.f14164n = jVar.m0();
                    this.f14156f = true;
                    if (t02 > 0) {
                        this.f14152b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "estatusTransaccion")) {
                    this.f14165o = jVar.m0();
                    this.f14156f = true;
                    if (t02 > 0) {
                        this.f14152b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "numeroAutorizacion")) {
                    this.f14166p = jVar.m0();
                    this.f14156f = true;
                    if (t02 > 0) {
                        this.f14152b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14156f) {
                    this.f14152b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14153c = (short) (this.f14153c + 1);
                if (this.f14152b == 0 || this.f14157g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14154d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14153c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTTarjetaRespuesta_Codigoadquiriente(String str) {
        this.f14151a = (byte) 0;
        this.f14158h = str;
    }

    public void setgxTv_SdtSDTTarjetaRespuesta_Codigoenlace(String str) {
        this.f14151a = (byte) 0;
        this.f14159i = str;
    }

    public void setgxTv_SdtSDTTarjetaRespuesta_Estatustransaccion(String str) {
        this.f14151a = (byte) 0;
        this.f14165o = str;
    }

    public void setgxTv_SdtSDTTarjetaRespuesta_Existeerrores(boolean z10) {
        this.f14151a = (byte) 0;
        this.f14155e = z10;
    }

    public void setgxTv_SdtSDTTarjetaRespuesta_Idoperacion(String str) {
        this.f14151a = (byte) 0;
        this.f14161k = str;
    }

    public void setgxTv_SdtSDTTarjetaRespuesta_Idtransaccion(String str) {
        this.f14151a = (byte) 0;
        this.f14160j = str;
    }

    public void setgxTv_SdtSDTTarjetaRespuesta_Mensajeserror(String str) {
        this.f14151a = (byte) 0;
        this.f14162l = str;
    }

    public void setgxTv_SdtSDTTarjetaRespuesta_Merchant(String str) {
        this.f14151a = (byte) 0;
        this.f14163m = str;
    }

    public void setgxTv_SdtSDTTarjetaRespuesta_Numeroautorizacion(String str) {
        this.f14151a = (byte) 0;
        this.f14166p = str;
    }

    public void setgxTv_SdtSDTTarjetaRespuesta_Tarjeta(String str) {
        this.f14151a = (byte) 0;
        this.f14164n = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtSDTTarjetaRespuesta(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTTarjetaRespuesta");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTTarjetaRespuesta";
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
        kVar.s("existeErrores", d0.booltostr(this.f14155e));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("codigoAdquiriente", this.f14158h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("codigoEnlace", this.f14159i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("idTransaccion", this.f14160j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("idOperacion", this.f14161k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("mensajesError", this.f14162l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("merchant", this.f14163m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tarjeta", this.f14164n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("estatusTransaccion", this.f14165o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("numeroAutorizacion", this.f14166p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTTarjetaRespuesta(u0 u0Var) {
        super(u0Var, "SdtSDTTarjetaRespuesta");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("existeErrores", Boolean.valueOf(this.f14155e), false, false);
        AddObjectProperty("codigoAdquiriente", this.f14158h, false, false);
        AddObjectProperty("codigoEnlace", this.f14159i, false, false);
        AddObjectProperty("idTransaccion", this.f14160j, false, false);
        AddObjectProperty("idOperacion", this.f14161k, false, false);
        AddObjectProperty("mensajesError", this.f14162l, false, false);
        AddObjectProperty("merchant", this.f14163m, false, false);
        AddObjectProperty("tarjeta", this.f14164n, false, false);
        AddObjectProperty("estatusTransaccion", this.f14165o, false, false);
        AddObjectProperty("numeroAutorizacion", this.f14166p, false, false);
    }
}
