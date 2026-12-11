package com.google.android.gms.internal.measurement;

import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class G6 implements I6 {

    /* renamed from: d, reason: collision with root package name */
    public static boolean f6852d;

    /* renamed from: a, reason: collision with root package name */
    public final m3.j f6853a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6854b;

    /* renamed from: c, reason: collision with root package name */
    public final C0833g0 f6855c;

    public G6(m3.j jVar) {
        C0833g0 c0833g0 = C0833g0.f7336Y;
        this.f6853a = jVar;
        this.f6854b = Math.max(5, 10);
        this.f6855c = c0833g0;
    }

    @Override // com.google.android.gms.internal.measurement.I6
    public final void zza() {
        synchronized (G6.class) {
            try {
                if (!f6852d) {
                    RunnableC1016z6 runnableC1016z6 = new RunnableC1016z6(3, this);
                    long j = this.f6854b;
                    TimeUnit timeUnit = TimeUnit.MINUTES;
                    r3.S s6 = (r3.S) this.f6853a.get();
                    F6 f6 = new F6(this, runnableC1016z6, s6, j);
                    r3.W w3 = (r3.W) s6;
                    w3.getClass();
                    r3.a0 a0Var = new r3.a0(Executors.callable(f6, null));
                    r3.U u3 = new r3.U(a0Var, w3.f11642T.schedule(a0Var, j, timeUnit));
                    u3.addListener(new RunnableC1016z6(1, u3), r3.C.f11609S);
                    f6852d = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
