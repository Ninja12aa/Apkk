package p174kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KotlinTypeFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3067z extends AbstractC3066y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Y f32855b;

    public AbstractC3067z(@NotNull Y delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f32855b = delegate;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.Y
    @NotNull
    /* JADX INFO: renamed from: T0 */
    public final Y Q0(boolean z10) {
        return z10 == N0() ? this : this.f32855b.Q0(z10).S0(L0());
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.Y
    @NotNull
    /* JADX INFO: renamed from: U0 */
    public final Y S0(@NotNull o0 newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return newAttributes != L0() ? new C3036a0(this, newAttributes) : this;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3066y
    @NotNull
    public final Y V0() {
        return this.f32855b;
    }
}
