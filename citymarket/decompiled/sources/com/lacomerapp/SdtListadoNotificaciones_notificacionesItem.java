package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtListadoNotificaciones_notificacionesItem extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f9728k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f9729a;

    /* renamed from: b, reason: collision with root package name */
    protected short f9730b;

    /* renamed from: c, reason: collision with root package name */
    protected short f9731c;

    /* renamed from: d, reason: collision with root package name */
    protected String f9732d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f9733e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f9734f;

    /* renamed from: g, reason: collision with root package name */
    protected String f9735g;

    /* renamed from: h, reason: collision with root package name */
    protected String f9736h;

    /* renamed from: i, reason: collision with root package name */
    protected String f9737i;

    /* renamed from: j, reason: collision with root package name */
    protected String f9738j;

    public SdtListadoNotificaciones_notificacionesItem() {
        this(new u0(SdtListadoNotificaciones_notificacionesItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f9728k.get(str);
    }

    public String getgxTv_SdtListadoNotificaciones_notificacionesItem_Descripcion() {
        return this.f9736h;
    }

    public String getgxTv_SdtListadoNotificaciones_notificacionesItem_Fechaenvio() {
        return this.f9738j;
    }

    public String getgxTv_SdtListadoNotificaciones_notificacionesItem_Titulo() {
        return this.f9735g;
    }

    public String getgxTv_SdtListadoNotificaciones_notificacionesItem_Urlicom() {
        return this.f9737i;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f9735g = "";
        this.f9729a = (byte) 1;
        this.f9736h = "";
        this.f9737i = "";
        this.f9738j = "";
        this.f9732d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f9734f = false;
        this.f9732d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f9731c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f9732d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f9730b = (short) 0;
                this.f9733e = false;
                if (d0.strcmp2(jVar.h0(), "titulo")) {
                    this.f9735g = jVar.m0();
                    this.f9733e = true;
                    if (t02 > 0) {
                        this.f9730b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "descripcion")) {
                    this.f9736h = jVar.m0();
                    this.f9733e = true;
                    if (t02 > 0) {
                        this.f9730b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "urlIcom")) {
                    this.f9737i = jVar.m0();
                    this.f9733e = true;
                    if (t02 > 0) {
                        this.f9730b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "fechaEnvio")) {
                    this.f9738j = jVar.m0();
                    this.f9733e = true;
                    if (t02 > 0) {
                        this.f9730b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f9733e) {
                    this.f9730b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f9731c = (short) (this.f9731c + 1);
                if (this.f9730b == 0 || this.f9734f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f9732d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f9731c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtListadoNotificaciones_notificacionesItem_Descripcion(String str) {
        this.f9729a = (byte) 0;
        this.f9736h = str;
    }

    public void setgxTv_SdtListadoNotificaciones_notificacionesItem_Fechaenvio(String str) {
        this.f9729a = (byte) 0;
        this.f9738j = str;
    }

    public void setgxTv_SdtListadoNotificaciones_notificacionesItem_Titulo(String str) {
        this.f9729a = (byte) 0;
        this.f9735g = str;
    }

    public void setgxTv_SdtListadoNotificaciones_notificacionesItem_Urlicom(String str) {
        this.f9729a = (byte) 0;
        this.f9737i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "ListadoNotificaciones.notificacionesItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("titulo", this.f9735g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("descripcion", this.f9736h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("urlIcom", this.f9737i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("fechaEnvio", this.f9738j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtListadoNotificaciones_notificacionesItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtListadoNotificaciones_notificacionesItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtListadoNotificaciones_notificacionesItem(u0 u0Var) {
        super(u0Var, "SdtListadoNotificaciones_notificacionesItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("titulo", this.f9735g, false, false);
        AddObjectProperty("descripcion", this.f9736h, false, false);
        AddObjectProperty("urlIcom", this.f9737i, false, false);
        AddObjectProperty("fechaEnvio", this.f9738j, false, false);
    }
}
