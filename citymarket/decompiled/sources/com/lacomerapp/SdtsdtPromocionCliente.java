package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtPromocionCliente extends com.genexus.xml.c {

    /* renamed from: n, reason: collision with root package name */
    private static HashMap f16259n = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16260a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f16261b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16262c;

    /* renamed from: d, reason: collision with root package name */
    protected short f16263d;

    /* renamed from: e, reason: collision with root package name */
    protected short f16264e;

    /* renamed from: f, reason: collision with root package name */
    protected long f16265f;

    /* renamed from: g, reason: collision with root package name */
    protected String f16266g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f16267h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f16268i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f16269j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f16270k;

    /* renamed from: l, reason: collision with root package name */
    protected String f16271l;

    /* renamed from: m, reason: collision with root package name */
    protected h2.p f16272m;

    public SdtsdtPromocionCliente() {
        this(new u0(SdtsdtPromocionCliente.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16259n.get(str);
    }

    public h2.p getgxTv_SdtsdtPromocionCliente_Promo() {
        if (this.f16272m == null) {
            this.f16272m = new h2.p(SdtsdtPromocionCliente_PromoItem.class, "sdtPromocionCliente.PromoItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f16261b = (byte) 0;
        this.f16260a = (byte) 0;
        return this.f16272m;
    }

    public boolean getgxTv_SdtsdtPromocionCliente_Promo_IsNull() {
        return this.f16272m == null;
    }

    public byte getgxTv_SdtsdtPromocionCliente_Promo_N() {
        return this.f16261b;
    }

    public short getgxTv_SdtsdtPromocionCliente_Promoclienteisactive() {
        return this.f16262c;
    }

    public boolean getgxTv_SdtsdtPromocionCliente_Sucorden() {
        return this.f16267h;
    }

    public boolean getgxTv_SdtsdtPromocionCliente_Sucordentype() {
        return this.f16268i;
    }

    public long getgxTv_SdtsdtPromocionCliente_Timechangepromo() {
        return this.f16265f;
    }

    public String getgxTv_SdtsdtPromocionCliente_Titulo() {
        return this.f16271l;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f16270k = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16271l = "";
        this.f16260a = (byte) 1;
        this.f16261b = (byte) 1;
        this.f16266g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16270k = false;
        this.f16266g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16264e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16266g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16263d = (short) 0;
                this.f16269j = false;
                if (d0.strcmp2(jVar.h0(), "titulo")) {
                    this.f16271l = jVar.m0();
                    this.f16269j = true;
                    if (t02 > 0) {
                        this.f16263d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "promoClienteIsActive")) {
                    this.f16262c = (short) getnumericvalue(jVar.m0());
                    this.f16269j = true;
                    if (t02 > 0) {
                        this.f16263d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Promo")) {
                    if (this.f16272m == null) {
                        this.f16272m = new h2.p(SdtsdtPromocionCliente_PromoItem.class, "sdtPromocionCliente.PromoItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f16272m.T(jVar, "Promo", "PromoItem");
                    }
                    this.f16269j = true;
                    if (t02 > 0) {
                        this.f16263d = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Promo")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "timeChangePromo")) {
                    this.f16265f = getnumericvalue(jVar.m0());
                    this.f16269j = true;
                    if (t02 > 0) {
                        this.f16263d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "sucOrden")) {
                    this.f16267h = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f16269j = true;
                    if (t02 > 0) {
                        this.f16263d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "sucOrdenType")) {
                    this.f16268i = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f16269j = true;
                    if (t02 > 0) {
                        this.f16263d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16269j) {
                    this.f16263d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16264e = (short) (this.f16264e + 1);
                if (this.f16263d == 0 || this.f16270k) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16266g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16264e * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("titulo", d0.trim(this.f16271l));
        dVar.b("promoClienteIsActive", d0.trim(d0.str(this.f16262c, 4, 0)));
        b2.e f10 = b2.a.f5233a.f();
        if (this.f16272m != null) {
            for (int i10 = 0; i10 < this.f16272m.size(); i10++) {
                SdtsdtPromocionCliente_PromoItem sdtsdtPromocionCliente_PromoItem = (SdtsdtPromocionCliente_PromoItem) this.f16272m.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "sdtPromocionCliente.PromoItem", dVar, f10);
                sdtsdtPromocionCliente_PromoItem.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Promo", f10);
        dVar.b("timeChangePromo", d0.trim(d0.str(this.f16265f, 10, 0)));
        dVar.b("sucOrden", d0.trim(d0.booltostr(this.f16267h)));
        dVar.b("sucOrdenType", d0.trim(d0.booltostr(this.f16268i)));
    }

    public void setgxTv_SdtsdtPromocionCliente_Promo(h2.p pVar) {
        this.f16261b = (byte) 0;
        this.f16260a = (byte) 0;
        this.f16272m = pVar;
    }

    public void setgxTv_SdtsdtPromocionCliente_Promo_SetNull() {
        this.f16261b = (byte) 1;
        this.f16272m = null;
    }

    public void setgxTv_SdtsdtPromocionCliente_Promoclienteisactive(short s10) {
        this.f16260a = (byte) 0;
        this.f16262c = s10;
    }

    public void setgxTv_SdtsdtPromocionCliente_Sucorden(boolean z10) {
        this.f16260a = (byte) 0;
        this.f16267h = z10;
    }

    public void setgxTv_SdtsdtPromocionCliente_Sucordentype(boolean z10) {
        this.f16260a = (byte) 0;
        this.f16268i = z10;
    }

    public void setgxTv_SdtsdtPromocionCliente_Timechangepromo(long j10) {
        this.f16260a = (byte) 0;
        this.f16265f = j10;
    }

    public void setgxTv_SdtsdtPromocionCliente_Titulo(String str) {
        this.f16260a = (byte) 0;
        this.f16271l = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtsdtPromocionCliente(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtPromocionCliente");
        this.f16272m = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtPromocionCliente";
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
        kVar.s("titulo", this.f16271l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("promoClienteIsActive", d0.trim(d0.str(this.f16262c, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f16272m != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f16272m.f0(kVar, "Promo", str3, "PromoItem", str3);
        }
        kVar.s("timeChangePromo", d0.trim(d0.str(this.f16265f, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("sucOrden", d0.booltostr(this.f16267h));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("sucOrdenType", d0.booltostr(this.f16268i));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtPromocionCliente(u0 u0Var) {
        super(u0Var, "SdtsdtPromocionCliente");
        this.f16272m = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("titulo", this.f16271l, false, false);
        AddObjectProperty("promoClienteIsActive", Short.valueOf(this.f16262c), false, false);
        h2.p pVar = this.f16272m;
        if (pVar != null) {
            AddObjectProperty("Promo", pVar, false, false);
        }
        AddObjectProperty("timeChangePromo", Long.valueOf(this.f16265f), false, false);
        AddObjectProperty("sucOrden", Boolean.valueOf(this.f16267h), false, false);
        AddObjectProperty("sucOrdenType", Boolean.valueOf(this.f16268i), false, false);
    }
}
