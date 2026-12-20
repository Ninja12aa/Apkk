package com.onesignal;

/* loaded from: classes3.dex */
class r1 {

    /* renamed from: b, reason: collision with root package name */
    private static final Object f25541b = new Object();

    /* renamed from: a, reason: collision with root package name */
    private q1 f25542a;

    r1() {
    }

    public q1 a(d4 d4Var, g3 g3Var, e2 e2Var, a3 a3Var, g7.a aVar) {
        if (this.f25542a == null) {
            synchronized (f25541b) {
                try {
                    if (this.f25542a == null) {
                        this.f25542a = new q1(d4Var, g3Var, e2Var, a3Var, aVar);
                    }
                } finally {
                }
            }
        }
        return this.f25542a;
    }
}
