package Nd;

import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.AbstractC3066y;
import p174kotlin.reflect.jvm.internal.impl.types.D0;
import p174kotlin.reflect.jvm.internal.impl.types.F0;
import p174kotlin.reflect.jvm.internal.impl.types.InterfaceC3062u;

/* JADX INFO: renamed from: Nd.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: typeEnhancement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0933i extends AbstractC3066y implements InterfaceC3062u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.types.Y f5208b;

    public C0933i(@NotNull p174kotlin.reflect.jvm.internal.impl.types.Y delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f5208b = delegate;
    }

    public static p174kotlin.reflect.jvm.internal.impl.types.Y Y0(p174kotlin.reflect.jvm.internal.impl.types.Y y10) {
        p174kotlin.reflect.jvm.internal.impl.types.Y yQ0 = y10.Q0(false);
        Intrinsics.checkNotNullParameter(y10, "<this>");
        return !D0.h(y10) ? yQ0 : new C0933i(yQ0);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.InterfaceC3062u
    public final boolean A0() {
        return true;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.InterfaceC3062u
    @NotNull
    public final F0 K(@NotNull p174kotlin.reflect.jvm.internal.impl.types.P replacement) {
        Intrinsics.checkNotNullParameter(replacement, "replacement");
        F0 f0P0 = replacement.P0();
        Intrinsics.checkNotNullParameter(f0P0, "<this>");
        if (!D0.h(f0P0) && !D0.g(f0P0)) {
            return f0P0;
        }
        if (f0P0 instanceof p174kotlin.reflect.jvm.internal.impl.types.Y) {
            return Y0((p174kotlin.reflect.jvm.internal.impl.types.Y) f0P0);
        }
        if (!(f0P0 instanceof p174kotlin.reflect.jvm.internal.impl.types.G)) {
            throw new NoWhenBranchMatchedException();
        }
        p174kotlin.reflect.jvm.internal.impl.types.G g10 = (p174kotlin.reflect.jvm.internal.impl.types.G) f0P0;
        return p174kotlin.reflect.jvm.internal.impl.types.A.g(p174kotlin.reflect.jvm.internal.impl.types.T.b(Y0(g10.f32697b), Y0(g10.f32698c)), p174kotlin.reflect.jvm.internal.impl.types.A.b(f0P0));
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3066y, p174kotlin.reflect.jvm.internal.impl.types.P
    public final boolean N0() {
        return false;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.Y, p174kotlin.reflect.jvm.internal.impl.types.F0
    public final F0 S0(p174kotlin.reflect.jvm.internal.impl.types.o0 newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return new C0933i(this.f5208b.S0(newAttributes));
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.Y
    @NotNull
    /* JADX INFO: renamed from: T0 */
    public final p174kotlin.reflect.jvm.internal.impl.types.Y Q0(boolean z10) {
        return z10 ? this.f5208b.Q0(true) : this;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.Y
    /* JADX INFO: renamed from: U0 */
    public final p174kotlin.reflect.jvm.internal.impl.types.Y S0(p174kotlin.reflect.jvm.internal.impl.types.o0 newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return new C0933i(this.f5208b.S0(newAttributes));
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3066y
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.types.Y V0() {
        return this.f5208b;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3066y
    public final AbstractC3066y X0(p174kotlin.reflect.jvm.internal.impl.types.Y delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        return new C0933i(delegate);
    }
}
