package p174kotlin.reflect.jvm.internal.impl.builtins.jvm;

import Zd.l;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.j;
import p174kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import p174kotlin.reflect.jvm.internal.impl.name.f;

/* JADX INFO: loaded from: classes3.dex */
public class o implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f31558a;

    public o(f fVar) {
        this.f31558a = fVar;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        l it = (l) obj;
        j<Object>[] jVarArr = JvmBuiltInsCustomizer.f31504i;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.g(this.f31558a, NoLookupLocation.FROM_BUILTINS);
    }
}
