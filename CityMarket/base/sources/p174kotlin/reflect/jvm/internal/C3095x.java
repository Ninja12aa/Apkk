package p174kotlin.reflect.jvm.internal;

import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p394yd.f0;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3095x implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CallableMemberDescriptor f32917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32918b;

    public C3095x(CallableMemberDescriptor callableMemberDescriptor, int i10) {
        this.f32917a = callableMemberDescriptor;
        this.f32918b = i10;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        f0 f0Var = this.f32917a.h().get(this.f32918b);
        Intrinsics.checkNotNullExpressionValue(f0Var, "get(...)");
        return f0Var;
    }
}
