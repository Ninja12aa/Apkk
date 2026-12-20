package com.genexuscore.genexus.sd.synchronization;

import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.b0;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtGxEventFK extends c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f8536k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8537a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f8538b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f8539c;

    /* renamed from: d, reason: collision with root package name */
    protected short f8540d;

    /* renamed from: e, reason: collision with root package name */
    protected short f8541e;

    /* renamed from: f, reason: collision with root package name */
    protected String f8542f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f8543g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f8544h;

    /* renamed from: i, reason: collision with root package name */
    protected b0 f8545i;

    /* renamed from: j, reason: collision with root package name */
    protected b0 f8546j;

    public SdtGxEventFK() {
        this(new u0(SdtGxEventFK.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8536k.get(str);
    }

    public b0 getgxTv_SdtGxEventFK_Fk() {
        if (this.f8545i == null) {
            this.f8545i = new b0(String.class, "internal", "");
        }
        this.f8537a = (byte) 0;
        this.f8538b = (byte) 0;
        return this.f8545i;
    }

    public boolean getgxTv_SdtGxEventFK_Fk_IsNull() {
        return this.f8545i == null;
    }

    public byte getgxTv_SdtGxEventFK_Fk_N() {
        return this.f8537a;
    }

    public b0 getgxTv_SdtGxEventFK_Fkmap() {
        if (this.f8546j == null) {
            this.f8546j = new b0(String.class, "internal", "");
        }
        this.f8539c = (byte) 0;
        this.f8538b = (byte) 0;
        return this.f8546j;
    }

    public boolean getgxTv_SdtGxEventFK_Fkmap_IsNull() {
        return this.f8546j == null;
    }

    public byte getgxTv_SdtGxEventFK_Fkmap_N() {
        return this.f8539c;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8537a = (byte) 1;
        this.f8538b = (byte) 1;
        this.f8539c = (byte) 1;
        this.f8542f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8544h = false;
        this.f8542f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8541e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8542f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8540d = (short) 0;
                this.f8543g = false;
                if (d0.strcmp2(jVar.h0(), "FK")) {
                    if (this.f8545i == null) {
                        this.f8545i = new b0(String.class, "internal", "");
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f8545i.T(jVar, "FK", "FKItem");
                    }
                    this.f8543g = true;
                    if (t02 > 0) {
                        this.f8540d = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "FK")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "FKMap")) {
                    if (this.f8546j == null) {
                        this.f8546j = new b0(String.class, "internal", "");
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f8546j.T(jVar, "FKMap", "FKMapItem");
                    }
                    this.f8543g = true;
                    if (t02 > 0) {
                        this.f8540d = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "FKMap")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f8543g) {
                    this.f8540d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8541e = (short) (this.f8541e + 1);
                if (this.f8540d == 0 || this.f8544h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8542f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8541e * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtGxEventFK_Fk(b0 b0Var) {
        this.f8537a = (byte) 0;
        this.f8538b = (byte) 0;
        this.f8545i = b0Var;
    }

    public void setgxTv_SdtGxEventFK_Fk_SetNull() {
        this.f8537a = (byte) 1;
        this.f8545i = null;
    }

    public void setgxTv_SdtGxEventFK_Fkmap(b0 b0Var) {
        this.f8539c = (byte) 0;
        this.f8538b = (byte) 0;
        this.f8546j = b0Var;
    }

    public void setgxTv_SdtGxEventFK_Fkmap_SetNull() {
        this.f8539c = (byte) 1;
        this.f8546j = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "GxEventFK";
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
        if (this.f8545i != null) {
            String str3 = d0.strcmp(str2, "GeneXus") == 0 ? "[*:nosend]GeneXus" : "GeneXus";
            this.f8545i.f0(kVar, "FK", str3, "FKItem", str3);
        }
        if (this.f8546j != null) {
            String str4 = d0.strcmp(str2, "GeneXus") == 0 ? "[*:nosend]GeneXus" : "GeneXus";
            this.f8546j.f0(kVar, "FKMap", str4, "FKMapItem", str4);
        }
        kVar.t();
    }

    public SdtGxEventFK(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtGxEventFK");
        this.f8545i = null;
        this.f8546j = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtGxEventFK(u0 u0Var) {
        super(u0Var, "SdtGxEventFK");
        this.f8545i = null;
        this.f8546j = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        b0 b0Var = this.f8545i;
        if (b0Var != null) {
            AddObjectProperty("FK", b0Var, false, false);
        }
        b0 b0Var2 = this.f8546j;
        if (b0Var2 != null) {
            AddObjectProperty("FKMap", b0Var2, false, false);
        }
    }
}
