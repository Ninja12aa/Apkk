package H4;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class h extends G4.g {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f2050S;

    /* renamed from: T, reason: collision with root package name */
    public final g f2051T;

    public /* synthetic */ h(g gVar, int i5) {
        this.f2050S = i5;
        this.f2051T = gVar;
    }

    @Override // G4.g
    public final int a() {
        switch (this.f2050S) {
        }
        return this.f2051T.f2045a0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.f2050S) {
            case 0:
                Map.Entry element = (Map.Entry) obj;
                kotlin.jvm.internal.l.f(element, "element");
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection elements) {
        switch (this.f2050S) {
            case 0:
                kotlin.jvm.internal.l.f(elements, "elements");
                throw new UnsupportedOperationException();
            default:
                kotlin.jvm.internal.l.f(elements, "elements");
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f2050S) {
            case 0:
                this.f2051T.clear();
                break;
            default:
                this.f2051T.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f2050S) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry element = (Map.Entry) obj;
                kotlin.jvm.internal.l.f(element, "element");
                return this.f2051T.f(element);
            default:
                return this.f2051T.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection elements) {
        switch (this.f2050S) {
            case 0:
                kotlin.jvm.internal.l.f(elements, "elements");
                return this.f2051T.e(elements);
            default:
                return super.containsAll(elements);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        switch (this.f2050S) {
        }
        return this.f2051T.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f2050S) {
            case 0:
                g gVar = this.f2051T;
                gVar.getClass();
                return new d(gVar, 0);
            default:
                g gVar2 = this.f2051T;
                gVar2.getClass();
                return new d(gVar2, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f2050S) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry element = (Map.Entry) obj;
                    kotlin.jvm.internal.l.f(element, "element");
                    g gVar = this.f2051T;
                    gVar.getClass();
                    gVar.c();
                    int h6 = gVar.h(element.getKey());
                    if (h6 >= 0) {
                        Object[] objArr = gVar.f2038T;
                        kotlin.jvm.internal.l.c(objArr);
                        if (kotlin.jvm.internal.l.a(objArr[h6], element.getValue())) {
                            gVar.l(h6);
                            break;
                        }
                    }
                }
                break;
            default:
                g gVar2 = this.f2051T;
                gVar2.c();
                int h7 = gVar2.h(obj);
                if (h7 >= 0) {
                    gVar2.l(h7);
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection elements) {
        switch (this.f2050S) {
            case 0:
                kotlin.jvm.internal.l.f(elements, "elements");
                this.f2051T.c();
                break;
            default:
                kotlin.jvm.internal.l.f(elements, "elements");
                this.f2051T.c();
                break;
        }
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection elements) {
        switch (this.f2050S) {
            case 0:
                kotlin.jvm.internal.l.f(elements, "elements");
                this.f2051T.c();
                break;
            default:
                kotlin.jvm.internal.l.f(elements, "elements");
                this.f2051T.c();
                break;
        }
        return super.retainAll(elements);
    }
}
