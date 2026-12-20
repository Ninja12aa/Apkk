package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtPromocionEnvioGratis_Promocion extends com.genexus.xml.c {

    /* renamed from: t, reason: collision with root package name */
    private static HashMap f16297t = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16298a;

    /* renamed from: b, reason: collision with root package name */
    protected short f16299b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16300c;

    /* renamed from: d, reason: collision with root package name */
    protected short f16301d;

    /* renamed from: e, reason: collision with root package name */
    protected String f16302e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f16303f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f16304g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f16305h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f16306i;

    /* renamed from: j, reason: collision with root package name */
    protected String f16307j;

    /* renamed from: k, reason: collision with root package name */
    protected String f16308k;

    /* renamed from: l, reason: collision with root package name */
    protected String f16309l;

    /* renamed from: m, reason: collision with root package name */
    protected String f16310m;

    /* renamed from: n, reason: collision with root package name */
    protected String f16311n;

    /* renamed from: o, reason: collision with root package name */
    protected String f16312o;

    /* renamed from: p, reason: collision with root package name */
    protected String f16313p;

    /* renamed from: q, reason: collision with root package name */
    protected String f16314q;

    /* renamed from: r, reason: collision with root package name */
    protected String f16315r;

    /* renamed from: s, reason: collision with root package name */
    protected String f16316s;

    public SdtsdtPromocionEnvioGratis_Promocion() {
        this(new u0(SdtsdtPromocionEnvioGratis_Promocion.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtsdtPromocionEnvioGratis_Promocion_Identificador((short) d0.lval(dVar.k("Identificador")));
        setgxTv_SdtsdtPromocionEnvioGratis_Promocion_Titulo(dVar.k("Titulo"));
        setgxTv_SdtsdtPromocionEnvioGratis_Promocion_Descripcion(dVar.k("Descripcion"));
        setgxTv_SdtsdtPromocionEnvioGratis_Promocion_Descripcioncorta(dVar.k("DescripcionCorta"));
        setgxTv_SdtsdtPromocionEnvioGratis_Promocion_Imagen(dVar.k("Imagen"));
        setgxTv_SdtsdtPromocionEnvioGratis_Promocion_Existenarticulos(d0.boolval(dVar.k("ExistenArticulos")));
        setgxTv_SdtsdtPromocionEnvioGratis_Promocion_Icoexpande(dVar.k("IcoExpande"));
        setgxTv_SdtsdtPromocionEnvioGratis_Promocion_Icocontrae(dVar.k("IcoContrae"));
        setgxTv_SdtsdtPromocionEnvioGratis_Promocion_Concupon(d0.boolval(dVar.k("ConCupon")));
        setgxTv_SdtsdtPromocionEnvioGratis_Promocion_Mensajecupon(dVar.k("MensajeCupon"));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16297t.get(str);
    }

    public boolean getgxTv_SdtsdtPromocionEnvioGratis_Promocion_Concupon() {
        return this.f16304g;
    }

    public String getgxTv_SdtsdtPromocionEnvioGratis_Promocion_Descripcion() {
        return this.f16308k;
    }

    public String getgxTv_SdtsdtPromocionEnvioGratis_Promocion_Descripcioncorta() {
        return this.f16309l;
    }

    public boolean getgxTv_SdtsdtPromocionEnvioGratis_Promocion_Existenarticulos() {
        return this.f16303f;
    }

    @k0
    public String getgxTv_SdtsdtPromocionEnvioGratis_Promocion_Icocontrae() {
        return this.f16316s;
    }

    public String getgxTv_SdtsdtPromocionEnvioGratis_Promocion_Icocontrae_gxi() {
        return this.f16312o;
    }

    @k0
    public String getgxTv_SdtsdtPromocionEnvioGratis_Promocion_Icoexpande() {
        return this.f16315r;
    }

    public String getgxTv_SdtsdtPromocionEnvioGratis_Promocion_Icoexpande_gxi() {
        return this.f16311n;
    }

    public short getgxTv_SdtsdtPromocionEnvioGratis_Promocion_Identificador() {
        return this.f16299b;
    }

    @k0
    public String getgxTv_SdtsdtPromocionEnvioGratis_Promocion_Imagen() {
        return this.f16314q;
    }

    public String getgxTv_SdtsdtPromocionEnvioGratis_Promocion_Imagen_gxi() {
        return this.f16310m;
    }

    public String getgxTv_SdtsdtPromocionEnvioGratis_Promocion_Mensajecupon() {
        return this.f16313p;
    }

    public String getgxTv_SdtsdtPromocionEnvioGratis_Promocion_Titulo() {
        return this.f16307j;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f16306i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16298a = (byte) 1;
        this.f16307j = "";
        this.f16308k = "";
        this.f16309l = "";
        this.f16314q = "";
        this.f16310m = "";
        this.f16315r = "";
        this.f16311n = "";
        this.f16316s = "";
        this.f16312o = "";
        this.f16313p = "";
        this.f16302e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16306i = false;
        this.f16302e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16301d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16302e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16300c = (short) 0;
                this.f16305h = false;
                if (d0.strcmp2(jVar.h0(), "Identificador")) {
                    this.f16299b = (short) getnumericvalue(jVar.m0());
                    this.f16305h = true;
                    if (t02 > 0) {
                        this.f16300c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.f16307j = jVar.m0();
                    this.f16305h = true;
                    if (t02 > 0) {
                        this.f16300c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Descripcion")) {
                    this.f16308k = jVar.m0();
                    this.f16305h = true;
                    if (t02 > 0) {
                        this.f16300c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DescripcionCorta")) {
                    this.f16309l = jVar.m0();
                    this.f16305h = true;
                    if (t02 > 0) {
                        this.f16300c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen")) {
                    this.f16314q = jVar.m0();
                    this.f16305h = true;
                    if (t02 > 0) {
                        this.f16300c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen_GXI")) {
                    this.f16310m = jVar.m0();
                    this.f16305h = true;
                    if (t02 > 0) {
                        this.f16300c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ExistenArticulos")) {
                    this.f16303f = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f16305h = true;
                    if (t02 > 0) {
                        this.f16300c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IcoExpande")) {
                    this.f16315r = jVar.m0();
                    this.f16305h = true;
                    if (t02 > 0) {
                        this.f16300c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IcoExpande_GXI")) {
                    this.f16311n = jVar.m0();
                    this.f16305h = true;
                    if (t02 > 0) {
                        this.f16300c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IcoContrae")) {
                    this.f16316s = jVar.m0();
                    this.f16305h = true;
                    if (t02 > 0) {
                        this.f16300c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IcoContrae_GXI")) {
                    this.f16312o = jVar.m0();
                    this.f16305h = true;
                    if (t02 > 0) {
                        this.f16300c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ConCupon")) {
                    this.f16304g = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f16305h = true;
                    if (t02 > 0) {
                        this.f16300c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "MensajeCupon")) {
                    this.f16313p = jVar.m0();
                    this.f16305h = true;
                    if (t02 > 0) {
                        this.f16300c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16305h) {
                    this.f16300c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16301d = (short) (this.f16301d + 1);
                if (this.f16300c == 0 || this.f16306i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16302e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16301d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Identificador", d0.trim(d0.str(this.f16299b, 4, 0)));
        dVar.b("Titulo", d0.trim(this.f16307j));
        dVar.b("Descripcion", d0.trim(this.f16308k));
        dVar.b("DescripcionCorta", d0.trim(this.f16309l));
        String str = this.f16314q;
        dVar.b("Imagen", (str == null || str.length() != 0) ? d0.trim(this.f16314q) : h2.r.b(this.f16310m));
        dVar.b("ExistenArticulos", d0.trim(d0.booltostr(this.f16303f)));
        String str2 = this.f16315r;
        dVar.b("IcoExpande", (str2 == null || str2.length() != 0) ? d0.trim(this.f16315r) : h2.r.b(this.f16311n));
        String str3 = this.f16316s;
        dVar.b("IcoContrae", (str3 == null || str3.length() != 0) ? d0.trim(this.f16316s) : h2.r.b(this.f16312o));
        dVar.b("ConCupon", d0.trim(d0.booltostr(this.f16304g)));
        dVar.b("MensajeCupon", d0.trim(this.f16313p));
    }

    public void setgxTv_SdtsdtPromocionEnvioGratis_Promocion_Concupon(boolean z10) {
        this.f16298a = (byte) 0;
        this.f16304g = z10;
    }

    public void setgxTv_SdtsdtPromocionEnvioGratis_Promocion_Descripcion(String str) {
        this.f16298a = (byte) 0;
        this.f16308k = str;
    }

    public void setgxTv_SdtsdtPromocionEnvioGratis_Promocion_Descripcioncorta(String str) {
        this.f16298a = (byte) 0;
        this.f16309l = str;
    }

    public void setgxTv_SdtsdtPromocionEnvioGratis_Promocion_Existenarticulos(boolean z10) {
        this.f16298a = (byte) 0;
        this.f16303f = z10;
    }

    public void setgxTv_SdtsdtPromocionEnvioGratis_Promocion_Icocontrae(String str) {
        this.f16298a = (byte) 0;
        this.f16316s = str;
    }

    public void setgxTv_SdtsdtPromocionEnvioGratis_Promocion_Icocontrae_gxi(String str) {
        this.f16298a = (byte) 0;
        this.f16312o = str;
    }

    public void setgxTv_SdtsdtPromocionEnvioGratis_Promocion_Icoexpande(String str) {
        this.f16298a = (byte) 0;
        this.f16315r = str;
    }

    public void setgxTv_SdtsdtPromocionEnvioGratis_Promocion_Icoexpande_gxi(String str) {
        this.f16298a = (byte) 0;
        this.f16311n = str;
    }

    public void setgxTv_SdtsdtPromocionEnvioGratis_Promocion_Identificador(short s10) {
        this.f16298a = (byte) 0;
        this.f16299b = s10;
    }

    public void setgxTv_SdtsdtPromocionEnvioGratis_Promocion_Imagen(String str) {
        this.f16298a = (byte) 0;
        this.f16314q = str;
    }

    public void setgxTv_SdtsdtPromocionEnvioGratis_Promocion_Imagen_gxi(String str) {
        this.f16298a = (byte) 0;
        this.f16310m = str;
    }

    public void setgxTv_SdtsdtPromocionEnvioGratis_Promocion_Mensajecupon(String str) {
        this.f16298a = (byte) 0;
        this.f16313p = str;
    }

    public void setgxTv_SdtsdtPromocionEnvioGratis_Promocion_Titulo(String str) {
        this.f16298a = (byte) 0;
        this.f16307j = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtsdtPromocionEnvioGratis_Promocion(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtPromocionEnvioGratis_Promocion");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtPromocionEnvioGratis.Promocion";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Identificador", d0.trim(d0.str(this.f16299b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Titulo", this.f16307j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Descripcion", this.f16308k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DescripcionCorta", this.f16309l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Imagen", this.f16314q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Imagen_GXI", this.f16310m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ExistenArticulos", d0.booltostr(this.f16303f));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IcoExpande", this.f16315r);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IcoExpande_GXI", this.f16311n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IcoContrae", this.f16316s);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IcoContrae_GXI", this.f16312o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ConCupon", d0.booltostr(this.f16304g));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("MensajeCupon", this.f16313p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtPromocionEnvioGratis_Promocion(u0 u0Var) {
        super(u0Var, "SdtsdtPromocionEnvioGratis_Promocion");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Identificador", Short.valueOf(this.f16299b), false, false);
        AddObjectProperty("Titulo", this.f16307j, false, false);
        AddObjectProperty("Descripcion", this.f16308k, false, false);
        AddObjectProperty("DescripcionCorta", this.f16309l, false, false);
        AddObjectProperty("Imagen", this.f16314q, false, false);
        AddObjectProperty("Imagen_GXI", this.f16310m, false, false);
        AddObjectProperty("ExistenArticulos", Boolean.valueOf(this.f16303f), false, false);
        AddObjectProperty("IcoExpande", this.f16315r, false, false);
        AddObjectProperty("IcoExpande_GXI", this.f16311n, false, false);
        AddObjectProperty("IcoContrae", this.f16316s, false, false);
        AddObjectProperty("IcoContrae_GXI", this.f16312o, false, false);
        AddObjectProperty("ConCupon", Boolean.valueOf(this.f16304g), false, false);
        AddObjectProperty("MensajeCupon", this.f16313p, false, false);
    }
}
