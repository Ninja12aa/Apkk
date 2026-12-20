package p174kotlin.reflect.jvm.internal;

import Rd.d;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import p174kotlin.collections.q;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.KParameter;
import p174kotlin.reflect.j;
import p174kotlin.reflect.jvm.internal.calls.AnnotationConstructorCaller;
import p174kotlin.reflect.jvm.internal.calls.b;
import p174kotlin.reflect.jvm.internal.impl.descriptors.c;
import p174kotlin.reflect.jvm.internal.impl.descriptors.e;
import p347vd.i;
import p394yd.InterfaceC3369g;
import p394yd.f0;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2998f0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3002h0 f31452a;

    public C2998f0(C3002h0 c3002h0) {
        this.f31452a = c3002h0;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object objU;
        b<Constructor<?>> bVarB;
        b<Constructor<?>> c0390b;
        j<Object>[] jVarArr = C3002h0.f31463m;
        d1 d1Var = d1.f31445a;
        C3002h0 c3002h0 = this.f31452a;
        e eVarW = c3002h0.w();
        d1Var.getClass();
        AbstractC3074m abstractC3074mC = d1.c(eVarW);
        boolean z10 = abstractC3074mC instanceof AbstractC3074m.d;
        KDeclarationContainerImpl kDeclarationContainerImpl = c3002h0.f31464g;
        if (z10) {
            if (c3002h0.y()) {
                Class<?> clsK = kDeclarationContainerImpl.k();
                List<KParameter> parameters = c3002h0.getParameters();
                ArrayList arrayList = new ArrayList(q.m(parameters, 10));
                Iterator<T> it = parameters.iterator();
                while (it.hasNext()) {
                    String name = ((KParameter) it.next()).getName();
                    Intrinsics.c(name);
                    arrayList.add(name);
                }
                return new AnnotationConstructorCaller(clsK, arrayList, AnnotationConstructorCaller.CallMode.POSITIONAL_CALL, AnnotationConstructorCaller.Origin.KOTLIN, null, 16, null);
            }
            String desc = ((AbstractC3074m.d) abstractC3074mC).f32870a.f6624b;
            kDeclarationContainerImpl.getClass();
            Intrinsics.checkNotNullParameter(desc, "desc");
            objU = KDeclarationContainerImpl.E(kDeclarationContainerImpl.C(desc, false).f31328a, kDeclarationContainerImpl.k());
        } else if (abstractC3074mC instanceof AbstractC3074m.e) {
            e eVarW2 = c3002h0.w();
            InterfaceC3369g interfaceC3369gE = eVarW2.e();
            Intrinsics.checkNotNullExpressionValue(interfaceC3369gE, "getContainingDeclaration(...)");
            if (Td.j.d(interfaceC3369gE) && (eVarW2 instanceof c) && ((c) eVarW2).B()) {
                e eVarW3 = c3002h0.w();
                String str = ((AbstractC3074m.e) abstractC3074mC).f32872a.f6624b;
                List<f0> listH = c3002h0.w().h();
                Intrinsics.checkNotNullExpressionValue(listH, "getValueParameters(...)");
                return new kotlin.reflect.jvm.internal.calls.e.b(eVarW3, kDeclarationContainerImpl, str, listH);
            }
            d.b bVar = ((AbstractC3074m.e) abstractC3074mC).f32872a;
            objU = kDeclarationContainerImpl.u(bVar.f6623a, bVar.f6624b);
        } else if (abstractC3074mC instanceof AbstractC3074m.c) {
            objU = ((AbstractC3074m.c) abstractC3074mC).f32869a;
            Intrinsics.d(objU, "null cannot be cast to non-null type java.lang.reflect.Member");
        } else {
            if (!(abstractC3074mC instanceof AbstractC3074m.b)) {
                if (!(abstractC3074mC instanceof AbstractC3074m.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                Class<?> clsK2 = kDeclarationContainerImpl.k();
                List<Method> list = ((AbstractC3074m.a) abstractC3074mC).f32867a;
                List<Method> list2 = list;
                ArrayList arrayList2 = new ArrayList(q.m(list2, 10));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((Method) it2.next()).getName());
                }
                return new AnnotationConstructorCaller(clsK2, arrayList2, AnnotationConstructorCaller.CallMode.POSITIONAL_CALL, AnnotationConstructorCaller.Origin.JAVA, list);
            }
            objU = ((AbstractC3074m.b) abstractC3074mC).f32868a;
            Intrinsics.d(objU, "null cannot be cast to non-null type java.lang.reflect.Member");
        }
        if (objU instanceof Constructor) {
            bVarB = c3002h0.A((Constructor) objU, c3002h0.w(), false);
        } else {
            if (!(objU instanceof Method)) {
                throw new W0("Could not compute caller for function: " + c3002h0.w() + " (member = " + objU + ')');
            }
            Method method = (Method) objU;
            if (!Modifier.isStatic(method.getModifiers())) {
                c0390b = c3002h0.z() ? new b.h.a(method, i.a(c3002h0.f31466i, c3002h0.w())) : new b.h.e(method);
            } else if (c3002h0.w().getAnnotations().a(f1.f31453a) != null) {
                c0390b = c3002h0.z() ? new b.h.C0390b(method) : new b.h.f(method);
            } else {
                bVarB = c3002h0.B(method, false);
            }
            bVarB = c0390b;
        }
        return i.b(bVarB, c3002h0.w(), false);
    }
}
