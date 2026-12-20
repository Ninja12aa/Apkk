package com.lacomerapp.alphacore.commonpay;

import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtcard extends c {

    /* renamed from: o, reason: collision with root package name */
    private static HashMap f17132o = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f17133a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f17134b;

    /* renamed from: c, reason: collision with root package name */
    protected short f17135c;

    /* renamed from: d, reason: collision with root package name */
    protected short f17136d;

    /* renamed from: e, reason: collision with root package name */
    protected String f17137e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f17138f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f17139g;

    /* renamed from: h, reason: collision with root package name */
    protected String f17140h;

    /* renamed from: i, reason: collision with root package name */
    protected String f17141i;

    /* renamed from: j, reason: collision with root package name */
    protected String f17142j;

    /* renamed from: k, reason: collision with root package name */
    protected String f17143k;

    /* renamed from: l, reason: collision with root package name */
    protected String f17144l;

    /* renamed from: m, reason: collision with root package name */
    protected String f17145m;

    /* renamed from: n, reason: collision with root package name */
    protected Sdtaddress f17146n;

    public Sdtcard() {
        this(new u0(Sdtcard.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f17132o.get(str);
    }

    public Sdtaddress getgxTv_Sdtcard_Address() {
        if (this.f17146n == null) {
            this.f17146n = new Sdtaddress(this.remoteHandle, this.context);
        }
        this.f17134b = (byte) 0;
        this.f17133a = (byte) 0;
        return this.f17146n;
    }

    public boolean getgxTv_Sdtcard_Address_IsNull() {
        return this.f17146n == null;
    }

    public byte getgxTv_Sdtcard_Address_N() {
        return this.f17134b;
    }

    public String getgxTv_Sdtcard_Cardnumber() {
        return this.f17144l;
    }

    public String getgxTv_Sdtcard_Cvv2() {
        return this.f17145m;
    }

    public String getgxTv_Sdtcard_Expirationmonth() {
        return this.f17142j;
    }

    public String getgxTv_Sdtcard_Expirationyear() {
        return this.f17143k;
    }

    public String getgxTv_Sdtcard_Holdername() {
        return this.f17141i;
    }

    public String getgxTv_Sdtcard_Id() {
        return this.f17140h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f17140h = "";
        this.f17133a = (byte) 1;
        this.f17141i = "";
        this.f17142j = "";
        this.f17143k = "";
        this.f17134b = (byte) 1;
        this.f17144l = "";
        this.f17145m = "";
        this.f17137e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f17139g = false;
        this.f17137e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f17136d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f17137e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f17135c = (short) 0;
                this.f17138f = false;
                if (d0.strcmp2(jVar.h0(), "id")) {
                    this.f17140h = jVar.m0();
                    this.f17138f = true;
                    if (t02 > 0) {
                        this.f17135c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "holderName")) {
                    this.f17141i = jVar.m0();
                    this.f17138f = true;
                    if (t02 > 0) {
                        this.f17135c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "expirationMonth")) {
                    this.f17142j = jVar.m0();
                    this.f17138f = true;
                    if (t02 > 0) {
                        this.f17135c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "expirationYear")) {
                    this.f17143k = jVar.m0();
                    this.f17138f = true;
                    if (t02 > 0) {
                        this.f17135c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "address")) {
                    if (this.f17146n == null) {
                        this.f17146n = new Sdtaddress(this.remoteHandle, this.context);
                    }
                    short readxml = this.f17146n.readxml(jVar, "address");
                    this.f17138f = true;
                    if (readxml > 0) {
                        this.f17135c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "cardNumber")) {
                    this.f17144l = jVar.m0();
                    this.f17138f = true;
                    if (t02 > 0) {
                        this.f17135c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "cvv2")) {
                    this.f17145m = jVar.m0();
                    this.f17138f = true;
                    if (t02 > 0) {
                        this.f17135c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f17138f) {
                    this.f17135c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f17136d = (short) (this.f17136d + 1);
                if (this.f17135c == 0 || this.f17139g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f17137e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f17136d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_Sdtcard_Address(Sdtaddress sdtaddress) {
        this.f17134b = (byte) 0;
        this.f17133a = (byte) 0;
        this.f17146n = sdtaddress;
    }

    public void setgxTv_Sdtcard_Address_SetNull() {
        this.f17134b = (byte) 1;
        this.f17146n = null;
    }

    public void setgxTv_Sdtcard_Cardnumber(String str) {
        this.f17133a = (byte) 0;
        this.f17144l = str;
    }

    public void setgxTv_Sdtcard_Cvv2(String str) {
        this.f17133a = (byte) 0;
        this.f17145m = str;
    }

    public void setgxTv_Sdtcard_Expirationmonth(String str) {
        this.f17133a = (byte) 0;
        this.f17142j = str;
    }

    public void setgxTv_Sdtcard_Expirationyear(String str) {
        this.f17133a = (byte) 0;
        this.f17143k = str;
    }

    public void setgxTv_Sdtcard_Holdername(String str) {
        this.f17133a = (byte) 0;
        this.f17141i = str;
    }

    public void setgxTv_Sdtcard_Id(String str) {
        this.f17133a = (byte) 0;
        this.f17140h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "card";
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
        kVar.s("id", this.f17140h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("holderName", this.f17141i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("expirationMonth", this.f17142j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("expirationYear", this.f17143k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f17146n != null) {
            this.f17146n.writexml(kVar, "address", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.s("cardNumber", this.f17144l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("cvv2", this.f17145m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public Sdtcard(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtcard");
        this.f17146n = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public Sdtcard(u0 u0Var) {
        super(u0Var, "Sdtcard");
        this.f17146n = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("id", this.f17140h, false, false);
        AddObjectProperty("holderName", this.f17141i, false, false);
        AddObjectProperty("expirationMonth", this.f17142j, false, false);
        AddObjectProperty("expirationYear", this.f17143k, false, false);
        Sdtaddress sdtaddress = this.f17146n;
        if (sdtaddress != null) {
            AddObjectProperty("address", sdtaddress, false, false);
        }
        AddObjectProperty("cardNumber", this.f17144l, false, false);
        AddObjectProperty("cvv2", this.f17145m, false, false);
    }
}
