package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTSeguimientoSF_notificacionesItem extends com.genexus.xml.c {

    /* renamed from: m, reason: collision with root package name */
    private static HashMap f13870m = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13871a;

    /* renamed from: b, reason: collision with root package name */
    protected short f13872b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13873c;

    /* renamed from: d, reason: collision with root package name */
    protected long f13874d;

    /* renamed from: e, reason: collision with root package name */
    protected String f13875e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f13876f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f13877g;

    /* renamed from: h, reason: collision with root package name */
    protected String f13878h;

    /* renamed from: i, reason: collision with root package name */
    protected String f13879i;

    /* renamed from: j, reason: collision with root package name */
    protected String f13880j;

    /* renamed from: k, reason: collision with root package name */
    protected String f13881k;

    /* renamed from: l, reason: collision with root package name */
    protected String f13882l;

    public SdtSDTSeguimientoSF_notificacionesItem() {
        this(new u0(SdtSDTSeguimientoSF_notificacionesItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13870m.get(str);
    }

    public String getgxTv_SdtSDTSeguimientoSF_notificacionesItem_Casoid() {
        return this.f13878h;
    }

    public String getgxTv_SdtSDTSeguimientoSF_notificacionesItem_Comentario() {
        return this.f13882l;
    }

    public long getgxTv_SdtSDTSeguimientoSF_notificacionesItem_Horastatus() {
        return this.f13874d;
    }

    public String getgxTv_SdtSDTSeguimientoSF_notificacionesItem_Mensaje() {
        return this.f13879i;
    }

    public String getgxTv_SdtSDTSeguimientoSF_notificacionesItem_Pediid() {
        return this.f13880j;
    }

    public String getgxTv_SdtSDTSeguimientoSF_notificacionesItem_Status() {
        return this.f13881k;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f13877g = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13878h = "";
        this.f13871a = (byte) 1;
        this.f13879i = "";
        this.f13880j = "";
        this.f13881k = "";
        this.f13882l = "";
        this.f13875e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13877g = false;
        this.f13875e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13873c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13875e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13872b = (short) 0;
                this.f13876f = false;
                if (d0.strcmp2(jVar.h0(), "casoId")) {
                    this.f13878h = jVar.m0();
                    this.f13876f = true;
                    if (t02 > 0) {
                        this.f13872b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "mensaje")) {
                    this.f13879i = jVar.m0();
                    this.f13876f = true;
                    if (t02 > 0) {
                        this.f13872b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediId")) {
                    this.f13880j = jVar.m0();
                    this.f13876f = true;
                    if (t02 > 0) {
                        this.f13872b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "status")) {
                    this.f13881k = jVar.m0();
                    this.f13876f = true;
                    if (t02 > 0) {
                        this.f13872b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "comentario")) {
                    this.f13882l = jVar.m0();
                    this.f13876f = true;
                    if (t02 > 0) {
                        this.f13872b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "horaStatus")) {
                    this.f13874d = getnumericvalue(jVar.m0());
                    this.f13876f = true;
                    if (t02 > 0) {
                        this.f13872b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13876f) {
                    this.f13872b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13873c = (short) (this.f13873c + 1);
                if (this.f13872b == 0 || this.f13877g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13875e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13873c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("casoId", d0.trim(this.f13878h));
        dVar.b("mensaje", d0.trim(this.f13879i));
        dVar.b("pediId", d0.trim(this.f13880j));
        dVar.b("status", d0.trim(this.f13881k));
        dVar.b("comentario", d0.trim(this.f13882l));
        dVar.b("horaStatus", d0.trim(d0.str(this.f13874d, 15, 0)));
    }

    public void setgxTv_SdtSDTSeguimientoSF_notificacionesItem_Casoid(String str) {
        this.f13871a = (byte) 0;
        this.f13878h = str;
    }

    public void setgxTv_SdtSDTSeguimientoSF_notificacionesItem_Comentario(String str) {
        this.f13871a = (byte) 0;
        this.f13882l = str;
    }

    public void setgxTv_SdtSDTSeguimientoSF_notificacionesItem_Horastatus(long j10) {
        this.f13871a = (byte) 0;
        this.f13874d = j10;
    }

    public void setgxTv_SdtSDTSeguimientoSF_notificacionesItem_Mensaje(String str) {
        this.f13871a = (byte) 0;
        this.f13879i = str;
    }

    public void setgxTv_SdtSDTSeguimientoSF_notificacionesItem_Pediid(String str) {
        this.f13871a = (byte) 0;
        this.f13880j = str;
    }

    public void setgxTv_SdtSDTSeguimientoSF_notificacionesItem_Status(String str) {
        this.f13871a = (byte) 0;
        this.f13881k = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTSeguimientoSF.notificacionesItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("casoId", this.f13878h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("mensaje", this.f13879i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediId", this.f13880j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("status", this.f13881k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("comentario", this.f13882l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("horaStatus", d0.trim(d0.str(this.f13874d, 15, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTSeguimientoSF_notificacionesItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTSeguimientoSF_notificacionesItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTSeguimientoSF_notificacionesItem(u0 u0Var) {
        super(u0Var, "SdtSDTSeguimientoSF_notificacionesItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("casoId", this.f13878h, false, false);
        AddObjectProperty("mensaje", this.f13879i, false, false);
        AddObjectProperty("pediId", this.f13880j, false, false);
        AddObjectProperty("status", this.f13881k, false, false);
        AddObjectProperty("comentario", this.f13882l, false, false);
        AddObjectProperty("horaStatus", Long.valueOf(this.f13874d), false, false);
    }
}
