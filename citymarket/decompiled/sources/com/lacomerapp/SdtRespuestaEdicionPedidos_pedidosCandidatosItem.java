package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtRespuestaEdicionPedidos_pedidosCandidatosItem extends com.genexus.xml.c {
    private static HashMap B = new HashMap();
    protected String A;

    /* renamed from: a, reason: collision with root package name */
    protected byte f10568a;

    /* renamed from: b, reason: collision with root package name */
    protected short f10569b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10570c;

    /* renamed from: d, reason: collision with root package name */
    protected short f10571d;

    /* renamed from: e, reason: collision with root package name */
    protected long f10572e;

    /* renamed from: f, reason: collision with root package name */
    protected long f10573f;

    /* renamed from: g, reason: collision with root package name */
    protected long f10574g;

    /* renamed from: h, reason: collision with root package name */
    protected long f10575h;

    /* renamed from: i, reason: collision with root package name */
    protected long f10576i;

    /* renamed from: j, reason: collision with root package name */
    protected long f10577j;

    /* renamed from: k, reason: collision with root package name */
    protected String f10578k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f10579l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f10580m;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f10581n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f10582o;

    /* renamed from: p, reason: collision with root package name */
    protected boolean f10583p;

    /* renamed from: q, reason: collision with root package name */
    protected boolean f10584q;

    /* renamed from: r, reason: collision with root package name */
    protected String f10585r;

    /* renamed from: s, reason: collision with root package name */
    protected String f10586s;

    /* renamed from: t, reason: collision with root package name */
    protected String f10587t;

    /* renamed from: u, reason: collision with root package name */
    protected String f10588u;

    /* renamed from: v, reason: collision with root package name */
    protected String f10589v;

    /* renamed from: w, reason: collision with root package name */
    protected String f10590w;

    /* renamed from: x, reason: collision with root package name */
    protected String f10591x;

    /* renamed from: y, reason: collision with root package name */
    protected String f10592y;

    /* renamed from: z, reason: collision with root package name */
    protected String f10593z;

    public SdtRespuestaEdicionPedidos_pedidosCandidatosItem() {
        this(new u0(SdtRespuestaEdicionPedidos_pedidosCandidatosItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) B.get(str);
    }

    public boolean getgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Banentregaestimada() {
        return this.f10579l;
    }

    public boolean getgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Candidato() {
        return this.f10582o;
    }

    public long getgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Clietipdir() {
        return this.f10577j;
    }

    public long getgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Diaentrega() {
        return this.f10574g;
    }

    public boolean getgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Enedicion() {
        return this.f10581n;
    }

    public String getgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Estatus() {
        return this.f10593z;
    }

    public String getgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Hrentrega() {
        return this.f10585r;
    }

    public String getgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Hrentregaestimada() {
        return this.f10586s;
    }

    public String getgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Hrestimadafin() {
        return this.f10588u;
    }

    public String getgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Hrestimadaini() {
        return this.f10587t;
    }

    public String getgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Namedia() {
        return this.f10592y;
    }

    public long getgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Numdiasem() {
        return this.f10575h;
    }

    public boolean getgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Pedexpress() {
        return this.f10580m;
    }

    public long getgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Pediid() {
        return this.f10573f;
    }

    public String getgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Pedistat() {
        return this.f10589v;
    }

    public long getgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Peditiptar() {
        return this.f10576i;
    }

    public short getgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Peditiptartc() {
        return this.f10569b;
    }

    public String getgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Succdesc() {
        return this.f10591x;
    }

    public long getgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Succid() {
        return this.f10572e;
    }

    public String getgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Tipoentrega() {
        return this.f10590w;
    }

    public String getgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Tipopago() {
        return this.A;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f10584q = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10585r = "";
        this.f10568a = (byte) 1;
        this.f10586s = "";
        this.f10587t = "";
        this.f10588u = "";
        this.f10589v = "";
        this.f10590w = "";
        this.f10591x = "";
        this.f10592y = "";
        this.f10593z = "";
        this.A = "";
        this.f10578k = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10584q = false;
        this.f10578k = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10571d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10578k) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10570c = (short) 0;
                this.f10583p = false;
                if (d0.strcmp2(jVar.h0(), "hrEntrega")) {
                    this.f10585r = jVar.m0();
                    this.f10583p = true;
                    if (t02 > 0) {
                        this.f10570c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "hrEntregaEstimada")) {
                    this.f10586s = jVar.m0();
                    this.f10583p = true;
                    if (t02 > 0) {
                        this.f10570c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "hrEstimadaIni")) {
                    this.f10587t = jVar.m0();
                    this.f10583p = true;
                    if (t02 > 0) {
                        this.f10570c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "hrEstimadaFin")) {
                    this.f10588u = jVar.m0();
                    this.f10583p = true;
                    if (t02 > 0) {
                        this.f10570c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediTipTarTc")) {
                    this.f10569b = (short) getnumericvalue(jVar.m0());
                    this.f10583p = true;
                    if (t02 > 0) {
                        this.f10570c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "banEntregaEstimada")) {
                    this.f10579l = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f10583p = true;
                    if (t02 > 0) {
                        this.f10570c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succId")) {
                    this.f10572e = getnumericvalue(jVar.m0());
                    this.f10583p = true;
                    if (t02 > 0) {
                        this.f10570c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediStat")) {
                    this.f10589v = jVar.m0();
                    this.f10583p = true;
                    if (t02 > 0) {
                        this.f10570c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediId")) {
                    this.f10573f = getnumericvalue(jVar.m0());
                    this.f10583p = true;
                    if (t02 > 0) {
                        this.f10570c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pedExpress")) {
                    this.f10580m = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f10583p = true;
                    if (t02 > 0) {
                        this.f10570c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipoEntrega")) {
                    this.f10590w = jVar.m0();
                    this.f10583p = true;
                    if (t02 > 0) {
                        this.f10570c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "enEdicion")) {
                    this.f10581n = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f10583p = true;
                    if (t02 > 0) {
                        this.f10570c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succDesc")) {
                    this.f10591x = jVar.m0();
                    this.f10583p = true;
                    if (t02 > 0) {
                        this.f10570c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "diaEntrega")) {
                    this.f10574g = getnumericvalue(jVar.m0());
                    this.f10583p = true;
                    if (t02 > 0) {
                        this.f10570c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "nameDia")) {
                    this.f10592y = jVar.m0();
                    this.f10583p = true;
                    if (t02 > 0) {
                        this.f10570c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "numDiaSem")) {
                    this.f10575h = getnumericvalue(jVar.m0());
                    this.f10583p = true;
                    if (t02 > 0) {
                        this.f10570c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "estatus")) {
                    this.f10593z = jVar.m0();
                    this.f10583p = true;
                    if (t02 > 0) {
                        this.f10570c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipoPago")) {
                    this.A = jVar.m0();
                    this.f10583p = true;
                    if (t02 > 0) {
                        this.f10570c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediTipTar")) {
                    this.f10576i = getnumericvalue(jVar.m0());
                    this.f10583p = true;
                    if (t02 > 0) {
                        this.f10570c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "candidato")) {
                    this.f10582o = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f10583p = true;
                    if (t02 > 0) {
                        this.f10570c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "clieTipDir")) {
                    this.f10577j = getnumericvalue(jVar.m0());
                    this.f10583p = true;
                    if (t02 > 0) {
                        this.f10570c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10583p) {
                    this.f10570c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10571d = (short) (this.f10571d + 1);
                if (this.f10570c == 0 || this.f10584q) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10578k);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10571d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Banentregaestimada(boolean z10) {
        this.f10568a = (byte) 0;
        this.f10579l = z10;
    }

    public void setgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Candidato(boolean z10) {
        this.f10568a = (byte) 0;
        this.f10582o = z10;
    }

    public void setgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Clietipdir(long j10) {
        this.f10568a = (byte) 0;
        this.f10577j = j10;
    }

    public void setgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Diaentrega(long j10) {
        this.f10568a = (byte) 0;
        this.f10574g = j10;
    }

    public void setgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Enedicion(boolean z10) {
        this.f10568a = (byte) 0;
        this.f10581n = z10;
    }

    public void setgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Estatus(String str) {
        this.f10568a = (byte) 0;
        this.f10593z = str;
    }

    public void setgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Hrentrega(String str) {
        this.f10568a = (byte) 0;
        this.f10585r = str;
    }

    public void setgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Hrentregaestimada(String str) {
        this.f10568a = (byte) 0;
        this.f10586s = str;
    }

    public void setgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Hrestimadafin(String str) {
        this.f10568a = (byte) 0;
        this.f10588u = str;
    }

    public void setgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Hrestimadaini(String str) {
        this.f10568a = (byte) 0;
        this.f10587t = str;
    }

    public void setgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Namedia(String str) {
        this.f10568a = (byte) 0;
        this.f10592y = str;
    }

    public void setgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Numdiasem(long j10) {
        this.f10568a = (byte) 0;
        this.f10575h = j10;
    }

    public void setgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Pedexpress(boolean z10) {
        this.f10568a = (byte) 0;
        this.f10580m = z10;
    }

    public void setgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Pediid(long j10) {
        this.f10568a = (byte) 0;
        this.f10573f = j10;
    }

    public void setgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Pedistat(String str) {
        this.f10568a = (byte) 0;
        this.f10589v = str;
    }

    public void setgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Peditiptar(long j10) {
        this.f10568a = (byte) 0;
        this.f10576i = j10;
    }

    public void setgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Peditiptartc(short s10) {
        this.f10568a = (byte) 0;
        this.f10569b = s10;
    }

    public void setgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Succdesc(String str) {
        this.f10568a = (byte) 0;
        this.f10591x = str;
    }

    public void setgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Succid(long j10) {
        this.f10568a = (byte) 0;
        this.f10572e = j10;
    }

    public void setgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Tipoentrega(String str) {
        this.f10568a = (byte) 0;
        this.f10590w = str;
    }

    public void setgxTv_SdtRespuestaEdicionPedidos_pedidosCandidatosItem_Tipopago(String str) {
        this.f10568a = (byte) 0;
        this.A = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "RespuestaEdicionPedidos.pedidosCandidatosItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("hrEntrega", this.f10585r);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("hrEntregaEstimada", this.f10586s);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("hrEstimadaIni", this.f10587t);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("hrEstimadaFin", this.f10588u);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediTipTarTc", d0.trim(d0.str(this.f10569b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("banEntregaEstimada", d0.booltostr(this.f10579l));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succId", d0.trim(d0.str(this.f10572e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediStat", this.f10589v);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediId", d0.trim(d0.str(this.f10573f, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pedExpress", d0.booltostr(this.f10580m));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipoEntrega", this.f10590w);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("enEdicion", d0.booltostr(this.f10581n));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succDesc", this.f10591x);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("diaEntrega", d0.trim(d0.str(this.f10574g, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("nameDia", this.f10592y);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("numDiaSem", d0.trim(d0.str(this.f10575h, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("estatus", this.f10593z);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipoPago", this.A);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediTipTar", d0.trim(d0.str(this.f10576i, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("candidato", d0.booltostr(this.f10582o));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("clieTipDir", d0.trim(d0.str(this.f10577j, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtRespuestaEdicionPedidos_pedidosCandidatosItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtRespuestaEdicionPedidos_pedidosCandidatosItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtRespuestaEdicionPedidos_pedidosCandidatosItem(u0 u0Var) {
        super(u0Var, "SdtRespuestaEdicionPedidos_pedidosCandidatosItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("hrEntrega", this.f10585r, false, false);
        AddObjectProperty("hrEntregaEstimada", this.f10586s, false, false);
        AddObjectProperty("hrEstimadaIni", this.f10587t, false, false);
        AddObjectProperty("hrEstimadaFin", this.f10588u, false, false);
        AddObjectProperty("pediTipTarTc", Short.valueOf(this.f10569b), false, false);
        AddObjectProperty("banEntregaEstimada", Boolean.valueOf(this.f10579l), false, false);
        AddObjectProperty("succId", Long.valueOf(this.f10572e), false, false);
        AddObjectProperty("pediStat", this.f10589v, false, false);
        AddObjectProperty("pediId", Long.valueOf(this.f10573f), false, false);
        AddObjectProperty("pedExpress", Boolean.valueOf(this.f10580m), false, false);
        AddObjectProperty("tipoEntrega", this.f10590w, false, false);
        AddObjectProperty("enEdicion", Boolean.valueOf(this.f10581n), false, false);
        AddObjectProperty("succDesc", this.f10591x, false, false);
        AddObjectProperty("diaEntrega", Long.valueOf(this.f10574g), false, false);
        AddObjectProperty("nameDia", this.f10592y, false, false);
        AddObjectProperty("numDiaSem", Long.valueOf(this.f10575h), false, false);
        AddObjectProperty("estatus", this.f10593z, false, false);
        AddObjectProperty("tipoPago", this.A, false, false);
        AddObjectProperty("pediTipTar", Long.valueOf(this.f10576i), false, false);
        AddObjectProperty("candidato", Boolean.valueOf(this.f10582o), false, false);
        AddObjectProperty("clieTipDir", Long.valueOf(this.f10577j), false, false);
    }
}
