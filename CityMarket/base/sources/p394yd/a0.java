package p394yd;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.c;

/* JADX INFO: loaded from: classes3.dex */
public class a0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a0 f38025a = new a0();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC3369g it = (InterfaceC3369g) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!(it instanceof c));
    }
}
