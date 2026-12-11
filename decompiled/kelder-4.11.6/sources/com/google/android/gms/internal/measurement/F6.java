package com.google.android.gms.internal.measurement;

import g3.C1352b1;
import g3.C1361e1;
import g3.C1391o1;
import g3.C1396q0;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class F6 implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f6834S = 0;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ long f6835T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Object f6836U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ Object f6837V;

    public F6(G6 g6, RunnableC1016z6 runnableC1016z6, r3.S s6, long j) {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        this.f6836U = runnableC1016z6;
        this.f6837V = s6;
        this.f6835T = j;
        Objects.requireNonNull(g6);
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6834S) {
            case 0:
                ((RunnableC1016z6) this.f6836U).run();
                r3.W w3 = (r3.W) ((r3.S) this.f6837V);
                TimeUnit timeUnit = TimeUnit.MINUTES;
                w3.getClass();
                r3.a0 a0Var = new r3.a0(Executors.callable(this, null));
                r3.U u3 = new r3.U(a0Var, w3.f11642T.schedule(a0Var, this.f6835T, timeUnit));
                u3.addListener(new RunnableC1016z6(1, u3), r3.C.f11609S);
                break;
            default:
                C1352b1 c1352b1 = (C1352b1) this.f6836U;
                long j = this.f6835T;
                C1361e1 c1361e1 = (C1361e1) this.f6837V;
                c1361e1.L(c1352b1, false, j);
                c1361e1.f9533W = null;
                C1391o1 m6 = ((C1396q0) c1361e1.f2277S).m();
                m6.C();
                m6.D();
                m6.Q(new r3.I(m6, (C1352b1) null));
                break;
        }
    }

    public F6(C1361e1 c1361e1, C1352b1 c1352b1, long j) {
        this.f6836U = c1352b1;
        this.f6835T = j;
        Objects.requireNonNull(c1361e1);
        this.f6837V = c1361e1;
    }
}
