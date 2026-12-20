package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTServSucGeo_SDTServSucGeoItem extends com.genexus.xml.c {

    /* renamed from: q, reason: collision with root package name */
    private static HashMap f13912q = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13913a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f13914b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13915c;

    /* renamed from: d, reason: collision with root package name */
    protected short f13916d;

    /* renamed from: e, reason: collision with root package name */
    protected long f13917e;

    /* renamed from: f, reason: collision with root package name */
    protected long f13918f;

    /* renamed from: g, reason: collision with root package name */
    protected long f13919g;

    /* renamed from: h, reason: collision with root package name */
    protected BigDecimal f13920h;

    /* renamed from: i, reason: collision with root package name */
    protected BigDecimal f13921i;

    /* renamed from: j, reason: collision with root package name */
    protected String f13922j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f13923k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f13924l;

    /* renamed from: m, reason: collision with root package name */
    protected String f13925m;

    /* renamed from: n, reason: collision with root package name */
    protected String f13926n;

    /* renamed from: o, reason: collision with root package name */
    protected String f13927o;

    /* renamed from: p, reason: collision with root package name */
    protected String f13928p;

    public SdtSDTServSucGeo_SDTServSucGeoItem() {
        this(new u0(SdtSDTServSucGeo_SDTServSucGeoItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13912q.get(str);
    }

    public String getgxTv_SdtSDTServSucGeo_SDTServSucGeoItem_Direccion() {
        return this.f13926n;
    }

    public String getgxTv_SdtSDTServSucGeo_SDTServSucGeoItem_Horario() {
        return this.f13927o;
    }

    public BigDecimal getgxTv_SdtSDTServSucGeo_SDTServSucGeoItem_Latitud() {
        return this.f13920h;
    }

    public BigDecimal getgxTv_SdtSDTServSucGeo_SDTServSucGeoItem_Longitud() {
        return this.f13921i;
    }

    public byte getgxTv_SdtSDTServSucGeo_SDTServSucGeoItem_Serviciolacomer() {
        return this.f13914b;
    }

    public long getgxTv_SdtSDTServSucGeo_SDTServSucGeoItem_Succid() {
        return this.f13918f;
    }

    public long getgxTv_SdtSDTServSucGeo_SDTServSucGeoItem_Succidvirtual() {
        return this.f13919g;
    }

    public String getgxTv_SdtSDTServSucGeo_SDTServSucGeoItem_Sucursal() {
        return this.f13925m;
    }

    public String getgxTv_SdtSDTServSucGeo_SDTServSucGeoItem_Telefono() {
        return this.f13928p;
    }

    public long getgxTv_SdtSDTServSucGeo_SDTServSucGeoItem_Tiposucursal() {
        return this.f13917e;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f13924l = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13913a = (byte) 1;
        this.f13925m = "";
        this.f13926n = "";
        this.f13927o = "";
        this.f13928p = "";
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f13920h = bigDecimal;
        this.f13921i = bigDecimal;
        this.f13922j = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13924l = false;
        this.f13922j = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13916d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13922j) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13915c = (short) 0;
                this.f13923k = false;
                if (d0.strcmp2(jVar.h0(), "tipoSucursal")) {
                    this.f13917e = getnumericvalue(jVar.m0());
                    this.f13923k = true;
                    if (t02 > 0) {
                        this.f13915c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "sucursal")) {
                    this.f13925m = jVar.m0();
                    this.f13923k = true;
                    if (t02 > 0) {
                        this.f13915c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "direccion")) {
                    this.f13926n = jVar.m0();
                    this.f13923k = true;
                    if (t02 > 0) {
                        this.f13915c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "servicioLacomer")) {
                    this.f13914b = (byte) getnumericvalue(jVar.m0());
                    this.f13923k = true;
                    if (t02 > 0) {
                        this.f13915c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "horario")) {
                    this.f13927o = jVar.m0();
                    this.f13923k = true;
                    if (t02 > 0) {
                        this.f13915c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succId")) {
                    this.f13918f = getnumericvalue(jVar.m0());
                    this.f13923k = true;
                    if (t02 > 0) {
                        this.f13915c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succIdVirtual")) {
                    this.f13919g = getnumericvalue(jVar.m0());
                    this.f13923k = true;
                    if (t02 > 0) {
                        this.f13915c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "telefono")) {
                    this.f13928p = jVar.m0();
                    this.f13923k = true;
                    if (t02 > 0) {
                        this.f13915c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "latitud")) {
                    this.f13920h = h2.k.f(jVar.m0());
                    this.f13923k = true;
                    if (t02 > 0) {
                        this.f13915c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "longitud")) {
                    this.f13921i = h2.k.f(jVar.m0());
                    this.f13923k = true;
                    if (t02 > 0) {
                        this.f13915c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13923k) {
                    this.f13915c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13916d = (short) (this.f13916d + 1);
                if (this.f13915c == 0 || this.f13924l) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13922j);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13916d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTServSucGeo_SDTServSucGeoItem_Direccion(String str) {
        this.f13913a = (byte) 0;
        this.f13926n = str;
    }

    public void setgxTv_SdtSDTServSucGeo_SDTServSucGeoItem_Horario(String str) {
        this.f13913a = (byte) 0;
        this.f13927o = str;
    }

    public void setgxTv_SdtSDTServSucGeo_SDTServSucGeoItem_Latitud(BigDecimal bigDecimal) {
        this.f13913a = (byte) 0;
        this.f13920h = bigDecimal;
    }

    public void setgxTv_SdtSDTServSucGeo_SDTServSucGeoItem_Longitud(BigDecimal bigDecimal) {
        this.f13913a = (byte) 0;
        this.f13921i = bigDecimal;
    }

    public void setgxTv_SdtSDTServSucGeo_SDTServSucGeoItem_Serviciolacomer(byte b10) {
        this.f13913a = (byte) 0;
        this.f13914b = b10;
    }

    public void setgxTv_SdtSDTServSucGeo_SDTServSucGeoItem_Succid(long j10) {
        this.f13913a = (byte) 0;
        this.f13918f = j10;
    }

    public void setgxTv_SdtSDTServSucGeo_SDTServSucGeoItem_Succidvirtual(long j10) {
        this.f13913a = (byte) 0;
        this.f13919g = j10;
    }

    public void setgxTv_SdtSDTServSucGeo_SDTServSucGeoItem_Sucursal(String str) {
        this.f13913a = (byte) 0;
        this.f13925m = str;
    }

    public void setgxTv_SdtSDTServSucGeo_SDTServSucGeoItem_Telefono(String str) {
        this.f13913a = (byte) 0;
        this.f13928p = str;
    }

    public void setgxTv_SdtSDTServSucGeo_SDTServSucGeoItem_Tiposucursal(long j10) {
        this.f13913a = (byte) 0;
        this.f13917e = j10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTServSucGeo.SDTServSucGeoItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("tipoSucursal", d0.trim(d0.str(this.f13917e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("sucursal", this.f13925m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("direccion", this.f13926n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("servicioLacomer", d0.trim(d0.str(this.f13914b, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("horario", this.f13927o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succId", d0.trim(d0.str(this.f13918f, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succIdVirtual", d0.trim(d0.str(this.f13919g, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("telefono", this.f13928p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("latitud", d0.trim(d0.strNoRound(this.f13920h, 10, 6)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("longitud", d0.trim(d0.strNoRound(this.f13921i, 10, 6)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTServSucGeo_SDTServSucGeoItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTServSucGeo_SDTServSucGeoItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTServSucGeo_SDTServSucGeoItem(u0 u0Var) {
        super(u0Var, "SdtSDTServSucGeo_SDTServSucGeoItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("tipoSucursal", Long.valueOf(this.f13917e), false, false);
        AddObjectProperty("sucursal", this.f13925m, false, false);
        AddObjectProperty("direccion", this.f13926n, false, false);
        AddObjectProperty("servicioLacomer", Byte.valueOf(this.f13914b), false, false);
        AddObjectProperty("horario", this.f13927o, false, false);
        AddObjectProperty("succId", Long.valueOf(this.f13918f), false, false);
        AddObjectProperty("succIdVirtual", Long.valueOf(this.f13919g), false, false);
        AddObjectProperty("telefono", this.f13928p, false, false);
        AddObjectProperty("latitud", this.f13920h, false, false);
        AddObjectProperty("longitud", this.f13921i, false, false);
    }
}
