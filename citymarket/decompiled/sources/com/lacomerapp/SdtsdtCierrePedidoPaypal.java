package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtCierrePedidoPaypal extends com.genexus.xml.c {

    /* renamed from: p, reason: collision with root package name */
    private static HashMap f15885p = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15886a;

    /* renamed from: b, reason: collision with root package name */
    protected short f15887b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15888c;

    /* renamed from: d, reason: collision with root package name */
    protected long f15889d;

    /* renamed from: e, reason: collision with root package name */
    protected long f15890e;

    /* renamed from: f, reason: collision with root package name */
    protected long f15891f;

    /* renamed from: g, reason: collision with root package name */
    protected long f15892g;

    /* renamed from: h, reason: collision with root package name */
    protected BigDecimal f15893h;

    /* renamed from: i, reason: collision with root package name */
    protected String f15894i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f15895j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f15896k;

    /* renamed from: l, reason: collision with root package name */
    protected String f15897l;

    /* renamed from: m, reason: collision with root package name */
    protected String f15898m;

    /* renamed from: n, reason: collision with root package name */
    protected String f15899n;

    /* renamed from: o, reason: collision with root package name */
    protected String f15900o;

    public SdtsdtCierrePedidoPaypal() {
        this(new u0(SdtsdtCierrePedidoPaypal.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15885p.get(str);
    }

    public long getgxTv_SdtsdtCierrePedidoPaypal_Clienteid() {
        return this.f15889d;
    }

    public long getgxTv_SdtsdtCierrePedidoPaypal_Pedidoid() {
        return this.f15890e;
    }

    public String getgxTv_SdtsdtCierrePedidoPaypal_Promocionesjson() {
        return this.f15897l;
    }

    public String getgxTv_SdtsdtCierrePedidoPaypal_Seguridadjson() {
        return this.f15900o;
    }

    public String getgxTv_SdtsdtCierrePedidoPaypal_Servicesjson() {
        return this.f15898m;
    }

    public long getgxTv_SdtsdtCierrePedidoPaypal_Succid() {
        return this.f15891f;
    }

    public long getgxTv_SdtsdtCierrePedidoPaypal_Sucursalidvirtual() {
        return this.f15892g;
    }

    public BigDecimal getgxTv_SdtsdtCierrePedidoPaypal_Totprevcupon() {
        return this.f15893h;
    }

    public String getgxTv_SdtsdtCierrePedidoPaypal_Usuariojson() {
        return this.f15899n;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f15896k = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15886a = (byte) 1;
        this.f15897l = "";
        this.f15898m = "";
        this.f15899n = "";
        this.f15900o = "";
        this.f15893h = h2.k.f28513a;
        this.f15894i = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15896k = false;
        this.f15894i = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15888c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15894i) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15887b = (short) 0;
                this.f15895j = false;
                if (d0.strcmp2(jVar.h0(), "ClienteId")) {
                    this.f15889d = getnumericvalue(jVar.m0());
                    this.f15895j = true;
                    if (t02 > 0) {
                        this.f15887b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PedidoId")) {
                    this.f15890e = getnumericvalue(jVar.m0());
                    this.f15895j = true;
                    if (t02 > 0) {
                        this.f15887b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succId")) {
                    this.f15891f = getnumericvalue(jVar.m0());
                    this.f15895j = true;
                    if (t02 > 0) {
                        this.f15887b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SucursalIdVirtual")) {
                    this.f15892g = getnumericvalue(jVar.m0());
                    this.f15895j = true;
                    if (t02 > 0) {
                        this.f15887b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PromocionesJson")) {
                    this.f15897l = jVar.m0();
                    this.f15895j = true;
                    if (t02 > 0) {
                        this.f15887b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicesJSON")) {
                    this.f15898m = jVar.m0();
                    this.f15895j = true;
                    if (t02 > 0) {
                        this.f15887b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "UsuarioJson")) {
                    this.f15899n = jVar.m0();
                    this.f15895j = true;
                    if (t02 > 0) {
                        this.f15887b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SeguridadJson")) {
                    this.f15900o = jVar.m0();
                    this.f15895j = true;
                    if (t02 > 0) {
                        this.f15887b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "totPrevCupon")) {
                    this.f15893h = h2.k.f(jVar.m0());
                    this.f15895j = true;
                    if (t02 > 0) {
                        this.f15887b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15895j) {
                    this.f15887b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15888c = (short) (this.f15888c + 1);
                if (this.f15887b == 0 || this.f15896k) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15894i);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15888c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtsdtCierrePedidoPaypal_Clienteid(long j10) {
        this.f15886a = (byte) 0;
        this.f15889d = j10;
    }

    public void setgxTv_SdtsdtCierrePedidoPaypal_Pedidoid(long j10) {
        this.f15886a = (byte) 0;
        this.f15890e = j10;
    }

    public void setgxTv_SdtsdtCierrePedidoPaypal_Promocionesjson(String str) {
        this.f15886a = (byte) 0;
        this.f15897l = str;
    }

    public void setgxTv_SdtsdtCierrePedidoPaypal_Seguridadjson(String str) {
        this.f15886a = (byte) 0;
        this.f15900o = str;
    }

    public void setgxTv_SdtsdtCierrePedidoPaypal_Servicesjson(String str) {
        this.f15886a = (byte) 0;
        this.f15898m = str;
    }

    public void setgxTv_SdtsdtCierrePedidoPaypal_Succid(long j10) {
        this.f15886a = (byte) 0;
        this.f15891f = j10;
    }

    public void setgxTv_SdtsdtCierrePedidoPaypal_Sucursalidvirtual(long j10) {
        this.f15886a = (byte) 0;
        this.f15892g = j10;
    }

    public void setgxTv_SdtsdtCierrePedidoPaypal_Totprevcupon(BigDecimal bigDecimal) {
        this.f15886a = (byte) 0;
        this.f15893h = bigDecimal;
    }

    public void setgxTv_SdtsdtCierrePedidoPaypal_Usuariojson(String str) {
        this.f15886a = (byte) 0;
        this.f15899n = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtCierrePedidoPaypal";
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
        kVar.s("ClienteId", d0.trim(d0.str(this.f15889d, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PedidoId", d0.trim(d0.str(this.f15890e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succId", d0.trim(d0.str(this.f15891f, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SucursalIdVirtual", d0.trim(d0.str(this.f15892g, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PromocionesJson", this.f15897l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicesJSON", this.f15898m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("UsuarioJson", this.f15899n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SeguridadJson", this.f15900o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("totPrevCupon", d0.trim(d0.strNoRound(this.f15893h, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtCierrePedidoPaypal(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtCierrePedidoPaypal");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtCierrePedidoPaypal(u0 u0Var) {
        super(u0Var, "SdtsdtCierrePedidoPaypal");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("ClienteId", Long.valueOf(this.f15889d), false, false);
        AddObjectProperty("PedidoId", Long.valueOf(this.f15890e), false, false);
        AddObjectProperty("succId", Long.valueOf(this.f15891f), false, false);
        AddObjectProperty("SucursalIdVirtual", Long.valueOf(this.f15892g), false, false);
        AddObjectProperty("PromocionesJson", this.f15897l, false, false);
        AddObjectProperty("ServicesJSON", this.f15898m, false, false);
        AddObjectProperty("UsuarioJson", this.f15899n, false, false);
        AddObjectProperty("SeguridadJson", this.f15900o, false, false);
        AddObjectProperty("totPrevCupon", d0.ltrim(d0.strNoRound(this.f15893h, 18, 2)), false, false);
    }
}
