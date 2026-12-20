package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTHorarioExpres extends com.genexus.xml.c {

    /* renamed from: p, reason: collision with root package name */
    private static HashMap f12829p = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12830a;

    /* renamed from: b, reason: collision with root package name */
    protected short f12831b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12832c;

    /* renamed from: d, reason: collision with root package name */
    protected long f12833d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f12834e;

    /* renamed from: f, reason: collision with root package name */
    protected String f12835f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f12836g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f12837h;

    /* renamed from: i, reason: collision with root package name */
    protected String f12838i;

    /* renamed from: j, reason: collision with root package name */
    protected String f12839j;

    /* renamed from: k, reason: collision with root package name */
    protected String f12840k;

    /* renamed from: l, reason: collision with root package name */
    protected String f12841l;

    /* renamed from: m, reason: collision with root package name */
    protected String f12842m;

    /* renamed from: n, reason: collision with root package name */
    protected String f12843n;

    /* renamed from: o, reason: collision with root package name */
    protected String f12844o;

    public SdtSDTHorarioExpres() {
        this(new u0(SdtSDTHorarioExpres.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12829p.get(str);
    }

    public String getgxTv_SdtSDTHorarioExpres_Costo() {
        return this.f12841l;
    }

    public BigDecimal getgxTv_SdtSDTHorarioExpres_Costoenvio() {
        return this.f12834e;
    }

    public String getgxTv_SdtSDTHorarioExpres_Horafin() {
        return this.f12843n;
    }

    public String getgxTv_SdtSDTHorarioExpres_Horainicio() {
        return this.f12842m;
    }

    public String getgxTv_SdtSDTHorarioExpres_Horario() {
        return this.f12840k;
    }

    public long getgxTv_SdtSDTHorarioExpres_Horcid() {
        return this.f12833d;
    }

    @k0
    public String getgxTv_SdtSDTHorarioExpres_Imagen() {
        return this.f12844o;
    }

    public String getgxTv_SdtSDTHorarioExpres_Imagen_gxi() {
        return this.f12838i;
    }

    public String getgxTv_SdtSDTHorarioExpres_Texto() {
        return this.f12839j;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f12837h = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12844o = "";
        this.f12830a = (byte) 1;
        this.f12838i = "";
        this.f12839j = "";
        this.f12840k = "";
        this.f12841l = "";
        this.f12842m = "";
        this.f12843n = "";
        this.f12834e = h2.k.f28513a;
        this.f12835f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12837h = false;
        this.f12835f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12832c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12835f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12831b = (short) 0;
                this.f12836g = false;
                if (d0.strcmp2(jVar.h0(), "Imagen")) {
                    this.f12844o = jVar.m0();
                    this.f12836g = true;
                    if (t02 > 0) {
                        this.f12831b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen_GXI")) {
                    this.f12838i = jVar.m0();
                    this.f12836g = true;
                    if (t02 > 0) {
                        this.f12831b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Texto")) {
                    this.f12839j = jVar.m0();
                    this.f12836g = true;
                    if (t02 > 0) {
                        this.f12831b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Horario")) {
                    this.f12840k = jVar.m0();
                    this.f12836g = true;
                    if (t02 > 0) {
                        this.f12831b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Costo")) {
                    this.f12841l = jVar.m0();
                    this.f12836g = true;
                    if (t02 > 0) {
                        this.f12831b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "horcId")) {
                    this.f12833d = getnumericvalue(jVar.m0());
                    this.f12836g = true;
                    if (t02 > 0) {
                        this.f12831b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "HoraInicio")) {
                    this.f12842m = jVar.m0();
                    this.f12836g = true;
                    if (t02 > 0) {
                        this.f12831b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "HoraFin")) {
                    this.f12843n = jVar.m0();
                    this.f12836g = true;
                    if (t02 > 0) {
                        this.f12831b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CostoEnvio")) {
                    this.f12834e = h2.k.f(jVar.m0());
                    this.f12836g = true;
                    if (t02 > 0) {
                        this.f12831b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12836g) {
                    this.f12831b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12832c = (short) (this.f12832c + 1);
                if (this.f12831b == 0 || this.f12837h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12835f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12832c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTHorarioExpres_Costo(String str) {
        this.f12830a = (byte) 0;
        this.f12841l = str;
    }

    public void setgxTv_SdtSDTHorarioExpres_Costoenvio(BigDecimal bigDecimal) {
        this.f12830a = (byte) 0;
        this.f12834e = bigDecimal;
    }

    public void setgxTv_SdtSDTHorarioExpres_Horafin(String str) {
        this.f12830a = (byte) 0;
        this.f12843n = str;
    }

    public void setgxTv_SdtSDTHorarioExpres_Horainicio(String str) {
        this.f12830a = (byte) 0;
        this.f12842m = str;
    }

    public void setgxTv_SdtSDTHorarioExpres_Horario(String str) {
        this.f12830a = (byte) 0;
        this.f12840k = str;
    }

    public void setgxTv_SdtSDTHorarioExpres_Horcid(long j10) {
        this.f12830a = (byte) 0;
        this.f12833d = j10;
    }

    public void setgxTv_SdtSDTHorarioExpres_Imagen(String str) {
        this.f12830a = (byte) 0;
        this.f12844o = str;
    }

    public void setgxTv_SdtSDTHorarioExpres_Imagen_gxi(String str) {
        this.f12830a = (byte) 0;
        this.f12838i = str;
    }

    public void setgxTv_SdtSDTHorarioExpres_Texto(String str) {
        this.f12830a = (byte) 0;
        this.f12839j = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTHorarioExpres";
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
        kVar.s("Imagen", this.f12844o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Imagen_GXI", this.f12838i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Texto", this.f12839j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Horario", this.f12840k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Costo", this.f12841l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("horcId", d0.trim(d0.str(this.f12833d, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("HoraInicio", this.f12842m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("HoraFin", this.f12843n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CostoEnvio", d0.trim(d0.strNoRound(this.f12834e, 10, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTHorarioExpres(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTHorarioExpres");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTHorarioExpres(u0 u0Var) {
        super(u0Var, "SdtSDTHorarioExpres");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Imagen", this.f12844o, false, false);
        AddObjectProperty("Imagen_GXI", this.f12838i, false, false);
        AddObjectProperty("Texto", this.f12839j, false, false);
        AddObjectProperty("Horario", this.f12840k, false, false);
        AddObjectProperty("Costo", this.f12841l, false, false);
        AddObjectProperty("horcId", Long.valueOf(this.f12833d), false, false);
        AddObjectProperty("HoraInicio", this.f12842m, false, false);
        AddObjectProperty("HoraFin", this.f12843n, false, false);
        AddObjectProperty("CostoEnvio", this.f12834e, false, false);
    }
}
