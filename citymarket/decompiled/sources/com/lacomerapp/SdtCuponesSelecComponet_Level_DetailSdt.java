package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtCuponesSelecComponet_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: m, reason: collision with root package name */
    private static HashMap f9561m = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f9562a;

    /* renamed from: b, reason: collision with root package name */
    protected short f9563b;

    /* renamed from: c, reason: collision with root package name */
    protected short f9564c;

    /* renamed from: d, reason: collision with root package name */
    protected int f9565d;

    /* renamed from: e, reason: collision with root package name */
    protected long f9566e;

    /* renamed from: f, reason: collision with root package name */
    protected String f9567f;

    /* renamed from: g, reason: collision with root package name */
    protected String f9568g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f9569h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f9570i;

    /* renamed from: j, reason: collision with root package name */
    protected String f9571j;

    /* renamed from: k, reason: collision with root package name */
    protected String f9572k;

    /* renamed from: l, reason: collision with root package name */
    protected h2.p f9573l;

    public SdtCuponesSelecComponet_Level_DetailSdt() {
        this(new u0(SdtCuponesSelecComponet_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f9561m.get(str);
    }

    public String getgxTv_SdtCuponesSelecComponet_Level_DetailSdt_Barraticket() {
        return this.f9572k;
    }

    public String getgxTv_SdtCuponesSelecComponet_Level_DetailSdt_Fechaentrega() {
        return this.f9571j;
    }

    public String getgxTv_SdtCuponesSelecComponet_Level_DetailSdt_Gxprops_sdtcuponrequest() {
        return this.f9567f;
    }

    public long getgxTv_SdtCuponesSelecComponet_Level_DetailSdt_Pedidoid() {
        return this.f9566e;
    }

    public h2.p getgxTv_SdtCuponesSelecComponet_Level_DetailSdt_Sdtcuponrequest() {
        if (this.f9573l == null) {
            this.f9573l = new h2.p(SdtSDTCuponRequest_Cupon.class, "Cupon", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f9562a = (byte) 0;
        return this.f9573l;
    }

    public boolean getgxTv_SdtCuponesSelecComponet_Level_DetailSdt_Sdtcuponrequest_IsNull() {
        return this.f9573l == null;
    }

    public int getgxTv_SdtCuponesSelecComponet_Level_DetailSdt_Sucursalid() {
        return this.f9565d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f9570i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f9567f = "";
        this.f9562a = (byte) 1;
        this.f9571j = "";
        this.f9572k = "";
        this.f9568g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f9570i = false;
        this.f9568g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f9564c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f9568g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f9563b = (short) 0;
                this.f9569h = false;
                if (d0.strcmp2(jVar.h0(), "Gxprops_sdtcuponrequest")) {
                    this.f9567f = jVar.m0();
                    this.f9569h = true;
                    if (t02 > 0) {
                        this.f9563b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sdtcuponrequest")) {
                    if (this.f9573l == null) {
                        this.f9573l = new h2.p(SdtSDTCuponRequest_Cupon.class, "Cupon", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f9573l.S(jVar, "Sdtcuponrequest");
                    }
                    this.f9569h = true;
                    if (t02 > 0) {
                        this.f9563b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtcuponrequest")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Fechaentrega")) {
                    this.f9571j = jVar.m0();
                    this.f9569h = true;
                    if (t02 > 0) {
                        this.f9563b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalid")) {
                    this.f9565d = (int) getnumericvalue(jVar.m0());
                    this.f9569h = true;
                    if (t02 > 0) {
                        this.f9563b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Barraticket")) {
                    this.f9572k = jVar.m0();
                    this.f9569h = true;
                    if (t02 > 0) {
                        this.f9563b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pedidoid")) {
                    this.f9566e = getnumericvalue(jVar.m0());
                    this.f9569h = true;
                    if (t02 > 0) {
                        this.f9563b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f9569h) {
                    this.f9563b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f9564c = (short) (this.f9564c + 1);
                if (this.f9563b == 0 || this.f9570i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f9568g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f9564c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Gxprops_sdtcuponrequest", d0.trim(this.f9567f));
        b2.e f10 = b2.a.f5233a.f();
        if (this.f9573l != null) {
            for (int i10 = 0; i10 < this.f9573l.size(); i10++) {
                SdtSDTCuponRequest_Cupon sdtSDTCuponRequest_Cupon = (SdtSDTCuponRequest_Cupon) this.f9573l.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTCuponRequest.Cupon", dVar, f10);
                sdtSDTCuponRequest_Cupon.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtcuponrequest", f10);
        dVar.b("Fechaentrega", d0.trim(this.f9571j));
        dVar.b("Sucursalid", d0.trim(d0.str(this.f9565d, 8, 0)));
        dVar.b("Barraticket", d0.trim(this.f9572k));
        dVar.b("Pedidoid", d0.trim(d0.str(this.f9566e, 10, 0)));
    }

    public void setgxTv_SdtCuponesSelecComponet_Level_DetailSdt_Barraticket(String str) {
        this.f9562a = (byte) 0;
        this.f9572k = str;
    }

    public void setgxTv_SdtCuponesSelecComponet_Level_DetailSdt_Fechaentrega(String str) {
        this.f9562a = (byte) 0;
        this.f9571j = str;
    }

    public void setgxTv_SdtCuponesSelecComponet_Level_DetailSdt_Gxprops_sdtcuponrequest(String str) {
        this.f9562a = (byte) 0;
        this.f9567f = str;
    }

    public void setgxTv_SdtCuponesSelecComponet_Level_DetailSdt_Pedidoid(long j10) {
        this.f9562a = (byte) 0;
        this.f9566e = j10;
    }

    public void setgxTv_SdtCuponesSelecComponet_Level_DetailSdt_Sdtcuponrequest(h2.p pVar) {
        this.f9562a = (byte) 0;
        this.f9573l = pVar;
    }

    public void setgxTv_SdtCuponesSelecComponet_Level_DetailSdt_Sdtcuponrequest_SetNull() {
        this.f9573l = null;
    }

    public void setgxTv_SdtCuponesSelecComponet_Level_DetailSdt_Sucursalid(int i10) {
        this.f9562a = (byte) 0;
        this.f9565d = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "CuponesSelecComponet_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Gxprops_sdtcuponrequest", this.f9567f);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        if (this.f9573l != null) {
            this.f9573l.e0(kVar, "Sdtcuponrequest", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Fechaentrega", this.f9571j);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalid", d0.trim(d0.str(this.f9565d, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Barraticket", this.f9572k);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pedidoid", d0.trim(d0.str(this.f9566e, 10, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtCuponesSelecComponet_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtCuponesSelecComponet_Level_DetailSdt");
        this.f9573l = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtCuponesSelecComponet_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtCuponesSelecComponet_Level_DetailSdt");
        this.f9573l = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Gxprops_sdtcuponrequest", this.f9567f, false, false);
        h2.p pVar = this.f9573l;
        if (pVar != null) {
            AddObjectProperty("Sdtcuponrequest", pVar, false, false);
        }
        AddObjectProperty("Fechaentrega", this.f9571j, false, false);
        AddObjectProperty("Sucursalid", Integer.valueOf(this.f9565d), false, false);
        AddObjectProperty("Barraticket", this.f9572k, false, false);
        AddObjectProperty("Pedidoid", Long.valueOf(this.f9566e), false, false);
    }
}
