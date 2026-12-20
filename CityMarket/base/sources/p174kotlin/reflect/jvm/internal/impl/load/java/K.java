package p174kotlin.reflect.jvm.internal.impl.load.java;

import Wd.e;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

/* JADX INFO: loaded from: classes3.dex */
public class K implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final K f31632a = new K();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CallableMemberDescriptor it = (CallableMemberDescriptor) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C3015k c3015k = C3015k.f31678a;
        CallableMemberDescriptor callableMemberDescriptorK = e.k(it);
        c3015k.getClass();
        return Boolean.valueOf(C3015k.b(callableMemberDescriptorK));
    }
}
