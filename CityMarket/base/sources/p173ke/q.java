package p173ke;

import java.util.Collection;
import java.util.Iterator;
import p141ie.d;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.descriptors.e;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.renderer.m;
import p174kotlin.reflect.jvm.internal.impl.renderer.t;
import p174kotlin.reflect.jvm.internal.impl.types.F0;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p378xd.j;
import p378xd.p;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3369g;

/* JADX INFO: loaded from: classes3.dex */
public class q implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f31137a = new q();

    /* JADX WARN: Code duplicated, block: B:11:0x002f  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d3  */
    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z10;
        Y yU;
        F0 f0L;
        P returnType;
        P type;
        e Checks = (e) obj;
        s sVar = s.f31139a;
        Intrinsics.checkNotNullParameter(Checks, "$this$Checks");
        InterfaceC3369g interfaceC3369gE = Checks.e();
        Intrinsics.checkNotNullExpressionValue(interfaceC3369gE, "getContainingDeclaration(...)");
        if (interfaceC3369gE instanceof InterfaceC3364b) {
            InterfaceC3364b interfaceC3364b = (InterfaceC3364b) interfaceC3369gE;
            if (interfaceC3364b == null) {
                j.a(108);
                throw null;
            }
            f fVar = j.f37423e;
            if (j.b(interfaceC3364b, p.a.f37490b)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        if (z10) {
            return null;
        }
        Collection<? extends CallableMemberDescriptor> collectionQ = Checks.q();
        Intrinsics.checkNotNullExpressionValue(collectionQ, "getOverriddenDescriptors(...)");
        Collection<? extends CallableMemberDescriptor> collection = collectionQ;
        if (!collection.isEmpty()) {
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                InterfaceC3369g interfaceC3369gE2 = ((e) it.next()).e();
                Intrinsics.checkNotNullExpressionValue(interfaceC3369gE2, "getContainingDeclaration(...)");
                if (interfaceC3369gE2 instanceof InterfaceC3364b) {
                    InterfaceC3364b interfaceC3364b2 = (InterfaceC3364b) interfaceC3369gE2;
                    if (interfaceC3364b2 == null) {
                        j.a(108);
                        throw null;
                    }
                    f fVar2 = j.f37423e;
                    if (j.b(interfaceC3364b2, p.a.f37490b)) {
                        return null;
                    }
                }
            }
        }
        Intrinsics.checkNotNullParameter(Checks, "<this>");
        InterfaceC3369g interfaceC3369gE3 = Checks.e();
        InterfaceC3364b interfaceC3364b3 = interfaceC3369gE3 instanceof InterfaceC3364b ? (InterfaceC3364b) interfaceC3369gE3 : null;
        if (interfaceC3364b3 != null) {
            if (!Td.j.f(interfaceC3364b3)) {
                interfaceC3364b3 = null;
            }
            if (interfaceC3364b3 != null && (yU = interfaceC3364b3.u()) != null && (f0L = d.l(yU)) != null && (returnType = Checks.getReturnType()) != null && Intrinsics.a(Checks.getName(), t.f31144d)) {
                Intrinsics.checkNotNullParameter(returnType, "<this>");
                f fVar3 = j.f37423e;
                if (!j.C(returnType, p.a.f37501i)) {
                    Intrinsics.checkNotNullParameter(returnType, "<this>");
                    if (j.F(returnType)) {
                        if (Checks.h().size() == 1) {
                            type = Checks.h().get(0).getType();
                            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                            if (Intrinsics.a(d.l(type), f0L) && Checks.r0().isEmpty() && Checks.l0() == null) {
                                return null;
                            }
                        }
                    }
                } else if (Checks.h().size() == 1) {
                    type = Checks.h().get(0).getType();
                    Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                    if (Intrinsics.a(d.l(type), f0L)) {
                        return null;
                    }
                }
            }
        }
        StringBuilder sb2 = new StringBuilder("must override ''equals()'' in Any");
        InterfaceC3369g interfaceC3369gE4 = Checks.e();
        Intrinsics.checkNotNullExpressionValue(interfaceC3369gE4, "getContainingDeclaration(...)");
        if (Td.j.f(interfaceC3369gE4)) {
            t tVar = m.f32545c;
            InterfaceC3369g interfaceC3369gE5 = Checks.e();
            Intrinsics.d(interfaceC3369gE5, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            Y yU2 = ((InterfaceC3364b) interfaceC3369gE5).u();
            Intrinsics.checkNotNullExpressionValue(yU2, "getDefaultType(...)");
            sb2.append(" or define ''equals(other: " + tVar.X(d.l(yU2)) + "): Boolean''");
        }
        return sb2.toString();
    }
}
