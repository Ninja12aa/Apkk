package com.lacomerapp.mobile;

import b2.d;
import b2.e;
import com.genexus.xml.j;
import com.genexus.xml.k;
import com.lacomerapp.SdtsdtPromocionEnvioGratis_Promocion;
import h2.d0;
import h2.f0;
import h2.k0;
import h2.p;
import h2.r;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtcmpHomeEnvioGratis_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: n, reason: collision with root package name */
    private static HashMap f18959n = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f18960a;

    /* renamed from: b, reason: collision with root package name */
    protected short f18961b;

    /* renamed from: c, reason: collision with root package name */
    protected short f18962c;

    /* renamed from: d, reason: collision with root package name */
    protected int f18963d;

    /* renamed from: e, reason: collision with root package name */
    protected int f18964e;

    /* renamed from: f, reason: collision with root package name */
    protected String f18965f;

    /* renamed from: g, reason: collision with root package name */
    protected String f18966g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f18967h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f18968i;

    /* renamed from: j, reason: collision with root package name */
    protected String f18969j;

    /* renamed from: k, reason: collision with root package name */
    protected String f18970k;

    /* renamed from: l, reason: collision with root package name */
    protected String f18971l;

    /* renamed from: m, reason: collision with root package name */
    protected p f18972m;

    public SdtcmpHomeEnvioGratis_Level_DetailSdt() {
        this(new u0(SdtcmpHomeEnvioGratis_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f18959n.get(str);
    }

    public String getgxTv_SdtcmpHomeEnvioGratis_Level_DetailSdt_Cformato() {
        return this.f18970k;
    }

    public int getgxTv_SdtcmpHomeEnvioGratis_Level_DetailSdt_Ctime() {
        return this.f18963d;
    }

    public String getgxTv_SdtcmpHomeEnvioGratis_Level_DetailSdt_Gxdynprop() {
        return this.f18965f;
    }

    @k0
    public String getgxTv_SdtcmpHomeEnvioGratis_Level_DetailSdt_Imgenvioex() {
        return this.f18971l;
    }

    public String getgxTv_SdtcmpHomeEnvioGratis_Level_DetailSdt_Imgenvioex_gxi() {
        return this.f18969j;
    }

    public p getgxTv_SdtcmpHomeEnvioGratis_Level_DetailSdt_Sdtpromocionenviogratis() {
        if (this.f18972m == null) {
            this.f18972m = new p(SdtsdtPromocionEnvioGratis_Promocion.class, "Promocion", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f18960a = (byte) 0;
        return this.f18972m;
    }

    public boolean getgxTv_SdtcmpHomeEnvioGratis_Level_DetailSdt_Sdtpromocionenviogratis_IsNull() {
        return this.f18972m == null;
    }

    public int getgxTv_SdtcmpHomeEnvioGratis_Level_DetailSdt_Sucursalid() {
        return this.f18964e;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f18968i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f18960a = (byte) 1;
        this.f18971l = "";
        this.f18969j = "";
        this.f18970k = "";
        this.f18965f = "";
        this.f18966g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f18968i = false;
        this.f18966g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f18962c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f18966g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f18961b = (short) 0;
                this.f18967h = false;
                if (d0.strcmp2(jVar.h0(), "Sdtpromocionenviogratis")) {
                    if (this.f18972m == null) {
                        this.f18972m = new p(SdtsdtPromocionEnvioGratis_Promocion.class, "Promocion", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f18972m.S(jVar, "Sdtpromocionenviogratis");
                    }
                    this.f18967h = true;
                    if (t02 > 0) {
                        this.f18961b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtpromocionenviogratis")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Imgenvioex")) {
                    this.f18971l = jVar.m0();
                    this.f18967h = true;
                    if (t02 > 0) {
                        this.f18961b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imgenvioex_GXI")) {
                    this.f18969j = jVar.m0();
                    this.f18967h = true;
                    if (t02 > 0) {
                        this.f18961b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Ctime")) {
                    this.f18963d = (int) getnumericvalue(jVar.m0());
                    this.f18967h = true;
                    if (t02 > 0) {
                        this.f18961b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Cformato")) {
                    this.f18970k = jVar.m0();
                    this.f18967h = true;
                    if (t02 > 0) {
                        this.f18961b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalid")) {
                    this.f18964e = (int) getnumericvalue(jVar.m0());
                    this.f18967h = true;
                    if (t02 > 0) {
                        this.f18961b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f18965f = jVar.m0();
                    this.f18967h = true;
                    if (t02 > 0) {
                        this.f18961b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f18967h) {
                    this.f18961b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f18962c = (short) (this.f18962c + 1);
                if (this.f18961b == 0 || this.f18968i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f18966g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f18962c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(d dVar) {
        e f10 = b2.a.f5233a.f();
        if (this.f18972m != null) {
            for (int i10 = 0; i10 < this.f18972m.size(); i10++) {
                SdtsdtPromocionEnvioGratis_Promocion sdtsdtPromocionEnvioGratis_Promocion = (SdtsdtPromocionEnvioGratis_Promocion) this.f18972m.elementAt(i10);
                d b10 = b2.a.f5233a.b("", "sdtPromocionEnvioGratis.Promocion", dVar, f10);
                sdtsdtPromocionEnvioGratis_Promocion.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtpromocionenviogratis", f10);
        String str = this.f18971l;
        dVar.b("Imgenvioex", (str == null || str.length() != 0) ? d0.trim(this.f18971l) : r.b(this.f18969j));
        dVar.b("Ctime", d0.trim(d0.str(this.f18963d, 8, 0)));
        dVar.b("Cformato", d0.trim(this.f18970k));
        dVar.b("Sucursalid", d0.trim(d0.str(this.f18964e, 8, 0)));
        dVar.b("Gxdynprop", d0.trim(this.f18965f));
    }

    public void setgxTv_SdtcmpHomeEnvioGratis_Level_DetailSdt_Cformato(String str) {
        this.f18960a = (byte) 0;
        this.f18970k = str;
    }

    public void setgxTv_SdtcmpHomeEnvioGratis_Level_DetailSdt_Ctime(int i10) {
        this.f18960a = (byte) 0;
        this.f18963d = i10;
    }

    public void setgxTv_SdtcmpHomeEnvioGratis_Level_DetailSdt_Gxdynprop(String str) {
        this.f18960a = (byte) 0;
        this.f18965f = str;
    }

    public void setgxTv_SdtcmpHomeEnvioGratis_Level_DetailSdt_Imgenvioex(String str) {
        this.f18960a = (byte) 0;
        this.f18971l = str;
    }

    public void setgxTv_SdtcmpHomeEnvioGratis_Level_DetailSdt_Imgenvioex_gxi(String str) {
        this.f18960a = (byte) 0;
        this.f18969j = str;
    }

    public void setgxTv_SdtcmpHomeEnvioGratis_Level_DetailSdt_Sdtpromocionenviogratis(p pVar) {
        this.f18960a = (byte) 0;
        this.f18972m = pVar;
    }

    public void setgxTv_SdtcmpHomeEnvioGratis_Level_DetailSdt_Sdtpromocionenviogratis_SetNull() {
        this.f18972m = null;
    }

    public void setgxTv_SdtcmpHomeEnvioGratis_Level_DetailSdt_Sucursalid(int i10) {
        this.f18960a = (byte) 0;
        this.f18964e = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "cmpHomeEnvioGratis_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f18972m != null) {
            this.f18972m.e0(kVar, "Sdtpromocionenviogratis", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Imgenvioex", this.f18971l);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imgenvioex_GXI", this.f18969j);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Ctime", d0.trim(d0.str(this.f18963d, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Cformato", this.f18970k);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalid", d0.trim(d0.str(this.f18964e, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f18965f);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtcmpHomeEnvioGratis_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtcmpHomeEnvioGratis_Level_DetailSdt");
        this.f18972m = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtcmpHomeEnvioGratis_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtcmpHomeEnvioGratis_Level_DetailSdt");
        this.f18972m = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        p pVar = this.f18972m;
        if (pVar != null) {
            AddObjectProperty("Sdtpromocionenviogratis", pVar, false, false);
        }
        AddObjectProperty("Imgenvioex", this.f18971l, false, false);
        AddObjectProperty("Imgenvioex_GXI", this.f18969j, false, false);
        AddObjectProperty("Ctime", Integer.valueOf(this.f18963d), false, false);
        AddObjectProperty("Cformato", this.f18970k, false, false);
        AddObjectProperty("Sucursalid", Integer.valueOf(this.f18964e), false, false);
        AddObjectProperty("Gxdynprop", this.f18965f, false, false);
    }
}
