package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtListadoNotificaciones extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f9717k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f9718a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f9719b;

    /* renamed from: c, reason: collision with root package name */
    protected short f9720c;

    /* renamed from: d, reason: collision with root package name */
    protected short f9721d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f9722e;

    /* renamed from: f, reason: collision with root package name */
    protected String f9723f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f9724g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f9725h;

    /* renamed from: i, reason: collision with root package name */
    protected String f9726i;

    /* renamed from: j, reason: collision with root package name */
    protected h2.p f9727j;

    public SdtListadoNotificaciones() {
        this(new u0(SdtListadoNotificaciones.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f9717k.get(str);
    }

    public String getgxTv_SdtListadoNotificaciones_Message() {
        return this.f9726i;
    }

    public h2.p getgxTv_SdtListadoNotificaciones_Notificaciones() {
        if (this.f9727j == null) {
            this.f9727j = new h2.p(SdtListadoNotificaciones_notificacionesItem.class, "ListadoNotificaciones.notificacionesItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f9719b = (byte) 0;
        this.f9718a = (byte) 0;
        return this.f9727j;
    }

    public boolean getgxTv_SdtListadoNotificaciones_Notificaciones_IsNull() {
        return this.f9727j == null;
    }

    public byte getgxTv_SdtListadoNotificaciones_Notificaciones_N() {
        return this.f9719b;
    }

    public BigDecimal getgxTv_SdtListadoNotificaciones_Status() {
        return this.f9722e;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f9722e = h2.k.f28513a;
        this.f9718a = (byte) 1;
        this.f9726i = "";
        this.f9719b = (byte) 1;
        this.f9723f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f9725h = false;
        this.f9723f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f9721d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f9723f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f9720c = (short) 0;
                this.f9724g = false;
                if (d0.strcmp2(jVar.h0(), "status")) {
                    this.f9722e = h2.k.f(jVar.m0());
                    this.f9724g = true;
                    if (t02 > 0) {
                        this.f9720c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "message")) {
                    this.f9726i = jVar.m0();
                    this.f9724g = true;
                    if (t02 > 0) {
                        this.f9720c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "notificaciones")) {
                    if (this.f9727j == null) {
                        this.f9727j = new h2.p(SdtListadoNotificaciones_notificacionesItem.class, "ListadoNotificaciones.notificacionesItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f9727j.T(jVar, "notificaciones", "notificacionesItem");
                    }
                    this.f9724g = true;
                    if (t02 > 0) {
                        this.f9720c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "notificaciones")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f9724g) {
                    this.f9720c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f9721d = (short) (this.f9721d + 1);
                if (this.f9720c == 0 || this.f9725h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f9723f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f9721d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtListadoNotificaciones_Message(String str) {
        this.f9718a = (byte) 0;
        this.f9726i = str;
    }

    public void setgxTv_SdtListadoNotificaciones_Notificaciones(h2.p pVar) {
        this.f9719b = (byte) 0;
        this.f9718a = (byte) 0;
        this.f9727j = pVar;
    }

    public void setgxTv_SdtListadoNotificaciones_Notificaciones_SetNull() {
        this.f9719b = (byte) 1;
        this.f9727j = null;
    }

    public void setgxTv_SdtListadoNotificaciones_Status(BigDecimal bigDecimal) {
        this.f9718a = (byte) 0;
        this.f9722e = bigDecimal;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "ListadoNotificaciones";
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
        kVar.s("status", d0.trim(d0.strNoRound(this.f9722e, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("message", this.f9726i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f9727j != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f9727j.f0(kVar, "notificaciones", str3, "notificacionesItem", str3);
        }
        kVar.t();
    }

    public SdtListadoNotificaciones(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtListadoNotificaciones");
        this.f9727j = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtListadoNotificaciones(u0 u0Var) {
        super(u0Var, "SdtListadoNotificaciones");
        this.f9727j = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("status", this.f9722e, false, false);
        AddObjectProperty("message", this.f9726i, false, false);
        h2.p pVar = this.f9727j;
        if (pVar != null) {
            AddObjectProperty("notificaciones", pVar, false, false);
        }
    }
}
