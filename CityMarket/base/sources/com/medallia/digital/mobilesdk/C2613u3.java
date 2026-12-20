package com.medallia.digital.mobilesdk;

import java.security.SecureRandom;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.u3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2613u3 extends R2<Object> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f25361l = 100;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f25362m = 10000;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final double f25363n = 100.0d;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private a f25364k;

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.u3$a */
    public enum a {
        INTEGER,
        DOUBLE
    }

    public C2613u3(Q2 q10, M m10) {
        super(q10, m10);
    }

    private Object r() {
        SecureRandom secureRandom = new SecureRandom();
        return this.f25364k == a.DOUBLE ? Double.valueOf(((double) secureRandom.nextInt(10000)) / f25363n) : Integer.valueOf(secureRandom.nextInt(100));
    }

    public void a(a aVar) {
        this.f25364k = aVar;
    }

    @Override // com.medallia.digital.mobilesdk.L
    public CollectorContract c() {
        return U.a.f24372s;
    }

    @Override // com.medallia.digital.mobilesdk.R2
    public Object j() {
        Object objR = r();
        J1.b("SessionCalculatedPercentageCollector value: " + objR);
        return objR;
    }
}
