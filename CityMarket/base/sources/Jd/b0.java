package Jd;

import p174kotlin.jvm.functions.Function1;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;

/* JADX INFO: loaded from: classes3.dex */
public class b0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b0 f3969a = new b0();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i10 = d0.f3974p;
        InterfaceC3366d interfaceC3366dQ = ((p174kotlin.reflect.jvm.internal.impl.types.P) obj).M0().q();
        if (interfaceC3366dQ instanceof InterfaceC3364b) {
            return (InterfaceC3364b) interfaceC3366dQ;
        }
        return null;
    }
}
