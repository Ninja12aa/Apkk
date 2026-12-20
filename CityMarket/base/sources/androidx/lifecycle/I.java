package androidx.lifecycle;

import io.flutter.plugins.firebase.crashlytics.Constants;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SavedStateHandleController.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/lifecycle/I;", "Landroidx/lifecycle/o;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "", Constants.KEY, "Landroidx/lifecycle/G;", "handle", "<init>", "(Ljava/lang/String;Landroidx/lifecycle/G;)V", "lifecycle-viewmodel-savedstate"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class I implements InterfaceC1492o, AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f15246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final G f15247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f15248c;

    public I(@NotNull String key, @NotNull G handle) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(handle, "handle");
        this.f15246a = key;
        this.f15247b = handle;
    }

    public final void a(@NotNull Lifecycle lifecycle, @NotNull p255q1.c registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        if (this.f15248c) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.f15248c = true;
        lifecycle.a(this);
        registry.c(this.f15246a, this.f15247b.f15244a.f16451e);
    }

    @Override // androidx.lifecycle.InterfaceC1492o
    public final void b(@NotNull InterfaceC1494q source, @NotNull Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_DESTROY) {
            this.f15248c = false;
            source.getLifecycle().c(this);
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
