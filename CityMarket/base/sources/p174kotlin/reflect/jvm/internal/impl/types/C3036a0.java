package p174kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KotlinTypeFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3036a0 extends AbstractC3067z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final o0 f32747c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3036a0(@NotNull Y delegate, @NotNull o0 attributes) {
        super(delegate);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        this.f32747c = attributes;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3066y, p174kotlin.reflect.jvm.internal.impl.types.P
    @NotNull
    public final o0 L0() {
        return this.f32747c;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3066y
    public final AbstractC3066y X0(Y delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        return new C3036a0(delegate, this.f32747c);
    }
}
