package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTPromociones extends com.genexus.xml.c {
    private static HashMap C = new HashMap();
    protected h2.p A;
    protected SdtSDTPromociones_contieneVinos B;

    /* renamed from: a, reason: collision with root package name */
    protected byte f13322a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f13323b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f13324c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f13325d;

    /* renamed from: e, reason: collision with root package name */
    protected byte f13326e;

    /* renamed from: f, reason: collision with root package name */
    protected byte f13327f;

    /* renamed from: g, reason: collision with root package name */
    protected byte f13328g;

    /* renamed from: h, reason: collision with root package name */
    protected byte f13329h;

    /* renamed from: i, reason: collision with root package name */
    protected byte f13330i;

    /* renamed from: j, reason: collision with root package name */
    protected byte f13331j;

    /* renamed from: k, reason: collision with root package name */
    protected short f13332k;

    /* renamed from: l, reason: collision with root package name */
    protected short f13333l;

    /* renamed from: m, reason: collision with root package name */
    protected BigDecimal f13334m;

    /* renamed from: n, reason: collision with root package name */
    protected BigDecimal f13335n;

    /* renamed from: o, reason: collision with root package name */
    protected BigDecimal f13336o;

    /* renamed from: p, reason: collision with root package name */
    protected String f13337p;

    /* renamed from: q, reason: collision with root package name */
    protected boolean f13338q;

    /* renamed from: r, reason: collision with root package name */
    protected boolean f13339r;

    /* renamed from: s, reason: collision with root package name */
    protected String f13340s;

    /* renamed from: t, reason: collision with root package name */
    protected String f13341t;

    /* renamed from: u, reason: collision with root package name */
    protected h2.p f13342u;

    /* renamed from: v, reason: collision with root package name */
    protected h2.p f13343v;

    /* renamed from: w, reason: collision with root package name */
    protected h2.p f13344w;

    /* renamed from: x, reason: collision with root package name */
    protected h2.p f13345x;

    /* renamed from: y, reason: collision with root package name */
    protected h2.p f13346y;

    /* renamed from: z, reason: collision with root package name */
    protected h2.p f13347z;

    public SdtSDTPromociones() {
        this(new u0(SdtSDTPromociones.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) C.get(str);
    }

    public byte getgxTv_SdtSDTPromociones_Aplicainapam() {
        return this.f13324c;
    }

    public h2.p getgxTv_SdtSDTPromociones_Articulos() {
        if (this.f13343v == null) {
            this.f13343v = new h2.p(SdtSDTPromociones_articulosItem.class, "SDTPromociones.articulosItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f13325d = (byte) 0;
        this.f13323b = (byte) 0;
        return this.f13343v;
    }

    public boolean getgxTv_SdtSDTPromociones_Articulos_IsNull() {
        return this.f13343v == null;
    }

    public byte getgxTv_SdtSDTPromociones_Articulos_N() {
        return this.f13325d;
    }

    public h2.p getgxTv_SdtSDTPromociones_Articulosregalo() {
        if (this.f13344w == null) {
            this.f13344w = new h2.p(SdtSDTPromociones_articulosRegaloItem.class, "SDTPromociones.articulosRegaloItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f13326e = (byte) 0;
        this.f13323b = (byte) 0;
        return this.f13344w;
    }

    public boolean getgxTv_SdtSDTPromociones_Articulosregalo_IsNull() {
        return this.f13344w == null;
    }

    public byte getgxTv_SdtSDTPromociones_Articulosregalo_N() {
        return this.f13326e;
    }

    public h2.p getgxTv_SdtSDTPromociones_Beneficiosmonedero() {
        if (this.f13346y == null) {
            this.f13346y = new h2.p(SdtSDTPromociones_beneficiosMonederoItem.class, "SDTPromociones.beneficiosMonederoItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f13329h = (byte) 0;
        this.f13323b = (byte) 0;
        return this.f13346y;
    }

    public boolean getgxTv_SdtSDTPromociones_Beneficiosmonedero_IsNull() {
        return this.f13346y == null;
    }

    public byte getgxTv_SdtSDTPromociones_Beneficiosmonedero_N() {
        return this.f13329h;
    }

    public SdtSDTPromociones_contieneVinos getgxTv_SdtSDTPromociones_Contienevinos() {
        if (this.B == null) {
            this.B = new SdtSDTPromociones_contieneVinos(this.remoteHandle, this.context);
        }
        this.f13328g = (byte) 0;
        this.f13323b = (byte) 0;
        return this.B;
    }

    public boolean getgxTv_SdtSDTPromociones_Contienevinos_IsNull() {
        return this.B == null;
    }

    public byte getgxTv_SdtSDTPromociones_Contienevinos_N() {
        return this.f13328g;
    }

    public h2.p getgxTv_SdtSDTPromociones_Cuadroahorro() {
        if (this.f13345x == null) {
            this.f13345x = new h2.p(SdtSDTPromociones_cuadroAhorroItem.class, "SDTPromociones.cuadroAhorroItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f13327f = (byte) 0;
        this.f13323b = (byte) 0;
        return this.f13345x;
    }

    public boolean getgxTv_SdtSDTPromociones_Cuadroahorro_IsNull() {
        return this.f13345x == null;
    }

    public byte getgxTv_SdtSDTPromociones_Cuadroahorro_N() {
        return this.f13327f;
    }

    public BigDecimal getgxTv_SdtSDTPromociones_Numeropedido() {
        return this.f13336o;
    }

    public h2.p getgxTv_SdtSDTPromociones_Promoclienteotorgada() {
        if (this.f13342u == null) {
            this.f13342u = new h2.p(SdtSDTPromociones_promoClienteOtorgadaItem.class, "SDTPromociones.promoClienteOtorgadaItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f13322a = (byte) 0;
        this.f13323b = (byte) 0;
        return this.f13342u;
    }

    public boolean getgxTv_SdtSDTPromociones_Promoclienteotorgada_IsNull() {
        return this.f13342u == null;
    }

    public byte getgxTv_SdtSDTPromociones_Promoclienteotorgada_N() {
        return this.f13322a;
    }

    public h2.p getgxTv_SdtSDTPromociones_Promolealtad() {
        if (this.f13347z == null) {
            this.f13347z = new h2.p(SdtSDTPromociones_promoLealtadItem.class, "SDTPromociones.promoLealtadItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f13330i = (byte) 0;
        this.f13323b = (byte) 0;
        return this.f13347z;
    }

    public boolean getgxTv_SdtSDTPromociones_Promolealtad_IsNull() {
        return this.f13347z == null;
    }

    public byte getgxTv_SdtSDTPromociones_Promolealtad_N() {
        return this.f13330i;
    }

    public h2.p getgxTv_SdtSDTPromociones_Regaloxpory() {
        if (this.A == null) {
            this.A = new h2.p(SdtSDTPromociones_regaloXporYItem.class, "SDTPromociones.regaloXporYItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f13331j = (byte) 0;
        this.f13323b = (byte) 0;
        return this.A;
    }

    public boolean getgxTv_SdtSDTPromociones_Regaloxpory_IsNull() {
        return this.A == null;
    }

    public byte getgxTv_SdtSDTPromociones_Regaloxpory_N() {
        return this.f13331j;
    }

    public String getgxTv_SdtSDTPromociones_Respuestacodigo() {
        return this.f13341t;
    }

    public String getgxTv_SdtSDTPromociones_Respuestamensaje() {
        return this.f13340s;
    }

    public BigDecimal getgxTv_SdtSDTPromociones_Sucursal() {
        return this.f13334m;
    }

    public BigDecimal getgxTv_SdtSDTPromociones_Totalcuenta() {
        return this.f13335n;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f13339r = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13322a = (byte) 1;
        this.f13323b = (byte) 1;
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f13334m = bigDecimal;
        this.f13335n = bigDecimal;
        this.f13325d = (byte) 1;
        this.f13326e = (byte) 1;
        this.f13340s = "";
        this.f13327f = (byte) 1;
        this.f13341t = "";
        this.f13336o = bigDecimal;
        this.f13328g = (byte) 1;
        this.f13329h = (byte) 1;
        this.f13330i = (byte) 1;
        this.f13331j = (byte) 1;
        this.f13337p = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13339r = false;
        this.f13337p = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13333l = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13337p) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13332k = (short) 0;
                this.f13338q = false;
                if (d0.strcmp2(jVar.h0(), "promoClienteOtorgada")) {
                    if (this.f13342u == null) {
                        this.f13342u = new h2.p(SdtSDTPromociones_promoClienteOtorgadaItem.class, "SDTPromociones.promoClienteOtorgadaItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f13342u.T(jVar, "promoClienteOtorgada", "promoClienteOtorgadaItem");
                    }
                    this.f13338q = true;
                    if (t02 > 0) {
                        this.f13332k = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "promoClienteOtorgada")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "sucursal")) {
                    this.f13334m = h2.k.f(jVar.m0());
                    this.f13338q = true;
                    if (t02 > 0) {
                        this.f13332k = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "totalCuenta")) {
                    this.f13335n = h2.k.f(jVar.m0());
                    this.f13338q = true;
                    if (t02 > 0) {
                        this.f13332k = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "aplicaInapam")) {
                    this.f13324c = (byte) getnumericvalue(jVar.m0());
                    this.f13338q = true;
                    if (t02 > 0) {
                        this.f13332k = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "articulos")) {
                    if (this.f13343v == null) {
                        this.f13343v = new h2.p(SdtSDTPromociones_articulosItem.class, "SDTPromociones.articulosItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f13343v.T(jVar, "articulos", "articulosItem");
                    }
                    this.f13338q = true;
                    if (t02 > 0) {
                        this.f13332k = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "articulos")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "articulosRegalo")) {
                    if (this.f13344w == null) {
                        this.f13344w = new h2.p(SdtSDTPromociones_articulosRegaloItem.class, "SDTPromociones.articulosRegaloItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f13344w.T(jVar, "articulosRegalo", "articulosRegaloItem");
                    }
                    this.f13338q = true;
                    if (t02 > 0) {
                        this.f13332k = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "articulosRegalo")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "respuestaMensaje")) {
                    this.f13340s = jVar.m0();
                    this.f13338q = true;
                    if (t02 > 0) {
                        this.f13332k = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "cuadroAhorro")) {
                    if (this.f13345x == null) {
                        this.f13345x = new h2.p(SdtSDTPromociones_cuadroAhorroItem.class, "SDTPromociones.cuadroAhorroItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f13345x.T(jVar, "cuadroAhorro", "cuadroAhorroItem");
                    }
                    this.f13338q = true;
                    if (t02 > 0) {
                        this.f13332k = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "cuadroAhorro")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "respuestaCodigo")) {
                    this.f13341t = jVar.m0();
                    this.f13338q = true;
                    if (t02 > 0) {
                        this.f13332k = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "numeroPedido")) {
                    this.f13336o = h2.k.f(jVar.m0());
                    this.f13338q = true;
                    if (t02 > 0) {
                        this.f13332k = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "contieneVinos")) {
                    if (this.B == null) {
                        this.B = new SdtSDTPromociones_contieneVinos(this.remoteHandle, this.context);
                    }
                    short readxml = this.B.readxml(jVar, "contieneVinos");
                    this.f13338q = true;
                    if (readxml > 0) {
                        this.f13332k = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "beneficiosMonedero")) {
                    if (this.f13346y == null) {
                        this.f13346y = new h2.p(SdtSDTPromociones_beneficiosMonederoItem.class, "SDTPromociones.beneficiosMonederoItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f13346y.T(jVar, "beneficiosMonedero", "beneficiosMonederoItem");
                    }
                    this.f13338q = true;
                    if (t02 > 0) {
                        this.f13332k = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "beneficiosMonedero")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "promoLealtad")) {
                    if (this.f13347z == null) {
                        this.f13347z = new h2.p(SdtSDTPromociones_promoLealtadItem.class, "SDTPromociones.promoLealtadItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f13347z.T(jVar, "promoLealtad", "promoLealtadItem");
                    }
                    this.f13338q = true;
                    if (t02 > 0) {
                        this.f13332k = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "promoLealtad")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "regaloXporY")) {
                    if (this.A == null) {
                        this.A = new h2.p(SdtSDTPromociones_regaloXporYItem.class, "SDTPromociones.regaloXporYItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.A.T(jVar, "regaloXporY", "regaloXporYItem");
                    }
                    this.f13338q = true;
                    if (t02 > 0) {
                        this.f13332k = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "regaloXporY")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f13338q) {
                    this.f13332k = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13333l = (short) (this.f13333l + 1);
                if (this.f13332k == 0 || this.f13339r) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13337p);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13333l * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTPromociones_Aplicainapam(byte b10) {
        this.f13323b = (byte) 0;
        this.f13324c = b10;
    }

    public void setgxTv_SdtSDTPromociones_Articulos(h2.p pVar) {
        this.f13325d = (byte) 0;
        this.f13323b = (byte) 0;
        this.f13343v = pVar;
    }

    public void setgxTv_SdtSDTPromociones_Articulos_SetNull() {
        this.f13325d = (byte) 1;
        this.f13343v = null;
    }

    public void setgxTv_SdtSDTPromociones_Articulosregalo(h2.p pVar) {
        this.f13326e = (byte) 0;
        this.f13323b = (byte) 0;
        this.f13344w = pVar;
    }

    public void setgxTv_SdtSDTPromociones_Articulosregalo_SetNull() {
        this.f13326e = (byte) 1;
        this.f13344w = null;
    }

    public void setgxTv_SdtSDTPromociones_Beneficiosmonedero(h2.p pVar) {
        this.f13329h = (byte) 0;
        this.f13323b = (byte) 0;
        this.f13346y = pVar;
    }

    public void setgxTv_SdtSDTPromociones_Beneficiosmonedero_SetNull() {
        this.f13329h = (byte) 1;
        this.f13346y = null;
    }

    public void setgxTv_SdtSDTPromociones_Contienevinos(SdtSDTPromociones_contieneVinos sdtSDTPromociones_contieneVinos) {
        this.f13328g = (byte) 0;
        this.f13323b = (byte) 0;
        this.B = sdtSDTPromociones_contieneVinos;
    }

    public void setgxTv_SdtSDTPromociones_Contienevinos_SetNull() {
        this.f13328g = (byte) 1;
        this.B = null;
    }

    public void setgxTv_SdtSDTPromociones_Cuadroahorro(h2.p pVar) {
        this.f13327f = (byte) 0;
        this.f13323b = (byte) 0;
        this.f13345x = pVar;
    }

    public void setgxTv_SdtSDTPromociones_Cuadroahorro_SetNull() {
        this.f13327f = (byte) 1;
        this.f13345x = null;
    }

    public void setgxTv_SdtSDTPromociones_Numeropedido(BigDecimal bigDecimal) {
        this.f13323b = (byte) 0;
        this.f13336o = bigDecimal;
    }

    public void setgxTv_SdtSDTPromociones_Promoclienteotorgada(h2.p pVar) {
        this.f13322a = (byte) 0;
        this.f13323b = (byte) 0;
        this.f13342u = pVar;
    }

    public void setgxTv_SdtSDTPromociones_Promoclienteotorgada_SetNull() {
        this.f13322a = (byte) 1;
        this.f13342u = null;
    }

    public void setgxTv_SdtSDTPromociones_Promolealtad(h2.p pVar) {
        this.f13330i = (byte) 0;
        this.f13323b = (byte) 0;
        this.f13347z = pVar;
    }

    public void setgxTv_SdtSDTPromociones_Promolealtad_SetNull() {
        this.f13330i = (byte) 1;
        this.f13347z = null;
    }

    public void setgxTv_SdtSDTPromociones_Regaloxpory(h2.p pVar) {
        this.f13331j = (byte) 0;
        this.f13323b = (byte) 0;
        this.A = pVar;
    }

    public void setgxTv_SdtSDTPromociones_Regaloxpory_SetNull() {
        this.f13331j = (byte) 1;
        this.A = null;
    }

    public void setgxTv_SdtSDTPromociones_Respuestacodigo(String str) {
        this.f13323b = (byte) 0;
        this.f13341t = str;
    }

    public void setgxTv_SdtSDTPromociones_Respuestamensaje(String str) {
        this.f13323b = (byte) 0;
        this.f13340s = str;
    }

    public void setgxTv_SdtSDTPromociones_Sucursal(BigDecimal bigDecimal) {
        this.f13323b = (byte) 0;
        this.f13334m = bigDecimal;
    }

    public void setgxTv_SdtSDTPromociones_Totalcuenta(BigDecimal bigDecimal) {
        this.f13323b = (byte) 0;
        this.f13335n = bigDecimal;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTPromociones";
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
        if (this.f13342u != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f13342u.f0(kVar, "promoClienteOtorgada", str3, "promoClienteOtorgadaItem", str3);
        }
        kVar.s("sucursal", d0.trim(d0.strNoRound(this.f13334m, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("totalCuenta", d0.trim(d0.strNoRound(this.f13335n, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("aplicaInapam", d0.trim(d0.str(this.f13324c, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f13343v != null) {
            String str4 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f13343v.f0(kVar, "articulos", str4, "articulosItem", str4);
        }
        if (this.f13344w != null) {
            String str5 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f13344w.f0(kVar, "articulosRegalo", str5, "articulosRegaloItem", str5);
        }
        kVar.s("respuestaMensaje", this.f13340s);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f13345x != null) {
            String str6 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f13345x.f0(kVar, "cuadroAhorro", str6, "cuadroAhorroItem", str6);
        }
        kVar.s("respuestaCodigo", this.f13341t);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("numeroPedido", d0.trim(d0.strNoRound(this.f13336o, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.B != null) {
            this.B.writexml(kVar, "contieneVinos", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        if (this.f13346y != null) {
            String str7 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f13346y.f0(kVar, "beneficiosMonedero", str7, "beneficiosMonederoItem", str7);
        }
        if (this.f13347z != null) {
            String str8 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f13347z.f0(kVar, "promoLealtad", str8, "promoLealtadItem", str8);
        }
        if (this.A != null) {
            String str9 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.A.f0(kVar, "regaloXporY", str9, "regaloXporYItem", str9);
        }
        kVar.t();
    }

    public SdtSDTPromociones(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTPromociones");
        this.f13342u = null;
        this.f13343v = null;
        this.f13344w = null;
        this.f13345x = null;
        this.f13346y = null;
        this.f13347z = null;
        this.A = null;
        this.B = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTPromociones(u0 u0Var) {
        super(u0Var, "SdtSDTPromociones");
        this.f13342u = null;
        this.f13343v = null;
        this.f13344w = null;
        this.f13345x = null;
        this.f13346y = null;
        this.f13347z = null;
        this.A = null;
        this.B = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.f13342u;
        if (pVar != null) {
            AddObjectProperty("promoClienteOtorgada", pVar, false, false);
        }
        AddObjectProperty("sucursal", this.f13334m, false, false);
        AddObjectProperty("totalCuenta", this.f13335n, false, false);
        AddObjectProperty("aplicaInapam", Byte.valueOf(this.f13324c), false, false);
        h2.p pVar2 = this.f13343v;
        if (pVar2 != null) {
            AddObjectProperty("articulos", pVar2, false, false);
        }
        h2.p pVar3 = this.f13344w;
        if (pVar3 != null) {
            AddObjectProperty("articulosRegalo", pVar3, false, false);
        }
        AddObjectProperty("respuestaMensaje", this.f13340s, false, false);
        h2.p pVar4 = this.f13345x;
        if (pVar4 != null) {
            AddObjectProperty("cuadroAhorro", pVar4, false, false);
        }
        AddObjectProperty("respuestaCodigo", this.f13341t, false, false);
        AddObjectProperty("numeroPedido", this.f13336o, false, false);
        SdtSDTPromociones_contieneVinos sdtSDTPromociones_contieneVinos = this.B;
        if (sdtSDTPromociones_contieneVinos != null) {
            AddObjectProperty("contieneVinos", sdtSDTPromociones_contieneVinos, false, false);
        }
        h2.p pVar5 = this.f13346y;
        if (pVar5 != null) {
            AddObjectProperty("beneficiosMonedero", pVar5, false, false);
        }
        h2.p pVar6 = this.f13347z;
        if (pVar6 != null) {
            AddObjectProperty("promoLealtad", pVar6, false, false);
        }
        h2.p pVar7 = this.A;
        if (pVar7 != null) {
            AddObjectProperty("regaloXporY", pVar7, false, false);
        }
    }
}
