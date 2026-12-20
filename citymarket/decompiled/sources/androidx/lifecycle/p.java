package androidx.lifecycle;

import androidx.lifecycle.i;
import com.google.firebase.messaging.Constants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import l.b;

/* loaded from: classes.dex */
public class p extends i {

    /* renamed from: j, reason: collision with root package name */
    public static final a f3929j = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private final boolean f3930b;

    /* renamed from: c, reason: collision with root package name */
    private l.a f3931c;

    /* renamed from: d, reason: collision with root package name */
    private i.b f3932d;

    /* renamed from: e, reason: collision with root package name */
    private final WeakReference f3933e;

    /* renamed from: f, reason: collision with root package name */
    private int f3934f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f3935g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f3936h;

    /* renamed from: i, reason: collision with root package name */
    private ArrayList f3937i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        public final i.b a(i.b bVar, i.b bVar2) {
            aa.k.f(bVar, "state1");
            return (bVar2 == null || bVar2.compareTo(bVar) >= 0) ? bVar : bVar2;
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private i.b f3938a;

        /* renamed from: b, reason: collision with root package name */
        private m f3939b;

        public b(n nVar, i.b bVar) {
            aa.k.f(bVar, "initialState");
            aa.k.c(nVar);
            this.f3939b = r.f(nVar);
            this.f3938a = bVar;
        }

        public final void a(o oVar, i.a aVar) {
            aa.k.f(aVar, Constants.FirelogAnalytics.PARAM_EVENT);
            i.b c10 = aVar.c();
            this.f3938a = p.f3929j.a(this.f3938a, c10);
            m mVar = this.f3939b;
            aa.k.c(oVar);
            mVar.c(oVar, aVar);
            this.f3938a = c10;
        }

        public final i.b b() {
            return this.f3938a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public p(o oVar) {
        this(oVar, true);
        aa.k.f(oVar, "provider");
    }

    private final void d(o oVar) {
        Iterator descendingIterator = this.f3931c.descendingIterator();
        aa.k.e(descendingIterator, "observerMap.descendingIterator()");
        while (descendingIterator.hasNext() && !this.f3936h) {
            Map.Entry entry = (Map.Entry) descendingIterator.next();
            aa.k.e(entry, "next()");
            n nVar = (n) entry.getKey();
            b bVar = (b) entry.getValue();
            while (bVar.b().compareTo(this.f3932d) > 0 && !this.f3936h && this.f3931c.contains(nVar)) {
                i.a a10 = i.a.Companion.a(bVar.b());
                if (a10 == null) {
                    throw new IllegalStateException("no event down from " + bVar.b());
                }
                m(a10.c());
                bVar.a(oVar, a10);
                l();
            }
        }
    }

    private final i.b e(n nVar) {
        b bVar;
        Map.Entry v10 = this.f3931c.v(nVar);
        i.b bVar2 = null;
        i.b b10 = (v10 == null || (bVar = (b) v10.getValue()) == null) ? null : bVar.b();
        if (!this.f3937i.isEmpty()) {
            bVar2 = (i.b) this.f3937i.get(r0.size() - 1);
        }
        a aVar = f3929j;
        return aVar.a(aVar.a(this.f3932d, b10), bVar2);
    }

    private final void f(String str) {
        if (!this.f3930b || k.c.g().b()) {
            return;
        }
        throw new IllegalStateException(("Method " + str + " must be called on the main thread").toString());
    }

    private final void g(o oVar) {
        b.d o10 = this.f3931c.o();
        aa.k.e(o10, "observerMap.iteratorWithAdditions()");
        while (o10.hasNext() && !this.f3936h) {
            Map.Entry entry = (Map.Entry) o10.next();
            n nVar = (n) entry.getKey();
            b bVar = (b) entry.getValue();
            while (bVar.b().compareTo(this.f3932d) < 0 && !this.f3936h && this.f3931c.contains(nVar)) {
                m(bVar.b());
                i.a b10 = i.a.Companion.b(bVar.b());
                if (b10 == null) {
                    throw new IllegalStateException("no event up from " + bVar.b());
                }
                bVar.a(oVar, b10);
                l();
            }
        }
    }

    private final boolean i() {
        if (this.f3931c.size() == 0) {
            return true;
        }
        Map.Entry l10 = this.f3931c.l();
        aa.k.c(l10);
        i.b b10 = ((b) l10.getValue()).b();
        Map.Entry q10 = this.f3931c.q();
        aa.k.c(q10);
        i.b b11 = ((b) q10.getValue()).b();
        return b10 == b11 && this.f3932d == b11;
    }

    private final void k(i.b bVar) {
        i.b bVar2 = this.f3932d;
        if (bVar2 == bVar) {
            return;
        }
        if (bVar2 == i.b.INITIALIZED && bVar == i.b.DESTROYED) {
            throw new IllegalStateException(("no event down from " + this.f3932d + " in component " + this.f3933e.get()).toString());
        }
        this.f3932d = bVar;
        if (this.f3935g || this.f3934f != 0) {
            this.f3936h = true;
            return;
        }
        this.f3935g = true;
        o();
        this.f3935g = false;
        if (this.f3932d == i.b.DESTROYED) {
            this.f3931c = new l.a();
        }
    }

    private final void l() {
        this.f3937i.remove(r0.size() - 1);
    }

    private final void m(i.b bVar) {
        this.f3937i.add(bVar);
    }

    private final void o() {
        o oVar = (o) this.f3933e.get();
        if (oVar == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            boolean i10 = i();
            this.f3936h = false;
            if (i10) {
                return;
            }
            i.b bVar = this.f3932d;
            Map.Entry l10 = this.f3931c.l();
            aa.k.c(l10);
            if (bVar.compareTo(((b) l10.getValue()).b()) < 0) {
                d(oVar);
            }
            Map.Entry q10 = this.f3931c.q();
            if (!this.f3936h && q10 != null && this.f3932d.compareTo(((b) q10.getValue()).b()) > 0) {
                g(oVar);
            }
        }
    }

    @Override // androidx.lifecycle.i
    public void a(n nVar) {
        o oVar;
        aa.k.f(nVar, "observer");
        f("addObserver");
        i.b bVar = this.f3932d;
        i.b bVar2 = i.b.DESTROYED;
        if (bVar != bVar2) {
            bVar2 = i.b.INITIALIZED;
        }
        b bVar3 = new b(nVar, bVar2);
        if (((b) this.f3931c.t(nVar, bVar3)) == null && (oVar = (o) this.f3933e.get()) != null) {
            boolean z10 = this.f3934f != 0 || this.f3935g;
            i.b e10 = e(nVar);
            this.f3934f++;
            while (bVar3.b().compareTo(e10) < 0 && this.f3931c.contains(nVar)) {
                m(bVar3.b());
                i.a b10 = i.a.Companion.b(bVar3.b());
                if (b10 == null) {
                    throw new IllegalStateException("no event up from " + bVar3.b());
                }
                bVar3.a(oVar, b10);
                l();
                e10 = e(nVar);
            }
            if (!z10) {
                o();
            }
            this.f3934f--;
        }
    }

    @Override // androidx.lifecycle.i
    public i.b b() {
        return this.f3932d;
    }

    @Override // androidx.lifecycle.i
    public void c(n nVar) {
        aa.k.f(nVar, "observer");
        f("removeObserver");
        this.f3931c.u(nVar);
    }

    public void h(i.a aVar) {
        aa.k.f(aVar, Constants.FirelogAnalytics.PARAM_EVENT);
        f("handleLifecycleEvent");
        k(aVar.c());
    }

    public void j(i.b bVar) {
        aa.k.f(bVar, "state");
        f("markState");
        n(bVar);
    }

    public void n(i.b bVar) {
        aa.k.f(bVar, "state");
        f("setCurrentState");
        k(bVar);
    }

    private p(o oVar, boolean z10) {
        this.f3930b = z10;
        this.f3931c = new l.a();
        this.f3932d = i.b.INITIALIZED;
        this.f3937i = new ArrayList();
        this.f3933e = new WeakReference(oVar);
    }
}
