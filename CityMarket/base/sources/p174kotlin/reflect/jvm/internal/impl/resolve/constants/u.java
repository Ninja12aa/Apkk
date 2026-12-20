package p174kotlin.reflect.jvm.internal.impl.resolve.constants;

import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p378xd.j;
import p394yd.InterfaceC3385x;

/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class u extends g<Void> {
    public u() {
        super(null);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.resolve.constants.g
    public final P a(InterfaceC3385x module) {
        Intrinsics.checkNotNullParameter(module, "module");
        Y yQ0 = module.p().o().Q0(true);
        if (yQ0 != null) {
            Intrinsics.checkNotNullExpressionValue(yQ0, "getNullableNothingType(...)");
            return yQ0;
        }
        j.a(50);
        throw null;
    }
}
