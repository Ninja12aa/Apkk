package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSdtConsultaMSI_SdtConsultaMSIItem extends com.genexus.xml.c {

    /* renamed from: o, reason: collision with root package name */
    private static HashMap f15128o = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15129a;

    /* renamed from: b, reason: collision with root package name */
    protected short f15130b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15131c;

    /* renamed from: d, reason: collision with root package name */
    protected long f15132d;

    /* renamed from: e, reason: collision with root package name */
    protected long f15133e;

    /* renamed from: f, reason: collision with root package name */
    protected long f15134f;

    /* renamed from: g, reason: collision with root package name */
    protected String f15135g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f15136h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f15137i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f15138j;

    /* renamed from: k, reason: collision with root package name */
    protected String f15139k;

    /* renamed from: l, reason: collision with root package name */
    protected String f15140l;

    /* renamed from: m, reason: collision with root package name */
    protected String f15141m;

    /* renamed from: n, reason: collision with root package name */
    protected String f15142n;

    public SdtSdtConsultaMSI_SdtConsultaMSIItem() {
        this(new u0(SdtSdtConsultaMSI_SdtConsultaMSIItem.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planmsiid(dVar.k("planMsiId"));
        setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planmes(d0.lval(dVar.k("planMes")));
        setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planid(d0.lval(dVar.k("planId")));
        setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Plandes(dVar.k("planDes"));
        setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planimage(dVar.k("planImage"));
        setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planseleccion(d0.boolval(dVar.k("planSeleccion")));
        setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Idbanco(d0.lval(dVar.k("idBanco")));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15128o.get(str);
    }

    public long getgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Idbanco() {
        return this.f15134f;
    }

    public String getgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Plandes() {
        return this.f15140l;
    }

    public long getgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planid() {
        return this.f15133e;
    }

    @k0
    public String getgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planimage() {
        return this.f15142n;
    }

    public String getgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planimage_gxi() {
        return this.f15141m;
    }

    public long getgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planmes() {
        return this.f15132d;
    }

    public String getgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planmsiid() {
        return this.f15139k;
    }

    public boolean getgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planseleccion() {
        return this.f15136h;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f15138j = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15139k = "";
        this.f15129a = (byte) 1;
        this.f15140l = "";
        this.f15142n = "";
        this.f15141m = "";
        this.f15135g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15138j = false;
        this.f15135g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15131c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15135g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15130b = (short) 0;
                this.f15137i = false;
                if (d0.strcmp2(jVar.h0(), "planMsiId")) {
                    this.f15139k = jVar.m0();
                    this.f15137i = true;
                    if (t02 > 0) {
                        this.f15130b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "planMes")) {
                    this.f15132d = getnumericvalue(jVar.m0());
                    this.f15137i = true;
                    if (t02 > 0) {
                        this.f15130b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "planId")) {
                    this.f15133e = getnumericvalue(jVar.m0());
                    this.f15137i = true;
                    if (t02 > 0) {
                        this.f15130b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "planDes")) {
                    this.f15140l = jVar.m0();
                    this.f15137i = true;
                    if (t02 > 0) {
                        this.f15130b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "planImage")) {
                    this.f15142n = jVar.m0();
                    this.f15137i = true;
                    if (t02 > 0) {
                        this.f15130b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "planImage_GXI")) {
                    this.f15141m = jVar.m0();
                    this.f15137i = true;
                    if (t02 > 0) {
                        this.f15130b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "planSeleccion")) {
                    this.f15136h = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f15137i = true;
                    if (t02 > 0) {
                        this.f15130b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "idBanco")) {
                    this.f15134f = getnumericvalue(jVar.m0());
                    this.f15137i = true;
                    if (t02 > 0) {
                        this.f15130b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15137i) {
                    this.f15130b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15131c = (short) (this.f15131c + 1);
                if (this.f15130b == 0 || this.f15138j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15135g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15131c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("planMsiId", d0.trim(this.f15139k));
        dVar.b("planMes", d0.trim(d0.str(this.f15132d, 10, 0)));
        dVar.b("planId", d0.trim(d0.str(this.f15133e, 10, 0)));
        dVar.b("planDes", d0.trim(this.f15140l));
        String str = this.f15142n;
        dVar.b("planImage", (str == null || str.length() != 0) ? d0.trim(this.f15142n) : h2.r.b(this.f15141m));
        dVar.b("planSeleccion", d0.trim(d0.booltostr(this.f15136h)));
        dVar.b("idBanco", d0.trim(d0.str(this.f15134f, 10, 0)));
    }

    public void setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Idbanco(long j10) {
        this.f15129a = (byte) 0;
        this.f15134f = j10;
    }

    public void setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Plandes(String str) {
        this.f15129a = (byte) 0;
        this.f15140l = str;
    }

    public void setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planid(long j10) {
        this.f15129a = (byte) 0;
        this.f15133e = j10;
    }

    public void setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planimage(String str) {
        this.f15129a = (byte) 0;
        this.f15142n = str;
    }

    public void setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planimage_gxi(String str) {
        this.f15129a = (byte) 0;
        this.f15141m = str;
    }

    public void setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planmes(long j10) {
        this.f15129a = (byte) 0;
        this.f15132d = j10;
    }

    public void setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planmsiid(String str) {
        this.f15129a = (byte) 0;
        this.f15139k = str;
    }

    public void setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planseleccion(boolean z10) {
        this.f15129a = (byte) 0;
        this.f15136h = z10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SdtConsultaMSI.SdtConsultaMSIItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("planMsiId", this.f15139k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("planMes", d0.trim(d0.str(this.f15132d, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("planId", d0.trim(d0.str(this.f15133e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("planDes", this.f15140l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("planImage", this.f15142n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("planImage_GXI", this.f15141m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("planSeleccion", d0.booltostr(this.f15136h));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("idBanco", d0.trim(d0.str(this.f15134f, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSdtConsultaMSI_SdtConsultaMSIItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSdtConsultaMSI_SdtConsultaMSIItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSdtConsultaMSI_SdtConsultaMSIItem(u0 u0Var) {
        super(u0Var, "SdtSdtConsultaMSI_SdtConsultaMSIItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("planMsiId", this.f15139k, false, false);
        AddObjectProperty("planMes", Long.valueOf(this.f15132d), false, false);
        AddObjectProperty("planId", Long.valueOf(this.f15133e), false, false);
        AddObjectProperty("planDes", this.f15140l, false, false);
        AddObjectProperty("planImage", this.f15142n, false, false);
        AddObjectProperty("planImage_GXI", this.f15141m, false, false);
        AddObjectProperty("planSeleccion", Boolean.valueOf(this.f15136h), false, false);
        AddObjectProperty("idBanco", Long.valueOf(this.f15134f), false, false);
    }
}
