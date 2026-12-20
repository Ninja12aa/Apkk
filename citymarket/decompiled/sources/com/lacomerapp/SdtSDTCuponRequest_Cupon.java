package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTCuponRequest_Cupon extends com.genexus.xml.c {

    /* renamed from: o, reason: collision with root package name */
    private static HashMap f12524o = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12525a;

    /* renamed from: b, reason: collision with root package name */
    protected short f12526b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12527c;

    /* renamed from: d, reason: collision with root package name */
    protected short f12528d;

    /* renamed from: e, reason: collision with root package name */
    protected short f12529e;

    /* renamed from: f, reason: collision with root package name */
    protected String f12530f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f12531g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f12532h;

    /* renamed from: i, reason: collision with root package name */
    protected String f12533i;

    /* renamed from: j, reason: collision with root package name */
    protected String f12534j;

    /* renamed from: k, reason: collision with root package name */
    protected String f12535k;

    /* renamed from: l, reason: collision with root package name */
    protected String f12536l;

    /* renamed from: m, reason: collision with root package name */
    protected String f12537m;

    /* renamed from: n, reason: collision with root package name */
    protected String f12538n;

    public SdtSDTCuponRequest_Cupon() {
        this(new u0(SdtSDTCuponRequest_Cupon.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12524o.get(str);
    }

    public String getgxTv_SdtSDTCuponRequest_Cupon_Cuponjson() {
        return this.f12535k;
    }

    public short getgxTv_SdtSDTCuponRequest_Cupon_Cuponstatus() {
        return this.f12526b;
    }

    public short getgxTv_SdtSDTCuponRequest_Cupon_Cupontipo() {
        return this.f12527c;
    }

    public String getgxTv_SdtSDTCuponRequest_Cupon_Leyendacupon() {
        return this.f12533i;
    }

    public String getgxTv_SdtSDTCuponRequest_Cupon_Leyendapromocion() {
        return this.f12534j;
    }

    public String getgxTv_SdtSDTCuponRequest_Cupon_Numero() {
        return this.f12536l;
    }

    public String getgxTv_SdtSDTCuponRequest_Cupon_Promoid() {
        return this.f12538n;
    }

    public String getgxTv_SdtSDTCuponRequest_Cupon_Upc() {
        return this.f12537m;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f12532h = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12536l = "";
        this.f12525a = (byte) 1;
        this.f12533i = "";
        this.f12537m = "";
        this.f12534j = "";
        this.f12538n = "";
        this.f12535k = "";
        this.f12530f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12532h = false;
        this.f12530f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12529e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12530f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12528d = (short) 0;
                this.f12531g = false;
                if (d0.strcmp2(jVar.h0(), "numero")) {
                    this.f12536l = jVar.m0();
                    this.f12531g = true;
                    if (t02 > 0) {
                        this.f12528d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "leyendaCupon")) {
                    this.f12533i = jVar.m0();
                    this.f12531g = true;
                    if (t02 > 0) {
                        this.f12528d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "upc")) {
                    this.f12537m = jVar.m0();
                    this.f12531g = true;
                    if (t02 > 0) {
                        this.f12528d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "leyendapromocion")) {
                    this.f12534j = jVar.m0();
                    this.f12531g = true;
                    if (t02 > 0) {
                        this.f12528d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "cuponStatus")) {
                    this.f12526b = (short) getnumericvalue(jVar.m0());
                    this.f12531g = true;
                    if (t02 > 0) {
                        this.f12528d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "promoId")) {
                    this.f12538n = jVar.m0();
                    this.f12531g = true;
                    if (t02 > 0) {
                        this.f12528d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "cuponTipo")) {
                    this.f12527c = (short) getnumericvalue(jVar.m0());
                    this.f12531g = true;
                    if (t02 > 0) {
                        this.f12528d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "cuponJson")) {
                    this.f12535k = jVar.m0();
                    this.f12531g = true;
                    if (t02 > 0) {
                        this.f12528d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12531g) {
                    this.f12528d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12529e = (short) (this.f12529e + 1);
                if (this.f12528d == 0 || this.f12532h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12530f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12529e * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("numero", d0.trim(this.f12536l));
        dVar.b("leyendaCupon", d0.trim(this.f12533i));
        dVar.b("upc", d0.trim(this.f12537m));
        dVar.b("leyendapromocion", d0.trim(this.f12534j));
        dVar.b("cuponStatus", d0.trim(d0.str(this.f12526b, 4, 0)));
        dVar.b("promoId", d0.trim(this.f12538n));
        dVar.b("cuponTipo", d0.trim(d0.str(this.f12527c, 4, 0)));
        dVar.b("cuponJson", d0.trim(this.f12535k));
    }

    public void setgxTv_SdtSDTCuponRequest_Cupon_Cuponjson(String str) {
        this.f12525a = (byte) 0;
        this.f12535k = str;
    }

    public void setgxTv_SdtSDTCuponRequest_Cupon_Cuponstatus(short s10) {
        this.f12525a = (byte) 0;
        this.f12526b = s10;
    }

    public void setgxTv_SdtSDTCuponRequest_Cupon_Cupontipo(short s10) {
        this.f12525a = (byte) 0;
        this.f12527c = s10;
    }

    public void setgxTv_SdtSDTCuponRequest_Cupon_Leyendacupon(String str) {
        this.f12525a = (byte) 0;
        this.f12533i = str;
    }

    public void setgxTv_SdtSDTCuponRequest_Cupon_Leyendapromocion(String str) {
        this.f12525a = (byte) 0;
        this.f12534j = str;
    }

    public void setgxTv_SdtSDTCuponRequest_Cupon_Numero(String str) {
        this.f12525a = (byte) 0;
        this.f12536l = str;
    }

    public void setgxTv_SdtSDTCuponRequest_Cupon_Promoid(String str) {
        this.f12525a = (byte) 0;
        this.f12538n = str;
    }

    public void setgxTv_SdtSDTCuponRequest_Cupon_Upc(String str) {
        this.f12525a = (byte) 0;
        this.f12537m = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTCuponRequest.Cupon";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("numero", this.f12536l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("leyendaCupon", this.f12533i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("upc", this.f12537m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("leyendapromocion", this.f12534j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("cuponStatus", d0.trim(d0.str(this.f12526b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("promoId", this.f12538n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("cuponTipo", d0.trim(d0.str(this.f12527c, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("cuponJson", this.f12535k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTCuponRequest_Cupon(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTCuponRequest_Cupon");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTCuponRequest_Cupon(u0 u0Var) {
        super(u0Var, "SdtSDTCuponRequest_Cupon");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("numero", this.f12536l, false, false);
        AddObjectProperty("leyendaCupon", this.f12533i, false, false);
        AddObjectProperty("upc", this.f12537m, false, false);
        AddObjectProperty("leyendapromocion", this.f12534j, false, false);
        AddObjectProperty("cuponStatus", Short.valueOf(this.f12526b), false, false);
        AddObjectProperty("promoId", this.f12538n, false, false);
        AddObjectProperty("cuponTipo", Short.valueOf(this.f12527c), false, false);
        AddObjectProperty("cuponJson", this.f12535k, false, false);
    }
}
