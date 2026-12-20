package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtRespuestaPedidoDetalle_articulosItem extends com.genexus.xml.c {
    private static HashMap N = new HashMap();
    protected boolean A;
    protected boolean B;
    protected String C;
    protected String D;
    protected String E;
    protected String F;
    protected String G;
    protected String H;
    protected String I;
    protected String J;
    protected String K;
    protected String L;
    protected String M;

    /* renamed from: a, reason: collision with root package name */
    protected byte f10620a;

    /* renamed from: b, reason: collision with root package name */
    protected short f10621b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10622c;

    /* renamed from: d, reason: collision with root package name */
    protected short f10623d;

    /* renamed from: e, reason: collision with root package name */
    protected short f10624e;

    /* renamed from: f, reason: collision with root package name */
    protected short f10625f;

    /* renamed from: g, reason: collision with root package name */
    protected short f10626g;

    /* renamed from: h, reason: collision with root package name */
    protected short f10627h;

    /* renamed from: i, reason: collision with root package name */
    protected short f10628i;

    /* renamed from: j, reason: collision with root package name */
    protected long f10629j;

    /* renamed from: k, reason: collision with root package name */
    protected BigDecimal f10630k;

    /* renamed from: l, reason: collision with root package name */
    protected BigDecimal f10631l;

    /* renamed from: m, reason: collision with root package name */
    protected BigDecimal f10632m;

    /* renamed from: n, reason: collision with root package name */
    protected BigDecimal f10633n;

    /* renamed from: o, reason: collision with root package name */
    protected BigDecimal f10634o;

    /* renamed from: p, reason: collision with root package name */
    protected BigDecimal f10635p;

    /* renamed from: q, reason: collision with root package name */
    protected BigDecimal f10636q;

    /* renamed from: r, reason: collision with root package name */
    protected BigDecimal f10637r;

    /* renamed from: s, reason: collision with root package name */
    protected BigDecimal f10638s;

    /* renamed from: t, reason: collision with root package name */
    protected BigDecimal f10639t;

    /* renamed from: u, reason: collision with root package name */
    protected BigDecimal f10640u;

    /* renamed from: v, reason: collision with root package name */
    protected String f10641v;

    /* renamed from: w, reason: collision with root package name */
    protected boolean f10642w;

    /* renamed from: x, reason: collision with root package name */
    protected boolean f10643x;

    /* renamed from: y, reason: collision with root package name */
    protected boolean f10644y;

    /* renamed from: z, reason: collision with root package name */
    protected boolean f10645z;

    public SdtRespuestaPedidoDetalle_articulosItem() {
        this(new u0(SdtRespuestaPedidoDetalle_articulosItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) N.get(str);
    }

    public BigDecimal getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artcant() {
        return this.f10630k;
    }

    public String getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artcert() {
        return this.K;
    }

    public String getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artdepdes() {
        return this.H;
    }

    public BigDecimal getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artdepid() {
        return this.f10637r;
    }

    public String getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artdes() {
        return this.F;
    }

    public String getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artdestv() {
        return this.D;
    }

    public long getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artean() {
        return this.f10629j;
    }

    public BigDecimal getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artequiv() {
        return this.f10636q;
    }

    public boolean getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artexpress() {
        return this.f10643x;
    }

    public boolean getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artgranel() {
        return this.f10642w;
    }

    public short getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Articuloscompra() {
        return this.f10621b;
    }

    public short getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Articulospaga() {
        return this.f10622c;
    }

    public short getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artimg() {
        return this.f10623d;
    }

    public String getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artmarca() {
        return this.E;
    }

    public String getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artobs() {
        return this.J;
    }

    public String getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artpasdes() {
        return this.C;
    }

    public BigDecimal getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artpasid() {
        return this.f10631l;
    }

    public BigDecimal getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artprecio() {
        return this.f10632m;
    }

    public short getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artpresventa() {
        return this.f10624e;
    }

    public BigDecimal getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artprlin() {
        return this.f10633n;
    }

    public BigDecimal getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artprofe() {
        return this.f10639t;
    }

    public BigDecimal getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artprven() {
        return this.f10635p;
    }

    public String getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artstat() {
        return this.I;
    }

    public BigDecimal getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Arttotal() {
        return this.f10638s;
    }

    public BigDecimal getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artuco() {
        return this.f10634o;
    }

    public String getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artuni() {
        return this.G;
    }

    public boolean getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Isremate() {
        return this.f10645z;
    }

    public boolean getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Pagotimbres() {
        return this.f10644y;
    }

    public String getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Promocartulina() {
        return this.L;
    }

    public BigDecimal getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Promoporcentaje() {
        return this.f10640u;
    }

    public short getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Promotipo() {
        return this.f10625f;
    }

    public short getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Unidadvta() {
        return this.f10626g;
    }

    public String getgxTv_SdtRespuestaPedidoDetalle_articulosItem_Urlimgremate() {
        return this.M;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.B = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f10630k = bigDecimal;
        this.f10620a = (byte) 1;
        this.f10631l = bigDecimal;
        this.C = "";
        this.f10632m = bigDecimal;
        this.D = "";
        this.f10633n = bigDecimal;
        this.E = "";
        this.F = "";
        this.G = "";
        this.H = "";
        this.I = "";
        this.f10634o = bigDecimal;
        this.f10635p = bigDecimal;
        this.f10636q = bigDecimal;
        this.J = "";
        this.f10637r = bigDecimal;
        this.f10638s = bigDecimal;
        this.f10639t = bigDecimal;
        this.f10640u = bigDecimal;
        this.K = "";
        this.L = "";
        this.M = "";
        this.f10641v = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.B = false;
        this.f10641v = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10628i = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10641v) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10627h = (short) 0;
                this.A = false;
                if (d0.strcmp2(jVar.h0(), "artCant")) {
                    this.f10630k = h2.k.f(jVar.m0());
                    this.A = true;
                    if (t02 > 0) {
                        this.f10627h = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artGranel")) {
                    this.f10642w = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.A = true;
                    if (t02 > 0) {
                        this.f10627h = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artPasId")) {
                    this.f10631l = h2.k.f(jVar.m0());
                    this.A = true;
                    if (t02 > 0) {
                        this.f10627h = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artExpress")) {
                    this.f10643x = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.A = true;
                    if (t02 > 0) {
                        this.f10627h = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artPasDes")) {
                    this.C = jVar.m0();
                    this.A = true;
                    if (t02 > 0) {
                        this.f10627h = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artPrecio")) {
                    this.f10632m = h2.k.f(jVar.m0());
                    this.A = true;
                    if (t02 > 0) {
                        this.f10627h = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artDestv")) {
                    this.D = jVar.m0();
                    this.A = true;
                    if (t02 > 0) {
                        this.f10627h = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artPrlin")) {
                    this.f10633n = h2.k.f(jVar.m0());
                    this.A = true;
                    if (t02 > 0) {
                        this.f10627h = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artMarca")) {
                    this.E = jVar.m0();
                    this.A = true;
                    if (t02 > 0) {
                        this.f10627h = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artEan")) {
                    this.f10629j = getnumericvalue(jVar.m0());
                    this.A = true;
                    if (t02 > 0) {
                        this.f10627h = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artDes")) {
                    this.F = jVar.m0();
                    this.A = true;
                    if (t02 > 0) {
                        this.f10627h = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artUni")) {
                    this.G = jVar.m0();
                    this.A = true;
                    if (t02 > 0) {
                        this.f10627h = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artDepDes")) {
                    this.H = jVar.m0();
                    this.A = true;
                    if (t02 > 0) {
                        this.f10627h = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artStat")) {
                    this.I = jVar.m0();
                    this.A = true;
                    if (t02 > 0) {
                        this.f10627h = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artUco")) {
                    this.f10634o = h2.k.f(jVar.m0());
                    this.A = true;
                    if (t02 > 0) {
                        this.f10627h = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artPrven")) {
                    this.f10635p = h2.k.f(jVar.m0());
                    this.A = true;
                    if (t02 > 0) {
                        this.f10627h = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artEquiv")) {
                    this.f10636q = h2.k.f(jVar.m0());
                    this.A = true;
                    if (t02 > 0) {
                        this.f10627h = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artObs")) {
                    this.J = jVar.m0();
                    this.A = true;
                    if (t02 > 0) {
                        this.f10627h = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artDepId")) {
                    this.f10637r = h2.k.f(jVar.m0());
                    this.A = true;
                    if (t02 > 0) {
                        this.f10627h = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "articulosCompra")) {
                    this.f10621b = (short) getnumericvalue(jVar.m0());
                    this.A = true;
                    if (t02 > 0) {
                        this.f10627h = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "articulosPaga")) {
                    this.f10622c = (short) getnumericvalue(jVar.m0());
                    this.A = true;
                    if (t02 > 0) {
                        this.f10627h = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artImg")) {
                    this.f10623d = (short) getnumericvalue(jVar.m0());
                    this.A = true;
                    if (t02 > 0) {
                        this.f10627h = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artPresVenta")) {
                    this.f10624e = (short) getnumericvalue(jVar.m0());
                    this.A = true;
                    if (t02 > 0) {
                        this.f10627h = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artTotal")) {
                    this.f10638s = h2.k.f(jVar.m0());
                    this.A = true;
                    if (t02 > 0) {
                        this.f10627h = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artProfe")) {
                    this.f10639t = h2.k.f(jVar.m0());
                    this.A = true;
                    if (t02 > 0) {
                        this.f10627h = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "promoTipo")) {
                    this.f10625f = (short) getnumericvalue(jVar.m0());
                    this.A = true;
                    if (t02 > 0) {
                        this.f10627h = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "unidadVta")) {
                    this.f10626g = (short) getnumericvalue(jVar.m0());
                    this.A = true;
                    if (t02 > 0) {
                        this.f10627h = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "promoPorcentaje")) {
                    this.f10640u = h2.k.f(jVar.m0());
                    this.A = true;
                    if (t02 > 0) {
                        this.f10627h = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artCert")) {
                    this.K = jVar.m0();
                    this.A = true;
                    if (t02 > 0) {
                        this.f10627h = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pagoTimbres")) {
                    this.f10644y = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.A = true;
                    if (t02 > 0) {
                        this.f10627h = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "promoCartulina")) {
                    this.L = jVar.m0();
                    this.A = true;
                    if (t02 > 0) {
                        this.f10627h = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "isRemate")) {
                    this.f10645z = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.A = true;
                    if (t02 > 0) {
                        this.f10627h = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "urlImgRemate")) {
                    this.M = jVar.m0();
                    this.A = true;
                    if (t02 > 0) {
                        this.f10627h = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.A) {
                    this.f10627h = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10628i = (short) (this.f10628i + 1);
                if (this.f10627h == 0 || this.B) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10641v);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10628i * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artcant(BigDecimal bigDecimal) {
        this.f10620a = (byte) 0;
        this.f10630k = bigDecimal;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artcert(String str) {
        this.f10620a = (byte) 0;
        this.K = str;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artdepdes(String str) {
        this.f10620a = (byte) 0;
        this.H = str;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artdepid(BigDecimal bigDecimal) {
        this.f10620a = (byte) 0;
        this.f10637r = bigDecimal;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artdes(String str) {
        this.f10620a = (byte) 0;
        this.F = str;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artdestv(String str) {
        this.f10620a = (byte) 0;
        this.D = str;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artean(long j10) {
        this.f10620a = (byte) 0;
        this.f10629j = j10;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artequiv(BigDecimal bigDecimal) {
        this.f10620a = (byte) 0;
        this.f10636q = bigDecimal;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artexpress(boolean z10) {
        this.f10620a = (byte) 0;
        this.f10643x = z10;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artgranel(boolean z10) {
        this.f10620a = (byte) 0;
        this.f10642w = z10;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_articulosItem_Articuloscompra(short s10) {
        this.f10620a = (byte) 0;
        this.f10621b = s10;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_articulosItem_Articulospaga(short s10) {
        this.f10620a = (byte) 0;
        this.f10622c = s10;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artimg(short s10) {
        this.f10620a = (byte) 0;
        this.f10623d = s10;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artmarca(String str) {
        this.f10620a = (byte) 0;
        this.E = str;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artobs(String str) {
        this.f10620a = (byte) 0;
        this.J = str;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artpasdes(String str) {
        this.f10620a = (byte) 0;
        this.C = str;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artpasid(BigDecimal bigDecimal) {
        this.f10620a = (byte) 0;
        this.f10631l = bigDecimal;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artprecio(BigDecimal bigDecimal) {
        this.f10620a = (byte) 0;
        this.f10632m = bigDecimal;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artpresventa(short s10) {
        this.f10620a = (byte) 0;
        this.f10624e = s10;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artprlin(BigDecimal bigDecimal) {
        this.f10620a = (byte) 0;
        this.f10633n = bigDecimal;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artprofe(BigDecimal bigDecimal) {
        this.f10620a = (byte) 0;
        this.f10639t = bigDecimal;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artprven(BigDecimal bigDecimal) {
        this.f10620a = (byte) 0;
        this.f10635p = bigDecimal;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artstat(String str) {
        this.f10620a = (byte) 0;
        this.I = str;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_articulosItem_Arttotal(BigDecimal bigDecimal) {
        this.f10620a = (byte) 0;
        this.f10638s = bigDecimal;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artuco(BigDecimal bigDecimal) {
        this.f10620a = (byte) 0;
        this.f10634o = bigDecimal;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_articulosItem_Artuni(String str) {
        this.f10620a = (byte) 0;
        this.G = str;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_articulosItem_Isremate(boolean z10) {
        this.f10620a = (byte) 0;
        this.f10645z = z10;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_articulosItem_Pagotimbres(boolean z10) {
        this.f10620a = (byte) 0;
        this.f10644y = z10;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_articulosItem_Promocartulina(String str) {
        this.f10620a = (byte) 0;
        this.L = str;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_articulosItem_Promoporcentaje(BigDecimal bigDecimal) {
        this.f10620a = (byte) 0;
        this.f10640u = bigDecimal;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_articulosItem_Promotipo(short s10) {
        this.f10620a = (byte) 0;
        this.f10625f = s10;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_articulosItem_Unidadvta(short s10) {
        this.f10620a = (byte) 0;
        this.f10626g = s10;
    }

    public void setgxTv_SdtRespuestaPedidoDetalle_articulosItem_Urlimgremate(String str) {
        this.f10620a = (byte) 0;
        this.M = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "RespuestaPedidoDetalle.articulosItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("artCant", d0.trim(d0.strNoRound(this.f10630k, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artGranel", d0.booltostr(this.f10642w));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artPasId", d0.trim(d0.strNoRound(this.f10631l, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artExpress", d0.booltostr(this.f10643x));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artPasDes", this.C);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artPrecio", d0.trim(d0.strNoRound(this.f10632m, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artDestv", this.D);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artPrlin", d0.trim(d0.strNoRound(this.f10633n, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artMarca", this.E);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artEan", d0.trim(d0.str(this.f10629j, 14, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artDes", this.F);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artUni", this.G);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artDepDes", this.H);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artStat", this.I);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artUco", d0.trim(d0.strNoRound(this.f10634o, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artPrven", d0.trim(d0.strNoRound(this.f10635p, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artEquiv", d0.trim(d0.strNoRound(this.f10636q, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artObs", this.J);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artDepId", d0.trim(d0.strNoRound(this.f10637r, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("articulosCompra", d0.trim(d0.str(this.f10621b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("articulosPaga", d0.trim(d0.str(this.f10622c, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artImg", d0.trim(d0.str(this.f10623d, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artPresVenta", d0.trim(d0.str(this.f10624e, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artTotal", d0.trim(d0.strNoRound(this.f10638s, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artProfe", d0.trim(d0.strNoRound(this.f10639t, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("promoTipo", d0.trim(d0.str(this.f10625f, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("unidadVta", d0.trim(d0.str(this.f10626g, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("promoPorcentaje", d0.trim(d0.strNoRound(this.f10640u, 6, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artCert", this.K);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pagoTimbres", d0.booltostr(this.f10644y));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("promoCartulina", this.L);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("isRemate", d0.booltostr(this.f10645z));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("urlImgRemate", this.M);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtRespuestaPedidoDetalle_articulosItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtRespuestaPedidoDetalle_articulosItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtRespuestaPedidoDetalle_articulosItem(u0 u0Var) {
        super(u0Var, "SdtRespuestaPedidoDetalle_articulosItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("artCant", this.f10630k, false, false);
        AddObjectProperty("artGranel", Boolean.valueOf(this.f10642w), false, false);
        AddObjectProperty("artPasId", this.f10631l, false, false);
        AddObjectProperty("artExpress", Boolean.valueOf(this.f10643x), false, false);
        AddObjectProperty("artPasDes", this.C, false, false);
        AddObjectProperty("artPrecio", this.f10632m, false, false);
        AddObjectProperty("artDestv", this.D, false, false);
        AddObjectProperty("artPrlin", this.f10633n, false, false);
        AddObjectProperty("artMarca", this.E, false, false);
        AddObjectProperty("artEan", Long.valueOf(this.f10629j), false, false);
        AddObjectProperty("artDes", this.F, false, false);
        AddObjectProperty("artUni", this.G, false, false);
        AddObjectProperty("artDepDes", this.H, false, false);
        AddObjectProperty("artStat", this.I, false, false);
        AddObjectProperty("artUco", this.f10634o, false, false);
        AddObjectProperty("artPrven", this.f10635p, false, false);
        AddObjectProperty("artEquiv", this.f10636q, false, false);
        AddObjectProperty("artObs", this.J, false, false);
        AddObjectProperty("artDepId", this.f10637r, false, false);
        AddObjectProperty("articulosCompra", Short.valueOf(this.f10621b), false, false);
        AddObjectProperty("articulosPaga", Short.valueOf(this.f10622c), false, false);
        AddObjectProperty("artImg", Short.valueOf(this.f10623d), false, false);
        AddObjectProperty("artPresVenta", Short.valueOf(this.f10624e), false, false);
        AddObjectProperty("artTotal", d0.ltrim(d0.strNoRound(this.f10638s, 18, 2)), false, false);
        AddObjectProperty("artProfe", d0.ltrim(d0.strNoRound(this.f10639t, 18, 2)), false, false);
        AddObjectProperty("promoTipo", Short.valueOf(this.f10625f), false, false);
        AddObjectProperty("unidadVta", Short.valueOf(this.f10626g), false, false);
        AddObjectProperty("promoPorcentaje", this.f10640u, false, false);
        AddObjectProperty("artCert", this.K, false, false);
        AddObjectProperty("pagoTimbres", Boolean.valueOf(this.f10644y), false, false);
        AddObjectProperty("promoCartulina", this.L, false, false);
        AddObjectProperty("isRemate", Boolean.valueOf(this.f10645z), false, false);
        AddObjectProperty("urlImgRemate", this.M, false, false);
    }
}
