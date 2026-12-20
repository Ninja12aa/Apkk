package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTBack_Tc_Propiedad_Bool extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f12345i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12346a;

    /* renamed from: b, reason: collision with root package name */
    protected short f12347b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12348c;

    /* renamed from: d, reason: collision with root package name */
    protected String f12349d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f12350e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f12351f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f12352g;

    /* renamed from: h, reason: collision with root package name */
    protected String f12353h;

    public SdtSDTBack_Tc_Propiedad_Bool() {
        this(new u0(SdtSDTBack_Tc_Propiedad_Bool.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12345i.get(str);
    }

    public String getgxTv_SdtSDTBack_Tc_Propiedad_Bool_Id_propiedad() {
        return this.f12353h;
    }

    public boolean getgxTv_SdtSDTBack_Tc_Propiedad_Bool_Isbool() {
        return this.f12350e;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12353h = "";
        this.f12346a = (byte) 1;
        this.f12349d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12352g = false;
        this.f12349d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12348c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12349d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12347b = (short) 0;
                this.f12351f = false;
                if (d0.strcmp2(jVar.h0(), "ID_PROPIEDAD")) {
                    this.f12353h = jVar.m0();
                    this.f12351f = true;
                    if (t02 > 0) {
                        this.f12347b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "isBool")) {
                    this.f12350e = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f12351f = true;
                    if (t02 > 0) {
                        this.f12347b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12351f) {
                    this.f12347b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12348c = (short) (this.f12348c + 1);
                if (this.f12347b == 0 || this.f12352g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12349d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12348c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTBack_Tc_Propiedad_Bool_Id_propiedad(String str) {
        this.f12346a = (byte) 0;
        this.f12353h = str;
    }

    public void setgxTv_SdtSDTBack_Tc_Propiedad_Bool_Isbool(boolean z10) {
        this.f12346a = (byte) 0;
        this.f12350e = z10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTBack_Tc_Propiedad_Bool";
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
        kVar.s("ID_PROPIEDAD", this.f12353h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("isBool", d0.booltostr(this.f12350e));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTBack_Tc_Propiedad_Bool(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTBack_Tc_Propiedad_Bool");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTBack_Tc_Propiedad_Bool(u0 u0Var) {
        super(u0Var, "SdtSDTBack_Tc_Propiedad_Bool");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("ID_PROPIEDAD", this.f12353h, false, false);
        AddObjectProperty("isBool", Boolean.valueOf(this.f12350e), false, false);
    }
}
