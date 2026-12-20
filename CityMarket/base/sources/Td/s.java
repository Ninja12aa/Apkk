package Td;

import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

/* JADX INFO: compiled from: OverridingUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public final class s implements Function1<CallableMemberDescriptor, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f8223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CallableMemberDescriptor f8224b;

    public s(m mVar, CallableMemberDescriptor callableMemberDescriptor) {
        this.f8223a = mVar;
        this.f8224b = callableMemberDescriptor;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Unit invoke(CallableMemberDescriptor callableMemberDescriptor) {
        this.f8223a.b(this.f8224b, callableMemberDescriptor);
        return Unit.f31176a;
    }
}
