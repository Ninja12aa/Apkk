package p174kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;
import p141ie.d;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.renderer.t;
import p174kotlin.reflect.jvm.internal.impl.types.checker.g;
import p378xd.j;

/* JADX INFO: compiled from: dynamicTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C extends G {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final o0 f32688d;

    /* JADX WARN: Illegal instructions before constructor call */
    public C(@NotNull j builtIns, @NotNull o0 attributes) {
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Y yO = builtIns.o();
        Intrinsics.checkNotNullExpressionValue(yO, "getNothingType(...)");
        Y yP = builtIns.p();
        Intrinsics.checkNotNullExpressionValue(yP, "getNullableAnyType(...)");
        super(yO, yP);
        this.f32688d = attributes;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.G, p174kotlin.reflect.jvm.internal.impl.types.P
    @NotNull
    public final o0 L0() {
        return this.f32688d;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.G, p174kotlin.reflect.jvm.internal.impl.types.P
    public final boolean N0() {
        return false;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    public final P O0(g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.F0
    public final F0 Q0(boolean z10) {
        return this;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.F0
    public final F0 R0(g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.F0
    public final F0 S0(o0 newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return new C(d.e(this.f32698c), newAttributes);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.G
    @NotNull
    public final Y T0() {
        return this.f32698c;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.G
    @NotNull
    public final String U0(@NotNull t renderer, @NotNull t options) {
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        Intrinsics.checkNotNullParameter(options, "options");
        return "dynamic";
    }
}
