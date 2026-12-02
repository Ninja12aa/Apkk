package j$.util;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.function.UnaryOperator;

/* loaded from: classes2.dex */
public class q extends o implements List, b0 {
    private static final long serialVersionUID = -283967356065247728L;

    /* renamed from: b, reason: collision with root package name */
    public final List f12523b;

    public q(List list) {
        super(list);
        this.f12523b = list;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        return obj == this || this.f12523b.equals(obj);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        return this.f12523b.hashCode();
    }

    @Override // java.util.List
    public final Object get(int i6) {
        return this.f12523b.get(i6);
    }

    @Override // java.util.List
    public final Object set(int i6, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final void add(int i6, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object remove(int i6) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return this.f12523b.indexOf(obj);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return this.f12523b.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final boolean addAll(int i6, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List, j$.util.b0
    public final void replaceAll(UnaryOperator unaryOperator) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List, j$.util.b0
    public final void sort(java.util.Comparator comparator) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new p(this, 0);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i6) {
        return new p(this, i6);
    }

    @Override // java.util.List
    public List subList(int i6, int i7) {
        return new q(this.f12523b.subList(i6, i7));
    }

    private Object readResolve() {
        List list = this.f12523b;
        return list instanceof RandomAccess ? new q(list) : this;
    }
}
