package p174kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: UnmodifiableLazyStringList.java */
/* JADX INFO: loaded from: classes3.dex */
public class w extends AbstractList<String> implements RandomAccess, n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f32525a;

    /* JADX INFO: compiled from: UnmodifiableLazyStringList.java */
    public class a implements ListIterator<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ListIterator<String> f32526a;

        public a(w wVar, int i10) {
            this.f32526a = wVar.f32525a.listIterator(i10);
        }

        @Override // java.util.ListIterator
        public final void add(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.f32526a.hasNext();
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.f32526a.hasPrevious();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final Object next() {
            return this.f32526a.next();
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.f32526a.nextIndex();
        }

        @Override // java.util.ListIterator
        public final String previous() {
            return this.f32526a.previous();
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.f32526a.previousIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator
        public final void set(String str) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: UnmodifiableLazyStringList.java */
    public class b implements Iterator<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Iterator<String> f32527a;

        public b(w wVar) {
            this.f32527a = wVar.f32525a.iterator();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f32527a.hasNext();
        }

        @Override // java.util.Iterator
        public final String next() {
            return this.f32527a.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public w(n nVar) {
        this.f32525a = nVar;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.n
    public final c G0(int i10) {
        return this.f32525a.G0(i10);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.n
    public final w P0() {
        return this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        return (String) this.f32525a.get(i10);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.n
    public final void i0(o oVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<String> iterator() {
        return new b(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<String> listIterator(int i10) {
        return new a(this, i10);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.n
    public final List<?> o() {
        return this.f32525a.o();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f32525a.size();
    }
}
