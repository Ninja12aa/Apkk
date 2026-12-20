package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsdt_Propiedad_sdt_PropiedadItem extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f16643j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16644a;

    /* renamed from: b, reason: collision with root package name */
    protected short f16645b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16646c;

    /* renamed from: d, reason: collision with root package name */
    protected String f16647d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f16648e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f16649f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f16650g;

    /* renamed from: h, reason: collision with root package name */
    protected String f16651h;

    /* renamed from: i, reason: collision with root package name */
    protected String f16652i;

    public Sdtsdt_Propiedad_sdt_PropiedadItem() {
        this(new u0(Sdtsdt_Propiedad_sdt_PropiedadItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16643j.get(str);
    }

    public String getgxTv_Sdtsdt_Propiedad_sdt_PropiedadItem_Id_propiedad() {
        return this.f16652i;
    }

    public String getgxTv_Sdtsdt_Propiedad_sdt_PropiedadItem_Valor() {
        return this.f16651h;
    }

    public boolean getgxTv_Sdtsdt_Propiedad_sdt_PropiedadItem_Valorbool() {
        return this.f16648e;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16652i = "";
        this.f16644a = (byte) 1;
        this.f16651h = "";
        this.f16647d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16650g = false;
        this.f16647d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16646c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16647d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16645b = (short) 0;
                this.f16649f = false;
                if (d0.strcmp2(jVar.h0(), "ID_PROPIEDAD")) {
                    this.f16652i = jVar.m0();
                    this.f16649f = true;
                    if (t02 > 0) {
                        this.f16645b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "VALOR")) {
                    this.f16651h = jVar.m0();
                    this.f16649f = true;
                    if (t02 > 0) {
                        this.f16645b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "VALORBool")) {
                    this.f16648e = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f16649f = true;
                    if (t02 > 0) {
                        this.f16645b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16649f) {
                    this.f16645b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16646c = (short) (this.f16646c + 1);
                if (this.f16645b == 0 || this.f16650g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16647d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16646c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("ID_PROPIEDAD", d0.trim(this.f16652i));
        dVar.b("VALOR", d0.trim(this.f16651h));
        dVar.b("VALORBool", d0.trim(d0.booltostr(this.f16648e)));
    }

    public void setgxTv_Sdtsdt_Propiedad_sdt_PropiedadItem_Id_propiedad(String str) {
        this.f16644a = (byte) 0;
        this.f16652i = str;
    }

    public void setgxTv_Sdtsdt_Propiedad_sdt_PropiedadItem_Valor(String str) {
        this.f16644a = (byte) 0;
        this.f16651h = str;
    }

    public void setgxTv_Sdtsdt_Propiedad_sdt_PropiedadItem_Valorbool(boolean z10) {
        this.f16644a = (byte) 0;
        this.f16648e = z10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdt_Propiedad.sdt_PropiedadItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("ID_PROPIEDAD", this.f16652i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("VALOR", this.f16651h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("VALORBool", d0.booltostr(this.f16648e));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public Sdtsdt_Propiedad_sdt_PropiedadItem(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsdt_Propiedad_sdt_PropiedadItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public Sdtsdt_Propiedad_sdt_PropiedadItem(u0 u0Var) {
        super(u0Var, "Sdtsdt_Propiedad_sdt_PropiedadItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("ID_PROPIEDAD", this.f16652i, false, false);
        AddObjectProperty("VALOR", this.f16651h, false, false);
        AddObjectProperty("VALORBool", Boolean.valueOf(this.f16648e), false, false);
    }
}
