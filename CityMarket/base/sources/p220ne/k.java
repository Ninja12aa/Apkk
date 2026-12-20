package p220ne;

import E.z;
import androidx.datastore.preferences.protobuf.C1443e;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: SmartList.java */
/* JADX INFO: loaded from: classes3.dex */
public class k<E> extends AbstractList<E> implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f33745b;

    /* JADX INFO: compiled from: SmartList.java */
    public static class b<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f33746a = new b();

        private b() {
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public final T next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: compiled from: SmartList.java */
    public class c extends d<E> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f33747b;

        public c() {
            super();
            this.f33747b = ((AbstractList) k.this).modCount;
        }

        @Override // ne.k.d
        public final void a() {
            k kVar = k.this;
            int i10 = ((AbstractList) kVar).modCount;
            int i11 = this.f33747b;
            if (i10 == i11) {
                return;
            }
            throw new ConcurrentModificationException("ModCount: " + ((AbstractList) kVar).modCount + "; expected: " + i11);
        }

        @Override // ne.k.d
        public final E b() {
            return (E) k.this.f33745b;
        }

        @Override // java.util.Iterator
        public final void remove() {
            a();
            k.this.clear();
        }
    }

    /* JADX INFO: compiled from: SmartList.java */
    public static abstract class d<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f33749a;

        private d() {
        }

        public abstract void a();

        public abstract T b();

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return !this.f33749a;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (this.f33749a) {
                throw new NoSuchElementException();
            }
            this.f33749a = true;
            a();
            return b();
        }
    }

    public static /* synthetic */ void b(int i10) {
        String str = (i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 7) ? 2 : 3];
        switch (i10) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
                break;
            case 4:
                objArr[0] = "a";
                break;
            default:
                objArr[0] = "elements";
                break;
        }
        if (i10 == 2 || i10 == 3) {
            objArr[1] = "iterator";
        } else if (i10 == 5 || i10 == 6 || i10 == 7) {
            objArr[1] = "toArray";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
        }
        switch (i10) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                break;
            case 4:
                objArr[2] = "toArray";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 2 && i10 != 3 && i10 != 5 && i10 != 6 && i10 != 7) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, E e10) {
        int i11;
        if (i10 < 0 || i10 > (i11 = this.f33744a)) {
            StringBuilder sbK = z.k(i10, "Index: ", ", Size: ");
            sbK.append(this.f33744a);
            throw new IndexOutOfBoundsException(sbK.toString());
        }
        if (i11 == 0) {
            this.f33745b = e10;
        } else if (i11 == 1 && i10 == 0) {
            this.f33745b = new Object[]{e10, this.f33745b};
        } else {
            Object[] objArr = new Object[i11 + 1];
            if (i11 == 1) {
                objArr[0] = this.f33745b;
            } else {
                Object[] objArr2 = (Object[]) this.f33745b;
                System.arraycopy(objArr2, 0, objArr, 0, i10);
                System.arraycopy(objArr2, i10, objArr, i10 + 1, this.f33744a - i10);
            }
            objArr[i10] = e10;
            this.f33745b = objArr;
        }
        this.f33744a++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e10) {
        int i10 = this.f33744a;
        if (i10 == 0) {
            this.f33745b = e10;
        } else if (i10 == 1) {
            this.f33745b = new Object[]{this.f33745b, e10};
        } else {
            Object[] objArr = (Object[]) this.f33745b;
            int length = objArr.length;
            if (i10 >= length) {
                int i11 = C1443e.i(length, 3, 2, 1);
                int i12 = i10 + 1;
                if (i11 < i12) {
                    i11 = i12;
                }
                Object[] objArr2 = new Object[i11];
                this.f33745b = objArr2;
                System.arraycopy(objArr, 0, objArr2, 0, length);
                objArr = objArr2;
            }
            objArr[this.f33744a] = e10;
        }
        this.f33744a++;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f33745b = null;
        this.f33744a = 0;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i10) {
        int i11;
        if (i10 >= 0 && i10 < (i11 = this.f33744a)) {
            return i11 == 1 ? (E) this.f33745b : (E) ((Object[]) this.f33745b)[i10];
        }
        StringBuilder sbK = z.k(i10, "Index: ", ", Size: ");
        sbK.append(this.f33744a);
        throw new IndexOutOfBoundsException(sbK.toString());
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    @NotNull
    public final Iterator<E> iterator() {
        int i10 = this.f33744a;
        if (i10 == 0) {
            b bVar = b.f33746a;
            if (bVar != null) {
                return bVar;
            }
            b(2);
            throw null;
        }
        if (i10 == 1) {
            return new c();
        }
        Iterator<E> it = super.iterator();
        if (it != null) {
            return it;
        }
        b(3);
        throw null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E remove(int i10) {
        int i11;
        E e10;
        if (i10 < 0 || i10 >= (i11 = this.f33744a)) {
            StringBuilder sbK = z.k(i10, "Index: ", ", Size: ");
            sbK.append(this.f33744a);
            throw new IndexOutOfBoundsException(sbK.toString());
        }
        if (i11 == 1) {
            e10 = (E) this.f33745b;
            this.f33745b = null;
        } else {
            Object[] objArr = (Object[]) this.f33745b;
            Object obj = objArr[i10];
            if (i11 == 2) {
                this.f33745b = objArr[1 - i10];
            } else {
                int i12 = (i11 - i10) - 1;
                if (i12 > 0) {
                    System.arraycopy(objArr, i10 + 1, objArr, i10, i12);
                }
                objArr[this.f33744a - 1] = null;
            }
            e10 = (E) obj;
        }
        this.f33744a--;
        ((AbstractList) this).modCount++;
        return e10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E set(int i10, E e10) {
        int i11;
        if (i10 < 0 || i10 >= (i11 = this.f33744a)) {
            StringBuilder sbK = z.k(i10, "Index: ", ", Size: ");
            sbK.append(this.f33744a);
            throw new IndexOutOfBoundsException(sbK.toString());
        }
        if (i11 == 1) {
            E e11 = (E) this.f33745b;
            this.f33745b = e10;
            return e11;
        }
        Object[] objArr = (Object[]) this.f33745b;
        E e12 = (E) objArr[i10];
        objArr[i10] = e10;
        return e12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f33744a;
    }

    @Override // java.util.List
    public final void sort(Comparator<? super E> comparator) {
        int i10 = this.f33744a;
        if (i10 >= 2) {
            Arrays.sort((Object[]) this.f33745b, 0, i10, comparator);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @NotNull
    public final <T> T[] toArray(@NotNull T[] tArr) {
        if (tArr == 0) {
            b(4);
            throw null;
        }
        int length = tArr.length;
        int i10 = this.f33744a;
        if (i10 == 1) {
            if (length == 0) {
                T[] tArr2 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), 1));
                tArr2[0] = this.f33745b;
                return tArr2;
            }
            tArr[0] = this.f33745b;
        } else {
            if (length < i10) {
                T[] tArr3 = (T[]) Arrays.copyOf((Object[]) this.f33745b, i10, tArr.getClass());
                if (tArr3 != null) {
                    return tArr3;
                }
                b(6);
                throw null;
            }
            if (i10 != 0) {
                System.arraycopy(this.f33745b, 0, tArr, 0, i10);
            }
        }
        int i11 = this.f33744a;
        if (length > i11) {
            tArr[i11] = 0;
        }
        return tArr;
    }
}
