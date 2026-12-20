package p078ee;

import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.reflect.j;

/* JADX INFO: loaded from: classes3.dex */
public class w implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f27096a;

    public w(Function0 function0) {
        this.f27096a = function0;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        j<Object>[] jVarArr = y.f27098f;
        return CollectionsKt.l0((Iterable) this.f27096a.invoke());
    }
}
