package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDT_Response_guardarTokenTarjeta extends com.genexus.xml.c {

    /* renamed from: s, reason: collision with root package name */
    private static HashMap f14526s = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f14527a;

    /* renamed from: b, reason: collision with root package name */
    protected short f14528b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14529c;

    /* renamed from: d, reason: collision with root package name */
    protected String f14530d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f14531e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f14532f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f14533g;

    /* renamed from: h, reason: collision with root package name */
    protected String f14534h;

    /* renamed from: i, reason: collision with root package name */
    protected String f14535i;

    /* renamed from: j, reason: collision with root package name */
    protected String f14536j;

    /* renamed from: k, reason: collision with root package name */
    protected String f14537k;

    /* renamed from: l, reason: collision with root package name */
    protected String f14538l;

    /* renamed from: m, reason: collision with root package name */
    protected String f14539m;

    /* renamed from: n, reason: collision with root package name */
    protected String f14540n;

    /* renamed from: o, reason: collision with root package name */
    protected String f14541o;

    /* renamed from: p, reason: collision with root package name */
    protected String f14542p;

    /* renamed from: q, reason: collision with root package name */
    protected String f14543q;

    /* renamed from: r, reason: collision with root package name */
    protected String f14544r;

    public SdtSDT_Response_guardarTokenTarjeta() {
        this(new u0(SdtSDT_Response_guardarTokenTarjeta.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f14526s.get(str);
    }

    public String getgxTv_SdtSDT_Response_guardarTokenTarjeta_Codigoadquiriente() {
        return this.f14534h;
    }

    public String getgxTv_SdtSDT_Response_guardarTokenTarjeta_Codigoenlace() {
        return this.f14535i;
    }

    public String getgxTv_SdtSDT_Response_guardarTokenTarjeta_Codigoerror() {
        return this.f14544r;
    }

    public String getgxTv_SdtSDT_Response_guardarTokenTarjeta_Estatustransaccion() {
        return this.f14541o;
    }

    public boolean getgxTv_SdtSDT_Response_guardarTokenTarjeta_Existeerrores() {
        return this.f14531e;
    }

    public String getgxTv_SdtSDT_Response_guardarTokenTarjeta_Idoperacion() {
        return this.f14537k;
    }

    public String getgxTv_SdtSDT_Response_guardarTokenTarjeta_Idtransaccion() {
        return this.f14536j;
    }

    public String getgxTv_SdtSDT_Response_guardarTokenTarjeta_Mensajeserror() {
        return this.f14538l;
    }

    public String getgxTv_SdtSDT_Response_guardarTokenTarjeta_Merchant() {
        return this.f14539m;
    }

    public String getgxTv_SdtSDT_Response_guardarTokenTarjeta_Numeroautorizacion() {
        return this.f14542p;
    }

    public String getgxTv_SdtSDT_Response_guardarTokenTarjeta_Tarjeta() {
        return this.f14540n;
    }

    public String getgxTv_SdtSDT_Response_guardarTokenTarjeta_Tarjetaopenpay() {
        return this.f14543q;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14527a = (byte) 1;
        this.f14534h = "";
        this.f14535i = "";
        this.f14536j = "";
        this.f14537k = "";
        this.f14538l = "";
        this.f14539m = "";
        this.f14540n = "";
        this.f14541o = "";
        this.f14542p = "";
        this.f14543q = "";
        this.f14544r = "";
        this.f14530d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14533g = false;
        this.f14530d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14529c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14530d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14528b = (short) 0;
                this.f14532f = false;
                if (d0.strcmp2(jVar.h0(), "existeErrores")) {
                    this.f14531e = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f14532f = true;
                    if (t02 > 0) {
                        this.f14528b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "codigoAdquiriente")) {
                    this.f14534h = jVar.m0();
                    this.f14532f = true;
                    if (t02 > 0) {
                        this.f14528b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "codigoEnlace")) {
                    this.f14535i = jVar.m0();
                    this.f14532f = true;
                    if (t02 > 0) {
                        this.f14528b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "idTransaccion")) {
                    this.f14536j = jVar.m0();
                    this.f14532f = true;
                    if (t02 > 0) {
                        this.f14528b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "idOperacion")) {
                    this.f14537k = jVar.m0();
                    this.f14532f = true;
                    if (t02 > 0) {
                        this.f14528b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "mensajesError")) {
                    this.f14538l = jVar.m0();
                    this.f14532f = true;
                    if (t02 > 0) {
                        this.f14528b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "merchant")) {
                    this.f14539m = jVar.m0();
                    this.f14532f = true;
                    if (t02 > 0) {
                        this.f14528b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tarjeta")) {
                    this.f14540n = jVar.m0();
                    this.f14532f = true;
                    if (t02 > 0) {
                        this.f14528b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "estatusTransaccion")) {
                    this.f14541o = jVar.m0();
                    this.f14532f = true;
                    if (t02 > 0) {
                        this.f14528b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "numeroAutorizacion")) {
                    this.f14542p = jVar.m0();
                    this.f14532f = true;
                    if (t02 > 0) {
                        this.f14528b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tarjetaOpenPay")) {
                    this.f14543q = jVar.m0();
                    this.f14532f = true;
                    if (t02 > 0) {
                        this.f14528b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "codigoError")) {
                    this.f14544r = jVar.m0();
                    this.f14532f = true;
                    if (t02 > 0) {
                        this.f14528b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14532f) {
                    this.f14528b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14529c = (short) (this.f14529c + 1);
                if (this.f14528b == 0 || this.f14533g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14530d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14529c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDT_Response_guardarTokenTarjeta_Codigoadquiriente(String str) {
        this.f14527a = (byte) 0;
        this.f14534h = str;
    }

    public void setgxTv_SdtSDT_Response_guardarTokenTarjeta_Codigoenlace(String str) {
        this.f14527a = (byte) 0;
        this.f14535i = str;
    }

    public void setgxTv_SdtSDT_Response_guardarTokenTarjeta_Codigoerror(String str) {
        this.f14527a = (byte) 0;
        this.f14544r = str;
    }

    public void setgxTv_SdtSDT_Response_guardarTokenTarjeta_Estatustransaccion(String str) {
        this.f14527a = (byte) 0;
        this.f14541o = str;
    }

    public void setgxTv_SdtSDT_Response_guardarTokenTarjeta_Existeerrores(boolean z10) {
        this.f14527a = (byte) 0;
        this.f14531e = z10;
    }

    public void setgxTv_SdtSDT_Response_guardarTokenTarjeta_Idoperacion(String str) {
        this.f14527a = (byte) 0;
        this.f14537k = str;
    }

    public void setgxTv_SdtSDT_Response_guardarTokenTarjeta_Idtransaccion(String str) {
        this.f14527a = (byte) 0;
        this.f14536j = str;
    }

    public void setgxTv_SdtSDT_Response_guardarTokenTarjeta_Mensajeserror(String str) {
        this.f14527a = (byte) 0;
        this.f14538l = str;
    }

    public void setgxTv_SdtSDT_Response_guardarTokenTarjeta_Merchant(String str) {
        this.f14527a = (byte) 0;
        this.f14539m = str;
    }

    public void setgxTv_SdtSDT_Response_guardarTokenTarjeta_Numeroautorizacion(String str) {
        this.f14527a = (byte) 0;
        this.f14542p = str;
    }

    public void setgxTv_SdtSDT_Response_guardarTokenTarjeta_Tarjeta(String str) {
        this.f14527a = (byte) 0;
        this.f14540n = str;
    }

    public void setgxTv_SdtSDT_Response_guardarTokenTarjeta_Tarjetaopenpay(String str) {
        this.f14527a = (byte) 0;
        this.f14543q = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDT_Response_guardarTokenTarjeta";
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
        kVar.s("existeErrores", d0.booltostr(this.f14531e));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("codigoAdquiriente", this.f14534h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("codigoEnlace", this.f14535i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("idTransaccion", this.f14536j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("idOperacion", this.f14537k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("mensajesError", this.f14538l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("merchant", this.f14539m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tarjeta", this.f14540n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("estatusTransaccion", this.f14541o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("numeroAutorizacion", this.f14542p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tarjetaOpenPay", this.f14543q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("codigoError", this.f14544r);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDT_Response_guardarTokenTarjeta(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDT_Response_guardarTokenTarjeta");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDT_Response_guardarTokenTarjeta(u0 u0Var) {
        super(u0Var, "SdtSDT_Response_guardarTokenTarjeta");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("existeErrores", Boolean.valueOf(this.f14531e), false, false);
        AddObjectProperty("codigoAdquiriente", this.f14534h, false, false);
        AddObjectProperty("codigoEnlace", this.f14535i, false, false);
        AddObjectProperty("idTransaccion", this.f14536j, false, false);
        AddObjectProperty("idOperacion", this.f14537k, false, false);
        AddObjectProperty("mensajesError", this.f14538l, false, false);
        AddObjectProperty("merchant", this.f14539m, false, false);
        AddObjectProperty("tarjeta", this.f14540n, false, false);
        AddObjectProperty("estatusTransaccion", this.f14541o, false, false);
        AddObjectProperty("numeroAutorizacion", this.f14542p, false, false);
        AddObjectProperty("tarjetaOpenPay", this.f14543q, false, false);
        AddObjectProperty("codigoError", this.f14544r, false, false);
    }
}
