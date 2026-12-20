package p174kotlin.reflect.jvm.internal.impl.resolve.constants;

import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p378xd.j;
import p394yd.InterfaceC3385x;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.resolve.constants.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3033c extends g<Boolean> {
    public C3033c(boolean z10) {
        super(Boolean.valueOf(z10));
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.resolve.constants.g
    public final P a(InterfaceC3385x module) {
        Intrinsics.checkNotNullParameter(module, "module");
        j jVarP = module.p();
        jVarP.getClass();
        Y yT = jVarP.t(PrimitiveType.BOOLEAN);
        if (yT != null) {
            Intrinsics.checkNotNullExpressionValue(yT, "getBooleanType(...)");
            return yT;
        }
        j.a(64);
        throw null;
    }
}
