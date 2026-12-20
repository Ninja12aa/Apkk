package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTSucursalesCP_Item extends com.genexus.xml.c {

    /* renamed from: u, reason: collision with root package name */
    private static HashMap f14049u = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f14050a;

    /* renamed from: b, reason: collision with root package name */
    protected short f14051b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14052c;

    /* renamed from: d, reason: collision with root package name */
    protected int f14053d;

    /* renamed from: e, reason: collision with root package name */
    protected long f14054e;

    /* renamed from: f, reason: collision with root package name */
    protected String f14055f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f14056g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f14057h;

    /* renamed from: i, reason: collision with root package name */
    protected String f14058i;

    /* renamed from: j, reason: collision with root package name */
    protected String f14059j;

    /* renamed from: k, reason: collision with root package name */
    protected String f14060k;

    /* renamed from: l, reason: collision with root package name */
    protected String f14061l;

    /* renamed from: m, reason: collision with root package name */
    protected String f14062m;

    /* renamed from: n, reason: collision with root package name */
    protected String f14063n;

    /* renamed from: o, reason: collision with root package name */
    protected String f14064o;

    /* renamed from: p, reason: collision with root package name */
    protected String f14065p;

    /* renamed from: q, reason: collision with root package name */
    protected String f14066q;

    /* renamed from: r, reason: collision with root package name */
    protected String f14067r;

    /* renamed from: s, reason: collision with root package name */
    protected String f14068s;

    /* renamed from: t, reason: collision with root package name */
    protected String f14069t;

    public SdtSDTSucursalesCP_Item() {
        this(new u0(SdtSDTSucursalesCP_Item.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f14049u.get(str);
    }

    public String getgxTv_SdtSDTSucursalesCP_Item_Direccion() {
        return this.f14062m;
    }

    public String getgxTv_SdtSDTSucursalesCP_Item_Distancia() {
        return this.f14063n;
    }

    public String getgxTv_SdtSDTSucursalesCP_Item_Distanciacm() {
        return this.f14066q;
    }

    public String getgxTv_SdtSDTSucursalesCP_Item_Distanciaf() {
        return this.f14065p;
    }

    public String getgxTv_SdtSDTSucursalesCP_Item_Distancialc() {
        return this.f14064o;
    }

    public String getgxTv_SdtSDTSucursalesCP_Item_Imagenurl() {
        return this.f14068s;
    }

    @k0
    public String getgxTv_SdtSDTSucursalesCP_Item_Imggps() {
        return this.f14069t;
    }

    public String getgxTv_SdtSDTSucursalesCP_Item_Imggps_gxi() {
        return this.f14067r;
    }

    public String getgxTv_SdtSDTSucursalesCP_Item_Sucursal() {
        return this.f14058i;
    }

    public int getgxTv_SdtSDTSucursalesCP_Item_Sucursalid() {
        return this.f14053d;
    }

    public long getgxTv_SdtSDTSucursalesCP_Item_Sucursalidvirtual() {
        return this.f14054e;
    }

    public String getgxTv_SdtSDTSucursalesCP_Item_Sucursalnombrecm() {
        return this.f14061l;
    }

    public String getgxTv_SdtSDTSucursalesCP_Item_Sucursalnombref() {
        return this.f14060k;
    }

    public String getgxTv_SdtSDTSucursalesCP_Item_Sucursalnombrelc() {
        return this.f14059j;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f14057h = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14050a = (byte) 1;
        this.f14058i = "";
        this.f14059j = "";
        this.f14060k = "";
        this.f14061l = "";
        this.f14062m = "";
        this.f14063n = "";
        this.f14064o = "";
        this.f14065p = "";
        this.f14066q = "";
        this.f14069t = "";
        this.f14067r = "";
        this.f14068s = "";
        this.f14055f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14057h = false;
        this.f14055f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14052c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14055f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14051b = (short) 0;
                this.f14056g = false;
                if (d0.strcmp2(jVar.h0(), "SucursalId")) {
                    this.f14053d = (int) getnumericvalue(jVar.m0());
                    this.f14056g = true;
                    if (t02 > 0) {
                        this.f14051b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SucursalIdVirtual")) {
                    this.f14054e = getnumericvalue(jVar.m0());
                    this.f14056g = true;
                    if (t02 > 0) {
                        this.f14051b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursal")) {
                    this.f14058i = jVar.m0();
                    this.f14056g = true;
                    if (t02 > 0) {
                        this.f14051b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SucursalNombreLC")) {
                    this.f14059j = jVar.m0();
                    this.f14056g = true;
                    if (t02 > 0) {
                        this.f14051b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SucursalNombreF")) {
                    this.f14060k = jVar.m0();
                    this.f14056g = true;
                    if (t02 > 0) {
                        this.f14051b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SucursalNombreCM")) {
                    this.f14061l = jVar.m0();
                    this.f14056g = true;
                    if (t02 > 0) {
                        this.f14051b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Direccion")) {
                    this.f14062m = jVar.m0();
                    this.f14056g = true;
                    if (t02 > 0) {
                        this.f14051b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Distancia")) {
                    this.f14063n = jVar.m0();
                    this.f14056g = true;
                    if (t02 > 0) {
                        this.f14051b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DistanciaLC")) {
                    this.f14064o = jVar.m0();
                    this.f14056g = true;
                    if (t02 > 0) {
                        this.f14051b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DistanciaF")) {
                    this.f14065p = jVar.m0();
                    this.f14056g = true;
                    if (t02 > 0) {
                        this.f14051b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DistanciaCM")) {
                    this.f14066q = jVar.m0();
                    this.f14056g = true;
                    if (t02 > 0) {
                        this.f14051b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ImgGPS")) {
                    this.f14069t = jVar.m0();
                    this.f14056g = true;
                    if (t02 > 0) {
                        this.f14051b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ImgGPS_GXI")) {
                    this.f14067r = jVar.m0();
                    this.f14056g = true;
                    if (t02 > 0) {
                        this.f14051b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ImagenUrl")) {
                    this.f14068s = jVar.m0();
                    this.f14056g = true;
                    if (t02 > 0) {
                        this.f14051b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14056g) {
                    this.f14051b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14052c = (short) (this.f14052c + 1);
                if (this.f14051b == 0 || this.f14057h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14055f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14052c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("SucursalId", d0.trim(d0.str(this.f14053d, 8, 0)));
        dVar.b("SucursalIdVirtual", d0.trim(d0.str(this.f14054e, 10, 0)));
        dVar.b("Sucursal", d0.trim(this.f14058i));
        dVar.b("SucursalNombreLC", d0.trim(this.f14059j));
        dVar.b("SucursalNombreF", d0.trim(this.f14060k));
        dVar.b("SucursalNombreCM", d0.trim(this.f14061l));
        dVar.b("Direccion", d0.trim(this.f14062m));
        dVar.b("Distancia", d0.trim(this.f14063n));
        dVar.b("DistanciaLC", d0.trim(this.f14064o));
        dVar.b("DistanciaF", d0.trim(this.f14065p));
        dVar.b("DistanciaCM", d0.trim(this.f14066q));
        String str = this.f14069t;
        dVar.b("ImgGPS", (str == null || str.length() != 0) ? d0.trim(this.f14069t) : h2.r.b(this.f14067r));
        dVar.b("ImagenUrl", d0.trim(this.f14068s));
    }

    public void setgxTv_SdtSDTSucursalesCP_Item_Direccion(String str) {
        this.f14050a = (byte) 0;
        this.f14062m = str;
    }

    public void setgxTv_SdtSDTSucursalesCP_Item_Distancia(String str) {
        this.f14050a = (byte) 0;
        this.f14063n = str;
    }

    public void setgxTv_SdtSDTSucursalesCP_Item_Distanciacm(String str) {
        this.f14050a = (byte) 0;
        this.f14066q = str;
    }

    public void setgxTv_SdtSDTSucursalesCP_Item_Distanciaf(String str) {
        this.f14050a = (byte) 0;
        this.f14065p = str;
    }

    public void setgxTv_SdtSDTSucursalesCP_Item_Distancialc(String str) {
        this.f14050a = (byte) 0;
        this.f14064o = str;
    }

    public void setgxTv_SdtSDTSucursalesCP_Item_Imagenurl(String str) {
        this.f14050a = (byte) 0;
        this.f14068s = str;
    }

    public void setgxTv_SdtSDTSucursalesCP_Item_Imggps(String str) {
        this.f14050a = (byte) 0;
        this.f14069t = str;
    }

    public void setgxTv_SdtSDTSucursalesCP_Item_Imggps_gxi(String str) {
        this.f14050a = (byte) 0;
        this.f14067r = str;
    }

    public void setgxTv_SdtSDTSucursalesCP_Item_Sucursal(String str) {
        this.f14050a = (byte) 0;
        this.f14058i = str;
    }

    public void setgxTv_SdtSDTSucursalesCP_Item_Sucursalid(int i10) {
        this.f14050a = (byte) 0;
        this.f14053d = i10;
    }

    public void setgxTv_SdtSDTSucursalesCP_Item_Sucursalidvirtual(long j10) {
        this.f14050a = (byte) 0;
        this.f14054e = j10;
    }

    public void setgxTv_SdtSDTSucursalesCP_Item_Sucursalnombrecm(String str) {
        this.f14050a = (byte) 0;
        this.f14061l = str;
    }

    public void setgxTv_SdtSDTSucursalesCP_Item_Sucursalnombref(String str) {
        this.f14050a = (byte) 0;
        this.f14060k = str;
    }

    public void setgxTv_SdtSDTSucursalesCP_Item_Sucursalnombrelc(String str) {
        this.f14050a = (byte) 0;
        this.f14059j = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTSucursalesCP.Item";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("SucursalId", d0.trim(d0.str(this.f14053d, 8, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SucursalIdVirtual", d0.trim(d0.str(this.f14054e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Sucursal", this.f14058i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SucursalNombreLC", this.f14059j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SucursalNombreF", this.f14060k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SucursalNombreCM", this.f14061l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Direccion", this.f14062m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Distancia", this.f14063n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DistanciaLC", this.f14064o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DistanciaF", this.f14065p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DistanciaCM", this.f14066q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ImgGPS", this.f14069t);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ImgGPS_GXI", this.f14067r);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ImagenUrl", this.f14068s);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTSucursalesCP_Item(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTSucursalesCP_Item");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTSucursalesCP_Item(u0 u0Var) {
        super(u0Var, "SdtSDTSucursalesCP_Item");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("SucursalId", Integer.valueOf(this.f14053d), false, false);
        AddObjectProperty("SucursalIdVirtual", Long.valueOf(this.f14054e), false, false);
        AddObjectProperty("Sucursal", this.f14058i, false, false);
        AddObjectProperty("SucursalNombreLC", this.f14059j, false, false);
        AddObjectProperty("SucursalNombreF", this.f14060k, false, false);
        AddObjectProperty("SucursalNombreCM", this.f14061l, false, false);
        AddObjectProperty("Direccion", this.f14062m, false, false);
        AddObjectProperty("Distancia", this.f14063n, false, false);
        AddObjectProperty("DistanciaLC", this.f14064o, false, false);
        AddObjectProperty("DistanciaF", this.f14065p, false, false);
        AddObjectProperty("DistanciaCM", this.f14066q, false, false);
        AddObjectProperty("ImgGPS", this.f14069t, false, false);
        AddObjectProperty("ImgGPS_GXI", this.f14067r, false, false);
        AddObjectProperty("ImagenUrl", this.f14068s, false, false);
    }
}
