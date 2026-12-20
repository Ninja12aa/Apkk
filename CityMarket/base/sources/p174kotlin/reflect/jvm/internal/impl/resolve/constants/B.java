package p174kotlin.reflect.jvm.internal.impl.resolve.constants;

import org.jetbrains.annotations.NotNull;
import p093fe.i;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p174kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import p378xd.p;
import p394yd.C3379q;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3385x;

/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class B extends D<Long> {
    public B(long j10) {
        super(Long.valueOf(j10));
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.resolve.constants.g
    @NotNull
    public final P a(@NotNull InterfaceC3385x module) {
        Y yU;
        Intrinsics.checkNotNullParameter(module, "module");
        InterfaceC3364b interfaceC3364bA = C3379q.a(module, p.a.f37484W);
        return (interfaceC3364bA == null || (yU = interfaceC3364bA.u()) == null) ? i.c(ErrorTypeKind.NOT_FOUND_UNSIGNED_TYPE, "ULong") : yU;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p174kotlin.reflect.jvm.internal.impl.resolve.constants.g
    @NotNull
    public final String toString() {
        return ((Number) this.f32642a).longValue() + ".toULong()";
    }
}
