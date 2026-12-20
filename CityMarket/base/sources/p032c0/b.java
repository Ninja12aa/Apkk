package p032c0;

import A3.c;
import K.a;
import O.InterfaceC0969u;
import S.d;
import android.annotation.SuppressLint;
import android.util.Range;
import androidx.camera.core.AbstractC1428o;
import androidx.camera.core.B0;
import androidx.camera.core.InterfaceC1426m;
import androidx.camera.core.InterfaceC1427n;
import androidx.camera.core.InterfaceC1433u;
import androidx.camera.core.UseCase;
import androidx.camera.core.g0;
import androidx.camera.core.p0;
import androidx.lifecycle.B;
import androidx.lifecycle.InterfaceC1493p;
import androidx.lifecycle.InterfaceC1494q;
import androidx.lifecycle.Lifecycle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LifecycleCamera.java */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"UsesNonDefaultVisibleForTesting"})
public final class b implements InterfaceC1493p, InterfaceC1426m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC1494q f16417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f16418c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f16416a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f16419d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g0 f16420e = null;

    public b(InterfaceC1494q interfaceC1494q, d dVar, p0 p0Var) {
        this.f16417b = interfaceC1494q;
        this.f16418c = dVar;
        if (interfaceC1494q.getLifecycle().getF15315d().isAtLeast(Lifecycle.State.STARTED)) {
            dVar.q();
        } else {
            dVar.u();
        }
        interfaceC1494q.getLifecycle().a(this);
    }

    @Override // androidx.camera.core.InterfaceC1426m
    public final InterfaceC1433u a() {
        return this.f16418c.f6671a.f13684b;
    }

    public final void d(g0 g0Var) {
        synchronized (this.f16416a) {
            try {
                g0 g0Var2 = this.f16420e;
                if (g0Var2 == null) {
                    this.f16420e = g0Var;
                } else if (g0Var.f13618j) {
                    if (!g0Var2.f13618j) {
                        throw new IllegalStateException("Cannot bind use cases when a SessionConfig is already bound to this LifecycleOwner. Please unbind first");
                    }
                    ArrayList arrayList = new ArrayList(this.f16420e.f13953f);
                    arrayList.addAll(g0Var.f13953f);
                    this.f16420e = new g0(arrayList, g0Var.viewPort, g0Var.effects);
                } else {
                    if (g0Var2.f13618j) {
                        throw new IllegalStateException("Cannot bind the SessionConfig when use cases are bound to this LifecycleOwner already. Please unbind first");
                    }
                    this.f16420e = g0Var;
                    d dVar = this.f16418c;
                    dVar.B((ArrayList) dVar.y());
                }
                d dVar2 = this.f16418c;
                B0 b10 = g0Var.viewPort;
                synchronized (dVar2.f6682l) {
                    dVar2.f6678h = b10;
                }
                d dVar3 = this.f16418c;
                List<AbstractC1428o> list = g0Var.effects;
                synchronized (dVar3.f6682l) {
                    dVar3.f6679i = list;
                }
                synchronized (this.f16418c.f6682l) {
                }
                d dVar4 = this.f16418c;
                Range<Integer> range = g0Var.frameRateRange;
                synchronized (dVar4.f6682l) {
                    dVar4.f6680j = range;
                }
                InterfaceC0969u cameraInfoInternal = (InterfaceC0969u) a();
                a.C0049a c0049a = a.f4102b;
                c0049a.getClass();
                Intrinsics.checkNotNullParameter(g0Var, "<this>");
                Intrinsics.checkNotNullParameter(cameraInfoInternal, "cameraInfoInternal");
                a aVarA = a.C0049a.a(c0049a, g0Var, cameraInfoInternal);
                g0Var.f13956i.execute(new c(25, aVarA, g0Var));
                this.f16418c.b(g0Var.f13953f, aVarA);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final InterfaceC1427n f() {
        return this.f16418c.f6671a.f13685c;
    }

    @B(Lifecycle.Event.ON_DESTROY)
    public void onDestroy(InterfaceC1494q interfaceC1494q) {
        synchronized (this.f16416a) {
            d dVar = this.f16418c;
            dVar.B((ArrayList) dVar.y());
        }
    }

    @B(Lifecycle.Event.ON_PAUSE)
    public void onPause(InterfaceC1494q interfaceC1494q) {
        this.f16418c.f6671a.i(false);
    }

    @B(Lifecycle.Event.ON_RESUME)
    public void onResume(InterfaceC1494q interfaceC1494q) {
        this.f16418c.f6671a.i(true);
    }

    @B(Lifecycle.Event.ON_START)
    public void onStart(InterfaceC1494q interfaceC1494q) {
        synchronized (this.f16416a) {
            try {
                if (!this.f16419d) {
                    this.f16418c.q();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @B(Lifecycle.Event.ON_STOP)
    public void onStop(InterfaceC1494q interfaceC1494q) {
        synchronized (this.f16416a) {
            try {
                if (!this.f16419d) {
                    this.f16418c.u();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final InterfaceC1494q q() {
        InterfaceC1494q interfaceC1494q;
        synchronized (this.f16416a) {
            interfaceC1494q = this.f16417b;
        }
        return interfaceC1494q;
    }

    public final List<UseCase> r() {
        List<UseCase> listUnmodifiableList;
        synchronized (this.f16416a) {
            listUnmodifiableList = Collections.unmodifiableList(this.f16418c.y());
        }
        return listUnmodifiableList;
    }

    public final void s() {
        synchronized (this.f16416a) {
            try {
                if (this.f16419d) {
                    return;
                }
                onStop(this.f16417b);
                this.f16419d = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void t() {
        synchronized (this.f16416a) {
            List<UseCase> listY = this.f16418c.y();
            this.f16418c.B((ArrayList) listY);
            for (UseCase useCase : (ArrayList) listY) {
                if (useCase.o()) {
                    synchronized (useCase.f13570c) {
                    }
                }
            }
            this.f16420e = null;
        }
    }

    public final void u() {
        synchronized (this.f16416a) {
            try {
                if (this.f16419d) {
                    this.f16419d = false;
                    if (this.f16417b.getLifecycle().getF15315d().isAtLeast(Lifecycle.State.STARTED)) {
                        onStart(this.f16417b);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
