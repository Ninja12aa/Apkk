package androidx.lifecycle;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SavedStateHandleSupport.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/lifecycle/H;", "Landroidx/lifecycle/o;", "Landroidx/lifecycle/K;", "provider", "<init>", "(Landroidx/lifecycle/K;)V", "lifecycle-viewmodel-savedstate"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class H implements InterfaceC1492o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final K f15245a;

    public H(@NotNull K provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.f15245a = provider;
    }

    @Override // androidx.lifecycle.InterfaceC1492o
    public final void b(@NotNull InterfaceC1494q source, @NotNull Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_CREATE) {
            source.getLifecycle().c(this);
            this.f15245a.b();
        } else {
            throw new IllegalStateException(("Next event must be ON_CREATE, it was " + event).toString());
        }
    }
}
