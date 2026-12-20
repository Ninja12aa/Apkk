package Ud;

import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.w0;

/* JADX INFO: loaded from: classes3.dex */
public class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w0 f8404a;

    public d(w0 w0Var) {
        this.f8404a = w0Var;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        P type = this.f8404a.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return type;
    }
}
