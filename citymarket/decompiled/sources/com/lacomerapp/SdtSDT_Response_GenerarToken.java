package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDT_Response_GenerarToken extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f14495k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f14496a;

    /* renamed from: b, reason: collision with root package name */
    protected short f14497b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14498c;

    /* renamed from: d, reason: collision with root package name */
    protected String f14499d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f14500e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f14501f;

    /* renamed from: g, reason: collision with root package name */
    protected String f14502g;

    /* renamed from: h, reason: collision with root package name */
    protected String f14503h;

    /* renamed from: i, reason: collision with root package name */
    protected String f14504i;

    /* renamed from: j, reason: collision with root package name */
    protected String f14505j;

    public SdtSDT_Response_GenerarToken() {
        this(new u0(SdtSDT_Response_GenerarToken.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f14495k.get(str);
    }

    public String getgxTv_SdtSDT_Response_GenerarToken_Mensajeapp() {
        return this.f14505j;
    }

    public String getgxTv_SdtSDT_Response_GenerarToken_Mensajeerror() {
        return this.f14503h;
    }

    public String getgxTv_SdtSDT_Response_GenerarToken_Tarjetaofuscada() {
        return this.f14504i;
    }

    public String getgxTv_SdtSDT_Response_GenerarToken_Token() {
        return this.f14502g;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14502g = "";
        this.f14496a = (byte) 1;
        this.f14503h = "";
        this.f14504i = "";
        this.f14505j = "";
        this.f14499d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14501f = false;
        this.f14499d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14498c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14499d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14497b = (short) 0;
                this.f14500e = false;
                if (d0.strcmp2(jVar.h0(), "token")) {
                    this.f14502g = jVar.m0();
                    this.f14500e = true;
                    if (t02 > 0) {
                        this.f14497b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "mensajeError")) {
                    this.f14503h = jVar.m0();
                    this.f14500e = true;
                    if (t02 > 0) {
                        this.f14497b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tarjetaOfuscada")) {
                    this.f14504i = jVar.m0();
                    this.f14500e = true;
                    if (t02 > 0) {
                        this.f14497b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "mensajeApp")) {
                    this.f14505j = jVar.m0();
                    this.f14500e = true;
                    if (t02 > 0) {
                        this.f14497b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14500e) {
                    this.f14497b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14498c = (short) (this.f14498c + 1);
                if (this.f14497b == 0 || this.f14501f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14499d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14498c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDT_Response_GenerarToken_Mensajeapp(String str) {
        this.f14496a = (byte) 0;
        this.f14505j = str;
    }

    public void setgxTv_SdtSDT_Response_GenerarToken_Mensajeerror(String str) {
        this.f14496a = (byte) 0;
        this.f14503h = str;
    }

    public void setgxTv_SdtSDT_Response_GenerarToken_Tarjetaofuscada(String str) {
        this.f14496a = (byte) 0;
        this.f14504i = str;
    }

    public void setgxTv_SdtSDT_Response_GenerarToken_Token(String str) {
        this.f14496a = (byte) 0;
        this.f14502g = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDT_Response_GenerarToken";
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
        kVar.s("token", this.f14502g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("mensajeError", this.f14503h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tarjetaOfuscada", this.f14504i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("mensajeApp", this.f14505j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDT_Response_GenerarToken(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDT_Response_GenerarToken");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDT_Response_GenerarToken(u0 u0Var) {
        super(u0Var, "SdtSDT_Response_GenerarToken");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("token", this.f14502g, false, false);
        AddObjectProperty("mensajeError", this.f14503h, false, false);
        AddObjectProperty("tarjetaOfuscada", this.f14504i, false, false);
        AddObjectProperty("mensajeApp", this.f14505j, false, false);
    }
}
