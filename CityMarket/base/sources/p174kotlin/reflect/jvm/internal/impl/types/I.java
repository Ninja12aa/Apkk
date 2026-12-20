package p174kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.renderer.t;
import p174kotlin.reflect.jvm.internal.impl.renderer.y;
import p174kotlin.reflect.jvm.internal.impl.types.checker.g;

/* JADX INFO: compiled from: TypeWithEnhancement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class I extends G implements E0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final G f32699d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final P f32700e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(@NotNull G origin, @NotNull P enhancement) {
        super(origin.f32697b, origin.f32698c);
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(enhancement, "enhancement");
        this.f32699d = origin;
        this.f32700e = enhancement;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.E0
    public final F0 G0() {
        return this.f32699d;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.E0
    @NotNull
    public final P H() {
        return this.f32700e;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    public final P O0(g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        P pA = kotlinTypeRefiner.a(this.f32699d);
        Intrinsics.d(pA, "null cannot be cast to non-null type org.jetbrains.kotlin.types.FlexibleType");
        return new I((G) pA, kotlinTypeRefiner.a(this.f32700e));
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.F0
    @NotNull
    public final F0 Q0(boolean z10) {
        return A.g(this.f32699d.Q0(z10), this.f32700e.P0().Q0(z10));
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.F0
    /* JADX INFO: renamed from: R0 */
    public final F0 O0(g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        P pA = kotlinTypeRefiner.a(this.f32699d);
        Intrinsics.d(pA, "null cannot be cast to non-null type org.jetbrains.kotlin.types.FlexibleType");
        return new I((G) pA, kotlinTypeRefiner.a(this.f32700e));
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.F0
    @NotNull
    public final F0 S0(@NotNull o0 newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return A.g(this.f32699d.S0(newAttributes), this.f32700e);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.G
    @NotNull
    public final Y T0() {
        return this.f32699d.T0();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.G
    @NotNull
    public final String U0(@NotNull t renderer, @NotNull t options) {
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        Intrinsics.checkNotNullParameter(options, "options");
        y yVar = options.f32556e;
        yVar.getClass();
        return ((Boolean) yVar.f32602m.a(yVar, y.f32565Y[11])).booleanValue() ? renderer.X(this.f32700e) : this.f32699d.U0(renderer, options);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.G
    @NotNull
    public final String toString() {
        return "[@EnhancedForWarnings(" + this.f32700e + ")] " + this.f32699d;
    }
}
