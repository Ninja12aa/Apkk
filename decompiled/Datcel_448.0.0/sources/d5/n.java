package d5;

import java.util.Comparator;
import java.util.Iterator;
import r2.AbstractC1192f;

/* loaded from: classes.dex */
public final class n extends AbstractC0656c {

    /* renamed from: a, reason: collision with root package name */
    public final i f11462a;

    /* renamed from: b, reason: collision with root package name */
    public final Comparator f11463b;

    public n(i iVar, Comparator comparator) {
        this.f11462a = iVar;
        this.f11463b = comparator;
    }

    @Override // d5.AbstractC0656c
    public final AbstractC0656c A(Iterable iterable, Object obj) {
        i iVar = this.f11462a;
        Comparator comparator = this.f11463b;
        return new n(((k) iVar.a(obj, iterable, comparator)).e(2, null, null), comparator);
    }

    @Override // d5.AbstractC0656c
    public final AbstractC0656c B(Object obj) {
        if (!i(obj)) {
            return this;
        }
        i iVar = this.f11462a;
        Comparator comparator = this.f11463b;
        return new n(iVar.g(obj, comparator).e(2, null, null), comparator);
    }

    public final i C(Object obj) {
        i iVar = this.f11462a;
        while (!iVar.isEmpty()) {
            int compare = this.f11463b.compare(obj, iVar.getKey());
            if (compare < 0) {
                iVar = iVar.b();
            } else {
                if (compare == 0) {
                    return iVar;
                }
                iVar = iVar.f();
            }
        }
        return null;
    }

    @Override // d5.AbstractC0656c
    public final boolean i(Object obj) {
        return C(obj) != null;
    }

    @Override // d5.AbstractC0656c
    public final boolean isEmpty() {
        return this.f11462a.isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new d(this.f11462a, this.f11463b, false);
    }

    @Override // d5.AbstractC0656c
    public final Object k(o5.c cVar) {
        i C8 = C(cVar);
        if (C8 != null) {
            return C8.getValue();
        }
        return null;
    }

    @Override // d5.AbstractC0656c
    public final int size() {
        return this.f11462a.size();
    }

    @Override // d5.AbstractC0656c
    public final Iterator t() {
        return new d(this.f11462a, this.f11463b, true);
    }

    @Override // d5.AbstractC0656c
    public final Comparator v() {
        return this.f11463b;
    }

    @Override // d5.AbstractC0656c
    public final Object w() {
        return this.f11462a.i().getKey();
    }

    @Override // d5.AbstractC0656c
    public final Object x() {
        return this.f11462a.h().getKey();
    }

    @Override // d5.AbstractC0656c
    public final Object y(Object obj) {
        i iVar = this.f11462a;
        i iVar2 = null;
        while (!iVar.isEmpty()) {
            int compare = this.f11463b.compare(obj, iVar.getKey());
            if (compare == 0) {
                if (iVar.b().isEmpty()) {
                    if (iVar2 != null) {
                        return iVar2.getKey();
                    }
                    return null;
                }
                i b9 = iVar.b();
                while (!b9.f().isEmpty()) {
                    b9 = b9.f();
                }
                return b9.getKey();
            }
            if (compare < 0) {
                iVar = iVar.b();
            } else {
                iVar2 = iVar;
                iVar = iVar.f();
            }
        }
        throw new IllegalArgumentException("Couldn't find predecessor key of non-present key: " + obj);
    }

    @Override // d5.AbstractC0656c
    public final void z(AbstractC1192f abstractC1192f) {
        this.f11462a.c(abstractC1192f);
    }
}
