package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtRespuestaSuccCerradas extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f10669i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10670a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f10671b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10672c;

    /* renamed from: d, reason: collision with root package name */
    protected short f10673d;

    /* renamed from: e, reason: collision with root package name */
    protected String f10674e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f10675f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f10676g;

    /* renamed from: h, reason: collision with root package name */
    protected h2.p f10677h;

    public SdtRespuestaSuccCerradas() {
        this(new u0(SdtRespuestaSuccCerradas.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10669i.get(str);
    }

    public h2.p getgxTv_SdtRespuestaSuccCerradas_Sucusales() {
        if (this.f10677h == null) {
            this.f10677h = new h2.p(SdtRespuestaSuccCerradas_sucusales.class, "RespuestaSuccCerradas.sucusales", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f10670a = (byte) 0;
        this.f10671b = (byte) 0;
        return this.f10677h;
    }

    public boolean getgxTv_SdtRespuestaSuccCerradas_Sucusales_IsNull() {
        return this.f10677h == null;
    }

    public byte getgxTv_SdtRespuestaSuccCerradas_Sucusales_N() {
        return this.f10670a;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10670a = (byte) 1;
        this.f10671b = (byte) 1;
        this.f10674e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10676g = false;
        this.f10674e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10673d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10674e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10672c = (short) 0;
                this.f10675f = false;
                if (d0.strcmp2(jVar.h0(), "sucusales")) {
                    if (this.f10677h == null) {
                        this.f10677h = new h2.p(SdtRespuestaSuccCerradas_sucusales.class, "RespuestaSuccCerradas.sucusales", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f10677h.T(jVar, "sucusales", "sucusales");
                    }
                    this.f10675f = true;
                    if (t02 > 0) {
                        this.f10672c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "sucusales")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f10675f) {
                    this.f10672c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10673d = (short) (this.f10673d + 1);
                if (this.f10672c == 0 || this.f10676g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10674e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10673d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.e f10 = b2.a.f5233a.f();
        if (this.f10677h != null) {
            for (int i10 = 0; i10 < this.f10677h.size(); i10++) {
                SdtRespuestaSuccCerradas_sucusales sdtRespuestaSuccCerradas_sucusales = (SdtRespuestaSuccCerradas_sucusales) this.f10677h.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "RespuestaSuccCerradas.sucusales", dVar, f10);
                sdtRespuestaSuccCerradas_sucusales.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("sucusales", f10);
    }

    public void setgxTv_SdtRespuestaSuccCerradas_Sucusales(h2.p pVar) {
        this.f10670a = (byte) 0;
        this.f10671b = (byte) 0;
        this.f10677h = pVar;
    }

    public void setgxTv_SdtRespuestaSuccCerradas_Sucusales_SetNull() {
        this.f10670a = (byte) 1;
        this.f10677h = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "RespuestaSuccCerradas";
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
        if (this.f10677h != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f10677h.f0(kVar, "sucusales", str3, "sucusales", str3);
        }
        kVar.t();
    }

    public SdtRespuestaSuccCerradas(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtRespuestaSuccCerradas");
        this.f10677h = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtRespuestaSuccCerradas(u0 u0Var) {
        super(u0Var, "SdtRespuestaSuccCerradas");
        this.f10677h = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.f10677h;
        if (pVar != null) {
            AddObjectProperty("sucusales", pVar, false, false);
        }
    }
}
