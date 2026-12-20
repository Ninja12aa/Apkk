package p174kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.checker.g;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SpecialTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3035a extends AbstractC3066y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Y f32745b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Y f32746c;

    public C3035a(@NotNull Y delegate, @NotNull Y abbreviation) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(abbreviation, "abbreviation");
        this.f32745b = delegate;
        this.f32746c = abbreviation;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.Y
    @NotNull
    /* JADX INFO: renamed from: U0 */
    public final Y S0(@NotNull o0 newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return new C3035a(this.f32745b.S0(newAttributes), this.f32746c);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3066y
    @NotNull
    public final Y V0() {
        return this.f32745b;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3066y
    public final AbstractC3066y X0(Y delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        return new C3035a(delegate, this.f32746c);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.Y
    @NotNull
    /* JADX INFO: renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public final C3035a Q0(boolean z10) {
        return new C3035a(this.f32745b.Q0(z10), this.f32746c.Q0(z10));
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3066y
    @NotNull
    /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final C3035a O0(@NotNull g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        P pA = kotlinTypeRefiner.a(this.f32745b);
        Intrinsics.d(pA, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        P pA2 = kotlinTypeRefiner.a(this.f32746c);
        Intrinsics.d(pA2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new C3035a((Y) pA, (Y) pA2);
    }
}
