package p141ie;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.F0;
import p394yd.InterfaceC3366d;
import p394yd.X;
import p394yd.Y;

/* JADX INFO: loaded from: classes3.dex */
public class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f28882a = new b();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        F0 it = (F0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC3366d interfaceC3366dQ = it.M0().q();
        boolean z10 = false;
        if (interfaceC3366dQ != null) {
            Intrinsics.checkNotNullParameter(interfaceC3366dQ, "<this>");
            if ((interfaceC3366dQ instanceof Y) && (((Y) interfaceC3366dQ).e() instanceof X)) {
                z10 = true;
            }
        }
        return Boolean.valueOf(z10);
    }
}
