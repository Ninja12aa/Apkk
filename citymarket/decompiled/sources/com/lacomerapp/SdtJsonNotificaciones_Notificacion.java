package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtJsonNotificaciones_Notificacion extends com.genexus.xml.c {

    /* renamed from: m, reason: collision with root package name */
    private static HashMap f9673m = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f9674a;

    /* renamed from: b, reason: collision with root package name */
    protected short f9675b;

    /* renamed from: c, reason: collision with root package name */
    protected short f9676c;

    /* renamed from: d, reason: collision with root package name */
    protected String f9677d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f9678e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f9679f;

    /* renamed from: g, reason: collision with root package name */
    protected String f9680g;

    /* renamed from: h, reason: collision with root package name */
    protected String f9681h;

    /* renamed from: i, reason: collision with root package name */
    protected String f9682i;

    /* renamed from: j, reason: collision with root package name */
    protected String f9683j;

    /* renamed from: k, reason: collision with root package name */
    protected String f9684k;

    /* renamed from: l, reason: collision with root package name */
    protected String f9685l;

    public SdtJsonNotificaciones_Notificacion() {
        this(new u0(SdtJsonNotificaciones_Notificacion.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f9673m.get(str);
    }

    public String getgxTv_SdtJsonNotificaciones_Notificacion_Descripcion() {
        return this.f9681h;
    }

    public String getgxTv_SdtJsonNotificaciones_Notificacion_Fechaenvio() {
        return this.f9683j;
    }

    @k0
    public String getgxTv_SdtJsonNotificaciones_Notificacion_Img() {
        return this.f9685l;
    }

    public String getgxTv_SdtJsonNotificaciones_Notificacion_Img_gxi() {
        return this.f9684k;
    }

    public String getgxTv_SdtJsonNotificaciones_Notificacion_Titulo() {
        return this.f9680g;
    }

    public String getgxTv_SdtJsonNotificaciones_Notificacion_Urlicom() {
        return this.f9682i;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f9680g = "";
        this.f9674a = (byte) 1;
        this.f9681h = "";
        this.f9682i = "";
        this.f9683j = "";
        this.f9685l = "";
        this.f9684k = "";
        this.f9677d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f9679f = false;
        this.f9677d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f9676c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f9677d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f9675b = (short) 0;
                this.f9678e = false;
                if (d0.strcmp2(jVar.h0(), "titulo")) {
                    this.f9680g = jVar.m0();
                    this.f9678e = true;
                    if (t02 > 0) {
                        this.f9675b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "descripcion")) {
                    this.f9681h = jVar.m0();
                    this.f9678e = true;
                    if (t02 > 0) {
                        this.f9675b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "urlIcom")) {
                    this.f9682i = jVar.m0();
                    this.f9678e = true;
                    if (t02 > 0) {
                        this.f9675b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "fechaEnvio")) {
                    this.f9683j = jVar.m0();
                    this.f9678e = true;
                    if (t02 > 0) {
                        this.f9675b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "img")) {
                    this.f9685l = jVar.m0();
                    this.f9678e = true;
                    if (t02 > 0) {
                        this.f9675b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "img_GXI")) {
                    this.f9684k = jVar.m0();
                    this.f9678e = true;
                    if (t02 > 0) {
                        this.f9675b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f9678e) {
                    this.f9675b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f9676c = (short) (this.f9676c + 1);
                if (this.f9675b == 0 || this.f9679f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f9677d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f9676c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("titulo", d0.trim(this.f9680g));
        dVar.b("descripcion", d0.trim(this.f9681h));
        dVar.b("urlIcom", d0.trim(this.f9682i));
        dVar.b("fechaEnvio", d0.trim(this.f9683j));
        String str = this.f9685l;
        dVar.b("img", (str == null || str.length() != 0) ? d0.trim(this.f9685l) : h2.r.b(this.f9684k));
    }

    public void setgxTv_SdtJsonNotificaciones_Notificacion_Descripcion(String str) {
        this.f9674a = (byte) 0;
        this.f9681h = str;
    }

    public void setgxTv_SdtJsonNotificaciones_Notificacion_Fechaenvio(String str) {
        this.f9674a = (byte) 0;
        this.f9683j = str;
    }

    public void setgxTv_SdtJsonNotificaciones_Notificacion_Img(String str) {
        this.f9674a = (byte) 0;
        this.f9685l = str;
    }

    public void setgxTv_SdtJsonNotificaciones_Notificacion_Img_gxi(String str) {
        this.f9674a = (byte) 0;
        this.f9684k = str;
    }

    public void setgxTv_SdtJsonNotificaciones_Notificacion_Titulo(String str) {
        this.f9674a = (byte) 0;
        this.f9680g = str;
    }

    public void setgxTv_SdtJsonNotificaciones_Notificacion_Urlicom(String str) {
        this.f9674a = (byte) 0;
        this.f9682i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "JsonNotificaciones.Notificacion";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("titulo", this.f9680g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("descripcion", this.f9681h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("urlIcom", this.f9682i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("fechaEnvio", this.f9683j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("img", this.f9685l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("img_GXI", this.f9684k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtJsonNotificaciones_Notificacion(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtJsonNotificaciones_Notificacion");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtJsonNotificaciones_Notificacion(u0 u0Var) {
        super(u0Var, "SdtJsonNotificaciones_Notificacion");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("titulo", this.f9680g, false, false);
        AddObjectProperty("descripcion", this.f9681h, false, false);
        AddObjectProperty("urlIcom", this.f9682i, false, false);
        AddObjectProperty("fechaEnvio", this.f9683j, false, false);
        AddObjectProperty("img", this.f9685l, false, false);
        AddObjectProperty("img_GXI", this.f9684k, false, false);
    }
}
