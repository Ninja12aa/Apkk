package p078ee;

import Bd.AbstractC0555x;
import Td.l;
import java.util.List;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.descriptors.d;
import p174kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;

/* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class m extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List<Object> f27057a;

    public m(List<Object> list) {
        this.f27057a = list;
    }

    @Override // Td.m
    public final void a(CallableMemberDescriptor fakeOverride) {
        Intrinsics.checkNotNullParameter(fakeOverride, "fakeOverride");
        OverridingUtil.t(fakeOverride, null);
        this.f27057a.add(fakeOverride);
    }

    @Override // Td.l
    public final void d(CallableMemberDescriptor fromSuper, CallableMemberDescriptor fromCurrent) {
        Intrinsics.checkNotNullParameter(fromSuper, "fromSuper");
        Intrinsics.checkNotNullParameter(fromCurrent, "fromCurrent");
        if (fromCurrent instanceof AbstractC0555x) {
            ((AbstractC0555x) fromCurrent).P0(d.f31576a, fromSuper);
        }
    }
}
