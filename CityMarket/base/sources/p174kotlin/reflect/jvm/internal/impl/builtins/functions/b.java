package p174kotlin.reflect.jvm.internal.impl.builtins.functions;

import Bd.AbstractC0534b;
import Bd.X;
import Zd.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Unit;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.IntIterator;
import p174kotlin.collections.p;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.ranges.IntRange;
import p174kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import p174kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import p174kotlin.reflect.jvm.internal.impl.name.c;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.storage.n;
import p174kotlin.reflect.jvm.internal.impl.types.AbstractC3037b;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.T;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p174kotlin.reflect.jvm.internal.impl.types.o0;
import p174kotlin.reflect.jvm.internal.impl.types.p0;
import p174kotlin.reflect.jvm.internal.impl.types.y0;
import p183l7.i;
import p394yd.AbstractC3377o;
import p394yd.C;
import p394yd.C3376n;
import p394yd.C3379q;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;
import p394yd.InterfaceC3369g;
import p394yd.InterfaceC3385x;
import p394yd.W;
import p394yd.Y;
import p394yd.d0;
import p409zd.g;

/* JADX INFO: compiled from: FunctionClassDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends AbstractC0534b {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public static final p174kotlin.reflect.jvm.internal.impl.name.b f31475m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public static final p174kotlin.reflect.jvm.internal.impl.name.b f31476n;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final n f31477f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final C f31478g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final e f31479h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f31480i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final C0391b f31481j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final c f31482k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final List<Y> f31483l;

    /* JADX INFO: compiled from: FunctionClassDescriptor.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.builtins.functions.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FunctionClassDescriptor.kt */
    public final class C0391b extends AbstractC3037b {
        public C0391b() {
            super(b.this.f31477f);
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3056n
        @NotNull
        public final Collection<P> c() {
            List listG;
            Iterable iterableC;
            b bVar = b.this;
            e eVar = bVar.f31479h;
            e.a aVar = e.a.f31488c;
            if (Intrinsics.a(eVar, aVar)) {
                listG = C2979o.c(b.f31475m);
            } else {
                boolean zA = Intrinsics.a(eVar, e.b.f31489c);
                int i10 = bVar.f31480i;
                if (zA) {
                    listG = p.g(b.f31476n, new p174kotlin.reflect.jvm.internal.impl.name.b(p378xd.p.f37456l, aVar.a(i10)));
                } else {
                    e.d dVar = e.d.f31491c;
                    if (Intrinsics.a(eVar, dVar)) {
                        listG = C2979o.c(b.f31475m);
                    } else {
                        if (!Intrinsics.a(eVar, e.c.f31490c)) {
                            int i11 = p236oe.a.f34107a;
                            Intrinsics.checkNotNullParameter("should not be called", "message");
                            throw new IllegalStateException("should not be called");
                        }
                        listG = p.g(b.f31476n, new p174kotlin.reflect.jvm.internal.impl.name.b(p378xd.p.f37450f, dVar.a(i10)));
                    }
                }
            }
            InterfaceC3385x interfaceC3385xE = bVar.f31478g.e();
            List<p174kotlin.reflect.jvm.internal.impl.name.b> list = listG;
            ArrayList arrayList = new ArrayList(q.m(list, 10));
            for (p174kotlin.reflect.jvm.internal.impl.name.b bVar2 : list) {
                InterfaceC3364b interfaceC3364bA = C3379q.a(interfaceC3385xE, bVar2);
                if (interfaceC3364bA == null) {
                    throw new IllegalStateException(("Built-in class " + bVar2 + " not found").toString());
                }
                int size = interfaceC3364bA.k().getParameters().size();
                List<Y> list2 = bVar.f31483l;
                Intrinsics.checkNotNullParameter(list2, "<this>");
                if (size < 0) {
                    throw new IllegalArgumentException(i.h("Requested element count ", size, " is less than zero.").toString());
                }
                if (size == 0) {
                    iterableC = EmptyList.f31207a;
                } else {
                    int size2 = list2.size();
                    if (size >= size2) {
                        iterableC = CollectionsKt.i0(list2);
                    } else if (size == 1) {
                        iterableC = C2979o.c(CollectionsKt.P(list2));
                    } else {
                        ArrayList arrayList2 = new ArrayList(size);
                        if (list2 instanceof RandomAccess) {
                            for (int i12 = size2 - size; i12 < size2; i12++) {
                                arrayList2.add(list2.get(i12));
                            }
                        } else {
                            ListIterator<Y> listIterator = list2.listIterator(size2 - size);
                            while (listIterator.hasNext()) {
                                arrayList2.add(listIterator.next());
                            }
                        }
                        iterableC = arrayList2;
                    }
                }
                Iterable iterable = iterableC;
                ArrayList arrayList3 = new ArrayList(q.m(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList3.add(new y0(((Y) it.next()).u()));
                }
                o0.f32825b.getClass();
                arrayList.add(T.d(o0.f32826c, interfaceC3364bA, arrayList3));
            }
            return CollectionsKt.i0(arrayList);
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3056n
        @NotNull
        public final W f() {
            return W.a.f38020a;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
        @NotNull
        public final List<Y> getParameters() {
            return b.this.f31483l;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3037b
        /* JADX INFO: renamed from: k */
        public final InterfaceC3364b q() {
            return b.this;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3037b, p174kotlin.reflect.jvm.internal.impl.types.p0
        public final InterfaceC3366d q() {
            return b.this;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
        public final boolean r() {
            return true;
        }

        @NotNull
        public final String toString() {
            return b.this.toString();
        }
    }

    static {
        new a(null);
        c cVar = p378xd.p.f37456l;
        f fVarJ = f.j("Function");
        Intrinsics.checkNotNullExpressionValue(fVarJ, "identifier(...)");
        f31475m = new p174kotlin.reflect.jvm.internal.impl.name.b(cVar, fVarJ);
        c cVar2 = p378xd.p.f37453i;
        f fVarJ2 = f.j("KFunction");
        Intrinsics.checkNotNullExpressionValue(fVarJ2, "identifier(...)");
        f31476n = new p174kotlin.reflect.jvm.internal.impl.name.b(cVar2, fVarJ2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull n storageManager, @NotNull C containingDeclaration, @NotNull e functionTypeKind, int i10) {
        super(storageManager, functionTypeKind.a(i10));
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(functionTypeKind, "functionTypeKind");
        this.f31477f = storageManager;
        this.f31478g = containingDeclaration;
        this.f31479h = functionTypeKind;
        this.f31480i = i10;
        this.f31481j = new C0391b();
        this.f31482k = new c(storageManager, this);
        ArrayList arrayList = new ArrayList();
        IntRange intRange = new IntRange(1, i10);
        ArrayList arrayList2 = new ArrayList(q.m(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        while (((p299sd.a) it).f35960c) {
            int iB = ((IntIterator) it).b();
            Variance variance = Variance.IN_VARIANCE;
            String strK = Dc.a.k(iB, "P");
            g.f38359k3.getClass();
            arrayList.add(X.N0(this, g.a.f38361b, variance, f.j(strK), arrayList.size(), this.f31477f));
            arrayList2.add(Unit.f31176a);
        }
        Variance variance2 = Variance.OUT_VARIANCE;
        g.f38359k3.getClass();
        arrayList.add(X.N0(this, g.a.f38361b, variance2, f.j("R"), arrayList.size(), this.f31477f));
        this.f31483l = CollectionsKt.i0(arrayList);
        FunctionClassKind.a aVar = FunctionClassKind.Companion;
        e functionTypeKind2 = this.f31479h;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(functionTypeKind2, "functionTypeKind");
        if (Intrinsics.a(functionTypeKind2, e.a.f31488c) || Intrinsics.a(functionTypeKind2, e.d.f31491c) || Intrinsics.a(functionTypeKind2, e.b.f31489c)) {
            return;
        }
        Intrinsics.a(functionTypeKind2, e.c.f31490c);
    }

    @Override // p394yd.InterfaceC3364b
    public final boolean D() {
        return false;
    }

    @Override // p394yd.InterfaceC3383v
    public final boolean F0() {
        return false;
    }

    @Override // p394yd.InterfaceC3364b
    public final boolean I0() {
        return false;
    }

    @Override // p394yd.InterfaceC3364b
    public final Collection J() {
        return EmptyList.f31207a;
    }

    @Override // Bd.E
    public final l K(p174kotlin.reflect.jvm.internal.impl.types.checker.g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this.f31482k;
    }

    @Override // p394yd.InterfaceC3383v
    public final boolean L() {
        return false;
    }

    @Override // p394yd.InterfaceC3367e
    public final boolean M() {
        return false;
    }

    @Override // p394yd.InterfaceC3364b
    public final /* bridge */ /* synthetic */ p174kotlin.reflect.jvm.internal.impl.descriptors.b R() {
        return null;
    }

    @Override // p394yd.InterfaceC3364b
    public final l S() {
        return l.b.f10414b;
    }

    @Override // p394yd.InterfaceC3364b
    public final /* bridge */ /* synthetic */ InterfaceC3364b V() {
        return null;
    }

    @Override // p394yd.InterfaceC3369g
    public final InterfaceC3369g e() {
        return this.f31478g;
    }

    @Override // p394yd.InterfaceC3364b
    @NotNull
    public final ClassKind f() {
        return ClassKind.INTERFACE;
    }

    @Override // p409zd.a
    @NotNull
    public final g getAnnotations() {
        g.f38359k3.getClass();
        return g.a.f38361b;
    }

    @Override // p394yd.InterfaceC3364b, p394yd.InterfaceC3383v, p394yd.InterfaceC3373k
    @NotNull
    public final AbstractC3377o getVisibility() {
        C3376n.h PUBLIC = C3376n.f38046e;
        Intrinsics.checkNotNullExpressionValue(PUBLIC, "PUBLIC");
        return PUBLIC;
    }

    @Override // p394yd.InterfaceC3383v
    public final boolean isExternal() {
        return false;
    }

    @Override // p394yd.InterfaceC3364b
    public final boolean isInline() {
        return false;
    }

    @Override // p394yd.InterfaceC3372j
    @NotNull
    public final p394yd.T j() {
        yd.T.a NO_SOURCE = p394yd.T.f38018a;
        Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
        return NO_SOURCE;
    }

    @Override // p394yd.InterfaceC3366d
    @NotNull
    public final p0 k() {
        return this.f31481j;
    }

    @Override // p394yd.InterfaceC3364b, p394yd.InterfaceC3383v
    @NotNull
    public final Modality l() {
        return Modality.ABSTRACT;
    }

    @Override // p394yd.InterfaceC3364b
    public final Collection m() {
        return EmptyList.f31207a;
    }

    @Override // p394yd.InterfaceC3364b
    public final boolean n() {
        return false;
    }

    @NotNull
    public final String toString() {
        String strC = getName().c();
        Intrinsics.checkNotNullExpressionValue(strC, "asString(...)");
        return strC;
    }

    @Override // p394yd.InterfaceC3364b, p394yd.InterfaceC3367e
    @NotNull
    public final List<Y> v() {
        return this.f31483l;
    }

    @Override // p394yd.InterfaceC3364b
    public final boolean z() {
        return false;
    }

    @Override // p394yd.InterfaceC3364b
    @Nullable
    public final d0<p174kotlin.reflect.jvm.internal.impl.types.Y> z0() {
        return null;
    }
}
