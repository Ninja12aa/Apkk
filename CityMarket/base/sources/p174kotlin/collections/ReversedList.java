package p174kotlin.collections;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlin.collections.L, reason: from Kotlin metadata */
/* JADX INFO: compiled from: ReversedViews.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010)\n\u0000\n\u0002\u0010+\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0017\bF\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u000b\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\bH\u0096\u0082\u0004¢\u0006\u0002\u0010\rJ\n\u0010\u000e\u001a\u00020\u000fH\u0096\u0080\u0004J\u0017\u0010\u0010\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\bH\u0096\u0080\b¢\u0006\u0002\u0010\rJ\u001f\u0010\u0011\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00028\u0000H\u0096\u0082\b¢\u0006\u0002\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00028\u0000H\u0096\u0080\u0004¢\u0006\u0002\u0010\u0015J\u0010\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0096\u0082\u0004J\u0010\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H\u0096\u0080\u0004J\u0018\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00192\u0006\u0010\f\u001a\u00020\bH\u0096\u0080\u0004R\u0015\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0084\b¢\u0006\u0002\n\u0000R\u0015\u0010\u0007\u001a\u00020\b8VX\u0096\u0084\b¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u001a"}, d2 = {"Lkotlin/collections/ReversedList;", "T", "Lkotlin/collections/AbstractMutableList;", "delegate", "", "<init>", "(Ljava/util/List;)V", "size", "", "getSize", "()I", "get", "index", "(I)Ljava/lang/Object;", "clear", "", "removeAt", "set", "element", "(ILjava/lang/Object;)Ljava/lang/Object;", "add", "(ILjava/lang/Object;)V", "iterator", "", "listIterator", "", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReversedList<T> extends AbstractMutableList<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<T> f31184a;

    /* JADX INFO: renamed from: kotlin.collections.L$a */
    /* JADX INFO: compiled from: ReversedViews.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0010+\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\n\u0010\u0005\u001a\u00020\u0006H\u0096\u0082\u0004J\n\u0010\u0007\u001a\u00020\u0006H\u0096\u0080\u0004J\u000f\u0010\b\u001a\u00028\u0000H\u0096\u0082\u0004¢\u0006\u0002\u0010\tJ\n\u0010\n\u001a\u00020\u000bH\u0096\u0080\u0004J\u000f\u0010\f\u001a\u00028\u0000H\u0096\u0080\u0004¢\u0006\u0002\u0010\tJ\n\u0010\r\u001a\u00020\u000bH\u0096\u0080\u0004J\u0017\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00028\u0000H\u0096\u0080\u0004¢\u0006\u0002\u0010\u0011J\n\u0010\u0012\u001a\u00020\u000fH\u0096\u0080\u0004J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00028\u0000H\u0096\u0080\u0004¢\u0006\u0002\u0010\u0011R\u001b\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001X\u0086\u0084\b¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0014"}, d2 = {"kotlin/collections/ReversedList$listIterator$1", "", "delegateIterator", "getDelegateIterator", "()Ljava/util/ListIterator;", "hasNext", "", "hasPrevious", "next", "()Ljava/lang/Object;", "nextIndex", "", "previous", "previousIndex", "add", "", "element", "(Ljava/lang/Object;)V", "remove", "set", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class a implements ListIterator<T>, p219nd.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ListIterator<T> f31185a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ReversedList<T> f31186b;

        public a(ReversedList<T> reversedList, int i10) {
            this.f31186b = reversedList;
            this.f31185a = reversedList.f31184a.listIterator(v.w(reversedList, i10));
        }

        @Override // java.util.ListIterator
        public final void add(T element) {
            ListIterator<T> listIterator = this.f31185a;
            listIterator.add(element);
            listIterator.previous();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.f31185a.hasPrevious();
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.f31185a.hasNext();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final T next() {
            return this.f31185a.previous();
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return p.f(this.f31186b) - this.f31185a.previousIndex();
        }

        @Override // java.util.ListIterator
        public final T previous() {
            return this.f31185a.next();
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return p.f(this.f31186b) - this.f31185a.nextIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            this.f31185a.remove();
        }

        @Override // java.util.ListIterator
        public final void set(T element) {
            this.f31185a.set(element);
        }
    }

    public ReversedList(@NotNull List<T> delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f31184a = delegate;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int index, T element) {
        this.f31184a.add(v.w(this, index), element);
    }

    @Override // p174kotlin.collections.AbstractMutableList
    /* JADX INFO: renamed from: b */
    public final int getF10762b() {
        return this.f31184a.size();
    }

    @Override // p174kotlin.collections.AbstractMutableList
    public final T c(int i10) {
        return this.f31184a.remove(v.v(this, i10));
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f31184a.clear();
    }

    @Override // java.util.AbstractList, java.util.List
    public final T get(int index) {
        return this.f31184a.get(v.v(this, index));
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    @NotNull
    public final Iterator<T> iterator() {
        return new a(this, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    @NotNull
    public final ListIterator<T> listIterator() {
        return new a(this, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    @NotNull
    public final ListIterator<T> listIterator(int index) {
        return new a(this, index);
    }

    @Override // java.util.AbstractList, java.util.List
    public final T set(int index, T element) {
        return this.f31184a.set(v.v(this, index), element);
    }
}
