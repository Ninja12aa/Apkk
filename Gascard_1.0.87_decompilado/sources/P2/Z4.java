package P2;

import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Z4 extends V4 {

    /* renamed from: M, reason: collision with root package name */
    public final transient O2.P f3511M;

    /* renamed from: Q, reason: collision with root package name */
    public final transient a5 f3512Q;

    public Z4(O2.P p6, a5 a5Var) {
        this.f3511M = p6;
        this.f3512Q = a5Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (this.f3511M.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override // P2.AbstractC0503m4
    public final int d(Object[] objArr) {
        return this.f3512Q.d(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f3512Q.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        this.f3511M.getClass();
        return 1;
    }
}
