package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtBusqueda extends com.genexus.xml.c {
    private static HashMap C = new HashMap();
    protected String A;
    protected String B;

    /* renamed from: a, reason: collision with root package name */
    protected byte f15747a;

    /* renamed from: b, reason: collision with root package name */
    protected short f15748b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15749c;

    /* renamed from: d, reason: collision with root package name */
    protected short f15750d;

    /* renamed from: e, reason: collision with root package name */
    protected int f15751e;

    /* renamed from: f, reason: collision with root package name */
    protected int f15752f;

    /* renamed from: g, reason: collision with root package name */
    protected int f15753g;

    /* renamed from: h, reason: collision with root package name */
    protected int f15754h;

    /* renamed from: i, reason: collision with root package name */
    protected long f15755i;

    /* renamed from: j, reason: collision with root package name */
    protected long f15756j;

    /* renamed from: k, reason: collision with root package name */
    protected BigDecimal f15757k;

    /* renamed from: l, reason: collision with root package name */
    protected String f15758l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f15759m;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f15760n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f15761o;

    /* renamed from: p, reason: collision with root package name */
    protected boolean f15762p;

    /* renamed from: q, reason: collision with root package name */
    protected boolean f15763q;

    /* renamed from: r, reason: collision with root package name */
    protected boolean f15764r;

    /* renamed from: s, reason: collision with root package name */
    protected boolean f15765s;

    /* renamed from: t, reason: collision with root package name */
    protected String f15766t;

    /* renamed from: u, reason: collision with root package name */
    protected String f15767u;

    /* renamed from: v, reason: collision with root package name */
    protected String f15768v;

    /* renamed from: w, reason: collision with root package name */
    protected String f15769w;

    /* renamed from: x, reason: collision with root package name */
    protected String f15770x;

    /* renamed from: y, reason: collision with root package name */
    protected String f15771y;

    /* renamed from: z, reason: collision with root package name */
    protected String f15772z;

    public SdtsdtBusqueda() {
        this(new u0(SdtsdtBusqueda.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) C.get(str);
    }

    @k0
    public String getgxTv_SdtsdtBusqueda_Alwayson() {
        return this.f15772z;
    }

    public String getgxTv_SdtsdtBusqueda_Alwayson_gxi() {
        return this.f15767u;
    }

    public String getgxTv_SdtsdtBusqueda_Animationloader() {
        return this.f15768v;
    }

    public int getgxTv_SdtsdtBusqueda_Carritoarticulocount() {
        return this.f15751e;
    }

    public long getgxTv_SdtsdtBusqueda_Carritoid() {
        return this.f15755i;
    }

    public BigDecimal getgxTv_SdtsdtBusqueda_Carritoimporte() {
        return this.f15757k;
    }

    @k0
    public String getgxTv_SdtsdtBusqueda_Flechaseleccion() {
        return this.f15771y;
    }

    public String getgxTv_SdtsdtBusqueda_Flechaseleccion_gxi() {
        return this.f15766t;
    }

    public short getgxTv_SdtsdtBusqueda_I() {
        return this.f15748b;
    }

    @k0
    public String getgxTv_SdtsdtBusqueda_Icocancelaedicion() {
        return this.B;
    }

    public String getgxTv_SdtsdtBusqueda_Icocancelaedicion_gxi() {
        return this.f15770x;
    }

    @k0
    public String getgxTv_SdtsdtBusqueda_Icocierracancelacion() {
        return this.A;
    }

    public String getgxTv_SdtsdtBusqueda_Icocierracancelacion_gxi() {
        return this.f15769w;
    }

    public boolean getgxTv_SdtsdtBusqueda_Isartresurtido() {
        return this.f15761o;
    }

    public boolean getgxTv_SdtsdtBusqueda_Ismsi() {
        return this.f15759m;
    }

    public boolean getgxTv_SdtsdtBusqueda_Isorderrestore() {
        return this.f15763q;
    }

    public boolean getgxTv_SdtsdtBusqueda_Issingbio() {
        return this.f15762p;
    }

    public boolean getgxTv_SdtsdtBusqueda_Isvtacontrolada() {
        return this.f15760n;
    }

    public long getgxTv_SdtsdtBusqueda_Pedidoid() {
        return this.f15756j;
    }

    public int getgxTv_SdtsdtBusqueda_Rangomaxvalue() {
        return this.f15753g;
    }

    public int getgxTv_SdtsdtBusqueda_Rangominvalue() {
        return this.f15752f;
    }

    public int getgxTv_SdtsdtBusqueda_Rangostep() {
        return this.f15754h;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f15765s = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15747a = (byte) 1;
        this.f15757k = h2.k.f28513a;
        this.f15771y = "";
        this.f15766t = "";
        this.f15772z = "";
        this.f15767u = "";
        this.f15768v = "";
        this.A = "";
        this.f15769w = "";
        this.B = "";
        this.f15770x = "";
        this.f15758l = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15765s = false;
        this.f15758l = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15750d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15758l) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15749c = (short) 0;
                this.f15764r = false;
                if (d0.strcmp2(jVar.h0(), "IsMsi")) {
                    this.f15759m = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f15764r = true;
                    if (t02 > 0) {
                        this.f15749c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IsVtaControlada")) {
                    this.f15760n = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f15764r = true;
                    if (t02 > 0) {
                        this.f15749c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IsArtResurtido")) {
                    this.f15761o = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f15764r = true;
                    if (t02 > 0) {
                        this.f15749c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IsSingBio")) {
                    this.f15762p = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f15764r = true;
                    if (t02 > 0) {
                        this.f15749c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IsOrderRestore")) {
                    this.f15763q = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f15764r = true;
                    if (t02 > 0) {
                        this.f15749c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CarritoId")) {
                    this.f15755i = getnumericvalue(jVar.m0());
                    this.f15764r = true;
                    if (t02 > 0) {
                        this.f15749c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PedidoId")) {
                    this.f15756j = getnumericvalue(jVar.m0());
                    this.f15764r = true;
                    if (t02 > 0) {
                        this.f15749c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CarritoImporte")) {
                    this.f15757k = h2.k.f(jVar.m0());
                    this.f15764r = true;
                    if (t02 > 0) {
                        this.f15749c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CarritoArticuloCount")) {
                    this.f15751e = (int) getnumericvalue(jVar.m0());
                    this.f15764r = true;
                    if (t02 > 0) {
                        this.f15749c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "FlechaSeleccion")) {
                    this.f15771y = jVar.m0();
                    this.f15764r = true;
                    if (t02 > 0) {
                        this.f15749c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "FlechaSeleccion_GXI")) {
                    this.f15766t = jVar.m0();
                    this.f15764r = true;
                    if (t02 > 0) {
                        this.f15749c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AlwaysOn")) {
                    this.f15772z = jVar.m0();
                    this.f15764r = true;
                    if (t02 > 0) {
                        this.f15749c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AlwaysOn_GXI")) {
                    this.f15767u = jVar.m0();
                    this.f15764r = true;
                    if (t02 > 0) {
                        this.f15749c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AnimationLoader")) {
                    this.f15768v = jVar.m0();
                    this.f15764r = true;
                    if (t02 > 0) {
                        this.f15749c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "RangoMinValue")) {
                    this.f15752f = (int) getnumericvalue(jVar.m0());
                    this.f15764r = true;
                    if (t02 > 0) {
                        this.f15749c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "RangoMaxValue")) {
                    this.f15753g = (int) getnumericvalue(jVar.m0());
                    this.f15764r = true;
                    if (t02 > 0) {
                        this.f15749c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "RangoStep")) {
                    this.f15754h = (int) getnumericvalue(jVar.m0());
                    this.f15764r = true;
                    if (t02 > 0) {
                        this.f15749c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "i")) {
                    this.f15748b = (short) getnumericvalue(jVar.m0());
                    this.f15764r = true;
                    if (t02 > 0) {
                        this.f15749c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IcoCierraCancelacion")) {
                    this.A = jVar.m0();
                    this.f15764r = true;
                    if (t02 > 0) {
                        this.f15749c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IcoCierraCancelacion_GXI")) {
                    this.f15769w = jVar.m0();
                    this.f15764r = true;
                    if (t02 > 0) {
                        this.f15749c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IcoCancelaEdicion")) {
                    this.B = jVar.m0();
                    this.f15764r = true;
                    if (t02 > 0) {
                        this.f15749c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IcoCancelaEdicion_GXI")) {
                    this.f15770x = jVar.m0();
                    this.f15764r = true;
                    if (t02 > 0) {
                        this.f15749c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15764r) {
                    this.f15749c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15750d = (short) (this.f15750d + 1);
                if (this.f15749c == 0 || this.f15765s) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15758l);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15750d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtsdtBusqueda_Alwayson(String str) {
        this.f15747a = (byte) 0;
        this.f15772z = str;
    }

    public void setgxTv_SdtsdtBusqueda_Alwayson_gxi(String str) {
        this.f15747a = (byte) 0;
        this.f15767u = str;
    }

    public void setgxTv_SdtsdtBusqueda_Animationloader(String str) {
        this.f15747a = (byte) 0;
        this.f15768v = str;
    }

    public void setgxTv_SdtsdtBusqueda_Carritoarticulocount(int i10) {
        this.f15747a = (byte) 0;
        this.f15751e = i10;
    }

    public void setgxTv_SdtsdtBusqueda_Carritoid(long j10) {
        this.f15747a = (byte) 0;
        this.f15755i = j10;
    }

    public void setgxTv_SdtsdtBusqueda_Carritoimporte(BigDecimal bigDecimal) {
        this.f15747a = (byte) 0;
        this.f15757k = bigDecimal;
    }

    public void setgxTv_SdtsdtBusqueda_Flechaseleccion(String str) {
        this.f15747a = (byte) 0;
        this.f15771y = str;
    }

    public void setgxTv_SdtsdtBusqueda_Flechaseleccion_gxi(String str) {
        this.f15747a = (byte) 0;
        this.f15766t = str;
    }

    public void setgxTv_SdtsdtBusqueda_I(short s10) {
        this.f15747a = (byte) 0;
        this.f15748b = s10;
    }

    public void setgxTv_SdtsdtBusqueda_Icocancelaedicion(String str) {
        this.f15747a = (byte) 0;
        this.B = str;
    }

    public void setgxTv_SdtsdtBusqueda_Icocancelaedicion_gxi(String str) {
        this.f15747a = (byte) 0;
        this.f15770x = str;
    }

    public void setgxTv_SdtsdtBusqueda_Icocierracancelacion(String str) {
        this.f15747a = (byte) 0;
        this.A = str;
    }

    public void setgxTv_SdtsdtBusqueda_Icocierracancelacion_gxi(String str) {
        this.f15747a = (byte) 0;
        this.f15769w = str;
    }

    public void setgxTv_SdtsdtBusqueda_Isartresurtido(boolean z10) {
        this.f15747a = (byte) 0;
        this.f15761o = z10;
    }

    public void setgxTv_SdtsdtBusqueda_Ismsi(boolean z10) {
        this.f15747a = (byte) 0;
        this.f15759m = z10;
    }

    public void setgxTv_SdtsdtBusqueda_Isorderrestore(boolean z10) {
        this.f15747a = (byte) 0;
        this.f15763q = z10;
    }

    public void setgxTv_SdtsdtBusqueda_Issingbio(boolean z10) {
        this.f15747a = (byte) 0;
        this.f15762p = z10;
    }

    public void setgxTv_SdtsdtBusqueda_Isvtacontrolada(boolean z10) {
        this.f15747a = (byte) 0;
        this.f15760n = z10;
    }

    public void setgxTv_SdtsdtBusqueda_Pedidoid(long j10) {
        this.f15747a = (byte) 0;
        this.f15756j = j10;
    }

    public void setgxTv_SdtsdtBusqueda_Rangomaxvalue(int i10) {
        this.f15747a = (byte) 0;
        this.f15753g = i10;
    }

    public void setgxTv_SdtsdtBusqueda_Rangominvalue(int i10) {
        this.f15747a = (byte) 0;
        this.f15752f = i10;
    }

    public void setgxTv_SdtsdtBusqueda_Rangostep(int i10) {
        this.f15747a = (byte) 0;
        this.f15754h = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtBusqueda";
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
        kVar.s("IsMsi", d0.booltostr(this.f15759m));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IsVtaControlada", d0.booltostr(this.f15760n));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IsArtResurtido", d0.booltostr(this.f15761o));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IsSingBio", d0.booltostr(this.f15762p));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IsOrderRestore", d0.booltostr(this.f15763q));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CarritoId", d0.trim(d0.str(this.f15755i, 14, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PedidoId", d0.trim(d0.str(this.f15756j, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CarritoImporte", d0.trim(d0.strNoRound(this.f15757k, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CarritoArticuloCount", d0.trim(d0.str(this.f15751e, 6, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("FlechaSeleccion", this.f15771y);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("FlechaSeleccion_GXI", this.f15766t);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("AlwaysOn", this.f15772z);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("AlwaysOn_GXI", this.f15767u);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("AnimationLoader", this.f15768v);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("RangoMinValue", d0.trim(d0.str(this.f15752f, 8, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("RangoMaxValue", d0.trim(d0.str(this.f15753g, 8, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("RangoStep", d0.trim(d0.str(this.f15754h, 8, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("i", d0.trim(d0.str(this.f15748b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IcoCierraCancelacion", this.A);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IcoCierraCancelacion_GXI", this.f15769w);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IcoCancelaEdicion", this.B);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IcoCancelaEdicion_GXI", this.f15770x);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtBusqueda(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtBusqueda");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtBusqueda(u0 u0Var) {
        super(u0Var, "SdtsdtBusqueda");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("IsMsi", Boolean.valueOf(this.f15759m), false, false);
        AddObjectProperty("IsVtaControlada", Boolean.valueOf(this.f15760n), false, false);
        AddObjectProperty("IsArtResurtido", Boolean.valueOf(this.f15761o), false, false);
        AddObjectProperty("IsSingBio", Boolean.valueOf(this.f15762p), false, false);
        AddObjectProperty("IsOrderRestore", Boolean.valueOf(this.f15763q), false, false);
        AddObjectProperty("CarritoId", Long.valueOf(this.f15755i), false, false);
        AddObjectProperty("PedidoId", Long.valueOf(this.f15756j), false, false);
        AddObjectProperty("CarritoImporte", d0.ltrim(d0.strNoRound(this.f15757k, 18, 2)), false, false);
        AddObjectProperty("CarritoArticuloCount", Integer.valueOf(this.f15751e), false, false);
        AddObjectProperty("FlechaSeleccion", this.f15771y, false, false);
        AddObjectProperty("FlechaSeleccion_GXI", this.f15766t, false, false);
        AddObjectProperty("AlwaysOn", this.f15772z, false, false);
        AddObjectProperty("AlwaysOn_GXI", this.f15767u, false, false);
        AddObjectProperty("AnimationLoader", this.f15768v, false, false);
        AddObjectProperty("RangoMinValue", Integer.valueOf(this.f15752f), false, false);
        AddObjectProperty("RangoMaxValue", Integer.valueOf(this.f15753g), false, false);
        AddObjectProperty("RangoStep", Integer.valueOf(this.f15754h), false, false);
        AddObjectProperty("i", Short.valueOf(this.f15748b), false, false);
        AddObjectProperty("IcoCierraCancelacion", this.A, false, false);
        AddObjectProperty("IcoCierraCancelacion_GXI", this.f15769w, false, false);
        AddObjectProperty("IcoCancelaEdicion", this.B, false, false);
        AddObjectProperty("IcoCancelaEdicion_GXI", this.f15770x, false, false);
    }
}
