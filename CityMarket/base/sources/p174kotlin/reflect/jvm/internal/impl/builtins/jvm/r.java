package p174kotlin.reflect.jvm.internal.impl.builtins.jvm;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.j;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3369g;

/* JADX INFO: loaded from: classes3.dex */
public class r implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JvmBuiltInsCustomizer f31562a;

    public r(JvmBuiltInsCustomizer jvmBuiltInsCustomizer) {
        this.f31562a = jvmBuiltInsCustomizer;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z10;
        CallableMemberDescriptor callableMemberDescriptor = (CallableMemberDescriptor) obj;
        j<Object>[] jVarArr = JvmBuiltInsCustomizer.f31504i;
        if (callableMemberDescriptor.f() == CallableMemberDescriptor.Kind.DECLARATION) {
            d dVar = this.f31562a.f31506b;
            InterfaceC3369g interfaceC3369gE = callableMemberDescriptor.e();
            Intrinsics.d(interfaceC3369gE, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            dVar.getClass();
            if (d.b((InterfaceC3364b) interfaceC3369gE)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
