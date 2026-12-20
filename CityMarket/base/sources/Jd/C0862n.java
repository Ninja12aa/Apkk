package Jd;

import Bd.AbstractC0544l;
import J5.w5;
import Nd.k0;
import Nd.m0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.SynchronizedLazyImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p046ce.InterfaceC1522v;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.IntIterator;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.ranges.IntRange;
import p174kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import p174kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import p174kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import p174kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import p174kotlin.reflect.jvm.internal.impl.types.AbstractC3037b;
import p174kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p174kotlin.reflect.jvm.internal.impl.types.o0;
import p174kotlin.reflect.jvm.internal.impl.types.p0;
import p174kotlin.reflect.jvm.internal.impl.types.y0;
import p174kotlin.sequences.Sequence;
import p394yd.AbstractC3377o;
import p394yd.C3376n;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;
import p394yd.InterfaceC3369g;
import p394yd.InterfaceC3385x;
import p394yd.i0;

/* JADX INFO: renamed from: Jd.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyJavaClassDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0862n extends AbstractC0544l implements p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.c {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f4000y = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final Id.k f4001i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final Md.g f4002j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final InterfaceC3364b f4003k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final Id.k f4004l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f4005m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final ClassKind f4006n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final Modality f4007o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public final i0 f4008p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f4009q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public final b f4010r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    public final B f4011s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    public final p394yd.S<B> f4012t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    public final Zd.h f4013u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NotNull
    public final d0 f4014v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NotNull
    public final Id.g f4015w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.i<List<p394yd.Y>> f4016x;

    /* JADX INFO: renamed from: Jd.n$a */
    /* JADX INFO: compiled from: LazyJavaClassDescriptor.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: Jd.n$b */
    /* JADX INFO: compiled from: LazyJavaClassDescriptor.kt */
    public final class b extends AbstractC3037b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final p174kotlin.reflect.jvm.internal.impl.storage.i<List<p394yd.Y>> f4017c;

        public b() {
            super(C0862n.this.f4004l.f3236a.f3202a);
            this.f4017c = C0862n.this.f4004l.f3236a.f3202a.e(new C0863o(C0862n.this));
        }

        /* JADX WARN: Code duplicated, block: B:28:0x0088  */
        /* JADX WARN: Code duplicated, block: B:4:0x0029  */
        /* JADX WARN: Code duplicated, block: B:55:0x0161  */
        /* JADX WARN: Code duplicated, block: B:57:0x01af  */
        /* JADX WARN: Code duplicated, block: B:60:0x01bd  */
        /* JADX WARN: Code duplicated, block: B:63:0x01c6  */
        /* JADX WARN: Code duplicated, block: B:64:0x01cb  */
        /* JADX WARN: Code duplicated, block: B:73:0x01e2  */
        /* JADX WARN: Code duplicated, block: B:76:0x0200  */
        /* JADX WARN: Code duplicated, block: B:79:0x0217 A[LOOP:1: B:77:0x0211->B:79:0x0217, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:83:0x0235  */
        /* JADX WARN: Code duplicated, block: B:85:0x023c  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3056n
        @NotNull
        public final Collection<p174kotlin.reflect.jvm.internal.impl.types.P> c() {
            String str;
            p174kotlin.reflect.jvm.internal.impl.name.c cVar;
            p174kotlin.reflect.jvm.internal.impl.name.c topLevelClassFqName;
            ArrayList arrayList;
            p174kotlin.reflect.jvm.internal.impl.types.Y yD;
            List listC;
            ArrayList arrayList2;
            p174kotlin.reflect.jvm.internal.impl.types.P type;
            p174kotlin.reflect.jvm.internal.impl.types.P pA;
            p0 p0VarM0;
            p0 p0VarM1;
            C0862n c0862n = C0862n.this;
            Collection<Md.j> collectionN = c0862n.f4002j.n();
            ArrayList arrayList3 = new ArrayList(collectionN.size());
            boolean z10 = false;
            ArrayList<Md.w> arrayList4 = new ArrayList(0);
            p174kotlin.reflect.jvm.internal.impl.name.c PURELY_IMPLEMENTS_ANNOTATION = p174kotlin.reflect.jvm.internal.impl.load.java.F.f31605n;
            Intrinsics.checkNotNullExpressionValue(PURELY_IMPLEMENTS_ANNOTATION, "PURELY_IMPLEMENTS_ANNOTATION");
            p409zd.c cVarA = c0862n.f4015w.a(PURELY_IMPLEMENTS_ANNOTATION);
            if (cVarA == null) {
                cVar = null;
            } else {
                Object objA0 = CollectionsKt.a0(cVarA.a().values());
                p174kotlin.reflect.jvm.internal.impl.resolve.constants.w wVar = objA0 instanceof p174kotlin.reflect.jvm.internal.impl.resolve.constants.w ? (p174kotlin.reflect.jvm.internal.impl.resolve.constants.w) objA0 : null;
                if (wVar == null || (str = (String) wVar.f32642a) == null || !p174kotlin.reflect.jvm.internal.impl.name.e.a(str)) {
                    cVar = null;
                } else {
                    cVar = new p174kotlin.reflect.jvm.internal.impl.name.c(str);
                }
            }
            if (cVar == null || cVar.f32390a.c() || !cVar.c(p378xd.p.f37455k)) {
                cVar = null;
            }
            Id.k context = c0862n.f4004l;
            if (cVar == null) {
                p174kotlin.reflect.jvm.internal.impl.load.java.p pVar = p174kotlin.reflect.jvm.internal.impl.load.java.p.f31682a;
                p174kotlin.reflect.jvm.internal.impl.name.c classFqName = Wd.e.g(c0862n);
                pVar.getClass();
                Intrinsics.checkNotNullParameter(classFqName, "classFqName");
                topLevelClassFqName = p174kotlin.reflect.jvm.internal.impl.load.java.p.f31684c.get(classFqName);
                if (topLevelClassFqName == null) {
                    yD = null;
                }
                for (Md.j jVar : collectionN) {
                    type = context.f3239d.d(jVar, w5.g(TypeUsage.SUPERTYPE, z10, z10, null, 7));
                    k0 k0Var = context.f3236a.f3219r;
                    k0Var.getClass();
                    Intrinsics.checkNotNullParameter(type, "type");
                    Intrinsics.checkNotNullParameter(context, "context");
                    pA = k0Var.a(new m0(null, false, context, AnnotationQualifierApplicabilityType.TYPE_USE, true), type, EmptyList.f31207a, null, false);
                    if (pA == null) {
                        pA = type;
                    }
                    if (pA.M0().q() instanceof yd.B.b) {
                        arrayList4.add(jVar);
                    }
                    p0VarM0 = pA.M0();
                    if (yD != null) {
                        p0VarM1 = yD.M0();
                    } else {
                        p0VarM1 = null;
                    }
                    if (!Intrinsics.a(p0VarM0, p0VarM1) && !p378xd.j.y(pA)) {
                        arrayList3.add(pA);
                    }
                    z10 = false;
                }
                InterfaceC3364b interfaceC3364b = c0862n.f4003k;
                p220ne.a.a(arrayList3, interfaceC3364b != null ? p174kotlin.reflect.jvm.internal.impl.builtins.jvm.y.a(interfaceC3364b, c0862n).c().j(Variance.INVARIANT, interfaceC3364b.u()) : null);
                p220ne.a.a(arrayList3, yD);
                if (!arrayList4.isEmpty()) {
                    InterfaceC1522v interfaceC1522v = context.f3236a.f3207f;
                    arrayList2 = new ArrayList(p174kotlin.collections.q.m(arrayList4, 10));
                    for (Md.w wVar2 : arrayList4) {
                        Intrinsics.d(wVar2, "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.structure.JavaClassifierType");
                        arrayList2.add(((Md.j) wVar2).k());
                    }
                    interfaceC1522v.a(c0862n, arrayList2);
                }
                if (arrayList3.isEmpty()) {
                    listC = C2979o.c(context.f3236a.f3216o.p().e());
                } else {
                    listC = CollectionsKt.i0(arrayList3);
                }
                return listC;
            }
            topLevelClassFqName = cVar;
            InterfaceC3385x interfaceC3385x = context.f3236a.f3216o;
            NoLookupLocation location = NoLookupLocation.FROM_JAVA_LOADER;
            int i10 = Wd.e.f9182a;
            Intrinsics.checkNotNullParameter(interfaceC3385x, "<this>");
            Intrinsics.checkNotNullParameter(topLevelClassFqName, "topLevelClassFqName");
            Intrinsics.checkNotNullParameter(location, "location");
            p174kotlin.reflect.jvm.internal.impl.name.d dVar = topLevelClassFqName.f32390a;
            dVar.c();
            InterfaceC3366d interfaceC3366dF = ((Zd.a) interfaceC3385x.N(topLevelClassFqName.b()).s()).f(dVar.f(), location);
            InterfaceC3364b interfaceC3364b2 = interfaceC3366dF instanceof InterfaceC3364b ? (InterfaceC3364b) interfaceC3366dF : null;
            if (interfaceC3364b2 == null) {
                yD = null;
            } else {
                int size = interfaceC3364b2.k().getParameters().size();
                List<p394yd.Y> parameters = c0862n.f4010r.getParameters();
                Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
                int size2 = parameters.size();
                if (size2 == size) {
                    List<p394yd.Y> list = parameters;
                    arrayList = new ArrayList(p174kotlin.collections.q.m(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new y0(Variance.INVARIANT, ((p394yd.Y) it.next()).u()));
                    }
                } else if (size2 == 1 && size > 1 && cVar == null) {
                    y0 y0Var = new y0(Variance.INVARIANT, ((p394yd.Y) CollectionsKt.Z(parameters)).u());
                    IntRange intRange = new IntRange(1, size);
                    ArrayList arrayList5 = new ArrayList(p174kotlin.collections.q.m(intRange, 10));
                    Iterator<Integer> it2 = intRange.iterator();
                    while (((p299sd.a) it2).f35960c) {
                        ((IntIterator) it2).b();
                        arrayList5.add(y0Var);
                    }
                    arrayList = arrayList5;
                } else {
                    yD = null;
                }
                o0.f32825b.getClass();
                yD = p174kotlin.reflect.jvm.internal.impl.types.T.d(o0.f32826c, interfaceC3364b2, arrayList);
            }
            while (r2.hasNext()) {
                type = context.f3239d.d(jVar, w5.g(TypeUsage.SUPERTYPE, z10, z10, null, 7));
                k0 k0Var2 = context.f3236a.f3219r;
                k0Var2.getClass();
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(context, "context");
                pA = k0Var2.a(new m0(null, false, context, AnnotationQualifierApplicabilityType.TYPE_USE, true), type, EmptyList.f31207a, null, false);
                if (pA == null) {
                    pA = type;
                }
                if (pA.M0().q() instanceof yd.B.b) {
                    arrayList4.add(jVar);
                }
                p0VarM0 = pA.M0();
                if (yD != null) {
                    p0VarM1 = yD.M0();
                } else {
                    p0VarM1 = null;
                }
                if (!Intrinsics.a(p0VarM0, p0VarM1)) {
                    arrayList3.add(pA);
                }
                z10 = false;
            }
            InterfaceC3364b interfaceC3364b3 = c0862n.f4003k;
            p220ne.a.a(arrayList3, interfaceC3364b3 != null ? p174kotlin.reflect.jvm.internal.impl.builtins.jvm.y.a(interfaceC3364b3, c0862n).c().j(Variance.INVARIANT, interfaceC3364b3.u()) : null);
            p220ne.a.a(arrayList3, yD);
            if (!arrayList4.isEmpty()) {
                InterfaceC1522v interfaceC1522v2 = context.f3236a.f3207f;
                arrayList2 = new ArrayList(p174kotlin.collections.q.m(arrayList4, 10));
                while (r4.hasNext()) {
                    Intrinsics.d(wVar2, "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.structure.JavaClassifierType");
                    arrayList2.add(((Md.j) wVar2).k());
                }
                interfaceC1522v2.a(c0862n, arrayList2);
            }
            if (arrayList3.isEmpty()) {
                listC = CollectionsKt.i0(arrayList3);
            } else {
                listC = C2979o.c(context.f3236a.f3216o.p().e());
            }
            return listC;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3056n
        @NotNull
        public final p394yd.W f() {
            return C0862n.this.f4004l.f3236a.f3214m;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
        @NotNull
        public final List<p394yd.Y> getParameters() {
            return this.f4017c.invoke();
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3037b
        @NotNull
        /* JADX INFO: renamed from: k */
        public final InterfaceC3364b q() {
            return C0862n.this;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3037b, p174kotlin.reflect.jvm.internal.impl.types.p0
        public final InterfaceC3366d q() {
            return C0862n.this;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
        public final boolean r() {
            return true;
        }

        @NotNull
        public final String toString() {
            String strC = C0862n.this.getName().c();
            Intrinsics.checkNotNullExpressionValue(strC, "asString(...)");
            return strC;
        }
    }

    /* JADX INFO: renamed from: Jd.n$c */
    /* JADX INFO: compiled from: Comparisons.kt */
    public static final class c<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return p029bd.a.a(Wd.e.g((InterfaceC3364b) t10).f32390a.f32394a, Wd.e.g((InterfaceC3364b) t11).f32390a.f32394a);
        }
    }

    static {
        new a(null);
        String[] elements = {"equals", "hashCode", "getClass", "wait", "notify", "notifyAll", "toString"};
        Intrinsics.checkNotNullParameter(elements, "elements");
        C2978n.I(elements);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0862n(@NotNull Id.k outerContext, @NotNull InterfaceC3369g containingDeclaration, @NotNull Md.g jClass, @Nullable InterfaceC3364b interfaceC3364b) {
        Modality modalityA;
        super(outerContext.f3236a.f3202a, containingDeclaration, jClass.getName(), outerContext.f3236a.f3211j.a(jClass), false);
        Intrinsics.checkNotNullParameter(outerContext, "outerContext");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        this.f4001i = outerContext;
        this.f4002j = jClass;
        this.f4003k = interfaceC3364b;
        Id.k kVarA = Id.c.a(outerContext, this, jClass, 4);
        this.f4004l = kVarA;
        Id.d dVar = kVarA.f3236a;
        ((Hd.k.a) dVar.f3208g).getClass();
        this.f4005m = kotlin.m.b(new C0859k(this));
        this.f4006n = jClass.p() ? ClassKind.ANNOTATION_CLASS : jClass.B() ? ClassKind.INTERFACE : jClass.v() ? ClassKind.ENUM_CLASS : ClassKind.CLASS;
        if (jClass.p() || jClass.v()) {
            modalityA = Modality.FINAL;
        } else {
            Modality.a aVar = Modality.Companion;
            boolean zY = jClass.y();
            boolean z10 = jClass.y() || jClass.isAbstract() || jClass.B();
            boolean z11 = !jClass.isFinal();
            aVar.getClass();
            modalityA = Modality.a.a(zY, z10, z11);
        }
        this.f4007o = modalityA;
        this.f4008p = jClass.getVisibility();
        this.f4009q = (jClass.q() == null || jClass.I()) ? false : true;
        this.f4010r = new b();
        B b10 = new B(kVarA, this, jClass, interfaceC3364b != null, null, 16, null);
        this.f4011s = b10;
        yd.S.a aVar2 = p394yd.S.f38012e;
        p174kotlin.reflect.jvm.internal.impl.types.checker.g kotlinTypeRefinerForOwnerModule = dVar.f3222u.c();
        C0860l scopeFactory = new C0860l(this);
        aVar2.getClass();
        Intrinsics.checkNotNullParameter(this, "classDescriptor");
        p174kotlin.reflect.jvm.internal.impl.storage.n storageManager = dVar.f3202a;
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(kotlinTypeRefinerForOwnerModule, "kotlinTypeRefinerForOwnerModule");
        Intrinsics.checkNotNullParameter(scopeFactory, "scopeFactory");
        this.f4012t = new p394yd.S<>(this, storageManager, scopeFactory, kotlinTypeRefinerForOwnerModule, null);
        this.f4013u = new Zd.h(b10);
        this.f4014v = new d0(kVarA, jClass, this);
        this.f4015w = Id.h.a(kVarA, jClass);
        this.f4016x = dVar.f3202a.e(new C0861m(this));
    }

    public /* synthetic */ C0862n(Id.k kVar, InterfaceC3369g interfaceC3369g, Md.g gVar, InterfaceC3364b interfaceC3364b, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(kVar, interfaceC3369g, gVar, (i10 & 8) != 0 ? null : interfaceC3364b);
    }

    @Override // p394yd.InterfaceC3364b
    public final boolean D() {
        return false;
    }

    @Override // Bd.AbstractC0534b, p394yd.InterfaceC3364b
    public final Zd.l E0() {
        return (B) super.E0();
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
    @NotNull
    public final Collection<InterfaceC3364b> J() {
        if (this.f4007o != Modality.SEALED) {
            return EmptyList.f31207a;
        }
        Kd.a aVarG = w5.g(TypeUsage.COMMON, false, false, null, 7);
        Sequence<Md.j> sequenceH = this.f4002j.H();
        ArrayList arrayList = new ArrayList();
        Iterator<Md.j> it = sequenceH.iterator();
        while (it.hasNext()) {
            InterfaceC3366d interfaceC3366dQ = this.f4004l.f3239d.d(it.next(), aVarG).M0().q();
            InterfaceC3364b interfaceC3364b = interfaceC3366dQ instanceof InterfaceC3364b ? (InterfaceC3364b) interfaceC3366dQ : null;
            if (interfaceC3364b != null) {
                arrayList.add(interfaceC3364b);
            }
        }
        return CollectionsKt.e0(arrayList, new c());
    }

    @Override // Bd.E
    public final Zd.l K(p174kotlin.reflect.jvm.internal.impl.types.checker.g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return (B) this.f4012t.a(kotlinTypeRefiner);
    }

    @NotNull
    public final B K0() {
        return (B) super.E0();
    }

    @Override // p394yd.InterfaceC3383v
    public final boolean L() {
        return false;
    }

    @Override // p394yd.InterfaceC3367e
    public final boolean M() {
        return this.f4009q;
    }

    @Override // p394yd.InterfaceC3364b
    @Nullable
    public final p174kotlin.reflect.jvm.internal.impl.descriptors.b R() {
        return null;
    }

    @Override // p394yd.InterfaceC3364b
    @NotNull
    public final Zd.l S() {
        return this.f4014v;
    }

    @Override // p394yd.InterfaceC3364b
    @Nullable
    public final InterfaceC3364b V() {
        return null;
    }

    @Override // p394yd.InterfaceC3364b
    @NotNull
    public final ClassKind f() {
        return this.f4006n;
    }

    @Override // p409zd.a
    @NotNull
    public final p409zd.g getAnnotations() {
        return this.f4015w;
    }

    @Override // p394yd.InterfaceC3364b, p394yd.InterfaceC3383v, p394yd.InterfaceC3373k
    @NotNull
    public final AbstractC3377o getVisibility() {
        C3376n.d dVar = C3376n.f38042a;
        i0 i0Var = this.f4008p;
        if (!Intrinsics.a(i0Var, dVar) || this.f4002j.q() != null) {
            return p174kotlin.reflect.jvm.internal.impl.load.java.O.a(i0Var);
        }
        kotlin.reflect.jvm.internal.impl.load.java.v.a aVar = p174kotlin.reflect.jvm.internal.impl.load.java.v.f31697a;
        Intrinsics.c(aVar);
        return aVar;
    }

    @Override // p394yd.InterfaceC3364b
    public final boolean isInline() {
        return false;
    }

    @Override // p394yd.InterfaceC3366d
    @NotNull
    public final p0 k() {
        return this.f4010r;
    }

    @Override // p394yd.InterfaceC3364b, p394yd.InterfaceC3383v
    @NotNull
    public final Modality l() {
        return this.f4007o;
    }

    @Override // p394yd.InterfaceC3364b
    public final Collection m() {
        return this.f4011s.f3891q.invoke();
    }

    @Override // p394yd.InterfaceC3364b
    public final boolean n() {
        return false;
    }

    @NotNull
    public final String toString() {
        return "Lazy Java class " + Wd.e.h(this);
    }

    @Override // p394yd.InterfaceC3364b, p394yd.InterfaceC3367e
    @NotNull
    public final List<p394yd.Y> v() {
        return this.f4016x.invoke();
    }

    @Override // Bd.AbstractC0534b, p394yd.InterfaceC3364b
    @NotNull
    public final Zd.l y0() {
        return this.f4013u;
    }

    @Override // p394yd.InterfaceC3364b
    public final boolean z() {
        return false;
    }

    @Override // p394yd.InterfaceC3364b
    @Nullable
    public final p394yd.d0<p174kotlin.reflect.jvm.internal.impl.types.Y> z0() {
        return null;
    }
}
