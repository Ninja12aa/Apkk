package com.lacomerapp;

import com.google.firebase.analytics.FirebaseAnalytics;
import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsdt_response_authorize_transaction extends com.genexus.xml.c {

    /* renamed from: s, reason: collision with root package name */
    private static HashMap f17019s = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f17020a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f17021b;

    /* renamed from: c, reason: collision with root package name */
    protected short f17022c;

    /* renamed from: d, reason: collision with root package name */
    protected short f17023d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f17024e;

    /* renamed from: f, reason: collision with root package name */
    protected String f17025f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f17026g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f17027h;

    /* renamed from: i, reason: collision with root package name */
    protected String f17028i;

    /* renamed from: j, reason: collision with root package name */
    protected String f17029j;

    /* renamed from: k, reason: collision with root package name */
    protected String f17030k;

    /* renamed from: l, reason: collision with root package name */
    protected String f17031l;

    /* renamed from: m, reason: collision with root package name */
    protected String f17032m;

    /* renamed from: n, reason: collision with root package name */
    protected String f17033n;

    /* renamed from: o, reason: collision with root package name */
    protected String f17034o;

    /* renamed from: p, reason: collision with root package name */
    protected String f17035p;

    /* renamed from: q, reason: collision with root package name */
    protected String f17036q;

    /* renamed from: r, reason: collision with root package name */
    protected Sdtsdt_response_authorize_transaction_acquirer f17037r;

    public Sdtsdt_response_authorize_transaction() {
        this(new u0(Sdtsdt_response_authorize_transaction.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f17019s.get(str);
    }

    public Sdtsdt_response_authorize_transaction_acquirer getgxTv_Sdtsdt_response_authorize_transaction_Acquirer() {
        if (this.f17037r == null) {
            this.f17037r = new Sdtsdt_response_authorize_transaction_acquirer(this.remoteHandle, this.context);
        }
        this.f17020a = (byte) 0;
        this.f17021b = (byte) 0;
        return this.f17037r;
    }

    public boolean getgxTv_Sdtsdt_response_authorize_transaction_Acquirer_IsNull() {
        return this.f17037r == null;
    }

    public byte getgxTv_Sdtsdt_response_authorize_transaction_Acquirer_N() {
        return this.f17020a;
    }

    public BigDecimal getgxTv_Sdtsdt_response_authorize_transaction_Amount() {
        return this.f17024e;
    }

    public String getgxTv_Sdtsdt_response_authorize_transaction_Authenticationstatus() {
        return this.f17028i;
    }

    public String getgxTv_Sdtsdt_response_authorize_transaction_Authorizationcode() {
        return this.f17029j;
    }

    public String getgxTv_Sdtsdt_response_authorize_transaction_Currency() {
        return this.f17030k;
    }

    public String getgxTv_Sdtsdt_response_authorize_transaction_Id() {
        return this.f17031l;
    }

    public String getgxTv_Sdtsdt_response_authorize_transaction_Receipt() {
        return this.f17032m;
    }

    public String getgxTv_Sdtsdt_response_authorize_transaction_Source() {
        return this.f17033n;
    }

    public String getgxTv_Sdtsdt_response_authorize_transaction_Stan() {
        return this.f17034o;
    }

    public String getgxTv_Sdtsdt_response_authorize_transaction_Terminal() {
        return this.f17035p;
    }

    public String getgxTv_Sdtsdt_response_authorize_transaction_Type() {
        return this.f17036q;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f17020a = (byte) 1;
        this.f17021b = (byte) 1;
        this.f17024e = h2.k.f28513a;
        this.f17028i = "";
        this.f17029j = "";
        this.f17030k = "";
        this.f17031l = "";
        this.f17032m = "";
        this.f17033n = "";
        this.f17034o = "";
        this.f17035p = "";
        this.f17036q = "";
        this.f17025f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f17027h = false;
        this.f17025f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f17023d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f17025f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f17022c = (short) 0;
                this.f17026g = false;
                if (d0.strcmp2(jVar.h0(), "acquirer")) {
                    if (this.f17037r == null) {
                        this.f17037r = new Sdtsdt_response_authorize_transaction_acquirer(this.remoteHandle, this.context);
                    }
                    short readxml = this.f17037r.readxml(jVar, "acquirer");
                    this.f17026g = true;
                    if (readxml > 0) {
                        this.f17022c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "amount")) {
                    this.f17024e = h2.k.f(jVar.m0());
                    this.f17026g = true;
                    if (t02 > 0) {
                        this.f17022c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "authenticationStatus")) {
                    this.f17028i = jVar.m0();
                    this.f17026g = true;
                    if (t02 > 0) {
                        this.f17022c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "authorizationCode")) {
                    this.f17029j = jVar.m0();
                    this.f17026g = true;
                    if (t02 > 0) {
                        this.f17022c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), FirebaseAnalytics.Param.CURRENCY)) {
                    this.f17030k = jVar.m0();
                    this.f17026g = true;
                    if (t02 > 0) {
                        this.f17022c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "id")) {
                    this.f17031l = jVar.m0();
                    this.f17026g = true;
                    if (t02 > 0) {
                        this.f17022c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "receipt")) {
                    this.f17032m = jVar.m0();
                    this.f17026g = true;
                    if (t02 > 0) {
                        this.f17022c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "source")) {
                    this.f17033n = jVar.m0();
                    this.f17026g = true;
                    if (t02 > 0) {
                        this.f17022c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "stan")) {
                    this.f17034o = jVar.m0();
                    this.f17026g = true;
                    if (t02 > 0) {
                        this.f17022c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "terminal")) {
                    this.f17035p = jVar.m0();
                    this.f17026g = true;
                    if (t02 > 0) {
                        this.f17022c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "type")) {
                    this.f17036q = jVar.m0();
                    this.f17026g = true;
                    if (t02 > 0) {
                        this.f17022c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f17026g) {
                    this.f17022c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f17023d = (short) (this.f17023d + 1);
                if (this.f17022c == 0 || this.f17027h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f17025f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f17023d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.d j10 = b2.a.f5233a.j("", "sdt_response_authorize.transaction.acquirer", dVar);
        Sdtsdt_response_authorize_transaction_acquirer sdtsdt_response_authorize_transaction_acquirer = this.f17037r;
        if (sdtsdt_response_authorize_transaction_acquirer != null) {
            sdtsdt_response_authorize_transaction_acquirer.sdttoentity(j10);
        }
        dVar.b("acquirer", j10);
        dVar.b("amount", d0.trim(d0.str(this.f17024e, 10, 2)));
        dVar.b("authenticationStatus", d0.trim(this.f17028i));
        dVar.b("authorizationCode", d0.trim(this.f17029j));
        dVar.b(FirebaseAnalytics.Param.CURRENCY, d0.trim(this.f17030k));
        dVar.b("id", d0.trim(this.f17031l));
        dVar.b("receipt", d0.trim(this.f17032m));
        dVar.b("source", d0.trim(this.f17033n));
        dVar.b("stan", d0.trim(this.f17034o));
        dVar.b("terminal", d0.trim(this.f17035p));
        dVar.b("type", d0.trim(this.f17036q));
    }

    public void setgxTv_Sdtsdt_response_authorize_transaction_Acquirer(Sdtsdt_response_authorize_transaction_acquirer sdtsdt_response_authorize_transaction_acquirer) {
        this.f17020a = (byte) 0;
        this.f17021b = (byte) 0;
        this.f17037r = sdtsdt_response_authorize_transaction_acquirer;
    }

    public void setgxTv_Sdtsdt_response_authorize_transaction_Acquirer_SetNull() {
        this.f17020a = (byte) 1;
        this.f17037r = null;
    }

    public void setgxTv_Sdtsdt_response_authorize_transaction_Amount(BigDecimal bigDecimal) {
        this.f17021b = (byte) 0;
        this.f17024e = bigDecimal;
    }

    public void setgxTv_Sdtsdt_response_authorize_transaction_Authenticationstatus(String str) {
        this.f17021b = (byte) 0;
        this.f17028i = str;
    }

    public void setgxTv_Sdtsdt_response_authorize_transaction_Authorizationcode(String str) {
        this.f17021b = (byte) 0;
        this.f17029j = str;
    }

    public void setgxTv_Sdtsdt_response_authorize_transaction_Currency(String str) {
        this.f17021b = (byte) 0;
        this.f17030k = str;
    }

    public void setgxTv_Sdtsdt_response_authorize_transaction_Id(String str) {
        this.f17021b = (byte) 0;
        this.f17031l = str;
    }

    public void setgxTv_Sdtsdt_response_authorize_transaction_Receipt(String str) {
        this.f17021b = (byte) 0;
        this.f17032m = str;
    }

    public void setgxTv_Sdtsdt_response_authorize_transaction_Source(String str) {
        this.f17021b = (byte) 0;
        this.f17033n = str;
    }

    public void setgxTv_Sdtsdt_response_authorize_transaction_Stan(String str) {
        this.f17021b = (byte) 0;
        this.f17034o = str;
    }

    public void setgxTv_Sdtsdt_response_authorize_transaction_Terminal(String str) {
        this.f17021b = (byte) 0;
        this.f17035p = str;
    }

    public void setgxTv_Sdtsdt_response_authorize_transaction_Type(String str) {
        this.f17021b = (byte) 0;
        this.f17036q = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public Sdtsdt_response_authorize_transaction(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsdt_response_authorize_transaction");
        this.f17037r = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdt_response_authorize.transaction";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f17037r != null) {
            this.f17037r.writexml(kVar, "acquirer", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.s("amount", d0.trim(d0.strNoRound(this.f17024e, 10, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("authenticationStatus", this.f17028i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("authorizationCode", this.f17029j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s(FirebaseAnalytics.Param.CURRENCY, this.f17030k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("id", this.f17031l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("receipt", this.f17032m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("source", this.f17033n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("stan", this.f17034o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("terminal", this.f17035p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("type", this.f17036q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public Sdtsdt_response_authorize_transaction(u0 u0Var) {
        super(u0Var, "Sdtsdt_response_authorize_transaction");
        this.f17037r = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        Sdtsdt_response_authorize_transaction_acquirer sdtsdt_response_authorize_transaction_acquirer = this.f17037r;
        if (sdtsdt_response_authorize_transaction_acquirer != null) {
            AddObjectProperty("acquirer", sdtsdt_response_authorize_transaction_acquirer, false, false);
        }
        AddObjectProperty("amount", this.f17024e, false, false);
        AddObjectProperty("authenticationStatus", this.f17028i, false, false);
        AddObjectProperty("authorizationCode", this.f17029j, false, false);
        AddObjectProperty(FirebaseAnalytics.Param.CURRENCY, this.f17030k, false, false);
        AddObjectProperty("id", this.f17031l, false, false);
        AddObjectProperty("receipt", this.f17032m, false, false);
        AddObjectProperty("source", this.f17033n, false, false);
        AddObjectProperty("stan", this.f17034o, false, false);
        AddObjectProperty("terminal", this.f17035p, false, false);
        AddObjectProperty("type", this.f17036q, false, false);
    }
}
