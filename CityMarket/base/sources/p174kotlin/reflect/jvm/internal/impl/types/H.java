package p174kotlin.reflect.jvm.internal.impl.types;

import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import p141ie.d;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.renderer.t;
import p174kotlin.reflect.jvm.internal.impl.types.checker.g;
import p394yd.Y;

/* JADX INFO: compiled from: flexibleTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class H extends G implements InterfaceC3062u {

    /* JADX INFO: compiled from: flexibleTypes.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(@NotNull Y lowerBound, @NotNull Y upperBound) {
        super(lowerBound, upperBound);
        Intrinsics.checkNotNullParameter(lowerBound, "lowerBound");
        Intrinsics.checkNotNullParameter(upperBound, "upperBound");
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.InterfaceC3062u
    public final boolean A0() {
        Y y10 = this.f32697b;
        return (y10.M0().q() instanceof Y) && Intrinsics.a(y10.M0(), this.f32698c.M0());
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.InterfaceC3062u
    @NotNull
    public final F0 K(@NotNull P replacement) {
        F0 f0B;
        Intrinsics.checkNotNullParameter(replacement, "replacement");
        F0 f0P0 = replacement.P0();
        if (f0P0 instanceof G) {
            f0B = f0P0;
        } else {
            if (!(f0P0 instanceof Y)) {
                throw new NoWhenBranchMatchedException();
            }
            Y y10 = (Y) f0P0;
            f0B = T.b(y10, y10.Q0(true));
        }
        return A.c(f0B, f0P0);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.F0
    @NotNull
    public final F0 Q0(boolean z10) {
        return T.b(this.f32697b.Q0(z10), this.f32698c.Q0(z10));
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.F0
    @NotNull
    public final F0 S0(@NotNull o0 newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return T.b(this.f32697b.S0(newAttributes), this.f32698c.S0(newAttributes));
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.G
    @NotNull
    public final Y T0() {
        return this.f32697b;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.G
    @NotNull
    public final String U0(@NotNull t renderer, @NotNull t options) {
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        Intrinsics.checkNotNullParameter(options, "options");
        boolean zN = options.f32556e.n();
        Y y10 = this.f32698c;
        Y y11 = this.f32697b;
        if (!zN) {
            return renderer.E(renderer.X(y11), renderer.X(y10), d.e(this));
        }
        return "(" + renderer.X(y11) + ".." + renderer.X(y10) + ')';
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.F0
    @NotNull
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public final G O0(@NotNull g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        P pA = kotlinTypeRefiner.a(this.f32697b);
        Intrinsics.d(pA, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        P pA2 = kotlinTypeRefiner.a(this.f32698c);
        Intrinsics.d(pA2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new H((Y) pA, (Y) pA2);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.G
    @NotNull
    public final String toString() {
        return "(" + this.f32697b + ".." + this.f32698c + ')';
    }
}
