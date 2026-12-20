package androidx.lifecycle;

import android.os.Looper;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: androidx.lifecycle.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LiveData.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1499w<T> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Object f15328k = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f15329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p285s.b<A<? super T>, AbstractC1499w<T>.d> f15330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15331c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f15332d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Object f15333e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile Object f15334f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f15335g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f15336h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f15337i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f15338j;

    /* JADX INFO: renamed from: androidx.lifecycle.w$a */
    /* JADX INFO: compiled from: LiveData.java */
    public class a implements Runnable {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            Object obj;
            synchronized (AbstractC1499w.this.f15329a) {
                obj = AbstractC1499w.this.f15334f;
                AbstractC1499w.this.f15334f = AbstractC1499w.f15328k;
            }
            AbstractC1499w.this.k(obj);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.w$b */
    /* JADX INFO: compiled from: LiveData.java */
    public class b extends AbstractC1499w<T>.d {
        public b(AbstractC1499w abstractC1499w, A<? super T> a10) {
            super(a10);
        }

        @Override // androidx.lifecycle.AbstractC1499w.d
        public final boolean e() {
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.w$c */
    /* JADX INFO: compiled from: LiveData.java */
    public class c extends AbstractC1499w<T>.d implements InterfaceC1492o {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final InterfaceC1494q f15340e;

        public c(InterfaceC1494q interfaceC1494q, A<? super T> a10) {
            super(a10);
            this.f15340e = interfaceC1494q;
        }

        @Override // androidx.lifecycle.InterfaceC1492o
        public final void b(InterfaceC1494q interfaceC1494q, Lifecycle.Event event) {
            InterfaceC1494q interfaceC1494q2 = this.f15340e;
            Lifecycle.State stateB = interfaceC1494q2.getLifecycle().b();
            if (stateB == Lifecycle.State.DESTROYED) {
                AbstractC1499w.this.i(this.f15342a);
                return;
            }
            Lifecycle.State state = null;
            while (state != stateB) {
                a(e());
                state = stateB;
                stateB = interfaceC1494q2.getLifecycle().b();
            }
        }

        @Override // androidx.lifecycle.AbstractC1499w.d
        public final void c() {
            this.f15340e.getLifecycle().c(this);
        }

        @Override // androidx.lifecycle.AbstractC1499w.d
        public final boolean d(InterfaceC1494q interfaceC1494q) {
            return this.f15340e == interfaceC1494q;
        }

        @Override // androidx.lifecycle.AbstractC1499w.d
        public final boolean e() {
            return this.f15340e.getLifecycle().b().isAtLeast(Lifecycle.State.STARTED);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.w$d */
    /* JADX INFO: compiled from: LiveData.java */
    public abstract class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final A<? super T> f15342a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f15343b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f15344c = -1;

        public d(A<? super T> a10) {
            this.f15342a = a10;
        }

        public final void a(boolean z10) {
            if (z10 == this.f15343b) {
                return;
            }
            this.f15343b = z10;
            int i10 = z10 ? 1 : -1;
            AbstractC1499w abstractC1499w = AbstractC1499w.this;
            int i11 = abstractC1499w.f15331c;
            abstractC1499w.f15331c = i10 + i11;
            if (!abstractC1499w.f15332d) {
                abstractC1499w.f15332d = true;
                while (true) {
                    try {
                        int i12 = abstractC1499w.f15331c;
                        if (i11 == i12) {
                            break;
                        }
                        boolean z11 = i11 == 0 && i12 > 0;
                        boolean z12 = i11 > 0 && i12 == 0;
                        if (z11) {
                            abstractC1499w.g();
                        } else if (z12) {
                            abstractC1499w.h();
                        }
                        i11 = i12;
                    } catch (Throwable th) {
                        abstractC1499w.f15332d = false;
                        throw th;
                    }
                }
                abstractC1499w.f15332d = false;
            }
            if (this.f15343b) {
                abstractC1499w.c(this);
            }
        }

        public void c() {
        }

        public boolean d(InterfaceC1494q interfaceC1494q) {
            return false;
        }

        public abstract boolean e();
    }

    public AbstractC1499w() {
        this.f15329a = new Object();
        this.f15330b = new p285s.b<>();
        this.f15331c = 0;
        Object obj = f15328k;
        this.f15334f = obj;
        this.f15338j = new a();
        this.f15333e = obj;
        this.f15335g = -1;
    }

    public AbstractC1499w(T t10) {
        this.f15329a = new Object();
        this.f15330b = new p285s.b<>();
        this.f15331c = 0;
        this.f15334f = f15328k;
        this.f15338j = new a();
        this.f15333e = t10;
        this.f15335g = 0;
    }

    public static void a(String str) {
        p269r.b.a().f35420a.getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(android.support.v4.media.session.c.k("Cannot invoke ", str, " on a background thread"));
        }
    }

    public final void b(AbstractC1499w<T>.d dVar) {
        if (dVar.f15343b) {
            if (!dVar.e()) {
                dVar.a(false);
                return;
            }
            int i10 = dVar.f15344c;
            int i11 = this.f15335g;
            if (i10 >= i11) {
                return;
            }
            dVar.f15344c = i11;
            dVar.f15342a.a((Object) this.f15333e);
        }
    }

    public final void c(AbstractC1499w<T>.d dVar) {
        if (this.f15336h) {
            this.f15337i = true;
            return;
        }
        this.f15336h = true;
        do {
            this.f15337i = false;
            if (dVar != null) {
                b(dVar);
                dVar = null;
            } else {
                p285s.b<A<? super T>, AbstractC1499w<T>.d> bVar = this.f15330b;
                bVar.getClass();
                s.b.d dVar2 = new s.b.d();
                bVar.f35723c.put(dVar2, Boolean.FALSE);
                while (dVar2.hasNext()) {
                    b((d) ((Map.Entry) dVar2.next()).getValue());
                    if (this.f15337i) {
                        break;
                    }
                }
            }
        } while (this.f15337i);
        this.f15336h = false;
    }

    public T d() {
        T t10 = (T) this.f15333e;
        if (t10 != f15328k) {
            return t10;
        }
        return null;
    }

    public final void e(InterfaceC1494q interfaceC1494q, A<? super T> a10) {
        AbstractC1499w<T>.d dVar;
        a("observe");
        if (interfaceC1494q.getLifecycle().b() == Lifecycle.State.DESTROYED) {
            return;
        }
        c cVar = new c(interfaceC1494q, a10);
        p285s.b<A<? super T>, AbstractC1499w<T>.d> bVar = this.f15330b;
        s.b.c<A<? super T>, AbstractC1499w<T>.d> cVarB = bVar.b(a10);
        if (cVarB != null) {
            dVar = cVarB.f35726b;
        } else {
            s.b.c<K, V> cVar2 = new s.b.c<>(a10, cVar);
            bVar.f35724d++;
            s.b.c<A<? super T>, AbstractC1499w<T>.d> cVar3 = bVar.f35722b;
            if (cVar3 == 0) {
                bVar.f35721a = cVar2;
                bVar.f35722b = cVar2;
            } else {
                cVar3.f35727c = cVar2;
                cVar2.f35728d = cVar3;
                bVar.f35722b = cVar2;
            }
            dVar = null;
        }
        AbstractC1499w<T>.d dVar2 = dVar;
        if (dVar2 != null && !dVar2.d(interfaceC1494q)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (dVar2 != null) {
            return;
        }
        interfaceC1494q.getLifecycle().a(cVar);
    }

    public final void f(A<? super T> a10) {
        AbstractC1499w<T>.d dVar;
        a("observeForever");
        b bVar = new b(this, a10);
        p285s.b<A<? super T>, AbstractC1499w<T>.d> bVar2 = this.f15330b;
        s.b.c<A<? super T>, AbstractC1499w<T>.d> cVarB = bVar2.b(a10);
        if (cVarB != null) {
            dVar = cVarB.f35726b;
        } else {
            s.b.c<K, V> cVar = new s.b.c<>(a10, bVar);
            bVar2.f35724d++;
            s.b.c<A<? super T>, AbstractC1499w<T>.d> cVar2 = bVar2.f35722b;
            if (cVar2 == 0) {
                bVar2.f35721a = cVar;
                bVar2.f35722b = cVar;
            } else {
                cVar2.f35727c = cVar;
                cVar.f35728d = cVar2;
                bVar2.f35722b = cVar;
            }
            dVar = null;
        }
        AbstractC1499w<T>.d dVar2 = dVar;
        if (dVar2 instanceof c) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (dVar2 != null) {
            return;
        }
        bVar.a(true);
    }

    public void g() {
    }

    public void h() {
    }

    public void i(A<? super T> a10) {
        a("removeObserver");
        AbstractC1499w<T>.d dVarC = this.f15330b.c(a10);
        if (dVarC == null) {
            return;
        }
        dVarC.c();
        dVarC.a(false);
    }

    public final void j(InterfaceC1494q interfaceC1494q) {
        a("removeObservers");
        Iterator<Map.Entry<A<? super T>, AbstractC1499w<T>.d>> it = this.f15330b.iterator();
        while (true) {
            s.b.e eVar = (s.b.e) it;
            if (!eVar.hasNext()) {
                return;
            }
            Map.Entry entry = (Map.Entry) eVar.next();
            if (((d) entry.getValue()).d(interfaceC1494q)) {
                i((A) entry.getKey());
            }
        }
    }

    public void k(T t10) {
        a("setValue");
        this.f15335g++;
        this.f15333e = t10;
        c(null);
    }
}
