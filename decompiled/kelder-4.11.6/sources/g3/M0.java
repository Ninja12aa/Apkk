package g3;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class M0 implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f9207S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f9208T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ T0 f9209U;

    public M0(T0 t02, AtomicReference atomicReference, int i5) {
        this.f9207S = i5;
        switch (i5) {
            case 1:
                this.f9208T = atomicReference;
                Objects.requireNonNull(t02);
                this.f9209U = t02;
                break;
            case 2:
                this.f9208T = atomicReference;
                Objects.requireNonNull(t02);
                this.f9209U = t02;
                break;
            default:
                this.f9208T = atomicReference;
                Objects.requireNonNull(t02);
                this.f9209U = t02;
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9207S) {
            case 0:
                AtomicReference atomicReference = this.f9208T;
                synchronized (atomicReference) {
                    try {
                        try {
                            C1396q0 c1396q0 = (C1396q0) this.f9209U.f2277S;
                            atomicReference.set(Boolean.valueOf(c1396q0.f9711V.N(c1396q0.q().I(), G.f9111a0)));
                        } finally {
                        }
                    } finally {
                    }
                }
                return;
            case 1:
                AtomicReference atomicReference2 = this.f9208T;
                synchronized (atomicReference2) {
                    try {
                        try {
                            C1396q0 c1396q02 = (C1396q0) this.f9209U.f2277S;
                            atomicReference2.set(c1396q02.f9711V.J(c1396q02.q().I(), G.f9114b0));
                        } finally {
                        }
                    } finally {
                    }
                }
                return;
            default:
                AtomicReference atomicReference3 = this.f9208T;
                synchronized (atomicReference3) {
                    try {
                        try {
                            C1396q0 c1396q03 = (C1396q0) this.f9209U.f2277S;
                            atomicReference3.set(Integer.valueOf(c1396q03.f9711V.L(c1396q03.q().I(), G.f9120d0)));
                        } finally {
                        }
                    } finally {
                    }
                }
                return;
        }
    }
}
