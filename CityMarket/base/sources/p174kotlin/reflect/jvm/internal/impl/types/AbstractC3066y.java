package p174kotlin.reflect.jvm.internal.impl.types;

import Zd.l;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.checker.g;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SpecialTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3066y extends Y {
    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    @NotNull
    public final List<w0> K0() {
        return V0().K0();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    @NotNull
    public o0 L0() {
        return V0().L0();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    @NotNull
    public final p0 M0() {
        return V0().M0();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    public boolean N0() {
        return V0().N0();
    }

    @NotNull
    public abstract Y V0();

    @Override // p174kotlin.reflect.jvm.internal.impl.types.F0
    @NotNull
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public Y R0(@NotNull g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        P pA = kotlinTypeRefiner.a(V0());
        Intrinsics.d(pA, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return X0((Y) pA);
    }

    @NotNull
    public abstract AbstractC3066y X0(@NotNull Y y10);

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    @NotNull
    public final l s() {
        return V0().s();
    }
}
