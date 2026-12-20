package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTCupon_Cupon extends com.genexus.xml.c {

    /* renamed from: r, reason: collision with root package name */
    private static HashMap f12539r = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12540a;

    /* renamed from: b, reason: collision with root package name */
    protected short f12541b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12542c;

    /* renamed from: d, reason: collision with root package name */
    protected short f12543d;

    /* renamed from: e, reason: collision with root package name */
    protected short f12544e;

    /* renamed from: f, reason: collision with root package name */
    protected String f12545f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f12546g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f12547h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f12548i;

    /* renamed from: j, reason: collision with root package name */
    protected String f12549j;

    /* renamed from: k, reason: collision with root package name */
    protected String f12550k;

    /* renamed from: l, reason: collision with root package name */
    protected String f12551l;

    /* renamed from: m, reason: collision with root package name */
    protected String f12552m;

    /* renamed from: n, reason: collision with root package name */
    protected String f12553n;

    /* renamed from: o, reason: collision with root package name */
    protected String f12554o;

    /* renamed from: p, reason: collision with root package name */
    protected String f12555p;

    /* renamed from: q, reason: collision with root package name */
    protected String f12556q;

    public SdtSDTCupon_Cupon() {
        this(new u0(SdtSDTCupon_Cupon.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12539r.get(str);
    }

    public String getgxTv_SdtSDTCupon_Cupon_Cuponjson() {
        return this.f12551l;
    }

    public short getgxTv_SdtSDTCupon_Cupon_Cuponstatus() {
        return this.f12541b;
    }

    public short getgxTv_SdtSDTCupon_Cupon_Cupontipo() {
        return this.f12542c;
    }

    public boolean getgxTv_SdtSDTCupon_Cupon_Isselect() {
        return this.f12546g;
    }

    public String getgxTv_SdtSDTCupon_Cupon_Leyendacupon() {
        return this.f12549j;
    }

    public String getgxTv_SdtSDTCupon_Cupon_Leyendapromocion() {
        return this.f12550k;
    }

    public String getgxTv_SdtSDTCupon_Cupon_Numero() {
        return this.f12552m;
    }

    public String getgxTv_SdtSDTCupon_Cupon_Promoid() {
        return this.f12554o;
    }

    @k0
    public String getgxTv_SdtSDTCupon_Cupon_Selectimg() {
        return this.f12556q;
    }

    public String getgxTv_SdtSDTCupon_Cupon_Selectimg_gxi() {
        return this.f12555p;
    }

    public String getgxTv_SdtSDTCupon_Cupon_Upc() {
        return this.f12553n;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f12548i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12552m = "";
        this.f12540a = (byte) 1;
        this.f12549j = "";
        this.f12553n = "";
        this.f12550k = "";
        this.f12554o = "";
        this.f12551l = "";
        this.f12556q = "";
        this.f12555p = "";
        this.f12545f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12548i = false;
        this.f12545f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12544e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12545f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12543d = (short) 0;
                this.f12547h = false;
                if (d0.strcmp2(jVar.h0(), "numero")) {
                    this.f12552m = jVar.m0();
                    this.f12547h = true;
                    if (t02 > 0) {
                        this.f12543d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "leyendaCupon")) {
                    this.f12549j = jVar.m0();
                    this.f12547h = true;
                    if (t02 > 0) {
                        this.f12543d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "upc")) {
                    this.f12553n = jVar.m0();
                    this.f12547h = true;
                    if (t02 > 0) {
                        this.f12543d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "leyendapromocion")) {
                    this.f12550k = jVar.m0();
                    this.f12547h = true;
                    if (t02 > 0) {
                        this.f12543d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "cuponStatus")) {
                    this.f12541b = (short) getnumericvalue(jVar.m0());
                    this.f12547h = true;
                    if (t02 > 0) {
                        this.f12543d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "promoId")) {
                    this.f12554o = jVar.m0();
                    this.f12547h = true;
                    if (t02 > 0) {
                        this.f12543d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "cuponTipo")) {
                    this.f12542c = (short) getnumericvalue(jVar.m0());
                    this.f12547h = true;
                    if (t02 > 0) {
                        this.f12543d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "cuponJson")) {
                    this.f12551l = jVar.m0();
                    this.f12547h = true;
                    if (t02 > 0) {
                        this.f12543d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IsSelect")) {
                    this.f12546g = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f12547h = true;
                    if (t02 > 0) {
                        this.f12543d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SelectImg")) {
                    this.f12556q = jVar.m0();
                    this.f12547h = true;
                    if (t02 > 0) {
                        this.f12543d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SelectImg_GXI")) {
                    this.f12555p = jVar.m0();
                    this.f12547h = true;
                    if (t02 > 0) {
                        this.f12543d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12547h) {
                    this.f12543d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12544e = (short) (this.f12544e + 1);
                if (this.f12543d == 0 || this.f12548i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12545f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12544e * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("numero", d0.trim(this.f12552m));
        dVar.b("leyendaCupon", d0.trim(this.f12549j));
        dVar.b("upc", d0.trim(this.f12553n));
        dVar.b("leyendapromocion", d0.trim(this.f12550k));
        dVar.b("cuponStatus", d0.trim(d0.str(this.f12541b, 4, 0)));
        dVar.b("promoId", d0.trim(this.f12554o));
        dVar.b("cuponTipo", d0.trim(d0.str(this.f12542c, 4, 0)));
        dVar.b("cuponJson", d0.trim(this.f12551l));
        dVar.b("IsSelect", d0.trim(d0.booltostr(this.f12546g)));
        String str = this.f12556q;
        dVar.b("SelectImg", (str == null || str.length() != 0) ? d0.trim(this.f12556q) : h2.r.b(this.f12555p));
    }

    public void setgxTv_SdtSDTCupon_Cupon_Cuponjson(String str) {
        this.f12540a = (byte) 0;
        this.f12551l = str;
    }

    public void setgxTv_SdtSDTCupon_Cupon_Cuponstatus(short s10) {
        this.f12540a = (byte) 0;
        this.f12541b = s10;
    }

    public void setgxTv_SdtSDTCupon_Cupon_Cupontipo(short s10) {
        this.f12540a = (byte) 0;
        this.f12542c = s10;
    }

    public void setgxTv_SdtSDTCupon_Cupon_Isselect(boolean z10) {
        this.f12540a = (byte) 0;
        this.f12546g = z10;
    }

    public void setgxTv_SdtSDTCupon_Cupon_Leyendacupon(String str) {
        this.f12540a = (byte) 0;
        this.f12549j = str;
    }

    public void setgxTv_SdtSDTCupon_Cupon_Leyendapromocion(String str) {
        this.f12540a = (byte) 0;
        this.f12550k = str;
    }

    public void setgxTv_SdtSDTCupon_Cupon_Numero(String str) {
        this.f12540a = (byte) 0;
        this.f12552m = str;
    }

    public void setgxTv_SdtSDTCupon_Cupon_Promoid(String str) {
        this.f12540a = (byte) 0;
        this.f12554o = str;
    }

    public void setgxTv_SdtSDTCupon_Cupon_Selectimg(String str) {
        this.f12540a = (byte) 0;
        this.f12556q = str;
    }

    public void setgxTv_SdtSDTCupon_Cupon_Selectimg_gxi(String str) {
        this.f12540a = (byte) 0;
        this.f12555p = str;
    }

    public void setgxTv_SdtSDTCupon_Cupon_Upc(String str) {
        this.f12540a = (byte) 0;
        this.f12553n = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTCupon.Cupon";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("numero", this.f12552m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("leyendaCupon", this.f12549j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("upc", this.f12553n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("leyendapromocion", this.f12550k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("cuponStatus", d0.trim(d0.str(this.f12541b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("promoId", this.f12554o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("cuponTipo", d0.trim(d0.str(this.f12542c, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("cuponJson", this.f12551l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IsSelect", d0.booltostr(this.f12546g));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SelectImg", this.f12556q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SelectImg_GXI", this.f12555p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTCupon_Cupon(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTCupon_Cupon");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTCupon_Cupon(u0 u0Var) {
        super(u0Var, "SdtSDTCupon_Cupon");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("numero", this.f12552m, false, false);
        AddObjectProperty("leyendaCupon", this.f12549j, false, false);
        AddObjectProperty("upc", this.f12553n, false, false);
        AddObjectProperty("leyendapromocion", this.f12550k, false, false);
        AddObjectProperty("cuponStatus", Short.valueOf(this.f12541b), false, false);
        AddObjectProperty("promoId", this.f12554o, false, false);
        AddObjectProperty("cuponTipo", Short.valueOf(this.f12542c), false, false);
        AddObjectProperty("cuponJson", this.f12551l, false, false);
        AddObjectProperty("IsSelect", Boolean.valueOf(this.f12546g), false, false);
        AddObjectProperty("SelectImg", this.f12556q, false, false);
        AddObjectProperty("SelectImg_GXI", this.f12555p, false, false);
    }
}
