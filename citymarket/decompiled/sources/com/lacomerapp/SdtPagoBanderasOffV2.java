package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtPagoBanderasOffV2 extends com.genexus.xml.c {

    /* renamed from: n, reason: collision with root package name */
    private static HashMap f9839n = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f9840a;

    /* renamed from: b, reason: collision with root package name */
    protected short f9841b;

    /* renamed from: c, reason: collision with root package name */
    protected short f9842c;

    /* renamed from: d, reason: collision with root package name */
    protected String f9843d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f9844e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f9845f;

    /* renamed from: g, reason: collision with root package name */
    protected String f9846g;

    /* renamed from: h, reason: collision with root package name */
    protected String f9847h;

    /* renamed from: i, reason: collision with root package name */
    protected String f9848i;

    /* renamed from: j, reason: collision with root package name */
    protected String f9849j;

    /* renamed from: k, reason: collision with root package name */
    protected String f9850k;

    /* renamed from: l, reason: collision with root package name */
    protected String f9851l;

    /* renamed from: m, reason: collision with root package name */
    protected String f9852m;

    public SdtPagoBanderasOffV2() {
        this(new u0(SdtPagoBanderasOffV2.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f9839n.get(str);
    }

    public String getgxTv_SdtPagoBanderasOffV2_Act_msg_elimcupon_salir() {
        return this.f9848i;
    }

    public String getgxTv_SdtPagoBanderasOffV2_Agregartarjetatexto() {
        return this.f9846g;
    }

    public String getgxTv_SdtPagoBanderasOffV2_Altabbvamensaje() {
        return this.f9849j;
    }

    public String getgxTv_SdtPagoBanderasOffV2_Mnprefijovalor() {
        return this.f9851l;
    }

    public String getgxTv_SdtPagoBanderasOffV2_Msg_cambia_formapag_cupon() {
        return this.f9852m;
    }

    public String getgxTv_SdtPagoBanderasOffV2_Msg_salirfp_elimina_cupon() {
        return this.f9847h;
    }

    public String getgxTv_SdtPagoBanderasOffV2_Pagobbvamensaje() {
        return this.f9850k;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f9846g = "";
        this.f9840a = (byte) 1;
        this.f9847h = "";
        this.f9848i = "";
        this.f9849j = "";
        this.f9850k = "";
        this.f9851l = "";
        this.f9852m = "";
        this.f9843d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f9845f = false;
        this.f9843d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f9842c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f9843d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f9841b = (short) 0;
                this.f9844e = false;
                if (d0.strcmp2(jVar.h0(), "AgregarTarjetaTexto")) {
                    this.f9846g = jVar.m0();
                    this.f9844e = true;
                    if (t02 > 0) {
                        this.f9841b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "MSG_SALIRFP_ELIMINA_CUPON")) {
                    this.f9847h = jVar.m0();
                    this.f9844e = true;
                    if (t02 > 0) {
                        this.f9841b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ACT_MSG_ELIMCUPON_SALIR")) {
                    this.f9848i = jVar.m0();
                    this.f9844e = true;
                    if (t02 > 0) {
                        this.f9841b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AltaBBVAMensaje")) {
                    this.f9849j = jVar.m0();
                    this.f9844e = true;
                    if (t02 > 0) {
                        this.f9841b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PagoBBVAMensaje")) {
                    this.f9850k = jVar.m0();
                    this.f9844e = true;
                    if (t02 > 0) {
                        this.f9841b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "MNPrefijoValor")) {
                    this.f9851l = jVar.m0();
                    this.f9844e = true;
                    if (t02 > 0) {
                        this.f9841b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "MSG_CAMBIA_FORMAPAG_CUPON")) {
                    this.f9852m = jVar.m0();
                    this.f9844e = true;
                    if (t02 > 0) {
                        this.f9841b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f9844e) {
                    this.f9841b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f9842c = (short) (this.f9842c + 1);
                if (this.f9841b == 0 || this.f9845f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f9843d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f9842c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("AgregarTarjetaTexto", d0.trim(this.f9846g));
        dVar.b("MSG_SALIRFP_ELIMINA_CUPON", d0.trim(this.f9847h));
        dVar.b("ACT_MSG_ELIMCUPON_SALIR", d0.trim(this.f9848i));
        dVar.b("AltaBBVAMensaje", d0.trim(this.f9849j));
        dVar.b("PagoBBVAMensaje", d0.trim(this.f9850k));
        dVar.b("MNPrefijoValor", d0.trim(this.f9851l));
        dVar.b("MSG_CAMBIA_FORMAPAG_CUPON", d0.trim(this.f9852m));
    }

    public void setgxTv_SdtPagoBanderasOffV2_Act_msg_elimcupon_salir(String str) {
        this.f9840a = (byte) 0;
        this.f9848i = str;
    }

    public void setgxTv_SdtPagoBanderasOffV2_Agregartarjetatexto(String str) {
        this.f9840a = (byte) 0;
        this.f9846g = str;
    }

    public void setgxTv_SdtPagoBanderasOffV2_Altabbvamensaje(String str) {
        this.f9840a = (byte) 0;
        this.f9849j = str;
    }

    public void setgxTv_SdtPagoBanderasOffV2_Mnprefijovalor(String str) {
        this.f9840a = (byte) 0;
        this.f9851l = str;
    }

    public void setgxTv_SdtPagoBanderasOffV2_Msg_cambia_formapag_cupon(String str) {
        this.f9840a = (byte) 0;
        this.f9852m = str;
    }

    public void setgxTv_SdtPagoBanderasOffV2_Msg_salirfp_elimina_cupon(String str) {
        this.f9840a = (byte) 0;
        this.f9847h = str;
    }

    public void setgxTv_SdtPagoBanderasOffV2_Pagobbvamensaje(String str) {
        this.f9840a = (byte) 0;
        this.f9850k = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "PagoBanderasOffV2";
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
        kVar.s("AgregarTarjetaTexto", this.f9846g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("MSG_SALIRFP_ELIMINA_CUPON", this.f9847h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ACT_MSG_ELIMCUPON_SALIR", this.f9848i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("AltaBBVAMensaje", this.f9849j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PagoBBVAMensaje", this.f9850k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("MNPrefijoValor", this.f9851l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("MSG_CAMBIA_FORMAPAG_CUPON", this.f9852m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtPagoBanderasOffV2(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtPagoBanderasOffV2");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtPagoBanderasOffV2(u0 u0Var) {
        super(u0Var, "SdtPagoBanderasOffV2");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("AgregarTarjetaTexto", this.f9846g, false, false);
        AddObjectProperty("MSG_SALIRFP_ELIMINA_CUPON", this.f9847h, false, false);
        AddObjectProperty("ACT_MSG_ELIMCUPON_SALIR", this.f9848i, false, false);
        AddObjectProperty("AltaBBVAMensaje", this.f9849j, false, false);
        AddObjectProperty("PagoBBVAMensaje", this.f9850k, false, false);
        AddObjectProperty("MNPrefijoValor", this.f9851l, false, false);
        AddObjectProperty("MSG_CAMBIA_FORMAPAG_CUPON", this.f9852m, false, false);
    }
}
