package Kd;

import Ed.H;
import Id.k;
import Id.p;
import J5.w5;
import Md.A;
import Md.j;
import Md.u;
import Md.w;
import Md.x;
import Zd.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.IndexedValue;
import p174kotlin.collections.IndexingIterable;
import p174kotlin.collections.IndexingIterator;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import p174kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import p174kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeFlexibility;
import p174kotlin.reflect.jvm.internal.impl.load.java.y;
import p174kotlin.reflect.jvm.internal.impl.types.C3063v;
import p174kotlin.reflect.jvm.internal.impl.types.D0;
import p174kotlin.reflect.jvm.internal.impl.types.F0;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.T;
import p174kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import p174kotlin.reflect.jvm.internal.impl.types.V;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p174kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import p174kotlin.reflect.jvm.internal.impl.types.o0;
import p174kotlin.reflect.jvm.internal.impl.types.p0;
import p174kotlin.reflect.jvm.internal.impl.types.v0;
import p174kotlin.reflect.jvm.internal.impl.types.w0;
import p174kotlin.reflect.jvm.internal.impl.types.x0;
import p174kotlin.reflect.jvm.internal.impl.types.y0;
import p378xd.o;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;
import p409zd.n;

/* JADX INFO: compiled from: JavaTypeResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final k f4407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p f4408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final e f4409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final v0 f4410d;

    /* JADX WARN: Multi-variable type inference failed */
    public c(@NotNull k c10, @NotNull p typeParameterResolver) {
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(typeParameterResolver, "typeParameterResolver");
        this.f4407a = c10;
        this.f4408b = typeParameterResolver;
        e eVar = new e();
        this.f4409c = eVar;
        this.f4410d = new v0(eVar, null, 2, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:102:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:105:0x0229  */
    /* JADX WARN: Code duplicated, block: B:107:0x0237  */
    /* JADX WARN: Code duplicated, block: B:110:0x024c A[LOOP:1: B:108:0x0246->B:110:0x024c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:113:0x0274  */
    /* JADX WARN: Code duplicated, block: B:116:0x0294  */
    /* JADX WARN: Code duplicated, block: B:118:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:120:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:121:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:128:0x02db  */
    /* JADX WARN: Code duplicated, block: B:149:0x037b  */
    /* JADX WARN: Code duplicated, block: B:163:0x0394 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0120  */
    /* JADX WARN: Code duplicated, block: B:66:0x0166 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x0167  */
    /* JADX WARN: Code duplicated, block: B:69:0x016c  */
    /* JADX WARN: Code duplicated, block: B:70:0x016e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0176  */
    /* JADX WARN: Code duplicated, block: B:77:0x017a  */
    /* JADX WARN: Code duplicated, block: B:78:0x017f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0199  */
    /* JADX WARN: Code duplicated, block: B:90:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:93:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:96:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:99:0x01d4  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v25, types: [kotlin.reflect.jvm.internal.impl.types.checker.g] */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r15v6, types: [Zc.l, java.lang.Object] */
    public final Y a(j jVar, a aVar, Y y10) {
        o0 o0VarA;
        p0 p0Var;
        p0 p0VarK;
        boolean z10;
        boolean z11;
        boolean z12;
        p0 p0VarM0;
        List<p394yd.Y> parameters;
        ArrayList arrayList;
        Iterator it;
        IndexingIterator indexingIterator;
        w wVar;
        p394yd.Y y11;
        a aVarG;
        List<p394yd.Y> list;
        Iterator it2;
        x0 y0Var;
        A wildcardType;
        H hL;
        Variance variance;
        Object next;
        List listI0;
        ?? r10;
        ArrayList arrayList2;
        Iterator it3;
        List list2;
        ArrayList arrayList3;
        w0 w0VarA;
        List<p394yd.Y> parameters2;
        InterfaceC3364b readOnly;
        Variance varianceO;
        a aVar2 = aVar;
        if (y10 == null || (o0VarA = y10.L0()) == null) {
            Id.g gVar = new Id.g(this.f4407a, jVar, false, 4, null);
            Intrinsics.checkNotNullParameter(gVar, "<this>");
            o0VarA = C3063v.f32841a.a(gVar);
        }
        o0 o0Var = o0VarA;
        Md.i iVarJ = jVar.j();
        p0 p0Var2 = null;
        if (iVarJ == null) {
            b(jVar);
            throw null;
        }
        boolean z13 = iVarJ instanceof Md.g;
        TypeUsage typeUsage = aVar2.f4396d;
        JavaTypeFlexibility javaTypeFlexibility = aVar2.f4397e;
        boolean z14 = aVar2.f4399g;
        k kVar = this.f4407a;
        if (!z13) {
            if (!(iVarJ instanceof x)) {
                throw new IllegalStateException("Unknown classifier kind: " + iVarJ);
            }
            p394yd.Y yA = this.f4408b.a((x) iVarJ);
            if (yA != null) {
                p0VarK = yA.k();
            } else {
                p0Var = null;
            }
            if (p0Var == null) {
                return null;
            }
            z10 = true;
            if (javaTypeFlexibility == JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND) {
                z12 = false;
            } else {
                if (!z14 || typeUsage == TypeUsage.SUPERTYPE) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                z12 = z11;
            }
            if (y10 != null) {
                p0VarM0 = y10.M0();
            } else {
                p0VarM0 = null;
            }
            if (!Intrinsics.a(p0VarM0, p0Var) && !jVar.s() && z12) {
                return y10.Q0(true);
            }
            if (!jVar.s()) {
                if (jVar.z().isEmpty()) {
                    parameters2 = p0Var.getParameters();
                    Intrinsics.checkNotNullExpressionValue(parameters2, "getParameters(...)");
                    if (parameters2.isEmpty()) {
                        z10 = false;
                    }
                } else {
                    z10 = false;
                }
            }
            parameters = p0Var.getParameters();
            Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
            if (z10) {
                List<p394yd.Y> list3 = parameters;
                arrayList3 = new ArrayList(q.m(list3, 10));
                for (p394yd.Y y12 : list3) {
                    if (p141ie.d.g(y12, p0Var2, aVar2.f4400h)) {
                        w0VarA = D0.m(y12, aVar2);
                    } else {
                        w0VarA = this.f4409c.a(y12, a.e(aVar, null, jVar.s(), null, null, 59), this.f4410d, new V(kVar.f3236a.f3202a, new b(this, y12, aVar, p0Var, jVar)));
                    }
                    arrayList3.add(w0VarA);
                    aVar2 = aVar;
                    kVar = kVar;
                    p0Var2 = null;
                }
                r10 = p0Var2;
                list2 = arrayList3;
            } else {
                if (parameters.size() != jVar.z().size()) {
                    IndexingIterable indexingIterableM0 = CollectionsKt.m0(jVar.z());
                    arrayList = new ArrayList(q.m(indexingIterableM0, 10));
                    it = indexingIterableM0.iterator();
                    while (true) {
                        indexingIterator = (IndexingIterator) it;
                        if (indexingIterator.f31180a.hasNext()) {
                            listI0 = CollectionsKt.i0(arrayList);
                            break;
                        }
                        IndexedValue indexedValue = (IndexedValue) indexingIterator.next();
                        wVar = (w) indexedValue.f31183b;
                        parameters.size();
                        y11 = parameters.get(indexedValue.f31182a);
                        aVarG = w5.g(TypeUsage.COMMON, false, false, null, 7);
                        Intrinsics.c(y11);
                        if (wVar instanceof A) {
                            wildcardType = (A) wVar;
                            hL = wildcardType.l();
                            if (wildcardType.C()) {
                                variance = Variance.OUT_VARIANCE;
                            } else {
                                variance = Variance.IN_VARIANCE;
                            }
                            if (hL == null && (y11.o() == Variance.INVARIANT || variance == y11.o())) {
                                k c10 = this.f4407a;
                                Intrinsics.checkNotNullParameter(c10, "c");
                                Intrinsics.checkNotNullParameter(wildcardType, "wildcardType");
                                if (wildcardType.l() == null) {
                                    throw new IllegalArgumentException("Nullability annotations on unbounded wildcards aren't supported");
                                }
                                Iterator<p409zd.c> it4 = new Id.g(c10, wildcardType, false, 4, null).iterator();
                                while (true) {
                                    pe.e.a aVar3 = (pe.e.a) it4;
                                    if (!aVar3.hasNext()) {
                                        list = parameters;
                                        it2 = it;
                                        next = null;
                                        break;
                                    }
                                    next = aVar3.next();
                                    p409zd.c cVar = (p409zd.c) next;
                                    p174kotlin.reflect.jvm.internal.impl.name.c[] cVarArr = y.f31703b;
                                    int length = cVarArr.length;
                                    int i10 = 0;
                                    while (i10 < length) {
                                        list = parameters;
                                        it2 = it;
                                        if (Intrinsics.a(cVar.d(), cVarArr[i10])) {
                                            break;
                                        }
                                        i10++;
                                        it = it2;
                                        parameters = list;
                                    }
                                }
                                p409zd.c cVar2 = (p409zd.c) next;
                                P pD = d(hL, w5.g(TypeUsage.COMMON, false, false, null, 7));
                                if (cVar2 != null) {
                                    zd.g.a aVar4 = p409zd.g.f38359k3;
                                    ArrayList arrayListU = CollectionsKt.U(pD.getAnnotations(), cVar2);
                                    aVar4.getClass();
                                    pD = p141ie.d.k(pD, zd.g.a.a(arrayListU));
                                }
                                y0Var = p141ie.d.c(pD, variance, y11);
                            } else {
                                list = parameters;
                                it2 = it;
                                y0Var = D0.m(y11, aVarG);
                                Intrinsics.checkNotNullExpressionValue(y0Var, "makeStarProjection(...)");
                            }
                        } else {
                            list = parameters;
                            it2 = it;
                            y0Var = new y0(Variance.INVARIANT, d(wVar, aVarG));
                        }
                        arrayList.add(y0Var);
                        it = it2;
                        parameters = list;
                    }
                } else {
                    List<p394yd.Y> list4 = parameters;
                    arrayList2 = new ArrayList(q.m(list4, 10));
                    it3 = list4.iterator();
                    while (it3.hasNext()) {
                        arrayList2.add(new y0(p093fe.i.c(ErrorTypeKind.MISSED_TYPE_ARGUMENT_FOR_TYPE_PARAMETER, ((p394yd.Y) it3.next()).getName().c())));
                    }
                    listI0 = CollectionsKt.i0(arrayList2);
                }
                r10 = 0;
                list2 = listI0;
            }
            return T.e(o0Var, p0Var, list2, z12, r10);
        }
        Md.g gVar2 = (Md.g) iVarJ;
        p174kotlin.reflect.jvm.internal.impl.name.c cVarD = gVar2.d();
        if (cVarD == null) {
            throw new AssertionError("Class type should have a FQ name: " + iVarJ);
        }
        if (z14 && cVarD.equals(d.f4411a)) {
            o types = kVar.f3236a.f3217p;
            types.getClass();
            p174kotlin.reflect.j<Object> property = o.f37440e[0];
            o.a aVar5 = types.f37443c;
            aVar5.getClass();
            Intrinsics.checkNotNullParameter(types, "types");
            Intrinsics.checkNotNullParameter(property, "property");
            p174kotlin.reflect.jvm.internal.impl.name.f fVarJ = p174kotlin.reflect.jvm.internal.impl.name.f.j(p189le.a.a(property.getF31306h()));
            Intrinsics.checkNotNullExpressionValue(fVarJ, "identifier(...)");
            InterfaceC3366d interfaceC3366dF = ((l) types.f37442b.getValue()).f(fVarJ, NoLookupLocation.FROM_REFLECTION);
            readOnly = interfaceC3366dF instanceof InterfaceC3364b ? (InterfaceC3364b) interfaceC3366dF : null;
            if (readOnly == null) {
                readOnly = types.f37441a.a(new p174kotlin.reflect.jvm.internal.impl.name.b(p378xd.p.f37453i, fVarJ), C2979o.c(Integer.valueOf(aVar5.f37444a)));
            }
        } else {
            readOnly = p174kotlin.reflect.jvm.internal.impl.builtins.jvm.d.c(p174kotlin.reflect.jvm.internal.impl.builtins.jvm.d.f31536a, cVarD, kVar.f3236a.f3216o.p());
            if (readOnly == null) {
                readOnly = null;
            } else {
                Intrinsics.checkNotNullParameter(readOnly, "readOnly");
                p174kotlin.reflect.jvm.internal.impl.builtins.jvm.c cVar3 = p174kotlin.reflect.jvm.internal.impl.builtins.jvm.c.f31518a;
                p174kotlin.reflect.jvm.internal.impl.name.d dVarG = Td.i.g(readOnly);
                cVar3.getClass();
                if (p174kotlin.reflect.jvm.internal.impl.builtins.jvm.c.f31529l.containsKey(dVarG)) {
                    if (javaTypeFlexibility == JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND || typeUsage == TypeUsage.SUPERTYPE) {
                        readOnly = p174kotlin.reflect.jvm.internal.impl.builtins.jvm.d.a(readOnly);
                    } else {
                        w wVar2 = (w) CollectionsKt.Q(jVar.z());
                        A a10 = wVar2 instanceof A ? (A) wVar2 : null;
                        if (a10 != null && a10.l() != null && !a10.C()) {
                            List<p394yd.Y> parameters3 = p174kotlin.reflect.jvm.internal.impl.builtins.jvm.d.a(readOnly).k().getParameters();
                            Intrinsics.checkNotNullExpressionValue(parameters3, "getParameters(...)");
                            p394yd.Y y13 = (p394yd.Y) CollectionsKt.Q(parameters3);
                            if (y13 != null && (varianceO = y13.o()) != null && varianceO != Variance.OUT_VARIANCE) {
                                readOnly = p174kotlin.reflect.jvm.internal.impl.builtins.jvm.d.a(readOnly);
                            }
                        }
                    }
                }
            }
        }
        if (readOnly == null) {
            readOnly = kVar.f3236a.f3212k.a(gVar2);
        }
        if (readOnly == null || (p0VarK = readOnly.k()) == null) {
            b(jVar);
            throw null;
        }
        p0Var = p0VarK;
        if (p0Var == null) {
            return null;
        }
        z10 = true;
        if (javaTypeFlexibility == JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND) {
            z12 = false;
        } else {
            if (z14) {
                z11 = false;
            } else {
                z11 = false;
            }
            z12 = z11;
        }
        if (y10 != null) {
            p0VarM0 = y10.M0();
        } else {
            p0VarM0 = null;
        }
        if (!Intrinsics.a(p0VarM0, p0Var)) {
        }
        if (!jVar.s()) {
            if (jVar.z().isEmpty()) {
                parameters2 = p0Var.getParameters();
                Intrinsics.checkNotNullExpressionValue(parameters2, "getParameters(...)");
                if (parameters2.isEmpty()) {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
        }
        parameters = p0Var.getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
        if (z10) {
            List<p394yd.Y> list5 = parameters;
            arrayList3 = new ArrayList(q.m(list5, 10));
            while (r14.hasNext()) {
                if (p141ie.d.g(y12, p0Var2, aVar2.f4400h)) {
                    w0VarA = D0.m(y12, aVar2);
                } else {
                    w0VarA = this.f4409c.a(y12, a.e(aVar, null, jVar.s(), null, null, 59), this.f4410d, new V(kVar.f3236a.f3202a, new b(this, y12, aVar, p0Var, jVar)));
                }
                arrayList3.add(w0VarA);
                aVar2 = aVar;
                kVar = kVar;
                p0Var2 = null;
            }
            r10 = p0Var2;
            list2 = arrayList3;
        } else {
            if (parameters.size() != jVar.z().size()) {
                IndexingIterable indexingIterableM1 = CollectionsKt.m0(jVar.z());
                arrayList = new ArrayList(q.m(indexingIterableM1, 10));
                it = indexingIterableM1.iterator();
                while (true) {
                    indexingIterator = (IndexingIterator) it;
                    if (indexingIterator.f31180a.hasNext()) {
                        listI0 = CollectionsKt.i0(arrayList);
                        break;
                    }
                    IndexedValue indexedValue2 = (IndexedValue) indexingIterator.next();
                    wVar = (w) indexedValue2.f31183b;
                    parameters.size();
                    y11 = parameters.get(indexedValue2.f31182a);
                    aVarG = w5.g(TypeUsage.COMMON, false, false, null, 7);
                    Intrinsics.c(y11);
                    if (wVar instanceof A) {
                        wildcardType = (A) wVar;
                        hL = wildcardType.l();
                        if (wildcardType.C()) {
                            variance = Variance.OUT_VARIANCE;
                        } else {
                            variance = Variance.IN_VARIANCE;
                        }
                        if (hL == null) {
                            list = parameters;
                            it2 = it;
                            y0Var = D0.m(y11, aVarG);
                            Intrinsics.checkNotNullExpressionValue(y0Var, "makeStarProjection(...)");
                        } else {
                            list = parameters;
                            it2 = it;
                            y0Var = D0.m(y11, aVarG);
                            Intrinsics.checkNotNullExpressionValue(y0Var, "makeStarProjection(...)");
                        }
                    } else {
                        list = parameters;
                        it2 = it;
                        y0Var = new y0(Variance.INVARIANT, d(wVar, aVarG));
                    }
                    arrayList.add(y0Var);
                    it = it2;
                    parameters = list;
                }
            } else {
                List<p394yd.Y> list6 = parameters;
                arrayList2 = new ArrayList(q.m(list6, 10));
                it3 = list6.iterator();
                while (it3.hasNext()) {
                    arrayList2.add(new y0(p093fe.i.c(ErrorTypeKind.MISSED_TYPE_ARGUMENT_FOR_TYPE_PARAMETER, ((p394yd.Y) it3.next()).getName().c())));
                }
                listI0 = CollectionsKt.i0(arrayList2);
            }
            r10 = 0;
            list2 = listI0;
        }
        return T.e(o0Var, p0Var, list2, z12, r10);
    }

    public final p0 b(j jVar) {
        kotlin.reflect.jvm.internal.impl.name.b.a aVar = p174kotlin.reflect.jvm.internal.impl.name.b.f32384d;
        jVar.t();
        throw null;
    }

    @NotNull
    public final F0 c(@NotNull Md.f arrayType, @NotNull a attr, boolean z10) {
        Intrinsics.checkNotNullParameter(arrayType, "arrayType");
        Intrinsics.checkNotNullParameter(attr, "attr");
        w wVarE = arrayType.E();
        u uVar = wVarE instanceof u ? (u) wVarE : null;
        PrimitiveType type = uVar != null ? uVar.getType() : null;
        k kVar = this.f4407a;
        Id.g gVar = new Id.g(kVar, arrayType, true);
        boolean z11 = attr.f4399g;
        if (type != null) {
            Y yR = kVar.f3236a.f3216o.p().r(type);
            Intrinsics.c(yR);
            P pK = p141ie.d.k(yR, new n(yR.getAnnotations(), gVar));
            Intrinsics.d(pK, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
            Y y10 = (Y) pK;
            return z11 ? y10 : T.b(y10, y10.Q0(true));
        }
        P pD = d(wVarE, w5.g(TypeUsage.COMMON, z11, false, null, 6));
        if (z11) {
            Y yH = kVar.f3236a.f3216o.p().h(z10 ? Variance.OUT_VARIANCE : Variance.INVARIANT, pD, gVar);
            Intrinsics.checkNotNullExpressionValue(yH, "getArrayType(...)");
            return yH;
        }
        Y yH2 = kVar.f3236a.f3216o.p().h(Variance.INVARIANT, pD, gVar);
        Intrinsics.checkNotNullExpressionValue(yH2, "getArrayType(...)");
        return T.b(yH2, kVar.f3236a.f3216o.p().h(Variance.OUT_VARIANCE, pD, gVar).Q0(true));
    }

    @NotNull
    public final P d(@Nullable w wVar, @NotNull a attr) {
        P pD;
        Y yA;
        Intrinsics.checkNotNullParameter(attr, "attr");
        boolean z10 = wVar instanceof u;
        k kVar = this.f4407a;
        if (z10) {
            PrimitiveType type = ((u) wVar).getType();
            Y yT = type != null ? kVar.f3236a.f3216o.p().t(type) : kVar.f3236a.f3216o.p().x();
            Intrinsics.c(yT);
            return yT;
        }
        boolean z11 = false;
        if (wVar instanceof j) {
            j jVar = (j) wVar;
            if (!attr.f4399g) {
                if (attr.f4396d != TypeUsage.SUPERTYPE) {
                    z11 = true;
                }
            }
            boolean zS = jVar.s();
            if (!zS && !z11) {
                Y yA2 = a(jVar, attr, null);
                if (yA2 == null) {
                    yA2 = p093fe.i.c(ErrorTypeKind.UNRESOLVED_JAVA_CLASS, jVar.k());
                }
                return yA2;
            }
            Y yA3 = a(jVar, attr.f(JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND), null);
            if (yA3 != null && (yA = a(jVar, attr.f(JavaTypeFlexibility.FLEXIBLE_UPPER_BOUND), yA3)) != null) {
                return zS ? new i(yA3, yA) : T.b(yA3, yA);
            }
            return p093fe.i.c(ErrorTypeKind.UNRESOLVED_JAVA_CLASS, jVar.k());
        }
        if (wVar instanceof Md.f) {
            return c((Md.f) wVar, attr, false);
        }
        if (wVar instanceof A) {
            H hL = ((A) wVar).l();
            if (hL != null && (pD = d(hL, attr)) != null) {
                return pD;
            }
            Y yN = kVar.f3236a.f3216o.p().n();
            Intrinsics.checkNotNullExpressionValue(yN, "getDefaultBound(...)");
            return yN;
        }
        if (wVar == null) {
            Y yN2 = kVar.f3236a.f3216o.p().n();
            Intrinsics.checkNotNullExpressionValue(yN2, "getDefaultBound(...)");
            return yN2;
        }
        throw new UnsupportedOperationException("Unsupported type: " + wVar);
    }
}
