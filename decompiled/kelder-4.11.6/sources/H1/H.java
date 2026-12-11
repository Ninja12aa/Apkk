package H1;

import android.os.Handler;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class H extends AbstractList {

    /* renamed from: W, reason: collision with root package name */
    public static final AtomicInteger f1848W = new AtomicInteger();

    /* renamed from: S, reason: collision with root package name */
    public Handler f1849S;

    /* renamed from: U, reason: collision with root package name */
    public final ArrayList f1851U;

    /* renamed from: T, reason: collision with root package name */
    public final String f1850T = String.valueOf(Integer.valueOf(f1848W.incrementAndGet()));

    /* renamed from: V, reason: collision with root package name */
    public final ArrayList f1852V = new ArrayList();

    public H(List list) {
        this.f1851U = new ArrayList(list);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i5, Object obj) {
        F element = (F) obj;
        kotlin.jvm.internal.l.f(element, "element");
        this.f1851U.add(i5, element);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f1851U.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof F) {
            return super.contains((F) obj);
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i5) {
        return (F) this.f1851U.get(i5);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj == null ? true : obj instanceof F) {
            return super.indexOf((F) obj);
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj == null ? true : obj instanceof F) {
            return super.lastIndexOf((F) obj);
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj == null ? true : obj instanceof F) {
            return super.remove((F) obj);
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i5, Object obj) {
        F element = (F) obj;
        kotlin.jvm.internal.l.f(element, "element");
        return (F) this.f1851U.set(i5, element);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f1851U.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i5) {
        return (F) this.f1851U.remove(i5);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        F element = (F) obj;
        kotlin.jvm.internal.l.f(element, "element");
        return this.f1851U.add(element);
    }

    public H(F... fArr) {
        this.f1851U = new ArrayList(G4.j.b(fArr));
    }
}
