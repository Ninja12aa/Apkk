package androidx.lifecycle;

import android.os.Handler;
import android.os.Looper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ServiceLifecycleDispatcher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Landroidx/lifecycle/O;", "", "Landroidx/lifecycle/q;", "provider", "<init>", "(Landroidx/lifecycle/q;)V", "a", "lifecycle-service"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final C1495s f15267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Handler f15268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public a f15269c;

    /* JADX INFO: compiled from: ServiceLifecycleDispatcher.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/lifecycle/O$a;", "Ljava/lang/Runnable;", "Landroidx/lifecycle/s;", "registry", "Landroidx/lifecycle/Lifecycle$Event;", "event", "<init>", "(Landroidx/lifecycle/s;Landroidx/lifecycle/Lifecycle$Event;)V", "lifecycle-service"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final C1495s f15270a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final Lifecycle.Event f15271b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f15272c;

        public a(@NotNull C1495s registry, @NotNull Lifecycle.Event event) {
            Intrinsics.checkNotNullParameter(registry, "registry");
            Intrinsics.checkNotNullParameter(event, "event");
            this.f15270a = registry;
            this.f15271b = event;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f15272c) {
                return;
            }
            this.f15270a.f(this.f15271b);
            this.f15272c = true;
        }
    }

    public O(@NotNull InterfaceC1494q provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.f15267a = new C1495s(provider);
        this.f15268b = new Handler(Looper.getMainLooper());
    }

    public final void a(Lifecycle.Event event) {
        a aVar = this.f15269c;
        if (aVar != null) {
            aVar.run();
        }
        a aVar2 = new a(this.f15267a, event);
        this.f15269c = aVar2;
        this.f15268b.postAtFrontOfQueue(aVar2);
    }
}
