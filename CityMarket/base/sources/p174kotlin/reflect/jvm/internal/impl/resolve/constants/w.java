package p174kotlin.reflect.jvm.internal.impl.resolve.constants;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p183l7.h;
import p394yd.InterfaceC3385x;

/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class w extends g<String> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(@NotNull String value) {
        super(value);
        Intrinsics.checkNotNullParameter(value, "value");
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.resolve.constants.g
    public final P a(InterfaceC3385x module) {
        Intrinsics.checkNotNullParameter(module, "module");
        Y yV = module.p().v();
        Intrinsics.checkNotNullExpressionValue(yV, "getStringType(...)");
        return yV;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p174kotlin.reflect.jvm.internal.impl.resolve.constants.g
    @NotNull
    public final String toString() {
        return h.h(new StringBuilder("\""), (String) this.f32642a, '\"');
    }
}
