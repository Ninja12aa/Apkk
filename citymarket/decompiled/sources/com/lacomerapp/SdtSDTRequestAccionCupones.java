package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTRequestAccionCupones extends com.genexus.xml.c {

    /* renamed from: o, reason: collision with root package name */
    private static HashMap f13498o = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13499a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f13500b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13501c;

    /* renamed from: d, reason: collision with root package name */
    protected short f13502d;

    /* renamed from: e, reason: collision with root package name */
    protected short f13503e;

    /* renamed from: f, reason: collision with root package name */
    protected int f13504f;

    /* renamed from: g, reason: collision with root package name */
    protected String f13505g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f13506h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f13507i;

    /* renamed from: j, reason: collision with root package name */
    protected String f13508j;

    /* renamed from: k, reason: collision with root package name */
    protected String f13509k;

    /* renamed from: l, reason: collision with root package name */
    protected String f13510l;

    /* renamed from: m, reason: collision with root package name */
    protected String f13511m;

    /* renamed from: n, reason: collision with root package name */
    protected h2.p f13512n;

    public SdtSDTRequestAccionCupones() {
        this(new u0(SdtSDTRequestAccionCupones.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13498o.get(str);
    }

    public h2.p getgxTv_SdtSDTRequestAccionCupones_Cuponesvo() {
        if (this.f13512n == null) {
            this.f13512n = new h2.p(SdtSDTCuponRequest_Cupon.class, "Cupon", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f13500b = (byte) 0;
        this.f13499a = (byte) 0;
        return this.f13512n;
    }

    public boolean getgxTv_SdtSDTRequestAccionCupones_Cuponesvo_IsNull() {
        return this.f13512n == null;
    }

    public byte getgxTv_SdtSDTRequestAccionCupones_Cuponesvo_N() {
        return this.f13500b;
    }

    public String getgxTv_SdtSDTRequestAccionCupones_Fechaentrega() {
        return this.f13508j;
    }

    public String getgxTv_SdtSDTRequestAccionCupones_Noticket() {
        return this.f13509k;
    }

    public String getgxTv_SdtSDTRequestAccionCupones_Origensolicitud() {
        return this.f13511m;
    }

    public String getgxTv_SdtSDTRequestAccionCupones_Pediid() {
        return this.f13510l;
    }

    public int getgxTv_SdtSDTRequestAccionCupones_Succid() {
        return this.f13504f;
    }

    public short getgxTv_SdtSDTRequestAccionCupones_Tipoaccion() {
        return this.f13501c;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f13507i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13508j = "";
        this.f13499a = (byte) 1;
        this.f13509k = "";
        this.f13500b = (byte) 1;
        this.f13510l = "";
        this.f13511m = "";
        this.f13505g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13507i = false;
        this.f13505g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13503e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13505g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13502d = (short) 0;
                this.f13506h = false;
                if (d0.strcmp2(jVar.h0(), "fechaEntrega")) {
                    this.f13508j = jVar.m0();
                    this.f13506h = true;
                    if (t02 > 0) {
                        this.f13502d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succId")) {
                    this.f13504f = (int) getnumericvalue(jVar.m0());
                    this.f13506h = true;
                    if (t02 > 0) {
                        this.f13502d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "noTicket")) {
                    this.f13509k = jVar.m0();
                    this.f13506h = true;
                    if (t02 > 0) {
                        this.f13502d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CuponesVO")) {
                    if (this.f13512n == null) {
                        this.f13512n = new h2.p(SdtSDTCuponRequest_Cupon.class, "Cupon", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f13512n.S(jVar, "CuponesVO");
                    }
                    this.f13506h = true;
                    if (t02 > 0) {
                        this.f13502d = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "CuponesVO")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "tipoAccion")) {
                    this.f13501c = (short) getnumericvalue(jVar.m0());
                    this.f13506h = true;
                    if (t02 > 0) {
                        this.f13502d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediId")) {
                    this.f13510l = jVar.m0();
                    this.f13506h = true;
                    if (t02 > 0) {
                        this.f13502d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "origenSolicitud")) {
                    this.f13511m = jVar.m0();
                    this.f13506h = true;
                    if (t02 > 0) {
                        this.f13502d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13506h) {
                    this.f13502d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13503e = (short) (this.f13503e + 1);
                if (this.f13502d == 0 || this.f13507i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13505g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13503e * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTRequestAccionCupones_Cuponesvo(h2.p pVar) {
        this.f13500b = (byte) 0;
        this.f13499a = (byte) 0;
        this.f13512n = pVar;
    }

    public void setgxTv_SdtSDTRequestAccionCupones_Cuponesvo_SetNull() {
        this.f13500b = (byte) 1;
        this.f13512n = null;
    }

    public void setgxTv_SdtSDTRequestAccionCupones_Fechaentrega(String str) {
        this.f13499a = (byte) 0;
        this.f13508j = str;
    }

    public void setgxTv_SdtSDTRequestAccionCupones_Noticket(String str) {
        this.f13499a = (byte) 0;
        this.f13509k = str;
    }

    public void setgxTv_SdtSDTRequestAccionCupones_Origensolicitud(String str) {
        this.f13499a = (byte) 0;
        this.f13511m = str;
    }

    public void setgxTv_SdtSDTRequestAccionCupones_Pediid(String str) {
        this.f13499a = (byte) 0;
        this.f13510l = str;
    }

    public void setgxTv_SdtSDTRequestAccionCupones_Succid(int i10) {
        this.f13499a = (byte) 0;
        this.f13504f = i10;
    }

    public void setgxTv_SdtSDTRequestAccionCupones_Tipoaccion(short s10) {
        this.f13499a = (byte) 0;
        this.f13501c = s10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTRequestAccionCupones";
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
        kVar.s("fechaEntrega", this.f13508j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succId", d0.trim(d0.str(this.f13504f, 8, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("noTicket", this.f13509k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f13512n != null) {
            this.f13512n.e0(kVar, "CuponesVO", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario", z10);
        }
        kVar.s("tipoAccion", d0.trim(d0.str(this.f13501c, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediId", this.f13510l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("origenSolicitud", this.f13511m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTRequestAccionCupones(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTRequestAccionCupones");
        this.f13512n = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTRequestAccionCupones(u0 u0Var) {
        super(u0Var, "SdtSDTRequestAccionCupones");
        this.f13512n = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("fechaEntrega", this.f13508j, false, false);
        AddObjectProperty("succId", Integer.valueOf(this.f13504f), false, false);
        AddObjectProperty("noTicket", this.f13509k, false, false);
        h2.p pVar = this.f13512n;
        if (pVar != null) {
            AddObjectProperty("CuponesVO", pVar, false, false);
        }
        AddObjectProperty("tipoAccion", Short.valueOf(this.f13501c), false, false);
        AddObjectProperty("pediId", this.f13510l, false, false);
        AddObjectProperty("origenSolicitud", this.f13511m, false, false);
    }
}
