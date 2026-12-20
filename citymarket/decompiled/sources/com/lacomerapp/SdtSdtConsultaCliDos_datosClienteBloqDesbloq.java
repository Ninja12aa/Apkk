package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSdtConsultaCliDos_datosClienteBloqDesbloq extends com.genexus.xml.c {

    /* renamed from: q, reason: collision with root package name */
    private static HashMap f15063q = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15064a;

    /* renamed from: b, reason: collision with root package name */
    protected short f15065b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15066c;

    /* renamed from: d, reason: collision with root package name */
    protected String f15067d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f15068e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f15069f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f15070g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f15071h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f15072i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f15073j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f15074k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f15075l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f15076m;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f15077n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f15078o;

    /* renamed from: p, reason: collision with root package name */
    protected boolean f15079p;

    public SdtSdtConsultaCliDos_datosClienteBloqDesbloq() {
        this(new u0(SdtSdtConsultaCliDos_datosClienteBloqDesbloq.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtSdtConsultaCliDos_datosClienteBloqDesbloq_Infopromo(d0.boolval(dVar.k("infoPromo")));
        setgxTv_SdtSdtConsultaCliDos_datosClienteBloqDesbloq_Apmaterno(d0.boolval(dVar.k("apMaterno")));
        setgxTv_SdtSdtConsultaCliDos_datosClienteBloqDesbloq_Fecnac(d0.boolval(dVar.k("fecNac")));
        setgxTv_SdtSdtConsultaCliDos_datosClienteBloqDesbloq_Inapam(d0.boolval(dVar.k("inapam")));
        setgxTv_SdtSdtConsultaCliDos_datosClienteBloqDesbloq_Telcas(d0.boolval(dVar.k("telCas")));
        setgxTv_SdtSdtConsultaCliDos_datosClienteBloqDesbloq_Sexo(d0.boolval(dVar.k("sexo")));
        setgxTv_SdtSdtConsultaCliDos_datosClienteBloqDesbloq_Nombre(d0.boolval(dVar.k("nombre")));
        setgxTv_SdtSdtConsultaCliDos_datosClienteBloqDesbloq_Appaterno(d0.boolval(dVar.k("apPaterno")));
        setgxTv_SdtSdtConsultaCliDos_datosClienteBloqDesbloq_Email(d0.boolval(dVar.k("EMail")));
        setgxTv_SdtSdtConsultaCliDos_datosClienteBloqDesbloq_Nleal(d0.boolval(dVar.k("NLeal")));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15063q.get(str);
    }

    public boolean getgxTv_SdtSdtConsultaCliDos_datosClienteBloqDesbloq_Apmaterno() {
        return this.f15069f;
    }

    public boolean getgxTv_SdtSdtConsultaCliDos_datosClienteBloqDesbloq_Appaterno() {
        return this.f15075l;
    }

    public boolean getgxTv_SdtSdtConsultaCliDos_datosClienteBloqDesbloq_Email() {
        return this.f15076m;
    }

    public boolean getgxTv_SdtSdtConsultaCliDos_datosClienteBloqDesbloq_Fecnac() {
        return this.f15070g;
    }

    public boolean getgxTv_SdtSdtConsultaCliDos_datosClienteBloqDesbloq_Inapam() {
        return this.f15071h;
    }

    public boolean getgxTv_SdtSdtConsultaCliDos_datosClienteBloqDesbloq_Infopromo() {
        return this.f15068e;
    }

    public boolean getgxTv_SdtSdtConsultaCliDos_datosClienteBloqDesbloq_Nleal() {
        return this.f15077n;
    }

    public boolean getgxTv_SdtSdtConsultaCliDos_datosClienteBloqDesbloq_Nombre() {
        return this.f15074k;
    }

    public boolean getgxTv_SdtSdtConsultaCliDos_datosClienteBloqDesbloq_Sexo() {
        return this.f15073j;
    }

    public boolean getgxTv_SdtSdtConsultaCliDos_datosClienteBloqDesbloq_Telcas() {
        return this.f15072i;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15064a = (byte) 1;
        this.f15067d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15079p = false;
        this.f15067d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15066c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15067d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15065b = (short) 0;
                this.f15078o = false;
                if (d0.strcmp2(jVar.h0(), "infoPromo")) {
                    this.f15068e = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f15078o = true;
                    if (t02 > 0) {
                        this.f15065b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "apMaterno")) {
                    this.f15069f = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f15078o = true;
                    if (t02 > 0) {
                        this.f15065b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "fecNac")) {
                    this.f15070g = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f15078o = true;
                    if (t02 > 0) {
                        this.f15065b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "inapam")) {
                    this.f15071h = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f15078o = true;
                    if (t02 > 0) {
                        this.f15065b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "telCas")) {
                    this.f15072i = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f15078o = true;
                    if (t02 > 0) {
                        this.f15065b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "sexo")) {
                    this.f15073j = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f15078o = true;
                    if (t02 > 0) {
                        this.f15065b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "nombre")) {
                    this.f15074k = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f15078o = true;
                    if (t02 > 0) {
                        this.f15065b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "apPaterno")) {
                    this.f15075l = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f15078o = true;
                    if (t02 > 0) {
                        this.f15065b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "EMail")) {
                    this.f15076m = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f15078o = true;
                    if (t02 > 0) {
                        this.f15065b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "NLeal")) {
                    this.f15077n = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f15078o = true;
                    if (t02 > 0) {
                        this.f15065b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15078o) {
                    this.f15065b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15066c = (short) (this.f15066c + 1);
                if (this.f15065b == 0 || this.f15079p) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15067d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15066c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("infoPromo", d0.trim(d0.booltostr(this.f15068e)));
        dVar.b("apMaterno", d0.trim(d0.booltostr(this.f15069f)));
        dVar.b("fecNac", d0.trim(d0.booltostr(this.f15070g)));
        dVar.b("inapam", d0.trim(d0.booltostr(this.f15071h)));
        dVar.b("telCas", d0.trim(d0.booltostr(this.f15072i)));
        dVar.b("sexo", d0.trim(d0.booltostr(this.f15073j)));
        dVar.b("nombre", d0.trim(d0.booltostr(this.f15074k)));
        dVar.b("apPaterno", d0.trim(d0.booltostr(this.f15075l)));
        dVar.b("EMail", d0.trim(d0.booltostr(this.f15076m)));
        dVar.b("NLeal", d0.trim(d0.booltostr(this.f15077n)));
    }

    public void setgxTv_SdtSdtConsultaCliDos_datosClienteBloqDesbloq_Apmaterno(boolean z10) {
        this.f15064a = (byte) 0;
        this.f15069f = z10;
    }

    public void setgxTv_SdtSdtConsultaCliDos_datosClienteBloqDesbloq_Appaterno(boolean z10) {
        this.f15064a = (byte) 0;
        this.f15075l = z10;
    }

    public void setgxTv_SdtSdtConsultaCliDos_datosClienteBloqDesbloq_Email(boolean z10) {
        this.f15064a = (byte) 0;
        this.f15076m = z10;
    }

    public void setgxTv_SdtSdtConsultaCliDos_datosClienteBloqDesbloq_Fecnac(boolean z10) {
        this.f15064a = (byte) 0;
        this.f15070g = z10;
    }

    public void setgxTv_SdtSdtConsultaCliDos_datosClienteBloqDesbloq_Inapam(boolean z10) {
        this.f15064a = (byte) 0;
        this.f15071h = z10;
    }

    public void setgxTv_SdtSdtConsultaCliDos_datosClienteBloqDesbloq_Infopromo(boolean z10) {
        this.f15064a = (byte) 0;
        this.f15068e = z10;
    }

    public void setgxTv_SdtSdtConsultaCliDos_datosClienteBloqDesbloq_Nleal(boolean z10) {
        this.f15064a = (byte) 0;
        this.f15077n = z10;
    }

    public void setgxTv_SdtSdtConsultaCliDos_datosClienteBloqDesbloq_Nombre(boolean z10) {
        this.f15064a = (byte) 0;
        this.f15074k = z10;
    }

    public void setgxTv_SdtSdtConsultaCliDos_datosClienteBloqDesbloq_Sexo(boolean z10) {
        this.f15064a = (byte) 0;
        this.f15073j = z10;
    }

    public void setgxTv_SdtSdtConsultaCliDos_datosClienteBloqDesbloq_Telcas(boolean z10) {
        this.f15064a = (byte) 0;
        this.f15072i = z10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtSdtConsultaCliDos_datosClienteBloqDesbloq(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSdtConsultaCliDos_datosClienteBloqDesbloq");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SdtConsultaCliDos.datosClienteBloqDesbloq";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("infoPromo", d0.booltostr(this.f15068e));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("apMaterno", d0.booltostr(this.f15069f));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("fecNac", d0.booltostr(this.f15070g));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("inapam", d0.booltostr(this.f15071h));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("telCas", d0.booltostr(this.f15072i));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("sexo", d0.booltostr(this.f15073j));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("nombre", d0.booltostr(this.f15074k));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("apPaterno", d0.booltostr(this.f15075l));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("EMail", d0.booltostr(this.f15076m));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("NLeal", d0.booltostr(this.f15077n));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSdtConsultaCliDos_datosClienteBloqDesbloq(u0 u0Var) {
        super(u0Var, "SdtSdtConsultaCliDos_datosClienteBloqDesbloq");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("infoPromo", Boolean.valueOf(this.f15068e), false, false);
        AddObjectProperty("apMaterno", Boolean.valueOf(this.f15069f), false, false);
        AddObjectProperty("fecNac", Boolean.valueOf(this.f15070g), false, false);
        AddObjectProperty("inapam", Boolean.valueOf(this.f15071h), false, false);
        AddObjectProperty("telCas", Boolean.valueOf(this.f15072i), false, false);
        AddObjectProperty("sexo", Boolean.valueOf(this.f15073j), false, false);
        AddObjectProperty("nombre", Boolean.valueOf(this.f15074k), false, false);
        AddObjectProperty("apPaterno", Boolean.valueOf(this.f15075l), false, false);
        AddObjectProperty("EMail", Boolean.valueOf(this.f15076m), false, false);
        AddObjectProperty("NLeal", Boolean.valueOf(this.f15077n), false, false);
    }
}
