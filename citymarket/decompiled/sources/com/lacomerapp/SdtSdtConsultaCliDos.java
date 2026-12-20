package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSdtConsultaCliDos extends com.genexus.xml.c {

    /* renamed from: m, reason: collision with root package name */
    private static HashMap f15050m = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15051a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f15052b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f15053c;

    /* renamed from: d, reason: collision with root package name */
    protected short f15054d;

    /* renamed from: e, reason: collision with root package name */
    protected short f15055e;

    /* renamed from: f, reason: collision with root package name */
    protected long f15056f;

    /* renamed from: g, reason: collision with root package name */
    protected String f15057g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f15058h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f15059i;

    /* renamed from: j, reason: collision with root package name */
    protected String f15060j;

    /* renamed from: k, reason: collision with root package name */
    protected SdtSdtConsultaCliDos_datosClienteDosVO f15061k;

    /* renamed from: l, reason: collision with root package name */
    protected SdtSdtConsultaCliDos_datosClienteBloqDesbloq f15062l;

    public SdtSdtConsultaCliDos() {
        this(new u0(SdtSdtConsultaCliDos.class));
    }

    public void entitytosdt(b2.d dVar) {
        b2.d dVar2 = (b2.d) dVar.a("datosClienteDosVO");
        if (dVar2 != null) {
            if (this.f15061k == null) {
                this.f15061k = new SdtSdtConsultaCliDos_datosClienteDosVO(this.remoteHandle, this.context);
            }
            this.f15061k.entitytosdt(dVar2);
        }
        setgxTv_SdtSdtConsultaCliDos_Mensaje(dVar.k("mensaje"));
        setgxTv_SdtSdtConsultaCliDos_Estatus(d0.lval(dVar.k("estatus")));
        b2.d dVar3 = (b2.d) dVar.a("datosClienteBloqDesbloq");
        if (dVar3 != null) {
            if (this.f15062l == null) {
                this.f15062l = new SdtSdtConsultaCliDos_datosClienteBloqDesbloq(this.remoteHandle, this.context);
            }
            this.f15062l.entitytosdt(dVar3);
        }
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15050m.get(str);
    }

    public SdtSdtConsultaCliDos_datosClienteBloqDesbloq getgxTv_SdtSdtConsultaCliDos_Datosclientebloqdesbloq() {
        if (this.f15062l == null) {
            this.f15062l = new SdtSdtConsultaCliDos_datosClienteBloqDesbloq(this.remoteHandle, this.context);
        }
        this.f15053c = (byte) 0;
        this.f15052b = (byte) 0;
        return this.f15062l;
    }

    public boolean getgxTv_SdtSdtConsultaCliDos_Datosclientebloqdesbloq_IsNull() {
        return this.f15062l == null;
    }

    public byte getgxTv_SdtSdtConsultaCliDos_Datosclientebloqdesbloq_N() {
        return this.f15053c;
    }

    public SdtSdtConsultaCliDos_datosClienteDosVO getgxTv_SdtSdtConsultaCliDos_Datosclientedosvo() {
        if (this.f15061k == null) {
            this.f15061k = new SdtSdtConsultaCliDos_datosClienteDosVO(this.remoteHandle, this.context);
        }
        this.f15051a = (byte) 0;
        this.f15052b = (byte) 0;
        return this.f15061k;
    }

    public boolean getgxTv_SdtSdtConsultaCliDos_Datosclientedosvo_IsNull() {
        return this.f15061k == null;
    }

    public byte getgxTv_SdtSdtConsultaCliDos_Datosclientedosvo_N() {
        return this.f15051a;
    }

    public long getgxTv_SdtSdtConsultaCliDos_Estatus() {
        return this.f15056f;
    }

    public String getgxTv_SdtSdtConsultaCliDos_Mensaje() {
        return this.f15060j;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f15059i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15051a = (byte) 1;
        this.f15052b = (byte) 1;
        this.f15060j = "";
        this.f15053c = (byte) 1;
        this.f15057g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15059i = false;
        this.f15057g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15055e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15057g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15054d = (short) 0;
                this.f15058h = false;
                if (d0.strcmp2(jVar.h0(), "datosClienteDosVO")) {
                    if (this.f15061k == null) {
                        this.f15061k = new SdtSdtConsultaCliDos_datosClienteDosVO(this.remoteHandle, this.context);
                    }
                    short readxml = this.f15061k.readxml(jVar, "datosClienteDosVO");
                    this.f15058h = true;
                    if (readxml > 0) {
                        this.f15054d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "mensaje")) {
                    this.f15060j = jVar.m0();
                    this.f15058h = true;
                    if (t02 > 0) {
                        this.f15054d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "estatus")) {
                    this.f15056f = getnumericvalue(jVar.m0());
                    this.f15058h = true;
                    if (t02 > 0) {
                        this.f15054d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "datosClienteBloqDesbloq")) {
                    if (this.f15062l == null) {
                        this.f15062l = new SdtSdtConsultaCliDos_datosClienteBloqDesbloq(this.remoteHandle, this.context);
                    }
                    short readxml2 = this.f15062l.readxml(jVar, "datosClienteBloqDesbloq");
                    this.f15058h = true;
                    if (readxml2 > 0) {
                        this.f15054d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15058h) {
                    this.f15054d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15055e = (short) (this.f15055e + 1);
                if (this.f15054d == 0 || this.f15059i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15057g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15055e * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.d j10 = b2.a.f5233a.j("", "SdtConsultaCliDos.datosClienteDosVO", dVar);
        SdtSdtConsultaCliDos_datosClienteDosVO sdtSdtConsultaCliDos_datosClienteDosVO = this.f15061k;
        if (sdtSdtConsultaCliDos_datosClienteDosVO != null) {
            sdtSdtConsultaCliDos_datosClienteDosVO.sdttoentity(j10);
        }
        dVar.b("datosClienteDosVO", j10);
        dVar.b("mensaje", d0.trim(this.f15060j));
        dVar.b("estatus", d0.trim(d0.str(this.f15056f, 10, 0)));
        b2.d j11 = b2.a.f5233a.j("", "SdtConsultaCliDos.datosClienteBloqDesbloq", dVar);
        SdtSdtConsultaCliDos_datosClienteBloqDesbloq sdtSdtConsultaCliDos_datosClienteBloqDesbloq = this.f15062l;
        if (sdtSdtConsultaCliDos_datosClienteBloqDesbloq != null) {
            sdtSdtConsultaCliDos_datosClienteBloqDesbloq.sdttoentity(j11);
        }
        dVar.b("datosClienteBloqDesbloq", j11);
    }

    public void setgxTv_SdtSdtConsultaCliDos_Datosclientebloqdesbloq(SdtSdtConsultaCliDos_datosClienteBloqDesbloq sdtSdtConsultaCliDos_datosClienteBloqDesbloq) {
        this.f15053c = (byte) 0;
        this.f15052b = (byte) 0;
        this.f15062l = sdtSdtConsultaCliDos_datosClienteBloqDesbloq;
    }

    public void setgxTv_SdtSdtConsultaCliDos_Datosclientebloqdesbloq_SetNull() {
        this.f15053c = (byte) 1;
        this.f15062l = null;
    }

    public void setgxTv_SdtSdtConsultaCliDos_Datosclientedosvo(SdtSdtConsultaCliDos_datosClienteDosVO sdtSdtConsultaCliDos_datosClienteDosVO) {
        this.f15051a = (byte) 0;
        this.f15052b = (byte) 0;
        this.f15061k = sdtSdtConsultaCliDos_datosClienteDosVO;
    }

    public void setgxTv_SdtSdtConsultaCliDos_Datosclientedosvo_SetNull() {
        this.f15051a = (byte) 1;
        this.f15061k = null;
    }

    public void setgxTv_SdtSdtConsultaCliDos_Estatus(long j10) {
        this.f15052b = (byte) 0;
        this.f15056f = j10;
    }

    public void setgxTv_SdtSdtConsultaCliDos_Mensaje(String str) {
        this.f15052b = (byte) 0;
        this.f15060j = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtSdtConsultaCliDos(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSdtConsultaCliDos");
        this.f15061k = null;
        this.f15062l = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SdtConsultaCliDos";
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
        if (this.f15061k != null) {
            this.f15061k.writexml(kVar, "datosClienteDosVO", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.s("mensaje", this.f15060j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("estatus", d0.trim(d0.str(this.f15056f, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f15062l != null) {
            this.f15062l.writexml(kVar, "datosClienteBloqDesbloq", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSdtConsultaCliDos(u0 u0Var) {
        super(u0Var, "SdtSdtConsultaCliDos");
        this.f15061k = null;
        this.f15062l = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        SdtSdtConsultaCliDos_datosClienteDosVO sdtSdtConsultaCliDos_datosClienteDosVO = this.f15061k;
        if (sdtSdtConsultaCliDos_datosClienteDosVO != null) {
            AddObjectProperty("datosClienteDosVO", sdtSdtConsultaCliDos_datosClienteDosVO, false, false);
        }
        AddObjectProperty("mensaje", this.f15060j, false, false);
        AddObjectProperty("estatus", Long.valueOf(this.f15056f), false, false);
        SdtSdtConsultaCliDos_datosClienteBloqDesbloq sdtSdtConsultaCliDos_datosClienteBloqDesbloq = this.f15062l;
        if (sdtSdtConsultaCliDos_datosClienteBloqDesbloq != null) {
            AddObjectProperty("datosClienteBloqDesbloq", sdtSdtConsultaCliDos_datosClienteBloqDesbloq, false, false);
        }
    }
}
