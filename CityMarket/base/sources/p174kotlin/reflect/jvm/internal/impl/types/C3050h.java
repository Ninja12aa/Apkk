package p174kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import p125he.b;
import p125he.d;
import p125he.e;
import p125he.f;
import p125he.h;
import p125he.i;
import p125he.j;
import p125he.l;
import p125he.n;
import p125he.p;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.q;
import p174kotlin.collections.u;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import p174kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import p220ne.k;
import p394yd.Y;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractTypeChecker.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3050h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C3050h f32803a = new C3050h();

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.h$a */
    /* JADX INFO: compiled from: AbstractTypeChecker.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32804a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f32805b;

        static {
            int[] iArr = new int[TypeVariance.values().length];
            try {
                iArr[TypeVariance.INV.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TypeVariance.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TypeVariance.IN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f32804a = iArr;
            int[] iArr2 = new int[TypeCheckerState.LowerCapturedTypePolicy.values().length];
            try {
                iArr2[TypeCheckerState.LowerCapturedTypePolicy.CHECK_ONLY_LOWER.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[TypeCheckerState.LowerCapturedTypePolicy.CHECK_SUBTYPE_AND_LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[TypeCheckerState.LowerCapturedTypePolicy.SKIP_LOWER.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            f32805b = iArr2;
        }
    }

    private C3050h() {
    }

    public static final boolean a(l lVar, f fVar) {
        F0 f0G0;
        if (lVar.l(fVar)) {
            return true;
        }
        return (fVar instanceof b) && (f0G0 = lVar.g0(lVar.w(lVar.h0((b) fVar)))) != null && lVar.l(lVar.T(f0G0));
    }

    public static final boolean b(l lVar, TypeCheckerState typeCheckerState, f fVar, f fVar2, boolean z10) {
        Set<e> setA0 = lVar.a0(fVar);
        if (setA0 != null && setA0.isEmpty()) {
            return false;
        }
        for (e eVar : setA0) {
            if (Intrinsics.a(lVar.r(eVar), lVar.d(fVar2)) || (z10 && i(f32803a, typeCheckerState, fVar2, eVar))) {
                return true;
            }
        }
        return false;
    }

    public static List c(TypeCheckerState typeCheckerState, f fVar, j jVar) {
        TypeCheckerState.b bVarC0;
        l lVar = typeCheckerState.f32722c;
        lVar.k(fVar, jVar);
        if (!lVar.a(jVar) && lVar.o0(fVar)) {
            return EmptyList.f31207a;
        }
        if (lVar.f(jVar)) {
            if (!lVar.m0(lVar.d(fVar), jVar)) {
                return EmptyList.f31207a;
            }
            Y yG = lVar.g(fVar, CaptureStatus.FOR_SUBTYPING);
            if (yG != null) {
                fVar = yG;
            }
            return C2979o.c(fVar);
        }
        k kVar = new k();
        typeCheckerState.c();
        ArrayDeque<f> arrayDeque = typeCheckerState.f32726g;
        Intrinsics.c(arrayDeque);
        p220ne.l lVar2 = typeCheckerState.f32727h;
        Intrinsics.c(lVar2);
        arrayDeque.push(fVar);
        while (!arrayDeque.isEmpty()) {
            f fVarPop = arrayDeque.pop();
            Intrinsics.c(fVarPop);
            if (lVar2.add(fVarPop)) {
                f fVarG = lVar.g(fVarPop, CaptureStatus.FOR_SUBTYPING);
                if (fVarG == null) {
                    fVarG = fVarPop;
                }
                boolean zM0 = lVar.m0(lVar.d(fVarG), jVar);
                l lVar3 = typeCheckerState.f32722c;
                if (zM0) {
                    kVar.add(fVarG);
                    bVarC0 = TypeCheckerState.b.c.f32730a;
                } else {
                    bVarC0 = lVar.i(fVarG) == 0 ? TypeCheckerState.b.C0412b.f32729a : lVar3.c0(fVarG);
                }
                if (Intrinsics.a(bVarC0, TypeCheckerState.b.c.f32730a)) {
                    bVarC0 = null;
                }
                if (bVarC0 != null) {
                    Iterator<e> it = lVar3.v(lVar3.d(fVarPop)).iterator();
                    while (it.hasNext()) {
                        arrayDeque.add(bVarC0.a(typeCheckerState, it.next()));
                    }
                }
            }
        }
        typeCheckerState.a();
        return kVar;
    }

    public static List d(TypeCheckerState typeCheckerState, f fVar, j jVar) {
        List listC = c(typeCheckerState, fVar, jVar);
        if (listC.size() < 2) {
            return listC;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listC) {
            l lVar = typeCheckerState.f32722c;
            h hVarU = lVar.U((f) obj);
            int iL = lVar.L(hVarU);
            int i10 = 0;
            while (true) {
                if (i10 >= iL) {
                    arrayList.add(obj);
                    break;
                }
                F0 f0G0 = lVar.g0(lVar.H(hVarU, i10));
                if ((f0G0 != null ? lVar.W(f0G0) : null) != null) {
                    break;
                }
                i10++;
            }
        }
        return !arrayList.isEmpty() ? arrayList : listC;
    }

    public static boolean e(@NotNull TypeCheckerState state, @NotNull e type, @NotNull e type2) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(type, "a");
        Intrinsics.checkNotNullParameter(type2, "b");
        l lVar = state.f32722c;
        if (type == type2) {
            return true;
        }
        C3050h c3050h = f32803a;
        c3050h.getClass();
        if (g(lVar, type) && g(lVar, type2)) {
            Intrinsics.checkNotNullParameter(type, "type");
            AbstractC3058p abstractC3058p = state.f32724e;
            e eVarD = state.d(abstractC3058p.a(type));
            Intrinsics.checkNotNullParameter(type2, "type");
            e eVarD2 = state.d(abstractC3058p.a(type2));
            Y yD0 = lVar.d0(eVarD);
            if (!lVar.m0(lVar.r(eVarD), lVar.r(eVarD2))) {
                return false;
            }
            if (lVar.i(yD0) == 0) {
                return lVar.Z(eVarD) || lVar.Z(eVarD2) || lVar.B(yD0) == lVar.B(lVar.d0(eVarD2));
            }
        }
        return i(c3050h, state, type, type2) && i(c3050h, state, type2, type);
    }

    public static p125he.k f(l lVar, e eVar, f fVar) {
        F0 f0G0;
        int i10 = lVar.i(eVar);
        int i11 = 0;
        while (true) {
            if (i11 >= i10) {
                return null;
            }
            i iVarU = lVar.u(eVar, i11);
            i iVar = lVar.f0(iVarU) ? null : iVarU;
            if (iVar != null && (f0G0 = lVar.g0(iVar)) != null) {
                boolean z10 = lVar.b(lVar.d0(f0G0)) && lVar.b(lVar.d0(fVar));
                if (f0G0.equals(fVar) || (z10 && Intrinsics.a(lVar.r(f0G0), lVar.r(fVar)))) {
                    return lVar.h(lVar.r(eVar), i11);
                }
                p125he.k kVarF = f(lVar, f0G0, fVar);
                if (kVarF != null) {
                    return kVarF;
                }
            }
            i11++;
        }
    }

    public static boolean g(l lVar, e eVar) {
        return (!lVar.o(lVar.r(eVar)) || lVar.c(eVar) || lVar.s0(eVar) || lVar.b0(eVar) || lVar.x(eVar)) ? false : true;
    }

    public static boolean h(@NotNull TypeCheckerState typeCheckerState, @NotNull h capturedSubArguments, @NotNull f superType) {
        boolean zE;
        Intrinsics.checkNotNullParameter(typeCheckerState, "<this>");
        Intrinsics.checkNotNullParameter(capturedSubArguments, "capturedSubArguments");
        Intrinsics.checkNotNullParameter(superType, "superType");
        l lVar = typeCheckerState.f32722c;
        p0 p0VarD = lVar.d(superType);
        int iL = lVar.L(capturedSubArguments);
        int iA = lVar.A(p0VarD);
        if (iL != iA || iL != lVar.i(superType)) {
            return false;
        }
        for (int i10 = 0; i10 < iA; i10++) {
            i iVarU = lVar.u(superType, i10);
            F0 f0G0 = lVar.g0(iVarU);
            if (f0G0 != null) {
                i iVarH = lVar.H(capturedSubArguments, i10);
                lVar.e0(iVarH);
                TypeVariance typeVariance = TypeVariance.INV;
                F0 f0G1 = lVar.g0(iVarH);
                Intrinsics.c(f0G1);
                TypeVariance declared = lVar.K(lVar.h(p0VarD, i10));
                TypeVariance useSite = lVar.e0(iVarU);
                C3050h c3050h = f32803a;
                c3050h.getClass();
                Intrinsics.checkNotNullParameter(declared, "declared");
                Intrinsics.checkNotNullParameter(useSite, "useSite");
                if (declared == typeVariance) {
                    declared = useSite;
                } else if (useSite != typeVariance && declared != useSite) {
                    declared = null;
                }
                if (declared == null) {
                    return typeCheckerState.f32720a;
                }
                if (declared != typeVariance || (!j(lVar, f0G1, f0G0, p0VarD) && !j(lVar, f0G0, f0G1, p0VarD))) {
                    int i11 = typeCheckerState.f32725f;
                    if (i11 > 100) {
                        throw new IllegalStateException(("Arguments depth is too high. Some related argument: " + f0G1).toString());
                    }
                    typeCheckerState.f32725f = i11 + 1;
                    int i12 = a.f32804a[declared.ordinal()];
                    if (i12 == 1) {
                        zE = e(typeCheckerState, f0G1, f0G0);
                    } else if (i12 == 2) {
                        zE = i(c3050h, typeCheckerState, f0G1, f0G0);
                    } else {
                        if (i12 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        zE = i(c3050h, typeCheckerState, f0G0, f0G1);
                    }
                    typeCheckerState.f32725f--;
                    if (!zE) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:166:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:194:0x032f  */
    /* JADX WARN: Code duplicated, block: B:358:0x0122 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:359:0x013a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:360:? A[LOOP:11: B:72:0x0128->B:360:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:361:0x0178 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:362:0x018b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:363:? A[LOOP:12: B:88:0x0167->B:363:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x010c  */
    /* JADX WARN: Code duplicated, block: B:71:0x0124  */
    /* JADX WARN: Code duplicated, block: B:74:0x012e  */
    /* JADX WARN: Code duplicated, block: B:78:0x0141  */
    /* JADX WARN: Code duplicated, block: B:80:0x0149  */
    /* JADX WARN: Code duplicated, block: B:82:0x014f  */
    /* JADX WARN: Code duplicated, block: B:87:0x0163  */
    /* JADX WARN: Code duplicated, block: B:90:0x016d  */
    /* JADX WARN: Code duplicated, block: B:93:0x0178  */
    /* JADX WARN: Code duplicated, block: B:95:0x017e  */
    /* JADX WARN: Code duplicated, block: B:98:0x018b  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static boolean i(C3050h c3050h, TypeCheckerState state, e type, e type2) {
        Boolean boolValueOf;
        Boolean bool;
        List listC;
        TypeCheckerState.b bVar;
        boolean zS;
        F0 f0G0;
        p0 p0VarD;
        p0 p0VarD2;
        p125he.k kVarF;
        Collection<e> collectionV;
        Iterator<T> it;
        Collection<e> collectionV2;
        Iterator<T> it2;
        boolean z10;
        c3050h.getClass();
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(type, "subType");
        Intrinsics.checkNotNullParameter(type2, "superType");
        boolean z11 = true;
        if (type == type2) {
            return true;
        }
        boolean z12 = false;
        if (state.b(type, type2)) {
            Intrinsics.checkNotNullParameter(type, "type");
            AbstractC3058p abstractC3058p = state.f32724e;
            e subType = state.d(abstractC3058p.a(type));
            Intrinsics.checkNotNullParameter(type2, "type");
            e superType = state.d(abstractC3058p.a(type2));
            l context = state.f32722c;
            Y subType2 = context.d0(subType);
            Y yT = context.T(superType);
            C3050h c3050h2 = f32803a;
            c3050h2.getClass();
            if (!context.Q(subType2) && !context.Q(yT)) {
                boolean zN0 = context.n0(subType2);
                boolean z13 = state.f32721b;
                if (zN0 && context.n0(yT)) {
                    boolValueOf = Boolean.valueOf((context.d(subType2) == context.d(yT) && ((context.P(subType2) || !context.P(yT)) && (!context.B(subType2) || context.B(yT)))) || z13);
                } else if (context.j0(subType2) || context.j0(yT)) {
                    boolValueOf = Boolean.valueOf(z13);
                } else {
                    b superType2 = context.J(yT);
                    e eVarR = superType2 != null ? context.R(superType2) : null;
                    if (superType2 == null || eVarR == null) {
                        p0VarD = context.d(yT);
                        if (context.G(p0VarD)) {
                            context.B(yT);
                            collectionV2 = context.v(p0VarD);
                            if (!(collectionV2 instanceof Collection) && collectionV2.isEmpty()) {
                                z10 = true;
                                break;
                            }
                            it2 = collectionV2.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    z10 = true;
                                    break;
                                }
                                if (!i(c3050h2, state, subType2, (e) it2.next())) {
                                    z10 = false;
                                    break;
                                }
                            }
                            boolValueOf = Boolean.valueOf(z10);
                        } else {
                            p0VarD2 = context.d(subType2);
                            if (subType2 instanceof b) {
                                kVarF = f(context, yT, subType2);
                                if (kVarF == null && context.q(kVarF, context.d(yT))) {
                                    boolValueOf = Boolean.TRUE;
                                } else {
                                    boolValueOf = null;
                                }
                            } else {
                                if (context.G(p0VarD2)) {
                                    collectionV = context.v(p0VarD2);
                                    if ((collectionV instanceof Collection) || !collectionV.isEmpty()) {
                                        it = collectionV.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                kVarF = f(context, yT, subType2);
                                                if (kVarF == null) {
                                                }
                                            } else if (!(((e) it.next()) instanceof b)) {
                                            }
                                        }
                                    } else {
                                        kVarF = f(context, yT, subType2);
                                        if (kVarF == null) {
                                        }
                                    }
                                }
                                boolValueOf = null;
                            }
                        }
                    } else {
                        if (context.B(yT)) {
                            eVarR = context.C(eVarR);
                        } else if (context.P(yT)) {
                            eVarR = context.O(eVarR);
                        }
                        Intrinsics.checkNotNullParameter(subType2, "subType");
                        Intrinsics.checkNotNullParameter(superType2, "superType");
                        int i10 = a.f32805b[TypeCheckerState.LowerCapturedTypePolicy.CHECK_SUBTYPE_AND_LOWER.ordinal()];
                        if (i10 != 1) {
                            if (i10 != 2) {
                                if (i10 != 3) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            } else if (i(c3050h2, state, subType2, eVarR)) {
                                boolValueOf = Boolean.TRUE;
                            }
                            p0VarD = context.d(yT);
                            if (context.G(p0VarD)) {
                                context.B(yT);
                                collectionV2 = context.v(p0VarD);
                                if (!(collectionV2 instanceof Collection)) {
                                    it2 = collectionV2.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            z10 = true;
                                            break;
                                        }
                                        if (!i(c3050h2, state, subType2, (e) it2.next())) {
                                            z10 = false;
                                            break;
                                        }
                                    }
                                } else {
                                    it2 = collectionV2.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            z10 = true;
                                            break;
                                        }
                                        if (!i(c3050h2, state, subType2, (e) it2.next())) {
                                            z10 = false;
                                            break;
                                        }
                                    }
                                }
                                boolValueOf = Boolean.valueOf(z10);
                            } else {
                                p0VarD2 = context.d(subType2);
                                if (subType2 instanceof b) {
                                    kVarF = f(context, yT, subType2);
                                    if (kVarF == null) {
                                        boolValueOf = null;
                                    } else {
                                        boolValueOf = null;
                                    }
                                } else {
                                    if (context.G(p0VarD2)) {
                                        collectionV = context.v(p0VarD2);
                                        if (collectionV instanceof Collection) {
                                            it = collectionV.iterator();
                                            while (true) {
                                                if (!it.hasNext()) {
                                                    kVarF = f(context, yT, subType2);
                                                    if (kVarF == null) {
                                                    }
                                                } else if (!(((e) it.next()) instanceof b)) {
                                                }
                                            }
                                        } else {
                                            it = collectionV.iterator();
                                            while (true) {
                                                if (!it.hasNext()) {
                                                    kVarF = f(context, yT, subType2);
                                                    if (kVarF == null) {
                                                    }
                                                } else if (!(((e) it.next()) instanceof b)) {
                                                }
                                            }
                                        }
                                    }
                                    boolValueOf = null;
                                }
                            }
                        } else {
                            boolValueOf = Boolean.valueOf(i(c3050h2, state, subType2, eVarR));
                        }
                    }
                }
            } else if (state.f32720a) {
                boolValueOf = Boolean.TRUE;
            } else if (!context.B(subType2) || context.B(yT)) {
                C3042d c3042d = C3042d.f32786a;
                Y a10 = context.r0(subType2);
                Y b10 = context.r0(yT);
                c3042d.getClass();
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(a10, "a");
                Intrinsics.checkNotNullParameter(b10, "b");
                boolValueOf = Boolean.valueOf(C3042d.b(context, a10, b10));
            } else {
                boolValueOf = Boolean.FALSE;
            }
            if (boolValueOf == null) {
                Intrinsics.checkNotNullParameter(subType, "subType");
                Intrinsics.checkNotNullParameter(superType, "superType");
                f subType3 = context.d0(subType);
                Y superType3 = context.T(superType);
                C3039c.f32750a.getClass();
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(subType3, "subType");
                Intrinsics.checkNotNullParameter(superType3, "superType");
                if (!context.B(superType3) && !context.P(subType3) && !context.b0(subType3) && ((!(subType3 instanceof b) || !context.e((b) subType3)) && !C3039c.a(state, subType3, TypeCheckerState.b.C0412b.f32729a))) {
                    if (!context.P(superType3) && !C3039c.a(state, superType3, TypeCheckerState.b.d.f32731a) && !context.o0(subType3)) {
                        p0 end = context.d(superType3);
                        Intrinsics.checkNotNullParameter(state, "state");
                        Intrinsics.checkNotNullParameter(subType3, "start");
                        Intrinsics.checkNotNullParameter(end, "end");
                        if (!C3039c.b(state, subType3, end)) {
                            state.c();
                            ArrayDeque<f> arrayDeque = state.f32726g;
                            Intrinsics.c(arrayDeque);
                            p220ne.l lVar = state.f32727h;
                            Intrinsics.c(lVar);
                            arrayDeque.push(subType3);
                            loop0: while (true) {
                                if (arrayDeque.isEmpty()) {
                                    state.a();
                                } else {
                                    f fVarPop = arrayDeque.pop();
                                    Intrinsics.c(fVarPop);
                                    if (lVar.add(fVarPop)) {
                                        TypeCheckerState.b bVar2 = context.B(fVarPop) ? TypeCheckerState.b.c.f32730a : TypeCheckerState.b.C0412b.f32729a;
                                        if (Intrinsics.a(bVar2, TypeCheckerState.b.c.f32730a)) {
                                            bVar2 = null;
                                        }
                                        if (bVar2 == null) {
                                            continue;
                                        } else {
                                            Iterator<e> it3 = context.v(context.d(fVarPop)).iterator();
                                            while (it3.hasNext()) {
                                                f fVarA = bVar2.a(state, it3.next());
                                                if (C3039c.b(state, fVarA, end)) {
                                                    state.a();
                                                    break loop0;
                                                }
                                                arrayDeque.add(fVarA);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (!context.l(subType3) && !context.l(superType3)) {
                    bool = null;
                } else if (a(context, subType3) && a(context, superType3)) {
                    bool = Boolean.TRUE;
                } else if (context.l(subType3)) {
                    if (b(context, state, subType3, superType3, false)) {
                        bool = Boolean.TRUE;
                    } else {
                        bool = null;
                    }
                } else if (context.l(superType3)) {
                    p0 p0VarD3 = context.d(subType3);
                    if (p0VarD3 instanceof d) {
                        Collection<e> collectionV3 = context.v(p0VarD3);
                        if (!(collectionV3 instanceof Collection) || !collectionV3.isEmpty()) {
                            Iterator<T> it4 = collectionV3.iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    Y yN = context.n((e) it4.next());
                                    if (yN == null || !context.l(yN)) {
                                    }
                                } else if (!b(context, state, superType3, subType3, true)) {
                                    bool = null;
                                }
                            }
                        } else if (!b(context, state, superType3, subType3, true)) {
                            bool = null;
                        }
                    } else if (!b(context, state, superType3, subType3, true)) {
                        bool = null;
                    }
                    bool = Boolean.TRUE;
                } else {
                    bool = null;
                }
                if (bool != null) {
                    boolean zBooleanValue = bool.booleanValue();
                    Intrinsics.checkNotNullParameter(subType3, "subType");
                    Intrinsics.checkNotNullParameter(superType3, "superType");
                    return zBooleanValue;
                }
                p0 superConstructor = context.d(superType3);
                if ((context.m0(context.d(subType3), superConstructor) && context.A(superConstructor) == 0) || context.m(context.d(superType3))) {
                    return true;
                }
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(subType3, "subType");
                Intrinsics.checkNotNullParameter(superConstructor, "superConstructor");
                if (context.o0(subType3)) {
                    listC = d(state, subType3, superConstructor);
                } else if (context.a(superConstructor) || context.t(superConstructor)) {
                    k<f> kVar = new k();
                    state.c();
                    ArrayDeque<f> arrayDeque2 = state.f32726g;
                    Intrinsics.c(arrayDeque2);
                    p220ne.l lVar2 = state.f32727h;
                    Intrinsics.c(lVar2);
                    arrayDeque2.push(subType3);
                    while (!arrayDeque2.isEmpty()) {
                        f fVarPop2 = arrayDeque2.pop();
                        Intrinsics.c(fVarPop2);
                        if (lVar2.add(fVarPop2)) {
                            if (context.o0(fVarPop2)) {
                                kVar.add(fVarPop2);
                                bVar = TypeCheckerState.b.c.f32730a;
                            } else {
                                bVar = TypeCheckerState.b.C0412b.f32729a;
                            }
                            if (Intrinsics.a(bVar, TypeCheckerState.b.c.f32730a)) {
                                bVar = null;
                            }
                            if (bVar != null) {
                                Iterator<e> it5 = context.v(context.d(fVarPop2)).iterator();
                                while (it5.hasNext()) {
                                    arrayDeque2.add(bVar.a(state, it5.next()));
                                }
                            }
                        }
                    }
                    state.a();
                    ArrayList arrayList = new ArrayList();
                    for (f fVar : kVar) {
                        Intrinsics.c(fVar);
                        u.q(d(state, fVar, superConstructor), arrayList);
                    }
                    listC = arrayList;
                } else {
                    listC = c(state, subType3, superConstructor);
                }
                if (listC.size() > 1 && (context instanceof n)) {
                }
                List<f> list = listC;
                int i11 = 10;
                ArrayList<f> arrayList2 = new ArrayList(q.m(list, 10));
                for (f fVar2 : list) {
                    Y yN2 = context.n(state.d(fVar2));
                    if (yN2 != null) {
                        fVar2 = yN2;
                    }
                    arrayList2.add(fVar2);
                }
                int size = arrayList2.size();
                if (size == 0) {
                    p0 p0VarD4 = context.d(subType3);
                    if (context.a(p0VarD4)) {
                        zS = context.s(p0VarD4);
                    } else if (!context.s(context.d(subType3))) {
                        state.c();
                        ArrayDeque<f> arrayDeque3 = state.f32726g;
                        Intrinsics.c(arrayDeque3);
                        p220ne.l lVar3 = state.f32727h;
                        Intrinsics.c(lVar3);
                        arrayDeque3.push(subType3);
                        while (!arrayDeque3.isEmpty()) {
                            f fVarPop3 = arrayDeque3.pop();
                            Intrinsics.c(fVarPop3);
                            if (lVar3.add(fVarPop3)) {
                                TypeCheckerState.b bVar3 = context.o0(fVarPop3) ? TypeCheckerState.b.c.f32730a : TypeCheckerState.b.C0412b.f32729a;
                                if (Intrinsics.a(bVar3, TypeCheckerState.b.c.f32730a)) {
                                    bVar3 = null;
                                }
                                if (bVar3 == null) {
                                    continue;
                                } else {
                                    Iterator<e> it6 = context.v(context.d(fVarPop3)).iterator();
                                    while (it6.hasNext()) {
                                        f fVarA2 = bVar3.a(state, it6.next());
                                        if (context.s(context.d(fVarA2))) {
                                            state.a();
                                        } else {
                                            arrayDeque3.add(fVarA2);
                                        }
                                    }
                                }
                            }
                        }
                        state.a();
                        return false;
                    }
                } else {
                    if (size == 1) {
                        return h(state, context.U((f) CollectionsKt.H(arrayList2)), superType3);
                    }
                    p125he.a aVar = new p125he.a(context.A(superConstructor));
                    int iA = context.A(superConstructor);
                    int i12 = 0;
                    boolean z14 = false;
                    while (i12 < iA) {
                        z14 = (z14 || context.K(context.h(superConstructor, i12)) != TypeVariance.OUT) ? z11 : z12;
                        if (!z14) {
                            ArrayList arrayList3 = new ArrayList(q.m(arrayList2, i11));
                            for (f fVar3 : arrayList2) {
                                i iVarP = context.p(fVar3, i12);
                                if (iVarP != null) {
                                    if (context.e0(iVarP) != TypeVariance.INV) {
                                        iVarP = null;
                                    }
                                    if (iVarP != null && (f0G0 = context.g0(iVarP)) != null) {
                                        arrayList3.add(f0G0);
                                    }
                                }
                                throw new IllegalStateException(("Incorrect type: " + fVar3 + ", subType: " + subType3 + ", superType: " + superType3).toString());
                            }
                            aVar.add(context.Y(context.V(arrayList3)));
                        }
                        i12++;
                        z11 = true;
                        z12 = false;
                        i11 = 10;
                    }
                    if (z14 || !h(state, aVar, superType3)) {
                        C3046f block = new C3046f(arrayList2, state, context, superType3);
                        Intrinsics.checkNotNullParameter(block, "block");
                        TypeCheckerState.a.C0411a c0411a = new TypeCheckerState.a.C0411a();
                        block.invoke(c0411a);
                        return c0411a.f32728a;
                    }
                }
                return true;
            }
            zS = boolValueOf.booleanValue();
            Intrinsics.checkNotNullParameter(subType, "subType");
            Intrinsics.checkNotNullParameter(superType, "superType");
            return zS;
        }
        return false;
    }

    public static boolean j(l lVar, e eVar, e eVar2, j jVar) {
        Y yF;
        e eVarN = lVar.n(eVar);
        if (!(eVarN instanceof b)) {
            return false;
        }
        b bVar = (b) eVarN;
        if (lVar.q0(bVar) || !lVar.f0(lVar.w(lVar.h0(bVar))) || lVar.N(bVar) != CaptureStatus.FOR_SUBTYPING) {
            return false;
        }
        p0 p0VarR = lVar.r(eVar2);
        p pVar = p0VarR instanceof p ? (p) p0VarR : null;
        return (pVar == null || (yF = lVar.F(pVar)) == null || !lVar.q(yF, jVar)) ? false : true;
    }
}
