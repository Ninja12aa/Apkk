package p174kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.checker.g;
import p378xd.j;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: StarProjectionImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3043d0 extends x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Y f32787a;

    public C3043d0(@NotNull j kotlinBuiltIns) {
        Intrinsics.checkNotNullParameter(kotlinBuiltIns, "kotlinBuiltIns");
        Y yP = kotlinBuiltIns.p();
        Intrinsics.checkNotNullExpressionValue(yP, "getNullableAnyType(...)");
        this.f32787a = yP;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.w0
    @NotNull
    public final Variance a() {
        return Variance.OUT_VARIANCE;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.w0
    @NotNull
    public final w0 b(@NotNull g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.w0
    public final boolean c() {
        return true;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.w0
    @NotNull
    public final P getType() {
        return this.f32787a;
    }
}
