package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtRespuestaPedidoDetalle extends com.genexus.xml.c {
    private static HashMap M = new HashMap();
    protected String A;
    protected String B;
    protected String C;
    protected String D;
    protected String E;
    protected String F;
    protected String G;
    protected String H;
    protected String I;
    protected String J;
    protected String K;
    protected h2.p L;

    /* renamed from: a, reason: collision with root package name */
    protected byte f10594a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f10595b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10596c;

    /* renamed from: d, reason: collision with root package name */
    protected short f10597d;

    /* renamed from: e, reason: collision with root package name */
    protected short f10598e;

    /* renamed from: f, reason: collision with root package name */
    protected short f10599f;

    /* renamed from: g, reason: collision with root package name */
    protected short f10600g;

    /* renamed from: h, reason: collision with root package name */
    protected short f10601h;

    /* renamed from: i, reason: collision with root package name */
    protected int f10602i;

    /* renamed from: j, reason: collision with root package name */
    protected int f10603j;

    /* renamed from: k, reason: collision with root package name */
    protected long f10604k;

    /* renamed from: l, reason: collision with root package name */
    protected long f10605l;

    /* renamed from: m, reason: collision with root package name */
    protected long f10606m;

    /* renamed from: n, reason: collision with root package name */
    protected long f10607n;

    /* renamed from: o, reason: collision with root package name */
    protected long f10608o;

    /* renamed from: p, reason: collision with root package name */
    protected long f10609p;

    /* renamed from: q, reason: collision with root package name */
    protected BigDecimal f10610q;

    /* renamed from: r, reason: collision with root package name */
    protected BigDecimal f10611r;

    /* renamed from: s, reason: collision with root package name */
    protected BigDecimal f10612s;

    /* renamed from: t, reason: collision with root package name */
    protected String f10613t;

    /* renamed from: u, reason: collision with root package name */
    protected boolean f10614u;

    /* renamed from: v, reason: collision with root package name */
    protected boolean f10615v;

    /* renamed from: w, reason: collision with root package name */
    protected String f10616w;

    /* renamed from: x, reason: collision with root package name */
    protected String f10617x;

    /* renamed from: y, reason: collision with root package name */
    protected String f10618y;

    /* renamed from: z, reason: collision with root package name */
    protected String f10619z;

    public SdtRespuestaPedidoDetalle() {
        this(new u0(SdtRespuestaPedidoDetalle.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) M.get(str);
    }

    public h2.p getgxTv_SdtRespuestaPedidoDetalle_Articulos() {
        if (this.L == null) {
            this.L = new h2.p(SdtRespuestaPedidoDetalle_articulosItem.class, "RespuestaPedidoDetalle.articulosItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f10595b = (byte) 0;
        this.f10594a = (byte) 0;
        return this.L;
    }

    public boolean getgxTv_SdtRespuestaPedidoDetalle_Articulos_IsNull() {
        return this.L == null;
    }

    public byte getgxTv_SdtRespuestaPedidoDetalle_Articulos_N() {
        return this.f10595b;
    }

    public long getgxTv_SdtRespuestaPedidoDetalle_Clieid() {
        return this.f10605l;
    }

    public String getgxTv_SdtRespuestaPedidoDetalle_Fecha() {
        return this.J;
    }

    public String getgxTv_SdtRespuestaPedidoDetalle_Mensaje() {
        return this.K;
    }

    public String getgxTv_SdtRespuestaPedidoDetalle_Pedicalle() {
        return this.E;
    }

    public String getgxTv_SdtRespuestaPedidoDetalle_Pediciudad() {
        return this.D;
    }

    public String getgxTv_SdtRespuestaPedidoDetalle_Pedicolonia() {
        return this.F;
    }

    public String getgxTv_SdtRespuestaPedidoDetalle_Pedicoment() {
        return this.f10618y;
    }

    public BigDecimal getgxTv_SdtRespuestaPedidoDetalle_Pedicosarm() {
        return this.f10610q;
    }

    public BigDecimal getgxTv_SdtRespuestaPedidoDetalle_Pedicostoenv() {
        return this.f10612s;
    }

    public BigDecimal getgxTv_SdtRespuestaPedidoDetalle_Pedicostotot() {
        return this.f10611r;
    }

    public String getgxTv_SdtRespuestaPedidoDetalle_Pedidircp() {
        return this.G;
    }

    public String getgxTv_SdtRespuestaPedidoDetalle_Pediedo() {
        return this.C;
    }

    public String getgxTv_SdtRespuestaPedidoDetalle_Pediencalle() {
        return this.f10619z;
    }

    public long getgxTv_SdtRespuestaPedidoDetalle_Pedifecent() {
        return this.f10609p;
    }

    public String getgxTv_SdtRespuestaPedidoDetalle_Pedifecha() {
        return this.H;
    }

    public short getgxTv_SdtRespuestaPedidoDetalle_Pedihfin() {
        return this.f10598e;
    }

    public long getgxTv_SdtRespuestaPedidoDetalle_Pedihini() {
        return this.f10606m;
    }

    public String getgxTv_SdtRespuestaPedidoDetalle_Pedihora() {
        return this.I;
    }

    public long getgxTv_SdtRespuestaPedidoDetalle_Pedihorcid() {
        return this.f10608o;
    }

    public long getgxTv_SdtRespuestaPedidoDetalle_Pediid() {
        return this.f10604k;
    }

    public String getgxTv_SdtRespuestaPedidoDetalle_Pedinum() {
        return this.A;
    }

    public String getgxTv_SdtRespuestaPedidoDetalle_Pedinumint() {
        return this.B;
    }

    public short getgxTv_SdtRespuestaPedidoDetalle_Pedirutatipo() {
        return this.f10597d;
    }

    public String getgxTv_SdtRespuestaPedidoDetalle_Pedistat() {
        return this.f10616w;
    }

    public short getgxTv_SdtRespuestaPedidoDetalle_Peditipo() {
        return this.f10596c;
    }

    public long getgxTv_SdtRespuestaPedidoDetalle_Peditiptar() {
        return this.f10607n;
    }

    public short getgxTv_SdtRespuestaPedidoDetalle_Status() {
        return this.f10599f;
    }

    public String getgxTv_SdtRespuestaPedidoDetalle_Succdes() {
        return this.f10617x;
    }

    public int getgxTv_SdtRespuestaPedidoDetalle_Succid() {
        return this.f10602i;
    }

    public int getgxTv_SdtRespuestaPedidoDetalle_Succidvirtual() {
        return this.f10603j;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f10615v = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10594a = (byte) 1;
        this.f10616w = "";
        this.f10617x = "";
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f10610q = bigDecimal;
        this.f10611r = bigDecimal;
        this.f10612s = bigDecimal;
        this.f10595b = (byte) 1;
        this.f10618y = "";
        this.f10619z = "";
        this.A = "";
        this.B = "";
        this.C = "";
        this.D = "";
        this.E = "";
        this.F = "";
        this.G = "";
        this.H = "";
        this.I = "";
        this.J = "";
        this.K = "";
        this.f10613t = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10615v = false;
        this.f10613t = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10601h = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10613t) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10600g = (short) 0;
                this.f10614u = false;
                if (d0.strcmp2(jVar.h0(), "pediId")) {
                    this.f10604k = getnumericvalue(jVar.m0());
                    this.f10614u = true;
                    if (t02 > 0) {
                        this.f10600g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediStat")) {
                    this.f10616w = jVar.m0();
                    this.f10614u = true;
                    if (t02 > 0) {
                        this.f10600g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succId")) {
                    this.f10602i = (int) getnumericvalue(jVar.m0());
                    this.f10614u = true;
                    if (t02 > 0) {
                        this.f10600g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succDes")) {
                    this.f10617x = jVar.m0();
                    this.f10614u = true;
                    if (t02 > 0) {
                        this.f10600g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succIdVirtual")) {
                    this.f10603j = (int) getnumericvalue(jVar.m0());
                    this.f10614u = true;
                    if (t02 > 0) {
                        this.f10600g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "clieId")) {
                    this.f10605l = getnumericvalue(jVar.m0());
                    this.f10614u = true;
                    if (t02 > 0) {
                        this.f10600g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediCosArm")) {
                    this.f10610q = h2.k.f(jVar.m0());
                    this.f10614u = true;
                    if (t02 > 0) {
                        this.f10600g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediCostoTot")) {
                    this.f10611r = h2.k.f(jVar.m0());
                    this.f10614u = true;
                    if (t02 > 0) {
                        this.f10600g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediCostoEnv")) {
                    this.f10612s = h2.k.f(jVar.m0());
                    this.f10614u = true;
                    if (t02 > 0) {
                        this.f10600g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "articulos")) {
                    if (this.L == null) {
                        this.L = new h2.p(SdtRespuestaPedidoDetalle_articulosItem.class, "RespuestaPedidoDetalle.articulosItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.L.T(jVar, "articulos", "articulosItem");
                    }
                    this.f10614u = true;
                    if (t02 > 0) {
                        this.f10600g = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "articulos")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "pediComent")) {
                    this.f10618y = jVar.m0();
                    this.f10614u = true;
                    if (t02 > 0) {
                        this.f10600g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediTipo")) {
                    this.f10596c = (short) getnumericvalue(jVar.m0());
                    this.f10614u = true;
                    if (t02 > 0) {
                        this.f10600g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediRutaTipo")) {
                    this.f10597d = (short) getnumericvalue(jVar.m0());
                    this.f10614u = true;
                    if (t02 > 0) {
                        this.f10600g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediEncalle")) {
                    this.f10619z = jVar.m0();
                    this.f10614u = true;
                    if (t02 > 0) {
                        this.f10600g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediNum")) {
                    this.A = jVar.m0();
                    this.f10614u = true;
                    if (t02 > 0) {
                        this.f10600g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediNumInt")) {
                    this.B = jVar.m0();
                    this.f10614u = true;
                    if (t02 > 0) {
                        this.f10600g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediEdo")) {
                    this.C = jVar.m0();
                    this.f10614u = true;
                    if (t02 > 0) {
                        this.f10600g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediCiudad")) {
                    this.D = jVar.m0();
                    this.f10614u = true;
                    if (t02 > 0) {
                        this.f10600g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediCalle")) {
                    this.E = jVar.m0();
                    this.f10614u = true;
                    if (t02 > 0) {
                        this.f10600g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediColonia")) {
                    this.F = jVar.m0();
                    this.f10614u = true;
                    if (t02 > 0) {
                        this.f10600g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediHini")) {
                    this.f10606m = getnumericvalue(jVar.m0());
                    this.f10614u = true;
                    if (t02 > 0) {
                        this.f10600g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediHfin")) {
                    this.f10598e = (short) getnumericvalue(jVar.m0());
                    this.f10614u = true;
                    if (t02 > 0) {
                        this.f10600g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediTipTar")) {
                    this.f10607n = getnumericvalue(jVar.m0());
                    this.f10614u = true;
                    if (t02 > 0) {
                        this.f10600g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediDirCP")) {
                    this.G = jVar.m0();
                    this.f10614u = true;
                    if (t02 > 0) {
                        this.f10600g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediHorcId")) {
                    this.f10608o = getnumericvalue(jVar.m0());
                    this.f10614u = true;
                    if (t02 > 0) {
                        this.f10600g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediFecEnt")) {
                    this.f10609p = getnumericvalue(jVar.m0());
                    this.f10614u = true;
                    if (t02 > 0) {
                        this.f10600g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediFecha")) {
                    this.H = jVar.m0();
                    this.f10614u = true;
                    if (t02 > 0) {
                        this.f10600g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediHora")) {
                    this.I = jVar.m0();
                    this.f10614u = true;
                    if (t02 > 0) {
                        this.f10600g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "fecha")) {
                    this.J = jVar.m0();
                    this.f10614u = true;
                    if (t02 > 0) {
                        this.f10600g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "status")) {
                    this.f10599f = (short) getnumericvalue(jVar.m0());
                    this.f10614u = true;
                    if (t02 > 0) {
                        this.f10600g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "mensaje")) {
                    this.K = jVar.m0();
                    this.f10614u = true;
                    if (t02 > 0) {
                        this.f10600g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10614u) {
                    this.f10600g = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10601h = (short) (this.f10601h + 1);
                if (this.f10600g == 0 || this.f10615v) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10613t);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10601h * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_Articulos(h2.p pVar) {
        this.f10595b = (byte) 0;
        this.f10594a = (byte) 0;
        this.L = pVar;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_Articulos_SetNull() {
        this.f10595b = (byte) 1;
        this.L = null;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_Clieid(long j10) {
        this.f10594a = (byte) 0;
        this.f10605l = j10;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_Fecha(String str) {
        this.f10594a = (byte) 0;
        this.J = str;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_Mensaje(String str) {
        this.f10594a = (byte) 0;
        this.K = str;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_Pedicalle(String str) {
        this.f10594a = (byte) 0;
        this.E = str;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_Pediciudad(String str) {
        this.f10594a = (byte) 0;
        this.D = str;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_Pedicolonia(String str) {
        this.f10594a = (byte) 0;
        this.F = str;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_Pedicoment(String str) {
        this.f10594a = (byte) 0;
        this.f10618y = str;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_Pedicosarm(BigDecimal bigDecimal) {
        this.f10594a = (byte) 0;
        this.f10610q = bigDecimal;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_Pedicostoenv(BigDecimal bigDecimal) {
        this.f10594a = (byte) 0;
        this.f10612s = bigDecimal;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_Pedicostotot(BigDecimal bigDecimal) {
        this.f10594a = (byte) 0;
        this.f10611r = bigDecimal;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_Pedidircp(String str) {
        this.f10594a = (byte) 0;
        this.G = str;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_Pediedo(String str) {
        this.f10594a = (byte) 0;
        this.C = str;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_Pediencalle(String str) {
        this.f10594a = (byte) 0;
        this.f10619z = str;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_Pedifecent(long j10) {
        this.f10594a = (byte) 0;
        this.f10609p = j10;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_Pedifecha(String str) {
        this.f10594a = (byte) 0;
        this.H = str;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_Pedihfin(short s10) {
        this.f10594a = (byte) 0;
        this.f10598e = s10;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_Pedihini(long j10) {
        this.f10594a = (byte) 0;
        this.f10606m = j10;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_Pedihora(String str) {
        this.f10594a = (byte) 0;
        this.I = str;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_Pedihorcid(long j10) {
        this.f10594a = (byte) 0;
        this.f10608o = j10;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_Pediid(long j10) {
        this.f10594a = (byte) 0;
        this.f10604k = j10;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_Pedinum(String str) {
        this.f10594a = (byte) 0;
        this.A = str;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_Pedinumint(String str) {
        this.f10594a = (byte) 0;
        this.B = str;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_Pedirutatipo(short s10) {
        this.f10594a = (byte) 0;
        this.f10597d = s10;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_Pedistat(String str) {
        this.f10594a = (byte) 0;
        this.f10616w = str;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_Peditipo(short s10) {
        this.f10594a = (byte) 0;
        this.f10596c = s10;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_Peditiptar(long j10) {
        this.f10594a = (byte) 0;
        this.f10607n = j10;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_Status(short s10) {
        this.f10594a = (byte) 0;
        this.f10599f = s10;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_Succdes(String str) {
        this.f10594a = (byte) 0;
        this.f10617x = str;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_Succid(int i10) {
        this.f10594a = (byte) 0;
        this.f10602i = i10;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_Succidvirtual(int i10) {
        this.f10594a = (byte) 0;
        this.f10603j = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "RespuestaPedidoDetalle";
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
        kVar.s("pediId", d0.trim(d0.str(this.f10604k, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediStat", this.f10616w);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succId", d0.trim(d0.str(this.f10602i, 8, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succDes", this.f10617x);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succIdVirtual", d0.trim(d0.str(this.f10603j, 8, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("clieId", d0.trim(d0.str(this.f10605l, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediCosArm", d0.trim(d0.strNoRound(this.f10610q, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediCostoTot", d0.trim(d0.strNoRound(this.f10611r, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediCostoEnv", d0.trim(d0.strNoRound(this.f10612s, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.L != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.L.f0(kVar, "articulos", str3, "articulosItem", str3);
        }
        kVar.s("pediComent", this.f10618y);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediTipo", d0.trim(d0.str(this.f10596c, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediRutaTipo", d0.trim(d0.str(this.f10597d, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediEncalle", this.f10619z);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediNum", this.A);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediNumInt", this.B);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediEdo", this.C);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediCiudad", this.D);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediCalle", this.E);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediColonia", this.F);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediHini", d0.trim(d0.str(this.f10606m, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediHfin", d0.trim(d0.str(this.f10598e, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediTipTar", d0.trim(d0.str(this.f10607n, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediDirCP", this.G);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediHorcId", d0.trim(d0.str(this.f10608o, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediFecEnt", d0.trim(d0.str(this.f10609p, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediFecha", this.H);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediHora", this.I);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("fecha", this.J);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("status", d0.trim(d0.str(this.f10599f, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("mensaje", this.K);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtRespuestaPedidoDetalle(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtRespuestaPedidoDetalle");
        this.L = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtRespuestaPedidoDetalle(u0 u0Var) {
        super(u0Var, "SdtRespuestaPedidoDetalle");
        this.L = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("pediId", Long.valueOf(this.f10604k), false, false);
        AddObjectProperty("pediStat", this.f10616w, false, false);
        AddObjectProperty("succId", Integer.valueOf(this.f10602i), false, false);
        AddObjectProperty("succDes", this.f10617x, false, false);
        AddObjectProperty("succIdVirtual", Integer.valueOf(this.f10603j), false, false);
        AddObjectProperty("clieId", Long.valueOf(this.f10605l), false, false);
        AddObjectProperty("pediCosArm", d0.ltrim(d0.strNoRound(this.f10610q, 18, 2)), false, false);
        AddObjectProperty("pediCostoTot", d0.ltrim(d0.strNoRound(this.f10611r, 18, 2)), false, false);
        AddObjectProperty("pediCostoEnv", d0.ltrim(d0.strNoRound(this.f10612s, 18, 2)), false, false);
        h2.p pVar = this.L;
        if (pVar != null) {
            AddObjectProperty("articulos", pVar, false, false);
        }
        AddObjectProperty("pediComent", this.f10618y, false, false);
        AddObjectProperty("pediTipo", Short.valueOf(this.f10596c), false, false);
        AddObjectProperty("pediRutaTipo", Short.valueOf(this.f10597d), false, false);
        AddObjectProperty("pediEncalle", this.f10619z, false, false);
        AddObjectProperty("pediNum", this.A, false, false);
        AddObjectProperty("pediNumInt", this.B, false, false);
        AddObjectProperty("pediEdo", this.C, false, false);
        AddObjectProperty("pediCiudad", this.D, false, false);
        AddObjectProperty("pediCalle", this.E, false, false);
        AddObjectProperty("pediColonia", this.F, false, false);
        AddObjectProperty("pediHini", Long.valueOf(this.f10606m), false, false);
        AddObjectProperty("pediHfin", Short.valueOf(this.f10598e), false, false);
        AddObjectProperty("pediTipTar", Long.valueOf(this.f10607n), false, false);
        AddObjectProperty("pediDirCP", this.G, false, false);
        AddObjectProperty("pediHorcId", Long.valueOf(this.f10608o), false, false);
        AddObjectProperty("pediFecEnt", Long.valueOf(this.f10609p), false, false);
        AddObjectProperty("pediFecha", this.H, false, false);
        AddObjectProperty("pediHora", this.I, false, false);
        AddObjectProperty("fecha", this.J, false, false);
        AddObjectProperty("status", Short.valueOf(this.f10599f), false, false);
        AddObjectProperty("mensaje", this.K, false, false);
    }
}
