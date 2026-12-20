package p032c0;

import D0.f;
import Q.e;
import S.d;
import androidx.camera.core.C1432t;
import androidx.camera.core.g0;
import androidx.camera.core.h0;
import androidx.camera.core.p0;
import androidx.lifecycle.B;
import androidx.lifecycle.InterfaceC1493p;
import androidx.lifecycle.InterfaceC1494q;
import androidx.lifecycle.Lifecycle;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: LifecycleCameraRepository.java */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f16437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f16438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f16439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayDeque<InterfaceC1494q> f16440d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public I.a f16441e;

    /* JADX INFO: compiled from: LifecycleCameraRepository.java */
    public static abstract class a {
        public abstract C1432t a();

        public abstract int b();
    }

    /* JADX INFO: compiled from: LifecycleCameraRepository.java */
    public static class b implements InterfaceC1493p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final g f16442a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final InterfaceC1494q f16443b;

        public b(InterfaceC1494q interfaceC1494q, g gVar) {
            this.f16443b = interfaceC1494q;
            this.f16442a = gVar;
        }

        @B(Lifecycle.Event.ON_DESTROY)
        public void onDestroy(InterfaceC1494q interfaceC1494q) {
            this.f16442a.l(interfaceC1494q);
        }

        @B(Lifecycle.Event.ON_START)
        public void onStart(InterfaceC1494q interfaceC1494q) {
            this.f16442a.g(interfaceC1494q);
        }

        @B(Lifecycle.Event.ON_STOP)
        public void onStop(InterfaceC1494q interfaceC1494q) {
            this.f16442a.h(interfaceC1494q);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g() {
        this(0);
        Object obj = e.f6074a;
    }

    public g(int i10) {
        this.f16437a = new Object();
        this.f16438b = new HashMap();
        this.f16439c = new HashMap();
        this.f16440d = new ArrayDeque<>();
    }

    public final void a(p032c0.b bVar, g0 g0Var, I.a aVar) {
        boolean z10;
        synchronized (this.f16437a) {
            try {
                f.b(!g0Var.f13953f.isEmpty());
                this.f16441e = aVar;
                InterfaceC1494q interfaceC1494qQ = bVar.q();
                e(interfaceC1494qQ);
                b bVarC = c(interfaceC1494qQ);
                if (bVarC == null) {
                    return;
                }
                Set set = (Set) this.f16439c.get(bVarC);
                I.a aVar2 = this.f16441e;
                if (aVar2 == null || aVar2.a() != 2) {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        p032c0.b bVar2 = (p032c0.b) this.f16438b.get((a) it.next());
                        bVar2.getClass();
                        if (!bVar2.equals(bVar) && !bVar2.r().isEmpty()) {
                            synchronized (bVar2.f16416a) {
                                g0 g0Var2 = bVar2.f16420e;
                                z10 = g0Var2 == null ? false : g0Var2.f13618j;
                            }
                            if (z10 || g0Var.f13618j) {
                                throw new IllegalArgumentException("Multiple LifecycleCameras with use cases are registered to the same LifecycleOwner. Please unbind first.");
                            }
                            bVar2.t();
                        }
                    }
                }
                try {
                    bVar.d(g0Var);
                    if (interfaceC1494qQ.getLifecycle().getF15315d().isAtLeast(Lifecycle.State.STARTED)) {
                        g(interfaceC1494qQ);
                    }
                } catch (d.a e10) {
                    throw new IllegalArgumentException(e10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final p032c0.b b(InterfaceC1494q interfaceC1494q, d dVar, p0 p0Var) {
        synchronized (this.f16437a) {
            try {
                f.a("LifecycleCamera already exists for the given LifecycleOwner and set of cameras", this.f16438b.get(new p032c0.a(System.identityHashCode(interfaceC1494q), dVar.f6674d)) == null);
                p032c0.b bVar = new p032c0.b(interfaceC1494q, dVar, p0Var);
                if (((ArrayList) dVar.y()).isEmpty()) {
                    bVar.s();
                }
                if (interfaceC1494q.getLifecycle().getF15315d() == Lifecycle.State.DESTROYED) {
                    return bVar;
                }
                f(bVar);
                return bVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final b c(InterfaceC1494q interfaceC1494q) {
        synchronized (this.f16437a) {
            try {
                for (b bVar : this.f16439c.keySet()) {
                    if (interfaceC1494q.equals(bVar.f16443b)) {
                        return bVar;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean d(InterfaceC1494q interfaceC1494q) {
        synchronized (this.f16437a) {
            try {
                b bVarC = c(interfaceC1494q);
                if (bVarC == null) {
                    return false;
                }
                Iterator it = ((Set) this.f16439c.get(bVarC)).iterator();
                while (it.hasNext()) {
                    p032c0.b bVar = (p032c0.b) this.f16438b.get((a) it.next());
                    bVar.getClass();
                    if (!bVar.r().isEmpty()) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(InterfaceC1494q interfaceC1494q) {
        HashMap map;
        androidx.camera.core.impl.a aVar;
        b bVarC = c(interfaceC1494q);
        if (bVarC == null) {
            return;
        }
        HashSet hashSet = new HashSet();
        Set set = (Set) this.f16439c.get(bVarC);
        Objects.requireNonNull(set);
        Iterator it = set.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            map = this.f16438b;
            if (!zHasNext) {
                break;
            }
            a aVar2 = (a) it.next();
            p032c0.b bVar = (p032c0.b) map.get(aVar2);
            if (bVar != null) {
                d dVar = bVar.f16418c;
                if (dVar.f6671a.f13683a.j() || ((aVar = dVar.f6672b) != null && aVar.f13683a.j())) {
                    hashSet.add(aVar2);
                }
            }
        }
        if (hashSet.isEmpty()) {
            return;
        }
        h0.f("LifecycleCameraRepository", "Removing " + hashSet.size() + " stale LifecycleCamera(s).");
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            p032c0.b bVar2 = (p032c0.b) map.get((a) it2.next());
            Objects.requireNonNull(bVar2);
            k(bVar2);
        }
    }

    public final void f(p032c0.b bVar) {
        synchronized (this.f16437a) {
            try {
                InterfaceC1494q interfaceC1494qQ = bVar.q();
                p032c0.a aVar = new p032c0.a(System.identityHashCode(interfaceC1494qQ), bVar.f16418c.f6674d);
                b bVarC = c(interfaceC1494qQ);
                Set hashSet = bVarC != null ? (Set) this.f16439c.get(bVarC) : new HashSet();
                hashSet.add(aVar);
                this.f16438b.put(aVar, bVar);
                if (bVarC == null) {
                    b bVar2 = new b(interfaceC1494qQ, this);
                    this.f16439c.put(bVar2, hashSet);
                    interfaceC1494qQ.getLifecycle().a(bVar2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g(InterfaceC1494q interfaceC1494q) {
        synchronized (this.f16437a) {
            try {
                if (d(interfaceC1494q)) {
                    if (this.f16440d.isEmpty()) {
                        this.f16440d.push(interfaceC1494q);
                    } else {
                        I.a aVar = this.f16441e;
                        if (aVar == null || aVar.a() != 2) {
                            InterfaceC1494q interfaceC1494qPeek = this.f16440d.peek();
                            if (!interfaceC1494q.equals(interfaceC1494qPeek)) {
                                i(interfaceC1494qPeek);
                                this.f16440d.remove(interfaceC1494q);
                                this.f16440d.push(interfaceC1494q);
                            }
                        }
                    }
                    m(interfaceC1494q);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(InterfaceC1494q interfaceC1494q) {
        synchronized (this.f16437a) {
            try {
                this.f16440d.remove(interfaceC1494q);
                i(interfaceC1494q);
                if (!this.f16440d.isEmpty()) {
                    m(this.f16440d.peek());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i(InterfaceC1494q interfaceC1494q) {
        synchronized (this.f16437a) {
            try {
                b bVarC = c(interfaceC1494q);
                if (bVarC == null) {
                    return;
                }
                Iterator it = ((Set) this.f16439c.get(bVarC)).iterator();
                while (it.hasNext()) {
                    p032c0.b bVar = (p032c0.b) this.f16438b.get((a) it.next());
                    bVar.getClass();
                    bVar.s();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j(HashSet hashSet) {
        Set setKeySet = hashSet;
        synchronized (this.f16437a) {
            if (hashSet == null) {
                try {
                    setKeySet = this.f16438b.keySet();
                } catch (Throwable th) {
                    throw th;
                }
            }
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                p032c0.b bVar = (p032c0.b) this.f16438b.get((a) it.next());
                if (bVar != null) {
                    bVar.t();
                    h(bVar.q());
                }
            }
        }
    }

    public final void k(p032c0.b bVar) {
        synchronized (this.f16437a) {
            try {
                InterfaceC1494q interfaceC1494qQ = bVar.q();
                p032c0.a aVar = new p032c0.a(System.identityHashCode(interfaceC1494qQ), bVar.f16418c.f6674d);
                this.f16438b.remove(aVar);
                HashSet hashSet = new HashSet();
                for (b bVar2 : this.f16439c.keySet()) {
                    if (interfaceC1494qQ.equals(bVar2.f16443b)) {
                        Set set = (Set) this.f16439c.get(bVar2);
                        set.remove(aVar);
                        if (set.isEmpty()) {
                            hashSet.add(bVar2.f16443b);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    l((InterfaceC1494q) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void l(InterfaceC1494q interfaceC1494q) {
        synchronized (this.f16437a) {
            try {
                b bVarC = c(interfaceC1494q);
                if (bVarC == null) {
                    return;
                }
                h(interfaceC1494q);
                Iterator it = ((Set) this.f16439c.get(bVarC)).iterator();
                while (it.hasNext()) {
                    this.f16438b.remove((a) it.next());
                }
                this.f16439c.remove(bVarC);
                bVarC.f16443b.getLifecycle().c(bVarC);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void m(InterfaceC1494q interfaceC1494q) {
        synchronized (this.f16437a) {
            try {
                Iterator it = ((Set) this.f16439c.get(c(interfaceC1494q))).iterator();
                while (it.hasNext()) {
                    p032c0.b bVar = (p032c0.b) this.f16438b.get((a) it.next());
                    bVar.getClass();
                    if (!bVar.r().isEmpty()) {
                        bVar.u();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
