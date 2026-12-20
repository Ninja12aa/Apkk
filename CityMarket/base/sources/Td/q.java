package Td;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p394yd.C3376n;
import p394yd.InterfaceC3364b;

/* JADX INFO: compiled from: OverridingUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public final class q implements Function1<CallableMemberDescriptor, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3364b f8222a;

    public q(InterfaceC3364b interfaceC3364b) {
        this.f8222a = interfaceC3364b;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0020  */
    @Override // p174kotlin.jvm.functions.Function1
    public final Boolean invoke(CallableMemberDescriptor callableMemberDescriptor) {
        boolean z10;
        CallableMemberDescriptor callableMemberDescriptor2 = callableMemberDescriptor;
        if (C3376n.e(callableMemberDescriptor2.getVisibility())) {
            z10 = false;
        } else {
            InterfaceC3364b interfaceC3364b = this.f8222a;
            if (interfaceC3364b == null) {
                C3376n.a(3);
                throw null;
            }
            if (C3376n.c(C3376n.f38054m, callableMemberDescriptor2, interfaceC3364b) == null) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return Boolean.valueOf(z10);
    }
}
