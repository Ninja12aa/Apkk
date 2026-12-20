package i4;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class d0 extends ArrayList {

    /* renamed from: a, reason: collision with root package name */
    public static final a f29256a = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        public final d0 a(r3.f fVar) {
            aa.k.f(fVar, "entityList");
            d0 d0Var = new d0();
            Iterator<E> it = fVar.iterator();
            while (it.hasNext()) {
                d0Var.add(c0.b((r3.b) it.next()));
            }
            return d0Var;
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof c0) {
            return l((c0) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof c0) {
            return o((c0) obj);
        }
        return -1;
    }

    public /* bridge */ boolean l(c0 c0Var) {
        return super.contains(c0Var);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof c0) {
            return q((c0) obj);
        }
        return -1;
    }

    public /* bridge */ int m() {
        return super.size();
    }

    public /* bridge */ int o(c0 c0Var) {
        return super.indexOf(c0Var);
    }

    public /* bridge */ int q(c0 c0Var) {
        return super.lastIndexOf(c0Var);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof c0) {
            return s((c0) obj);
        }
        return false;
    }

    public /* bridge */ boolean s(c0 c0Var) {
        return super.remove(c0Var);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return m();
    }

    public final r3.f t(h4.d dVar) {
        aa.k.f(dVar, "apiType");
        r3.f fVar = new r3.f();
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            fVar.z(((c0) it.next()).s(dVar));
        }
        return fVar;
    }

    public final m9.c x(h4.d dVar) {
        aa.k.f(dVar, "apiType");
        m9.c cVar = new m9.c();
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            cVar.n(((c0) it.next()).t(dVar));
        }
        return cVar;
    }
}
