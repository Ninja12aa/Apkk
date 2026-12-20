package Jd;

import J5.w5;
import java.util.AbstractCollection;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p046ce.InterfaceC1522v;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import p174kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import p174kotlin.reflect.jvm.internal.impl.load.java.C3009e;
import p174kotlin.reflect.jvm.internal.impl.load.java.C3012h;
import p174kotlin.reflect.jvm.internal.impl.load.java.C3013i;
import p174kotlin.reflect.jvm.internal.impl.load.java.C3015k;
import p174kotlin.reflect.jvm.internal.impl.load.java.SpecialGenericSignatures;
import p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import p174kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import p174kotlin.reflect.jvm.internal.impl.types.D0;
import p174kotlin.reflect.jvm.internal.impl.types.F0;
import p174kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import p394yd.C3376n;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;
import p394yd.InterfaceC3369g;

/* JADX INFO: compiled from: LazyJavaClassMemberScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class B extends W {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f3887v = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final InterfaceC3364b f3888n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final Md.g f3889o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f3890p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.i<List<p174kotlin.reflect.jvm.internal.impl.descriptors.b>> f3891q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.i<Set<p174kotlin.reflect.jvm.internal.impl.name.f>> f3892r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.i<Set<p174kotlin.reflect.jvm.internal.impl.name.f>> f3893s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.i<Map<p174kotlin.reflect.jvm.internal.impl.name.f, Md.n>> f3894t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.h<p174kotlin.reflect.jvm.internal.impl.name.f, InterfaceC3364b> f3895u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(@NotNull Id.k c10, @NotNull InterfaceC3364b ownerDescriptor, @NotNull Md.g jClass, boolean z10, @Nullable B b10) {
        super(c10, b10);
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(ownerDescriptor, "ownerDescriptor");
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        this.f3888n = ownerDescriptor;
        this.f3889o = jClass;
        this.f3890p = z10;
        this.f3891q = c10.f3236a.f3202a.e(new C0864p(this, c10));
        Id.d dVar = c10.f3236a;
        this.f3892r = dVar.f3202a.e(new C0865q(this));
        r rVar = new r(c10, this);
        p174kotlin.reflect.jvm.internal.impl.storage.n nVar = dVar.f3202a;
        this.f3893s = nVar.e(rVar);
        this.f3894t = nVar.e(new C0866s(this));
        this.f3895u = nVar.i(new C0867t(this, c10));
    }

    public /* synthetic */ B(Id.k kVar, InterfaceC3364b interfaceC3364b, Md.g gVar, boolean z10, B b10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(kVar, interfaceC3364b, gVar, z10, (i10 & 16) != 0 ? null : b10);
    }

    public static p174kotlin.reflect.jvm.internal.impl.descriptors.g A(p174kotlin.reflect.jvm.internal.impl.descriptors.g gVar, p174kotlin.reflect.jvm.internal.impl.descriptors.e eVar, AbstractCollection abstractCollection) {
        if (abstractCollection.isEmpty()) {
            return gVar;
        }
        Iterator it = abstractCollection.iterator();
        while (it.hasNext()) {
            p174kotlin.reflect.jvm.internal.impl.descriptors.g gVar2 = (p174kotlin.reflect.jvm.internal.impl.descriptors.g) it.next();
            if (!gVar.equals(gVar2) && gVar2.e0() == null && D(gVar2, eVar)) {
                p174kotlin.reflect.jvm.internal.impl.descriptors.e eVarB = gVar.D0().o().b();
                Intrinsics.c(eVarB);
                return (p174kotlin.reflect.jvm.internal.impl.descriptors.g) eVarB;
            }
        }
        return gVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    public static p174kotlin.reflect.jvm.internal.impl.descriptors.g B(p174kotlin.reflect.jvm.internal.impl.descriptors.g gVar) {
        p174kotlin.reflect.jvm.internal.impl.name.c cVarG;
        p174kotlin.reflect.jvm.internal.impl.name.d dVarH;
        List<p394yd.f0> listH = gVar.h();
        Intrinsics.checkNotNullExpressionValue(listH, "getValueParameters(...)");
        p394yd.f0 f0Var = (p394yd.f0) CollectionsKt.Q(listH);
        if (f0Var != null) {
            InterfaceC3366d interfaceC3366dQ = f0Var.getType().M0().q();
            if (interfaceC3366dQ == null || (dVarH = Wd.e.h(interfaceC3366dQ)) == null) {
                cVarG = null;
            } else {
                if (!dVarH.d()) {
                    dVarH = null;
                }
                if (dVarH != null) {
                    cVarG = dVarH.g();
                } else {
                    cVarG = null;
                }
            }
            if (!Intrinsics.a(cVarG, p378xd.p.f37451g)) {
                f0Var = null;
            }
            if (f0Var != null) {
                kotlin.reflect.jvm.internal.impl.descriptors.e.a<? extends p174kotlin.reflect.jvm.internal.impl.descriptors.e> aVarD0 = gVar.D0();
                List<p394yd.f0> listH2 = gVar.h();
                Intrinsics.checkNotNullExpressionValue(listH2, "getValueParameters(...)");
                p174kotlin.reflect.jvm.internal.impl.descriptors.g gVar2 = (p174kotlin.reflect.jvm.internal.impl.descriptors.g) aVarD0.c(CollectionsKt.E(listH2)).i(f0Var.getType().K0().get(0).getType()).b();
                Bd.S s10 = (Bd.S) gVar2;
                if (s10 != null) {
                    s10.f820v = true;
                }
                return gVar2;
            }
        }
        return null;
    }

    public static boolean D(p174kotlin.reflect.jvm.internal.impl.descriptors.e eVar, p174kotlin.reflect.jvm.internal.impl.descriptors.e eVar2) {
        OverridingUtil.OverrideCompatibilityInfo.Result resultB = OverridingUtil.f32619f.p(true, eVar2, eVar).b();
        Intrinsics.checkNotNullExpressionValue(resultB, "getResult(...)");
        if (resultB == OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE) {
            p174kotlin.reflect.jvm.internal.impl.load.java.w.f31701a.getClass();
            if (!kotlin.reflect.jvm.internal.impl.load.java.w.a.a(eVar2, eVar)) {
                return true;
            }
        }
        return false;
    }

    public static boolean E(p174kotlin.reflect.jvm.internal.impl.descriptors.g gVar, p174kotlin.reflect.jvm.internal.impl.descriptors.g gVar2) {
        C3009e.f31668m.getClass();
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        p174kotlin.reflect.jvm.internal.impl.descriptors.g gVarG0 = gVar2;
        if (Intrinsics.a(gVar.getName().c(), "removeAt")) {
            String strB = p174kotlin.reflect.jvm.internal.impl.load.kotlin.C.b(gVar);
            SpecialGenericSignatures.f31635a.getClass();
            if (Intrinsics.a(strB, SpecialGenericSignatures.f31642h.f31651e)) {
                gVarG0 = gVar2;
                gVarG0 = gVar2.G0();
            }
        }
        gVarG0 = gVar2;
        Intrinsics.c(gVarG0);
        return D(gVarG0, gVar);
    }

    public static p174kotlin.reflect.jvm.internal.impl.descriptors.g F(p394yd.M m10, String str, Function1 function1) {
        p174kotlin.reflect.jvm.internal.impl.descriptors.g gVar;
        p174kotlin.reflect.jvm.internal.impl.name.f fVarJ = p174kotlin.reflect.jvm.internal.impl.name.f.j(str);
        Intrinsics.checkNotNullExpressionValue(fVarJ, "identifier(...)");
        Iterator it = ((Iterable) function1.invoke(fVarJ)).iterator();
        do {
            gVar = null;
            if (!it.hasNext()) {
                break;
            }
            p174kotlin.reflect.jvm.internal.impl.descriptors.g gVar2 = (p174kotlin.reflect.jvm.internal.impl.descriptors.g) it.next();
            if (gVar2.h().size() == 0) {
                p174kotlin.reflect.jvm.internal.impl.types.checker.p pVar = p174kotlin.reflect.jvm.internal.impl.types.checker.e.f32754a;
                p174kotlin.reflect.jvm.internal.impl.types.P returnType = gVar2.getReturnType();
                if (returnType == null ? false : pVar.d(returnType, m10.getType())) {
                    gVar = gVar2;
                }
            }
        } while (gVar == null);
        return gVar;
    }

    public static p174kotlin.reflect.jvm.internal.impl.descriptors.g H(p394yd.M m10, Function1 function1) {
        p174kotlin.reflect.jvm.internal.impl.descriptors.g gVar;
        p174kotlin.reflect.jvm.internal.impl.types.P returnType;
        String strC = m10.getName().c();
        Intrinsics.checkNotNullExpressionValue(strC, "asString(...)");
        p174kotlin.reflect.jvm.internal.impl.name.f fVarJ = p174kotlin.reflect.jvm.internal.impl.name.f.j(p174kotlin.reflect.jvm.internal.impl.load.java.E.b(strC));
        Intrinsics.checkNotNullExpressionValue(fVarJ, "identifier(...)");
        Iterator it = ((Iterable) function1.invoke(fVarJ)).iterator();
        do {
            gVar = null;
            if (!it.hasNext()) {
                break;
            }
            p174kotlin.reflect.jvm.internal.impl.descriptors.g gVar2 = (p174kotlin.reflect.jvm.internal.impl.descriptors.g) it.next();
            if (gVar2.h().size() == 1 && (returnType = gVar2.getReturnType()) != null) {
                p174kotlin.reflect.jvm.internal.impl.name.f fVar = p378xd.j.f37423e;
                if (p378xd.j.E(returnType, xd.p.a.f37496e)) {
                    p174kotlin.reflect.jvm.internal.impl.types.checker.p pVar = p174kotlin.reflect.jvm.internal.impl.types.checker.e.f32754a;
                    List<p394yd.f0> listH = gVar2.h();
                    Intrinsics.checkNotNullExpressionValue(listH, "getValueParameters(...)");
                    if (pVar.b(((p394yd.f0) CollectionsKt.Z(listH)).getType(), m10.getType())) {
                        gVar = gVar2;
                    }
                }
            }
        } while (gVar == null);
        return gVar;
    }

    public static boolean K(p174kotlin.reflect.jvm.internal.impl.descriptors.g gVar, p174kotlin.reflect.jvm.internal.impl.descriptors.e eVar) {
        String strA = p174kotlin.reflect.jvm.internal.impl.load.kotlin.C.a(gVar, 2);
        p174kotlin.reflect.jvm.internal.impl.descriptors.e eVarG0 = eVar.G0();
        Intrinsics.checkNotNullExpressionValue(eVarG0, "getOriginal(...)");
        return Intrinsics.a(strA, p174kotlin.reflect.jvm.internal.impl.load.kotlin.C.a(eVarG0, 2)) && !D(gVar, eVar);
    }

    public final boolean C(p394yd.M m10, Function1<? super p174kotlin.reflect.jvm.internal.impl.name.f, ? extends Collection<? extends p174kotlin.reflect.jvm.internal.impl.descriptors.g>> function1) {
        if (C0852d.a(m10)) {
            return false;
        }
        p174kotlin.reflect.jvm.internal.impl.descriptors.g gVarG = G(m10, function1);
        p174kotlin.reflect.jvm.internal.impl.descriptors.g gVarH = H(m10, function1);
        if (gVarG == null) {
            return false;
        }
        if (m10.j0()) {
            return gVarH != null && gVarH.l() == gVarG.l();
        }
        return true;
    }

    public final p174kotlin.reflect.jvm.internal.impl.descriptors.g G(p394yd.M m10, Function1<? super p174kotlin.reflect.jvm.internal.impl.name.f, ? extends Collection<? extends p174kotlin.reflect.jvm.internal.impl.descriptors.g>> function1) {
        Bd.O oC = m10.c();
        String strA = null;
        p394yd.N n10 = oC != null ? (p394yd.N) p174kotlin.reflect.jvm.internal.impl.load.java.N.b(oC) : null;
        if (n10 != null) {
            C3015k.f31678a.getClass();
            strA = C3015k.a(n10);
        }
        if (strA != null && !p174kotlin.reflect.jvm.internal.impl.load.java.N.d(this.f3888n, n10)) {
            return F(m10, strA, function1);
        }
        String strC = m10.getName().c();
        Intrinsics.checkNotNullExpressionValue(strC, "asString(...)");
        return F(m10, p174kotlin.reflect.jvm.internal.impl.load.java.E.a(strC), function1);
    }

    public final LinkedHashSet I(p174kotlin.reflect.jvm.internal.impl.name.f fVar) {
        Collection<p174kotlin.reflect.jvm.internal.impl.types.P> collectionZ = z();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = collectionZ.iterator();
        while (it.hasNext()) {
            p174kotlin.collections.u.q(((p174kotlin.reflect.jvm.internal.impl.types.P) it.next()).s().g(fVar, NoLookupLocation.WHEN_GET_SUPER_MEMBERS), linkedHashSet);
        }
        return linkedHashSet;
    }

    public final Set<p394yd.M> J(p174kotlin.reflect.jvm.internal.impl.name.f fVar) {
        Collection<p174kotlin.reflect.jvm.internal.impl.types.P> collectionZ = z();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionZ.iterator();
        while (it.hasNext()) {
            Collection collectionB = ((p174kotlin.reflect.jvm.internal.impl.types.P) it.next()).s().b(fVar, NoLookupLocation.WHEN_GET_SUPER_MEMBERS);
            ArrayList arrayList2 = new ArrayList(p174kotlin.collections.q.m(collectionB, 10));
            Iterator it2 = collectionB.iterator();
            while (it2.hasNext()) {
                arrayList2.add((p394yd.M) it2.next());
            }
            p174kotlin.collections.u.q(arrayList2, arrayList);
        }
        return CollectionsKt.l0(arrayList);
    }

    public final boolean L(p174kotlin.reflect.jvm.internal.impl.descriptors.g gVar) {
        Iterable iterableH;
        p174kotlin.reflect.jvm.internal.impl.name.f methodName = gVar.getName();
        Intrinsics.checkNotNullExpressionValue(methodName, "getName(...)");
        Intrinsics.checkNotNullParameter(methodName, "name");
        String name = methodName.c();
        Intrinsics.checkNotNullExpressionValue(name, "asString(...)");
        p174kotlin.reflect.jvm.internal.impl.load.java.E e10 = p174kotlin.reflect.jvm.internal.impl.load.java.E.f31589a;
        Intrinsics.checkNotNullParameter(name, "name");
        if (p174kotlin.text.n.q(name, "get", false) || p174kotlin.text.n.q(name, "is", false)) {
            Intrinsics.checkNotNullParameter(methodName, "methodName");
            p174kotlin.reflect.jvm.internal.impl.name.f fVarC = K6.C.c(methodName, "get", null, 12);
            if (fVarC == null) {
                fVarC = K6.C.c(methodName, "is", null, 8);
            }
            iterableH = p174kotlin.collections.p.h(fVarC);
        } else {
            Intrinsics.checkNotNullParameter(name, "name");
            if (p174kotlin.text.n.q(name, "set", false)) {
                Intrinsics.checkNotNullParameter(methodName, "methodName");
                Intrinsics.checkNotNullParameter(methodName, "methodName");
                p174kotlin.reflect.jvm.internal.impl.name.f fVarC2 = K6.C.c(methodName, "set", null, 4);
                Intrinsics.checkNotNullParameter(methodName, "methodName");
                p174kotlin.reflect.jvm.internal.impl.name.f[] elements = {fVarC2, K6.C.c(methodName, "set", "is", 4)};
                Intrinsics.checkNotNullParameter(elements, "elements");
                iterableH = C2978n.t(elements);
            } else {
                C3013i.f31672a.getClass();
                Intrinsics.checkNotNullParameter(methodName, "name1");
                iterableH = (List) C3013i.f31674c.get(methodName);
                if (iterableH == null) {
                    iterableH = EmptyList.f31207a;
                }
            }
        }
        Iterable iterable = iterableH;
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                Set<p394yd.M> setJ = J((p174kotlin.reflect.jvm.internal.impl.name.f) it.next());
                if (setJ == null || !setJ.isEmpty()) {
                    for (p394yd.M m10 : setJ) {
                        if (C(m10, new C0869v(gVar, this))) {
                            if (!m10.j0()) {
                                String name2 = gVar.getName().c();
                                Intrinsics.checkNotNullExpressionValue(name2, "asString(...)");
                                Intrinsics.checkNotNullParameter(name2, "name");
                                if (!p174kotlin.text.n.q(name2, "set", false)) {
                                }
                            }
                            return false;
                        }
                    }
                }
            }
        }
        SpecialGenericSignatures.a aVar = SpecialGenericSignatures.f31635a;
        p174kotlin.reflect.jvm.internal.impl.name.f name3 = gVar.getName();
        Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
        aVar.getClass();
        Intrinsics.checkNotNullParameter(name3, "name");
        p174kotlin.reflect.jvm.internal.impl.name.f fVar = (p174kotlin.reflect.jvm.internal.impl.name.f) SpecialGenericSignatures.f31646l.get(name3);
        if (fVar != null) {
            LinkedHashSet linkedHashSetI = I(fVar);
            ArrayList arrayList = new ArrayList();
            for (Object obj : linkedHashSetI) {
                p174kotlin.reflect.jvm.internal.impl.descriptors.g gVar2 = (p174kotlin.reflect.jvm.internal.impl.descriptors.g) obj;
                Intrinsics.checkNotNullParameter(gVar2, "<this>");
                if (p174kotlin.reflect.jvm.internal.impl.load.java.N.b(gVar2) != null) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                kotlin.reflect.jvm.internal.impl.descriptors.e.a<? extends p174kotlin.reflect.jvm.internal.impl.descriptors.e> aVarD0 = gVar.D0();
                aVarD0.r(fVar);
                aVarD0.s();
                aVarD0.h();
                p174kotlin.reflect.jvm.internal.impl.descriptors.e eVarB = aVarD0.b();
                Intrinsics.c(eVarB);
                p174kotlin.reflect.jvm.internal.impl.descriptors.g gVar3 = (p174kotlin.reflect.jvm.internal.impl.descriptors.g) eVarB;
                if (!arrayList.isEmpty()) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        if (E((p174kotlin.reflect.jvm.internal.impl.descriptors.g) it2.next(), gVar3)) {
                            return false;
                        }
                    }
                }
            }
        }
        C3012h c3012h = C3012h.f31671m;
        p174kotlin.reflect.jvm.internal.impl.name.f name4 = gVar.getName();
        Intrinsics.checkNotNullExpressionValue(name4, "getName(...)");
        c3012h.getClass();
        if (C3012h.b(name4)) {
            p174kotlin.reflect.jvm.internal.impl.name.f name5 = gVar.getName();
            Intrinsics.checkNotNullExpressionValue(name5, "getName(...)");
            LinkedHashSet linkedHashSetI2 = I(name5);
            ArrayList arrayList2 = new ArrayList();
            Iterator it3 = linkedHashSetI2.iterator();
            while (it3.hasNext()) {
                p174kotlin.reflect.jvm.internal.impl.descriptors.e eVarA = C3012h.a((p174kotlin.reflect.jvm.internal.impl.descriptors.g) it3.next());
                if (eVarA != null) {
                    arrayList2.add(eVarA);
                }
            }
            if (!arrayList2.isEmpty()) {
                Iterator it4 = arrayList2.iterator();
                while (it4.hasNext()) {
                    if (K(gVar, (p174kotlin.reflect.jvm.internal.impl.descriptors.e) it4.next())) {
                        return false;
                    }
                }
            }
        }
        p174kotlin.reflect.jvm.internal.impl.descriptors.g gVarB = B(gVar);
        if (gVarB != null) {
            p174kotlin.reflect.jvm.internal.impl.name.f name6 = gVar.getName();
            Intrinsics.checkNotNullExpressionValue(name6, "getName(...)");
            LinkedHashSet<p174kotlin.reflect.jvm.internal.impl.descriptors.g> linkedHashSetI3 = I(name6);
            if (!linkedHashSetI3.isEmpty()) {
                for (p174kotlin.reflect.jvm.internal.impl.descriptors.g gVar4 : linkedHashSetI3) {
                    if (gVar4.isSuspend() && D(gVarB, gVar4)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public final void M(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f name, @NotNull Gd.b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        Fd.a.a(this.f3939b.f3236a.f3215n, location, this.f3888n, name);
    }

    public final ArrayList N(p174kotlin.reflect.jvm.internal.impl.name.f fVar) {
        Collection<Md.q> collectionF = this.f3942e.invoke().f(fVar);
        ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(collectionF, 10));
        Iterator<T> it = collectionF.iterator();
        while (it.hasNext()) {
            arrayList.add(t((Md.q) it.next()));
        }
        return arrayList;
    }

    public final ArrayList O(p174kotlin.reflect.jvm.internal.impl.name.f fVar) {
        LinkedHashSet linkedHashSetI = I(fVar);
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedHashSetI) {
            p174kotlin.reflect.jvm.internal.impl.descriptors.g gVar = (p174kotlin.reflect.jvm.internal.impl.descriptors.g) obj;
            Intrinsics.checkNotNullParameter(gVar, "<this>");
            if (p174kotlin.reflect.jvm.internal.impl.load.java.N.b(gVar) == null && C3012h.a(gVar) == null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // Jd.W, Zd.m, Zd.l
    @NotNull
    public final Collection b(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f name, @NotNull NoLookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        M(name, location);
        return super.b(name, location);
    }

    @Override // Zd.m, Zd.o
    @Nullable
    public final InterfaceC3366d f(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f name, @NotNull Gd.b location) {
        p174kotlin.reflect.jvm.internal.impl.storage.h<p174kotlin.reflect.jvm.internal.impl.name.f, InterfaceC3364b> hVar;
        InterfaceC3364b interfaceC3364bInvoke;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        M(name, location);
        B b10 = (B) this.f3940c;
        return (b10 == null || (hVar = b10.f3895u) == null || (interfaceC3364bInvoke = hVar.invoke(name)) == null) ? this.f3895u.invoke(name) : interfaceC3364bInvoke;
    }

    @Override // Jd.W, Zd.m, Zd.l
    @NotNull
    public final Collection<p174kotlin.reflect.jvm.internal.impl.descriptors.g> g(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f name, @NotNull Gd.b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        M(name, location);
        return super.g(name, location);
    }

    @Override // Jd.W
    @NotNull
    public final Set h(@NotNull Zd.d kindFilter, @Nullable Zd.k kVar) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        return p174kotlin.collections.O.f(this.f3892r.invoke(), this.f3894t.invoke().keySet());
    }

    @Override // Jd.W
    public final Set i(Zd.d kindFilter, Zd.k kVar) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        InterfaceC3364b interfaceC3364b = this.f3888n;
        Collection<p174kotlin.reflect.jvm.internal.impl.types.P> collectionN = interfaceC3364b.k().n();
        Intrinsics.checkNotNullExpressionValue(collectionN, "getSupertypes(...)");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = collectionN.iterator();
        while (it.hasNext()) {
            p174kotlin.collections.u.q(((p174kotlin.reflect.jvm.internal.impl.types.P) it.next()).s().a(), linkedHashSet);
        }
        p174kotlin.reflect.jvm.internal.impl.storage.i<InterfaceC0851c> iVar = this.f3942e;
        linkedHashSet.addAll(iVar.invoke().a());
        linkedHashSet.addAll(iVar.invoke().d());
        linkedHashSet.addAll(h(kindFilter, kVar));
        Id.k kVar2 = this.f3939b;
        linkedHashSet.addAll(kVar2.f3236a.f3225x.h(interfaceC3364b, kVar2));
        return linkedHashSet;
    }

    @Override // Jd.W
    public final void j(@NotNull ArrayList result, @NotNull p174kotlin.reflect.jvm.internal.impl.name.f name) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(name, "name");
        boolean zR = this.f3889o.r();
        InterfaceC3364b interfaceC3364b = this.f3888n;
        Id.k kVar = this.f3939b;
        if (zR) {
            p174kotlin.reflect.jvm.internal.impl.storage.i<InterfaceC0851c> iVar = this.f3942e;
            if (iVar.invoke().b(name) != null) {
                if (result.isEmpty()) {
                    Md.v vVarB = iVar.invoke().b(name);
                    Intrinsics.c(vVarB);
                    Id.g gVarA = Id.h.a(kVar, vVarB);
                    p174kotlin.reflect.jvm.internal.impl.name.f name2 = vVarB.getName();
                    Id.d dVar = kVar.f3236a;
                    JavaMethodDescriptor javaMethodDescriptorY0 = JavaMethodDescriptor.Y0(interfaceC3364b, gVarA, name2, dVar.f3211j.a(vVarB), true);
                    Intrinsics.checkNotNullExpressionValue(javaMethodDescriptorY0, "createJavaMethod(...)");
                    Kd.a aVarG = w5.g(TypeUsage.COMMON, false, false, null, 6);
                    p174kotlin.reflect.jvm.internal.impl.types.P pD = kVar.f3239d.d(vVarB.getType(), aVarG);
                    p394yd.P p10 = p();
                    EmptyList emptyList = EmptyList.f31207a;
                    Modality.Companion.getClass();
                    javaMethodDescriptorY0.X0(null, p10, emptyList, emptyList, emptyList, pD, Modality.a.a(false, false, true), C3376n.f38046e, null);
                    javaMethodDescriptorY0.Z0(false, false);
                    ((Hd.k.a) dVar.f3208g).getClass();
                    result.add(javaMethodDescriptorY0);
                } else {
                    Iterator it = result.iterator();
                    while (it.hasNext()) {
                        if (((p174kotlin.reflect.jvm.internal.impl.descriptors.g) it.next()).h().isEmpty()) {
                        }
                    }
                    Md.v vVarB2 = iVar.invoke().b(name);
                    Intrinsics.c(vVarB2);
                    Id.g gVarA2 = Id.h.a(kVar, vVarB2);
                    p174kotlin.reflect.jvm.internal.impl.name.f name3 = vVarB2.getName();
                    Id.d dVar2 = kVar.f3236a;
                    JavaMethodDescriptor javaMethodDescriptorY1 = JavaMethodDescriptor.Y0(interfaceC3364b, gVarA2, name3, dVar2.f3211j.a(vVarB2), true);
                    Intrinsics.checkNotNullExpressionValue(javaMethodDescriptorY1, "createJavaMethod(...)");
                    Kd.a aVarG2 = w5.g(TypeUsage.COMMON, false, false, null, 6);
                    p174kotlin.reflect.jvm.internal.impl.types.P pD2 = kVar.f3239d.d(vVarB2.getType(), aVarG2);
                    p394yd.P p11 = p();
                    EmptyList emptyList2 = EmptyList.f31207a;
                    Modality.Companion.getClass();
                    javaMethodDescriptorY1.X0(null, p11, emptyList2, emptyList2, emptyList2, pD2, Modality.a.a(false, false, true), C3376n.f38046e, null);
                    javaMethodDescriptorY1.Z0(false, false);
                    ((Hd.k.a) dVar2.f3208g).getClass();
                    result.add(javaMethodDescriptorY1);
                }
            }
        }
        kVar.f3236a.f3225x.f(interfaceC3364b, name, result, kVar);
    }

    @Override // Jd.W
    public final InterfaceC0851c k() {
        return new C0850b(this.f3889o, C0868u.f4028a);
    }

    @Override // Jd.W
    public final void m(@NotNull LinkedHashSet result, @NotNull p174kotlin.reflect.jvm.internal.impl.name.f name) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(name, "name");
        LinkedHashSet linkedHashSetI = I(name);
        SpecialGenericSignatures.f31635a.getClass();
        Intrinsics.checkNotNullParameter(name, "<this>");
        if (!SpecialGenericSignatures.f31645k.contains(name)) {
            C3012h.f31671m.getClass();
            if (!C3012h.b(name)) {
                if (!linkedHashSetI.isEmpty()) {
                    Iterator it = linkedHashSetI.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((p174kotlin.reflect.jvm.internal.impl.descriptors.e) it.next()).isSuspend()) {
                            }
                        }
                    }
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : linkedHashSetI) {
                    if (L((p174kotlin.reflect.jvm.internal.impl.descriptors.g) obj)) {
                        arrayList.add(obj);
                    }
                }
                w(result, name, arrayList, false);
                return;
            }
        }
        p220ne.l.f33750c.getClass();
        p220ne.l lVarA = ne.l.b.a();
        LinkedHashSet linkedHashSetD = Hd.b.d(InterfaceC1522v.f16842a, linkedHashSetI, EmptyList.f31207a, name, this.f3939b.f3236a.f3222u.a(), this.f3888n);
        Intrinsics.checkNotNullExpressionValue(linkedHashSetD, "resolveOverridesForNonStaticMembers(...)");
        x(name, result, linkedHashSetD, result, new C0873z(this));
        x(name, result, linkedHashSetD, lVarA, new A(this));
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : linkedHashSetI) {
            if (L((p174kotlin.reflect.jvm.internal.impl.descriptors.g) obj2)) {
                arrayList2.add(obj2);
            }
        }
        w(result, name, CollectionsKt.V(lVarA, arrayList2), true);
    }

    @Override // Jd.W
    public final void n(@NotNull ArrayList result, @NotNull p174kotlin.reflect.jvm.internal.impl.name.f name) {
        Md.q typeParameterOwner;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(result, "result");
        boolean zP = this.f3889o.p();
        Id.k kVar = this.f3939b;
        if (zP && (typeParameterOwner = (Md.q) CollectionsKt.a0(this.f3942e.invoke().f(name))) != null) {
            p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.e containingDeclaration = p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.e.R0(this.f3888n, Id.h.a(kVar, typeParameterOwner), Modality.FINAL, p174kotlin.reflect.jvm.internal.impl.load.java.O.a(typeParameterOwner.getVisibility()), false, typeParameterOwner.getName(), kVar.f3236a.f3211j.a(typeParameterOwner), false);
            Intrinsics.checkNotNullExpressionValue(containingDeclaration, "create(...)");
            p409zd.g.f38359k3.getClass();
            Bd.O oC = Td.h.c(zd.g.a.f38361b, containingDeclaration);
            Intrinsics.checkNotNullExpressionValue(oC, "createDefaultGetter(...)");
            containingDeclaration.O0(oC, null, null, null);
            Intrinsics.checkNotNullParameter(kVar, "<this>");
            Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
            Intrinsics.checkNotNullParameter(typeParameterOwner, "typeParameterOwner");
            p174kotlin.reflect.jvm.internal.impl.types.P pL = W.l(typeParameterOwner, new Id.k(kVar.f3236a, new Id.m(kVar, containingDeclaration, typeParameterOwner, 0), kVar.f3238c));
            EmptyList emptyList = EmptyList.f31207a;
            containingDeclaration.Q0(pL, emptyList, p(), null, emptyList);
            oC.f704m = pL;
            result.add(containingDeclaration);
        }
        Set<p394yd.M> setJ = J(name);
        if (setJ.isEmpty()) {
            return;
        }
        p220ne.l.f33750c.getClass();
        p220ne.l lVarA = ne.l.b.a();
        p220ne.l lVarA2 = ne.l.b.a();
        y(setJ, result, lVarA, new C0870w(this));
        y(p174kotlin.collections.O.e(setJ, lVarA), lVarA2, null, new C0871x(this));
        LinkedHashSet linkedHashSetF = p174kotlin.collections.O.f(setJ, lVarA2);
        Id.d dVar = kVar.f3236a;
        LinkedHashSet linkedHashSetD = Hd.b.d(dVar.f3207f, linkedHashSetF, result, name, dVar.f3222u.a(), this.f3888n);
        Intrinsics.checkNotNullExpressionValue(linkedHashSetD, "resolveOverridesForNonStaticMembers(...)");
        result.addAll(linkedHashSetD);
    }

    @Override // Jd.W
    @NotNull
    public final Set o(@NotNull Zd.d kindFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        if (this.f3889o.p()) {
            return a();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(this.f3942e.invoke().e());
        Collection<p174kotlin.reflect.jvm.internal.impl.types.P> collectionN = this.f3888n.k().n();
        Intrinsics.checkNotNullExpressionValue(collectionN, "getSupertypes(...)");
        Iterator<T> it = collectionN.iterator();
        while (it.hasNext()) {
            p174kotlin.collections.u.q(((p174kotlin.reflect.jvm.internal.impl.types.P) it.next()).s().c(), linkedHashSet);
        }
        return linkedHashSet;
    }

    @Override // Jd.W
    @Nullable
    public final p394yd.P p() {
        InterfaceC3364b interfaceC3364b = this.f3888n;
        if (interfaceC3364b != null) {
            int i10 = Td.i.f8218a;
            return interfaceC3364b.J0();
        }
        Td.i.a(0);
        throw null;
    }

    @Override // Jd.W
    public final InterfaceC3369g q() {
        return this.f3888n;
    }

    @Override // Jd.W
    public final boolean r(@NotNull JavaMethodDescriptor javaMethodDescriptor) {
        Intrinsics.checkNotNullParameter(javaMethodDescriptor, "<this>");
        if (this.f3889o.p()) {
            return false;
        }
        return L(javaMethodDescriptor);
    }

    @Override // Jd.W
    @NotNull
    public final W.a s(@NotNull Md.q method, @NotNull ArrayList methodTypeParameters, @NotNull p174kotlin.reflect.jvm.internal.impl.types.P returnType, @NotNull List valueParameters) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(methodTypeParameters, "methodTypeParameters");
        Intrinsics.checkNotNullParameter(returnType, "returnType");
        Intrinsics.checkNotNullParameter(valueParameters, "valueParameters");
        ((Hd.p.a) this.f3939b.f3236a.f3206e).getClass();
        if (method == null) {
            Hd.p.a.a(0);
            throw null;
        }
        if (this.f3888n == null) {
            Hd.p.a.a(1);
            throw null;
        }
        if (returnType == null) {
            Hd.p.a.a(2);
            throw null;
        }
        if (valueParameters == null) {
            Hd.p.a.a(3);
            throw null;
        }
        Hd.p.b bVar = new Hd.p.b(returnType, null, valueParameters, methodTypeParameters, Collections.emptyList(), false);
        Intrinsics.checkNotNullExpressionValue(bVar, "resolvePropagatedSignature(...)");
        p174kotlin.reflect.jvm.internal.impl.types.P p10 = bVar.f2903a;
        if (p10 == null) {
            Hd.p.b.a(4);
            throw null;
        }
        Intrinsics.checkNotNullExpressionValue(p10, "getReturnType(...)");
        List<p394yd.f0> list = bVar.f2905c;
        if (list == null) {
            Hd.p.b.a(5);
            throw null;
        }
        Intrinsics.checkNotNullExpressionValue(list, "getValueParameters(...)");
        List<p394yd.Y> list2 = bVar.f2906d;
        if (list2 == null) {
            Hd.p.b.a(6);
            throw null;
        }
        Intrinsics.checkNotNullExpressionValue(list2, "getTypeParameters(...)");
        List<String> list3 = bVar.f2907e;
        if (list3 != null) {
            Intrinsics.checkNotNullExpressionValue(list3, "getErrors(...)");
            return new W.a(p10, bVar.f2904b, list, list2, bVar.f2908f, list3);
        }
        Hd.p.b.a(7);
        throw null;
    }

    @Override // Jd.W
    @NotNull
    public final String toString() {
        return "Lazy Java member scope for " + this.f3889o.d();
    }

    public final void v(ArrayList arrayList, p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.b bVar, int i10, Md.q qVar, p174kotlin.reflect.jvm.internal.impl.types.P p10, p174kotlin.reflect.jvm.internal.impl.types.P p11) {
        p409zd.g.f38359k3.getClass();
        zd.g.a.C0515a c0515a = zd.g.a.f38361b;
        p174kotlin.reflect.jvm.internal.impl.name.f name = qVar.getName();
        if (p10 == null) {
            D0.a(2);
            throw null;
        }
        F0 f0I = D0.i(p10, false);
        Intrinsics.checkNotNullExpressionValue(f0I, "makeNotNullable(...)");
        arrayList.add(new Bd.Y(bVar, null, i10, c0515a, name, f0I, qVar.F(), false, false, p11 != null ? D0.i(p11, false) : null, this.f3939b.f3236a.f3211j.a(qVar)));
    }

    public final void w(LinkedHashSet linkedHashSet, p174kotlin.reflect.jvm.internal.impl.name.f fVar, ArrayList arrayList, boolean z10) {
        Id.d dVar = this.f3939b.f3236a;
        LinkedHashSet<p174kotlin.reflect.jvm.internal.impl.descriptors.g> linkedHashSetD = Hd.b.d(dVar.f3207f, arrayList, linkedHashSet, fVar, dVar.f3222u.a(), this.f3888n);
        Intrinsics.checkNotNullExpressionValue(linkedHashSetD, "resolveOverridesForNonStaticMembers(...)");
        if (!z10) {
            linkedHashSet.addAll(linkedHashSetD);
            return;
        }
        ArrayList arrayListV = CollectionsKt.V(linkedHashSetD, linkedHashSet);
        ArrayList arrayList2 = new ArrayList(p174kotlin.collections.q.m(linkedHashSetD, 10));
        for (p174kotlin.reflect.jvm.internal.impl.descriptors.g gVarA : linkedHashSetD) {
            p174kotlin.reflect.jvm.internal.impl.descriptors.g gVar = (p174kotlin.reflect.jvm.internal.impl.descriptors.g) p174kotlin.reflect.jvm.internal.impl.load.java.N.c(gVarA);
            if (gVar != null) {
                gVarA = A(gVarA, gVar, arrayListV);
            }
            arrayList2.add(gVarA);
        }
        linkedHashSet.addAll(arrayList2);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x006c  */
    public final void x(p174kotlin.reflect.jvm.internal.impl.name.f fVar, LinkedHashSet linkedHashSet, LinkedHashSet linkedHashSet2, AbstractSet abstractSet, Function1 function1) {
        p174kotlin.reflect.jvm.internal.impl.descriptors.g gVarA;
        Object next;
        p174kotlin.reflect.jvm.internal.impl.descriptors.g gVar;
        p174kotlin.reflect.jvm.internal.impl.descriptors.g gVarA2;
        Iterator it = linkedHashSet2.iterator();
        while (it.hasNext()) {
            p174kotlin.reflect.jvm.internal.impl.descriptors.g gVar2 = (p174kotlin.reflect.jvm.internal.impl.descriptors.g) it.next();
            p174kotlin.reflect.jvm.internal.impl.descriptors.g gVar3 = (p174kotlin.reflect.jvm.internal.impl.descriptors.g) p174kotlin.reflect.jvm.internal.impl.load.java.N.b(gVar2);
            p174kotlin.reflect.jvm.internal.impl.descriptors.g gVar4 = null;
            if (gVar3 != null) {
                String strA = p174kotlin.reflect.jvm.internal.impl.load.java.N.a(gVar3);
                Intrinsics.c(strA);
                p174kotlin.reflect.jvm.internal.impl.name.f fVarJ = p174kotlin.reflect.jvm.internal.impl.name.f.j(strA);
                Intrinsics.checkNotNullExpressionValue(fVarJ, "identifier(...)");
                Iterator it2 = ((Collection) function1.invoke(fVarJ)).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        gVarA = null;
                        break;
                    }
                    kotlin.reflect.jvm.internal.impl.descriptors.e.a<? extends p174kotlin.reflect.jvm.internal.impl.descriptors.e> aVarD0 = ((p174kotlin.reflect.jvm.internal.impl.descriptors.g) it2.next()).D0();
                    aVarD0.r(fVar);
                    aVarD0.s();
                    aVarD0.h();
                    p174kotlin.reflect.jvm.internal.impl.descriptors.e eVarB = aVarD0.b();
                    Intrinsics.c(eVarB);
                    p174kotlin.reflect.jvm.internal.impl.descriptors.g gVar5 = (p174kotlin.reflect.jvm.internal.impl.descriptors.g) eVarB;
                    if (E(gVar3, gVar5)) {
                        gVarA = A(gVar5, gVar3, linkedHashSet);
                        break;
                    }
                }
            } else {
                gVarA = null;
                break;
            }
            p220ne.a.a(abstractSet, gVarA);
            p174kotlin.reflect.jvm.internal.impl.descriptors.e eVarA = C3012h.a(gVar2);
            if (eVarA == null) {
                gVarA2 = null;
            } else {
                p174kotlin.reflect.jvm.internal.impl.name.f name = eVarA.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                Iterator it3 = ((Iterable) function1.invoke(name)).iterator();
                do {
                    if (!it3.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it3.next();
                } while (!K((p174kotlin.reflect.jvm.internal.impl.descriptors.g) next, eVarA));
                p174kotlin.reflect.jvm.internal.impl.descriptors.g gVar6 = (p174kotlin.reflect.jvm.internal.impl.descriptors.g) next;
                if (gVar6 != null) {
                    kotlin.reflect.jvm.internal.impl.descriptors.e.a<? extends p174kotlin.reflect.jvm.internal.impl.descriptors.e> aVarD1 = gVar6.D0();
                    List<p394yd.f0> listH = eVarA.h();
                    Intrinsics.checkNotNullExpressionValue(listH, "getValueParameters(...)");
                    List<p394yd.f0> list = listH;
                    ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(list, 10));
                    Iterator<T> it4 = list.iterator();
                    while (it4.hasNext()) {
                        arrayList.add(((p394yd.f0) it4.next()).getType());
                    }
                    List<p394yd.f0> listH2 = gVar6.h();
                    Intrinsics.checkNotNullExpressionValue(listH2, "getValueParameters(...)");
                    aVarD1.c(p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.g.a(arrayList, listH2, eVarA));
                    aVarD1.s();
                    aVarD1.h();
                    aVarD1.q(JavaMethodDescriptor.f31658H);
                    gVar = (p174kotlin.reflect.jvm.internal.impl.descriptors.g) aVarD1.b();
                } else {
                    gVar = null;
                }
                if (gVar == null) {
                    gVarA2 = null;
                } else {
                    if (!L(gVar)) {
                        gVar = null;
                    }
                    if (gVar != null) {
                        gVarA2 = A(gVar, eVarA, linkedHashSet);
                    } else {
                        gVarA2 = null;
                    }
                }
            }
            p220ne.a.a(abstractSet, gVarA2);
            if (gVar2.isSuspend()) {
                p174kotlin.reflect.jvm.internal.impl.name.f name2 = gVar2.getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                Iterator it5 = ((Iterable) function1.invoke(name2)).iterator();
                while (it5.hasNext()) {
                    p174kotlin.reflect.jvm.internal.impl.descriptors.g gVarB = B((p174kotlin.reflect.jvm.internal.impl.descriptors.g) it5.next());
                    if (gVarB == null || !D(gVarB, gVar2)) {
                        gVarB = null;
                    }
                    if (gVarB != null) {
                        gVar4 = gVarB;
                        break;
                    }
                }
            }
            p220ne.a.a(abstractSet, gVar4);
        }
    }

    public final void y(Set set, AbstractCollection abstractCollection, p220ne.l lVar, Function1 function1) {
        p174kotlin.reflect.jvm.internal.impl.descriptors.g gVarH;
        Bd.P pJ;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            p394yd.M m10 = (p394yd.M) it.next();
            p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.d dVar = null;
            if (C(m10, function1)) {
                p174kotlin.reflect.jvm.internal.impl.descriptors.g gVarG = G(m10, function1);
                Intrinsics.c(gVarG);
                if (m10.j0()) {
                    gVarH = H(m10, function1);
                    Intrinsics.c(gVarH);
                } else {
                    gVarH = null;
                }
                if (gVarH != null) {
                    gVarH.l();
                    gVarG.l();
                }
                p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.d dVar2 = new p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.d(this.f3888n, gVarG, gVarH, m10);
                p174kotlin.reflect.jvm.internal.impl.types.P returnType = gVarG.getReturnType();
                Intrinsics.c(returnType);
                EmptyList emptyList = EmptyList.f31207a;
                dVar2.Q0(returnType, emptyList, p(), null, emptyList);
                Bd.O oI = Td.h.i(dVar2, gVarG.getAnnotations(), false, gVarG.j());
                oI.f673l = gVarG;
                oI.M0(dVar2.getType());
                Intrinsics.checkNotNullExpressionValue(oI, "apply(...)");
                if (gVarH != null) {
                    List<p394yd.f0> listH = gVarH.h();
                    Intrinsics.checkNotNullExpressionValue(listH, "getValueParameters(...)");
                    p394yd.f0 f0Var = (p394yd.f0) CollectionsKt.firstOrNull(listH);
                    if (f0Var == null) {
                        throw new AssertionError("No parameter found for " + gVarH);
                    }
                    pJ = Td.h.j(dVar2, gVarH.getAnnotations(), f0Var.getAnnotations(), false, gVarH.getVisibility(), gVarH.j());
                    pJ.f673l = gVarH;
                } else {
                    pJ = null;
                }
                dVar2.O0(oI, pJ, null, null);
                dVar = dVar2;
            }
            if (dVar != null) {
                abstractCollection.add(dVar);
                if (lVar != null) {
                    lVar.add(m10);
                    return;
                }
                return;
            }
        }
    }

    public final Collection<p174kotlin.reflect.jvm.internal.impl.types.P> z() {
        boolean z10 = this.f3890p;
        InterfaceC3364b interfaceC3364b = this.f3888n;
        if (!z10) {
            return this.f3939b.f3236a.f3222u.c().e(interfaceC3364b);
        }
        Collection<p174kotlin.reflect.jvm.internal.impl.types.P> collectionN = interfaceC3364b.k().n();
        Intrinsics.checkNotNullExpressionValue(collectionN, "getSupertypes(...)");
        return collectionN;
    }
}
