package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.google.firebase.messaging.Constants;
import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtReenviaTokenLogin extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f16317j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16318a;

    /* renamed from: b, reason: collision with root package name */
    protected short f16319b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16320c;

    /* renamed from: d, reason: collision with root package name */
    protected BigDecimal f16321d;

    /* renamed from: e, reason: collision with root package name */
    protected String f16322e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f16323f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f16324g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f16325h;

    /* renamed from: i, reason: collision with root package name */
    protected String f16326i;

    public SdtsdtReenviaTokenLogin() {
        this(new u0(SdtsdtReenviaTokenLogin.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16317j.get(str);
    }

    public boolean getgxTv_SdtsdtReenviaTokenLogin_Error() {
        return this.f16323f;
    }

    public BigDecimal getgxTv_SdtsdtReenviaTokenLogin_Idcliente() {
        return this.f16321d;
    }

    public String getgxTv_SdtsdtReenviaTokenLogin_Mensaje() {
        return this.f16326i;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16326i = "";
        this.f16318a = (byte) 1;
        this.f16321d = h2.k.f28513a;
        this.f16322e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16325h = false;
        this.f16322e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16320c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16322e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16319b = (short) 0;
                this.f16324g = false;
                if (d0.strcmp2(jVar.h0(), "mensaje")) {
                    this.f16326i = jVar.m0();
                    this.f16324g = true;
                    if (t02 > 0) {
                        this.f16319b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), Constants.IPC_BUNDLE_KEY_SEND_ERROR)) {
                    this.f16323f = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f16324g = true;
                    if (t02 > 0) {
                        this.f16319b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "idCliente")) {
                    this.f16321d = h2.k.f(jVar.m0());
                    this.f16324g = true;
                    if (t02 > 0) {
                        this.f16319b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16324g) {
                    this.f16319b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16320c = (short) (this.f16320c + 1);
                if (this.f16319b == 0 || this.f16325h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16322e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16320c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtsdtReenviaTokenLogin_Error(boolean z10) {
        this.f16318a = (byte) 0;
        this.f16323f = z10;
    }

    public void setgxTv_SdtsdtReenviaTokenLogin_Idcliente(BigDecimal bigDecimal) {
        this.f16318a = (byte) 0;
        this.f16321d = bigDecimal;
    }

    public void setgxTv_SdtsdtReenviaTokenLogin_Mensaje(String str) {
        this.f16318a = (byte) 0;
        this.f16326i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtReenviaTokenLogin";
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
        kVar.s("mensaje", this.f16326i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s(Constants.IPC_BUNDLE_KEY_SEND_ERROR, d0.booltostr(this.f16323f));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("idCliente", d0.trim(d0.strNoRound(this.f16321d, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtReenviaTokenLogin(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtReenviaTokenLogin");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtReenviaTokenLogin(u0 u0Var) {
        super(u0Var, "SdtsdtReenviaTokenLogin");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("mensaje", this.f16326i, false, false);
        AddObjectProperty(Constants.IPC_BUNDLE_KEY_SEND_ERROR, Boolean.valueOf(this.f16323f), false, false);
        AddObjectProperty("idCliente", this.f16321d, false, false);
    }
}
