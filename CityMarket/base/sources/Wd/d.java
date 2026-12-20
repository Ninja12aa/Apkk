package Wd;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

/* JADX INFO: loaded from: classes3.dex */
public class d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f9181a;

    public d(boolean z10) {
        this.f9181a = z10;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CallableMemberDescriptor callableMemberDescriptor = (CallableMemberDescriptor) obj;
        int i10 = e.f9182a;
        Intrinsics.c(callableMemberDescriptor);
        return e.l(callableMemberDescriptor, this.f9181a);
    }
}
