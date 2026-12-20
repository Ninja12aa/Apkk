package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtArticulosRegalo_ArticuloRegaloItem extends com.genexus.xml.c {

    /* renamed from: w, reason: collision with root package name */
    private static HashMap f9018w = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f9019a;

    /* renamed from: b, reason: collision with root package name */
    protected short f9020b;

    /* renamed from: c, reason: collision with root package name */
    protected short f9021c;

    /* renamed from: d, reason: collision with root package name */
    protected BigDecimal f9022d;

    /* renamed from: e, reason: collision with root package name */
    protected String f9023e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f9024f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f9025g;

    /* renamed from: h, reason: collision with root package name */
    protected String f9026h;

    /* renamed from: i, reason: collision with root package name */
    protected String f9027i;

    /* renamed from: j, reason: collision with root package name */
    protected String f9028j;

    /* renamed from: k, reason: collision with root package name */
    protected String f9029k;

    /* renamed from: l, reason: collision with root package name */
    protected String f9030l;

    /* renamed from: m, reason: collision with root package name */
    protected String f9031m;

    /* renamed from: n, reason: collision with root package name */
    protected String f9032n;

    /* renamed from: o, reason: collision with root package name */
    protected String f9033o;

    /* renamed from: p, reason: collision with root package name */
    protected String f9034p;

    /* renamed from: q, reason: collision with root package name */
    protected String f9035q;

    /* renamed from: r, reason: collision with root package name */
    protected String f9036r;

    /* renamed from: s, reason: collision with root package name */
    protected String f9037s;

    /* renamed from: t, reason: collision with root package name */
    protected String f9038t;

    /* renamed from: u, reason: collision with root package name */
    protected String f9039u;

    /* renamed from: v, reason: collision with root package name */
    protected String f9040v;

    public SdtArticulosRegalo_ArticuloRegaloItem() {
        this(new u0(SdtArticulosRegalo_ArticuloRegaloItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f9018w.get(str);
    }

    public String getgxTv_SdtArticulosRegalo_ArticuloRegaloItem_Artean() {
        return this.f9026h;
    }

    public BigDecimal getgxTv_SdtArticulosRegalo_ArticuloRegaloItem_Cantidad() {
        return this.f9022d;
    }

    public String getgxTv_SdtArticulosRegalo_ArticuloRegaloItem_Cantidadtexto_naranja() {
        return this.f9033o;
    }

    public String getgxTv_SdtArticulosRegalo_ArticuloRegaloItem_Cantidadtexto_verde() {
        return this.f9032n;
    }

    public String getgxTv_SdtArticulosRegalo_ArticuloRegaloItem_Cantidadtexto_vino() {
        return this.f9034p;
    }

    @k0
    public String getgxTv_SdtArticulosRegalo_ArticuloRegaloItem_Imagen() {
        return this.f9039u;
    }

    public String getgxTv_SdtArticulosRegalo_ArticuloRegaloItem_Imagen_gxi() {
        return this.f9029k;
    }

    public String getgxTv_SdtArticulosRegalo_ArticuloRegaloItem_Marca() {
        return this.f9028j;
    }

    @k0
    public String getgxTv_SdtArticulosRegalo_ArticuloRegaloItem_Oferta() {
        return this.f9040v;
    }

    public String getgxTv_SdtArticulosRegalo_ArticuloRegaloItem_Oferta_gxi() {
        return this.f9030l;
    }

    public String getgxTv_SdtArticulosRegalo_ArticuloRegaloItem_Preciotexto() {
        return this.f9038t;
    }

    public String getgxTv_SdtArticulosRegalo_ArticuloRegaloItem_Productodesc() {
        return this.f9027i;
    }

    public String getgxTv_SdtArticulosRegalo_ArticuloRegaloItem_Promocartulina() {
        return this.f9031m;
    }

    public String getgxTv_SdtArticulosRegalo_ArticuloRegaloItem_Promocion_naranja() {
        return this.f9035q;
    }

    public String getgxTv_SdtArticulosRegalo_ArticuloRegaloItem_Promocion_verde() {
        return this.f9036r;
    }

    public String getgxTv_SdtArticulosRegalo_ArticuloRegaloItem_Promocion_vino() {
        return this.f9037s;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f9026h = "";
        this.f9019a = (byte) 1;
        this.f9027i = "";
        this.f9028j = "";
        this.f9039u = "";
        this.f9029k = "";
        this.f9040v = "";
        this.f9030l = "";
        this.f9022d = h2.k.f28513a;
        this.f9031m = "";
        this.f9032n = "";
        this.f9033o = "";
        this.f9034p = "";
        this.f9035q = "";
        this.f9036r = "";
        this.f9037s = "";
        this.f9038t = "";
        this.f9023e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f9025g = false;
        this.f9023e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f9021c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f9023e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f9020b = (short) 0;
                this.f9024f = false;
                if (d0.strcmp2(jVar.h0(), "artean")) {
                    this.f9026h = jVar.m0();
                    this.f9024f = true;
                    if (t02 > 0) {
                        this.f9020b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ProductoDesc")) {
                    this.f9027i = jVar.m0();
                    this.f9024f = true;
                    if (t02 > 0) {
                        this.f9020b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Marca")) {
                    this.f9028j = jVar.m0();
                    this.f9024f = true;
                    if (t02 > 0) {
                        this.f9020b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen")) {
                    this.f9039u = jVar.m0();
                    this.f9024f = true;
                    if (t02 > 0) {
                        this.f9020b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen_GXI")) {
                    this.f9029k = jVar.m0();
                    this.f9024f = true;
                    if (t02 > 0) {
                        this.f9020b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Oferta")) {
                    this.f9040v = jVar.m0();
                    this.f9024f = true;
                    if (t02 > 0) {
                        this.f9020b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Oferta_GXI")) {
                    this.f9030l = jVar.m0();
                    this.f9024f = true;
                    if (t02 > 0) {
                        this.f9020b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Cantidad")) {
                    this.f9022d = h2.k.f(jVar.m0());
                    this.f9024f = true;
                    if (t02 > 0) {
                        this.f9020b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "promoCartulina")) {
                    this.f9031m = jVar.m0();
                    this.f9024f = true;
                    if (t02 > 0) {
                        this.f9020b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CantidadTexto_Verde")) {
                    this.f9032n = jVar.m0();
                    this.f9024f = true;
                    if (t02 > 0) {
                        this.f9020b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CantidadTexto_Naranja")) {
                    this.f9033o = jVar.m0();
                    this.f9024f = true;
                    if (t02 > 0) {
                        this.f9020b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CantidadTexto_Vino")) {
                    this.f9034p = jVar.m0();
                    this.f9024f = true;
                    if (t02 > 0) {
                        this.f9020b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Promocion_Naranja")) {
                    this.f9035q = jVar.m0();
                    this.f9024f = true;
                    if (t02 > 0) {
                        this.f9020b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Promocion_Verde")) {
                    this.f9036r = jVar.m0();
                    this.f9024f = true;
                    if (t02 > 0) {
                        this.f9020b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Promocion_Vino")) {
                    this.f9037s = jVar.m0();
                    this.f9024f = true;
                    if (t02 > 0) {
                        this.f9020b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PrecioTexto")) {
                    this.f9038t = jVar.m0();
                    this.f9024f = true;
                    if (t02 > 0) {
                        this.f9020b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f9024f) {
                    this.f9020b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f9021c = (short) (this.f9021c + 1);
                if (this.f9020b == 0 || this.f9025g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f9023e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f9021c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("artean", d0.trim(this.f9026h));
        dVar.b("ProductoDesc", d0.trim(this.f9027i));
        dVar.b("Marca", d0.trim(this.f9028j));
        String str = this.f9039u;
        dVar.b("Imagen", (str == null || str.length() != 0) ? d0.trim(this.f9039u) : h2.r.b(this.f9029k));
        String str2 = this.f9040v;
        dVar.b("Oferta", (str2 == null || str2.length() != 0) ? d0.trim(this.f9040v) : h2.r.b(this.f9030l));
        dVar.b("Cantidad", d0.trim(d0.str(this.f9022d, 13, 3)));
        dVar.b("promoCartulina", d0.trim(this.f9031m));
        dVar.b("CantidadTexto_Verde", d0.trim(this.f9032n));
        dVar.b("CantidadTexto_Naranja", d0.trim(this.f9033o));
        dVar.b("CantidadTexto_Vino", d0.trim(this.f9034p));
        dVar.b("Promocion_Naranja", d0.trim(this.f9035q));
        dVar.b("Promocion_Verde", d0.trim(this.f9036r));
        dVar.b("Promocion_Vino", d0.trim(this.f9037s));
        dVar.b("PrecioTexto", d0.trim(this.f9038t));
    }

    public void setgxTv_SdtArticulosRegalo_ArticuloRegaloItem_Artean(String str) {
        this.f9019a = (byte) 0;
        this.f9026h = str;
    }

    public void setgxTv_SdtArticulosRegalo_ArticuloRegaloItem_Cantidad(BigDecimal bigDecimal) {
        this.f9019a = (byte) 0;
        this.f9022d = bigDecimal;
    }

    public void setgxTv_SdtArticulosRegalo_ArticuloRegaloItem_Cantidadtexto_naranja(String str) {
        this.f9019a = (byte) 0;
        this.f9033o = str;
    }

    public void setgxTv_SdtArticulosRegalo_ArticuloRegaloItem_Cantidadtexto_verde(String str) {
        this.f9019a = (byte) 0;
        this.f9032n = str;
    }

    public void setgxTv_SdtArticulosRegalo_ArticuloRegaloItem_Cantidadtexto_vino(String str) {
        this.f9019a = (byte) 0;
        this.f9034p = str;
    }

    public void setgxTv_SdtArticulosRegalo_ArticuloRegaloItem_Imagen(String str) {
        this.f9019a = (byte) 0;
        this.f9039u = str;
    }

    public void setgxTv_SdtArticulosRegalo_ArticuloRegaloItem_Imagen_gxi(String str) {
        this.f9019a = (byte) 0;
        this.f9029k = str;
    }

    public void setgxTv_SdtArticulosRegalo_ArticuloRegaloItem_Marca(String str) {
        this.f9019a = (byte) 0;
        this.f9028j = str;
    }

    public void setgxTv_SdtArticulosRegalo_ArticuloRegaloItem_Oferta(String str) {
        this.f9019a = (byte) 0;
        this.f9040v = str;
    }

    public void setgxTv_SdtArticulosRegalo_ArticuloRegaloItem_Oferta_gxi(String str) {
        this.f9019a = (byte) 0;
        this.f9030l = str;
    }

    public void setgxTv_SdtArticulosRegalo_ArticuloRegaloItem_Preciotexto(String str) {
        this.f9019a = (byte) 0;
        this.f9038t = str;
    }

    public void setgxTv_SdtArticulosRegalo_ArticuloRegaloItem_Productodesc(String str) {
        this.f9019a = (byte) 0;
        this.f9027i = str;
    }

    public void setgxTv_SdtArticulosRegalo_ArticuloRegaloItem_Promocartulina(String str) {
        this.f9019a = (byte) 0;
        this.f9031m = str;
    }

    public void setgxTv_SdtArticulosRegalo_ArticuloRegaloItem_Promocion_naranja(String str) {
        this.f9019a = (byte) 0;
        this.f9035q = str;
    }

    public void setgxTv_SdtArticulosRegalo_ArticuloRegaloItem_Promocion_verde(String str) {
        this.f9019a = (byte) 0;
        this.f9036r = str;
    }

    public void setgxTv_SdtArticulosRegalo_ArticuloRegaloItem_Promocion_vino(String str) {
        this.f9019a = (byte) 0;
        this.f9037s = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "ArticulosRegalo.ArticuloRegaloItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("artean", this.f9026h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ProductoDesc", this.f9027i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Marca", this.f9028j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Imagen", this.f9039u);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Imagen_GXI", this.f9029k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Oferta", this.f9040v);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Oferta_GXI", this.f9030l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Cantidad", d0.trim(d0.strNoRound(this.f9022d, 13, 3)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("promoCartulina", this.f9031m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CantidadTexto_Verde", this.f9032n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CantidadTexto_Naranja", this.f9033o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CantidadTexto_Vino", this.f9034p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Promocion_Naranja", this.f9035q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Promocion_Verde", this.f9036r);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Promocion_Vino", this.f9037s);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PrecioTexto", this.f9038t);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtArticulosRegalo_ArticuloRegaloItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtArticulosRegalo_ArticuloRegaloItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtArticulosRegalo_ArticuloRegaloItem(u0 u0Var) {
        super(u0Var, "SdtArticulosRegalo_ArticuloRegaloItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("artean", this.f9026h, false, false);
        AddObjectProperty("ProductoDesc", this.f9027i, false, false);
        AddObjectProperty("Marca", this.f9028j, false, false);
        AddObjectProperty("Imagen", this.f9039u, false, false);
        AddObjectProperty("Imagen_GXI", this.f9029k, false, false);
        AddObjectProperty("Oferta", this.f9040v, false, false);
        AddObjectProperty("Oferta_GXI", this.f9030l, false, false);
        AddObjectProperty("Cantidad", this.f9022d, false, false);
        AddObjectProperty("promoCartulina", this.f9031m, false, false);
        AddObjectProperty("CantidadTexto_Verde", this.f9032n, false, false);
        AddObjectProperty("CantidadTexto_Naranja", this.f9033o, false, false);
        AddObjectProperty("CantidadTexto_Vino", this.f9034p, false, false);
        AddObjectProperty("Promocion_Naranja", this.f9035q, false, false);
        AddObjectProperty("Promocion_Verde", this.f9036r, false, false);
        AddObjectProperty("Promocion_Vino", this.f9037s, false, false);
        AddObjectProperty("PrecioTexto", this.f9038t, false, false);
    }
}
