package p080f0;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.l;
import p174kotlin.jvm.internal.ArrayIterator;
import p174kotlin.jvm.internal.C2981c;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p219nd.e;

/* JADX INFO: compiled from: ArraySet.jvm.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001f\n\u0002\u0010#\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u000fB\u0013\b\u0007\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u001b\b\u0016\u0012\u0010\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00028\u0000\u0018\u00010\u0000¢\u0006\u0004\b\u0006\u0010\tB\u0019\b\u0016\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\u000bB\u001b\b\u0016\u0012\u0010\u0010\r\u001a\f\u0012\u0006\b\u0001\u0012\u00028\u0000\u0018\u00010\f¢\u0006\u0004\b\u0006\u0010\u000e¨\u0006\u0010"}, d2 = {"Lf0/b;", "E", "", "", "", "capacity", "<init>", "(I)V", "set", "(Lf0/b;)V", "", "(Ljava/util/Collection;)V", "", "array", "([Ljava/lang/Object;)V", "a", "collection"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b<E> implements Collection<E>, Set<E>, p219nd.b, e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public int[] f27194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public Object[] f27195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27196c;

    /* JADX INFO: compiled from: ArraySet.jvm.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lf0/b$a;", "Lf0/d;", "<init>", "(Lf0/b;)V", "collection"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class a extends d<E> {
        public a() {
            super(b.this.f27196c);
        }

        @Override // p080f0.d
        public final E b(int i10) {
            return (E) b.this.f27195b[i10];
        }

        @Override // p080f0.d
        public final void d(int i10) {
            b.this.c(i10);
        }
    }

    public b() {
        this(0, 1, null);
    }

    public b(int i10) {
        this.f27194a = p095g0.a.f27427a;
        this.f27195b = p095g0.a.f27429c;
        if (i10 > 0) {
            c.a(this, i10);
        }
    }

    public /* synthetic */ b(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public b(@Nullable b<? extends E> array) {
        this(0);
        if (array != null) {
            Intrinsics.checkNotNullParameter(array, "array");
            int i10 = array.f27196c;
            b(this.f27196c + i10);
            if (this.f27196c != 0) {
                for (int i11 = 0; i11 < i10; i11++) {
                    add(array.f27195b[i11]);
                }
            } else if (i10 > 0) {
                l.c(0, 0, i10, array.f27194a, this.f27194a);
                l.g(array.f27195b, 0, this.f27195b, i10, 6);
                if (this.f27196c != 0) {
                    throw new ConcurrentModificationException();
                }
                this.f27196c = i10;
            }
        }
    }

    public b(@Nullable Collection<? extends E> collection) {
        this(0);
        if (collection != null) {
            addAll(collection);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(@Nullable E[] eArr) {
        this(0);
        if (eArr != null) {
            ArrayIterator arrayIteratorA = C2981c.a(eArr);
            while (arrayIteratorA.hasNext()) {
                add(arrayIteratorA.next());
            }
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(E e10) {
        int i10;
        int iB;
        int i11 = this.f27196c;
        if (e10 == null) {
            Intrinsics.checkNotNullParameter(this, "<this>");
            iB = c.b(this, null, 0);
            i10 = 0;
        } else {
            int iHashCode = e10.hashCode();
            i10 = iHashCode;
            iB = c.b(this, e10, iHashCode);
        }
        if (iB >= 0) {
            return false;
        }
        int i12 = ~iB;
        int[] iArr = this.f27194a;
        if (i11 >= iArr.length) {
            int i13 = 8;
            if (i11 >= 8) {
                i13 = (i11 >> 1) + i11;
            } else if (i11 < 4) {
                i13 = 4;
            }
            Object[] objArr = this.f27195b;
            c.a(this, i13);
            if (i11 != this.f27196c) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f27194a;
            if (iArr2.length != 0) {
                l.c(0, 0, iArr.length, iArr, iArr2);
                l.g(objArr, 0, this.f27195b, objArr.length, 6);
            }
        }
        if (i12 < i11) {
            int[] iArr3 = this.f27194a;
            int i14 = i12 + 1;
            l.c(i14, i12, i11, iArr3, iArr3);
            Object[] objArr2 = this.f27195b;
            l.e(objArr2, i14, objArr2, i12, i11);
        }
        int i15 = this.f27196c;
        if (i11 == i15) {
            int[] iArr4 = this.f27194a;
            if (i12 < iArr4.length) {
                iArr4[i12] = i10;
                this.f27195b[i12] = e10;
                this.f27196c = i15 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(@NotNull Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        b(elements.size() + this.f27196c);
        Iterator<? extends E> it = elements.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    public final void b(int i10) {
        int i11 = this.f27196c;
        int[] iArr = this.f27194a;
        if (iArr.length < i10) {
            Object[] objArr = this.f27195b;
            c.a(this, i10);
            int i12 = this.f27196c;
            if (i12 > 0) {
                l.c(0, 0, i12, iArr, this.f27194a);
                l.g(objArr, 0, this.f27195b, this.f27196c, 6);
            }
        }
        if (this.f27196c != i11) {
            throw new ConcurrentModificationException();
        }
    }

    public final E c(int i10) {
        int i11 = this.f27196c;
        Object[] objArr = this.f27195b;
        E e10 = (E) objArr[i10];
        if (i11 <= 1) {
            clear();
        } else {
            int i12 = i11 - 1;
            int[] iArr = this.f27194a;
            if (iArr.length <= 8 || i11 >= iArr.length / 3) {
                if (i10 < i12) {
                    int i13 = i10 + 1;
                    l.c(i10, i13, i11, iArr, iArr);
                    Object[] objArr2 = this.f27195b;
                    l.e(objArr2, i10, objArr2, i13, i11);
                }
                this.f27195b[i12] = null;
            } else {
                c.a(this, i11 > 8 ? i11 + (i11 >> 1) : 8);
                if (i10 > 0) {
                    l.c(0, 0, i10, iArr, this.f27194a);
                    l.g(objArr, 0, this.f27195b, i10, 6);
                }
                if (i10 < i12) {
                    int i14 = i10 + 1;
                    l.c(i10, i14, i11, iArr, this.f27194a);
                    l.e(objArr, i10, this.f27195b, i14, i11);
                }
            }
            if (i11 != this.f27196c) {
                throw new ConcurrentModificationException();
            }
            this.f27196c = i12;
        }
        return e10;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        if (this.f27196c != 0) {
            int[] iArr = p095g0.a.f27427a;
            Intrinsics.checkNotNullParameter(iArr, "<set-?>");
            this.f27194a = iArr;
            Object[] objArr = p095g0.a.f27429c;
            Intrinsics.checkNotNullParameter(objArr, "<set-?>");
            this.f27195b = objArr;
            this.f27196c = 0;
        }
        if (this.f27196c != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        int iB;
        if (obj == null) {
            Intrinsics.checkNotNullParameter(this, "<this>");
            iB = c.b(this, null, 0);
        } else {
            iB = c.b(this, obj, obj.hashCode());
        }
        return iB >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(@NotNull Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Iterator<? extends Object> it = elements.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof Set) && this.f27196c == ((Set) obj).size()) {
            try {
                int i10 = this.f27196c;
                for (int i11 = 0; i11 < i10; i11++) {
                    if (((Set) obj).contains(this.f27195b[i11])) {
                    }
                }
                return true;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.f27194a;
        int i10 = this.f27196c;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 += iArr[i12];
        }
        return i11;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f27196c <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    @NotNull
    public final Iterator<E> iterator() {
        return new a();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iB;
        if (obj == null) {
            Intrinsics.checkNotNullParameter(this, "<this>");
            iB = c.b(this, null, 0);
        } else {
            iB = c.b(this, obj, obj.hashCode());
        }
        if (iB < 0) {
            return false;
        }
        c(iB);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(@NotNull Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Iterator<? extends Object> it = elements.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(@NotNull Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        boolean z10 = false;
        for (int i10 = this.f27196c - 1; -1 < i10; i10--) {
            if (!CollectionsKt.B(elements, this.f27195b[i10])) {
                c(i10);
                z10 = true;
            }
        }
        return z10;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f27196c;
    }

    @Override // java.util.Collection, java.util.Set
    @NotNull
    public final Object[] toArray() {
        return l.i(0, this.f27196c, this.f27195b);
    }

    @Override // java.util.Collection, java.util.Set
    @NotNull
    public final <T> T[] toArray(@NotNull T[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        int i10 = this.f27196c;
        if (array.length < i10) {
            array = (T[]) ((Object[]) Array.newInstance(array.getClass().getComponentType(), i10));
        } else if (array.length > i10) {
            array[i10] = null;
        }
        l.e(this.f27195b, 0, array, 0, this.f27196c);
        T[] result = array;
        Intrinsics.checkNotNullExpressionValue(result, "result");
        return array;
    }

    @NotNull
    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f27196c * 14);
        sb2.append('{');
        int i10 = this.f27196c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            Object obj = this.f27195b[i11];
            if (obj != this) {
                sb2.append(obj);
            } else {
                sb2.append("(this Set)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }
}
