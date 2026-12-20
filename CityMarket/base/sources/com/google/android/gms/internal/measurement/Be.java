package com.google.android.gms.internal.measurement;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Be extends AbstractC1565af {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Be f17314a = new Be();

    private Be() {
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1565af
    public final void a(zzvj zzvjVar) {
        zzvjVar.getClass();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1565af
    public final Ne b(C1733ke c1733ke, String str, Executor executor, Dd dd2, zzvj zzvjVar) {
        A1 a1A;
        zzvjVar.getClass();
        if (c1733ke.f18126f) {
            a1A = A1.a();
        } else {
            A1 a10 = A1.f17265b;
            int i10 = C1585c1.f17929a;
            a1A = A1.f17266c;
        }
        C1667gf c1667gf = new C1667gf(c1733ke.f18122b, a1A);
        return new Ne(str, com.google.common.util.concurrent.t.c(c1733ke.f18121a), c1667gf, executor, dd2, c1733ke.f18123c, new Ef());
    }
}
