package com.genexus;

import com.genexus.xml.c;
import h2.o0;
import h2.p;
import h2.u0;
import l6.g;
import l6.t;
import l6.v;
import p6.a;
import p6.b;
import v6.n;

/* loaded from: classes.dex */
public class GxSilentTrnSdt extends c {

    /* renamed from: d, reason: collision with root package name */
    static final a f6363d = b.a(GxSilentTrnSdt.class);

    /* renamed from: a, reason: collision with root package name */
    t f6364a;

    /* renamed from: b, reason: collision with root package name */
    n f6365b;

    /* renamed from: c, reason: collision with root package name */
    o0 f6366c;

    public GxSilentTrnSdt() {
        super(v.f30554b.o(), "");
        this.f6365b = new n();
    }

    private void r() {
        t tVar = this.f6364a;
        if (tVar != null) {
            tVar.b(this, this.f6366c);
        }
    }

    private void s() {
        g gVar = v.f30561i;
        if (gVar != null) {
            t a10 = gVar.a();
            this.f6364a = a10;
            if (a10 != null) {
                a10.a(this, this.f6366c);
            }
        }
    }

    @Override // com.genexus.xml.c
    public boolean IsDirty(String str) {
        return this.f6365b.c(str.toLowerCase());
    }

    @Override // com.genexus.xml.c
    public boolean fromxml(String str) {
        return fromxml(str, "");
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return null;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
    }

    @Override // com.genexus.xml.c
    public boolean isVisitorStrategy(boolean z10) {
        return !z10;
    }

    public void k() {
        if (q() != null) {
            q().j("DLT");
            s();
            q().g();
            r();
        }
    }

    public boolean l() {
        return q() != null && q().i() == 1;
    }

    public boolean m() {
        if (q() == null) {
            return false;
        }
        s();
        boolean f10 = q().f();
        r();
        return f10;
    }

    public void n() {
        if (q() != null) {
            s();
            q().g();
            r();
        }
    }

    public void o(String str) {
        this.f6365b.i(str.toLowerCase(), "true");
    }

    public boolean p() {
        return q() != null && q().i() == 0;
    }

    public o0 q() {
        return this.f6366c;
    }

    public void t(o0 o0Var) {
        this.f6365b.b();
        this.f6366c = o0Var;
    }

    public GxSilentTrnSdt(int i10) {
        this(v.f30554b.o(), "");
    }

    @Override // com.genexus.xml.c
    public boolean fromxml(String str, p pVar, String str2) {
        try {
            boolean fromxml = super.fromxml(str, pVar, str2);
            if (q() != null) {
                q().h();
            }
            return fromxml;
        } catch (Exception e10) {
            h2.g.g("fromxml error", e10.getMessage(), pVar);
            return false;
        }
    }

    public GxSilentTrnSdt(int i10, u0 u0Var, String str) {
        super(i10, u0Var, str);
        this.f6365b = new n();
    }

    @Override // com.genexus.xml.c
    public boolean fromxml(String str, String str2) {
        return fromxml(str, null, "");
    }

    public GxSilentTrnSdt(u0 u0Var, String str) {
        super(u0Var, str);
        this.f6365b = new n();
    }
}
