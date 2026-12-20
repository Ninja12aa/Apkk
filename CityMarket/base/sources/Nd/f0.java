package Nd;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

/* JADX INFO: loaded from: classes3.dex */
public class f0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f0 f5193a = new f0();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CallableMemberDescriptor it = (CallableMemberDescriptor) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        p394yd.P pL0 = it.l0();
        Intrinsics.c(pL0);
        p174kotlin.reflect.jvm.internal.impl.types.P type = pL0.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return type;
    }
}
