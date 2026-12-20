package Nd;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

/* JADX INFO: loaded from: classes3.dex */
public class g0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p394yd.f0 f5200a;

    public g0(p394yd.f0 f0Var) {
        this.f5200a = f0Var;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CallableMemberDescriptor it = (CallableMemberDescriptor) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        p174kotlin.reflect.jvm.internal.impl.types.P type = it.h().get(this.f5200a.i()).getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return type;
    }
}
