package Y;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e implements Collection {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ f f5238H;

    public e(f fVar) {
        this.f5238H = fVar;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f5238H.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        if (this.f5238H.a(obj) >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f5238H.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new b(this.f5238H, 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        f fVar = this.f5238H;
        int a6 = fVar.a(obj);
        if (a6 >= 0) {
            fVar.f(a6);
            return true;
        }
        return false;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        f fVar = this.f5238H;
        int i6 = fVar.f5259M;
        int i7 = 0;
        boolean z3 = false;
        while (i7 < i6) {
            if (collection.contains(fVar.h(i7))) {
                fVar.f(i7);
                i7--;
                i6--;
                z3 = true;
            }
            i7++;
        }
        return z3;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        f fVar = this.f5238H;
        int i6 = fVar.f5259M;
        int i7 = 0;
        boolean z3 = false;
        while (i7 < i6) {
            if (!collection.contains(fVar.h(i7))) {
                fVar.f(i7);
                i7--;
                i6--;
                z3 = true;
            }
            i7++;
        }
        return z3;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f5238H.f5259M;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        f fVar = this.f5238H;
        int i6 = fVar.f5259M;
        Object[] objArr = new Object[i6];
        for (int i7 = 0; i7 < i6; i7++) {
            objArr[i7] = fVar.h(i7);
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        f fVar = this.f5238H;
        int i6 = fVar.f5259M;
        if (objArr.length < i6) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i6);
        }
        for (int i7 = 0; i7 < i6; i7++) {
            objArr[i7] = fVar.h(i7);
        }
        if (objArr.length > i6) {
            objArr[i6] = null;
        }
        return objArr;
    }
}
