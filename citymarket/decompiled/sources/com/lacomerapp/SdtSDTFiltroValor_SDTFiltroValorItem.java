package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTFiltroValor_SDTFiltroValorItem extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f12808k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12809a;

    /* renamed from: b, reason: collision with root package name */
    protected short f12810b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12811c;

    /* renamed from: d, reason: collision with root package name */
    protected long f12812d;

    /* renamed from: e, reason: collision with root package name */
    protected String f12813e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f12814f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f12815g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f12816h;

    /* renamed from: i, reason: collision with root package name */
    protected String f12817i;

    /* renamed from: j, reason: collision with root package name */
    protected String f12818j;

    public SdtSDTFiltroValor_SDTFiltroValorItem() {
        this(new u0(SdtSDTFiltroValor_SDTFiltroValorItem.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtSDTFiltroValor_SDTFiltroValorItem_Valorid(dVar.k("ValorId"));
        setgxTv_SdtSDTFiltroValor_SDTFiltroValorItem_Valorseleccion(d0.boolval(dVar.k("ValorSeleccion")));
        setgxTv_SdtSDTFiltroValor_SDTFiltroValorItem_Atid(dVar.k("AtId"));
        setgxTv_SdtSDTFiltroValor_SDTFiltroValorItem_Numart(d0.lval(dVar.k("NumArt")));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12808k.get(str);
    }

    public String getgxTv_SdtSDTFiltroValor_SDTFiltroValorItem_Atid() {
        return this.f12818j;
    }

    public long getgxTv_SdtSDTFiltroValor_SDTFiltroValorItem_Numart() {
        return this.f12812d;
    }

    public String getgxTv_SdtSDTFiltroValor_SDTFiltroValorItem_Valorid() {
        return this.f12817i;
    }

    public boolean getgxTv_SdtSDTFiltroValor_SDTFiltroValorItem_Valorseleccion() {
        return this.f12814f;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f12816h = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12817i = "";
        this.f12809a = (byte) 1;
        this.f12818j = "";
        this.f12813e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12816h = false;
        this.f12813e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12811c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12813e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12810b = (short) 0;
                this.f12815g = false;
                if (d0.strcmp2(jVar.h0(), "ValorId")) {
                    this.f12817i = jVar.m0();
                    this.f12815g = true;
                    if (t02 > 0) {
                        this.f12810b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ValorSeleccion")) {
                    this.f12814f = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f12815g = true;
                    if (t02 > 0) {
                        this.f12810b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AtId")) {
                    this.f12818j = jVar.m0();
                    this.f12815g = true;
                    if (t02 > 0) {
                        this.f12810b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "NumArt")) {
                    this.f12812d = getnumericvalue(jVar.m0());
                    this.f12815g = true;
                    if (t02 > 0) {
                        this.f12810b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12815g) {
                    this.f12810b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12811c = (short) (this.f12811c + 1);
                if (this.f12810b == 0 || this.f12816h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12813e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12811c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("ValorId", d0.trim(this.f12817i));
        dVar.b("ValorSeleccion", d0.trim(d0.booltostr(this.f12814f)));
        dVar.b("AtId", d0.trim(this.f12818j));
        dVar.b("NumArt", d0.trim(d0.str(this.f12812d, 10, 0)));
    }

    public void setgxTv_SdtSDTFiltroValor_SDTFiltroValorItem_Atid(String str) {
        this.f12809a = (byte) 0;
        this.f12818j = str;
    }

    public void setgxTv_SdtSDTFiltroValor_SDTFiltroValorItem_Numart(long j10) {
        this.f12809a = (byte) 0;
        this.f12812d = j10;
    }

    public void setgxTv_SdtSDTFiltroValor_SDTFiltroValorItem_Valorid(String str) {
        this.f12809a = (byte) 0;
        this.f12817i = str;
    }

    public void setgxTv_SdtSDTFiltroValor_SDTFiltroValorItem_Valorseleccion(boolean z10) {
        this.f12809a = (byte) 0;
        this.f12814f = z10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTFiltroValor.SDTFiltroValorItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("ValorId", this.f12817i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ValorSeleccion", d0.booltostr(this.f12814f));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("AtId", this.f12818j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("NumArt", d0.trim(d0.str(this.f12812d, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTFiltroValor_SDTFiltroValorItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTFiltroValor_SDTFiltroValorItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTFiltroValor_SDTFiltroValorItem(u0 u0Var) {
        super(u0Var, "SdtSDTFiltroValor_SDTFiltroValorItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("ValorId", this.f12817i, false, false);
        AddObjectProperty("ValorSeleccion", Boolean.valueOf(this.f12814f), false, false);
        AddObjectProperty("AtId", this.f12818j, false, false);
        AddObjectProperty("NumArt", Long.valueOf(this.f12812d), false, false);
    }
}
