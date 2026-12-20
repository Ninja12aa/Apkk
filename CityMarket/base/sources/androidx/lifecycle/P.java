package androidx.lifecycle;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SingleGeneratedAdapterObserver.jvm.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/lifecycle/P;", "Landroidx/lifecycle/o;", "Landroidx/lifecycle/g;", "generatedAdapter", "<init>", "(Landroidx/lifecycle/g;)V", "lifecycle-common"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class P implements InterfaceC1492o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final InterfaceC1484g f15273a;

    public P(@NotNull InterfaceC1484g generatedAdapter) {
        Intrinsics.checkNotNullParameter(generatedAdapter, "generatedAdapter");
        this.f15273a = generatedAdapter;
    }

    @Override // androidx.lifecycle.InterfaceC1492o
    public final void b(@NotNull InterfaceC1494q source, @NotNull Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC1484g interfaceC1484g = this.f15273a;
        interfaceC1484g.a();
        interfaceC1484g.a();
    }
}
