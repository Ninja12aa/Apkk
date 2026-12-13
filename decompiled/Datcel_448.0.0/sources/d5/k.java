package d5;

import java.util.Comparator;
import r2.AbstractC1192f;

/* loaded from: classes.dex */
public abstract class k implements i {

    /* renamed from: a, reason: collision with root package name */
    public final Object f11453a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f11454b;

    /* renamed from: c, reason: collision with root package name */
    public i f11455c;

    /* renamed from: d, reason: collision with root package name */
    public final i f11456d;

    public k(Object obj, Object obj2, i iVar, i iVar2) {
        this.f11453a = obj;
        this.f11454b = obj2;
        h hVar = h.f11452a;
        this.f11455c = iVar == null ? hVar : iVar;
        this.f11456d = iVar2 == null ? hVar : iVar2;
    }

    @Override // d5.i
    public final i a(Object obj, Iterable iterable, Comparator comparator) {
        int compare = comparator.compare(obj, this.f11453a);
        return (compare < 0 ? l(null, null, this.f11455c.a(obj, iterable, comparator), null) : compare == 0 ? l(obj, iterable, null, null) : l(null, null, null, this.f11456d.a(obj, iterable, comparator))).m();
    }

    @Override // d5.i
    public final i b() {
        return this.f11455c;
    }

    @Override // d5.i
    public final void c(AbstractC1192f abstractC1192f) {
        this.f11455c.c(abstractC1192f);
        abstractC1192f.v(this.f11453a, this.f11454b);
        this.f11456d.c(abstractC1192f);
    }

    @Override // d5.i
    public final i f() {
        return this.f11456d;
    }

    @Override // d5.i
    public final i g(Object obj, Comparator comparator) {
        k l;
        if (comparator.compare(obj, this.f11453a) < 0) {
            k o8 = (this.f11455c.isEmpty() || this.f11455c.d() || ((k) this.f11455c).f11455c.d()) ? this : o();
            l = o8.l(null, null, o8.f11455c.g(obj, comparator), null);
        } else {
            k q4 = this.f11455c.d() ? q() : this;
            i iVar = q4.f11456d;
            if (!iVar.isEmpty() && !iVar.d() && !((k) iVar).f11455c.d()) {
                q4 = q4.j();
                if (q4.f11455c.b().d()) {
                    q4 = q4.q().j();
                }
            }
            if (comparator.compare(obj, q4.f11453a) == 0) {
                i iVar2 = q4.f11456d;
                if (iVar2.isEmpty()) {
                    return h.f11452a;
                }
                i h9 = iVar2.h();
                q4 = q4.l(h9.getKey(), h9.getValue(), null, ((k) iVar2).p());
            }
            l = q4.l(null, null, null, q4.f11456d.g(obj, comparator));
        }
        return l.m();
    }

    @Override // d5.i
    public final Object getKey() {
        return this.f11453a;
    }

    @Override // d5.i
    public final Object getValue() {
        return this.f11454b;
    }

    @Override // d5.i
    public final i h() {
        return this.f11455c.isEmpty() ? this : this.f11455c.h();
    }

    @Override // d5.i
    public final i i() {
        i iVar = this.f11456d;
        return iVar.isEmpty() ? this : iVar.i();
    }

    @Override // d5.i
    public final boolean isEmpty() {
        return false;
    }

    public final k j() {
        i iVar = this.f11455c;
        i e9 = iVar.e(iVar.d() ? 2 : 1, null, null);
        i iVar2 = this.f11456d;
        return e(d() ? 2 : 1, e9, iVar2.e(iVar2.d() ? 2 : 1, null, null));
    }

    @Override // d5.i
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public final k e(int i9, i iVar, i iVar2) {
        if (iVar == null) {
            iVar = this.f11455c;
        }
        if (iVar2 == null) {
            iVar2 = this.f11456d;
        }
        Object obj = this.f11453a;
        Object obj2 = this.f11454b;
        return i9 == 1 ? new j(obj, obj2, iVar, iVar2) : new g(obj, obj2, iVar, iVar2);
    }

    public abstract k l(Object obj, Object obj2, i iVar, i iVar2);

    public final k m() {
        i iVar = this.f11456d;
        k kVar = (!iVar.d() || this.f11455c.d()) ? this : (k) iVar.e(n(), e(1, null, ((k) iVar).f11455c), null);
        if (kVar.f11455c.d() && ((k) kVar.f11455c).f11455c.d()) {
            kVar = kVar.q();
        }
        return (kVar.f11455c.d() && kVar.f11456d.d()) ? kVar.j() : kVar;
    }

    public abstract int n();

    public final k o() {
        k j9 = j();
        i iVar = j9.f11456d;
        if (!iVar.b().d()) {
            return j9;
        }
        k l = j9.l(null, null, null, ((k) iVar).q());
        i iVar2 = l.f11456d;
        return ((k) iVar2.e(l.n(), l.e(1, null, ((k) iVar2).f11455c), null)).j();
    }

    public final i p() {
        if (this.f11455c.isEmpty()) {
            return h.f11452a;
        }
        k o8 = (this.f11455c.d() || this.f11455c.b().d()) ? this : o();
        return o8.l(null, null, ((k) o8.f11455c).p(), null).m();
    }

    public final k q() {
        return (k) this.f11455c.e(n(), null, e(1, ((k) this.f11455c).f11456d, null));
    }

    public void r(k kVar) {
        this.f11455c = kVar;
    }
}
