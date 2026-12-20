package com.lacomerapp.mobile;

import com.genexus.android.websockets.WebSocketClient;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtEdicionPedido extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f18999k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f19000a;

    /* renamed from: b, reason: collision with root package name */
    protected short f19001b;

    /* renamed from: c, reason: collision with root package name */
    protected short f19002c;

    /* renamed from: d, reason: collision with root package name */
    protected int f19003d;

    /* renamed from: e, reason: collision with root package name */
    protected String f19004e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f19005f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f19006g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f19007h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f19008i;

    /* renamed from: j, reason: collision with root package name */
    protected String f19009j;

    public SdtsdtEdicionPedido() {
        this(new u0(SdtsdtEdicionPedido.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f18999k.get(str);
    }

    public boolean getgxTv_SdtsdtEdicionPedido_Isedicion() {
        return this.f19005f;
    }

    public boolean getgxTv_SdtsdtEdicionPedido_Iseditorder() {
        return this.f19006g;
    }

    public String getgxTv_SdtsdtEdicionPedido_Pedidosjson() {
        return this.f19009j;
    }

    public int getgxTv_SdtsdtEdicionPedido_Timerorder() {
        return this.f19003d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f19008i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f19009j = "";
        this.f19000a = (byte) 1;
        this.f19004e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f19008i = false;
        this.f19004e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f19002c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f19004e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f19001b = (short) 0;
                this.f19007h = false;
                if (d0.strcmp2(jVar.h0(), "PedidosJson")) {
                    this.f19009j = jVar.m0();
                    this.f19007h = true;
                    if (t02 > 0) {
                        this.f19001b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IsEdicion")) {
                    this.f19005f = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f19007h = true;
                    if (t02 > 0) {
                        this.f19001b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TimerOrder")) {
                    this.f19003d = (int) getnumericvalue(jVar.m0());
                    this.f19007h = true;
                    if (t02 > 0) {
                        this.f19001b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IsEditOrder")) {
                    this.f19006g = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f19007h = true;
                    if (t02 > 0) {
                        this.f19001b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f19007h) {
                    this.f19001b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f19002c = (short) (this.f19002c + 1);
                if (this.f19001b == 0 || this.f19008i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f19004e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f19002c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtsdtEdicionPedido_Isedicion(boolean z10) {
        this.f19000a = (byte) 0;
        this.f19005f = z10;
    }

    public void setgxTv_SdtsdtEdicionPedido_Iseditorder(boolean z10) {
        this.f19000a = (byte) 0;
        this.f19006g = z10;
    }

    public void setgxTv_SdtsdtEdicionPedido_Pedidosjson(String str) {
        this.f19000a = (byte) 0;
        this.f19009j = str;
    }

    public void setgxTv_SdtsdtEdicionPedido_Timerorder(int i10) {
        this.f19000a = (byte) 0;
        this.f19003d = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtEdicionPedido";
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
        kVar.s("PedidosJson", this.f19009j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IsEdicion", d0.booltostr(this.f19005f));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("TimerOrder", d0.trim(d0.str(this.f19003d, 8, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IsEditOrder", d0.booltostr(this.f19006g));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtEdicionPedido(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtEdicionPedido");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtEdicionPedido(u0 u0Var) {
        super(u0Var, "SdtsdtEdicionPedido");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("PedidosJson", this.f19009j, false, false);
        AddObjectProperty("IsEdicion", Boolean.valueOf(this.f19005f), false, false);
        AddObjectProperty("TimerOrder", Integer.valueOf(this.f19003d), false, false);
        AddObjectProperty("IsEditOrder", Boolean.valueOf(this.f19006g), false, false);
    }
}
