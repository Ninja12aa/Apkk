package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTPromociones_promoLealtadItem extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f13426i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13427a;

    /* renamed from: b, reason: collision with root package name */
    protected short f13428b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13429c;

    /* renamed from: d, reason: collision with root package name */
    protected short f13430d;

    /* renamed from: e, reason: collision with root package name */
    protected String f13431e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f13432f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f13433g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f13434h;

    public SdtSDTPromociones_promoLealtadItem() {
        this(new u0(SdtSDTPromociones_promoLealtadItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13426i.get(str);
    }

    public boolean getgxTv_SdtSDTPromociones_promoLealtadItem_Banderalealtad() {
        return this.f13432f;
    }

    public short getgxTv_SdtSDTPromociones_promoLealtadItem_Tipolealtad() {
        return this.f13428b;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f13434h = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13427a = (byte) 1;
        this.f13431e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13434h = false;
        this.f13431e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13430d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13431e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13429c = (short) 0;
                this.f13433g = false;
                if (d0.strcmp2(jVar.h0(), "banderaLealtad")) {
                    this.f13432f = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f13433g = true;
                    if (t02 > 0) {
                        this.f13429c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipoLealtad")) {
                    this.f13428b = (short) getnumericvalue(jVar.m0());
                    this.f13433g = true;
                    if (t02 > 0) {
                        this.f13429c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13433g) {
                    this.f13429c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13430d = (short) (this.f13430d + 1);
                if (this.f13429c == 0 || this.f13434h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13431e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13430d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTPromociones_promoLealtadItem_Banderalealtad(boolean z10) {
        this.f13427a = (byte) 0;
        this.f13432f = z10;
    }

    public void setgxTv_SdtSDTPromociones_promoLealtadItem_Tipolealtad(short s10) {
        this.f13427a = (byte) 0;
        this.f13428b = s10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTPromociones.promoLealtadItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("banderaLealtad", d0.booltostr(this.f13432f));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipoLealtad", d0.trim(d0.str(this.f13428b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTPromociones_promoLealtadItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTPromociones_promoLealtadItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTPromociones_promoLealtadItem(u0 u0Var) {
        super(u0Var, "SdtSDTPromociones_promoLealtadItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("banderaLealtad", Boolean.valueOf(this.f13432f), false, false);
        AddObjectProperty("tipoLealtad", Short.valueOf(this.f13428b), false, false);
    }
}
