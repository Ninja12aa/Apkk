package p220ne;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.AbstractMutableSet;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.H;
import p174kotlin.jvm.internal.ArrayIterator;
import p174kotlin.jvm.internal.C2981c;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.P;

/* JADX INFO: compiled from: SmartSet.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class l<T> extends AbstractMutableSet<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final b f33750c = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public Object f33751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33752b;

    /* JADX INFO: compiled from: SmartSet.kt */
    public static final class a<T> implements Iterator<T>, p219nd.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final ArrayIterator f33753a;

        public a(@NotNull T[] array) {
            Intrinsics.checkNotNullParameter(array, "array");
            this.f33753a = C2981c.a(array);
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f33753a.hasNext();
        }

        @Override // java.util.Iterator
        public final T next() {
            return (T) this.f33753a.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: SmartSet.kt */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public static l a() {
            return new l(null);
        }
    }

    /* JADX INFO: compiled from: SmartSet.kt */
    public static final class c<T> implements Iterator<T>, p219nd.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f33754a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f33755b = true;

        public c(T t10) {
            this.f33754a = t10;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f33755b;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (!this.f33755b) {
                throw new NoSuchElementException();
            }
            this.f33755b = false;
            return this.f33754a;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    private l() {
    }

    public /* synthetic */ l(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(T t10) {
        Object obj;
        int i10 = this.f33752b;
        if (i10 == 0) {
            this.f33751a = t10;
        } else if (i10 == 1) {
            if (Intrinsics.a(this.f33751a, t10)) {
                return false;
            }
            this.f33751a = new Object[]{this.f33751a, t10};
        } else if (i10 < 5) {
            Object obj2 = this.f33751a;
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            Object[] objArr = (Object[]) obj2;
            if (C2978n.q(objArr, t10)) {
                return false;
            }
            int i11 = this.f33752b;
            if (i11 == 4) {
                Object[] elements = Arrays.copyOf(objArr, objArr.length);
                Intrinsics.checkNotNullParameter(elements, "elements");
                LinkedHashSet linkedHashSet = new LinkedHashSet(H.c(elements.length));
                C2978n.G(elements, linkedHashSet);
                linkedHashSet.add(t10);
                obj = linkedHashSet;
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(objArr, i11 + 1);
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
                objArrCopyOf[objArrCopyOf.length - 1] = t10;
                obj = objArrCopyOf;
            }
            this.f33751a = obj;
        } else {
            Object obj3 = this.f33751a;
            Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
            if (!P.d(obj3).add(t10)) {
                return false;
            }
        }
        this.f33752b++;
        return true;
    }

    @Override // p174kotlin.collections.AbstractMutableSet
    public final int b() {
        return this.f33752b;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f33751a = null;
        this.f33752b = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (b() == 0) {
            return false;
        }
        if (b() == 1) {
            return Intrinsics.a(this.f33751a, obj);
        }
        if (b() < 5) {
            Object obj2 = this.f33751a;
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return C2978n.q((Object[]) obj2, obj);
        }
        Object obj3 = this.f33751a;
        Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.collections.Set<T of org.jetbrains.kotlin.utils.SmartSet>");
        return ((Set) obj3).contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    @NotNull
    public final Iterator<T> iterator() {
        if (b() == 0) {
            return Collections.emptySet().iterator();
        }
        if (b() == 1) {
            return new c(this.f33751a);
        }
        if (b() < 5) {
            Object obj = this.f33751a;
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return new a((Object[]) obj);
        }
        Object obj2 = this.f33751a;
        Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
        return P.d(obj2).iterator();
    }
}
