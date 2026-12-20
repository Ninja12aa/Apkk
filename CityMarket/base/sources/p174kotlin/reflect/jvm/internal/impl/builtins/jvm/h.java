package p174kotlin.reflect.jvm.internal.impl.builtins.jvm;

import Bd.I;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.j;
import p174kotlin.reflect.jvm.internal.impl.storage.n;

/* JADX INFO: loaded from: classes3.dex */
public class h implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JvmBuiltIns f31548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f31549b;

    public h(JvmBuiltIns jvmBuiltIns, n nVar) {
        this.f31548a = jvmBuiltIns;
        this.f31549b = nVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        j<Object>[] jVarArr = JvmBuiltIns.f31498h;
        JvmBuiltIns jvmBuiltIns = this.f31548a;
        I iL = jvmBuiltIns.l();
        Intrinsics.checkNotNullExpressionValue(iL, "getBuiltInsModule(...)");
        return new JvmBuiltInsCustomizer(iL, this.f31549b, new j(jvmBuiltIns));
    }
}
