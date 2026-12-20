package p174kotlin.reflect.jvm.internal.impl.resolve.constants;

import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p378xd.j;
import p394yd.InterfaceC3385x;

/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class n extends q<Integer> {
    public n(int i10) {
        super(Integer.valueOf(i10));
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.resolve.constants.g
    public final P a(InterfaceC3385x module) {
        Intrinsics.checkNotNullParameter(module, "module");
        j jVarP = module.p();
        jVarP.getClass();
        Y yT = jVarP.t(PrimitiveType.INT);
        if (yT != null) {
            Intrinsics.checkNotNullExpressionValue(yT, "getIntType(...)");
            return yT;
        }
        j.a(59);
        throw null;
    }
}
