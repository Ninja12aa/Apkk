package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTAlertaMensaje extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f12208k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12209a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f12210b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f12211c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f12212d;

    /* renamed from: e, reason: collision with root package name */
    protected short f12213e;

    /* renamed from: f, reason: collision with root package name */
    protected short f12214f;

    /* renamed from: g, reason: collision with root package name */
    protected String f12215g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f12216h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f12217i;

    /* renamed from: j, reason: collision with root package name */
    protected String f12218j;

    public SdtSDTAlertaMensaje() {
        this(new u0(SdtSDTAlertaMensaje.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12208k.get(str);
    }

    public byte getgxTv_SdtSDTAlertaMensaje_Confirmartipo() {
        return this.f12211c;
    }

    public String getgxTv_SdtSDTAlertaMensaje_Detallemensaje() {
        return this.f12218j;
    }

    public byte getgxTv_SdtSDTAlertaMensaje_Mensajetipo() {
        return this.f12210b;
    }

    public byte getgxTv_SdtSDTAlertaMensaje_Multipletipo() {
        return this.f12212d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f12217i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12218j = "";
        this.f12209a = (byte) 1;
        this.f12215g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12217i = false;
        this.f12215g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12214f = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12215g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12213e = (short) 0;
                this.f12216h = false;
                if (d0.strcmp2(jVar.h0(), "DetalleMensaje")) {
                    this.f12218j = jVar.m0();
                    this.f12216h = true;
                    if (t02 > 0) {
                        this.f12213e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "MensajeTipo")) {
                    this.f12210b = (byte) getnumericvalue(jVar.m0());
                    this.f12216h = true;
                    if (t02 > 0) {
                        this.f12213e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ConfirmarTipo")) {
                    this.f12211c = (byte) getnumericvalue(jVar.m0());
                    this.f12216h = true;
                    if (t02 > 0) {
                        this.f12213e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "MultipleTipo")) {
                    this.f12212d = (byte) getnumericvalue(jVar.m0());
                    this.f12216h = true;
                    if (t02 > 0) {
                        this.f12213e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12216h) {
                    this.f12213e = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12214f = (short) (this.f12214f + 1);
                if (this.f12213e == 0 || this.f12217i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12215g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12214f * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("DetalleMensaje", d0.trim(this.f12218j));
        dVar.b("MensajeTipo", d0.trim(d0.str(this.f12210b, 1, 0)));
        dVar.b("ConfirmarTipo", d0.trim(d0.str(this.f12211c, 2, 0)));
        dVar.b("MultipleTipo", d0.trim(d0.str(this.f12212d, 2, 0)));
    }

    public void setgxTv_SdtSDTAlertaMensaje_Confirmartipo(byte b10) {
        this.f12209a = (byte) 0;
        this.f12211c = b10;
    }

    public void setgxTv_SdtSDTAlertaMensaje_Detallemensaje(String str) {
        this.f12209a = (byte) 0;
        this.f12218j = str;
    }

    public void setgxTv_SdtSDTAlertaMensaje_Mensajetipo(byte b10) {
        this.f12209a = (byte) 0;
        this.f12210b = b10;
    }

    public void setgxTv_SdtSDTAlertaMensaje_Multipletipo(byte b10) {
        this.f12209a = (byte) 0;
        this.f12212d = b10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTAlertaMensaje";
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
        kVar.s("DetalleMensaje", this.f12218j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("MensajeTipo", d0.trim(d0.str(this.f12210b, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ConfirmarTipo", d0.trim(d0.str(this.f12211c, 2, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("MultipleTipo", d0.trim(d0.str(this.f12212d, 2, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTAlertaMensaje(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTAlertaMensaje");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTAlertaMensaje(u0 u0Var) {
        super(u0Var, "SdtSDTAlertaMensaje");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("DetalleMensaje", this.f12218j, false, false);
        AddObjectProperty("MensajeTipo", Byte.valueOf(this.f12210b), false, false);
        AddObjectProperty("ConfirmarTipo", Byte.valueOf(this.f12211c), false, false);
        AddObjectProperty("MultipleTipo", Byte.valueOf(this.f12212d), false, false);
    }
}
