package kotlinx.coroutines.internal;

import ia.l0;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes3.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    static final /* synthetic */ AtomicReferenceFieldUpdater f30357a = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "_next");

    /* renamed from: b, reason: collision with root package name */
    static final /* synthetic */ AtomicReferenceFieldUpdater f30358b = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "_prev");

    /* renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f30359c = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "_removedRef");
    volatile /* synthetic */ Object _next = this;
    volatile /* synthetic */ Object _prev = this;
    private volatile /* synthetic */ Object _removedRef = null;

    public static abstract class a extends c {

        /* renamed from: b, reason: collision with root package name */
        public final l f30360b;

        /* renamed from: c, reason: collision with root package name */
        public l f30361c;

        public a(l lVar) {
            this.f30360b = lVar;
        }

        @Override // kotlinx.coroutines.internal.c
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void d(l lVar, Object obj) {
            boolean z10 = obj == null;
            l lVar2 = z10 ? this.f30360b : this.f30361c;
            if (lVar2 != null && androidx.work.impl.utils.futures.b.a(l.f30357a, lVar, this, lVar2) && z10) {
                l lVar3 = this.f30360b;
                l lVar4 = this.f30361c;
                aa.k.c(lVar4);
                lVar3.l(lVar4);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
    
        if (androidx.work.impl.utils.futures.b.a(kotlinx.coroutines.internal.l.f30357a, r3, r2, ((kotlinx.coroutines.internal.t) r4).f30378a) != false) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final l i(s sVar) {
        while (true) {
            l lVar = (l) this._prev;
            l lVar2 = lVar;
            while (true) {
                l lVar3 = null;
                while (true) {
                    Object obj = lVar2._next;
                    if (obj == this) {
                        if (lVar == lVar2 || androidx.work.impl.utils.futures.b.a(f30358b, this, lVar, lVar2)) {
                            return lVar2;
                        }
                    } else {
                        if (q()) {
                            return null;
                        }
                        if (obj == sVar) {
                            return lVar2;
                        }
                        if (obj instanceof s) {
                            if (sVar != null && sVar.b((s) obj)) {
                                return null;
                            }
                            ((s) obj).c(lVar2);
                        } else if (!(obj instanceof t)) {
                            lVar3 = lVar2;
                            lVar2 = (l) obj;
                        } else {
                            if (lVar3 != null) {
                                break;
                            }
                            lVar2 = (l) lVar2._prev;
                        }
                    }
                }
                lVar2 = lVar3;
            }
        }
    }

    private final l k(l lVar) {
        while (lVar.q()) {
            lVar = (l) lVar._prev;
        }
        return lVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(l lVar) {
        l lVar2;
        do {
            lVar2 = (l) lVar._prev;
            if (m() != lVar) {
                return;
            }
        } while (!androidx.work.impl.utils.futures.b.a(f30358b, lVar, lVar2, this));
        if (q()) {
            lVar.i(null);
        }
    }

    private final t t() {
        t tVar = (t) this._removedRef;
        if (tVar != null) {
            return tVar;
        }
        t tVar2 = new t(this);
        f30359c.lazySet(this, tVar2);
        return tVar2;
    }

    public final boolean g(l lVar) {
        f30358b.lazySet(lVar, this);
        f30357a.lazySet(lVar, this);
        while (m() == this) {
            if (androidx.work.impl.utils.futures.b.a(f30357a, this, this, lVar)) {
                lVar.l(this);
                return true;
            }
        }
        return false;
    }

    public final Object m() {
        while (true) {
            Object obj = this._next;
            if (!(obj instanceof s)) {
                return obj;
            }
            ((s) obj).c(this);
        }
    }

    public final l o() {
        return k.b(m());
    }

    public final l p() {
        l i10 = i(null);
        return i10 == null ? k((l) this._prev) : i10;
    }

    public boolean q() {
        return m() instanceof t;
    }

    public boolean r() {
        return s() == null;
    }

    public final l s() {
        Object m10;
        l lVar;
        do {
            m10 = m();
            if (m10 instanceof t) {
                return ((t) m10).f30378a;
            }
            if (m10 == this) {
                return (l) m10;
            }
            lVar = (l) m10;
        } while (!androidx.work.impl.utils.futures.b.a(f30357a, this, m10, lVar.t()));
        lVar.i(null);
        return null;
    }

    public String toString() {
        return new aa.o(this) { // from class: kotlinx.coroutines.internal.l.b
            @Override // fa.e
            public Object get() {
                return l0.a(this.f525b);
            }
        } + '@' + l0.b(this);
    }

    public final int u(l lVar, l lVar2, a aVar) {
        f30358b.lazySet(lVar, this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f30357a;
        atomicReferenceFieldUpdater.lazySet(lVar, lVar2);
        aVar.f30361c = lVar2;
        if (androidx.work.impl.utils.futures.b.a(atomicReferenceFieldUpdater, this, lVar2, aVar)) {
            return aVar.c(this) == null ? 1 : 2;
        }
        return 0;
    }
}
