package p174kotlin.reflect.jvm.internal;

import Rd.d;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p174kotlin.Unit;
import p174kotlin.collections.q;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.KParameter;
import p174kotlin.reflect.j;
import p174kotlin.reflect.jvm.internal.calls.AnnotationConstructorCaller;
import p174kotlin.reflect.jvm.internal.calls.b;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.descriptors.c;
import p174kotlin.reflect.jvm.internal.impl.descriptors.e;
import p252pe.f;
import p347vd.i;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3369g;
import p394yd.f0;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.g0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3000g0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3002h0 f31456a;

    public C3000g0(C3002h0 c3002h0) {
        this.f31456a = c3002h0;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x009d  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:45:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:82:0x0236  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x00f7 A[EDGE_INSN: B:91:0x00f7->B:43:0x00f7 BREAK  A[LOOP:0: B:29:0x00bb->B:92:0x00bb, LOOP_LABEL: LOOP:0: B:29:0x00bb->B:92:0x00bb], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:? A[LOOP:1: B:37:0x00e3->B:95:?, LOOP_END, SYNTHETIC] */
    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        GenericDeclaration genericDeclarationE;
        b<Constructor<?>> bVarB;
        e eVar;
        InterfaceC3369g interfaceC3369gE;
        Member memberB;
        f.a aVar;
        Object next;
        List<f0> list;
        Iterator<T> it;
        j<Object>[] jVarArr = C3002h0.f31463m;
        d1 d1Var = d1.f31445a;
        C3002h0 c3002h0 = this.f31456a;
        e eVarW = c3002h0.w();
        d1Var.getClass();
        AbstractC3074m abstractC3074mC = d1.c(eVarW);
        boolean z10 = abstractC3074mC instanceof AbstractC3074m.e;
        KDeclarationContainerImpl kDeclarationContainerImpl = c3002h0.f31464g;
        if (z10) {
            e eVarW2 = c3002h0.w();
            InterfaceC3369g interfaceC3369gE2 = eVarW2.e();
            Intrinsics.checkNotNullExpressionValue(interfaceC3369gE2, "getContainingDeclaration(...)");
            if (Td.j.d(interfaceC3369gE2) && (eVarW2 instanceof c) && ((c) eVarW2).B()) {
                throw new W0(c3002h0.w().e() + " cannot have default arguments");
            }
            e eVarW3 = c3002h0.w();
            List<f0> listH = eVarW3.h();
            Intrinsics.checkNotNullExpressionValue(listH, "getValueParameters(...)");
            List<f0> list2 = listH;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                interfaceC3369gE = eVarW3.e();
                Intrinsics.checkNotNullExpressionValue(interfaceC3369gE, "getContainingDeclaration(...)");
                if (Td.j.f(interfaceC3369gE)) {
                    memberB = c3002h0.t().b();
                    Intrinsics.c(memberB);
                    if (Modifier.isStatic(memberB.getModifiers())) {
                        aVar = new f.a(Wd.e.l(eVarW3, false));
                        loop0: while (true) {
                            if (aVar.hasNext()) {
                                next = null;
                                break;
                            }
                            next = aVar.next();
                            List<f0> listH2 = ((CallableMemberDescriptor) next).h();
                            Intrinsics.checkNotNullExpressionValue(listH2, "getValueParameters(...)");
                            list = listH2;
                            if (list instanceof Collection) {
                            }
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (((f0) it.next()).u0()) {
                                    break loop0;
                                    break loop0;
                                }
                            }
                        }
                        if (next instanceof e) {
                            eVar = (e) next;
                        } else {
                            eVar = null;
                        }
                    } else {
                        eVar = null;
                    }
                } else {
                    eVar = null;
                }
            } else {
                Iterator<T> it2 = list2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        interfaceC3369gE = eVarW3.e();
                        Intrinsics.checkNotNullExpressionValue(interfaceC3369gE, "getContainingDeclaration(...)");
                        if (Td.j.f(interfaceC3369gE)) {
                            memberB = c3002h0.t().b();
                            Intrinsics.c(memberB);
                            if (Modifier.isStatic(memberB.getModifiers())) {
                                aVar = new f.a(Wd.e.l(eVarW3, false));
                                loop0: while (true) {
                                    if (aVar.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = aVar.next();
                                    List<f0> listH3 = ((CallableMemberDescriptor) next).h();
                                    Intrinsics.checkNotNullExpressionValue(listH3, "getValueParameters(...)");
                                    list = listH3;
                                    if ((list instanceof Collection) || !list.isEmpty()) {
                                        it = list.iterator();
                                        while (it.hasNext()) {
                                            if (((f0) it.next()).u0()) {
                                                break loop0;
                                            }
                                        }
                                    }
                                }
                                if (next instanceof e) {
                                    eVar = (e) next;
                                }
                            }
                        }
                    } else if (((f0) it2.next()).u0()) {
                    }
                    eVar = null;
                }
            }
            if (eVar != null) {
                d1.f31445a.getClass();
                d.b bVar = ((AbstractC3074m.e) d1.c(eVar)).f32872a;
                genericDeclarationE = kDeclarationContainerImpl.t(bVar.f6623a, bVar.f6624b, true);
            } else {
                d.b bVar2 = ((AbstractC3074m.e) abstractC3074mC).f32872a;
                String str = bVar2.f6623a;
                Member memberB2 = c3002h0.t().b();
                Intrinsics.c(memberB2);
                genericDeclarationE = kDeclarationContainerImpl.t(str, bVar2.f6624b, !Modifier.isStatic(memberB2.getModifiers()));
            }
        } else if (abstractC3074mC instanceof AbstractC3074m.d) {
            if (c3002h0.y()) {
                Class<?> clsK = kDeclarationContainerImpl.k();
                List<KParameter> parameters = c3002h0.getParameters();
                ArrayList arrayList = new ArrayList(q.m(parameters, 10));
                Iterator<T> it3 = parameters.iterator();
                while (it3.hasNext()) {
                    String name = ((KParameter) it3.next()).getName();
                    Intrinsics.c(name);
                    arrayList.add(name);
                }
                return new AnnotationConstructorCaller(clsK, arrayList, AnnotationConstructorCaller.CallMode.CALL_BY_NAME, AnnotationConstructorCaller.Origin.KOTLIN, null, 16, null);
            }
            String desc = ((AbstractC3074m.d) abstractC3074mC).f32870a.f6624b;
            kDeclarationContainerImpl.getClass();
            Intrinsics.checkNotNullParameter(desc, "desc");
            Class<?> clsK2 = kDeclarationContainerImpl.k();
            ArrayList arrayList2 = new ArrayList();
            KDeclarationContainerImpl.s(arrayList2, kDeclarationContainerImpl.C(desc, false).f31328a, true);
            Unit unit = Unit.f31176a;
            genericDeclarationE = KDeclarationContainerImpl.E(arrayList2, clsK2);
        } else {
            if (abstractC3074mC instanceof AbstractC3074m.a) {
                Class<?> clsK3 = kDeclarationContainerImpl.k();
                List<Method> list3 = ((AbstractC3074m.a) abstractC3074mC).f32867a;
                List<Method> list4 = list3;
                ArrayList arrayList3 = new ArrayList(q.m(list4, 10));
                Iterator<T> it4 = list4.iterator();
                while (it4.hasNext()) {
                    arrayList3.add(((Method) it4.next()).getName());
                }
                return new AnnotationConstructorCaller(clsK3, arrayList3, AnnotationConstructorCaller.CallMode.CALL_BY_NAME, AnnotationConstructorCaller.Origin.JAVA, list3);
            }
            genericDeclarationE = null;
        }
        if (genericDeclarationE instanceof Constructor) {
            bVarB = c3002h0.A((Constructor) genericDeclarationE, c3002h0.w(), true);
        } else if (!(genericDeclarationE instanceof Method)) {
            bVarB = null;
        } else if (c3002h0.w().getAnnotations().a(f1.f31453a) != null) {
            InterfaceC3369g interfaceC3369gE3 = c3002h0.w().e();
            Intrinsics.d(interfaceC3369gE3, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            if (((InterfaceC3364b) interfaceC3369gE3).z()) {
                bVarB = c3002h0.B((Method) genericDeclarationE, c3002h0.t().c());
            } else {
                Method method = (Method) genericDeclarationE;
                bVarB = c3002h0.z() ? new b.h.C0390b(method) : new b.h.f(method);
            }
        } else {
            bVarB = c3002h0.B((Method) genericDeclarationE, c3002h0.t().c());
        }
        return bVarB != null ? i.b(bVarB, c3002h0.w(), true) : null;
    }
}
