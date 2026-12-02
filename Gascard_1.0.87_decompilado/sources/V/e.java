package V;

import B.n0;
import L.g;
import androidx.lifecycle.EnumC0717o;
import androidx.lifecycle.InterfaceC0722u;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import m0.AbstractC1394c;
import z.C1931a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: f, reason: collision with root package name */
    public static final Object f4546f = new Object();

    /* renamed from: g, reason: collision with root package name */
    public static e f4547g;

    /* renamed from: a, reason: collision with root package name */
    public final Object f4548a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f4549b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f4550c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayDeque f4551d = new ArrayDeque();

    /* renamed from: e, reason: collision with root package name */
    public C1931a f4552e;

    public final void a(b bVar, n0 n0Var, C1931a c1931a) {
        boolean z3;
        synchronized (this.f4548a) {
            try {
                AbstractC1394c.b(!((List) n0Var.f275d).isEmpty());
                this.f4552e = c1931a;
                InterfaceC0722u i6 = bVar.i();
                d c6 = c(i6);
                if (c6 == null) {
                    return;
                }
                Set set = (Set) this.f4550c.get(c6);
                C1931a c1931a2 = this.f4552e;
                if (c1931a2 == null || c1931a2.b() != 2) {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        b bVar2 = (b) this.f4549b.get((a) it.next());
                        bVar2.getClass();
                        if (!bVar2.equals(bVar) && !bVar2.q().isEmpty()) {
                            synchronized (bVar2.f4538H) {
                                n0 n0Var2 = bVar2.f4542X;
                                if (n0Var2 == null) {
                                    z3 = false;
                                } else {
                                    z3 = n0Var2.f272a;
                                }
                            }
                            if (!z3 && !n0Var.f272a) {
                                bVar2.s();
                            } else {
                                throw new IllegalArgumentException("Multiple LifecycleCameras with use cases are registered to the same LifecycleOwner. Please unbind first.");
                            }
                        }
                    }
                }
                try {
                    bVar.c(n0Var);
                    if (i6.a().f6056c.a(EnumC0717o.STARTED)) {
                        f(i6);
                    }
                } catch (L.e e5) {
                    throw new IllegalArgumentException(e5);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final b b(InterfaceC0722u interfaceC0722u, g gVar) {
        boolean z3;
        synchronized (this.f4548a) {
            try {
                if (this.f4549b.get(new a(System.identityHashCode(interfaceC0722u), gVar.f1716Q)) == null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                AbstractC1394c.a("LifecycleCamera already exists for the given LifecycleOwner and set of cameras", z3);
                b bVar = new b(interfaceC0722u, gVar);
                if (((ArrayList) gVar.x()).isEmpty()) {
                    bVar.r();
                }
                if (interfaceC0722u.a().f6056c == EnumC0717o.DESTROYED) {
                    return bVar;
                }
                e(bVar);
                return bVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final d c(InterfaceC0722u interfaceC0722u) {
        synchronized (this.f4548a) {
            try {
                for (d dVar : this.f4550c.keySet()) {
                    if (interfaceC0722u.equals(dVar.f4545L)) {
                        return dVar;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean d(InterfaceC0722u interfaceC0722u) {
        synchronized (this.f4548a) {
            try {
                d c6 = c(interfaceC0722u);
                if (c6 == null) {
                    return false;
                }
                Iterator it = ((Set) this.f4550c.get(c6)).iterator();
                while (it.hasNext()) {
                    b bVar = (b) this.f4549b.get((a) it.next());
                    bVar.getClass();
                    if (!bVar.q().isEmpty()) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(b bVar) {
        Set hashSet;
        synchronized (this.f4548a) {
            try {
                InterfaceC0722u i6 = bVar.i();
                a aVar = new a(System.identityHashCode(i6), bVar.f4540M.f1716Q);
                d c6 = c(i6);
                if (c6 != null) {
                    hashSet = (Set) this.f4550c.get(c6);
                } else {
                    hashSet = new HashSet();
                }
                hashSet.add(aVar);
                this.f4549b.put(aVar, bVar);
                if (c6 == null) {
                    d dVar = new d(i6, this);
                    this.f4550c.put(dVar, hashSet);
                    i6.a().a(dVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f(InterfaceC0722u interfaceC0722u) {
        synchronized (this.f4548a) {
            try {
                if (!d(interfaceC0722u)) {
                    return;
                }
                if (this.f4551d.isEmpty()) {
                    this.f4551d.push(interfaceC0722u);
                } else {
                    C1931a c1931a = this.f4552e;
                    if (c1931a == null || c1931a.b() != 2) {
                        InterfaceC0722u interfaceC0722u2 = (InterfaceC0722u) this.f4551d.peek();
                        if (!interfaceC0722u.equals(interfaceC0722u2)) {
                            h(interfaceC0722u2);
                            this.f4551d.remove(interfaceC0722u);
                            this.f4551d.push(interfaceC0722u);
                        }
                    }
                }
                l(interfaceC0722u);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g(InterfaceC0722u interfaceC0722u) {
        synchronized (this.f4548a) {
            try {
                this.f4551d.remove(interfaceC0722u);
                h(interfaceC0722u);
                if (!this.f4551d.isEmpty()) {
                    l((InterfaceC0722u) this.f4551d.peek());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(InterfaceC0722u interfaceC0722u) {
        synchronized (this.f4548a) {
            try {
                d c6 = c(interfaceC0722u);
                if (c6 == null) {
                    return;
                }
                Iterator it = ((Set) this.f4550c.get(c6)).iterator();
                while (it.hasNext()) {
                    b bVar = (b) this.f4549b.get((a) it.next());
                    bVar.getClass();
                    bVar.r();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.Set] */
    public final void i(HashSet hashSet) {
        HashSet hashSet2 = hashSet;
        synchronized (this.f4548a) {
            if (hashSet == null) {
                try {
                    hashSet2 = this.f4549b.keySet();
                } catch (Throwable th) {
                    throw th;
                }
            }
            Iterator it = hashSet2.iterator();
            while (it.hasNext()) {
                b bVar = (b) this.f4549b.get((a) it.next());
                if (bVar != null) {
                    bVar.s();
                    g(bVar.i());
                }
            }
        }
    }

    public final void j(b bVar) {
        synchronized (this.f4548a) {
            try {
                InterfaceC0722u i6 = bVar.i();
                a aVar = new a(System.identityHashCode(i6), bVar.f4540M.f1716Q);
                this.f4549b.remove(aVar);
                HashSet hashSet = new HashSet();
                for (d dVar : this.f4550c.keySet()) {
                    if (i6.equals(dVar.f4545L)) {
                        Set set = (Set) this.f4550c.get(dVar);
                        set.remove(aVar);
                        if (set.isEmpty()) {
                            hashSet.add(dVar.f4545L);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    k((InterfaceC0722u) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k(InterfaceC0722u interfaceC0722u) {
        synchronized (this.f4548a) {
            try {
                d c6 = c(interfaceC0722u);
                if (c6 == null) {
                    return;
                }
                g(interfaceC0722u);
                Iterator it = ((Set) this.f4550c.get(c6)).iterator();
                while (it.hasNext()) {
                    this.f4549b.remove((a) it.next());
                }
                this.f4550c.remove(c6);
                c6.f4545L.a().b(c6);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void l(InterfaceC0722u interfaceC0722u) {
        synchronized (this.f4548a) {
            try {
                Iterator it = ((Set) this.f4550c.get(c(interfaceC0722u))).iterator();
                while (it.hasNext()) {
                    b bVar = (b) this.f4549b.get((a) it.next());
                    bVar.getClass();
                    if (!bVar.q().isEmpty()) {
                        bVar.t();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
