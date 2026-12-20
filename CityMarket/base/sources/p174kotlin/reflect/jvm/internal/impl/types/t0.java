package p174kotlin.reflect.jvm.internal.impl.types;

import p093fe.i;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;

/* JADX INFO: loaded from: classes3.dex */
public class t0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v0 f32839a;

    public t0(v0 v0Var) {
        this.f32839a = v0Var;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        v0.a aVar = v0.f32842e;
        return i.c(ErrorTypeKind.CANNOT_COMPUTE_ERASED_BOUND, this.f32839a.toString());
    }
}
