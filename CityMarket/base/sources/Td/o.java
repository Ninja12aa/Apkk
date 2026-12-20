package Td;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p394yd.InterfaceC3369g;

/* JADX INFO: compiled from: OverridingUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public final class o implements Function1<CallableMemberDescriptor, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3369g f8221a;

    public o(InterfaceC3369g interfaceC3369g) {
        this.f8221a = interfaceC3369g;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Boolean invoke(CallableMemberDescriptor callableMemberDescriptor) {
        return Boolean.valueOf(callableMemberDescriptor.e() == this.f8221a);
    }
}
