package p174kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.checker.g;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TypeWithEnhancement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3038b0 extends AbstractC3066y implements E0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Y f32748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final P f32749c;

    public C3038b0(@NotNull Y delegate, @NotNull P enhancement) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(enhancement, "enhancement");
        this.f32748b = delegate;
        this.f32749c = enhancement;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.E0
    public final F0 G0() {
        return this.f32748b;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.E0
    @NotNull
    public final P H() {
        return this.f32749c;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.Y
    @NotNull
    /* JADX INFO: renamed from: T0 */
    public final Y Q0(boolean z10) {
        F0 f0G = A.g(this.f32748b.Q0(z10), this.f32749c.P0().Q0(z10));
        Intrinsics.d(f0G, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (Y) f0G;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.Y
    @NotNull
    /* JADX INFO: renamed from: U0 */
    public final Y S0(@NotNull o0 newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        F0 f0G = A.g(this.f32748b.S0(newAttributes), this.f32749c);
        Intrinsics.d(f0G, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (Y) f0G;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3066y
    @NotNull
    public final Y V0() {
        return this.f32748b;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3066y
    public final AbstractC3066y X0(Y delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        return new C3038b0(delegate, this.f32749c);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3066y
    @NotNull
    /* JADX INFO: renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public final C3038b0 O0(@NotNull g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        P pA = kotlinTypeRefiner.a(this.f32748b);
        Intrinsics.d(pA, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new C3038b0((Y) pA, kotlinTypeRefiner.a(this.f32749c));
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.Y
    @NotNull
    public final String toString() {
        return "[@EnhancedForWarnings(" + this.f32749c + ")] " + this.f32748b;
    }
}
