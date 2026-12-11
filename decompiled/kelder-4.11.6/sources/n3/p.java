package n3;

import X2.E4;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
import java.util.SortedSet;

/* loaded from: classes.dex */
public abstract class p extends m implements NavigableSet, InterfaceC1649F {

    /* renamed from: X, reason: collision with root package name */
    public static final /* synthetic */ int f11370X = 0;
    private static final long serialVersionUID = 912559;

    /* renamed from: V, reason: collision with root package name */
    public final transient Comparator f11371V;

    /* renamed from: W, reason: collision with root package name */
    public transient p f11372W;

    public p(Comparator comparator) {
        this.f11371V = comparator;
    }

    public static C1647D r(Comparator comparator) {
        return u.f11379S.equals(comparator) ? C1647D.f11340Z : new C1647D(w.f11380W, comparator);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return this.f11371V;
    }

    @Override // java.util.NavigableSet
    public final NavigableSet descendingSet() {
        p pVar = this.f11372W;
        if (pVar == null) {
            C1647D c1647d = (C1647D) this;
            Comparator reverseOrder = Collections.reverseOrder(c1647d.f11371V);
            pVar = c1647d.isEmpty() ? r(reverseOrder) : new C1647D(c1647d.f11341Y.s(), reverseOrder);
            this.f11372W = pVar;
            pVar.f11372W = this;
        }
        return pVar;
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z2) {
        obj.getClass();
        C1647D c1647d = (C1647D) this;
        return c1647d.t(0, c1647d.u(obj, z2));
    }

    @Override // java.util.NavigableSet
    public final Object pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    public final Object pollLast() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public final C1647D subSet(Object obj, boolean z2, Object obj2, boolean z6) {
        obj.getClass();
        obj2.getClass();
        E4.b(this.f11371V.compare(obj, obj2) <= 0);
        C1647D c1647d = (C1647D) this;
        C1647D t3 = c1647d.t(c1647d.v(obj, z2), c1647d.f11341Y.size());
        return t3.t(0, t3.u(obj2, z6));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z2) {
        obj.getClass();
        C1647D c1647d = (C1647D) this;
        return c1647d.t(c1647d.v(obj, z2), c1647d.f11341Y.size());
    }

    @Override // n3.m, n3.AbstractC1651b
    public Object writeReplace() {
        return new o(this.f11371V, toArray(AbstractC1651b.f11346S));
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        obj.getClass();
        C1647D c1647d = (C1647D) this;
        return c1647d.t(0, c1647d.u(obj, false));
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        obj.getClass();
        C1647D c1647d = (C1647D) this;
        return c1647d.t(c1647d.v(obj, true), c1647d.f11341Y.size());
    }
}
