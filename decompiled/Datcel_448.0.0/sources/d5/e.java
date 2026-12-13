package d5;

import b5.C0444a;
import b5.C0445b;
import g5.C0764g;
import g5.C0771n;
import j5.AbstractC0877o;
import java.util.Iterator;
import java.util.Map;
import o5.q;
import o5.s;

/* loaded from: classes.dex */
public final class e implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11448a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f11449b;

    public /* synthetic */ e(Object obj, int i9) {
        this.f11448a = i9;
        this.f11449b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f11448a) {
            case 0:
                return ((Iterator) this.f11449b).hasNext();
            case 1:
                return ((Iterator) this.f11449b).hasNext();
            default:
                return ((C0444a) this.f11449b).f9423a.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f11448a) {
            case 0:
                return ((Map.Entry) ((Iterator) this.f11449b).next()).getKey();
            case 1:
                Map.Entry entry = (Map.Entry) ((Iterator) this.f11449b).next();
                return new q((o5.c) entry.getKey(), (s) entry.getValue());
            default:
                C0444a c0444a = (C0444a) this.f11449b;
                q qVar = (q) c0444a.f9423a.next();
                b5.g gVar = c0444a.f9424b.f9426b;
                String str = qVar.f14694a.f14664a;
                if (str == null) {
                    gVar.getClass();
                    throw new NullPointerException("Can't pass null for argument 'pathString' in child()");
                }
                C0764g c0764g = (C0764g) gVar.f820c;
                if (c0764g.isEmpty()) {
                    AbstractC0877o.d(str);
                } else {
                    AbstractC0877o.c(str);
                }
                return new C0445b(new b5.g((C0771n) gVar.f819b, c0764g.k(new C0764g(str))), o5.m.k(qVar.f14695b));
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f11448a) {
            case 0:
                ((Iterator) this.f11449b).remove();
                return;
            case 1:
                ((Iterator) this.f11449b).remove();
                return;
            default:
                throw new UnsupportedOperationException("remove called on immutable collection");
        }
    }
}
