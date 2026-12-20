package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsdt_OutFechaHora extends com.genexus.xml.c {

    /* renamed from: o, reason: collision with root package name */
    private static HashMap f16609o = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16610a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f16611b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f16612c;

    /* renamed from: d, reason: collision with root package name */
    protected short f16613d;

    /* renamed from: e, reason: collision with root package name */
    protected short f16614e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f16615f;

    /* renamed from: g, reason: collision with root package name */
    protected String f16616g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f16617h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f16618i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f16619j;

    /* renamed from: k, reason: collision with root package name */
    protected String f16620k;

    /* renamed from: l, reason: collision with root package name */
    protected String f16621l;

    /* renamed from: m, reason: collision with root package name */
    protected h2.p f16622m;

    /* renamed from: n, reason: collision with root package name */
    protected h2.p f16623n;

    public Sdtsdt_OutFechaHora() {
        this(new u0(Sdtsdt_OutFechaHora.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16609o.get(str);
    }

    public BigDecimal getgxTv_Sdtsdt_OutFechaHora_Costo() {
        return this.f16615f;
    }

    public String getgxTv_Sdtsdt_OutFechaHora_Msgv() {
        return this.f16620k;
    }

    public boolean getgxTv_Sdtsdt_OutFechaHora_Ocurrioerror() {
        return this.f16617h;
    }

    public String getgxTv_Sdtsdt_OutFechaHora_Resseguridadjson() {
        return this.f16621l;
    }

    public h2.p getgxTv_Sdtsdt_OutFechaHora_Sdtfechasenv() {
        if (this.f16622m == null) {
            this.f16622m = new h2.p(SdtSDTFechasEnv_SDTFechasEnvItem.class, "SDTFechasEnvItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f16610a = (byte) 0;
        this.f16611b = (byte) 0;
        return this.f16622m;
    }

    public boolean getgxTv_Sdtsdt_OutFechaHora_Sdtfechasenv_IsNull() {
        return this.f16622m == null;
    }

    public byte getgxTv_Sdtsdt_OutFechaHora_Sdtfechasenv_N() {
        return this.f16610a;
    }

    public h2.p getgxTv_Sdtsdt_OutFechaHora_Sdthorariosenv() {
        if (this.f16623n == null) {
            this.f16623n = new h2.p(SdtSDTHorariosEnv_SDTHorariosEnvItem.class, "SDTHorariosEnvItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f16612c = (byte) 0;
        this.f16611b = (byte) 0;
        return this.f16623n;
    }

    public boolean getgxTv_Sdtsdt_OutFechaHora_Sdthorariosenv_IsNull() {
        return this.f16623n == null;
    }

    public byte getgxTv_Sdtsdt_OutFechaHora_Sdthorariosenv_N() {
        return this.f16612c;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16610a = (byte) 1;
        this.f16611b = (byte) 1;
        this.f16620k = "";
        this.f16615f = h2.k.f28513a;
        this.f16612c = (byte) 1;
        this.f16621l = "";
        this.f16616g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16619j = false;
        this.f16616g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16614e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16616g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16613d = (short) 0;
                this.f16618i = false;
                if (d0.strcmp2(jVar.h0(), "SdtFechasEnv")) {
                    if (this.f16622m == null) {
                        this.f16622m = new h2.p(SdtSDTFechasEnv_SDTFechasEnvItem.class, "SDTFechasEnvItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f16622m.S(jVar, "SdtFechasEnv");
                    }
                    this.f16618i = true;
                    if (t02 > 0) {
                        this.f16613d = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "SdtFechasEnv")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "OcurrioError")) {
                    this.f16617h = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f16618i = true;
                    if (t02 > 0) {
                        this.f16613d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "msgV")) {
                    this.f16620k = jVar.m0();
                    this.f16618i = true;
                    if (t02 > 0) {
                        this.f16613d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Costo")) {
                    this.f16615f = h2.k.f(jVar.m0());
                    this.f16618i = true;
                    if (t02 > 0) {
                        this.f16613d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SDTHorariosEnv")) {
                    if (this.f16623n == null) {
                        this.f16623n = new h2.p(SdtSDTHorariosEnv_SDTHorariosEnvItem.class, "SDTHorariosEnvItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f16623n.S(jVar, "SDTHorariosEnv");
                    }
                    this.f16618i = true;
                    if (t02 > 0) {
                        this.f16613d = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "SDTHorariosEnv")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "ResSeguridadJSON")) {
                    this.f16621l = jVar.m0();
                    this.f16618i = true;
                    if (t02 > 0) {
                        this.f16613d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16618i) {
                    this.f16613d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16614e = (short) (this.f16614e + 1);
                if (this.f16613d == 0 || this.f16619j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16616g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16614e * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_Sdtsdt_OutFechaHora_Costo(BigDecimal bigDecimal) {
        this.f16611b = (byte) 0;
        this.f16615f = bigDecimal;
    }

    public void setgxTv_Sdtsdt_OutFechaHora_Msgv(String str) {
        this.f16611b = (byte) 0;
        this.f16620k = str;
    }

    public void setgxTv_Sdtsdt_OutFechaHora_Ocurrioerror(boolean z10) {
        this.f16611b = (byte) 0;
        this.f16617h = z10;
    }

    public void setgxTv_Sdtsdt_OutFechaHora_Resseguridadjson(String str) {
        this.f16611b = (byte) 0;
        this.f16621l = str;
    }

    public void setgxTv_Sdtsdt_OutFechaHora_Sdtfechasenv(h2.p pVar) {
        this.f16610a = (byte) 0;
        this.f16611b = (byte) 0;
        this.f16622m = pVar;
    }

    public void setgxTv_Sdtsdt_OutFechaHora_Sdtfechasenv_SetNull() {
        this.f16610a = (byte) 1;
        this.f16622m = null;
    }

    public void setgxTv_Sdtsdt_OutFechaHora_Sdthorariosenv(h2.p pVar) {
        this.f16612c = (byte) 0;
        this.f16611b = (byte) 0;
        this.f16623n = pVar;
    }

    public void setgxTv_Sdtsdt_OutFechaHora_Sdthorariosenv_SetNull() {
        this.f16612c = (byte) 1;
        this.f16623n = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdt_OutFechaHora";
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
        if (this.f16622m != null) {
            this.f16622m.e0(kVar, "SdtFechasEnv", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario", z10);
        }
        kVar.s("OcurrioError", d0.booltostr(this.f16617h));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("msgV", this.f16620k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Costo", d0.trim(d0.strNoRound(this.f16615f, 10, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f16623n != null) {
            this.f16623n.e0(kVar, "SDTHorariosEnv", d0.strcmp(str2, "LaComerApp_PerfHorario") != 0 ? "LaComerApp_PerfHorario" : "[*:nosend]LaComerApp_PerfHorario", z10);
        }
        kVar.s("ResSeguridadJSON", this.f16621l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public Sdtsdt_OutFechaHora(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsdt_OutFechaHora");
        this.f16622m = null;
        this.f16623n = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public Sdtsdt_OutFechaHora(u0 u0Var) {
        super(u0Var, "Sdtsdt_OutFechaHora");
        this.f16622m = null;
        this.f16623n = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.f16622m;
        if (pVar != null) {
            AddObjectProperty("SdtFechasEnv", pVar, false, false);
        }
        AddObjectProperty("OcurrioError", Boolean.valueOf(this.f16617h), false, false);
        AddObjectProperty("msgV", this.f16620k, false, false);
        AddObjectProperty("Costo", this.f16615f, false, false);
        h2.p pVar2 = this.f16623n;
        if (pVar2 != null) {
            AddObjectProperty("SDTHorariosEnv", pVar2, false, false);
        }
        AddObjectProperty("ResSeguridadJSON", this.f16621l, false, false);
    }
}
