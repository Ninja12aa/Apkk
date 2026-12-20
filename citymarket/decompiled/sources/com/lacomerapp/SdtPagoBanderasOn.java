package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtPagoBanderasOn extends com.genexus.xml.c {

    /* renamed from: u, reason: collision with root package name */
    private static HashMap f9853u = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f9854a;

    /* renamed from: b, reason: collision with root package name */
    protected short f9855b;

    /* renamed from: c, reason: collision with root package name */
    protected short f9856c;

    /* renamed from: d, reason: collision with root package name */
    protected BigDecimal f9857d;

    /* renamed from: e, reason: collision with root package name */
    protected String f9858e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f9859f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f9860g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f9861h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f9862i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f9863j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f9864k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f9865l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f9866m;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f9867n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f9868o;

    /* renamed from: p, reason: collision with root package name */
    protected boolean f9869p;

    /* renamed from: q, reason: collision with root package name */
    protected boolean f9870q;

    /* renamed from: r, reason: collision with root package name */
    protected boolean f9871r;

    /* renamed from: s, reason: collision with root package name */
    protected boolean f9872s;

    /* renamed from: t, reason: collision with root package name */
    protected String f9873t;

    public SdtPagoBanderasOn() {
        this(new u0(SdtPagoBanderasOn.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtPagoBanderasOn_Patchpagofl(d0.boolval(dVar.k("PatchPagoFL")));
        setgxTv_SdtPagoBanderasOn_Amexsafekey(d0.boolval(dVar.k("AmexSafekey")));
        setgxTv_SdtPagoBanderasOn_Patchriesgo(d0.boolval(dVar.k("PatchRiesgo")));
        setgxTv_SdtPagoBanderasOn_Isorderpypl(d0.boolval(dVar.k("IsOrderPYPL")));
        setgxTv_SdtPagoBanderasOn_Isorderonline(d0.boolval(dVar.k("IsOrderONLINE")));
        setgxTv_SdtPagoBanderasOn_Isorderdelivery(d0.boolval(dVar.k("IsOrderDELIVERY")));
        setgxTv_SdtPagoBanderasOn_Tiendapagoenlinea(d0.boolval(dVar.k("TiendaPagoEnLinea")));
        setgxTv_SdtPagoBanderasOn_Paypal_muestra(dVar.k("PayPal_Muestra"));
        setgxTv_SdtPagoBanderasOn_Pago_combinado(d0.boolval(dVar.k("Pago_Combinado")));
        setgxTv_SdtPagoBanderasOn_Pago_efectivo(d0.boolval(dVar.k("Pago_Efectivo")));
        setgxTv_SdtPagoBanderasOn_Pago_paypal(d0.boolval(dVar.k("Pago_Paypal")));
        setgxTv_SdtPagoBanderasOn_Controladorcierre(d0.boolval(dVar.k("ControladorCierre")));
        setgxTv_SdtPagoBanderasOn_Bonbiootp(d0.boolval(dVar.k("BonBioOtp")));
        setgxTv_SdtPagoBanderasOn_Bonpagomin(h2.k.f(dVar.k("BonPagoMin")));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f9853u.get(str);
    }

    public boolean getgxTv_SdtPagoBanderasOn_Amexsafekey() {
        return this.f9860g;
    }

    public boolean getgxTv_SdtPagoBanderasOn_Bonbiootp() {
        return this.f9870q;
    }

    public BigDecimal getgxTv_SdtPagoBanderasOn_Bonpagomin() {
        return this.f9857d;
    }

    public boolean getgxTv_SdtPagoBanderasOn_Controladorcierre() {
        return this.f9869p;
    }

    public boolean getgxTv_SdtPagoBanderasOn_Isorderdelivery() {
        return this.f9864k;
    }

    public boolean getgxTv_SdtPagoBanderasOn_Isorderonline() {
        return this.f9863j;
    }

    public boolean getgxTv_SdtPagoBanderasOn_Isorderpypl() {
        return this.f9862i;
    }

    public boolean getgxTv_SdtPagoBanderasOn_Pago_combinado() {
        return this.f9866m;
    }

    public boolean getgxTv_SdtPagoBanderasOn_Pago_efectivo() {
        return this.f9867n;
    }

    public boolean getgxTv_SdtPagoBanderasOn_Pago_paypal() {
        return this.f9868o;
    }

    public boolean getgxTv_SdtPagoBanderasOn_Patchpagofl() {
        return this.f9859f;
    }

    public boolean getgxTv_SdtPagoBanderasOn_Patchriesgo() {
        return this.f9861h;
    }

    public String getgxTv_SdtPagoBanderasOn_Paypal_muestra() {
        return this.f9873t;
    }

    public boolean getgxTv_SdtPagoBanderasOn_Tiendapagoenlinea() {
        return this.f9865l;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f9854a = (byte) 1;
        this.f9873t = "";
        this.f9857d = h2.k.f28513a;
        this.f9858e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f9872s = false;
        this.f9858e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f9856c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f9858e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f9855b = (short) 0;
                this.f9871r = false;
                if (d0.strcmp2(jVar.h0(), "PatchPagoFL")) {
                    this.f9859f = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9871r = true;
                    if (t02 > 0) {
                        this.f9855b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AmexSafekey")) {
                    this.f9860g = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9871r = true;
                    if (t02 > 0) {
                        this.f9855b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PatchRiesgo")) {
                    this.f9861h = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9871r = true;
                    if (t02 > 0) {
                        this.f9855b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IsOrderPYPL")) {
                    this.f9862i = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9871r = true;
                    if (t02 > 0) {
                        this.f9855b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IsOrderONLINE")) {
                    this.f9863j = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9871r = true;
                    if (t02 > 0) {
                        this.f9855b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IsOrderDELIVERY")) {
                    this.f9864k = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9871r = true;
                    if (t02 > 0) {
                        this.f9855b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TiendaPagoEnLinea")) {
                    this.f9865l = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9871r = true;
                    if (t02 > 0) {
                        this.f9855b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PayPal_Muestra")) {
                    this.f9873t = jVar.m0();
                    this.f9871r = true;
                    if (t02 > 0) {
                        this.f9855b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pago_Combinado")) {
                    this.f9866m = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9871r = true;
                    if (t02 > 0) {
                        this.f9855b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pago_Efectivo")) {
                    this.f9867n = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9871r = true;
                    if (t02 > 0) {
                        this.f9855b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pago_Paypal")) {
                    this.f9868o = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9871r = true;
                    if (t02 > 0) {
                        this.f9855b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ControladorCierre")) {
                    this.f9869p = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9871r = true;
                    if (t02 > 0) {
                        this.f9855b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "BonBioOtp")) {
                    this.f9870q = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9871r = true;
                    if (t02 > 0) {
                        this.f9855b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "BonPagoMin")) {
                    this.f9857d = h2.k.f(jVar.m0());
                    this.f9871r = true;
                    if (t02 > 0) {
                        this.f9855b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f9871r) {
                    this.f9855b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f9856c = (short) (this.f9856c + 1);
                if (this.f9855b == 0 || this.f9872s) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f9858e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f9856c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtPagoBanderasOn_Amexsafekey(boolean z10) {
        this.f9854a = (byte) 0;
        this.f9860g = z10;
    }

    public void setgxTv_SdtPagoBanderasOn_Bonbiootp(boolean z10) {
        this.f9854a = (byte) 0;
        this.f9870q = z10;
    }

    public void setgxTv_SdtPagoBanderasOn_Bonpagomin(BigDecimal bigDecimal) {
        this.f9854a = (byte) 0;
        this.f9857d = bigDecimal;
    }

    public void setgxTv_SdtPagoBanderasOn_Controladorcierre(boolean z10) {
        this.f9854a = (byte) 0;
        this.f9869p = z10;
    }

    public void setgxTv_SdtPagoBanderasOn_Isorderdelivery(boolean z10) {
        this.f9854a = (byte) 0;
        this.f9864k = z10;
    }

    public void setgxTv_SdtPagoBanderasOn_Isorderonline(boolean z10) {
        this.f9854a = (byte) 0;
        this.f9863j = z10;
    }

    public void setgxTv_SdtPagoBanderasOn_Isorderpypl(boolean z10) {
        this.f9854a = (byte) 0;
        this.f9862i = z10;
    }

    public void setgxTv_SdtPagoBanderasOn_Pago_combinado(boolean z10) {
        this.f9854a = (byte) 0;
        this.f9866m = z10;
    }

    public void setgxTv_SdtPagoBanderasOn_Pago_efectivo(boolean z10) {
        this.f9854a = (byte) 0;
        this.f9867n = z10;
    }

    public void setgxTv_SdtPagoBanderasOn_Pago_paypal(boolean z10) {
        this.f9854a = (byte) 0;
        this.f9868o = z10;
    }

    public void setgxTv_SdtPagoBanderasOn_Patchpagofl(boolean z10) {
        this.f9854a = (byte) 0;
        this.f9859f = z10;
    }

    public void setgxTv_SdtPagoBanderasOn_Patchriesgo(boolean z10) {
        this.f9854a = (byte) 0;
        this.f9861h = z10;
    }

    public void setgxTv_SdtPagoBanderasOn_Paypal_muestra(String str) {
        this.f9854a = (byte) 0;
        this.f9873t = str;
    }

    public void setgxTv_SdtPagoBanderasOn_Tiendapagoenlinea(boolean z10) {
        this.f9854a = (byte) 0;
        this.f9865l = z10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "PagoBanderasOn";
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
        kVar.s("PatchPagoFL", d0.booltostr(this.f9859f));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("AmexSafekey", d0.booltostr(this.f9860g));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PatchRiesgo", d0.booltostr(this.f9861h));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IsOrderPYPL", d0.booltostr(this.f9862i));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IsOrderONLINE", d0.booltostr(this.f9863j));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IsOrderDELIVERY", d0.booltostr(this.f9864k));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("TiendaPagoEnLinea", d0.booltostr(this.f9865l));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PayPal_Muestra", this.f9873t);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Pago_Combinado", d0.booltostr(this.f9866m));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Pago_Efectivo", d0.booltostr(this.f9867n));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Pago_Paypal", d0.booltostr(this.f9868o));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ControladorCierre", d0.booltostr(this.f9869p));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("BonBioOtp", d0.booltostr(this.f9870q));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("BonPagoMin", d0.trim(d0.strNoRound(this.f9857d, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtPagoBanderasOn(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtPagoBanderasOn");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtPagoBanderasOn(u0 u0Var) {
        super(u0Var, "SdtPagoBanderasOn");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("PatchPagoFL", Boolean.valueOf(this.f9859f), false, false);
        AddObjectProperty("AmexSafekey", Boolean.valueOf(this.f9860g), false, false);
        AddObjectProperty("PatchRiesgo", Boolean.valueOf(this.f9861h), false, false);
        AddObjectProperty("IsOrderPYPL", Boolean.valueOf(this.f9862i), false, false);
        AddObjectProperty("IsOrderONLINE", Boolean.valueOf(this.f9863j), false, false);
        AddObjectProperty("IsOrderDELIVERY", Boolean.valueOf(this.f9864k), false, false);
        AddObjectProperty("TiendaPagoEnLinea", Boolean.valueOf(this.f9865l), false, false);
        AddObjectProperty("PayPal_Muestra", this.f9873t, false, false);
        AddObjectProperty("Pago_Combinado", Boolean.valueOf(this.f9866m), false, false);
        AddObjectProperty("Pago_Efectivo", Boolean.valueOf(this.f9867n), false, false);
        AddObjectProperty("Pago_Paypal", Boolean.valueOf(this.f9868o), false, false);
        AddObjectProperty("ControladorCierre", Boolean.valueOf(this.f9869p), false, false);
        AddObjectProperty("BonBioOtp", Boolean.valueOf(this.f9870q), false, false);
        AddObjectProperty("BonPagoMin", d0.ltrim(d0.strNoRound(this.f9857d, 18, 2)), false, false);
    }
}
