package p174kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KotlinTypeFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class W extends AbstractC3067z {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W(@NotNull Y delegate) {
        super(delegate);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3066y, p174kotlin.reflect.jvm.internal.impl.types.P
    public final boolean N0() {
        return false;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3066y
    public final AbstractC3066y X0(Y delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        return new W(delegate);
    }
}
