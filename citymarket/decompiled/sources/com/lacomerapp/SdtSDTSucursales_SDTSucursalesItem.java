package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTSucursales_SDTSucursalesItem extends com.genexus.xml.c {

    /* renamed from: y, reason: collision with root package name */
    private static HashMap f14070y = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f14071a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f14072b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14073c;

    /* renamed from: d, reason: collision with root package name */
    protected short f14074d;

    /* renamed from: e, reason: collision with root package name */
    protected long f14075e;

    /* renamed from: f, reason: collision with root package name */
    protected long f14076f;

    /* renamed from: g, reason: collision with root package name */
    protected long f14077g;

    /* renamed from: h, reason: collision with root package name */
    protected BigDecimal f14078h;

    /* renamed from: i, reason: collision with root package name */
    protected BigDecimal f14079i;

    /* renamed from: j, reason: collision with root package name */
    protected BigDecimal f14080j;

    /* renamed from: k, reason: collision with root package name */
    protected String f14081k;

    /* renamed from: l, reason: collision with root package name */
    protected String f14082l;

    /* renamed from: m, reason: collision with root package name */
    protected String f14083m;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f14084n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f14085o;

    /* renamed from: p, reason: collision with root package name */
    protected String f14086p;

    /* renamed from: q, reason: collision with root package name */
    protected String f14087q;

    /* renamed from: r, reason: collision with root package name */
    protected String f14088r;

    /* renamed from: s, reason: collision with root package name */
    protected String f14089s;

    /* renamed from: t, reason: collision with root package name */
    protected String f14090t;

    /* renamed from: u, reason: collision with root package name */
    protected String f14091u;

    /* renamed from: v, reason: collision with root package name */
    protected String f14092v;

    /* renamed from: w, reason: collision with root package name */
    protected String f14093w;

    /* renamed from: x, reason: collision with root package name */
    protected String f14094x;

    public SdtSDTSucursales_SDTSucursalesItem() {
        this(new u0(SdtSDTSucursales_SDTSucursalesItem.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtSDTSucursales_SDTSucursalesItem_Serviciolacomer((byte) d0.lval(dVar.k("servicioLacomer")));
        setgxTv_SdtSDTSucursales_SDTSucursalesItem_Succid(d0.lval(dVar.k("succId")));
        setgxTv_SdtSDTSucursales_SDTSucursalesItem_Succidvirtual(d0.lval(dVar.k("succIdVirtual")));
        setgxTv_SdtSDTSucursales_SDTSucursalesItem_Sucursal(dVar.k("sucursal"));
        setgxTv_SdtSDTSucursales_SDTSucursalesItem_Direccion(dVar.k("direccion"));
        setgxTv_SdtSDTSucursales_SDTSucursalesItem_Tiposucursal(d0.lval(dVar.k("tipoSucursal")));
        setgxTv_SdtSDTSucursales_SDTSucursalesItem_Succurlimg(dVar.k("succUrlImg"));
        setgxTv_SdtSDTSucursales_SDTSucursalesItem_Horario(dVar.k("horario"));
        setgxTv_SdtSDTSucursales_SDTSucursalesItem_Telefono(dVar.k("telefono"));
        setgxTv_SdtSDTSucursales_SDTSucursalesItem_Latitud(h2.k.f(dVar.k("latitud")));
        setgxTv_SdtSDTSucursales_SDTSucursalesItem_Longitud(h2.k.f(dVar.k("longitud")));
        setgxTv_SdtSDTSucursales_SDTSucursalesItem_Geolocation(dVar.k("geolocation"));
        setgxTv_SdtSDTSucursales_SDTSucursalesItem_Pinimage(dVar.k("PinImage"));
        setgxTv_SdtSDTSucursales_SDTSucursalesItem_Distancia(h2.k.f(dVar.k("Distancia")));
        setgxTv_SdtSDTSucursales_SDTSucursalesItem_Mensajeresaltado(dVar.k("mensajeResaltado"));
        setgxTv_SdtSDTSucursales_SDTSucursalesItem_Mensaje(dVar.k("mensaje"));
        setgxTv_SdtSDTSucursales_SDTSucursalesItem_Alternasjson(dVar.k("AlternasJSON"));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f14070y.get(str);
    }

    public String getgxTv_SdtSDTSucursales_SDTSucursalesItem_Alternasjson() {
        return this.f14086p;
    }

    public String getgxTv_SdtSDTSucursales_SDTSucursalesItem_Direccion() {
        return this.f14088r;
    }

    public BigDecimal getgxTv_SdtSDTSucursales_SDTSucursalesItem_Distancia() {
        return this.f14080j;
    }

    public String getgxTv_SdtSDTSucursales_SDTSucursalesItem_Geolocation() {
        return this.f14082l;
    }

    public String getgxTv_SdtSDTSucursales_SDTSucursalesItem_Horario() {
        return this.f14090t;
    }

    public BigDecimal getgxTv_SdtSDTSucursales_SDTSucursalesItem_Latitud() {
        return this.f14078h;
    }

    public BigDecimal getgxTv_SdtSDTSucursales_SDTSucursalesItem_Longitud() {
        return this.f14079i;
    }

    public String getgxTv_SdtSDTSucursales_SDTSucursalesItem_Mensaje() {
        return this.f14093w;
    }

    public String getgxTv_SdtSDTSucursales_SDTSucursalesItem_Mensajeresaltado() {
        return this.f14092v;
    }

    @k0
    public String getgxTv_SdtSDTSucursales_SDTSucursalesItem_Pinimage() {
        return this.f14094x;
    }

    public String getgxTv_SdtSDTSucursales_SDTSucursalesItem_Pinimage_gxi() {
        return this.f14091u;
    }

    public byte getgxTv_SdtSDTSucursales_SDTSucursalesItem_Serviciolacomer() {
        return this.f14071a;
    }

    public long getgxTv_SdtSDTSucursales_SDTSucursalesItem_Succid() {
        return this.f14075e;
    }

    public long getgxTv_SdtSDTSucursales_SDTSucursalesItem_Succidvirtual() {
        return this.f14076f;
    }

    public String getgxTv_SdtSDTSucursales_SDTSucursalesItem_Succurlimg() {
        return this.f14089s;
    }

    public String getgxTv_SdtSDTSucursales_SDTSucursalesItem_Sucursal() {
        return this.f14087q;
    }

    public String getgxTv_SdtSDTSucursales_SDTSucursalesItem_Telefono() {
        return this.f14081k;
    }

    public long getgxTv_SdtSDTSucursales_SDTSucursalesItem_Tiposucursal() {
        return this.f14077g;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f14085o = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14072b = (byte) 1;
        this.f14087q = "";
        this.f14088r = "";
        this.f14089s = "";
        this.f14090t = "";
        this.f14081k = "";
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f14078h = bigDecimal;
        this.f14079i = bigDecimal;
        this.f14082l = "";
        this.f14094x = "";
        this.f14091u = "";
        this.f14080j = bigDecimal;
        this.f14092v = "";
        this.f14093w = "";
        this.f14086p = "";
        this.f14083m = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14085o = false;
        this.f14083m = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14074d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14083m) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14073c = (short) 0;
                this.f14084n = false;
                if (d0.strcmp2(jVar.h0(), "servicioLacomer")) {
                    this.f14071a = (byte) getnumericvalue(jVar.m0());
                    this.f14084n = true;
                    if (t02 > 0) {
                        this.f14073c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succId")) {
                    this.f14075e = getnumericvalue(jVar.m0());
                    this.f14084n = true;
                    if (t02 > 0) {
                        this.f14073c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succIdVirtual")) {
                    this.f14076f = getnumericvalue(jVar.m0());
                    this.f14084n = true;
                    if (t02 > 0) {
                        this.f14073c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "sucursal")) {
                    this.f14087q = jVar.m0();
                    this.f14084n = true;
                    if (t02 > 0) {
                        this.f14073c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "direccion")) {
                    this.f14088r = jVar.m0();
                    this.f14084n = true;
                    if (t02 > 0) {
                        this.f14073c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipoSucursal")) {
                    this.f14077g = getnumericvalue(jVar.m0());
                    this.f14084n = true;
                    if (t02 > 0) {
                        this.f14073c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succUrlImg")) {
                    this.f14089s = jVar.m0();
                    this.f14084n = true;
                    if (t02 > 0) {
                        this.f14073c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "horario")) {
                    this.f14090t = jVar.m0();
                    this.f14084n = true;
                    if (t02 > 0) {
                        this.f14073c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "telefono")) {
                    this.f14081k = jVar.m0();
                    this.f14084n = true;
                    if (t02 > 0) {
                        this.f14073c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "latitud")) {
                    this.f14078h = h2.k.f(jVar.m0());
                    this.f14084n = true;
                    if (t02 > 0) {
                        this.f14073c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "longitud")) {
                    this.f14079i = h2.k.f(jVar.m0());
                    this.f14084n = true;
                    if (t02 > 0) {
                        this.f14073c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "geolocation")) {
                    this.f14082l = jVar.m0();
                    this.f14084n = true;
                    if (t02 > 0) {
                        this.f14073c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PinImage")) {
                    this.f14094x = jVar.m0();
                    this.f14084n = true;
                    if (t02 > 0) {
                        this.f14073c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PinImage_GXI")) {
                    this.f14091u = jVar.m0();
                    this.f14084n = true;
                    if (t02 > 0) {
                        this.f14073c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Distancia")) {
                    this.f14080j = h2.k.f(jVar.m0());
                    this.f14084n = true;
                    if (t02 > 0) {
                        this.f14073c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "mensajeResaltado")) {
                    this.f14092v = jVar.m0();
                    this.f14084n = true;
                    if (t02 > 0) {
                        this.f14073c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "mensaje")) {
                    this.f14093w = jVar.m0();
                    this.f14084n = true;
                    if (t02 > 0) {
                        this.f14073c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AlternasJSON")) {
                    this.f14086p = jVar.m0();
                    this.f14084n = true;
                    if (t02 > 0) {
                        this.f14073c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14084n) {
                    this.f14073c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14074d = (short) (this.f14074d + 1);
                if (this.f14073c == 0 || this.f14085o) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14083m);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14074d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("servicioLacomer", d0.trim(d0.str(this.f14071a, 1, 0)));
        dVar.b("succId", d0.trim(d0.str(this.f14075e, 10, 0)));
        dVar.b("succIdVirtual", d0.trim(d0.str(this.f14076f, 10, 0)));
        dVar.b("sucursal", d0.trim(this.f14087q));
        dVar.b("direccion", d0.trim(this.f14088r));
        dVar.b("tipoSucursal", d0.trim(d0.str(this.f14077g, 10, 0)));
        dVar.b("succUrlImg", d0.trim(this.f14089s));
        dVar.b("horario", d0.trim(this.f14090t));
        dVar.b("telefono", d0.trim(this.f14081k));
        dVar.b("latitud", d0.trim(d0.str(this.f14078h, 12, 8)));
        dVar.b("longitud", d0.trim(d0.str(this.f14079i, 12, 8)));
        dVar.b("geolocation", d0.trim(this.f14082l));
        String str = this.f14094x;
        dVar.b("PinImage", (str == null || str.length() != 0) ? d0.trim(this.f14094x) : h2.r.b(this.f14091u));
        dVar.b("Distancia", d0.trim(d0.str(this.f14080j, 8, 2)));
        dVar.b("mensajeResaltado", d0.trim(this.f14092v));
        dVar.b("mensaje", d0.trim(this.f14093w));
        dVar.b("AlternasJSON", d0.trim(this.f14086p));
    }

    public void setgxTv_SdtSDTSucursales_SDTSucursalesItem_Alternasjson(String str) {
        this.f14072b = (byte) 0;
        this.f14086p = str;
    }

    public void setgxTv_SdtSDTSucursales_SDTSucursalesItem_Direccion(String str) {
        this.f14072b = (byte) 0;
        this.f14088r = str;
    }

    public void setgxTv_SdtSDTSucursales_SDTSucursalesItem_Distancia(BigDecimal bigDecimal) {
        this.f14072b = (byte) 0;
        this.f14080j = bigDecimal;
    }

    public void setgxTv_SdtSDTSucursales_SDTSucursalesItem_Geolocation(String str) {
        this.f14072b = (byte) 0;
        this.f14082l = str;
    }

    public void setgxTv_SdtSDTSucursales_SDTSucursalesItem_Horario(String str) {
        this.f14072b = (byte) 0;
        this.f14090t = str;
    }

    public void setgxTv_SdtSDTSucursales_SDTSucursalesItem_Latitud(BigDecimal bigDecimal) {
        this.f14072b = (byte) 0;
        this.f14078h = bigDecimal;
    }

    public void setgxTv_SdtSDTSucursales_SDTSucursalesItem_Longitud(BigDecimal bigDecimal) {
        this.f14072b = (byte) 0;
        this.f14079i = bigDecimal;
    }

    public void setgxTv_SdtSDTSucursales_SDTSucursalesItem_Mensaje(String str) {
        this.f14072b = (byte) 0;
        this.f14093w = str;
    }

    public void setgxTv_SdtSDTSucursales_SDTSucursalesItem_Mensajeresaltado(String str) {
        this.f14072b = (byte) 0;
        this.f14092v = str;
    }

    public void setgxTv_SdtSDTSucursales_SDTSucursalesItem_Pinimage(String str) {
        this.f14072b = (byte) 0;
        this.f14094x = str;
    }

    public void setgxTv_SdtSDTSucursales_SDTSucursalesItem_Pinimage_gxi(String str) {
        this.f14072b = (byte) 0;
        this.f14091u = str;
    }

    public void setgxTv_SdtSDTSucursales_SDTSucursalesItem_Serviciolacomer(byte b10) {
        this.f14072b = (byte) 0;
        this.f14071a = b10;
    }

    public void setgxTv_SdtSDTSucursales_SDTSucursalesItem_Succid(long j10) {
        this.f14072b = (byte) 0;
        this.f14075e = j10;
    }

    public void setgxTv_SdtSDTSucursales_SDTSucursalesItem_Succidvirtual(long j10) {
        this.f14072b = (byte) 0;
        this.f14076f = j10;
    }

    public void setgxTv_SdtSDTSucursales_SDTSucursalesItem_Succurlimg(String str) {
        this.f14072b = (byte) 0;
        this.f14089s = str;
    }

    public void setgxTv_SdtSDTSucursales_SDTSucursalesItem_Sucursal(String str) {
        this.f14072b = (byte) 0;
        this.f14087q = str;
    }

    public void setgxTv_SdtSDTSucursales_SDTSucursalesItem_Telefono(String str) {
        this.f14072b = (byte) 0;
        this.f14081k = str;
    }

    public void setgxTv_SdtSDTSucursales_SDTSucursalesItem_Tiposucursal(long j10) {
        this.f14072b = (byte) 0;
        this.f14077g = j10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTSucursales.SDTSucursalesItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("servicioLacomer", d0.trim(d0.str(this.f14071a, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succId", d0.trim(d0.str(this.f14075e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succIdVirtual", d0.trim(d0.str(this.f14076f, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("sucursal", this.f14087q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("direccion", this.f14088r);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipoSucursal", d0.trim(d0.str(this.f14077g, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succUrlImg", this.f14089s);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("horario", this.f14090t);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("telefono", this.f14081k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("latitud", d0.trim(d0.strNoRound(this.f14078h, 12, 8)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("longitud", d0.trim(d0.strNoRound(this.f14079i, 12, 8)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("geolocation", this.f14082l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PinImage", this.f14094x);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PinImage_GXI", this.f14091u);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Distancia", d0.trim(d0.strNoRound(this.f14080j, 8, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("mensajeResaltado", this.f14092v);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("mensaje", this.f14093w);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("AlternasJSON", this.f14086p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTSucursales_SDTSucursalesItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTSucursales_SDTSucursalesItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTSucursales_SDTSucursalesItem(u0 u0Var) {
        super(u0Var, "SdtSDTSucursales_SDTSucursalesItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("servicioLacomer", Byte.valueOf(this.f14071a), false, false);
        AddObjectProperty("succId", Long.valueOf(this.f14075e), false, false);
        AddObjectProperty("succIdVirtual", Long.valueOf(this.f14076f), false, false);
        AddObjectProperty("sucursal", this.f14087q, false, false);
        AddObjectProperty("direccion", this.f14088r, false, false);
        AddObjectProperty("tipoSucursal", Long.valueOf(this.f14077g), false, false);
        AddObjectProperty("succUrlImg", this.f14089s, false, false);
        AddObjectProperty("horario", this.f14090t, false, false);
        AddObjectProperty("telefono", this.f14081k, false, false);
        AddObjectProperty("latitud", this.f14078h, false, false);
        AddObjectProperty("longitud", this.f14079i, false, false);
        AddObjectProperty("geolocation", this.f14082l, false, false);
        AddObjectProperty("PinImage", this.f14094x, false, false);
        AddObjectProperty("PinImage_GXI", this.f14091u, false, false);
        AddObjectProperty("Distancia", this.f14080j, false, false);
        AddObjectProperty("mensajeResaltado", this.f14092v, false, false);
        AddObjectProperty("mensaje", this.f14093w, false, false);
        AddObjectProperty("AlternasJSON", this.f14086p, false, false);
    }
}
