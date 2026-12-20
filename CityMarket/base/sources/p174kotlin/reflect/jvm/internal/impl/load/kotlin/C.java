package p174kotlin.reflect.jvm.internal.impl.load.kotlin;

import Td.i;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.a;
import p174kotlin.reflect.jvm.internal.impl.descriptors.c;
import p174kotlin.reflect.jvm.internal.impl.descriptors.e;
import p174kotlin.reflect.jvm.internal.impl.descriptors.g;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.types.D0;
import p378xd.j;
import p378xd.p;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3369g;
import p394yd.N;
import p394yd.P;
import p394yd.f0;

/* JADX INFO: compiled from: methodSignatureMapping.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C {
    /* JADX WARN: Code duplicated, block: B:35:0x00a3  */
    public static String a(e descriptor, int i10) {
        String strC;
        boolean z10 = (i10 & 1) != 0;
        boolean z11 = (i10 & 2) != 0;
        Intrinsics.checkNotNullParameter(descriptor, "<this>");
        StringBuilder sb2 = new StringBuilder();
        if (z11) {
            if (descriptor instanceof c) {
                strC = "<init>";
            } else {
                strC = descriptor.getName().c();
                Intrinsics.checkNotNullExpressionValue(strC, "asString(...)");
            }
            sb2.append(strC);
        }
        sb2.append("(");
        P pL0 = descriptor.l0();
        if (pL0 != null) {
            p174kotlin.reflect.jvm.internal.impl.types.P type = pL0.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            sb2.append(c(type));
        }
        Iterator<f0> it = descriptor.h().iterator();
        while (it.hasNext()) {
            p174kotlin.reflect.jvm.internal.impl.types.P type2 = it.next().getType();
            Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
            sb2.append(c(type2));
        }
        sb2.append(")");
        if (z10) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            if (descriptor instanceof c) {
                sb2.append("V");
            } else {
                p174kotlin.reflect.jvm.internal.impl.types.P returnType = descriptor.getReturnType();
                Intrinsics.c(returnType);
                f fVar = j.f37423e;
                if (j.E(returnType, p.a.f37496e)) {
                    p174kotlin.reflect.jvm.internal.impl.types.P returnType2 = descriptor.getReturnType();
                    Intrinsics.c(returnType2);
                    if (!D0.g(returnType2) && !(descriptor instanceof N)) {
                        sb2.append("V");
                    }
                }
                p174kotlin.reflect.jvm.internal.impl.types.P returnType3 = descriptor.getReturnType();
                Intrinsics.c(returnType3);
                sb2.append(c(returnType3));
            }
        }
        return sb2.toString();
    }

    @Nullable
    public static final String b(@NotNull a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        F f10 = F.f31718a;
        if (i.o(aVar)) {
            return null;
        }
        InterfaceC3369g interfaceC3369gE = aVar.e();
        InterfaceC3364b interfaceC3364b = interfaceC3369gE instanceof InterfaceC3364b ? (InterfaceC3364b) interfaceC3369gE : null;
        if (interfaceC3364b == null || interfaceC3364b.getName().f32400b) {
            return null;
        }
        a aVarG0 = aVar.G0();
        g gVar = aVarG0 instanceof g ? (g) aVarG0 : null;
        if (gVar == null) {
            return null;
        }
        return B.a(f10, interfaceC3364b, a(gVar, 3));
    }

    @NotNull
    public static final t c(@NotNull p174kotlin.reflect.jvm.internal.impl.types.P p10) {
        Intrinsics.checkNotNullParameter(p10, "<this>");
        return (t) l.b(p10, u.f31830a, I.f31720k, H.f31719a, p220ne.j.f33742b);
    }
}
