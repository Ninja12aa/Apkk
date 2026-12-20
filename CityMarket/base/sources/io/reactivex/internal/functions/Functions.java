package io.reactivex.internal.functions;

import Ic.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class Functions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f29184a = new n();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j f29185b = new j();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f29186c = new g();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h f29187d = new h();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final w f29188e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final B f29189f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final m f29190g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final v f29191h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final r f29192i;

    public static final class A<K, V, T> implements b<Map<K, Collection<V>>, T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Ic.n<? super K, ? extends Collection<? super V>> f29193a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ic.n<? super T, ? extends V> f29194b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Ic.n<? super T, ? extends K> f29195c;

        public A(Ic.n<? super K, ? extends Collection<? super V>> nVar, Ic.n<? super T, ? extends V> nVar2, Ic.n<? super T, ? extends K> nVar3) {
            this.f29193a = nVar;
            this.f29194b = nVar2;
            this.f29195c = nVar3;
        }

        @Override // Ic.b
        public final void a(Object obj, Object obj2) {
            Map map = (Map) obj;
            K kApply = this.f29195c.apply(obj2);
            Collection<? super V> collectionApply = (Collection) map.get(kApply);
            if (collectionApply == null) {
                collectionApply = this.f29193a.apply(kApply);
                map.put(kApply, collectionApply);
            }
            collectionApply.add(this.f29194b.apply(obj2));
        }
    }

    public static final class B implements Ic.o<Object> {
        @Override // Ic.o
        public final boolean test(Object obj) {
            return true;
        }
    }

    public enum HashSetCallable implements Callable<Set<Object>> {
        INSTANCE;

        @Override // java.util.concurrent.Callable
        public Set<Object> call() {
            return new HashSet();
        }
    }

    public enum NaturalComparator implements Comparator<Object> {
        INSTANCE;

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.functions.Functions$a, reason: case insensitive filesystem */
    public static final class C2894a<T> implements Ic.f<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Ic.a f29196a;

        public C2894a(Ic.a aVar) {
            this.f29196a = aVar;
        }

        @Override // Ic.f
        public final void accept(T t10) {
            this.f29196a.run();
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.functions.Functions$b, reason: case insensitive filesystem */
    public static final class C2895b<T1, T2, R> implements Ic.n<Object[], R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Ic.c<? super T1, ? super T2, ? extends R> f29197a;

        public C2895b(Ic.c<? super T1, ? super T2, ? extends R> cVar) {
            this.f29197a = cVar;
        }

        @Override // Ic.n
        public final Object apply(Object[] objArr) {
            Object[] objArr2 = objArr;
            if (objArr2.length == 2) {
                return this.f29197a.apply(objArr2[0], objArr2[1]);
            }
            throw new IllegalArgumentException("Array of size 2 expected but got " + objArr2.length);
        }
    }

    public static final class c<T> implements Callable<List<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f29198a;

        public c(int i10) {
            this.f29198a = i10;
        }

        @Override // java.util.concurrent.Callable
        public final Object call() {
            return new ArrayList(this.f29198a);
        }
    }

    public static final class d<T> implements Ic.o<T> {
        public d(Ic.e eVar) {
        }

        @Override // Ic.o
        public final boolean test(T t10) {
            throw null;
        }
    }

    public static final class e<T, U> implements Ic.n<T, U> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<U> f29199a;

        public e(Class<U> cls) {
            this.f29199a = cls;
        }

        @Override // Ic.n
        public final U apply(T t10) {
            return this.f29199a.cast(t10);
        }
    }

    public static final class f<T, U> implements Ic.o<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<U> f29200a;

        public f(Class<U> cls) {
            this.f29200a = cls;
        }

        @Override // Ic.o
        public final boolean test(T t10) {
            return this.f29200a.isInstance(t10);
        }
    }

    public static final class g implements Ic.a {
        @Override // Ic.a
        public final void run() {
        }

        public final String toString() {
            return "EmptyAction";
        }
    }

    public static final class h implements Ic.f<Object> {
        @Override // Ic.f
        public final void accept(Object obj) {
        }

        public final String toString() {
            return "EmptyConsumer";
        }
    }

    public static final class i {
    }

    public static final class j implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
        }

        public final String toString() {
            return "EmptyRunnable";
        }
    }

    public static final class k<T> implements Ic.o<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f29201a;

        public k(T t10) {
            this.f29201a = t10;
        }

        @Override // Ic.o
        public final boolean test(T t10) {
            return a.a(t10, this.f29201a);
        }
    }

    public static final class l implements Ic.f<Throwable> {
        @Override // Ic.f
        public final void accept(Throwable th) {
            Vc.a.b(th);
        }
    }

    public static final class m implements Ic.o<Object> {
        @Override // Ic.o
        public final boolean test(Object obj) {
            return false;
        }
    }

    public static final class n implements Ic.n<Object, Object> {
        @Override // Ic.n
        public final Object apply(Object obj) {
            return obj;
        }

        public final String toString() {
            return "IdentityFunction";
        }
    }

    public static final class o<T, U> implements Callable<U>, Ic.n<T, U> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final U f29202a;

        public o(U u10) {
            this.f29202a = u10;
        }

        @Override // Ic.n
        public final U apply(T t10) {
            return this.f29202a;
        }

        @Override // java.util.concurrent.Callable
        public final U call() {
            return this.f29202a;
        }
    }

    public static final class p<T> implements Ic.n<List<T>, List<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Comparator<? super T> f29203a;

        public p(Comparator<? super T> comparator) {
            this.f29203a = comparator;
        }

        @Override // Ic.n
        public final Object apply(Object obj) {
            List list = (List) obj;
            Collections.sort(list, this.f29203a);
            return list;
        }
    }

    public static final class q implements Ic.f<Ue.c> {
        @Override // Ic.f
        public final void accept(Ue.c cVar) {
            cVar.request(Long.MAX_VALUE);
        }
    }

    public static final class r implements Comparator<Object> {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    }

    public static final class s<T> implements Ic.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Ic.f<? super Fc.j<T>> f29204a;

        public s(Ic.f<? super Fc.j<T>> fVar) {
            this.f29204a = fVar;
        }

        @Override // Ic.a
        public final void run() {
            this.f29204a.accept(Fc.j.f2292b);
        }
    }

    public static final class t<T> implements Ic.f<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Ic.f<? super Fc.j<T>> f29205a;

        public t(Ic.f<? super Fc.j<T>> fVar) {
            this.f29205a = fVar;
        }

        @Override // Ic.f
        public final void accept(Throwable th) {
            this.f29205a.accept(Fc.j.a(th));
        }
    }

    public static final class u<T> implements Ic.f<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Ic.f<? super Fc.j<T>> f29206a;

        public u(Ic.f<? super Fc.j<T>> fVar) {
            this.f29206a = fVar;
        }

        @Override // Ic.f
        public final void accept(T t10) {
            this.f29206a.accept(Fc.j.b(t10));
        }
    }

    public static final class v implements Callable<Object> {
        @Override // java.util.concurrent.Callable
        public final Object call() {
            return null;
        }
    }

    public static final class w implements Ic.f<Throwable> {
        @Override // Ic.f
        public final void accept(Throwable th) {
            Vc.a.b(new Hc.d(th));
        }
    }

    public static final class x<T> implements Ic.n<T, Wc.b<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TimeUnit f29207a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Fc.r f29208b;

        public x(TimeUnit timeUnit, Fc.r rVar) {
            this.f29207a = timeUnit;
            this.f29208b = rVar;
        }

        @Override // Ic.n
        public final Object apply(Object obj) {
            this.f29208b.getClass();
            TimeUnit timeUnit = this.f29207a;
            return new Wc.b(obj, Fc.r.b(timeUnit), timeUnit);
        }
    }

    public static final class y<K, T> implements b<Map<K, T>, T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Ic.n<? super T, ? extends K> f29209a;

        public y(Ic.n<? super T, ? extends K> nVar) {
            this.f29209a = nVar;
        }

        @Override // Ic.b
        public final void a(Object obj, Object obj2) {
            ((Map) obj).put(this.f29209a.apply(obj2), obj2);
        }
    }

    public static final class z<K, V, T> implements b<Map<K, V>, T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Ic.n<? super T, ? extends V> f29210a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ic.n<? super T, ? extends K> f29211b;

        public z(Ic.n<? super T, ? extends V> nVar, Ic.n<? super T, ? extends K> nVar2) {
            this.f29210a = nVar;
            this.f29211b = nVar2;
        }

        @Override // Ic.b
        public final void a(Object obj, Object obj2) {
            ((Map) obj).put(this.f29211b.apply(obj2), this.f29210a.apply(obj2));
        }
    }

    static {
        new l();
        f29188e = new w();
        new i();
        f29189f = new B();
        f29190g = new m();
        f29191h = new v();
        f29192i = new r();
        new q();
    }

    private Functions() {
        throw new IllegalStateException("No instances!");
    }

    public static <T> Callable<Set<T>> a() {
        return HashSetCallable.INSTANCE;
    }

    public static <T> Comparator<T> b() {
        return NaturalComparator.INSTANCE;
    }
}
