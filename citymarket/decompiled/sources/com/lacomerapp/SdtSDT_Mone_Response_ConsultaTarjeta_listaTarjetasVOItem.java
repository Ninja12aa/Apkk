package com.lacomerapp;

import com.google.android.gms.common.Scopes;
import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDT_Mone_Response_ConsultaTarjeta_listaTarjetasVOItem extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f14358j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f14359a;

    /* renamed from: b, reason: collision with root package name */
    protected short f14360b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14361c;

    /* renamed from: d, reason: collision with root package name */
    protected BigDecimal f14362d;

    /* renamed from: e, reason: collision with root package name */
    protected String f14363e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f14364f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f14365g;

    /* renamed from: h, reason: collision with root package name */
    protected String f14366h;

    /* renamed from: i, reason: collision with root package name */
    protected String f14367i;

    public SdtSDT_Mone_Response_ConsultaTarjeta_listaTarjetasVOItem() {
        this(new u0(SdtSDT_Mone_Response_ConsultaTarjeta_listaTarjetasVOItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f14358j.get(str);
    }

    public String getgxTv_SdtSDT_Mone_Response_ConsultaTarjeta_listaTarjetasVOItem_Clietarjeta() {
        return this.f14366h;
    }

    public String getgxTv_SdtSDT_Mone_Response_ConsultaTarjeta_listaTarjetasVOItem_Email() {
        return this.f14367i;
    }

    public BigDecimal getgxTv_SdtSDT_Mone_Response_ConsultaTarjeta_listaTarjetasVOItem_Tipotarjeta() {
        return this.f14362d;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14366h = "";
        this.f14359a = (byte) 1;
        this.f14367i = "";
        this.f14362d = h2.k.f28513a;
        this.f14363e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14365g = false;
        this.f14363e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14361c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14363e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14360b = (short) 0;
                this.f14364f = false;
                if (d0.strcmp2(jVar.h0(), "clieTarjeta")) {
                    this.f14366h = jVar.m0();
                    this.f14364f = true;
                    if (t02 > 0) {
                        this.f14360b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), Scopes.EMAIL)) {
                    this.f14367i = jVar.m0();
                    this.f14364f = true;
                    if (t02 > 0) {
                        this.f14360b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipoTarjeta")) {
                    this.f14362d = h2.k.f(jVar.m0());
                    this.f14364f = true;
                    if (t02 > 0) {
                        this.f14360b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14364f) {
                    this.f14360b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14361c = (short) (this.f14361c + 1);
                if (this.f14360b == 0 || this.f14365g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14363e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14361c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDT_Mone_Response_ConsultaTarjeta_listaTarjetasVOItem_Clietarjeta(String str) {
        this.f14359a = (byte) 0;
        this.f14366h = str;
    }

    public void setgxTv_SdtSDT_Mone_Response_ConsultaTarjeta_listaTarjetasVOItem_Email(String str) {
        this.f14359a = (byte) 0;
        this.f14367i = str;
    }

    public void setgxTv_SdtSDT_Mone_Response_ConsultaTarjeta_listaTarjetasVOItem_Tipotarjeta(BigDecimal bigDecimal) {
        this.f14359a = (byte) 0;
        this.f14362d = bigDecimal;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDT_Mone_Response_ConsultaTarjeta.listaTarjetasVOItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("clieTarjeta", this.f14366h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s(Scopes.EMAIL, this.f14367i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipoTarjeta", d0.trim(d0.strNoRound(this.f14362d, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDT_Mone_Response_ConsultaTarjeta_listaTarjetasVOItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDT_Mone_Response_ConsultaTarjeta_listaTarjetasVOItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDT_Mone_Response_ConsultaTarjeta_listaTarjetasVOItem(u0 u0Var) {
        super(u0Var, "SdtSDT_Mone_Response_ConsultaTarjeta_listaTarjetasVOItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("clieTarjeta", this.f14366h, false, false);
        AddObjectProperty(Scopes.EMAIL, this.f14367i, false, false);
        AddObjectProperty("tipoTarjeta", this.f14362d, false, false);
    }
}
