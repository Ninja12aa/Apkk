package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTConsultaMSIBancos_listaBancosVOItem extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f12465k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12466a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f12467b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12468c;

    /* renamed from: d, reason: collision with root package name */
    protected short f12469d;

    /* renamed from: e, reason: collision with root package name */
    protected long f12470e;

    /* renamed from: f, reason: collision with root package name */
    protected String f12471f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f12472g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f12473h;

    /* renamed from: i, reason: collision with root package name */
    protected String f12474i;

    /* renamed from: j, reason: collision with root package name */
    protected h2.p f12475j;

    public SdtSDTConsultaMSIBancos_listaBancosVOItem() {
        this(new u0(SdtSDTConsultaMSIBancos_listaBancosVOItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12465k.get(str);
    }

    public long getgxTv_SdtSDTConsultaMSIBancos_listaBancosVOItem_Idbanco() {
        return this.f12470e;
    }

    public h2.p getgxTv_SdtSDTConsultaMSIBancos_listaBancosVOItem_Listaplanesvo() {
        if (this.f12475j == null) {
            this.f12475j = new h2.p(SdtSDTConsultaMSIBancos_listaBancosVOItem_listaPlanesVOItem.class, "SDTConsultaMSIBancos.listaBancosVOItem.listaPlanesVOItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f12467b = (byte) 0;
        this.f12466a = (byte) 0;
        return this.f12475j;
    }

    public boolean getgxTv_SdtSDTConsultaMSIBancos_listaBancosVOItem_Listaplanesvo_IsNull() {
        return this.f12475j == null;
    }

    public byte getgxTv_SdtSDTConsultaMSIBancos_listaBancosVOItem_Listaplanesvo_N() {
        return this.f12467b;
    }

    public String getgxTv_SdtSDTConsultaMSIBancos_listaBancosVOItem_Nombre() {
        return this.f12474i;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f12473h = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12474i = "";
        this.f12466a = (byte) 1;
        this.f12467b = (byte) 1;
        this.f12471f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12473h = false;
        this.f12471f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12469d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12471f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12468c = (short) 0;
                this.f12472g = false;
                if (d0.strcmp2(jVar.h0(), "nombre")) {
                    this.f12474i = jVar.m0();
                    this.f12472g = true;
                    if (t02 > 0) {
                        this.f12468c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "idBanco")) {
                    this.f12470e = getnumericvalue(jVar.m0());
                    this.f12472g = true;
                    if (t02 > 0) {
                        this.f12468c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "listaPlanesVO")) {
                    if (this.f12475j == null) {
                        this.f12475j = new h2.p(SdtSDTConsultaMSIBancos_listaBancosVOItem_listaPlanesVOItem.class, "SDTConsultaMSIBancos.listaBancosVOItem.listaPlanesVOItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f12475j.T(jVar, "listaPlanesVO", "listaPlanesVOItem");
                    }
                    this.f12472g = true;
                    if (t02 > 0) {
                        this.f12468c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "listaPlanesVO")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f12472g) {
                    this.f12468c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12469d = (short) (this.f12469d + 1);
                if (this.f12468c == 0 || this.f12473h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12471f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12469d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTConsultaMSIBancos_listaBancosVOItem_Idbanco(long j10) {
        this.f12466a = (byte) 0;
        this.f12470e = j10;
    }

    public void setgxTv_SdtSDTConsultaMSIBancos_listaBancosVOItem_Listaplanesvo(h2.p pVar) {
        this.f12467b = (byte) 0;
        this.f12466a = (byte) 0;
        this.f12475j = pVar;
    }

    public void setgxTv_SdtSDTConsultaMSIBancos_listaBancosVOItem_Listaplanesvo_SetNull() {
        this.f12467b = (byte) 1;
        this.f12475j = null;
    }

    public void setgxTv_SdtSDTConsultaMSIBancos_listaBancosVOItem_Nombre(String str) {
        this.f12466a = (byte) 0;
        this.f12474i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTConsultaMSIBancos.listaBancosVOItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("nombre", this.f12474i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("idBanco", d0.trim(d0.str(this.f12470e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f12475j != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f12475j.f0(kVar, "listaPlanesVO", str3, "listaPlanesVOItem", str3);
        }
        kVar.t();
    }

    public SdtSDTConsultaMSIBancos_listaBancosVOItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTConsultaMSIBancos_listaBancosVOItem");
        this.f12475j = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTConsultaMSIBancos_listaBancosVOItem(u0 u0Var) {
        super(u0Var, "SdtSDTConsultaMSIBancos_listaBancosVOItem");
        this.f12475j = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("nombre", this.f12474i, false, false);
        AddObjectProperty("idBanco", Long.valueOf(this.f12470e), false, false);
        h2.p pVar = this.f12475j;
        if (pVar != null) {
            AddObjectProperty("listaPlanesVO", pVar, false, false);
        }
    }
}
