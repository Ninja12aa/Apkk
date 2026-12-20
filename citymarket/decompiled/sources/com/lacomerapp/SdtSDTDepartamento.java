package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTDepartamento extends com.genexus.xml.c {

    /* renamed from: y, reason: collision with root package name */
    private static HashMap f12557y = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12558a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f12559b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12560c;

    /* renamed from: d, reason: collision with root package name */
    protected short f12561d;

    /* renamed from: e, reason: collision with root package name */
    protected short f12562e;

    /* renamed from: f, reason: collision with root package name */
    protected long f12563f;

    /* renamed from: g, reason: collision with root package name */
    protected long f12564g;

    /* renamed from: h, reason: collision with root package name */
    protected long f12565h;

    /* renamed from: i, reason: collision with root package name */
    protected long f12566i;

    /* renamed from: j, reason: collision with root package name */
    protected String f12567j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f12568k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f12569l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f12570m;

    /* renamed from: n, reason: collision with root package name */
    protected String f12571n;

    /* renamed from: o, reason: collision with root package name */
    protected String f12572o;

    /* renamed from: p, reason: collision with root package name */
    protected String f12573p;

    /* renamed from: q, reason: collision with root package name */
    protected String f12574q;

    /* renamed from: r, reason: collision with root package name */
    protected String f12575r;

    /* renamed from: s, reason: collision with root package name */
    protected String f12576s;

    /* renamed from: t, reason: collision with root package name */
    protected String f12577t;

    /* renamed from: u, reason: collision with root package name */
    protected String f12578u;

    /* renamed from: v, reason: collision with root package name */
    protected String f12579v;

    /* renamed from: w, reason: collision with root package name */
    protected String f12580w;

    /* renamed from: x, reason: collision with root package name */
    protected String f12581x;

    public SdtSDTDepartamento() {
        this(new u0(SdtSDTDepartamento.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtSDTDepartamento_Departamentonombre(dVar.k("DepartamentoNombre"));
        setgxTv_SdtSDTDepartamento_Departamentoimagen(dVar.k("DepartamentoImagen"));
        setgxTv_SdtSDTDepartamento_Departamentoimagenp(dVar.k("DepartamentoImagenP"));
        setgxTv_SdtSDTDepartamento_Departamentoid(d0.lval(dVar.k("DepartamentoId")));
        setgxTv_SdtSDTDepartamento_Departamentobusqueda(dVar.k("DepartamentoBusqueda"));
        setgxTv_SdtSDTDepartamento_Departamentotipo((byte) d0.lval(dVar.k("DepartamentoTipo")));
        setgxTv_SdtSDTDepartamento_Departamentototalarticulos(dVar.k("DepartamentoTotalArticulos"));
        setgxTv_SdtSDTDepartamento_Departamentoarticulostotal(d0.lval(dVar.k("DepartamentoArticulosTotal")));
        setgxTv_SdtSDTDepartamento_Isseleccion(d0.boolval(dVar.k("isSeleccion")));
        setgxTv_SdtSDTDepartamento_Num((short) d0.lval(dVar.k("Num")));
        setgxTv_SdtSDTDepartamento_Selectorimage(dVar.k("SelectorImage"));
        setgxTv_SdtSDTDepartamento_Departamentonombren(dVar.k("DepartamentoNombreN"));
        setgxTv_SdtSDTDepartamento_Departamentovirtualid(d0.lval(dVar.k("DepartamentoVirtualId")));
        setgxTv_SdtSDTDepartamento_Departamentopadreid(d0.lval(dVar.k("DepartamentoPadreId")));
        setgxTv_SdtSDTDepartamento_Patrocinadoclave(dVar.k("PatrocinadoClave"));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12557y.get(str);
    }

    public long getgxTv_SdtSDTDepartamento_Departamentoarticulostotal() {
        return this.f12564g;
    }

    public String getgxTv_SdtSDTDepartamento_Departamentobusqueda() {
        return this.f12574q;
    }

    public long getgxTv_SdtSDTDepartamento_Departamentoid() {
        return this.f12563f;
    }

    @k0
    public String getgxTv_SdtSDTDepartamento_Departamentoimagen() {
        return this.f12579v;
    }

    public String getgxTv_SdtSDTDepartamento_Departamentoimagen_gxi() {
        return this.f12572o;
    }

    @k0
    public String getgxTv_SdtSDTDepartamento_Departamentoimagenp() {
        return this.f12580w;
    }

    public String getgxTv_SdtSDTDepartamento_Departamentoimagenp_gxi() {
        return this.f12573p;
    }

    public String getgxTv_SdtSDTDepartamento_Departamentonombre() {
        return this.f12571n;
    }

    public String getgxTv_SdtSDTDepartamento_Departamentonombren() {
        return this.f12577t;
    }

    public long getgxTv_SdtSDTDepartamento_Departamentopadreid() {
        return this.f12566i;
    }

    public byte getgxTv_SdtSDTDepartamento_Departamentotipo() {
        return this.f12559b;
    }

    public String getgxTv_SdtSDTDepartamento_Departamentototalarticulos() {
        return this.f12575r;
    }

    public long getgxTv_SdtSDTDepartamento_Departamentovirtualid() {
        return this.f12565h;
    }

    public boolean getgxTv_SdtSDTDepartamento_Isseleccion() {
        return this.f12568k;
    }

    public short getgxTv_SdtSDTDepartamento_Num() {
        return this.f12560c;
    }

    public String getgxTv_SdtSDTDepartamento_Patrocinadoclave() {
        return this.f12578u;
    }

    @k0
    public String getgxTv_SdtSDTDepartamento_Selectorimage() {
        return this.f12581x;
    }

    public String getgxTv_SdtSDTDepartamento_Selectorimage_gxi() {
        return this.f12576s;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f12570m = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12571n = "";
        this.f12558a = (byte) 1;
        this.f12579v = "";
        this.f12572o = "";
        this.f12580w = "";
        this.f12573p = "";
        this.f12574q = "";
        this.f12575r = "";
        this.f12581x = "";
        this.f12576s = "";
        this.f12577t = "";
        this.f12578u = "";
        this.f12567j = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12570m = false;
        this.f12567j = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12562e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12567j) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12561d = (short) 0;
                this.f12569l = false;
                if (d0.strcmp2(jVar.h0(), "DepartamentoNombre")) {
                    this.f12571n = jVar.m0();
                    this.f12569l = true;
                    if (t02 > 0) {
                        this.f12561d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DepartamentoImagen")) {
                    this.f12579v = jVar.m0();
                    this.f12569l = true;
                    if (t02 > 0) {
                        this.f12561d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DepartamentoImagen_GXI")) {
                    this.f12572o = jVar.m0();
                    this.f12569l = true;
                    if (t02 > 0) {
                        this.f12561d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DepartamentoImagenP")) {
                    this.f12580w = jVar.m0();
                    this.f12569l = true;
                    if (t02 > 0) {
                        this.f12561d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DepartamentoImagenP_GXI")) {
                    this.f12573p = jVar.m0();
                    this.f12569l = true;
                    if (t02 > 0) {
                        this.f12561d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DepartamentoId")) {
                    this.f12563f = getnumericvalue(jVar.m0());
                    this.f12569l = true;
                    if (t02 > 0) {
                        this.f12561d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DepartamentoBusqueda")) {
                    this.f12574q = jVar.m0();
                    this.f12569l = true;
                    if (t02 > 0) {
                        this.f12561d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DepartamentoTipo")) {
                    this.f12559b = (byte) getnumericvalue(jVar.m0());
                    this.f12569l = true;
                    if (t02 > 0) {
                        this.f12561d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DepartamentoTotalArticulos")) {
                    this.f12575r = jVar.m0();
                    this.f12569l = true;
                    if (t02 > 0) {
                        this.f12561d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DepartamentoArticulosTotal")) {
                    this.f12564g = getnumericvalue(jVar.m0());
                    this.f12569l = true;
                    if (t02 > 0) {
                        this.f12561d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "isSeleccion")) {
                    this.f12568k = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f12569l = true;
                    if (t02 > 0) {
                        this.f12561d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Num")) {
                    this.f12560c = (short) getnumericvalue(jVar.m0());
                    this.f12569l = true;
                    if (t02 > 0) {
                        this.f12561d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SelectorImage")) {
                    this.f12581x = jVar.m0();
                    this.f12569l = true;
                    if (t02 > 0) {
                        this.f12561d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SelectorImage_GXI")) {
                    this.f12576s = jVar.m0();
                    this.f12569l = true;
                    if (t02 > 0) {
                        this.f12561d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DepartamentoNombreN")) {
                    this.f12577t = jVar.m0();
                    this.f12569l = true;
                    if (t02 > 0) {
                        this.f12561d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DepartamentoVirtualId")) {
                    this.f12565h = getnumericvalue(jVar.m0());
                    this.f12569l = true;
                    if (t02 > 0) {
                        this.f12561d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DepartamentoPadreId")) {
                    this.f12566i = getnumericvalue(jVar.m0());
                    this.f12569l = true;
                    if (t02 > 0) {
                        this.f12561d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PatrocinadoClave")) {
                    this.f12578u = jVar.m0();
                    this.f12569l = true;
                    if (t02 > 0) {
                        this.f12561d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12569l) {
                    this.f12561d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12562e = (short) (this.f12562e + 1);
                if (this.f12561d == 0 || this.f12570m) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12567j);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12562e * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("DepartamentoNombre", d0.trim(this.f12571n));
        String str = this.f12579v;
        dVar.b("DepartamentoImagen", (str == null || str.length() != 0) ? d0.trim(this.f12579v) : h2.r.b(this.f12572o));
        String str2 = this.f12580w;
        dVar.b("DepartamentoImagenP", (str2 == null || str2.length() != 0) ? d0.trim(this.f12580w) : h2.r.b(this.f12573p));
        dVar.b("DepartamentoId", d0.trim(d0.str(this.f12563f, 10, 0)));
        dVar.b("DepartamentoBusqueda", d0.trim(this.f12574q));
        dVar.b("DepartamentoTipo", d0.trim(d0.str(this.f12559b, 2, 0)));
        dVar.b("DepartamentoTotalArticulos", d0.trim(this.f12575r));
        dVar.b("DepartamentoArticulosTotal", d0.trim(d0.str(this.f12564g, 10, 0)));
        dVar.b("isSeleccion", d0.trim(d0.booltostr(this.f12568k)));
        dVar.b("Num", d0.trim(d0.str(this.f12560c, 4, 0)));
        String str3 = this.f12581x;
        dVar.b("SelectorImage", (str3 == null || str3.length() != 0) ? d0.trim(this.f12581x) : h2.r.b(this.f12576s));
        dVar.b("DepartamentoNombreN", d0.trim(this.f12577t));
        dVar.b("DepartamentoVirtualId", d0.trim(d0.str(this.f12565h, 10, 0)));
        dVar.b("DepartamentoPadreId", d0.trim(d0.str(this.f12566i, 10, 0)));
        dVar.b("PatrocinadoClave", d0.trim(this.f12578u));
    }

    public void setgxTv_SdtSDTDepartamento_Departamentoarticulostotal(long j10) {
        this.f12558a = (byte) 0;
        this.f12564g = j10;
    }

    public void setgxTv_SdtSDTDepartamento_Departamentobusqueda(String str) {
        this.f12558a = (byte) 0;
        this.f12574q = str;
    }

    public void setgxTv_SdtSDTDepartamento_Departamentoid(long j10) {
        this.f12558a = (byte) 0;
        this.f12563f = j10;
    }

    public void setgxTv_SdtSDTDepartamento_Departamentoimagen(String str) {
        this.f12558a = (byte) 0;
        this.f12579v = str;
    }

    public void setgxTv_SdtSDTDepartamento_Departamentoimagen_gxi(String str) {
        this.f12558a = (byte) 0;
        this.f12572o = str;
    }

    public void setgxTv_SdtSDTDepartamento_Departamentoimagenp(String str) {
        this.f12558a = (byte) 0;
        this.f12580w = str;
    }

    public void setgxTv_SdtSDTDepartamento_Departamentoimagenp_gxi(String str) {
        this.f12558a = (byte) 0;
        this.f12573p = str;
    }

    public void setgxTv_SdtSDTDepartamento_Departamentonombre(String str) {
        this.f12558a = (byte) 0;
        this.f12571n = str;
    }

    public void setgxTv_SdtSDTDepartamento_Departamentonombren(String str) {
        this.f12558a = (byte) 0;
        this.f12577t = str;
    }

    public void setgxTv_SdtSDTDepartamento_Departamentopadreid(long j10) {
        this.f12558a = (byte) 0;
        this.f12566i = j10;
    }

    public void setgxTv_SdtSDTDepartamento_Departamentotipo(byte b10) {
        this.f12558a = (byte) 0;
        this.f12559b = b10;
    }

    public void setgxTv_SdtSDTDepartamento_Departamentototalarticulos(String str) {
        this.f12558a = (byte) 0;
        this.f12575r = str;
    }

    public void setgxTv_SdtSDTDepartamento_Departamentovirtualid(long j10) {
        this.f12558a = (byte) 0;
        this.f12565h = j10;
    }

    public void setgxTv_SdtSDTDepartamento_Isseleccion(boolean z10) {
        this.f12558a = (byte) 0;
        this.f12568k = z10;
    }

    public void setgxTv_SdtSDTDepartamento_Num(short s10) {
        this.f12558a = (byte) 0;
        this.f12560c = s10;
    }

    public void setgxTv_SdtSDTDepartamento_Patrocinadoclave(String str) {
        this.f12558a = (byte) 0;
        this.f12578u = str;
    }

    public void setgxTv_SdtSDTDepartamento_Selectorimage(String str) {
        this.f12558a = (byte) 0;
        this.f12581x = str;
    }

    public void setgxTv_SdtSDTDepartamento_Selectorimage_gxi(String str) {
        this.f12558a = (byte) 0;
        this.f12576s = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTDepartamento";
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
        kVar.s("DepartamentoNombre", this.f12571n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DepartamentoImagen", this.f12579v);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DepartamentoImagen_GXI", this.f12572o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DepartamentoImagenP", this.f12580w);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DepartamentoImagenP_GXI", this.f12573p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DepartamentoId", d0.trim(d0.str(this.f12563f, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DepartamentoBusqueda", this.f12574q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DepartamentoTipo", d0.trim(d0.str(this.f12559b, 2, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DepartamentoTotalArticulos", this.f12575r);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DepartamentoArticulosTotal", d0.trim(d0.str(this.f12564g, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("isSeleccion", d0.booltostr(this.f12568k));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Num", d0.trim(d0.str(this.f12560c, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SelectorImage", this.f12581x);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SelectorImage_GXI", this.f12576s);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DepartamentoNombreN", this.f12577t);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DepartamentoVirtualId", d0.trim(d0.str(this.f12565h, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DepartamentoPadreId", d0.trim(d0.str(this.f12566i, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PatrocinadoClave", this.f12578u);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTDepartamento(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTDepartamento");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTDepartamento(u0 u0Var) {
        super(u0Var, "SdtSDTDepartamento");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("DepartamentoNombre", this.f12571n, false, false);
        AddObjectProperty("DepartamentoImagen", this.f12579v, false, false);
        AddObjectProperty("DepartamentoImagen_GXI", this.f12572o, false, false);
        AddObjectProperty("DepartamentoImagenP", this.f12580w, false, false);
        AddObjectProperty("DepartamentoImagenP_GXI", this.f12573p, false, false);
        AddObjectProperty("DepartamentoId", Long.valueOf(this.f12563f), false, false);
        AddObjectProperty("DepartamentoBusqueda", this.f12574q, false, false);
        AddObjectProperty("DepartamentoTipo", Byte.valueOf(this.f12559b), false, false);
        AddObjectProperty("DepartamentoTotalArticulos", this.f12575r, false, false);
        AddObjectProperty("DepartamentoArticulosTotal", Long.valueOf(this.f12564g), false, false);
        AddObjectProperty("isSeleccion", Boolean.valueOf(this.f12568k), false, false);
        AddObjectProperty("Num", Short.valueOf(this.f12560c), false, false);
        AddObjectProperty("SelectorImage", this.f12581x, false, false);
        AddObjectProperty("SelectorImage_GXI", this.f12576s, false, false);
        AddObjectProperty("DepartamentoNombreN", this.f12577t, false, false);
        AddObjectProperty("DepartamentoVirtualId", Long.valueOf(this.f12565h), false, false);
        AddObjectProperty("DepartamentoPadreId", Long.valueOf(this.f12566i), false, false);
        AddObjectProperty("PatrocinadoClave", this.f12578u, false, false);
    }
}
