package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtPagoBanderasOff extends com.genexus.xml.c {

    /* renamed from: p, reason: collision with root package name */
    private static HashMap f9823p = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f9824a;

    /* renamed from: b, reason: collision with root package name */
    protected short f9825b;

    /* renamed from: c, reason: collision with root package name */
    protected short f9826c;

    /* renamed from: d, reason: collision with root package name */
    protected String f9827d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f9828e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f9829f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f9830g;

    /* renamed from: h, reason: collision with root package name */
    protected String f9831h;

    /* renamed from: i, reason: collision with root package name */
    protected String f9832i;

    /* renamed from: j, reason: collision with root package name */
    protected String f9833j;

    /* renamed from: k, reason: collision with root package name */
    protected String f9834k;

    /* renamed from: l, reason: collision with root package name */
    protected String f9835l;

    /* renamed from: m, reason: collision with root package name */
    protected String f9836m;

    /* renamed from: n, reason: collision with root package name */
    protected String f9837n;

    /* renamed from: o, reason: collision with root package name */
    protected String f9838o;

    public SdtPagoBanderasOff() {
        this(new u0(SdtPagoBanderasOff.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f9823p.get(str);
    }

    public String getgxTv_SdtPagoBanderasOff_Mnayudaimgurl() {
        return this.f9831h;
    }

    public boolean getgxTv_SdtPagoBanderasOff_Mostrarmonedero() {
        return this.f9828e;
    }

    public String getgxTv_SdtPagoBanderasOff_Msg_bloq_cupon() {
        return this.f9834k;
    }

    public String getgxTv_SdtPagoBanderasOff_Oculta_cupon_vesp() {
        return this.f9833j;
    }

    public String getgxTv_SdtPagoBanderasOff_Pagocombi_msg1() {
        return this.f9835l;
    }

    public String getgxTv_SdtPagoBanderasOff_Pagocombi_msg2() {
        return this.f9836m;
    }

    public String getgxTv_SdtPagoBanderasOff_Pagocombi_msg3() {
        return this.f9837n;
    }

    public String getgxTv_SdtPagoBanderasOff_Pagocombi_par1() {
        return this.f9838o;
    }

    public String getgxTv_SdtPagoBanderasOff_Ventaespecial() {
        return this.f9832i;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f9831h = "";
        this.f9824a = (byte) 1;
        this.f9832i = "";
        this.f9833j = "";
        this.f9834k = "";
        this.f9835l = "";
        this.f9836m = "";
        this.f9837n = "";
        this.f9838o = "";
        this.f9827d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f9830g = false;
        this.f9827d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f9826c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f9827d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f9825b = (short) 0;
                this.f9829f = false;
                if (d0.strcmp2(jVar.h0(), "MNAyudaImgUrl")) {
                    this.f9831h = jVar.m0();
                    this.f9829f = true;
                    if (t02 > 0) {
                        this.f9825b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "MostrarMonedero")) {
                    this.f9828e = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9829f = true;
                    if (t02 > 0) {
                        this.f9825b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "VentaEspecial")) {
                    this.f9832i = jVar.m0();
                    this.f9829f = true;
                    if (t02 > 0) {
                        this.f9825b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "OCULTA_CUPON_VESP")) {
                    this.f9833j = jVar.m0();
                    this.f9829f = true;
                    if (t02 > 0) {
                        this.f9825b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "MSG_BLOQ_CUPON")) {
                    this.f9834k = jVar.m0();
                    this.f9829f = true;
                    if (t02 > 0) {
                        this.f9825b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PAGOCOMBI_MSG1")) {
                    this.f9835l = jVar.m0();
                    this.f9829f = true;
                    if (t02 > 0) {
                        this.f9825b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PAGOCOMBI_MSG2")) {
                    this.f9836m = jVar.m0();
                    this.f9829f = true;
                    if (t02 > 0) {
                        this.f9825b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PAGOCOMBI_MSG3")) {
                    this.f9837n = jVar.m0();
                    this.f9829f = true;
                    if (t02 > 0) {
                        this.f9825b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PAGOCOMBI_PAR1")) {
                    this.f9838o = jVar.m0();
                    this.f9829f = true;
                    if (t02 > 0) {
                        this.f9825b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f9829f) {
                    this.f9825b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f9826c = (short) (this.f9826c + 1);
                if (this.f9825b == 0 || this.f9830g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f9827d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f9826c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("MNAyudaImgUrl", d0.trim(this.f9831h));
        dVar.b("MostrarMonedero", d0.trim(d0.booltostr(this.f9828e)));
        dVar.b("VentaEspecial", d0.trim(this.f9832i));
        dVar.b("OCULTA_CUPON_VESP", d0.trim(this.f9833j));
        dVar.b("MSG_BLOQ_CUPON", d0.trim(this.f9834k));
        dVar.b("PAGOCOMBI_MSG1", d0.trim(this.f9835l));
        dVar.b("PAGOCOMBI_MSG2", d0.trim(this.f9836m));
        dVar.b("PAGOCOMBI_MSG3", d0.trim(this.f9837n));
        dVar.b("PAGOCOMBI_PAR1", d0.trim(this.f9838o));
    }

    public void setgxTv_SdtPagoBanderasOff_Mnayudaimgurl(String str) {
        this.f9824a = (byte) 0;
        this.f9831h = str;
    }

    public void setgxTv_SdtPagoBanderasOff_Mostrarmonedero(boolean z10) {
        this.f9824a = (byte) 0;
        this.f9828e = z10;
    }

    public void setgxTv_SdtPagoBanderasOff_Msg_bloq_cupon(String str) {
        this.f9824a = (byte) 0;
        this.f9834k = str;
    }

    public void setgxTv_SdtPagoBanderasOff_Oculta_cupon_vesp(String str) {
        this.f9824a = (byte) 0;
        this.f9833j = str;
    }

    public void setgxTv_SdtPagoBanderasOff_Pagocombi_msg1(String str) {
        this.f9824a = (byte) 0;
        this.f9835l = str;
    }

    public void setgxTv_SdtPagoBanderasOff_Pagocombi_msg2(String str) {
        this.f9824a = (byte) 0;
        this.f9836m = str;
    }

    public void setgxTv_SdtPagoBanderasOff_Pagocombi_msg3(String str) {
        this.f9824a = (byte) 0;
        this.f9837n = str;
    }

    public void setgxTv_SdtPagoBanderasOff_Pagocombi_par1(String str) {
        this.f9824a = (byte) 0;
        this.f9838o = str;
    }

    public void setgxTv_SdtPagoBanderasOff_Ventaespecial(String str) {
        this.f9824a = (byte) 0;
        this.f9832i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "PagoBanderasOff";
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
        kVar.s("MNAyudaImgUrl", this.f9831h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("MostrarMonedero", d0.booltostr(this.f9828e));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("VentaEspecial", this.f9832i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("OCULTA_CUPON_VESP", this.f9833j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("MSG_BLOQ_CUPON", this.f9834k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PAGOCOMBI_MSG1", this.f9835l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PAGOCOMBI_MSG2", this.f9836m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PAGOCOMBI_MSG3", this.f9837n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PAGOCOMBI_PAR1", this.f9838o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtPagoBanderasOff(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtPagoBanderasOff");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtPagoBanderasOff(u0 u0Var) {
        super(u0Var, "SdtPagoBanderasOff");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("MNAyudaImgUrl", this.f9831h, false, false);
        AddObjectProperty("MostrarMonedero", Boolean.valueOf(this.f9828e), false, false);
        AddObjectProperty("VentaEspecial", this.f9832i, false, false);
        AddObjectProperty("OCULTA_CUPON_VESP", this.f9833j, false, false);
        AddObjectProperty("MSG_BLOQ_CUPON", this.f9834k, false, false);
        AddObjectProperty("PAGOCOMBI_MSG1", this.f9835l, false, false);
        AddObjectProperty("PAGOCOMBI_MSG2", this.f9836m, false, false);
        AddObjectProperty("PAGOCOMBI_MSG3", this.f9837n, false, false);
        AddObjectProperty("PAGOCOMBI_PAR1", this.f9838o, false, false);
    }
}
