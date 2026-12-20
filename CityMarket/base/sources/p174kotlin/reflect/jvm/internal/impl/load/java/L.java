package p174kotlin.reflect.jvm.internal.impl.load.java;

import Wd.e;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.descriptors.g;
import p378xd.j;

/* JADX INFO: loaded from: classes3.dex */
public class L implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final L f31633a = new L();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CallableMemberDescriptor it = (CallableMemberDescriptor) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        g functionDescriptor = (g) it;
        C3009e.f31668m.getClass();
        Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
        return Boolean.valueOf(j.A(functionDescriptor) && e.b(functionDescriptor, new C3008d(functionDescriptor)) != null);
    }
}
