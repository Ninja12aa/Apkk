package com.genexuscore.genexus.common;

import com.genexus.android.websockets.WebSocketClient;
import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtTrackingParameters extends c {

    /* renamed from: m, reason: collision with root package name */
    private static HashMap f8082m = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8083a;

    /* renamed from: b, reason: collision with root package name */
    protected short f8084b;

    /* renamed from: c, reason: collision with root package name */
    protected short f8085c;

    /* renamed from: d, reason: collision with root package name */
    protected int f8086d;

    /* renamed from: e, reason: collision with root package name */
    protected int f8087e;

    /* renamed from: f, reason: collision with root package name */
    protected int f8088f;

    /* renamed from: g, reason: collision with root package name */
    protected int f8089g;

    /* renamed from: h, reason: collision with root package name */
    protected String f8090h;

    /* renamed from: i, reason: collision with root package name */
    protected String f8091i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f8092j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f8093k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f8094l;

    public SdtTrackingParameters() {
        this(new u0(SdtTrackingParameters.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8082m.get(str);
    }

    public int getgxTv_SdtTrackingParameters_Accuracy() {
        return this.f8089g;
    }

    public String getgxTv_SdtTrackingParameters_Action() {
        return this.f8090h;
    }

    public int getgxTv_SdtTrackingParameters_Actiontimeinterval() {
        return this.f8088f;
    }

    public int getgxTv_SdtTrackingParameters_Changesinterval() {
        return this.f8086d;
    }

    public int getgxTv_SdtTrackingParameters_Distance() {
        return this.f8087e;
    }

    public boolean getgxTv_SdtTrackingParameters_Useforegroundservice() {
        return this.f8092j;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f8094l = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8083a = (byte) 1;
        this.f8090h = "";
        this.f8091i = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8094l = false;
        this.f8091i = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8085c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8091i) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8084b = (short) 0;
                this.f8093k = false;
                if (d0.strcmp2(jVar.h0(), "ChangesInterval")) {
                    this.f8086d = (int) getnumericvalue(jVar.m0());
                    this.f8093k = true;
                    if (t02 > 0) {
                        this.f8084b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Distance")) {
                    this.f8087e = (int) getnumericvalue(jVar.m0());
                    this.f8093k = true;
                    if (t02 > 0) {
                        this.f8084b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Action")) {
                    this.f8090h = jVar.m0();
                    this.f8093k = true;
                    if (t02 > 0) {
                        this.f8084b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ActionTimeInterval")) {
                    this.f8088f = (int) getnumericvalue(jVar.m0());
                    this.f8093k = true;
                    if (t02 > 0) {
                        this.f8084b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Accuracy")) {
                    this.f8089g = (int) getnumericvalue(jVar.m0());
                    this.f8093k = true;
                    if (t02 > 0) {
                        this.f8084b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "UseForegroundService")) {
                    this.f8092j = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f8093k = true;
                    if (t02 > 0) {
                        this.f8084b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8093k) {
                    this.f8084b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8085c = (short) (this.f8085c + 1);
                if (this.f8084b == 0 || this.f8094l) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8091i);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8085c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtTrackingParameters_Accuracy(int i10) {
        this.f8083a = (byte) 0;
        this.f8089g = i10;
    }

    public void setgxTv_SdtTrackingParameters_Action(String str) {
        this.f8083a = (byte) 0;
        this.f8090h = str;
    }

    public void setgxTv_SdtTrackingParameters_Actiontimeinterval(int i10) {
        this.f8083a = (byte) 0;
        this.f8088f = i10;
    }

    public void setgxTv_SdtTrackingParameters_Changesinterval(int i10) {
        this.f8083a = (byte) 0;
        this.f8086d = i10;
    }

    public void setgxTv_SdtTrackingParameters_Distance(int i10) {
        this.f8083a = (byte) 0;
        this.f8087e = i10;
    }

    public void setgxTv_SdtTrackingParameters_Useforegroundservice(boolean z10) {
        this.f8083a = (byte) 0;
        this.f8092j = z10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "TrackingParameters";
        }
        if (d0.strcmp("", str2) == 0) {
            str2 = "GeneXus";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("ChangesInterval", d0.trim(d0.str(this.f8086d, 8, 0)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Distance", d0.trim(d0.str(this.f8087e, 8, 0)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Action", this.f8090h);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("ActionTimeInterval", d0.trim(d0.str(this.f8088f, 8, 0)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Accuracy", d0.trim(d0.str(this.f8089g, 8, 0)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("UseForegroundService", d0.booltostr(this.f8092j));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.t();
    }

    public SdtTrackingParameters(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtTrackingParameters");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtTrackingParameters(u0 u0Var) {
        super(u0Var, "SdtTrackingParameters");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("ChangesInterval", Integer.valueOf(this.f8086d), false, false);
        AddObjectProperty("Distance", Integer.valueOf(this.f8087e), false, false);
        AddObjectProperty("Action", this.f8090h, false, false);
        AddObjectProperty("ActionTimeInterval", Integer.valueOf(this.f8088f), false, false);
        AddObjectProperty("Accuracy", Integer.valueOf(this.f8089g), false, false);
        AddObjectProperty("UseForegroundService", Boolean.valueOf(this.f8092j), false, false);
    }
}
