package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTSucursalGeo_SDTSucursalGeoItem extends com.genexus.xml.c {

    /* renamed from: x, reason: collision with root package name */
    private static HashMap f14025x = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f14026a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f14027b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14028c;

    /* renamed from: d, reason: collision with root package name */
    protected short f14029d;

    /* renamed from: e, reason: collision with root package name */
    protected long f14030e;

    /* renamed from: f, reason: collision with root package name */
    protected long f14031f;

    /* renamed from: g, reason: collision with root package name */
    protected long f14032g;

    /* renamed from: h, reason: collision with root package name */
    protected long f14033h;

    /* renamed from: i, reason: collision with root package name */
    protected BigDecimal f14034i;

    /* renamed from: j, reason: collision with root package name */
    protected BigDecimal f14035j;

    /* renamed from: k, reason: collision with root package name */
    protected BigDecimal f14036k;

    /* renamed from: l, reason: collision with root package name */
    protected BigDecimal f14037l;

    /* renamed from: m, reason: collision with root package name */
    protected BigDecimal f14038m;

    /* renamed from: n, reason: collision with root package name */
    protected String f14039n;

    /* renamed from: o, reason: collision with root package name */
    protected String f14040o;

    /* renamed from: p, reason: collision with root package name */
    protected String f14041p;

    /* renamed from: q, reason: collision with root package name */
    protected boolean f14042q;

    /* renamed from: r, reason: collision with root package name */
    protected boolean f14043r;

    /* renamed from: s, reason: collision with root package name */
    protected String f14044s;

    /* renamed from: t, reason: collision with root package name */
    protected String f14045t;

    /* renamed from: u, reason: collision with root package name */
    protected String f14046u;

    /* renamed from: v, reason: collision with root package name */
    protected String f14047v;

    /* renamed from: w, reason: collision with root package name */
    protected String f14048w;

    public SdtSDTSucursalGeo_SDTSucursalGeoItem() {
        this(new u0(SdtSDTSucursalGeo_SDTSucursalGeoItem.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Tiposucursal(d0.lval(dVar.k("tipoSucursal")));
        setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Sucursal(dVar.k("sucursal"));
        setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Direccion(dVar.k("direccion"));
        setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Serviciolacomer((byte) d0.lval(dVar.k("servicioLacomer")));
        setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Horario(dVar.k("horario"));
        setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Succid(d0.lval(dVar.k("succId")));
        setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Succidvirtual(d0.lval(dVar.k("succIdVirtual")));
        setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Telefono(dVar.k("telefono"));
        setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Latitud(h2.k.f(dVar.k("latitud")));
        setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Longitud(h2.k.f(dVar.k("longitud")));
        setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Geolocation(dVar.k("geolocation"));
        setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Pinimage(dVar.k("PinImage"));
        setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Radio(d0.lval(dVar.k("radio")));
        setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Distancia(h2.k.f(dVar.k("Distancia")));
        setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Distanciareal(h2.k.f(dVar.k("DistanciaReal")));
        setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Costoenv(h2.k.f(dVar.k("CostoEnv")));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f14025x.get(str);
    }

    public BigDecimal getgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Costoenv() {
        return this.f14038m;
    }

    public String getgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Direccion() {
        return this.f14045t;
    }

    public BigDecimal getgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Distancia() {
        return this.f14036k;
    }

    public BigDecimal getgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Distanciareal() {
        return this.f14037l;
    }

    public String getgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Geolocation() {
        return this.f14040o;
    }

    public String getgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Horario() {
        return this.f14046u;
    }

    public BigDecimal getgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Latitud() {
        return this.f14034i;
    }

    public BigDecimal getgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Longitud() {
        return this.f14035j;
    }

    @k0
    public String getgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Pinimage() {
        return this.f14048w;
    }

    public String getgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Pinimage_gxi() {
        return this.f14047v;
    }

    public long getgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Radio() {
        return this.f14033h;
    }

    public byte getgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Serviciolacomer() {
        return this.f14027b;
    }

    public long getgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Succid() {
        return this.f14031f;
    }

    public long getgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Succidvirtual() {
        return this.f14032g;
    }

    public String getgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Sucursal() {
        return this.f14044s;
    }

    public String getgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Telefono() {
        return this.f14039n;
    }

    public long getgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Tiposucursal() {
        return this.f14030e;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f14043r = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14026a = (byte) 1;
        this.f14044s = "";
        this.f14045t = "";
        this.f14046u = "";
        this.f14039n = "";
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f14034i = bigDecimal;
        this.f14035j = bigDecimal;
        this.f14040o = "";
        this.f14048w = "";
        this.f14047v = "";
        this.f14036k = bigDecimal;
        this.f14037l = bigDecimal;
        this.f14038m = bigDecimal;
        this.f14041p = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14043r = false;
        this.f14041p = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14029d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14041p) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14028c = (short) 0;
                this.f14042q = false;
                if (d0.strcmp2(jVar.h0(), "tipoSucursal")) {
                    this.f14030e = getnumericvalue(jVar.m0());
                    this.f14042q = true;
                    if (t02 > 0) {
                        this.f14028c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "sucursal")) {
                    this.f14044s = jVar.m0();
                    this.f14042q = true;
                    if (t02 > 0) {
                        this.f14028c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "direccion")) {
                    this.f14045t = jVar.m0();
                    this.f14042q = true;
                    if (t02 > 0) {
                        this.f14028c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "servicioLacomer")) {
                    this.f14027b = (byte) getnumericvalue(jVar.m0());
                    this.f14042q = true;
                    if (t02 > 0) {
                        this.f14028c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "horario")) {
                    this.f14046u = jVar.m0();
                    this.f14042q = true;
                    if (t02 > 0) {
                        this.f14028c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succId")) {
                    this.f14031f = getnumericvalue(jVar.m0());
                    this.f14042q = true;
                    if (t02 > 0) {
                        this.f14028c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succIdVirtual")) {
                    this.f14032g = getnumericvalue(jVar.m0());
                    this.f14042q = true;
                    if (t02 > 0) {
                        this.f14028c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "telefono")) {
                    this.f14039n = jVar.m0();
                    this.f14042q = true;
                    if (t02 > 0) {
                        this.f14028c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "latitud")) {
                    this.f14034i = h2.k.f(jVar.m0());
                    this.f14042q = true;
                    if (t02 > 0) {
                        this.f14028c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "longitud")) {
                    this.f14035j = h2.k.f(jVar.m0());
                    this.f14042q = true;
                    if (t02 > 0) {
                        this.f14028c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "geolocation")) {
                    this.f14040o = jVar.m0();
                    this.f14042q = true;
                    if (t02 > 0) {
                        this.f14028c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PinImage")) {
                    this.f14048w = jVar.m0();
                    this.f14042q = true;
                    if (t02 > 0) {
                        this.f14028c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PinImage_GXI")) {
                    this.f14047v = jVar.m0();
                    this.f14042q = true;
                    if (t02 > 0) {
                        this.f14028c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "radio")) {
                    this.f14033h = getnumericvalue(jVar.m0());
                    this.f14042q = true;
                    if (t02 > 0) {
                        this.f14028c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Distancia")) {
                    this.f14036k = h2.k.f(jVar.m0());
                    this.f14042q = true;
                    if (t02 > 0) {
                        this.f14028c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DistanciaReal")) {
                    this.f14037l = h2.k.f(jVar.m0());
                    this.f14042q = true;
                    if (t02 > 0) {
                        this.f14028c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CostoEnv")) {
                    this.f14038m = h2.k.f(jVar.m0());
                    this.f14042q = true;
                    if (t02 > 0) {
                        this.f14028c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14042q) {
                    this.f14028c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14029d = (short) (this.f14029d + 1);
                if (this.f14028c == 0 || this.f14043r) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14041p);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14029d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("tipoSucursal", d0.trim(d0.str(this.f14030e, 10, 0)));
        dVar.b("sucursal", d0.trim(this.f14044s));
        dVar.b("direccion", d0.trim(this.f14045t));
        dVar.b("servicioLacomer", d0.trim(d0.str(this.f14027b, 1, 0)));
        dVar.b("horario", d0.trim(this.f14046u));
        dVar.b("succId", d0.trim(d0.str(this.f14031f, 10, 0)));
        dVar.b("succIdVirtual", d0.trim(d0.str(this.f14032g, 10, 0)));
        dVar.b("telefono", d0.trim(this.f14039n));
        dVar.b("latitud", d0.trim(d0.str(this.f14034i, 10, 8)));
        dVar.b("longitud", d0.trim(d0.str(this.f14035j, 10, 8)));
        dVar.b("geolocation", d0.trim(this.f14040o));
        String str = this.f14048w;
        dVar.b("PinImage", (str == null || str.length() != 0) ? d0.trim(this.f14048w) : h2.r.b(this.f14047v));
        dVar.b("radio", d0.trim(d0.str(this.f14033h, 10, 0)));
        dVar.b("Distancia", d0.trim(d0.str(this.f14036k, 14, 3)));
        dVar.b("DistanciaReal", d0.trim(d0.str(this.f14037l, 14, 6)));
        dVar.b("CostoEnv", d0.trim(d0.str(this.f14038m, 10, 2)));
    }

    public void setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Costoenv(BigDecimal bigDecimal) {
        this.f14026a = (byte) 0;
        this.f14038m = bigDecimal;
    }

    public void setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Direccion(String str) {
        this.f14026a = (byte) 0;
        this.f14045t = str;
    }

    public void setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Distancia(BigDecimal bigDecimal) {
        this.f14026a = (byte) 0;
        this.f14036k = bigDecimal;
    }

    public void setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Distanciareal(BigDecimal bigDecimal) {
        this.f14026a = (byte) 0;
        this.f14037l = bigDecimal;
    }

    public void setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Geolocation(String str) {
        this.f14026a = (byte) 0;
        this.f14040o = str;
    }

    public void setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Horario(String str) {
        this.f14026a = (byte) 0;
        this.f14046u = str;
    }

    public void setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Latitud(BigDecimal bigDecimal) {
        this.f14026a = (byte) 0;
        this.f14034i = bigDecimal;
    }

    public void setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Longitud(BigDecimal bigDecimal) {
        this.f14026a = (byte) 0;
        this.f14035j = bigDecimal;
    }

    public void setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Pinimage(String str) {
        this.f14026a = (byte) 0;
        this.f14048w = str;
    }

    public void setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Pinimage_gxi(String str) {
        this.f14026a = (byte) 0;
        this.f14047v = str;
    }

    public void setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Radio(long j10) {
        this.f14026a = (byte) 0;
        this.f14033h = j10;
    }

    public void setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Serviciolacomer(byte b10) {
        this.f14026a = (byte) 0;
        this.f14027b = b10;
    }

    public void setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Succid(long j10) {
        this.f14026a = (byte) 0;
        this.f14031f = j10;
    }

    public void setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Succidvirtual(long j10) {
        this.f14026a = (byte) 0;
        this.f14032g = j10;
    }

    public void setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Sucursal(String str) {
        this.f14026a = (byte) 0;
        this.f14044s = str;
    }

    public void setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Telefono(String str) {
        this.f14026a = (byte) 0;
        this.f14039n = str;
    }

    public void setgxTv_SdtSDTSucursalGeo_SDTSucursalGeoItem_Tiposucursal(long j10) {
        this.f14026a = (byte) 0;
        this.f14030e = j10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTSucursalGeo.SDTSucursalGeoItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("tipoSucursal", d0.trim(d0.str(this.f14030e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("sucursal", this.f14044s);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("direccion", this.f14045t);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("servicioLacomer", d0.trim(d0.str(this.f14027b, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("horario", this.f14046u);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succId", d0.trim(d0.str(this.f14031f, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succIdVirtual", d0.trim(d0.str(this.f14032g, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("telefono", this.f14039n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("latitud", d0.trim(d0.strNoRound(this.f14034i, 10, 8)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("longitud", d0.trim(d0.strNoRound(this.f14035j, 10, 8)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("geolocation", this.f14040o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PinImage", this.f14048w);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PinImage_GXI", this.f14047v);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("radio", d0.trim(d0.str(this.f14033h, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Distancia", d0.trim(d0.strNoRound(this.f14036k, 14, 3)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DistanciaReal", d0.trim(d0.strNoRound(this.f14037l, 14, 6)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CostoEnv", d0.trim(d0.strNoRound(this.f14038m, 10, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTSucursalGeo_SDTSucursalGeoItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTSucursalGeo_SDTSucursalGeoItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTSucursalGeo_SDTSucursalGeoItem(u0 u0Var) {
        super(u0Var, "SdtSDTSucursalGeo_SDTSucursalGeoItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("tipoSucursal", Long.valueOf(this.f14030e), false, false);
        AddObjectProperty("sucursal", this.f14044s, false, false);
        AddObjectProperty("direccion", this.f14045t, false, false);
        AddObjectProperty("servicioLacomer", Byte.valueOf(this.f14027b), false, false);
        AddObjectProperty("horario", this.f14046u, false, false);
        AddObjectProperty("succId", Long.valueOf(this.f14031f), false, false);
        AddObjectProperty("succIdVirtual", Long.valueOf(this.f14032g), false, false);
        AddObjectProperty("telefono", this.f14039n, false, false);
        AddObjectProperty("latitud", this.f14034i, false, false);
        AddObjectProperty("longitud", this.f14035j, false, false);
        AddObjectProperty("geolocation", this.f14040o, false, false);
        AddObjectProperty("PinImage", this.f14048w, false, false);
        AddObjectProperty("PinImage_GXI", this.f14047v, false, false);
        AddObjectProperty("radio", Long.valueOf(this.f14033h), false, false);
        AddObjectProperty("Distancia", this.f14036k, false, false);
        AddObjectProperty("DistanciaReal", this.f14037l, false, false);
        AddObjectProperty("CostoEnv", this.f14038m, false, false);
    }
}
