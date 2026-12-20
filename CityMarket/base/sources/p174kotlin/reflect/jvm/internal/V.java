package p174kotlin.reflect.jvm.internal;

import java.util.ArrayList;
import java.util.Collection;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.j;
import p394yd.InterfaceC3364b;

/* JADX INFO: loaded from: classes3.dex */
public class V implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W.a f31371a;

    public V(W.a aVar) {
        this.f31371a = aVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        j<Object>[] jVarArr = W.a.f31375m;
        Collection<InterfaceC3364b> collectionJ = this.f31371a.a().J();
        Intrinsics.checkNotNullExpressionValue(collectionJ, "getSealedSubclasses(...)");
        ArrayList arrayList = new ArrayList();
        for (InterfaceC3364b interfaceC3364b : collectionJ) {
            Intrinsics.d(interfaceC3364b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            Class<?> clsK = f1.k(interfaceC3364b);
            W w10 = clsK != null ? new W(clsK) : null;
            if (w10 != null) {
                arrayList.add(w10);
            }
        }
        return arrayList;
    }
}
