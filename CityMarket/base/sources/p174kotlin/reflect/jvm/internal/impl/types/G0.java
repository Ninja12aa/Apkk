package p174kotlin.reflect.jvm.internal.impl.types;

import Zd.l;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KotlinType.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class G0 extends P {
    public G0() {
        super(null);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    @NotNull
    public final List<w0> K0() {
        return Q0().K0();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    @NotNull
    public final o0 L0() {
        return Q0().L0();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    @NotNull
    public final p0 M0() {
        return Q0().M0();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    public final boolean N0() {
        return Q0().N0();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    @NotNull
    public final F0 P0() {
        P pQ0 = Q0();
        while (pQ0 instanceof G0) {
            pQ0 = ((G0) pQ0).Q0();
        }
        Intrinsics.d(pQ0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.UnwrappedType");
        return (F0) pQ0;
    }

    @NotNull
    public abstract P Q0();

    public boolean R0() {
        return true;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    @NotNull
    public final l s() {
        return Q0().s();
    }

    @NotNull
    public final String toString() {
        return R0() ? Q0().toString() : "<Not computed yet>";
    }
}
