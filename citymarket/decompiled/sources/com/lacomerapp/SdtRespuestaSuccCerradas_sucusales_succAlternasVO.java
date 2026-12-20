package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtRespuestaSuccCerradas_sucusales_succAlternasVO extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f10693k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10694a;

    /* renamed from: b, reason: collision with root package name */
    protected short f10695b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10696c;

    /* renamed from: d, reason: collision with root package name */
    protected long f10697d;

    /* renamed from: e, reason: collision with root package name */
    protected long f10698e;

    /* renamed from: f, reason: collision with root package name */
    protected String f10699f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f10700g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f10701h;

    /* renamed from: i, reason: collision with root package name */
    protected String f10702i;

    /* renamed from: j, reason: collision with root package name */
    protected String f10703j;

    public SdtRespuestaSuccCerradas_sucusales_succAlternasVO() {
        this(new u0(SdtRespuestaSuccCerradas_sucusales_succAlternasVO.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10693k.get(str);
    }

    public String getgxTv_SdtRespuestaSuccCerradas_sucusales_succAlternasVO_Descsucc() {
        return this.f10702i;
    }

    public long getgxTv_SdtRespuestaSuccCerradas_sucusales_succAlternasVO_Idsucc() {
        return this.f10697d;
    }

    public long getgxTv_SdtRespuestaSuccCerradas_sucusales_succAlternasVO_Idsuccvirtual() {
        return this.f10698e;
    }

    public String getgxTv_SdtRespuestaSuccCerradas_sucusales_succAlternasVO_Succfmt() {
        return this.f10703j;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f10701h = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10702i = "";
        this.f10694a = (byte) 1;
        this.f10703j = "";
        this.f10699f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10701h = false;
        this.f10699f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10696c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10699f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10695b = (short) 0;
                this.f10700g = false;
                if (d0.strcmp2(jVar.h0(), "descSucc")) {
                    this.f10702i = jVar.m0();
                    this.f10700g = true;
                    if (t02 > 0) {
                        this.f10695b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "idSucc")) {
                    this.f10697d = getnumericvalue(jVar.m0());
                    this.f10700g = true;
                    if (t02 > 0) {
                        this.f10695b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "idSuccVirtual")) {
                    this.f10698e = getnumericvalue(jVar.m0());
                    this.f10700g = true;
                    if (t02 > 0) {
                        this.f10695b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succFmt")) {
                    this.f10703j = jVar.m0();
                    this.f10700g = true;
                    if (t02 > 0) {
                        this.f10695b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10700g) {
                    this.f10695b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10696c = (short) (this.f10696c + 1);
                if (this.f10695b == 0 || this.f10701h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10699f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10696c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("descSucc", d0.trim(this.f10702i));
        dVar.b("idSucc", d0.trim(d0.str(this.f10697d, 10, 0)));
        dVar.b("idSuccVirtual", d0.trim(d0.str(this.f10698e, 10, 0)));
        dVar.b("succFmt", d0.trim(this.f10703j));
    }

    public void setgxTv_SdtRespuestaSuccCerradas_sucusales_succAlternasVO_Descsucc(String str) {
        this.f10694a = (byte) 0;
        this.f10702i = str;
    }

    public void setgxTv_SdtRespuestaSuccCerradas_sucusales_succAlternasVO_Idsucc(long j10) {
        this.f10694a = (byte) 0;
        this.f10697d = j10;
    }

    public void setgxTv_SdtRespuestaSuccCerradas_sucusales_succAlternasVO_Idsuccvirtual(long j10) {
        this.f10694a = (byte) 0;
        this.f10698e = j10;
    }

    public void setgxTv_SdtRespuestaSuccCerradas_sucusales_succAlternasVO_Succfmt(String str) {
        this.f10694a = (byte) 0;
        this.f10703j = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "RespuestaSuccCerradas.sucusales.succAlternasVO";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("descSucc", this.f10702i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("idSucc", d0.trim(d0.str(this.f10697d, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("idSuccVirtual", d0.trim(d0.str(this.f10698e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succFmt", this.f10703j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtRespuestaSuccCerradas_sucusales_succAlternasVO(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtRespuestaSuccCerradas_sucusales_succAlternasVO");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtRespuestaSuccCerradas_sucusales_succAlternasVO(u0 u0Var) {
        super(u0Var, "SdtRespuestaSuccCerradas_sucusales_succAlternasVO");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("descSucc", this.f10702i, false, false);
        AddObjectProperty("idSucc", Long.valueOf(this.f10697d), false, false);
        AddObjectProperty("idSuccVirtual", Long.valueOf(this.f10698e), false, false);
        AddObjectProperty("succFmt", this.f10703j, false, false);
    }
}
