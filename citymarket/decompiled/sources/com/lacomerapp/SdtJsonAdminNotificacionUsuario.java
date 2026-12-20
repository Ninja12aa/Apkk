package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtJsonAdminNotificacionUsuario extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f9644k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f9645a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f9646b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f9647c;

    /* renamed from: d, reason: collision with root package name */
    protected short f9648d;

    /* renamed from: e, reason: collision with root package name */
    protected short f9649e;

    /* renamed from: f, reason: collision with root package name */
    protected long f9650f;

    /* renamed from: g, reason: collision with root package name */
    protected String f9651g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f9652h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f9653i;

    /* renamed from: j, reason: collision with root package name */
    protected String f9654j;

    public SdtJsonAdminNotificacionUsuario() {
        this(new u0(SdtJsonAdminNotificacionUsuario.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f9644k.get(str);
    }

    public long getgxTv_SdtJsonAdminNotificacionUsuario_Clieid() {
        return this.f9650f;
    }

    public String getgxTv_SdtJsonAdminNotificacionUsuario_Deviceid() {
        return this.f9654j;
    }

    public byte getgxTv_SdtJsonAdminNotificacionUsuario_Isprendido() {
        return this.f9647c;
    }

    public byte getgxTv_SdtJsonAdminNotificacionUsuario_Tiponoti() {
        return this.f9646b;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f9653i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f9645a = (byte) 1;
        this.f9654j = "";
        this.f9651g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f9653i = false;
        this.f9651g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f9649e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f9651g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f9648d = (short) 0;
                this.f9652h = false;
                if (d0.strcmp2(jVar.h0(), "clieId")) {
                    this.f9650f = getnumericvalue(jVar.m0());
                    this.f9652h = true;
                    if (t02 > 0) {
                        this.f9648d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "deviceId")) {
                    this.f9654j = jVar.m0();
                    this.f9652h = true;
                    if (t02 > 0) {
                        this.f9648d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipoNoti")) {
                    this.f9646b = (byte) getnumericvalue(jVar.m0());
                    this.f9652h = true;
                    if (t02 > 0) {
                        this.f9648d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "isPrendido")) {
                    this.f9647c = (byte) getnumericvalue(jVar.m0());
                    this.f9652h = true;
                    if (t02 > 0) {
                        this.f9648d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f9652h) {
                    this.f9648d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f9649e = (short) (this.f9649e + 1);
                if (this.f9648d == 0 || this.f9653i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f9651g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f9649e * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtJsonAdminNotificacionUsuario_Clieid(long j10) {
        this.f9645a = (byte) 0;
        this.f9650f = j10;
    }

    public void setgxTv_SdtJsonAdminNotificacionUsuario_Deviceid(String str) {
        this.f9645a = (byte) 0;
        this.f9654j = str;
    }

    public void setgxTv_SdtJsonAdminNotificacionUsuario_Isprendido(byte b10) {
        this.f9645a = (byte) 0;
        this.f9647c = b10;
    }

    public void setgxTv_SdtJsonAdminNotificacionUsuario_Tiponoti(byte b10) {
        this.f9645a = (byte) 0;
        this.f9646b = b10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "JsonAdminNotificacionUsuario";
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
        kVar.s("clieId", d0.trim(d0.str(this.f9650f, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("deviceId", this.f9654j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipoNoti", d0.trim(d0.str(this.f9646b, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("isPrendido", d0.trim(d0.str(this.f9647c, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtJsonAdminNotificacionUsuario(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtJsonAdminNotificacionUsuario");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtJsonAdminNotificacionUsuario(u0 u0Var) {
        super(u0Var, "SdtJsonAdminNotificacionUsuario");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("clieId", Long.valueOf(this.f9650f), false, false);
        AddObjectProperty("deviceId", this.f9654j, false, false);
        AddObjectProperty("tipoNoti", Byte.valueOf(this.f9646b), false, false);
        AddObjectProperty("isPrendido", Byte.valueOf(this.f9647c), false, false);
    }
}
