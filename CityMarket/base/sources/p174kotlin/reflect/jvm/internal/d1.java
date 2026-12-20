package p174kotlin.reflect.jvm.internal;

import Bd.P;
import Ed.A;
import Ed.D;
import Ed.u;
import Ed.x;
import Ed.y;
import Ld.a;
import Rd.d;
import Td.i;
import Td.j;
import java.lang.reflect.Method;
import org.jetbrains.annotations.NotNull;
import p078ee.F;
import p078ee.InterfaceC2690b;
import p078ee.v;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.e;
import p174kotlin.reflect.jvm.internal.impl.load.java.E;
import p174kotlin.reflect.jvm.internal.impl.load.java.N;
import p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.C;
import p174kotlin.reflect.jvm.internal.impl.metadata.g;
import p174kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import p174kotlin.reflect.jvm.internal.impl.name.b;
import p174kotlin.reflect.jvm.internal.impl.name.c;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.protobuf.h;
import p174kotlin.text.StringsKt;
import p174kotlin.text.n;
import p378xd.p;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3369g;
import p394yd.M;
import p394yd.O;
import p394yd.T;

/* JADX INFO: compiled from: RuntimeTypeMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\b\u001a\u0004\u0018\u00010\u0005*\u0006\u0012\u0002\b\u00030\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lkotlin/reflect/jvm/internal/d1;", "", "<init>", "()V", "Ljava/lang/Class;", "Lkotlin/reflect/jvm/internal/impl/builtins/PrimitiveType;", "getPrimitiveType", "(Ljava/lang/Class;)Lorg/jetbrains/kotlin/builtins/PrimitiveType;", "primitiveType", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d1 f31445a = new d1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final b f31446b;

    static {
        b.a aVar = b.f32384d;
        c cVar = new c("java.lang.Void");
        aVar.getClass();
        f31446b = b.a.b(cVar);
    }

    private d1() {
    }

    public static AbstractC3074m.e a(e eVar) {
        String strA = N.a(eVar);
        if (strA == null) {
            if (eVar instanceof p394yd.N) {
                String strC = Wd.e.k(eVar).getName().c();
                Intrinsics.checkNotNullExpressionValue(strC, "asString(...)");
                strA = E.a(strC);
            } else if (eVar instanceof O) {
                String strC2 = Wd.e.k(eVar).getName().c();
                Intrinsics.checkNotNullExpressionValue(strC2, "asString(...)");
                strA = E.b(strC2);
            } else {
                strA = eVar.getName().c();
                Intrinsics.checkNotNullExpressionValue(strA, "asString(...)");
            }
        }
        return new AbstractC3074m.e(new d.b(strA, C.a(eVar, 1)));
    }

    @NotNull
    public static AbstractC3078o b(@NotNull M possiblyOverriddenProperty) {
        Intrinsics.checkNotNullParameter(possiblyOverriddenProperty, "possiblyOverriddenProperty");
        M mG0 = ((M) i.t(possiblyOverriddenProperty)).G0();
        Intrinsics.checkNotNullExpressionValue(mG0, "getOriginal(...)");
        if (mG0 instanceof F) {
            F f10 = (F) mG0;
            g gVar = f10.f27018B;
            h.f<g, JvmProtoBuf.d> propertySignature = JvmProtoBuf.f32272d;
            Intrinsics.checkNotNullExpressionValue(propertySignature, "propertySignature");
            JvmProtoBuf.d dVar = (JvmProtoBuf.d) Qd.e.a(gVar, propertySignature);
            if (dVar != null) {
                return new AbstractC3078o.c(mG0, gVar, dVar, f10.f27019C, f10.f27020D);
            }
        } else if (mG0 instanceof p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.e) {
            p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.e eVar = (p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.e) mG0;
            T tJ = eVar.j();
            a aVar = tJ instanceof a ? (a) tJ : null;
            y yVarB = aVar != null ? aVar.b() : null;
            if (yVarB instanceof A) {
                return new AbstractC3078o.a(((A) yVarB).f1742a);
            }
            if (!(yVarB instanceof D)) {
                throw new W0("Incorrect resolution sequence for Java field " + mG0 + " (source = " + yVarB + ')');
            }
            Method method = ((D) yVarB).f1744a;
            P p10 = eVar.f691y;
            T tJ2 = p10 != null ? p10.j() : null;
            a aVar2 = tJ2 instanceof a ? (a) tJ2 : null;
            y yVarB2 = aVar2 != null ? aVar2.b() : null;
            D d10 = yVarB2 instanceof D ? (D) yVarB2 : null;
            return new AbstractC3078o.b(method, d10 != null ? d10.f1744a : null);
        }
        Bd.O oC = mG0.c();
        Intrinsics.c(oC);
        AbstractC3074m.e eVarA = a(oC);
        O oG = mG0.g();
        return new AbstractC3078o.d(eVarA, oG != null ? a(oG) : null);
    }

    @NotNull
    public static AbstractC3074m c(@NotNull e possiblySubstitutedFunction) {
        Method method;
        Intrinsics.checkNotNullParameter(possiblySubstitutedFunction, "possiblySubstitutedFunction");
        e eVarG0 = ((e) i.t(possiblySubstitutedFunction)).G0();
        Intrinsics.checkNotNullExpressionValue(eVarG0, "getOriginal(...)");
        if (!(eVarG0 instanceof InterfaceC2690b)) {
            if (eVarG0 instanceof JavaMethodDescriptor) {
                T tJ = ((JavaMethodDescriptor) eVarG0).j();
                a aVar = tJ instanceof a ? (a) tJ : null;
                y yVarB = aVar != null ? aVar.b() : null;
                D d10 = yVarB instanceof D ? (D) yVarB : null;
                if (d10 != null && (method = d10.f1744a) != null) {
                    return new AbstractC3074m.c(method);
                }
                throw new W0("Incorrect resolution sequence for Java method " + eVarG0);
            }
            if (eVarG0 instanceof p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.b) {
                T tJ2 = ((p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.b) eVarG0).j();
                a aVar2 = tJ2 instanceof a ? (a) tJ2 : null;
                y yVarB2 = aVar2 != null ? aVar2.b() : null;
                if (yVarB2 instanceof x) {
                    return new AbstractC3074m.b(((x) yVarB2).f1797a);
                }
                if (yVarB2 instanceof u) {
                    u uVar = (u) yVarB2;
                    if (uVar.f1793a.isAnnotation()) {
                        return new AbstractC3074m.a(uVar.f1793a);
                    }
                }
                throw new W0("Incorrect resolution sequence for Java constructor " + eVarG0 + " (" + yVarB2 + ')');
            }
            if (eVarG0 == null) {
                Td.h.a(28);
                throw null;
            }
            if ((!eVarG0.getName().equals(p.f37447c) || !Td.h.k(eVarG0)) && (!eVarG0.getName().equals(p.f37445a) || !Td.h.k(eVarG0))) {
                f name = eVarG0.getName();
                p174kotlin.reflect.jvm.internal.impl.builtins.jvm.a.f31514e.getClass();
                if (!Intrinsics.a(name, p174kotlin.reflect.jvm.internal.impl.builtins.jvm.a.f31515f) || !eVarG0.h().isEmpty()) {
                    throw new W0("Unknown origin of " + eVarG0 + " (" + eVarG0.getClass() + ')');
                }
            }
            return a(eVarG0);
        }
        v vVar = (v) eVarG0;
        p174kotlin.reflect.jvm.internal.impl.protobuf.p pVarE = vVar.E();
        if (pVarE instanceof p174kotlin.reflect.jvm.internal.impl.metadata.d) {
            Rd.h hVar = Rd.h.f6633a;
            Qd.c cVarA0 = vVar.a0();
            Qd.g gVarT = vVar.T();
            hVar.getClass();
            d.b bVarC = Rd.h.c((p174kotlin.reflect.jvm.internal.impl.metadata.d) pVarE, cVarA0, gVarT);
            if (bVarC != null) {
                return new AbstractC3074m.e(bVarC);
            }
        }
        if (pVarE instanceof p174kotlin.reflect.jvm.internal.impl.metadata.a) {
            Rd.h hVar2 = Rd.h.f6633a;
            Qd.c cVarA1 = vVar.a0();
            Qd.g gVarT2 = vVar.T();
            hVar2.getClass();
            d.b bVarA = Rd.h.a((p174kotlin.reflect.jvm.internal.impl.metadata.a) pVarE, cVarA1, gVarT2);
            if (bVarA != null) {
                InterfaceC3369g interfaceC3369gE = possiblySubstitutedFunction.e();
                Intrinsics.checkNotNullExpressionValue(interfaceC3369gE, "getContainingDeclaration(...)");
                if (j.b(interfaceC3369gE)) {
                    return new AbstractC3074m.e(bVarA);
                }
                InterfaceC3369g interfaceC3369gE2 = possiblySubstitutedFunction.e();
                Intrinsics.checkNotNullExpressionValue(interfaceC3369gE2, "getContainingDeclaration(...)");
                if (!j.d(interfaceC3369gE2)) {
                    return new AbstractC3074m.d(bVarA);
                }
                p174kotlin.reflect.jvm.internal.impl.descriptors.c cVar = (p174kotlin.reflect.jvm.internal.impl.descriptors.c) possiblySubstitutedFunction;
                boolean zB = cVar.B();
                String name2 = bVarA.f6623a;
                String str = bVarA.f6624b;
                if (zB) {
                    if (!Intrinsics.a(name2, "constructor-impl") || !n.i(str, ")V", false)) {
                        throw new IllegalArgumentException(("Invalid signature: " + bVarA).toString());
                    }
                } else {
                    if (!Intrinsics.a(name2, "constructor-impl")) {
                        throw new IllegalArgumentException(("Invalid signature: " + bVarA).toString());
                    }
                    InterfaceC3364b interfaceC3364bC = cVar.C();
                    Intrinsics.checkNotNullExpressionValue(interfaceC3364bC, "getConstructedClass(...)");
                    Intrinsics.checkNotNullParameter(interfaceC3364bC, "<this>");
                    b bVarF = Wd.e.f(interfaceC3364bC);
                    Intrinsics.c(bVarF);
                    String strB = Rd.b.b(bVarF.b());
                    if (n.i(str, ")V", false)) {
                        String desc = StringsKt.M(str, "V") + strB;
                        Intrinsics.checkNotNullParameter(name2, "name");
                        Intrinsics.checkNotNullParameter(desc, "desc");
                        bVarA = new d.b(name2, desc);
                    } else if (!n.i(str, strB, false)) {
                        throw new IllegalArgumentException(("Invalid signature: " + bVarA).toString());
                    }
                }
                return new AbstractC3074m.e(bVarA);
            }
        }
        return a(eVarG0);
    }
}
