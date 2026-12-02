package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.jvm.internal.markers.KMappedMarker;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class c extends kotlin.collections.b implements List, KMappedMarker {

    /* renamed from: b, reason: collision with root package name */
    public static final a f13318b = new a(null);

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {
        public /* synthetic */ a(s5.f fVar) {
            this();
        }

        public final void a(int i6, int i7, int i8) {
            if (i6 >= 0 && i7 <= i8) {
                if (i6 <= i7) {
                    return;
                }
                throw new IllegalArgumentException("startIndex: " + i6 + " > endIndex: " + i7);
            }
            throw new IndexOutOfBoundsException("startIndex: " + i6 + ", endIndex: " + i7 + ", size: " + i8);
        }

        public final void b(int i6, int i7) {
            if (i6 >= 0 && i6 < i7) {
                return;
            }
            throw new IndexOutOfBoundsException("index: " + i6 + ", size: " + i7);
        }

        public final void c(int i6, int i7) {
            if (i6 >= 0 && i6 <= i7) {
                return;
            }
            throw new IndexOutOfBoundsException("index: " + i6 + ", size: " + i7);
        }

        public final void d(int i6, int i7, int i8) {
            if (i6 >= 0 && i7 <= i8) {
                if (i6 <= i7) {
                    return;
                }
                throw new IllegalArgumentException("fromIndex: " + i6 + " > toIndex: " + i7);
            }
            throw new IndexOutOfBoundsException("fromIndex: " + i6 + ", toIndex: " + i7 + ", size: " + i8);
        }

        public final int e(int i6, int i7) {
            int i8 = i6 + (i6 >> 1);
            if (i8 - i7 < 0) {
                i8 = i7;
            }
            if (i8 - 2147483639 > 0) {
                if (i7 <= 2147483639) {
                    return 2147483639;
                }
                return Integer.MAX_VALUE;
            }
            return i8;
        }

        public final boolean f(Collection collection, Collection collection2) {
            s5.h.f(collection, "c");
            s5.h.f(collection2, "other");
            if (collection.size() != collection2.size()) {
                return false;
            }
            Iterator it = collection2.iterator();
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                if (!s5.h.a(it2.next(), it.next())) {
                    return false;
                }
            }
            return true;
        }

        public final int g(Collection collection) {
            int i6;
            s5.h.f(collection, "c");
            int i7 = 1;
            for (Object obj : collection) {
                int i8 = i7 * 31;
                if (obj != null) {
                    i6 = obj.hashCode();
                } else {
                    i6 = 0;
                }
                i7 = i8 + i6;
            }
            return i7;
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b implements Iterator, KMappedMarker {

        /* renamed from: b, reason: collision with root package name */
        private int f13319b;

        public b() {
        }

        protected final int a() {
            return this.f13319b;
        }

        protected final void b(int i6) {
            this.f13319b = i6;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f13319b < c.this.size()) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (hasNext()) {
                c cVar = c.this;
                int i6 = this.f13319b;
                this.f13319b = i6 + 1;
                return cVar.get(i6);
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: kotlin.collections.c$c, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private class C0146c extends b implements ListIterator, KMappedMarker {
        public C0146c(int i6) {
            super();
            c.f13318b.c(i6, c.this.size());
            b(i6);
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            if (a() > 0) {
                return true;
            }
            return false;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return a();
        }

        @Override // java.util.ListIterator
        public Object previous() {
            if (hasPrevious()) {
                c cVar = c.this;
                b(a() - 1);
                return cVar.get(a());
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return a() - 1;
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static final class d extends c implements RandomAccess {

        /* renamed from: e, reason: collision with root package name */
        private final c f13322e;

        /* renamed from: f, reason: collision with root package name */
        private final int f13323f;

        /* renamed from: g, reason: collision with root package name */
        private int f13324g;

        public d(c cVar, int i6, int i7) {
            s5.h.f(cVar, "list");
            this.f13322e = cVar;
            this.f13323f = i6;
            c.f13318b.d(i6, i7, cVar.size());
            this.f13324g = i7 - i6;
        }

        @Override // kotlin.collections.b
        public int b() {
            return this.f13324g;
        }

        @Override // kotlin.collections.c, java.util.List
        public Object get(int i6) {
            c.f13318b.b(i6, this.f13324g);
            return this.f13322e.get(this.f13323f + i6);
        }

        @Override // kotlin.collections.c, java.util.List
        public List subList(int i6, int i7) {
            c.f13318b.d(i6, i7, this.f13324g);
            c cVar = this.f13322e;
            int i8 = this.f13323f;
            return new d(cVar, i6 + i8, i8 + i7);
        }
    }

    @Override // java.util.List
    public void add(int i6, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int i6, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        return f13318b.f(this, (Collection) obj);
    }

    @Override // java.util.List
    public abstract Object get(int i6);

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        return f13318b.g(this);
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        Iterator it = iterator();
        int i6 = 0;
        while (it.hasNext()) {
            if (s5.h.a(it.next(), obj)) {
                return i6;
            }
            i6++;
        }
        return -1;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return new b();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        ListIterator listIterator = listIterator(size());
        while (listIterator.hasPrevious()) {
            if (s5.h.a(listIterator.previous(), obj)) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return new C0146c(0);
    }

    @Override // java.util.List
    public Object remove(int i6) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public Object set(int i6, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public List subList(int i6, int i7) {
        return new d(this, i6, i7);
    }

    @Override // java.util.List
    public ListIterator listIterator(int i6) {
        return new C0146c(i6);
    }
}
