package t1;

import android.os.Handler;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import t5.AbstractC1728g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class C extends AbstractList {

    /* renamed from: X, reason: collision with root package name */
    public static final AtomicInteger f12887X = new AtomicInteger();

    /* renamed from: H, reason: collision with root package name */
    public Handler f12888H;

    /* renamed from: M, reason: collision with root package name */
    public final ArrayList f12890M;

    /* renamed from: L, reason: collision with root package name */
    public final String f12889L = String.valueOf(Integer.valueOf(f12887X.incrementAndGet()));

    /* renamed from: Q, reason: collision with root package name */
    public final ArrayList f12891Q = new ArrayList();

    public C(List list) {
        this.f12890M = new ArrayList(list);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i6, Object obj) {
        C1693A c1693a = (C1693A) obj;
        G5.i.f("element", c1693a);
        this.f12890M.add(i6, c1693a);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f12890M.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        boolean z3;
        if (obj == null) {
            z3 = true;
        } else {
            z3 = obj instanceof C1693A;
        }
        if (!z3) {
            return false;
        }
        return super.contains((C1693A) obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i6) {
        return (C1693A) this.f12890M.get(i6);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        boolean z3;
        if (obj == null) {
            z3 = true;
        } else {
            z3 = obj instanceof C1693A;
        }
        if (!z3) {
            return -1;
        }
        return super.indexOf((C1693A) obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        boolean z3;
        if (obj == null) {
            z3 = true;
        } else {
            z3 = obj instanceof C1693A;
        }
        if (!z3) {
            return -1;
        }
        return super.lastIndexOf((C1693A) obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj == null ? true : obj instanceof C1693A) {
            return super.remove((C1693A) obj);
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i6, Object obj) {
        C1693A c1693a = (C1693A) obj;
        G5.i.f("element", c1693a);
        return (C1693A) this.f12890M.set(i6, c1693a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f12890M.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i6) {
        return (C1693A) this.f12890M.remove(i6);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        C1693A c1693a = (C1693A) obj;
        G5.i.f("element", c1693a);
        return this.f12890M.add(c1693a);
    }

    public C(C1693A... c1693aArr) {
        this.f12890M = new ArrayList(AbstractC1728g.a(c1693aArr));
    }
}
