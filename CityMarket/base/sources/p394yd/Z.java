package p394yd;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.a;

/* JADX INFO: loaded from: classes3.dex */
public class Z implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Z f38021a = new Z();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC3369g it = (InterfaceC3369g) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof a);
    }
}
