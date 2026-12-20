package com.google.common.collect;

import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class TreeMultiset<E> extends AbstractC2383g<E> implements Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f20785h = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient d<c<E>> f20786e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient C2393q<E> f20787f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient c<E> f20788g;

    public enum Aggregate {
        SIZE { // from class: com.google.common.collect.TreeMultiset.Aggregate.1
            @Override // com.google.common.collect.TreeMultiset.Aggregate
            public int nodeAggregate(c<?> cVar) {
                return cVar.f20794b;
            }

            @Override // com.google.common.collect.TreeMultiset.Aggregate
            public long treeAggregate(c<?> cVar) {
                if (cVar == null) {
                    return 0L;
                }
                return cVar.f20796d;
            }
        },
        DISTINCT { // from class: com.google.common.collect.TreeMultiset.Aggregate.2
            @Override // com.google.common.collect.TreeMultiset.Aggregate
            public int nodeAggregate(c<?> cVar) {
                return 1;
            }

            @Override // com.google.common.collect.TreeMultiset.Aggregate
            public long treeAggregate(c<?> cVar) {
                if (cVar == null) {
                    return 0L;
                }
                return cVar.f20795c;
            }
        };

        /* synthetic */ Aggregate(j0 j0Var) {
            this();
        }

        public abstract int nodeAggregate(c<?> cVar);

        public abstract long treeAggregate(c<?> cVar);
    }

    public class a implements Iterator<J.a<E>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c<E> f20789a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public j0 f20790b;

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public a() {
            c<E> cVarB;
            c cVar = TreeMultiset.this.f20786e.f20802a;
            c<E> cVar2 = null;
            if (cVar != null) {
                C2393q<E> c2393q = TreeMultiset.this.f20787f;
                boolean z10 = c2393q.f20866b;
                c<E> cVar3 = TreeMultiset.this.f20788g;
                if (z10) {
                    Comparator<? super E> comparator = TreeMultiset.this.f20848c;
                    E e10 = c2393q.f20867c;
                    cVarB = cVar.b(comparator, e10);
                    if (cVarB != null) {
                        if (c2393q.f20868d == BoundType.OPEN && comparator.compare(e10, cVarB.f20793a) == 0) {
                            cVarB = cVarB.f20801i;
                            Objects.requireNonNull(cVarB);
                        }
                    }
                } else {
                    cVarB = cVar3.f20801i;
                    Objects.requireNonNull(cVarB);
                }
                if (cVarB != cVar3 && c2393q.b(cVarB.f20793a)) {
                    cVar2 = cVarB;
                }
            }
            this.f20789a = cVar2;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            c<E> cVar = this.f20789a;
            if (cVar == null) {
                return false;
            }
            if (!TreeMultiset.this.f20787f.e(cVar.f20793a)) {
                return true;
            }
            this.f20789a = null;
            return false;
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            c<E> cVar = this.f20789a;
            Objects.requireNonNull(cVar);
            int i10 = TreeMultiset.f20785h;
            TreeMultiset treeMultiset = TreeMultiset.this;
            treeMultiset.getClass();
            j0 j0Var = new j0(treeMultiset, cVar);
            this.f20790b = j0Var;
            c<E> cVar2 = this.f20789a.f20801i;
            Objects.requireNonNull(cVar2);
            if (cVar2 == treeMultiset.f20788g) {
                this.f20789a = null;
            } else {
                c<E> cVar3 = this.f20789a.f20801i;
                Objects.requireNonNull(cVar3);
                this.f20789a = cVar3;
            }
            return j0Var;
        }

        @Override // java.util.Iterator
        public final void remove() {
            com.google.common.base.o.m("no calls to next() since the last call to remove()", this.f20790b != null);
            TreeMultiset.this.Z0(this.f20790b.f20855a.f20793a);
            this.f20790b = null;
        }
    }

    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20792a;

        static {
            int[] iArr = new int[BoundType.values().length];
            f20792a = iArr;
            try {
                iArr[BoundType.OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20792a[BoundType.CLOSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static final class c<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final E f20793a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f20794b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f20795c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f20796d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f20797e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public c<E> f20798f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public c<E> f20799g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public c<E> f20800h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public c<E> f20801i;

        public c() {
            this.f20793a = null;
            this.f20794b = 1;
        }

        public c(E e10, int i10) {
            com.google.common.base.o.e(i10 > 0);
            this.f20793a = e10;
            this.f20794b = i10;
            this.f20796d = i10;
            this.f20795c = 1;
            this.f20797e = 1;
            this.f20798f = null;
            this.f20799g = null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final c<E> a(Comparator<? super E> comparator, E e10, int i10, int[] iArr) {
            int iCompare = comparator.compare(e10, this.f20793a);
            if (iCompare < 0) {
                c<E> cVar = this.f20798f;
                if (cVar != null) {
                    int i11 = cVar.f20797e;
                    c<E> cVarA = cVar.a(comparator, e10, i10, iArr);
                    this.f20798f = cVarA;
                    if (iArr[0] == 0) {
                        this.f20795c++;
                    }
                    this.f20796d += (long) i10;
                    return cVarA.f20797e == i11 ? this : f();
                }
                iArr[0] = 0;
                this.f20798f = new c<>(e10, i10);
                c<E> cVar2 = this.f20800h;
                Objects.requireNonNull(cVar2);
                c<E> cVar3 = this.f20798f;
                int i12 = TreeMultiset.f20785h;
                cVar2.f20801i = cVar3;
                cVar3.f20800h = cVar2;
                cVar3.f20801i = this;
                this.f20800h = cVar3;
                this.f20797e = Math.max(2, this.f20797e);
                this.f20795c++;
                this.f20796d += (long) i10;
                return this;
            }
            if (iCompare <= 0) {
                int i13 = this.f20794b;
                iArr[0] = i13;
                long j10 = i10;
                com.google.common.base.o.e(((long) i13) + j10 <= 2147483647L);
                this.f20794b += i10;
                this.f20796d += j10;
                return this;
            }
            c<E> cVar4 = this.f20799g;
            if (cVar4 != null) {
                int i14 = cVar4.f20797e;
                c<E> cVarA2 = cVar4.a(comparator, e10, i10, iArr);
                this.f20799g = cVarA2;
                if (iArr[0] == 0) {
                    this.f20795c++;
                }
                this.f20796d += (long) i10;
                return cVarA2.f20797e == i14 ? this : f();
            }
            iArr[0] = 0;
            c<E> cVar5 = new c<>(e10, i10);
            this.f20799g = cVar5;
            c<E> cVar6 = this.f20801i;
            Objects.requireNonNull(cVar6);
            int i15 = TreeMultiset.f20785h;
            this.f20801i = cVar5;
            cVar5.f20800h = this;
            cVar5.f20801i = cVar6;
            cVar6.f20800h = cVar5;
            this.f20797e = Math.max(2, this.f20797e);
            this.f20795c++;
            this.f20796d += (long) i10;
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final c<E> b(Comparator<? super E> comparator, E e10) {
            int iCompare = comparator.compare(e10, this.f20793a);
            if (iCompare < 0) {
                c<E> cVar = this.f20798f;
                return cVar == null ? this : (c) com.google.common.base.k.a(cVar.b(comparator, e10), this);
            }
            if (iCompare == 0) {
                return this;
            }
            c<E> cVar2 = this.f20799g;
            if (cVar2 == null) {
                return null;
            }
            return cVar2.b(comparator, e10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final int c(Comparator<? super E> comparator, E e10) {
            int iCompare = comparator.compare(e10, this.f20793a);
            if (iCompare < 0) {
                c<E> cVar = this.f20798f;
                if (cVar == null) {
                    return 0;
                }
                return cVar.c(comparator, e10);
            }
            if (iCompare <= 0) {
                return this.f20794b;
            }
            c<E> cVar2 = this.f20799g;
            if (cVar2 == null) {
                return 0;
            }
            return cVar2.c(comparator, e10);
        }

        public final c<E> d() {
            int i10 = this.f20794b;
            this.f20794b = 0;
            c<E> cVar = this.f20800h;
            Objects.requireNonNull(cVar);
            c<E> cVar2 = this.f20801i;
            Objects.requireNonNull(cVar2);
            int i11 = TreeMultiset.f20785h;
            cVar.f20801i = cVar2;
            cVar2.f20800h = cVar;
            c<E> cVar3 = this.f20798f;
            if (cVar3 == null) {
                return this.f20799g;
            }
            c<E> cVar4 = this.f20799g;
            if (cVar4 == null) {
                return cVar3;
            }
            if (cVar3.f20797e >= cVar4.f20797e) {
                c<E> cVar5 = this.f20800h;
                Objects.requireNonNull(cVar5);
                cVar5.f20798f = this.f20798f.j(cVar5);
                cVar5.f20799g = this.f20799g;
                cVar5.f20795c = this.f20795c - 1;
                cVar5.f20796d = this.f20796d - ((long) i10);
                return cVar5.f();
            }
            c<E> cVar6 = this.f20801i;
            Objects.requireNonNull(cVar6);
            cVar6.f20799g = this.f20799g.k(cVar6);
            cVar6.f20798f = this.f20798f;
            cVar6.f20795c = this.f20795c - 1;
            cVar6.f20796d = this.f20796d - ((long) i10);
            return cVar6.f();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final c<E> e(Comparator<? super E> comparator, E e10) {
            int iCompare = comparator.compare(e10, this.f20793a);
            if (iCompare > 0) {
                c<E> cVar = this.f20799g;
                return cVar == null ? this : (c) com.google.common.base.k.a(cVar.e(comparator, e10), this);
            }
            if (iCompare == 0) {
                return this;
            }
            c<E> cVar2 = this.f20798f;
            if (cVar2 == null) {
                return null;
            }
            return cVar2.e(comparator, e10);
        }

        public final c<E> f() {
            c<E> cVar = this.f20798f;
            int i10 = cVar == null ? 0 : cVar.f20797e;
            c<E> cVar2 = this.f20799g;
            int i11 = i10 - (cVar2 == null ? 0 : cVar2.f20797e);
            if (i11 == -2) {
                Objects.requireNonNull(cVar2);
                c<E> cVar3 = this.f20799g;
                c<E> cVar4 = cVar3.f20798f;
                int i12 = cVar4 == null ? 0 : cVar4.f20797e;
                c<E> cVar5 = cVar3.f20799g;
                if (i12 - (cVar5 != null ? cVar5.f20797e : 0) > 0) {
                    this.f20799g = cVar3.m();
                }
                return l();
            }
            if (i11 != 2) {
                h();
                return this;
            }
            Objects.requireNonNull(cVar);
            c<E> cVar6 = this.f20798f;
            c<E> cVar7 = cVar6.f20798f;
            int i13 = cVar7 == null ? 0 : cVar7.f20797e;
            c<E> cVar8 = cVar6.f20799g;
            if (i13 - (cVar8 != null ? cVar8.f20797e : 0) < 0) {
                this.f20798f = cVar6.l();
            }
            return m();
        }

        public final void g() {
            c<E> cVar = this.f20798f;
            int i10 = TreeMultiset.f20785h;
            int i11 = (cVar == null ? 0 : cVar.f20795c) + 1;
            c<E> cVar2 = this.f20799g;
            this.f20795c = (cVar2 != null ? cVar2.f20795c : 0) + i11;
            this.f20796d = (cVar2 != null ? cVar2.f20796d : 0L) + (cVar == null ? 0L : cVar.f20796d) + ((long) this.f20794b);
            h();
        }

        public final void h() {
            c<E> cVar = this.f20798f;
            int i10 = cVar == null ? 0 : cVar.f20797e;
            c<E> cVar2 = this.f20799g;
            this.f20797e = Math.max(i10, cVar2 != null ? cVar2.f20797e : 0) + 1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final c<E> i(Comparator<? super E> comparator, E e10, int i10, int[] iArr) {
            int iCompare = comparator.compare(e10, this.f20793a);
            if (iCompare < 0) {
                c<E> cVar = this.f20798f;
                if (cVar == null) {
                    iArr[0] = 0;
                    return this;
                }
                this.f20798f = cVar.i(comparator, e10, i10, iArr);
                int i11 = iArr[0];
                if (i11 > 0) {
                    if (i10 >= i11) {
                        this.f20795c--;
                        this.f20796d -= (long) i11;
                    } else {
                        this.f20796d -= (long) i10;
                    }
                }
                return i11 == 0 ? this : f();
            }
            if (iCompare <= 0) {
                int i12 = this.f20794b;
                iArr[0] = i12;
                if (i10 >= i12) {
                    return d();
                }
                this.f20794b = i12 - i10;
                this.f20796d -= (long) i10;
                return this;
            }
            c<E> cVar2 = this.f20799g;
            if (cVar2 == null) {
                iArr[0] = 0;
                return this;
            }
            this.f20799g = cVar2.i(comparator, e10, i10, iArr);
            int i13 = iArr[0];
            if (i13 > 0) {
                if (i10 >= i13) {
                    this.f20795c--;
                    this.f20796d -= (long) i13;
                } else {
                    this.f20796d -= (long) i10;
                }
            }
            return f();
        }

        public final c<E> j(c<E> cVar) {
            c<E> cVar2 = this.f20799g;
            if (cVar2 == null) {
                return this.f20798f;
            }
            this.f20799g = cVar2.j(cVar);
            this.f20795c--;
            this.f20796d -= (long) cVar.f20794b;
            return f();
        }

        public final c<E> k(c<E> cVar) {
            c<E> cVar2 = this.f20798f;
            if (cVar2 == null) {
                return this.f20799g;
            }
            this.f20798f = cVar2.k(cVar);
            this.f20795c--;
            this.f20796d -= (long) cVar.f20794b;
            return f();
        }

        public final c<E> l() {
            com.google.common.base.o.n(this.f20799g != null);
            c<E> cVar = this.f20799g;
            this.f20799g = cVar.f20798f;
            cVar.f20798f = this;
            cVar.f20796d = this.f20796d;
            cVar.f20795c = this.f20795c;
            g();
            cVar.h();
            return cVar;
        }

        public final c<E> m() {
            com.google.common.base.o.n(this.f20798f != null);
            c<E> cVar = this.f20798f;
            this.f20798f = cVar.f20799g;
            cVar.f20799g = this;
            cVar.f20796d = this.f20796d;
            cVar.f20795c = this.f20795c;
            g();
            cVar.h();
            return cVar;
        }

        public final c n(Comparator comparator, Object obj, int i10, int[] iArr) {
            int iCompare = comparator.compare(obj, this.f20793a);
            if (iCompare < 0) {
                c<E> cVar = this.f20798f;
                if (cVar == null) {
                    iArr[0] = 0;
                    return this;
                }
                this.f20798f = cVar.n(comparator, obj, i10, iArr);
                int i11 = iArr[0];
                if (i11 == i10) {
                    if (i11 != 0) {
                        this.f20795c--;
                    }
                    this.f20796d += (long) (0 - i11);
                }
                return f();
            }
            if (iCompare <= 0) {
                int i12 = this.f20794b;
                iArr[0] = i12;
                return i10 == i12 ? d() : this;
            }
            c<E> cVar2 = this.f20799g;
            if (cVar2 == null) {
                iArr[0] = 0;
                return this;
            }
            this.f20799g = cVar2.n(comparator, obj, i10, iArr);
            int i13 = iArr[0];
            if (i13 == i10) {
                if (i13 != 0) {
                    this.f20795c--;
                }
                this.f20796d += (long) (0 - i13);
            }
            return f();
        }

        public final c o(Comparator comparator, Object obj, int[] iArr) {
            int iCompare = comparator.compare(obj, this.f20793a);
            if (iCompare < 0) {
                c<E> cVar = this.f20798f;
                if (cVar == null) {
                    iArr[0] = 0;
                    return this;
                }
                this.f20798f = cVar.o(comparator, obj, iArr);
                int i10 = iArr[0];
                if (i10 != 0) {
                    this.f20795c--;
                }
                this.f20796d += (long) (0 - i10);
                return f();
            }
            if (iCompare <= 0) {
                iArr[0] = this.f20794b;
                return d();
            }
            c<E> cVar2 = this.f20799g;
            if (cVar2 == null) {
                iArr[0] = 0;
                return this;
            }
            this.f20799g = cVar2.o(comparator, obj, iArr);
            int i11 = iArr[0];
            if (i11 != 0) {
                this.f20795c--;
            }
            this.f20796d += (long) (0 - i11);
            return f();
        }

        public final String toString() {
            return new O(this.f20793a, this.f20794b).toString();
        }
    }

    public static final class d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c f20802a;

        private d() {
        }

        public /* synthetic */ d(j0 j0Var) {
            this();
        }

        public final void a(c cVar, c cVar2) {
            if (this.f20802a != cVar) {
                throw new ConcurrentModificationException();
            }
            this.f20802a = cVar2;
        }
    }

    public TreeMultiset(d<c<E>> dVar, C2393q<E> c2393q, c<E> cVar) {
        super(c2393q.f20865a);
        this.f20786e = dVar;
        this.f20787f = c2393q;
        this.f20788g = cVar;
    }

    public TreeMultiset(Comparator<? super E> comparator) {
        super(comparator);
        this.f20787f = C2393q.a(comparator);
        c<E> cVar = new c<>();
        this.f20788g = cVar;
        cVar.f20801i = cVar;
        cVar.f20800h = cVar;
        this.f20786e = new d<>(null);
    }

    @Override // com.google.common.collect.AbstractC2380d, com.google.common.collect.J
    public final boolean M(int i10, Object obj) {
        C2385i.b(0, "newCount");
        C2385i.b(i10, "oldCount");
        com.google.common.base.o.e(this.f20787f.b(obj));
        d<c<E>> dVar = this.f20786e;
        c cVar = dVar.f20802a;
        if (cVar == null) {
            return i10 == 0;
        }
        int[] iArr = new int[1];
        dVar.a(cVar, cVar.n(this.f20848c, obj, i10, iArr));
        return iArr[0] == i10;
    }

    @Override // com.google.common.collect.AbstractC2380d, com.google.common.collect.J
    public final int Z0(Object obj) {
        d<c<E>> dVar;
        c cVar;
        C2385i.b(0, "count");
        if (!this.f20787f.b(obj) || (cVar = (dVar = this.f20786e).f20802a) == null) {
            return 0;
        }
        int[] iArr = new int[1];
        dVar.a(cVar, cVar.o(this.f20848c, obj, iArr));
        return iArr[0];
    }

    @Override // com.google.common.collect.AbstractC2380d, com.google.common.collect.J
    public final int add(int i10, Object obj) {
        C2385i.b(i10, "occurrences");
        if (i10 == 0) {
            return f0(obj);
        }
        com.google.common.base.o.e(this.f20787f.b(obj));
        d<c<E>> dVar = this.f20786e;
        c cVar = dVar.f20802a;
        Comparator<? super E> comparator = this.f20848c;
        if (cVar != null) {
            int[] iArr = new int[1];
            dVar.a(cVar, cVar.a(comparator, obj, i10, iArr));
            return iArr[0];
        }
        comparator.compare(obj, obj);
        c<E> cVar2 = new c<>(obj, i10);
        c<E> cVar3 = this.f20788g;
        cVar3.f20801i = cVar2;
        cVar2.f20800h = cVar3;
        cVar2.f20801i = cVar3;
        cVar3.f20800h = cVar2;
        dVar.a(cVar, cVar2);
        return 0;
    }

    @Override // com.google.common.collect.g0
    public final g0<E> b0(E e10, BoundType boundType) {
        return new TreeMultiset(this.f20786e, this.f20787f.d(C2393q.g(this.f20848c, e10, boundType)), this.f20788g);
    }

    @Override // com.google.common.collect.AbstractC2380d
    public final int c() {
        return Ints.a(i(Aggregate.DISTINCT));
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        C2393q<E> c2393q = this.f20787f;
        if (c2393q.f20866b || c2393q.f20869e) {
            a aVar = new a();
            while (aVar.hasNext()) {
                aVar.next();
                aVar.remove();
            }
            return;
        }
        c<E> cVar = this.f20788g;
        c<E> cVar2 = cVar.f20801i;
        Objects.requireNonNull(cVar2);
        while (cVar2 != cVar) {
            c<E> cVar3 = cVar2.f20801i;
            Objects.requireNonNull(cVar3);
            cVar2.f20794b = 0;
            cVar2.f20798f = null;
            cVar2.f20799g = null;
            cVar2.f20800h = null;
            cVar2.f20801i = null;
            cVar2 = cVar3;
        }
        cVar.f20801i = cVar;
        cVar.f20800h = cVar;
        this.f20786e.f20802a = null;
    }

    @Override // com.google.common.collect.AbstractC2380d
    public final Iterator<E> d() {
        return new K(new a());
    }

    @Override // com.google.common.collect.AbstractC2380d
    public final Iterator<J.a<E>> e() {
        return new a();
    }

    @Override // com.google.common.collect.AbstractC2383g
    public final k0 f() {
        return new k0(this);
    }

    @Override // com.google.common.collect.J
    public final int f0(Object obj) {
        try {
            c cVar = this.f20786e.f20802a;
            if (this.f20787f.b(obj) && cVar != null) {
                return cVar.c(this.f20848c, obj);
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return 0;
    }

    public final long g(Aggregate aggregate, c<E> cVar) {
        if (cVar == null) {
            return 0L;
        }
        C2393q<E> c2393q = this.f20787f;
        int iCompare = this.f20848c.compare(c2393q.f20870f, cVar.f20793a);
        if (iCompare > 0) {
            return g(aggregate, cVar.f20799g);
        }
        if (iCompare != 0) {
            return g(aggregate, cVar.f20798f) + aggregate.treeAggregate(cVar.f20799g) + ((long) aggregate.nodeAggregate(cVar));
        }
        int i10 = b.f20792a[c2393q.f20871g.ordinal()];
        if (i10 == 1) {
            return ((long) aggregate.nodeAggregate(cVar)) + aggregate.treeAggregate(cVar.f20799g);
        }
        if (i10 == 2) {
            return aggregate.treeAggregate(cVar.f20799g);
        }
        throw new AssertionError();
    }

    @Override // com.google.common.collect.AbstractC2380d, com.google.common.collect.J
    public final int g0(int i10, Object obj) {
        C2385i.b(i10, "occurrences");
        if (i10 == 0) {
            return f0(obj);
        }
        d<c<E>> dVar = this.f20786e;
        c cVar = dVar.f20802a;
        int[] iArr = new int[1];
        try {
            if (this.f20787f.b(obj) && cVar != null) {
                dVar.a(cVar, cVar.i(this.f20848c, obj, i10, iArr));
                return iArr[0];
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return 0;
    }

    public final long h(Aggregate aggregate, c<E> cVar) {
        if (cVar == null) {
            return 0L;
        }
        C2393q<E> c2393q = this.f20787f;
        int iCompare = this.f20848c.compare(c2393q.f20867c, cVar.f20793a);
        if (iCompare < 0) {
            return h(aggregate, cVar.f20798f);
        }
        if (iCompare != 0) {
            return h(aggregate, cVar.f20799g) + aggregate.treeAggregate(cVar.f20798f) + ((long) aggregate.nodeAggregate(cVar));
        }
        int i10 = b.f20792a[c2393q.f20868d.ordinal()];
        if (i10 == 1) {
            return ((long) aggregate.nodeAggregate(cVar)) + aggregate.treeAggregate(cVar.f20798f);
        }
        if (i10 == 2) {
            return aggregate.treeAggregate(cVar.f20798f);
        }
        throw new AssertionError();
    }

    public final long i(Aggregate aggregate) {
        c<E> cVar = this.f20786e.f20802a;
        long jTreeAggregate = aggregate.treeAggregate(cVar);
        C2393q<E> c2393q = this.f20787f;
        if (c2393q.f20866b) {
            jTreeAggregate -= h(aggregate, cVar);
        }
        return c2393q.f20869e ? jTreeAggregate - g(aggregate, cVar) : jTreeAggregate;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        return new P(this, entrySet().iterator());
    }

    @Override // com.google.common.collect.g0
    public final g0<E> o0(E e10, BoundType boundType) {
        return new TreeMultiset(this.f20786e, this.f20787f.d(C2393q.c(this.f20848c, e10, boundType)), this.f20788g);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return Ints.a(i(Aggregate.SIZE));
    }
}
