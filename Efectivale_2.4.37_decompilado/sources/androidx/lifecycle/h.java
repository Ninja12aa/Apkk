package androidx.lifecycle;

import androidx.lifecycle.e;
import h.b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class h extends e {

    /* renamed from: j, reason: collision with root package name */
    public static final a f3788j = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private final boolean f3789b;

    /* renamed from: c, reason: collision with root package name */
    private h.a f3790c;

    /* renamed from: d, reason: collision with root package name */
    private e.b f3791d;

    /* renamed from: e, reason: collision with root package name */
    private final WeakReference f3792e;

    /* renamed from: f, reason: collision with root package name */
    private int f3793f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f3794g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f3795h;

    /* renamed from: i, reason: collision with root package name */
    private ArrayList f3796i;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {
        public /* synthetic */ a(s5.f fVar) {
            this();
        }

        public final e.b a(e.b bVar, e.b bVar2) {
            s5.h.f(bVar, "state1");
            if (bVar2 != null && bVar2.compareTo(bVar) < 0) {
                return bVar2;
            }
            return bVar;
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private e.b f3797a;

        /* renamed from: b, reason: collision with root package name */
        private LifecycleEventObserver f3798b;

        public b(LifecycleObserver lifecycleObserver, e.b bVar) {
            s5.h.f(bVar, "initialState");
            s5.h.c(lifecycleObserver);
            this.f3798b = j.f(lifecycleObserver);
            this.f3797a = bVar;
        }

        public final void a(LifecycleOwner lifecycleOwner, e.a aVar) {
            s5.h.f(aVar, "event");
            e.b c7 = aVar.c();
            this.f3797a = h.f3788j.a(this.f3797a, c7);
            LifecycleEventObserver lifecycleEventObserver = this.f3798b;
            s5.h.c(lifecycleOwner);
            lifecycleEventObserver.c(lifecycleOwner, aVar);
            this.f3797a = c7;
        }

        public final e.b b() {
            return this.f3797a;
        }
    }

    private h(LifecycleOwner lifecycleOwner, boolean z6) {
        this.f3789b = z6;
        this.f3790c = new h.a();
        this.f3791d = e.b.INITIALIZED;
        this.f3796i = new ArrayList();
        this.f3792e = new WeakReference(lifecycleOwner);
    }

    private final void d(LifecycleOwner lifecycleOwner) {
        Iterator descendingIterator = this.f3790c.descendingIterator();
        s5.h.e(descendingIterator, "observerMap.descendingIterator()");
        while (descendingIterator.hasNext() && !this.f3795h) {
            Map.Entry entry = (Map.Entry) descendingIterator.next();
            s5.h.e(entry, "next()");
            LifecycleObserver lifecycleObserver = (LifecycleObserver) entry.getKey();
            b bVar = (b) entry.getValue();
            while (bVar.b().compareTo(this.f3791d) > 0 && !this.f3795h && this.f3790c.contains(lifecycleObserver)) {
                e.a a7 = e.a.Companion.a(bVar.b());
                if (a7 != null) {
                    m(a7.c());
                    bVar.a(lifecycleOwner, a7);
                    l();
                } else {
                    throw new IllegalStateException("no event down from " + bVar.b());
                }
            }
        }
    }

    private final e.b e(LifecycleObserver lifecycleObserver) {
        e.b bVar;
        b bVar2;
        Map.Entry h6 = this.f3790c.h(lifecycleObserver);
        e.b bVar3 = null;
        if (h6 != null && (bVar2 = (b) h6.getValue()) != null) {
            bVar = bVar2.b();
        } else {
            bVar = null;
        }
        if (!this.f3796i.isEmpty()) {
            bVar3 = (e.b) this.f3796i.get(r0.size() - 1);
        }
        a aVar = f3788j;
        return aVar.a(aVar.a(this.f3791d, bVar), bVar3);
    }

    private final void f(String str) {
        if (this.f3789b && !g.c.g().b()) {
            throw new IllegalStateException(("Method " + str + " must be called on the main thread").toString());
        }
    }

    private final void g(LifecycleOwner lifecycleOwner) {
        b.d c7 = this.f3790c.c();
        s5.h.e(c7, "observerMap.iteratorWithAdditions()");
        while (c7.hasNext() && !this.f3795h) {
            Map.Entry entry = (Map.Entry) c7.next();
            LifecycleObserver lifecycleObserver = (LifecycleObserver) entry.getKey();
            b bVar = (b) entry.getValue();
            while (bVar.b().compareTo(this.f3791d) < 0 && !this.f3795h && this.f3790c.contains(lifecycleObserver)) {
                m(bVar.b());
                e.a b7 = e.a.Companion.b(bVar.b());
                if (b7 != null) {
                    bVar.a(lifecycleOwner, b7);
                    l();
                } else {
                    throw new IllegalStateException("no event up from " + bVar.b());
                }
            }
        }
    }

    private final boolean i() {
        if (this.f3790c.size() == 0) {
            return true;
        }
        Map.Entry a7 = this.f3790c.a();
        s5.h.c(a7);
        e.b b7 = ((b) a7.getValue()).b();
        Map.Entry d6 = this.f3790c.d();
        s5.h.c(d6);
        e.b b8 = ((b) d6.getValue()).b();
        if (b7 == b8 && this.f3791d == b8) {
            return true;
        }
        return false;
    }

    private final void k(e.b bVar) {
        e.b bVar2 = this.f3791d;
        if (bVar2 != bVar) {
            if (bVar2 == e.b.INITIALIZED && bVar == e.b.DESTROYED) {
                throw new IllegalStateException(("no event down from " + this.f3791d + " in component " + this.f3792e.get()).toString());
            }
            this.f3791d = bVar;
            if (!this.f3794g && this.f3793f == 0) {
                this.f3794g = true;
                o();
                this.f3794g = false;
                if (this.f3791d == e.b.DESTROYED) {
                    this.f3790c = new h.a();
                    return;
                }
                return;
            }
            this.f3795h = true;
        }
    }

    private final void l() {
        this.f3796i.remove(r0.size() - 1);
    }

    private final void m(e.b bVar) {
        this.f3796i.add(bVar);
    }

    private final void o() {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.f3792e.get();
        if (lifecycleOwner != null) {
            while (!i()) {
                this.f3795h = false;
                e.b bVar = this.f3791d;
                Map.Entry a7 = this.f3790c.a();
                s5.h.c(a7);
                if (bVar.compareTo(((b) a7.getValue()).b()) < 0) {
                    d(lifecycleOwner);
                }
                Map.Entry d6 = this.f3790c.d();
                if (!this.f3795h && d6 != null && this.f3791d.compareTo(((b) d6.getValue()).b()) > 0) {
                    g(lifecycleOwner);
                }
            }
            this.f3795h = false;
            return;
        }
        throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
    }

    @Override // androidx.lifecycle.e
    public void a(LifecycleObserver lifecycleObserver) {
        LifecycleOwner lifecycleOwner;
        boolean z6;
        s5.h.f(lifecycleObserver, "observer");
        f("addObserver");
        e.b bVar = this.f3791d;
        e.b bVar2 = e.b.DESTROYED;
        if (bVar != bVar2) {
            bVar2 = e.b.INITIALIZED;
        }
        b bVar3 = new b(lifecycleObserver, bVar2);
        if (((b) this.f3790c.f(lifecycleObserver, bVar3)) != null || (lifecycleOwner = (LifecycleOwner) this.f3792e.get()) == null) {
            return;
        }
        if (this.f3793f == 0 && !this.f3794g) {
            z6 = false;
        } else {
            z6 = true;
        }
        e.b e6 = e(lifecycleObserver);
        this.f3793f++;
        while (bVar3.b().compareTo(e6) < 0 && this.f3790c.contains(lifecycleObserver)) {
            m(bVar3.b());
            e.a b7 = e.a.Companion.b(bVar3.b());
            if (b7 != null) {
                bVar3.a(lifecycleOwner, b7);
                l();
                e6 = e(lifecycleObserver);
            } else {
                throw new IllegalStateException("no event up from " + bVar3.b());
            }
        }
        if (!z6) {
            o();
        }
        this.f3793f--;
    }

    @Override // androidx.lifecycle.e
    public e.b b() {
        return this.f3791d;
    }

    @Override // androidx.lifecycle.e
    public void c(LifecycleObserver lifecycleObserver) {
        s5.h.f(lifecycleObserver, "observer");
        f("removeObserver");
        this.f3790c.g(lifecycleObserver);
    }

    public void h(e.a aVar) {
        s5.h.f(aVar, "event");
        f("handleLifecycleEvent");
        k(aVar.c());
    }

    public void j(e.b bVar) {
        s5.h.f(bVar, "state");
        f("markState");
        n(bVar);
    }

    public void n(e.b bVar) {
        s5.h.f(bVar, "state");
        f("setCurrentState");
        k(bVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(LifecycleOwner lifecycleOwner) {
        this(lifecycleOwner, true);
        s5.h.f(lifecycleOwner, "provider");
    }
}
