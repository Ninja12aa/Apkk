package p174kotlin.reflect.jvm.internal.impl.resolve.constants;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p378xd.j;
import p394yd.InterfaceC3385x;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.resolve.constants.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3034d extends q<Byte> {
    public C3034d(byte b10) {
        super(Byte.valueOf(b10));
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.resolve.constants.g
    public final P a(InterfaceC3385x module) {
        Intrinsics.checkNotNullParameter(module, "module");
        j jVarP = module.p();
        jVarP.getClass();
        Y yT = jVarP.t(PrimitiveType.BYTE);
        if (yT != null) {
            Intrinsics.checkNotNullExpressionValue(yT, "getByteType(...)");
            return yT;
        }
        j.a(57);
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p174kotlin.reflect.jvm.internal.impl.resolve.constants.g
    @NotNull
    public final String toString() {
        return ((Number) this.f32642a).intValue() + ".toByte()";
    }
}
