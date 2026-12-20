package p045cd;

import p174kotlin.coroutines.CombinedContext;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.coroutines.EmptyCoroutineContext;
import p174kotlin.coroutines.d;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.O0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16709a;

    public /* synthetic */ c(int i10) {
        this.f16709a = i10;
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CombinedContext combinedContext;
        switch (this.f16709a) {
            case 0:
                CoroutineContext acc = (CoroutineContext) obj;
                CoroutineContext.Element element = (CoroutineContext.Element) obj2;
                Intrinsics.checkNotNullParameter(acc, "acc");
                Intrinsics.checkNotNullParameter(element, "element");
                CoroutineContext coroutineContextD = acc.D(element.getKey());
                EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.f31215a;
                if (coroutineContextD == emptyCoroutineContext) {
                    return element;
                }
                d.a aVar = d.f31213f3;
                d dVar = (d) coroutineContextD.j(aVar);
                if (dVar == null) {
                    combinedContext = new CombinedContext(coroutineContextD, element);
                } else {
                    CoroutineContext coroutineContextD2 = coroutineContextD.D(aVar);
                    if (coroutineContextD2 == emptyCoroutineContext) {
                        return new CombinedContext(element, dVar);
                    }
                    combinedContext = new CombinedContext(new CombinedContext(coroutineContextD2, element), dVar);
                }
                return combinedContext;
            case 1:
                return Boolean.valueOf(Intrinsics.a(obj, obj2));
            default:
                O0 o10 = (O0) obj;
                CoroutineContext.Element element2 = (CoroutineContext.Element) obj2;
                if (o10 != null) {
                    return o10;
                }
                if (element2 instanceof O0) {
                    return (O0) element2;
                }
                return null;
        }
    }
}
