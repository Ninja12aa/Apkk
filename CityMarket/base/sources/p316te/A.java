package p316te;

import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.jvm.functions.Function2;
import p395ye.H;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class A implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36243a;

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f36243a) {
            case 0:
                CoroutineContext coroutineContext = (CoroutineContext) obj;
                CoroutineContext.Element element = (CoroutineContext.Element) obj2;
                return element instanceof InterfaceC3314y ? coroutineContext.k(((InterfaceC3314y) element).M()) : coroutineContext.k(element);
            default:
                H h10 = (H) obj;
                CoroutineContext.Element element2 = (CoroutineContext.Element) obj2;
                if (element2 instanceof O0) {
                    O0<Object> o10 = (O0) element2;
                    String strG0 = o10.G0(h10.f38077a);
                    int i10 = h10.f38080d;
                    h10.f38078b[i10] = strG0;
                    h10.f38080d = i10 + 1;
                    h10.f38079c[i10] = o10;
                }
                return h10;
        }
    }
}
