package p174kotlin.reflect.jvm.internal.impl.builtins.jvm;

import p174kotlin.jvm.functions.Function0;
import p174kotlin.reflect.j;
import p174kotlin.reflect.jvm.internal.impl.storage.n;
import p394yd.B;
import p394yd.C3379q;
import p394yd.InterfaceC3385x;

/* JADX INFO: loaded from: classes3.dex */
public class k implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JvmBuiltInsCustomizer f31553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f31554b;

    public k(JvmBuiltInsCustomizer jvmBuiltInsCustomizer, n nVar) {
        this.f31553a = jvmBuiltInsCustomizer;
        this.f31554b = nVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        j<Object>[] jVarArr = JvmBuiltInsCustomizer.f31504i;
        JvmBuiltInsCustomizer jvmBuiltInsCustomizer = this.f31553a;
        InterfaceC3385x interfaceC3385x = jvmBuiltInsCustomizer.g().f31501a;
        g.f31540d.getClass();
        return C3379q.c(interfaceC3385x, g.f31544h, new B(this.f31554b, jvmBuiltInsCustomizer.g().f31501a)).u();
    }
}
