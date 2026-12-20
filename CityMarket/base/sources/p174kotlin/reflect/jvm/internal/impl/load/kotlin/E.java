package p174kotlin.reflect.jvm.internal.impl.load.kotlin;

import Dc.a;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public class E implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final E f31717a = new E();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String it = (String) obj;
        F f10 = F.f31718a;
        Intrinsics.checkNotNullParameter(it, "it");
        F.f31718a.getClass();
        return it.length() > 1 ? a.j(';', "L", it) : it;
    }
}
