package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSdtConsultaCtaBoni extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f15104k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15105a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f15106b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15107c;

    /* renamed from: d, reason: collision with root package name */
    protected short f15108d;

    /* renamed from: e, reason: collision with root package name */
    protected long f15109e;

    /* renamed from: f, reason: collision with root package name */
    protected String f15110f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f15111g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f15112h;

    /* renamed from: i, reason: collision with root package name */
    protected String f15113i;

    /* renamed from: j, reason: collision with root package name */
    protected h2.p f15114j;

    public SdtSdtConsultaCtaBoni() {
        this(new u0(SdtSdtConsultaCtaBoni.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15104k.get(str);
    }

    public h2.p getgxTv_SdtSdtConsultaCtaBoni_Movimientosbonivo() {
        if (this.f15114j == null) {
            this.f15114j = new h2.p(SdtSdtConsultaCtaBoni_movimientosBoniVOItem.class, "SdtConsultaCtaBoni.movimientosBoniVOItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f15106b = (byte) 0;
        this.f15105a = (byte) 0;
        return this.f15114j;
    }

    public boolean getgxTv_SdtSdtConsultaCtaBoni_Movimientosbonivo_IsNull() {
        return this.f15114j == null;
    }

    public byte getgxTv_SdtSdtConsultaCtaBoni_Movimientosbonivo_N() {
        return this.f15106b;
    }

    public long getgxTv_SdtSdtConsultaCtaBoni_Noempleado() {
        return this.f15109e;
    }

    public String getgxTv_SdtSdtConsultaCtaBoni_Nombre() {
        return this.f15113i;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f15112h = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15113i = "";
        this.f15105a = (byte) 1;
        this.f15106b = (byte) 1;
        this.f15110f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15112h = false;
        this.f15110f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15108d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15110f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15107c = (short) 0;
                this.f15111g = false;
                if (d0.strcmp2(jVar.h0(), "nombre")) {
                    this.f15113i = jVar.m0();
                    this.f15111g = true;
                    if (t02 > 0) {
                        this.f15107c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "noEmpleado")) {
                    this.f15109e = getnumericvalue(jVar.m0());
                    this.f15111g = true;
                    if (t02 > 0) {
                        this.f15107c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "movimientosBoniVO")) {
                    if (this.f15114j == null) {
                        this.f15114j = new h2.p(SdtSdtConsultaCtaBoni_movimientosBoniVOItem.class, "SdtConsultaCtaBoni.movimientosBoniVOItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f15114j.T(jVar, "movimientosBoniVO", "movimientosBoniVOItem");
                    }
                    this.f15111g = true;
                    if (t02 > 0) {
                        this.f15107c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "movimientosBoniVO")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f15111g) {
                    this.f15107c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15108d = (short) (this.f15108d + 1);
                if (this.f15107c == 0 || this.f15112h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15110f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15108d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("nombre", d0.trim(this.f15113i));
        dVar.b("noEmpleado", d0.trim(d0.str(this.f15109e, 12, 0)));
        b2.e f10 = b2.a.f5233a.f();
        if (this.f15114j != null) {
            for (int i10 = 0; i10 < this.f15114j.size(); i10++) {
                SdtSdtConsultaCtaBoni_movimientosBoniVOItem sdtSdtConsultaCtaBoni_movimientosBoniVOItem = (SdtSdtConsultaCtaBoni_movimientosBoniVOItem) this.f15114j.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SdtConsultaCtaBoni.movimientosBoniVOItem", dVar, f10);
                sdtSdtConsultaCtaBoni_movimientosBoniVOItem.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("movimientosBoniVO", f10);
    }

    public void setgxTv_SdtSdtConsultaCtaBoni_Movimientosbonivo(h2.p pVar) {
        this.f15106b = (byte) 0;
        this.f15105a = (byte) 0;
        this.f15114j = pVar;
    }

    public void setgxTv_SdtSdtConsultaCtaBoni_Movimientosbonivo_SetNull() {
        this.f15106b = (byte) 1;
        this.f15114j = null;
    }

    public void setgxTv_SdtSdtConsultaCtaBoni_Noempleado(long j10) {
        this.f15105a = (byte) 0;
        this.f15109e = j10;
    }

    public void setgxTv_SdtSdtConsultaCtaBoni_Nombre(String str) {
        this.f15105a = (byte) 0;
        this.f15113i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtSdtConsultaCtaBoni(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSdtConsultaCtaBoni");
        this.f15114j = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SdtConsultaCtaBoni";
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
        kVar.s("nombre", this.f15113i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("noEmpleado", d0.trim(d0.str(this.f15109e, 12, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f15114j != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f15114j.f0(kVar, "movimientosBoniVO", str3, "movimientosBoniVOItem", str3);
        }
        kVar.t();
    }

    public SdtSdtConsultaCtaBoni(u0 u0Var) {
        super(u0Var, "SdtSdtConsultaCtaBoni");
        this.f15114j = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("nombre", this.f15113i, false, false);
        AddObjectProperty("noEmpleado", Long.valueOf(this.f15109e), false, false);
        h2.p pVar = this.f15114j;
        if (pVar != null) {
            AddObjectProperty("movimientosBoniVO", pVar, false, false);
        }
    }
}
