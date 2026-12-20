package com.genexuscore.genexus.sd.synchronization;

import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtSynchronizationInfo extends c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f8584i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8585a;

    /* renamed from: b, reason: collision with root package name */
    protected short f8586b;

    /* renamed from: c, reason: collision with root package name */
    protected short f8587c;

    /* renamed from: d, reason: collision with root package name */
    protected String f8588d;

    /* renamed from: e, reason: collision with root package name */
    protected String f8589e;

    /* renamed from: f, reason: collision with root package name */
    protected String f8590f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f8591g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f8592h;

    public SdtSynchronizationInfo() {
        this(new u0(SdtSynchronizationInfo.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8584i.get(str);
    }

    public String getgxTv_SdtSynchronizationInfo_Gxappversion() {
        return this.f8588d;
    }

    public String getgxTv_SdtSynchronizationInfo_Synchronizer() {
        return this.f8589e;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8588d = "";
        this.f8585a = (byte) 1;
        this.f8589e = "";
        this.f8590f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8592h = false;
        this.f8590f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8587c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8590f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8586b = (short) 0;
                this.f8591g = false;
                if (d0.strcmp2(jVar.h0(), "GxAppVersion")) {
                    this.f8588d = jVar.m0();
                    this.f8591g = true;
                    if (t02 > 0) {
                        this.f8586b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Synchronizer")) {
                    this.f8589e = jVar.m0();
                    this.f8591g = true;
                    if (t02 > 0) {
                        this.f8586b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8591g) {
                    this.f8586b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8587c = (short) (this.f8587c + 1);
                if (this.f8586b == 0 || this.f8592h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8590f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8587c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSynchronizationInfo_Gxappversion(String str) {
        this.f8585a = (byte) 0;
        this.f8588d = str;
    }

    public void setgxTv_SdtSynchronizationInfo_Synchronizer(String str) {
        this.f8585a = (byte) 0;
        this.f8589e = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SynchronizationInfo";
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
        kVar.s("GxAppVersion", this.f8588d);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Synchronizer", this.f8589e);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.t();
    }

    public SdtSynchronizationInfo(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSynchronizationInfo");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSynchronizationInfo(u0 u0Var) {
        super(u0Var, "SdtSynchronizationInfo");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("GxAppVersion", this.f8588d, false, false);
        AddObjectProperty("Synchronizer", this.f8589e, false, false);
    }
}
