package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTRespuestaValidaCodigo_cupon_cuponera extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f13834j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13835a;

    /* renamed from: b, reason: collision with root package name */
    protected short f13836b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13837c;

    /* renamed from: d, reason: collision with root package name */
    protected BigDecimal f13838d;

    /* renamed from: e, reason: collision with root package name */
    protected String f13839e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f13840f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f13841g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f13842h;

    /* renamed from: i, reason: collision with root package name */
    protected String f13843i;

    public SdtSDTRespuestaValidaCodigo_cupon_cuponera() {
        this(new u0(SdtSDTRespuestaValidaCodigo_cupon_cuponera.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13834j.get(str);
    }

    public boolean getgxTv_SdtSDTRespuestaValidaCodigo_cupon_cuponera_Activo() {
        return this.f13840f;
    }

    public BigDecimal getgxTv_SdtSDTRespuestaValidaCodigo_cupon_cuponera_Id() {
        return this.f13838d;
    }

    public String getgxTv_SdtSDTRespuestaValidaCodigo_cupon_cuponera_Titulo() {
        return this.f13843i;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13835a = (byte) 1;
        this.f13838d = h2.k.f28513a;
        this.f13843i = "";
        this.f13839e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13842h = false;
        this.f13839e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13837c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13839e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13836b = (short) 0;
                this.f13841g = false;
                if (d0.strcmp2(jVar.h0(), "activo")) {
                    this.f13840f = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f13841g = true;
                    if (t02 > 0) {
                        this.f13836b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "id")) {
                    this.f13838d = h2.k.f(jVar.m0());
                    this.f13841g = true;
                    if (t02 > 0) {
                        this.f13836b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "titulo")) {
                    this.f13843i = jVar.m0();
                    this.f13841g = true;
                    if (t02 > 0) {
                        this.f13836b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13841g) {
                    this.f13836b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13837c = (short) (this.f13837c + 1);
                if (this.f13836b == 0 || this.f13842h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13839e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13837c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTRespuestaValidaCodigo_cupon_cuponera_Activo(boolean z10) {
        this.f13835a = (byte) 0;
        this.f13840f = z10;
    }

    public void setgxTv_SdtSDTRespuestaValidaCodigo_cupon_cuponera_Id(BigDecimal bigDecimal) {
        this.f13835a = (byte) 0;
        this.f13838d = bigDecimal;
    }

    public void setgxTv_SdtSDTRespuestaValidaCodigo_cupon_cuponera_Titulo(String str) {
        this.f13835a = (byte) 0;
        this.f13843i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtSDTRespuestaValidaCodigo_cupon_cuponera(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTRespuestaValidaCodigo_cupon_cuponera");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTRespuestaValidaCodigo.cupon.cuponera";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("activo", d0.booltostr(this.f13840f));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("id", d0.trim(d0.strNoRound(this.f13838d, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("titulo", this.f13843i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTRespuestaValidaCodigo_cupon_cuponera(u0 u0Var) {
        super(u0Var, "SdtSDTRespuestaValidaCodigo_cupon_cuponera");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("activo", Boolean.valueOf(this.f13840f), false, false);
        AddObjectProperty("id", this.f13838d, false, false);
        AddObjectProperty("titulo", this.f13843i, false, false);
    }
}
