package q2;

import android.os.Handler;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class B extends AbstractList {

    /* renamed from: e, reason: collision with root package name */
    public static final AtomicInteger f15437e = new AtomicInteger();

    /* renamed from: a, reason: collision with root package name */
    public Handler f15438a;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f15440c;

    /* renamed from: b, reason: collision with root package name */
    public final String f15439b = String.valueOf(Integer.valueOf(f15437e.incrementAndGet()));

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f15441d = new ArrayList();

    public B(List list) {
        this.f15440c = new ArrayList(list);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i9, Object obj) {
        z element = (z) obj;
        kotlin.jvm.internal.k.f(element, "element");
        this.f15440c.add(i9, element);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f15440c.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof z) {
            return super.contains((z) obj);
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i9) {
        return (z) this.f15440c.get(i9);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj == null ? true : obj instanceof z) {
            return super.indexOf((z) obj);
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj == null ? true : obj instanceof z) {
            return super.lastIndexOf((z) obj);
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj == null ? true : obj instanceof z) {
            return super.remove((z) obj);
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i9, Object obj) {
        z element = (z) obj;
        kotlin.jvm.internal.k.f(element, "element");
        return (z) this.f15440c.set(i9, element);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f15440c.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i9) {
        return (z) this.f15440c.remove(i9);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        z element = (z) obj;
        kotlin.jvm.internal.k.f(element, "element");
        return this.f15440c.add(element);
    }

    public B(z... zVarArr) {
        this.f15440c = new ArrayList(y7.f.y(zVarArr));
    }
}
