package com.lacomerapp.alphacore.commonpay;

import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtaddress extends c {

    /* renamed from: n, reason: collision with root package name */
    private static HashMap f17118n = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f17119a;

    /* renamed from: b, reason: collision with root package name */
    protected short f17120b;

    /* renamed from: c, reason: collision with root package name */
    protected short f17121c;

    /* renamed from: d, reason: collision with root package name */
    protected String f17122d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f17123e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f17124f;

    /* renamed from: g, reason: collision with root package name */
    protected String f17125g;

    /* renamed from: h, reason: collision with root package name */
    protected String f17126h;

    /* renamed from: i, reason: collision with root package name */
    protected String f17127i;

    /* renamed from: j, reason: collision with root package name */
    protected String f17128j;

    /* renamed from: k, reason: collision with root package name */
    protected String f17129k;

    /* renamed from: l, reason: collision with root package name */
    protected String f17130l;

    /* renamed from: m, reason: collision with root package name */
    protected String f17131m;

    public Sdtaddress() {
        this(new u0(Sdtaddress.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f17118n.get(str);
    }

    public String getgxTv_Sdtaddress_City() {
        return this.f17129k;
    }

    public String getgxTv_Sdtaddress_Colony() {
        return this.f17127i;
    }

    public String getgxTv_Sdtaddress_Country_code() {
        return this.f17130l;
    }

    public String getgxTv_Sdtaddress_Number() {
        return this.f17126h;
    }

    public String getgxTv_Sdtaddress_Postal_code() {
        return this.f17131m;
    }

    public String getgxTv_Sdtaddress_State() {
        return this.f17128j;
    }

    public String getgxTv_Sdtaddress_Street() {
        return this.f17125g;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f17125g = "";
        this.f17119a = (byte) 1;
        this.f17126h = "";
        this.f17127i = "";
        this.f17128j = "";
        this.f17129k = "";
        this.f17130l = "";
        this.f17131m = "";
        this.f17122d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f17124f = false;
        this.f17122d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f17121c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f17122d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f17120b = (short) 0;
                this.f17123e = false;
                if (d0.strcmp2(jVar.h0(), "street")) {
                    this.f17125g = jVar.m0();
                    this.f17123e = true;
                    if (t02 > 0) {
                        this.f17120b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "number")) {
                    this.f17126h = jVar.m0();
                    this.f17123e = true;
                    if (t02 > 0) {
                        this.f17120b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "colony")) {
                    this.f17127i = jVar.m0();
                    this.f17123e = true;
                    if (t02 > 0) {
                        this.f17120b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "state")) {
                    this.f17128j = jVar.m0();
                    this.f17123e = true;
                    if (t02 > 0) {
                        this.f17120b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "city")) {
                    this.f17129k = jVar.m0();
                    this.f17123e = true;
                    if (t02 > 0) {
                        this.f17120b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "country_code")) {
                    this.f17130l = jVar.m0();
                    this.f17123e = true;
                    if (t02 > 0) {
                        this.f17120b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "postal_code")) {
                    this.f17131m = jVar.m0();
                    this.f17123e = true;
                    if (t02 > 0) {
                        this.f17120b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f17123e) {
                    this.f17120b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f17121c = (short) (this.f17121c + 1);
                if (this.f17120b == 0 || this.f17124f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f17122d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f17121c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_Sdtaddress_City(String str) {
        this.f17119a = (byte) 0;
        this.f17129k = str;
    }

    public void setgxTv_Sdtaddress_Colony(String str) {
        this.f17119a = (byte) 0;
        this.f17127i = str;
    }

    public void setgxTv_Sdtaddress_Country_code(String str) {
        this.f17119a = (byte) 0;
        this.f17130l = str;
    }

    public void setgxTv_Sdtaddress_Number(String str) {
        this.f17119a = (byte) 0;
        this.f17126h = str;
    }

    public void setgxTv_Sdtaddress_Postal_code(String str) {
        this.f17119a = (byte) 0;
        this.f17131m = str;
    }

    public void setgxTv_Sdtaddress_State(String str) {
        this.f17119a = (byte) 0;
        this.f17128j = str;
    }

    public void setgxTv_Sdtaddress_Street(String str) {
        this.f17119a = (byte) 0;
        this.f17125g = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public Sdtaddress(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtaddress");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "address";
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
        kVar.s("street", this.f17125g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("number", this.f17126h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("colony", this.f17127i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("state", this.f17128j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("city", this.f17129k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("country_code", this.f17130l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("postal_code", this.f17131m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public Sdtaddress(u0 u0Var) {
        super(u0Var, "Sdtaddress");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("street", this.f17125g, false, false);
        AddObjectProperty("number", this.f17126h, false, false);
        AddObjectProperty("colony", this.f17127i, false, false);
        AddObjectProperty("state", this.f17128j, false, false);
        AddObjectProperty("city", this.f17129k, false, false);
        AddObjectProperty("country_code", this.f17130l, false, false);
        AddObjectProperty("postal_code", this.f17131m, false, false);
    }
}
