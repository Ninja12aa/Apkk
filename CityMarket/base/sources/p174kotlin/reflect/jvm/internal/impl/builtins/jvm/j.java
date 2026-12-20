package p174kotlin.reflect.jvm.internal.impl.builtins.jvm;

import p174kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public class j implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JvmBuiltIns f31552a;

    public j(JvmBuiltIns jvmBuiltIns) {
        this.f31552a = jvmBuiltIns;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        JvmBuiltIns jvmBuiltIns = this.f31552a;
        i iVar = jvmBuiltIns.f31499f;
        if (iVar == null) {
            throw new AssertionError("JvmBuiltins instance has not been initialized properly");
        }
        JvmBuiltIns.a aVar = (JvmBuiltIns.a) iVar.invoke();
        jvmBuiltIns.f31499f = null;
        return aVar;
    }
}
