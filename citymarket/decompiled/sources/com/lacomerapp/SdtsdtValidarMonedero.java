package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtValidarMonedero extends com.genexus.xml.c {

    /* renamed from: o, reason: collision with root package name */
    private static HashMap f16469o = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16470a;

    /* renamed from: b, reason: collision with root package name */
    protected short f16471b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16472c;

    /* renamed from: d, reason: collision with root package name */
    protected long f16473d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f16474e;

    /* renamed from: f, reason: collision with root package name */
    protected String f16475f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f16476g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f16477h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f16478i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f16479j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f16480k;

    /* renamed from: l, reason: collision with root package name */
    protected String f16481l;

    /* renamed from: m, reason: collision with root package name */
    protected String f16482m;

    /* renamed from: n, reason: collision with root package name */
    protected String f16483n;

    public SdtsdtValidarMonedero() {
        this(new u0(SdtsdtValidarMonedero.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16469o.get(str);
    }

    public long getgxTv_SdtsdtValidarMonedero_Clienteid() {
        return this.f16473d;
    }

    public String getgxTv_SdtsdtValidarMonedero_Cuentaemail() {
        return this.f16482m;
    }

    public String getgxTv_SdtsdtValidarMonedero_Cuentamonedero() {
        return this.f16481l;
    }

    public String getgxTv_SdtsdtValidarMonedero_Fechanacimiento() {
        return this.f16483n;
    }

    public boolean getgxTv_SdtsdtValidarMonedero_Fechanacimientovisible() {
        return this.f16477h;
    }

    public BigDecimal getgxTv_SdtsdtValidarMonedero_Importetotal() {
        return this.f16474e;
    }

    public boolean getgxTv_SdtsdtValidarMonedero_Monederodiferente() {
        return this.f16476g;
    }

    public boolean getgxTv_SdtsdtValidarMonedero_Validasaldo() {
        return this.f16478i;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f16480k = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16470a = (byte) 1;
        this.f16481l = "";
        this.f16482m = "";
        this.f16483n = "";
        this.f16474e = h2.k.f28513a;
        this.f16475f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16480k = false;
        this.f16475f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16472c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16475f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16471b = (short) 0;
                this.f16479j = false;
                if (d0.strcmp2(jVar.h0(), "ClienteID")) {
                    this.f16473d = getnumericvalue(jVar.m0());
                    this.f16479j = true;
                    if (t02 > 0) {
                        this.f16471b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CuentaMonedero")) {
                    this.f16481l = jVar.m0();
                    this.f16479j = true;
                    if (t02 > 0) {
                        this.f16471b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CuentaEmail")) {
                    this.f16482m = jVar.m0();
                    this.f16479j = true;
                    if (t02 > 0) {
                        this.f16471b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "MonederoDiferente")) {
                    this.f16476g = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f16479j = true;
                    if (t02 > 0) {
                        this.f16471b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "FechaNacimientoVisible")) {
                    this.f16477h = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f16479j = true;
                    if (t02 > 0) {
                        this.f16471b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "FechaNacimiento")) {
                    this.f16483n = jVar.m0();
                    this.f16479j = true;
                    if (t02 > 0) {
                        this.f16471b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ImporteTotal")) {
                    this.f16474e = h2.k.f(jVar.m0());
                    this.f16479j = true;
                    if (t02 > 0) {
                        this.f16471b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ValidaSaldo")) {
                    this.f16478i = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f16479j = true;
                    if (t02 > 0) {
                        this.f16471b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16479j) {
                    this.f16471b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16472c = (short) (this.f16472c + 1);
                if (this.f16471b == 0 || this.f16480k) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16475f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16472c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtsdtValidarMonedero_Clienteid(long j10) {
        this.f16470a = (byte) 0;
        this.f16473d = j10;
    }

    public void setgxTv_SdtsdtValidarMonedero_Cuentaemail(String str) {
        this.f16470a = (byte) 0;
        this.f16482m = str;
    }

    public void setgxTv_SdtsdtValidarMonedero_Cuentamonedero(String str) {
        this.f16470a = (byte) 0;
        this.f16481l = str;
    }

    public void setgxTv_SdtsdtValidarMonedero_Fechanacimiento(String str) {
        this.f16470a = (byte) 0;
        this.f16483n = str;
    }

    public void setgxTv_SdtsdtValidarMonedero_Fechanacimientovisible(boolean z10) {
        this.f16470a = (byte) 0;
        this.f16477h = z10;
    }

    public void setgxTv_SdtsdtValidarMonedero_Importetotal(BigDecimal bigDecimal) {
        this.f16470a = (byte) 0;
        this.f16474e = bigDecimal;
    }

    public void setgxTv_SdtsdtValidarMonedero_Monederodiferente(boolean z10) {
        this.f16470a = (byte) 0;
        this.f16476g = z10;
    }

    public void setgxTv_SdtsdtValidarMonedero_Validasaldo(boolean z10) {
        this.f16470a = (byte) 0;
        this.f16478i = z10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtValidarMonedero";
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
        kVar.s("ClienteID", d0.trim(d0.str(this.f16473d, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CuentaMonedero", this.f16481l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CuentaEmail", this.f16482m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("MonederoDiferente", d0.booltostr(this.f16476g));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("FechaNacimientoVisible", d0.booltostr(this.f16477h));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("FechaNacimiento", this.f16483n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ImporteTotal", d0.trim(d0.strNoRound(this.f16474e, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ValidaSaldo", d0.booltostr(this.f16478i));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtValidarMonedero(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtValidarMonedero");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtValidarMonedero(u0 u0Var) {
        super(u0Var, "SdtsdtValidarMonedero");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("ClienteID", Long.valueOf(this.f16473d), false, false);
        AddObjectProperty("CuentaMonedero", this.f16481l, false, false);
        AddObjectProperty("CuentaEmail", this.f16482m, false, false);
        AddObjectProperty("MonederoDiferente", Boolean.valueOf(this.f16476g), false, false);
        AddObjectProperty("FechaNacimientoVisible", Boolean.valueOf(this.f16477h), false, false);
        AddObjectProperty("FechaNacimiento", this.f16483n, false, false);
        AddObjectProperty("ImporteTotal", d0.ltrim(d0.strNoRound(this.f16474e, 18, 2)), false, false);
        AddObjectProperty("ValidaSaldo", Boolean.valueOf(this.f16478i), false, false);
    }
}
