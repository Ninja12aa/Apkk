package p174kotlin.reflect.jvm.internal;

import Qd.c;
import Rd.h;
import Td.j;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p078ee.F;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.calls.a;
import p174kotlin.reflect.jvm.internal.calls.b;
import p174kotlin.reflect.jvm.internal.calls.d;
import p174kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import p174kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import p174kotlin.reflect.jvm.internal.impl.types.D0;
import p347vd.i;
import p394yd.C3376n;
import p394yd.InterfaceC3369g;
import p394yd.M;

/* JADX INFO: compiled from: KPropertyImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class N0 {
    /* JADX WARN: Code duplicated, block: B:12:0x003d  */
    /* JADX WARN: Type inference failed for: r0v33, types: [Zc.l, java.lang.Object] */
    public static final a a(I0.a aVar, boolean z10) {
        AbstractC3074m.e eVar;
        Method method;
        a aVar2;
        JvmProtoBuf.c cVar;
        a cVar2;
        KDeclarationContainerImpl.f31323a.getClass();
        if (KDeclarationContainerImpl.f31325c.c(aVar.B().f31307i)) {
            return d.f31428a;
        }
        d1 d1Var = d1.f31445a;
        M mW = aVar.B().w();
        d1Var.getClass();
        AbstractC3078o abstractC3078oB = d1.b(mW);
        if (abstractC3078oB instanceof AbstractC3078o.c) {
            AbstractC3078o.c cVar3 = (AbstractC3078o.c) abstractC3078oB;
            Method methodU = null;
            JvmProtoBuf.d dVar = cVar3.f32884c;
            if (z10) {
                if ((dVar.f32340b & 4) == 4) {
                    cVar = dVar.f32343e;
                } else {
                    cVar = null;
                }
            } else if ((dVar.f32340b & 8) == 8) {
                cVar = dVar.f32344f;
            } else {
                cVar = null;
            }
            if (cVar != null) {
                KDeclarationContainerImpl kDeclarationContainerImpl = aVar.B().f31305g;
                int i10 = cVar.f32330c;
                c cVar4 = cVar3.f32885d;
                methodU = kDeclarationContainerImpl.u(cVar4.getString(i10), cVar4.getString(cVar.f32331d));
            }
            if (methodU != null) {
                if (!Modifier.isStatic(methodU.getModifiers())) {
                    cVar2 = aVar.z() ? new b.h.a(methodU, d(aVar)) : new b.h.e(methodU);
                } else if (aVar.B().w().getAnnotations().M0(f1.f31453a)) {
                    cVar2 = aVar.z() ? new b.h.C0390b(methodU) : new b.h.f(methodU);
                } else {
                    cVar2 = aVar.z() ? new b.h.c(methodU, false, d(aVar)) : new b.h.g(methodU);
                }
                aVar2 = cVar2;
            } else if (j.e(aVar.B().w()) && Intrinsics.a(aVar.B().w().getVisibility(), C3376n.f38045d)) {
                Class<?> clsH = i.h(aVar.B().w().e());
                if (clsH == null) {
                    throw new W0("Underlying property of inline class " + aVar.B() + " should have a field");
                }
                Method methodD = i.d(clsH, aVar.B().w());
                aVar2 = aVar.z() ? new kotlin.reflect.jvm.internal.calls.c.a(methodD, d(aVar)) : new kotlin.reflect.jvm.internal.calls.c.b(methodD);
            } else {
                Field field = (Field) aVar.B().f31309k.getValue();
                if (field == null) {
                    throw new W0("No accessors or field is found for property " + aVar.B());
                }
                aVar2 = b(aVar, z10, field);
            }
        } else if (abstractC3078oB instanceof AbstractC3078o.a) {
            aVar2 = b(aVar, z10, ((AbstractC3078o.a) abstractC3078oB).f32879a);
        } else {
            if (!(abstractC3078oB instanceof AbstractC3078o.b)) {
                if (!(abstractC3078oB instanceof AbstractC3078o.d)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (z10) {
                    eVar = ((AbstractC3078o.d) abstractC3078oB).f32888a;
                } else {
                    eVar = ((AbstractC3078o.d) abstractC3078oB).f32889b;
                    if (eVar == null) {
                        throw new W0("No setter found for property " + aVar.B());
                    }
                }
                KDeclarationContainerImpl kDeclarationContainerImpl2 = aVar.B().f31305g;
                Rd.d.b bVar = eVar.f32872a;
                Method methodU2 = kDeclarationContainerImpl2.u(bVar.f6623a, bVar.f6624b);
                if (methodU2 != null) {
                    Modifier.isStatic(methodU2.getModifiers());
                    return aVar.z() ? new b.h.a(methodU2, d(aVar)) : new b.h.e(methodU2);
                }
                throw new W0("No accessor found for property " + aVar.B());
            }
            if (z10) {
                method = ((AbstractC3078o.b) abstractC3078oB).f32880a;
            } else {
                AbstractC3078o.b bVar2 = (AbstractC3078o.b) abstractC3078oB;
                method = bVar2.f32881b;
                if (method == null) {
                    throw new W0("No source found for setter of Java method property: " + bVar2.f32880a);
                }
            }
            aVar2 = aVar.z() ? new b.h.a(method, d(aVar)) : new b.h.e(method);
        }
        return i.b(aVar2, aVar.A(), false);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003b  */
    /* JADX WARN: Code duplicated, block: B:25:0x007d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0093  */
    /* JADX WARN: Code duplicated, block: B:30:0x0099  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c8  */
    public static final b<Field> b(I0.a<?, ?> aVar, boolean z10, Field field) {
        b<Field> dVar;
        M mW = aVar.B().w();
        InterfaceC3369g interfaceC3369gE = mW.e();
        Intrinsics.checkNotNullExpressionValue(interfaceC3369gE, "getContainingDeclaration(...)");
        if (Td.i.l(interfaceC3369gE)) {
            InterfaceC3369g interfaceC3369gE2 = interfaceC3369gE.e();
            if ((Td.i.n(interfaceC3369gE2, ClassKind.INTERFACE) || Td.i.n(interfaceC3369gE2, ClassKind.ANNOTATION_CLASS)) && (!(mW instanceof F) || !h.d(((F) mW).f27018B))) {
                if (Modifier.isStatic(field.getModifiers())) {
                    if (aVar.B().w().getAnnotations().M0(f1.f31453a)) {
                        if (z10) {
                        }
                    }
                    if (z10) {
                        if (aVar.z()) {
                        }
                    }
                    if (aVar.z()) {
                        dVar = new b.f.C0388b(field);
                    } else {
                        dVar = new b.f.d(field);
                    }
                    return dVar;
                }
            }
        } else if (Modifier.isStatic(field.getModifiers())) {
            if (aVar.B().w().getAnnotations().M0(f1.f31453a)) {
                return z10 ? new b.f.e(field) : new b.g.e(field, c(aVar));
            }
            if (z10) {
                return aVar.z() ? new b.g.C0389b(field, c(aVar)) : new b.g.d(field, c(aVar));
            }
            if (aVar.z()) {
                dVar = new b.f.C0388b(field);
            } else {
                dVar = new b.f.d(field);
            }
            return dVar;
        }
        if (z10) {
            return aVar.z() ? new b.f.a(field, d(aVar)) : new b.f.c(field);
        }
        return aVar.z() ? new b.g.a(field, c(aVar), d(aVar)) : new b.g.c(field, c(aVar));
    }

    public static final boolean c(I0.a<?, ?> aVar) {
        return !D0.g(aVar.B().w().getType());
    }

    @Nullable
    public static final Object d(@NotNull I0.a<?, ?> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        I0<?> i0B = aVar.B();
        return i.a(i0B.f31308j, i0B.w());
    }
}
