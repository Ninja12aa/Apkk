package p394yd;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: yd.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DescriptorVisibility.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3374l extends AbstractC3377o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final i0 f38041a;

    public AbstractC3374l(@NotNull i0 delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f38041a = delegate;
    }

    @Override // p394yd.AbstractC3377o
    @NotNull
    public final i0 a() {
        return this.f38041a;
    }

    @Override // p394yd.AbstractC3377o
    @NotNull
    public final String b() {
        return this.f38041a.b();
    }

    @Override // p394yd.AbstractC3377o
    @NotNull
    public final AbstractC3377o d() {
        AbstractC3377o abstractC3377oG = C3376n.g(this.f38041a.c());
        Intrinsics.checkNotNullExpressionValue(abstractC3377oG, "toDescriptorVisibility(...)");
        return abstractC3377oG;
    }
}
