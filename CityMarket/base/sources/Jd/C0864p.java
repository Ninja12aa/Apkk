package Jd;

import J5.w5;
import Nd.k0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p174kotlin.Pair;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import p394yd.AbstractC3377o;
import p394yd.InterfaceC3364b;

/* JADX INFO: renamed from: Jd.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0864p implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B f4020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Id.k f4021b;

    public C0864p(B b10, Id.k kVar) {
        this.f4020a = b10;
        this.f4021b = kVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r8v0, types: [Jd.B, Jd.W] */
    /* JADX WARN: Type inference failed for: r9v1, types: [Bd.k, Bd.x, java.lang.Object, kotlin.reflect.jvm.internal.impl.load.java.descriptors.b] */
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
    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z10;
        Id.k kVar;
        InterfaceC3364b interfaceC3364b;
        ?? EmptyList;
        ?? r10;
        Pair pair;
        k0 k0Var;
        ?? r11 = this.f4020a;
        Collection<Md.k> collectionM = r11.f3889o.m();
        ArrayList arrayList = new ArrayList(collectionM.size());
        Iterator<Md.k> it = collectionM.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            z10 = false;
            kVar = r11.f3939b;
            interfaceC3364b = r11.f3888n;
            if (!zHasNext) {
                break;
            }
            Md.k typeParameterOwner = it.next();
            Id.g gVarA = Id.h.a(kVar, typeParameterOwner);
            Id.d dVar = kVar.f3236a;
            p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.b containingDeclaration = p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.b.X0(interfaceC3364b, gVarA, false, dVar.f3211j.a(typeParameterOwner));
            Intrinsics.checkNotNullExpressionValue(containingDeclaration, "createJavaConstructor(...)");
            int size = interfaceC3364b.v().size();
            Intrinsics.checkNotNullParameter(kVar, "<this>");
            Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
            Intrinsics.checkNotNullParameter(typeParameterOwner, "typeParameterOwner");
            Id.k kVar2 = new Id.k(dVar, new Id.m(kVar, containingDeclaration, typeParameterOwner, size), kVar.f3238c);
            W.b bVarU = W.u(kVar2, containingDeclaration, typeParameterOwner.h());
            List<p394yd.Y> listV = interfaceC3364b.v();
            Intrinsics.checkNotNullExpressionValue(listV, "getDeclaredTypeParameters(...)");
            List<p394yd.Y> list = listV;
            ArrayList typeParameters = typeParameterOwner.getTypeParameters();
            ArrayList arrayList2 = new ArrayList(p174kotlin.collections.q.m(typeParameters, 10));
            Iterator it2 = typeParameters.iterator();
            while (it2.hasNext()) {
                p394yd.Y yA = kVar2.f3237b.a((Md.x) it2.next());
                Intrinsics.c(yA);
                arrayList2.add(yA);
            }
            containingDeclaration.W0(bVarU.f3956a, p174kotlin.reflect.jvm.internal.impl.load.java.O.a(typeParameterOwner.getVisibility()), CollectionsKt.V(arrayList2, list));
            containingDeclaration.Q0(false);
            containingDeclaration.R0(bVarU.f3957b);
            containingDeclaration.S0(interfaceC3364b.u());
            ((Hd.k.a) kVar2.f3236a.f3208g).getClass();
            arrayList.add(containingDeclaration);
        }
        Md.g gVar = r11.f3889o;
        boolean zR = gVar.r();
        Id.k kVar3 = this.f4021b;
        if (zR) {
            p409zd.g.f38359k3.getClass();
            p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.b bVarX0 = p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.b.X0(interfaceC3364b, zd.g.a.f38361b, true, kVar.f3236a.f3211j.a(gVar));
            Intrinsics.checkNotNullExpressionValue(bVarX0, "createJavaConstructor(...)");
            ArrayList arrayListO = gVar.o();
            ArrayList arrayList3 = new ArrayList(arrayListO.size());
            Kd.a aVarG = w5.g(TypeUsage.COMMON, false, false, null, 6);
            Iterator it3 = arrayListO.iterator();
            int i10 = 0;
            while (it3.hasNext()) {
                Md.v vVar = (Md.v) it3.next();
                p174kotlin.reflect.jvm.internal.impl.types.P pD = kVar.f3239d.d(vVar.getType(), aVarG);
                p409zd.g.f38359k3.getClass();
                arrayList3.add(new Bd.Y(bVarX0, null, i10, zd.g.a.f38361b, vVar.getName(), pD, false, false, false, null, kVar.f3236a.f3211j.a(vVar)));
                i10++;
                it3 = it3;
                z10 = false;
            }
            bVarX0.R0(z10);
            AbstractC3377o PROTECTED_AND_PACKAGE = interfaceC3364b.getVisibility();
            Intrinsics.checkNotNullExpressionValue(PROTECTED_AND_PACKAGE, "getVisibility(...)");
            if (Intrinsics.a(PROTECTED_AND_PACKAGE, p174kotlin.reflect.jvm.internal.impl.load.java.v.f31698b)) {
                PROTECTED_AND_PACKAGE = p174kotlin.reflect.jvm.internal.impl.load.java.v.f31699c;
                Intrinsics.checkNotNullExpressionValue(PROTECTED_AND_PACKAGE, "PROTECTED_AND_PACKAGE");
            }
            bVarX0.V0(arrayList3, PROTECTED_AND_PACKAGE);
            bVarX0.Q0(false);
            bVarX0.S0(interfaceC3364b.u());
            String strA = p174kotlin.reflect.jvm.internal.impl.load.kotlin.C.a(bVarX0, 2);
            if (arrayList.isEmpty()) {
                arrayList.add(bVarX0);
                ((Hd.k.a) kVar3.f3236a.f3208g).getClass();
                break;
            }
            Iterator it4 = arrayList.iterator();
            do {
                if (!it4.hasNext()) {
                    arrayList.add(bVarX0);
                    ((Hd.k.a) kVar3.f3236a.f3208g).getClass();
                    break;
                }
            } while (!Intrinsics.a(p174kotlin.reflect.jvm.internal.impl.load.kotlin.C.a((p174kotlin.reflect.jvm.internal.impl.descriptors.b) it4.next(), 2), strA));
        }
        kVar3.f3236a.f3225x.g(interfaceC3364b, arrayList, kVar3);
        k0 k0Var2 = kVar3.f3236a.f3219r;
        boolean zIsEmpty = arrayList.isEmpty();
        k0 k0Var3 = k0Var2;
        List listH = arrayList;
        if (zIsEmpty) {
            boolean zP = gVar.p();
            gVar.B();
            if (zP) {
                p409zd.g.f38359k3.getClass();
                ?? X10 = p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.b.X0(interfaceC3364b, zd.g.a.f38361b, true, kVar.f3236a.f3211j.a(gVar));
                Intrinsics.checkNotNullExpressionValue(X10, "createJavaConstructor(...)");
                if (zP) {
                    Collection<Md.q> collectionG = gVar.G();
                    EmptyList = new ArrayList(collectionG.size());
                    Kd.a aVarG2 = w5.g(TypeUsage.COMMON, true, false, null, 6);
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj : collectionG) {
                        if (Intrinsics.a(((Md.q) obj).getName(), p174kotlin.reflect.jvm.internal.impl.load.java.F.f31593b)) {
                            arrayList4.add(obj);
                        } else {
                            arrayList5.add(obj);
                        }
                    }
                    Pair pair2 = new Pair(arrayList4, arrayList5);
                    List list2 = (List) pair2.f31174a;
                    List<Md.q> list3 = (List) pair2.f31175b;
                    list2.size();
                    Md.q qVar = (Md.q) CollectionsKt.firstOrNull(list2);
                    Kd.c cVar = kVar.f3239d;
                    if (qVar != null) {
                        Md.w wVarC = qVar.c();
                        if (wVarC instanceof Md.f) {
                            Md.f fVar = (Md.f) wVarC;
                            pair = new Pair(cVar.c(fVar, aVarG2, true), cVar.d(fVar.E(), aVarG2));
                        } else {
                            pair = new Pair(cVar.d(wVarC, aVarG2), null);
                        }
                        r11.v(EmptyList, X10, 0, qVar, (p174kotlin.reflect.jvm.internal.impl.types.P) pair.f31174a, (p174kotlin.reflect.jvm.internal.impl.types.P) pair.f31175b);
                    }
                    int i11 = qVar != null ? 1 : 0;
                    int i12 = 0;
                    for (Md.q qVar2 : list3) {
                        Kd.c cVar2 = cVar;
                        r11.v(EmptyList, X10, i12 + i11, qVar2, cVar2.d(qVar2.c(), aVarG2), null);
                        i12++;
                        cVar = cVar2;
                    }
                } else {
                    k0Var2 = k0Var2;
                    EmptyList = Collections.emptyList();
                }
                X10.R0(false);
                AbstractC3377o PROTECTED_AND_PACKAGE2 = interfaceC3364b.getVisibility();
                Intrinsics.checkNotNullExpressionValue(PROTECTED_AND_PACKAGE2, "getVisibility(...)");
                if (Intrinsics.a(PROTECTED_AND_PACKAGE2, p174kotlin.reflect.jvm.internal.impl.load.java.v.f31698b)) {
                    PROTECTED_AND_PACKAGE2 = p174kotlin.reflect.jvm.internal.impl.load.java.v.f31699c;
                    Intrinsics.checkNotNullExpressionValue(PROTECTED_AND_PACKAGE2, "PROTECTED_AND_PACKAGE");
                }
                X10.V0(EmptyList, PROTECTED_AND_PACKAGE2);
                X10.Q0(true);
                X10.S0(interfaceC3364b.u());
                ((Hd.k.a) kVar.f3236a.f3208g).getClass();
                r10 = X10;
                k0Var = k0Var2;
            } else {
                k0Var = k0Var2;
                r10 = 0;
            }
            k0Var3 = k0Var;
            listH = p174kotlin.collections.p.h(r10);
        }
        return CollectionsKt.i0(k0Var3.c(kVar3, listH));
    }
}
