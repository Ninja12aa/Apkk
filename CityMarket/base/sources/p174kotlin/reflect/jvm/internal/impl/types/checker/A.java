package p174kotlin.reflect.jvm.internal.impl.types.checker;

import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.renderer.m;
import p174kotlin.reflect.jvm.internal.impl.types.p0;
import p394yd.InterfaceC3369g;

/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class A {
    public static final String a(p0 p0Var) {
        StringBuilder sb2 = new StringBuilder();
        b(sb2, "type: " + p0Var);
        b(sb2, "hashCode: " + p0Var.hashCode());
        b(sb2, "javaClass: " + p0Var.getClass().getCanonicalName());
        for (InterfaceC3369g interfaceC3369gQ = p0Var.q(); interfaceC3369gQ != null; interfaceC3369gQ = interfaceC3369gQ.e()) {
            b(sb2, "fqName: " + m.f32544b.w(interfaceC3369gQ));
            b(sb2, "javaClass: " + interfaceC3369gQ.getClass().getCanonicalName());
        }
        return sb2.toString();
    }

    public static final void b(StringBuilder sb2, String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        sb2.append(str);
        sb2.append('\n');
    }
}
