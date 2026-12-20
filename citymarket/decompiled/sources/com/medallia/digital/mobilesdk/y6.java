package com.medallia.digital.mobilesdk;

import com.medallia.digital.mobilesdk.s0;
import java.security.SecureRandom;

/* loaded from: classes3.dex */
class y6 extends w5<Object> {

    /* renamed from: l, reason: collision with root package name */
    private static final int f24802l = 100;

    /* renamed from: m, reason: collision with root package name */
    private static final int f24803m = 10000;

    /* renamed from: n, reason: collision with root package name */
    private static final double f24804n = 100.0d;

    /* renamed from: k, reason: collision with root package name */
    private a f24805k;

    enum a {
        INTEGER,
        DOUBLE
    }

    protected y6(v5 v5Var, n0 n0Var) {
        super(v5Var, n0Var);
    }

    private Object r() {
        return this.f24805k == a.DOUBLE ? Double.valueOf(r0.nextInt(10000) / f24804n) : Integer.valueOf(new SecureRandom().nextInt(100));
    }

    public void a(a aVar) {
        this.f24805k = aVar;
    }

    @Override // com.medallia.digital.mobilesdk.m0
    protected CollectorContract c() {
        return s0.a.f24308s;
    }

    @Override // com.medallia.digital.mobilesdk.w5
    protected Object j() {
        Object r10 = r();
        z3.b("SessionCalculatedPercentageCollector value: " + r10);
        return r10;
    }
}
