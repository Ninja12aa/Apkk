package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTDepartamentoOff_SDTDepartamentoOffItem extends com.genexus.xml.c {

    /* renamed from: y, reason: collision with root package name */
    private static HashMap f12582y = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12583a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f12584b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f12585c;

    /* renamed from: d, reason: collision with root package name */
    protected short f12586d;

    /* renamed from: e, reason: collision with root package name */
    protected short f12587e;

    /* renamed from: f, reason: collision with root package name */
    protected short f12588f;

    /* renamed from: g, reason: collision with root package name */
    protected long f12589g;

    /* renamed from: h, reason: collision with root package name */
    protected long f12590h;

    /* renamed from: i, reason: collision with root package name */
    protected long f12591i;

    /* renamed from: j, reason: collision with root package name */
    protected long f12592j;

    /* renamed from: k, reason: collision with root package name */
    protected String f12593k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f12594l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f12595m;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f12596n;

    /* renamed from: o, reason: collision with root package name */
    protected String f12597o;

    /* renamed from: p, reason: collision with root package name */
    protected String f12598p;

    /* renamed from: q, reason: collision with root package name */
    protected String f12599q;

    /* renamed from: r, reason: collision with root package name */
    protected String f12600r;

    /* renamed from: s, reason: collision with root package name */
    protected String f12601s;

    /* renamed from: t, reason: collision with root package name */
    protected String f12602t;

    /* renamed from: u, reason: collision with root package name */
    protected String f12603u;

    /* renamed from: v, reason: collision with root package name */
    protected String f12604v;

    /* renamed from: w, reason: collision with root package name */
    protected String f12605w;

    /* renamed from: x, reason: collision with root package name */
    protected String f12606x;

    public SdtSDTDepartamentoOff_SDTDepartamentoOffItem() {
        this(new u0(SdtSDTDepartamentoOff_SDTDepartamentoOffItem.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Departamentonombre(dVar.k("DepartamentoNombre"));
        setgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Departamentoimagen(dVar.k("DepartamentoImagen"));
        setgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Departamentoimagenp(dVar.k("DepartamentoImagenP"));
        setgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Departamentoid(d0.lval(dVar.k("DepartamentoId")));
        setgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Departamentobusqueda(dVar.k("DepartamentoBusqueda"));
        setgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Departamentotipo((byte) d0.lval(dVar.k("DepartamentoTipo")));
        setgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Departamentototalarticulos(dVar.k("DepartamentoTotalArticulos"));
        setgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Departamentoarticulostotal(d0.lval(dVar.k("DEpartamentoArticulosTotal")));
        setgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Isseleccion(d0.boolval(dVar.k("isSeleccion")));
        setgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Num((short) d0.lval(dVar.k("Num")));
        setgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Selectorimage(dVar.k("SelectorImage"));
        setgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Departamentonombren(dVar.k("DepartamentoNombreN"));
        setgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Departamentovirtualid(d0.lval(dVar.k("DepartamentoVirtualId")));
        setgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Departamentopadreid(d0.lval(dVar.k("DepartamentoPadreId")));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12582y.get(str);
    }

    public long getgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Departamentoarticulostotal() {
        return this.f12590h;
    }

    public String getgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Departamentobusqueda() {
        return this.f12600r;
    }

    public long getgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Departamentoid() {
        return this.f12589g;
    }

    @k0
    public String getgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Departamentoimagen() {
        return this.f12604v;
    }

    public String getgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Departamentoimagen_gxi() {
        return this.f12598p;
    }

    @k0
    public String getgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Departamentoimagenp() {
        return this.f12605w;
    }

    public byte getgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Departamentoimagenp_N() {
        return this.f12584b;
    }

    public String getgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Departamentoimagenp_gxi() {
        return this.f12599q;
    }

    public String getgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Departamentonombre() {
        return this.f12597o;
    }

    public String getgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Departamentonombren() {
        return this.f12603u;
    }

    public long getgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Departamentopadreid() {
        return this.f12592j;
    }

    public byte getgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Departamentotipo() {
        return this.f12585c;
    }

    public String getgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Departamentototalarticulos() {
        return this.f12601s;
    }

    public long getgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Departamentovirtualid() {
        return this.f12591i;
    }

    public boolean getgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Isseleccion() {
        return this.f12594l;
    }

    public short getgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Num() {
        return this.f12586d;
    }

    @k0
    public String getgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Selectorimage() {
        return this.f12606x;
    }

    public String getgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Selectorimage_gxi() {
        return this.f12602t;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f12596n = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12597o = "";
        this.f12583a = (byte) 1;
        this.f12604v = "";
        this.f12598p = "";
        this.f12605w = "";
        this.f12584b = (byte) 1;
        this.f12599q = "";
        this.f12600r = "";
        this.f12601s = "";
        this.f12606x = "";
        this.f12602t = "";
        this.f12603u = "";
        this.f12593k = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12596n = false;
        this.f12593k = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12588f = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12593k) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12587e = (short) 0;
                this.f12595m = false;
                if (d0.strcmp2(jVar.h0(), "DepartamentoNombre")) {
                    this.f12597o = jVar.m0();
                    this.f12595m = true;
                    if (t02 > 0) {
                        this.f12587e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DepartamentoImagen")) {
                    this.f12604v = jVar.m0();
                    this.f12595m = true;
                    if (t02 > 0) {
                        this.f12587e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DepartamentoImagen_GXI")) {
                    this.f12598p = jVar.m0();
                    this.f12595m = true;
                    if (t02 > 0) {
                        this.f12587e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DepartamentoImagenP")) {
                    this.f12605w = jVar.m0();
                    this.f12595m = true;
                    if (t02 > 0) {
                        this.f12587e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DepartamentoImagenP_GXI")) {
                    this.f12599q = jVar.m0();
                    this.f12595m = true;
                    if (t02 > 0) {
                        this.f12587e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DepartamentoId")) {
                    this.f12589g = getnumericvalue(jVar.m0());
                    this.f12595m = true;
                    if (t02 > 0) {
                        this.f12587e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DepartamentoBusqueda")) {
                    this.f12600r = jVar.m0();
                    this.f12595m = true;
                    if (t02 > 0) {
                        this.f12587e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DepartamentoTipo")) {
                    this.f12585c = (byte) getnumericvalue(jVar.m0());
                    this.f12595m = true;
                    if (t02 > 0) {
                        this.f12587e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DepartamentoTotalArticulos")) {
                    this.f12601s = jVar.m0();
                    this.f12595m = true;
                    if (t02 > 0) {
                        this.f12587e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DEpartamentoArticulosTotal")) {
                    this.f12590h = getnumericvalue(jVar.m0());
                    this.f12595m = true;
                    if (t02 > 0) {
                        this.f12587e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "isSeleccion")) {
                    this.f12594l = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f12595m = true;
                    if (t02 > 0) {
                        this.f12587e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Num")) {
                    this.f12586d = (short) getnumericvalue(jVar.m0());
                    this.f12595m = true;
                    if (t02 > 0) {
                        this.f12587e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SelectorImage")) {
                    this.f12606x = jVar.m0();
                    this.f12595m = true;
                    if (t02 > 0) {
                        this.f12587e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SelectorImage_GXI")) {
                    this.f12602t = jVar.m0();
                    this.f12595m = true;
                    if (t02 > 0) {
                        this.f12587e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DepartamentoNombreN")) {
                    this.f12603u = jVar.m0();
                    this.f12595m = true;
                    if (t02 > 0) {
                        this.f12587e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DepartamentoVirtualId")) {
                    this.f12591i = getnumericvalue(jVar.m0());
                    this.f12595m = true;
                    if (t02 > 0) {
                        this.f12587e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DepartamentoPadreId")) {
                    this.f12592j = getnumericvalue(jVar.m0());
                    this.f12595m = true;
                    if (t02 > 0) {
                        this.f12587e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12595m) {
                    this.f12587e = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12588f = (short) (this.f12588f + 1);
                if (this.f12587e == 0 || this.f12596n) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12593k);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12588f * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("DepartamentoNombre", d0.trim(this.f12597o));
        String str = this.f12604v;
        dVar.b("DepartamentoImagen", (str == null || str.length() != 0) ? d0.trim(this.f12604v) : h2.r.b(this.f12598p));
        String str2 = this.f12605w;
        dVar.b("DepartamentoImagenP", (str2 == null || str2.length() != 0) ? d0.trim(this.f12605w) : h2.r.b(this.f12599q));
        dVar.b("DepartamentoId", d0.trim(d0.str(this.f12589g, 10, 0)));
        dVar.b("DepartamentoBusqueda", d0.trim(this.f12600r));
        dVar.b("DepartamentoTipo", d0.trim(d0.str(this.f12585c, 2, 0)));
        dVar.b("DepartamentoTotalArticulos", d0.trim(this.f12601s));
        dVar.b("DEpartamentoArticulosTotal", d0.trim(d0.str(this.f12590h, 10, 0)));
        dVar.b("isSeleccion", d0.trim(d0.booltostr(this.f12594l)));
        dVar.b("Num", d0.trim(d0.str(this.f12586d, 4, 0)));
        String str3 = this.f12606x;
        dVar.b("SelectorImage", (str3 == null || str3.length() != 0) ? d0.trim(this.f12606x) : h2.r.b(this.f12602t));
        dVar.b("DepartamentoNombreN", d0.trim(this.f12603u));
        dVar.b("DepartamentoVirtualId", d0.trim(d0.str(this.f12591i, 10, 0)));
        dVar.b("DepartamentoPadreId", d0.trim(d0.str(this.f12592j, 10, 0)));
    }

    public void setgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Departamentoarticulostotal(long j10) {
        this.f12583a = (byte) 0;
        this.f12590h = j10;
    }

    public void setgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Departamentobusqueda(String str) {
        this.f12583a = (byte) 0;
        this.f12600r = str;
    }

    public void setgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Departamentoid(long j10) {
        this.f12583a = (byte) 0;
        this.f12589g = j10;
    }

    public void setgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Departamentoimagen(String str) {
        this.f12583a = (byte) 0;
        this.f12604v = str;
    }

    public void setgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Departamentoimagen_gxi(String str) {
        this.f12583a = (byte) 0;
        this.f12598p = str;
    }

    public void setgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Departamentoimagenp(String str) {
        this.f12584b = (byte) 0;
        this.f12583a = (byte) 0;
        this.f12605w = str;
    }

    public void setgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Departamentoimagenp_gxi(String str) {
        this.f12583a = (byte) 0;
        this.f12599q = str;
    }

    public void setgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Departamentonombre(String str) {
        this.f12583a = (byte) 0;
        this.f12597o = str;
    }

    public void setgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Departamentonombren(String str) {
        this.f12583a = (byte) 0;
        this.f12603u = str;
    }

    public void setgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Departamentopadreid(long j10) {
        this.f12583a = (byte) 0;
        this.f12592j = j10;
    }

    public void setgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Departamentotipo(byte b10) {
        this.f12583a = (byte) 0;
        this.f12585c = b10;
    }

    public void setgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Departamentototalarticulos(String str) {
        this.f12583a = (byte) 0;
        this.f12601s = str;
    }

    public void setgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Departamentovirtualid(long j10) {
        this.f12583a = (byte) 0;
        this.f12591i = j10;
    }

    public void setgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Isseleccion(boolean z10) {
        this.f12583a = (byte) 0;
        this.f12594l = z10;
    }

    public void setgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Num(short s10) {
        this.f12583a = (byte) 0;
        this.f12586d = s10;
    }

    public void setgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Selectorimage(String str) {
        this.f12583a = (byte) 0;
        this.f12606x = str;
    }

    public void setgxTv_SdtSDTDepartamentoOff_SDTDepartamentoOffItem_Selectorimage_gxi(String str) {
        this.f12583a = (byte) 0;
        this.f12602t = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTDepartamentoOff.SDTDepartamentoOffItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("DepartamentoNombre", this.f12597o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DepartamentoImagen", this.f12604v);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DepartamentoImagen_GXI", this.f12598p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DepartamentoImagenP", this.f12605w);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DepartamentoImagenP_GXI", this.f12599q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DepartamentoId", d0.trim(d0.str(this.f12589g, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DepartamentoBusqueda", this.f12600r);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DepartamentoTipo", d0.trim(d0.str(this.f12585c, 2, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DepartamentoTotalArticulos", this.f12601s);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DEpartamentoArticulosTotal", d0.trim(d0.str(this.f12590h, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("isSeleccion", d0.booltostr(this.f12594l));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Num", d0.trim(d0.str(this.f12586d, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SelectorImage", this.f12606x);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SelectorImage_GXI", this.f12602t);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DepartamentoNombreN", this.f12603u);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DepartamentoVirtualId", d0.trim(d0.str(this.f12591i, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DepartamentoPadreId", d0.trim(d0.str(this.f12592j, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTDepartamentoOff_SDTDepartamentoOffItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTDepartamentoOff_SDTDepartamentoOffItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTDepartamentoOff_SDTDepartamentoOffItem(u0 u0Var) {
        super(u0Var, "SdtSDTDepartamentoOff_SDTDepartamentoOffItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("DepartamentoNombre", this.f12597o, false, false);
        AddObjectProperty("DepartamentoImagen", this.f12604v, false, false);
        AddObjectProperty("DepartamentoImagen_GXI", this.f12598p, false, false);
        if (this.f12584b != 1) {
            AddObjectProperty("DepartamentoImagenP", this.f12605w, false, false);
        }
        if (this.f12584b != 1) {
            AddObjectProperty("DepartamentoImagenP_GXI", this.f12599q, false, false);
        }
        AddObjectProperty("DepartamentoId", Long.valueOf(this.f12589g), false, false);
        AddObjectProperty("DepartamentoBusqueda", this.f12600r, false, false);
        AddObjectProperty("DepartamentoTipo", Byte.valueOf(this.f12585c), false, false);
        AddObjectProperty("DepartamentoTotalArticulos", this.f12601s, false, false);
        AddObjectProperty("DEpartamentoArticulosTotal", Long.valueOf(this.f12590h), false, false);
        AddObjectProperty("isSeleccion", Boolean.valueOf(this.f12594l), false, false);
        AddObjectProperty("Num", Short.valueOf(this.f12586d), false, false);
        AddObjectProperty("SelectorImage", this.f12606x, false, false);
        AddObjectProperty("SelectorImage_GXI", this.f12602t, false, false);
        AddObjectProperty("DepartamentoNombreN", this.f12603u, false, false);
        AddObjectProperty("DepartamentoVirtualId", Long.valueOf(this.f12591i), false, false);
        AddObjectProperty("DepartamentoPadreId", Long.valueOf(this.f12592j), false, false);
    }
}
