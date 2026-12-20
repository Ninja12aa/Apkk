package p174kotlin.reflect.jvm.internal;

import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.P;

/* JADX INFO: loaded from: classes3.dex */
public class r implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC3099z f32895a;

    public r(AbstractC3099z abstractC3099z) {
        this.f32895a = abstractC3099z;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        AbstractC3099z abstractC3099z = this.f32895a;
        P returnType = abstractC3099z.w().getReturnType();
        Intrinsics.c(returnType);
        return new S0(returnType, new C3097y(abstractC3099z));
    }
}
