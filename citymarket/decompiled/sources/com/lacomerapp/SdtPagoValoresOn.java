package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtPagoValoresOn extends com.genexus.xml.c {

    /* renamed from: w, reason: collision with root package name */
    private static HashMap f9895w = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f9896a;

    /* renamed from: b, reason: collision with root package name */
    protected short f9897b;

    /* renamed from: c, reason: collision with root package name */
    protected short f9898c;

    /* renamed from: d, reason: collision with root package name */
    protected String f9899d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f9900e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f9901f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f9902g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f9903h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f9904i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f9905j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f9906k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f9907l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f9908m;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f9909n;

    /* renamed from: o, reason: collision with root package name */
    protected String f9910o;

    /* renamed from: p, reason: collision with root package name */
    protected String f9911p;

    /* renamed from: q, reason: collision with root package name */
    protected String f9912q;

    /* renamed from: r, reason: collision with root package name */
    protected String f9913r;

    /* renamed from: s, reason: collision with root package name */
    protected String f9914s;

    /* renamed from: t, reason: collision with root package name */
    protected String f9915t;

    /* renamed from: u, reason: collision with root package name */
    protected String f9916u;

    /* renamed from: v, reason: collision with root package name */
    protected String f9917v;

    public SdtPagoValoresOn() {
        this(new u0(SdtPagoValoresOn.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f9895w.get(str);
    }

    public boolean getgxTv_SdtPagoValoresOn_Amexsafekey() {
        return this.f9901f;
    }

    public boolean getgxTv_SdtPagoValoresOn_Existemonedero() {
        return this.f9907l;
    }

    public boolean getgxTv_SdtPagoValoresOn_Isorderdelivery() {
        return this.f9905j;
    }

    public boolean getgxTv_SdtPagoValoresOn_Isorderonline() {
        return this.f9904i;
    }

    public boolean getgxTv_SdtPagoValoresOn_Isorderpypl() {
        return this.f9903h;
    }

    public String getgxTv_SdtPagoValoresOn_Monedero() {
        return this.f9914s;
    }

    public boolean getgxTv_SdtPagoValoresOn_Patchpagofl() {
        return this.f9900e;
    }

    public boolean getgxTv_SdtPagoValoresOn_Patchriesgo() {
        return this.f9902g;
    }

    public String getgxTv_SdtPagoValoresOn_Paypal_muestra() {
        return this.f9910o;
    }

    public String getgxTv_SdtPagoValoresOn_Promocionclientejson() {
        return this.f9911p;
    }

    public String getgxTv_SdtPagoValoresOn_Promociones() {
        return this.f9913r;
    }

    public String getgxTv_SdtPagoValoresOn_Spromocliente() {
        return this.f9912q;
    }

    public String getgxTv_SdtPagoValoresOn_Tarjetajson() {
        return this.f9915t;
    }

    public String getgxTv_SdtPagoValoresOn_Tarjetapjson() {
        return this.f9916u;
    }

    public String getgxTv_SdtPagoValoresOn_Tarjetaprincipaljson() {
        return this.f9917v;
    }

    public boolean getgxTv_SdtPagoValoresOn_Tiendapagoenlinea() {
        return this.f9906k;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f9896a = (byte) 1;
        this.f9910o = "";
        this.f9911p = "";
        this.f9912q = "";
        this.f9913r = "";
        this.f9914s = "";
        this.f9915t = "";
        this.f9916u = "";
        this.f9917v = "";
        this.f9899d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f9909n = false;
        this.f9899d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f9898c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f9899d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f9897b = (short) 0;
                this.f9908m = false;
                if (d0.strcmp2(jVar.h0(), "PatchPagoFL")) {
                    this.f9900e = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9908m = true;
                    if (t02 > 0) {
                        this.f9897b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AmexSafekey")) {
                    this.f9901f = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9908m = true;
                    if (t02 > 0) {
                        this.f9897b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PatchRiesgo")) {
                    this.f9902g = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9908m = true;
                    if (t02 > 0) {
                        this.f9897b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IsOrderPYPL")) {
                    this.f9903h = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9908m = true;
                    if (t02 > 0) {
                        this.f9897b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IsOrderONLINE")) {
                    this.f9904i = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9908m = true;
                    if (t02 > 0) {
                        this.f9897b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IsOrderDELIVERY")) {
                    this.f9905j = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9908m = true;
                    if (t02 > 0) {
                        this.f9897b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TiendaPagoEnLinea")) {
                    this.f9906k = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9908m = true;
                    if (t02 > 0) {
                        this.f9897b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PayPal_Muestra")) {
                    this.f9910o = jVar.m0();
                    this.f9908m = true;
                    if (t02 > 0) {
                        this.f9897b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PromocionClienteJson")) {
                    this.f9911p = jVar.m0();
                    this.f9908m = true;
                    if (t02 > 0) {
                        this.f9897b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "sPromoCliente")) {
                    this.f9912q = jVar.m0();
                    this.f9908m = true;
                    if (t02 > 0) {
                        this.f9897b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Promociones")) {
                    this.f9913r = jVar.m0();
                    this.f9908m = true;
                    if (t02 > 0) {
                        this.f9897b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ExisteMonedero")) {
                    this.f9907l = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9908m = true;
                    if (t02 > 0) {
                        this.f9897b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Monedero")) {
                    this.f9914s = jVar.m0();
                    this.f9908m = true;
                    if (t02 > 0) {
                        this.f9897b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TarjetaJson")) {
                    this.f9915t = jVar.m0();
                    this.f9908m = true;
                    if (t02 > 0) {
                        this.f9897b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TarjetaPJson")) {
                    this.f9916u = jVar.m0();
                    this.f9908m = true;
                    if (t02 > 0) {
                        this.f9897b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TarjetaPrincipalJson")) {
                    this.f9917v = jVar.m0();
                    this.f9908m = true;
                    if (t02 > 0) {
                        this.f9897b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f9908m) {
                    this.f9897b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f9898c = (short) (this.f9898c + 1);
                if (this.f9897b == 0 || this.f9909n) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f9899d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f9898c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtPagoValoresOn_Amexsafekey(boolean z10) {
        this.f9896a = (byte) 0;
        this.f9901f = z10;
    }

    public void setgxTv_SdtPagoValoresOn_Existemonedero(boolean z10) {
        this.f9896a = (byte) 0;
        this.f9907l = z10;
    }

    public void setgxTv_SdtPagoValoresOn_Isorderdelivery(boolean z10) {
        this.f9896a = (byte) 0;
        this.f9905j = z10;
    }

    public void setgxTv_SdtPagoValoresOn_Isorderonline(boolean z10) {
        this.f9896a = (byte) 0;
        this.f9904i = z10;
    }

    public void setgxTv_SdtPagoValoresOn_Isorderpypl(boolean z10) {
        this.f9896a = (byte) 0;
        this.f9903h = z10;
    }

    public void setgxTv_SdtPagoValoresOn_Monedero(String str) {
        this.f9896a = (byte) 0;
        this.f9914s = str;
    }

    public void setgxTv_SdtPagoValoresOn_Patchpagofl(boolean z10) {
        this.f9896a = (byte) 0;
        this.f9900e = z10;
    }

    public void setgxTv_SdtPagoValoresOn_Patchriesgo(boolean z10) {
        this.f9896a = (byte) 0;
        this.f9902g = z10;
    }

    public void setgxTv_SdtPagoValoresOn_Paypal_muestra(String str) {
        this.f9896a = (byte) 0;
        this.f9910o = str;
    }

    public void setgxTv_SdtPagoValoresOn_Promocionclientejson(String str) {
        this.f9896a = (byte) 0;
        this.f9911p = str;
    }

    public void setgxTv_SdtPagoValoresOn_Promociones(String str) {
        this.f9896a = (byte) 0;
        this.f9913r = str;
    }

    public void setgxTv_SdtPagoValoresOn_Spromocliente(String str) {
        this.f9896a = (byte) 0;
        this.f9912q = str;
    }

    public void setgxTv_SdtPagoValoresOn_Tarjetajson(String str) {
        this.f9896a = (byte) 0;
        this.f9915t = str;
    }

    public void setgxTv_SdtPagoValoresOn_Tarjetapjson(String str) {
        this.f9896a = (byte) 0;
        this.f9916u = str;
    }

    public void setgxTv_SdtPagoValoresOn_Tarjetaprincipaljson(String str) {
        this.f9896a = (byte) 0;
        this.f9917v = str;
    }

    public void setgxTv_SdtPagoValoresOn_Tiendapagoenlinea(boolean z10) {
        this.f9896a = (byte) 0;
        this.f9906k = z10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "PagoValoresOn";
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
        kVar.s("PatchPagoFL", d0.booltostr(this.f9900e));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("AmexSafekey", d0.booltostr(this.f9901f));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PatchRiesgo", d0.booltostr(this.f9902g));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IsOrderPYPL", d0.booltostr(this.f9903h));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IsOrderONLINE", d0.booltostr(this.f9904i));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IsOrderDELIVERY", d0.booltostr(this.f9905j));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("TiendaPagoEnLinea", d0.booltostr(this.f9906k));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PayPal_Muestra", this.f9910o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PromocionClienteJson", this.f9911p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("sPromoCliente", this.f9912q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Promociones", this.f9913r);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ExisteMonedero", d0.booltostr(this.f9907l));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Monedero", this.f9914s);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("TarjetaJson", this.f9915t);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("TarjetaPJson", this.f9916u);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("TarjetaPrincipalJson", this.f9917v);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtPagoValoresOn(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtPagoValoresOn");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtPagoValoresOn(u0 u0Var) {
        super(u0Var, "SdtPagoValoresOn");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("PatchPagoFL", Boolean.valueOf(this.f9900e), false, false);
        AddObjectProperty("AmexSafekey", Boolean.valueOf(this.f9901f), false, false);
        AddObjectProperty("PatchRiesgo", Boolean.valueOf(this.f9902g), false, false);
        AddObjectProperty("IsOrderPYPL", Boolean.valueOf(this.f9903h), false, false);
        AddObjectProperty("IsOrderONLINE", Boolean.valueOf(this.f9904i), false, false);
        AddObjectProperty("IsOrderDELIVERY", Boolean.valueOf(this.f9905j), false, false);
        AddObjectProperty("TiendaPagoEnLinea", Boolean.valueOf(this.f9906k), false, false);
        AddObjectProperty("PayPal_Muestra", this.f9910o, false, false);
        AddObjectProperty("PromocionClienteJson", this.f9911p, false, false);
        AddObjectProperty("sPromoCliente", this.f9912q, false, false);
        AddObjectProperty("Promociones", this.f9913r, false, false);
        AddObjectProperty("ExisteMonedero", Boolean.valueOf(this.f9907l), false, false);
        AddObjectProperty("Monedero", this.f9914s, false, false);
        AddObjectProperty("TarjetaJson", this.f9915t, false, false);
        AddObjectProperty("TarjetaPJson", this.f9916u, false, false);
        AddObjectProperty("TarjetaPrincipalJson", this.f9917v, false, false);
    }
}
