package Nd;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

/* JADX INFO: loaded from: classes3.dex */
public class h0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h0 f5207a = new h0();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CallableMemberDescriptor it = (CallableMemberDescriptor) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        p174kotlin.reflect.jvm.internal.impl.types.P returnType = it.getReturnType();
        Intrinsics.c(returnType);
        return returnType;
    }
}
