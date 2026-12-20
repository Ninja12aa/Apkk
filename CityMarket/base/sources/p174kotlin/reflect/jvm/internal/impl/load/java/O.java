package p174kotlin.reflect.jvm.internal.impl.load.java;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p394yd.AbstractC3377o;
import p394yd.C3376n;
import p394yd.i0;

/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class O {
    @NotNull
    public static final AbstractC3377o a(@NotNull i0 i0Var) {
        Intrinsics.checkNotNullParameter(i0Var, "<this>");
        if (i0Var == null) {
            v.a(4);
            throw null;
        }
        AbstractC3377o abstractC3377oG = (AbstractC3377o) v.f31700d.get(i0Var);
        if (abstractC3377oG == null) {
            abstractC3377oG = C3376n.g(i0Var);
        }
        Intrinsics.checkNotNullExpressionValue(abstractC3377oG, "toDescriptorVisibility(...)");
        return abstractC3377oG;
    }
}
