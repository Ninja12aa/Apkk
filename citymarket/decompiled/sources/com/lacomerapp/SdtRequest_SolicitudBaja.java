package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtRequest_SolicitudBaja extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f10156j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10157a;

    /* renamed from: b, reason: collision with root package name */
    protected short f10158b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10159c;

    /* renamed from: d, reason: collision with root package name */
    protected long f10160d;

    /* renamed from: e, reason: collision with root package name */
    protected String f10161e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f10162f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f10163g;

    /* renamed from: h, reason: collision with root package name */
    protected String f10164h;

    /* renamed from: i, reason: collision with root package name */
    protected String f10165i;

    public SdtRequest_SolicitudBaja() {
        this(new u0(SdtRequest_SolicitudBaja.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10156j.get(str);
    }

    public String getgxTv_SdtRequest_SolicitudBaja_Correo() {
        return this.f10164h;
    }

    public long getgxTv_SdtRequest_SolicitudBaja_Idcliente() {
        return this.f10160d;
    }

    public String getgxTv_SdtRequest_SolicitudBaja_Motivo() {
        return this.f10165i;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f10163g = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10157a = (byte) 1;
        this.f10164h = "";
        this.f10165i = "";
        this.f10161e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10163g = false;
        this.f10161e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10159c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10161e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10158b = (short) 0;
                this.f10162f = false;
                if (d0.strcmp2(jVar.h0(), "idCliente")) {
                    this.f10160d = getnumericvalue(jVar.m0());
                    this.f10162f = true;
                    if (t02 > 0) {
                        this.f10158b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "correo")) {
                    this.f10164h = jVar.m0();
                    this.f10162f = true;
                    if (t02 > 0) {
                        this.f10158b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "motivo")) {
                    this.f10165i = jVar.m0();
                    this.f10162f = true;
                    if (t02 > 0) {
                        this.f10158b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10162f) {
                    this.f10158b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10159c = (short) (this.f10159c + 1);
                if (this.f10158b == 0 || this.f10163g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10161e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10159c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtRequest_SolicitudBaja_Correo(String str) {
        this.f10157a = (byte) 0;
        this.f10164h = str;
    }

    public void setgxTv_SdtRequest_SolicitudBaja_Idcliente(long j10) {
        this.f10157a = (byte) 0;
        this.f10160d = j10;
    }

    public void setgxTv_SdtRequest_SolicitudBaja_Motivo(String str) {
        this.f10157a = (byte) 0;
        this.f10165i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "Request_SolicitudBaja";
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
        kVar.s("idCliente", d0.trim(d0.str(this.f10160d, 14, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("correo", this.f10164h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("motivo", this.f10165i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtRequest_SolicitudBaja(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtRequest_SolicitudBaja");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtRequest_SolicitudBaja(u0 u0Var) {
        super(u0Var, "SdtRequest_SolicitudBaja");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("idCliente", Long.valueOf(this.f10160d), false, false);
        AddObjectProperty("correo", this.f10164h, false, false);
        AddObjectProperty("motivo", this.f10165i, false, false);
    }
}
