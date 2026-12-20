package Ud;

import java.util.Collection;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p174kotlin.reflect.jvm.internal.impl.types.checker.n;
import p174kotlin.reflect.jvm.internal.impl.types.w0;
import p378xd.j;
import p394yd.InterfaceC3366d;
import p394yd.Y;

/* JADX INFO: compiled from: CapturedTypeConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final w0 f8402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public n f8403b;

    public c(@NotNull w0 projection) {
        Intrinsics.checkNotNullParameter(projection, "projection");
        this.f8402a = projection;
        projection.a();
        Variance variance = Variance.INVARIANT;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
    @NotNull
    public final List<Y> getParameters() {
        return EmptyList.f31207a;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
    @NotNull
    public final Collection<P> n() {
        w0 w0Var = this.f8402a;
        P type = w0Var.a() == Variance.OUT_VARIANCE ? w0Var.getType() : p().p();
        Intrinsics.c(type);
        return C2979o.c(type);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
    @NotNull
    public final j p() {
        j jVarP = this.f8402a.getType().M0().p();
        Intrinsics.checkNotNullExpressionValue(jVarP, "getBuiltIns(...)");
        return jVarP;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
    public final /* bridge */ /* synthetic */ InterfaceC3366d q() {
        return null;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
    public final boolean r() {
        return false;
    }

    @NotNull
    public final String toString() {
        return "CapturedTypeConstructor(" + this.f8402a + ')';
    }

    @Override // Ud.b
    @NotNull
    public final w0 u() {
        return this.f8402a;
    }
}
