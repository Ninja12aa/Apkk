package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTResponseConfig extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f13657k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13658a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f13659b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13660c;

    /* renamed from: d, reason: collision with root package name */
    protected short f13661d;

    /* renamed from: e, reason: collision with root package name */
    protected String f13662e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f13663f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f13664g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f13665h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f13666i;

    /* renamed from: j, reason: collision with root package name */
    protected SdtSDTResponseConfig_horario f13667j;

    public SdtSDTResponseConfig() {
        this(new u0(SdtSDTResponseConfig.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13657k.get(str);
    }

    public boolean getgxTv_SdtSDTResponseConfig_Activo() {
        return this.f13663f;
    }

    public boolean getgxTv_SdtSDTResponseConfig_Enhorario() {
        return this.f13664g;
    }

    public SdtSDTResponseConfig_horario getgxTv_SdtSDTResponseConfig_Horario() {
        if (this.f13667j == null) {
            this.f13667j = new SdtSDTResponseConfig_horario(this.remoteHandle, this.context);
        }
        this.f13659b = (byte) 0;
        this.f13658a = (byte) 0;
        return this.f13667j;
    }

    public boolean getgxTv_SdtSDTResponseConfig_Horario_IsNull() {
        return this.f13667j == null;
    }

    public byte getgxTv_SdtSDTResponseConfig_Horario_N() {
        return this.f13659b;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13658a = (byte) 1;
        this.f13659b = (byte) 1;
        this.f13662e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13666i = false;
        this.f13662e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13661d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13662e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13660c = (short) 0;
                this.f13665h = false;
                if (d0.strcmp2(jVar.h0(), "activo")) {
                    this.f13663f = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f13665h = true;
                    if (t02 > 0) {
                        this.f13660c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "horario")) {
                    if (this.f13667j == null) {
                        this.f13667j = new SdtSDTResponseConfig_horario(this.remoteHandle, this.context);
                    }
                    short readxml = this.f13667j.readxml(jVar, "horario");
                    this.f13665h = true;
                    if (readxml > 0) {
                        this.f13660c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "enHorario")) {
                    this.f13664g = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f13665h = true;
                    if (t02 > 0) {
                        this.f13660c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13665h) {
                    this.f13660c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13661d = (short) (this.f13661d + 1);
                if (this.f13660c == 0 || this.f13666i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13662e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13661d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTResponseConfig_Activo(boolean z10) {
        this.f13658a = (byte) 0;
        this.f13663f = z10;
    }

    public void setgxTv_SdtSDTResponseConfig_Enhorario(boolean z10) {
        this.f13658a = (byte) 0;
        this.f13664g = z10;
    }

    public void setgxTv_SdtSDTResponseConfig_Horario(SdtSDTResponseConfig_horario sdtSDTResponseConfig_horario) {
        this.f13659b = (byte) 0;
        this.f13658a = (byte) 0;
        this.f13667j = sdtSDTResponseConfig_horario;
    }

    public void setgxTv_SdtSDTResponseConfig_Horario_SetNull() {
        this.f13659b = (byte) 1;
        this.f13667j = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTResponseConfig";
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
        kVar.s("activo", d0.booltostr(this.f13663f));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f13667j != null) {
            this.f13667j.writexml(kVar, "horario", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.s("enHorario", d0.booltostr(this.f13664g));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTResponseConfig(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTResponseConfig");
        this.f13667j = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTResponseConfig(u0 u0Var) {
        super(u0Var, "SdtSDTResponseConfig");
        this.f13667j = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("activo", Boolean.valueOf(this.f13663f), false, false);
        SdtSDTResponseConfig_horario sdtSDTResponseConfig_horario = this.f13667j;
        if (sdtSDTResponseConfig_horario != null) {
            AddObjectProperty("horario", sdtSDTResponseConfig_horario, false, false);
        }
        AddObjectProperty("enHorario", Boolean.valueOf(this.f13664g), false, false);
    }
}
