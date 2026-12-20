package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes3.dex */
public final class SdtsdtPlanesMSI_sdtPlanesMSIItem extends com.genexus.xml.c {

    /* renamed from: r, reason: collision with root package name */
    private static HashMap f16189r = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16190a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f16191b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f16192c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f16193d;

    /* renamed from: e, reason: collision with root package name */
    protected byte f16194e;

    /* renamed from: f, reason: collision with root package name */
    protected byte f16195f;

    /* renamed from: g, reason: collision with root package name */
    protected short f16196g;

    /* renamed from: h, reason: collision with root package name */
    protected short f16197h;

    /* renamed from: i, reason: collision with root package name */
    protected String f16198i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f16199j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f16200k;

    /* renamed from: l, reason: collision with root package name */
    protected String f16201l;

    /* renamed from: m, reason: collision with root package name */
    protected String f16202m;

    /* renamed from: n, reason: collision with root package name */
    protected String f16203n;

    /* renamed from: o, reason: collision with root package name */
    protected String f16204o;

    /* renamed from: p, reason: collision with root package name */
    protected String f16205p;

    /* renamed from: q, reason: collision with root package name */
    protected h2.p f16206q;

    public SdtsdtPlanesMSI_sdtPlanesMSIItem() {
        this(new u0(SdtsdtPlanesMSI_sdtPlanesMSIItem.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_Banco(dVar.k("banco"));
        setgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_Urllogodesktop(dVar.k("urlLogoDesktop"));
        setgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_Urllogomobile(dVar.k("urlLogoMobile"));
        setgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_Imgbanco(dVar.k("imgBanco"));
        List<b2.d> list = (List) dVar.a("planes");
        if (list != null) {
            this.f16206q = getgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_Planes();
            for (b2.d dVar2 : list) {
                SdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem sdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem = new SdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem();
                sdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem.entitytosdt(dVar2);
                this.f16206q.add(sdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem);
            }
        }
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16189r.get(str);
    }

    public String getgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_Banco() {
        return this.f16201l;
    }

    public byte getgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_Banco_N() {
        return this.f16190a;
    }

    @k0
    public String getgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_Imgbanco() {
        return this.f16205p;
    }

    public byte getgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_Imgbanco_N() {
        return this.f16194e;
    }

    public String getgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_Imgbanco_gxi() {
        return this.f16204o;
    }

    public h2.p getgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_Planes() {
        if (this.f16206q == null) {
            this.f16206q = new h2.p(SdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem.class, "sdtPlanesMSI.sdtPlanesMSIItem.planesItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f16195f = (byte) 0;
        this.f16191b = (byte) 0;
        return this.f16206q;
    }

    public boolean getgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_Planes_IsNull() {
        return this.f16206q == null;
    }

    public byte getgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_Planes_N() {
        return this.f16195f;
    }

    public String getgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_Urllogodesktop() {
        return this.f16202m;
    }

    public byte getgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_Urllogodesktop_N() {
        return this.f16192c;
    }

    public String getgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_Urllogomobile() {
        return this.f16203n;
    }

    public byte getgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_Urllogomobile_N() {
        return this.f16193d;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16201l = "";
        this.f16190a = (byte) 1;
        this.f16191b = (byte) 1;
        this.f16202m = "";
        this.f16192c = (byte) 1;
        this.f16203n = "";
        this.f16193d = (byte) 1;
        this.f16205p = "";
        this.f16194e = (byte) 1;
        this.f16204o = "";
        this.f16195f = (byte) 1;
        this.f16198i = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16200k = false;
        this.f16198i = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16197h = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16198i) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16196g = (short) 0;
                this.f16199j = false;
                if (d0.strcmp2(jVar.h0(), "banco")) {
                    this.f16201l = jVar.m0();
                    this.f16199j = true;
                    if (t02 > 0) {
                        this.f16196g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "urlLogoDesktop")) {
                    this.f16202m = jVar.m0();
                    this.f16199j = true;
                    if (t02 > 0) {
                        this.f16196g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "urlLogoMobile")) {
                    this.f16203n = jVar.m0();
                    this.f16199j = true;
                    if (t02 > 0) {
                        this.f16196g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "imgBanco")) {
                    this.f16205p = jVar.m0();
                    this.f16199j = true;
                    if (t02 > 0) {
                        this.f16196g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "imgBanco_GXI")) {
                    this.f16204o = jVar.m0();
                    this.f16199j = true;
                    if (t02 > 0) {
                        this.f16196g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "planes")) {
                    if (this.f16206q == null) {
                        this.f16206q = new h2.p(SdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem.class, "sdtPlanesMSI.sdtPlanesMSIItem.planesItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f16206q.T(jVar, "planes", "planesItem");
                    }
                    this.f16199j = true;
                    if (t02 > 0) {
                        this.f16196g = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "planes")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f16199j) {
                    this.f16196g = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16197h = (short) (this.f16197h + 1);
                if (this.f16196g == 0 || this.f16200k) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16198i);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16197h * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("banco", d0.trim(this.f16201l));
        dVar.b("urlLogoDesktop", d0.trim(this.f16202m));
        dVar.b("urlLogoMobile", d0.trim(this.f16203n));
        String str = this.f16205p;
        dVar.b("imgBanco", (str == null || str.length() != 0) ? d0.trim(this.f16205p) : h2.r.b(this.f16204o));
        b2.e f10 = b2.a.f5233a.f();
        if (this.f16206q != null) {
            for (int i10 = 0; i10 < this.f16206q.size(); i10++) {
                SdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem sdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem = (SdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem) this.f16206q.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "sdtPlanesMSI.sdtPlanesMSIItem.planesItem", dVar, f10);
                sdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("planes", f10);
    }

    public void setgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_Banco(String str) {
        this.f16190a = (byte) 0;
        this.f16191b = (byte) 0;
        this.f16201l = str;
    }

    public void setgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_Imgbanco(String str) {
        this.f16194e = (byte) 0;
        this.f16191b = (byte) 0;
        this.f16205p = str;
    }

    public void setgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_Imgbanco_gxi(String str) {
        this.f16191b = (byte) 0;
        this.f16204o = str;
    }

    public void setgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_Planes(h2.p pVar) {
        this.f16195f = (byte) 0;
        this.f16191b = (byte) 0;
        this.f16206q = pVar;
    }

    public void setgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_Planes_SetNull() {
        this.f16195f = (byte) 1;
        this.f16206q = null;
    }

    public void setgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_Urllogodesktop(String str) {
        this.f16192c = (byte) 0;
        this.f16191b = (byte) 0;
        this.f16202m = str;
    }

    public void setgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_Urllogomobile(String str) {
        this.f16193d = (byte) 0;
        this.f16191b = (byte) 0;
        this.f16203n = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtPlanesMSI.sdtPlanesMSIItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("banco", this.f16201l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("urlLogoDesktop", this.f16202m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("urlLogoMobile", this.f16203n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("imgBanco", this.f16205p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("imgBanco_GXI", this.f16204o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f16206q != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f16206q.f0(kVar, "planes", str3, "planesItem", str3);
        }
        kVar.t();
    }

    public SdtsdtPlanesMSI_sdtPlanesMSIItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtPlanesMSI_sdtPlanesMSIItem");
        this.f16206q = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtPlanesMSI_sdtPlanesMSIItem(u0 u0Var) {
        super(u0Var, "SdtsdtPlanesMSI_sdtPlanesMSIItem");
        this.f16206q = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        if (this.f16190a != 1) {
            AddObjectProperty("banco", this.f16201l, false, false);
        }
        if (this.f16192c != 1) {
            AddObjectProperty("urlLogoDesktop", this.f16202m, false, false);
        }
        if (this.f16193d != 1) {
            AddObjectProperty("urlLogoMobile", this.f16203n, false, false);
        }
        if (this.f16194e != 1) {
            AddObjectProperty("imgBanco", this.f16205p, false, false);
        }
        if (this.f16194e != 1) {
            AddObjectProperty("imgBanco_GXI", this.f16204o, false, false);
        }
        h2.p pVar = this.f16206q;
        if (pVar != null) {
            AddObjectProperty("planes", pVar, false, false);
        }
    }
}
