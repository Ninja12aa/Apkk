package g3;

import Y2.P7;
import android.os.Bundle;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class O0 implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f9265S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f9266T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ T0 f9267U;

    public /* synthetic */ O0(T0 t02, AtomicReference atomicReference, int i5, boolean z2) {
        this.f9265S = i5;
        this.f9267U = t02;
        this.f9266T = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9265S) {
            case 0:
                AtomicReference atomicReference = this.f9266T;
                synchronized (atomicReference) {
                    try {
                        try {
                            C1396q0 c1396q0 = (C1396q0) this.f9267U.f2277S;
                            atomicReference.set(Long.valueOf(c1396q0.f9711V.K(c1396q0.q().I(), G.f9117c0)));
                        } finally {
                        }
                    } finally {
                    }
                }
                return;
            case 1:
                AtomicReference atomicReference2 = this.f9266T;
                synchronized (atomicReference2) {
                    try {
                        try {
                            C1396q0 c1396q02 = (C1396q0) this.f9267U.f2277S;
                            atomicReference2.set(Double.valueOf(c1396q02.f9711V.M(c1396q02.q().I(), G.f9123e0)));
                        } finally {
                        }
                    } finally {
                    }
                }
                return;
            case 2:
                T0 t02 = this.f9267U;
                C1366g0 c1366g0 = ((C1396q0) t02.f2277S).f9712W;
                C1396q0.g(c1366g0);
                Bundle x6 = c1366g0.f9569f0.x();
                C1391o1 m6 = ((C1396q0) t02.f2277S).m();
                m6.C();
                m6.D();
                m6.Q(new P7(m6, this.f9266T, m6.S(false), x6, 7));
                return;
            default:
                C1391o1 m7 = ((C1396q0) this.f9267U.f2277S).m();
                E1 a3 = E1.a(EnumC1349a1.SGTM_CLIENT);
                m7.C();
                m7.D();
                m7.Q(new P7(m7, this.f9266T, m7.S(false), a3, 8));
                return;
        }
    }

    public O0(T0 t02, AtomicReference atomicReference, int i5) {
        this.f9265S = i5;
        switch (i5) {
            case 1:
                this.f9266T = atomicReference;
                Objects.requireNonNull(t02);
                this.f9267U = t02;
                break;
            default:
                this.f9266T = atomicReference;
                Objects.requireNonNull(t02);
                this.f9267U = t02;
                break;
        }
    }
}
