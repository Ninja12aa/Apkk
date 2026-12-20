package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtWallets_sdtWalletsItem extends com.genexus.xml.c {

    /* renamed from: s, reason: collision with root package name */
    private static HashMap f16484s = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16485a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f16486b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16487c;

    /* renamed from: d, reason: collision with root package name */
    protected short f16488d;

    /* renamed from: e, reason: collision with root package name */
    protected short f16489e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f16490f;

    /* renamed from: g, reason: collision with root package name */
    protected String f16491g;

    /* renamed from: h, reason: collision with root package name */
    protected String f16492h;

    /* renamed from: i, reason: collision with root package name */
    protected String f16493i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f16494j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f16495k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f16496l;

    /* renamed from: m, reason: collision with root package name */
    protected String f16497m;

    /* renamed from: n, reason: collision with root package name */
    protected String f16498n;

    /* renamed from: o, reason: collision with root package name */
    protected String f16499o;

    /* renamed from: p, reason: collision with root package name */
    protected String f16500p;

    /* renamed from: q, reason: collision with root package name */
    protected String f16501q;

    /* renamed from: r, reason: collision with root package name */
    protected String f16502r;

    public SdtsdtWallets_sdtWalletsItem() {
        this(new u0(SdtsdtWallets_sdtWalletsItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16484s.get(str);
    }

    public byte getgxTv_SdtsdtWallets_sdtWalletsItem_Favorite() {
        return this.f16486b;
    }

    @k0
    public String getgxTv_SdtsdtWallets_sdtWalletsItem_Imgselecion() {
        return this.f16502r;
    }

    public String getgxTv_SdtsdtWallets_sdtWalletsItem_Imgselecion_gxi() {
        return this.f16499o;
    }

    public String getgxTv_SdtsdtWallets_sdtWalletsItem_Name() {
        return this.f16491g;
    }

    public String getgxTv_SdtsdtWallets_sdtWalletsItem_Number() {
        return this.f16497m;
    }

    public String getgxTv_SdtsdtWallets_sdtWalletsItem_Ofuscado() {
        return this.f16500p;
    }

    public boolean getgxTv_SdtsdtWallets_sdtWalletsItem_Seleccion() {
        return this.f16494j;
    }

    public String getgxTv_SdtsdtWallets_sdtWalletsItem_State() {
        return this.f16492h;
    }

    @k0
    public String getgxTv_SdtsdtWallets_sdtWalletsItem_Tipoimage() {
        return this.f16501q;
    }

    public String getgxTv_SdtsdtWallets_sdtWalletsItem_Tipoimage_gxi() {
        return this.f16498n;
    }

    public BigDecimal getgxTv_SdtsdtWallets_sdtWalletsItem_Total() {
        return this.f16490f;
    }

    public short getgxTv_SdtsdtWallets_sdtWalletsItem_Type() {
        return this.f16487c;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f16496l = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16491g = "";
        this.f16485a = (byte) 1;
        this.f16492h = "";
        this.f16497m = "";
        this.f16501q = "";
        this.f16498n = "";
        this.f16502r = "";
        this.f16499o = "";
        this.f16500p = "";
        this.f16490f = h2.k.f28513a;
        this.f16493i = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16496l = false;
        this.f16493i = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16489e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16493i) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16488d = (short) 0;
                this.f16495k = false;
                if (d0.strcmp2(jVar.h0(), AppMeasurementSdk.ConditionalUserProperty.NAME)) {
                    this.f16491g = jVar.m0();
                    this.f16495k = true;
                    if (t02 > 0) {
                        this.f16488d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "state")) {
                    this.f16492h = jVar.m0();
                    this.f16495k = true;
                    if (t02 > 0) {
                        this.f16488d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "number")) {
                    this.f16497m = jVar.m0();
                    this.f16495k = true;
                    if (t02 > 0) {
                        this.f16488d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "favorite")) {
                    this.f16486b = (byte) getnumericvalue(jVar.m0());
                    this.f16495k = true;
                    if (t02 > 0) {
                        this.f16488d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipoImage")) {
                    this.f16501q = jVar.m0();
                    this.f16495k = true;
                    if (t02 > 0) {
                        this.f16488d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipoImage_GXI")) {
                    this.f16498n = jVar.m0();
                    this.f16495k = true;
                    if (t02 > 0) {
                        this.f16488d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "type")) {
                    this.f16487c = (short) getnumericvalue(jVar.m0());
                    this.f16495k = true;
                    if (t02 > 0) {
                        this.f16488d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Seleccion")) {
                    this.f16494j = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f16495k = true;
                    if (t02 > 0) {
                        this.f16488d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ImgSelecion")) {
                    this.f16502r = jVar.m0();
                    this.f16495k = true;
                    if (t02 > 0) {
                        this.f16488d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ImgSelecion_GXI")) {
                    this.f16499o = jVar.m0();
                    this.f16495k = true;
                    if (t02 > 0) {
                        this.f16488d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Ofuscado")) {
                    this.f16500p = jVar.m0();
                    this.f16495k = true;
                    if (t02 > 0) {
                        this.f16488d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Total")) {
                    this.f16490f = h2.k.f(jVar.m0());
                    this.f16495k = true;
                    if (t02 > 0) {
                        this.f16488d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16495k) {
                    this.f16488d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16489e = (short) (this.f16489e + 1);
                if (this.f16488d == 0 || this.f16496l) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16493i);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16489e * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b(AppMeasurementSdk.ConditionalUserProperty.NAME, d0.trim(this.f16491g));
        dVar.b("state", d0.trim(this.f16492h));
        dVar.b("number", d0.trim(this.f16497m));
        dVar.b("favorite", d0.trim(d0.str(this.f16486b, 1, 0)));
        String str = this.f16501q;
        dVar.b("tipoImage", (str == null || str.length() != 0) ? d0.trim(this.f16501q) : h2.r.b(this.f16498n));
        dVar.b("type", d0.trim(d0.str(this.f16487c, 4, 0)));
        dVar.b("Seleccion", d0.trim(d0.booltostr(this.f16494j)));
        String str2 = this.f16502r;
        dVar.b("ImgSelecion", (str2 == null || str2.length() != 0) ? d0.trim(this.f16502r) : h2.r.b(this.f16499o));
        dVar.b("Ofuscado", d0.trim(this.f16500p));
        dVar.b("Total", d0.trim(d0.str(this.f16490f, 18, 2)));
    }

    public void setgxTv_SdtsdtWallets_sdtWalletsItem_Favorite(byte b10) {
        this.f16485a = (byte) 0;
        this.f16486b = b10;
    }

    public void setgxTv_SdtsdtWallets_sdtWalletsItem_Imgselecion(String str) {
        this.f16485a = (byte) 0;
        this.f16502r = str;
    }

    public void setgxTv_SdtsdtWallets_sdtWalletsItem_Imgselecion_gxi(String str) {
        this.f16485a = (byte) 0;
        this.f16499o = str;
    }

    public void setgxTv_SdtsdtWallets_sdtWalletsItem_Name(String str) {
        this.f16485a = (byte) 0;
        this.f16491g = str;
    }

    public void setgxTv_SdtsdtWallets_sdtWalletsItem_Number(String str) {
        this.f16485a = (byte) 0;
        this.f16497m = str;
    }

    public void setgxTv_SdtsdtWallets_sdtWalletsItem_Ofuscado(String str) {
        this.f16485a = (byte) 0;
        this.f16500p = str;
    }

    public void setgxTv_SdtsdtWallets_sdtWalletsItem_Seleccion(boolean z10) {
        this.f16485a = (byte) 0;
        this.f16494j = z10;
    }

    public void setgxTv_SdtsdtWallets_sdtWalletsItem_State(String str) {
        this.f16485a = (byte) 0;
        this.f16492h = str;
    }

    public void setgxTv_SdtsdtWallets_sdtWalletsItem_Tipoimage(String str) {
        this.f16485a = (byte) 0;
        this.f16501q = str;
    }

    public void setgxTv_SdtsdtWallets_sdtWalletsItem_Tipoimage_gxi(String str) {
        this.f16485a = (byte) 0;
        this.f16498n = str;
    }

    public void setgxTv_SdtsdtWallets_sdtWalletsItem_Total(BigDecimal bigDecimal) {
        this.f16485a = (byte) 0;
        this.f16490f = bigDecimal;
    }

    public void setgxTv_SdtsdtWallets_sdtWalletsItem_Type(short s10) {
        this.f16485a = (byte) 0;
        this.f16487c = s10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtWallets.sdtWalletsItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s(AppMeasurementSdk.ConditionalUserProperty.NAME, this.f16491g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("state", this.f16492h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("number", this.f16497m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("favorite", d0.trim(d0.str(this.f16486b, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipoImage", this.f16501q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipoImage_GXI", this.f16498n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("type", d0.trim(d0.str(this.f16487c, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Seleccion", d0.booltostr(this.f16494j));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ImgSelecion", this.f16502r);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ImgSelecion_GXI", this.f16499o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Ofuscado", this.f16500p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Total", d0.trim(d0.strNoRound(this.f16490f, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtWallets_sdtWalletsItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtWallets_sdtWalletsItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtWallets_sdtWalletsItem(u0 u0Var) {
        super(u0Var, "SdtsdtWallets_sdtWalletsItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty(AppMeasurementSdk.ConditionalUserProperty.NAME, this.f16491g, false, false);
        AddObjectProperty("state", this.f16492h, false, false);
        AddObjectProperty("number", this.f16497m, false, false);
        AddObjectProperty("favorite", Byte.valueOf(this.f16486b), false, false);
        AddObjectProperty("tipoImage", this.f16501q, false, false);
        AddObjectProperty("tipoImage_GXI", this.f16498n, false, false);
        AddObjectProperty("type", Short.valueOf(this.f16487c), false, false);
        AddObjectProperty("Seleccion", Boolean.valueOf(this.f16494j), false, false);
        AddObjectProperty("ImgSelecion", this.f16502r, false, false);
        AddObjectProperty("ImgSelecion_GXI", this.f16499o, false, false);
        AddObjectProperty("Ofuscado", this.f16500p, false, false);
        AddObjectProperty("Total", d0.ltrim(d0.strNoRound(this.f16490f, 18, 2)), false, false);
    }
}
