package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtJsonRespuestaAdminNotificacionUsuario extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f9686i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f9687a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f9688b;

    /* renamed from: c, reason: collision with root package name */
    protected short f9689c;

    /* renamed from: d, reason: collision with root package name */
    protected short f9690d;

    /* renamed from: e, reason: collision with root package name */
    protected String f9691e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f9692f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f9693g;

    /* renamed from: h, reason: collision with root package name */
    protected String f9694h;

    public SdtJsonRespuestaAdminNotificacionUsuario() {
        this(new u0(SdtJsonRespuestaAdminNotificacionUsuario.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f9686i.get(str);
    }

    public byte getgxTv_SdtJsonRespuestaAdminNotificacionUsuario_Estatus() {
        return this.f9687a;
    }

    public String getgxTv_SdtJsonRespuestaAdminNotificacionUsuario_Mensaje() {
        return this.f9694h;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f9693g = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f9688b = (byte) 1;
        this.f9694h = "";
        this.f9691e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f9693g = false;
        this.f9691e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f9690d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f9691e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f9689c = (short) 0;
                this.f9692f = false;
                if (d0.strcmp2(jVar.h0(), "estatus")) {
                    this.f9687a = (byte) getnumericvalue(jVar.m0());
                    this.f9692f = true;
                    if (t02 > 0) {
                        this.f9689c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "mensaje")) {
                    this.f9694h = jVar.m0();
                    this.f9692f = true;
                    if (t02 > 0) {
                        this.f9689c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f9692f) {
                    this.f9689c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f9690d = (short) (this.f9690d + 1);
                if (this.f9689c == 0 || this.f9693g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f9691e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f9690d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtJsonRespuestaAdminNotificacionUsuario_Estatus(byte b10) {
        this.f9688b = (byte) 0;
        this.f9687a = b10;
    }

    public void setgxTv_SdtJsonRespuestaAdminNotificacionUsuario_Mensaje(String str) {
        this.f9688b = (byte) 0;
        this.f9694h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "JsonRespuestaAdminNotificacionUsuario";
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
        kVar.s("estatus", d0.trim(d0.str(this.f9687a, 2, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("mensaje", this.f9694h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtJsonRespuestaAdminNotificacionUsuario(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtJsonRespuestaAdminNotificacionUsuario");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtJsonRespuestaAdminNotificacionUsuario(u0 u0Var) {
        super(u0Var, "SdtJsonRespuestaAdminNotificacionUsuario");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("estatus", Byte.valueOf(this.f9687a), false, false);
        AddObjectProperty("mensaje", this.f9694h, false, false);
    }
}
