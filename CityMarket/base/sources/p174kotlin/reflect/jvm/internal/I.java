package p174kotlin.reflect.jvm.internal;

import java.util.Collection;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.j;

/* JADX INFO: loaded from: classes3.dex */
public class I implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W.a f31303a;

    public I(W.a aVar) {
        this.f31303a = aVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        j<Object>[] jVarArr = W.a.f31375m;
        W.a aVar = this.f31303a;
        aVar.getClass();
        j<Object>[] jVarArr2 = W.a.f31375m;
        j<Object> jVar = jVarArr2[9];
        Object objInvoke = aVar.f31380g.invoke();
        Intrinsics.checkNotNullExpressionValue(objInvoke, "getValue(...)");
        j<Object> jVar2 = jVarArr2[10];
        Object objInvoke2 = aVar.f31381h.invoke();
        Intrinsics.checkNotNullExpressionValue(objInvoke2, "getValue(...)");
        return CollectionsKt.V((Collection) objInvoke2, (Collection) objInvoke);
    }
}
