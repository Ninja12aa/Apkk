package androidx.lifecycle;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.lifecycle.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LifecycleService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/lifecycle/u;", "Landroid/app/Service;", "Landroidx/lifecycle/q;", "<init>", "()V", "lifecycle-service"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class ServiceC1497u extends Service implements InterfaceC1494q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final O f15324a = new O(this);

    @Override // androidx.lifecycle.InterfaceC1494q
    @NotNull
    public final Lifecycle getLifecycle() {
        return this.f15324a.f15267a;
    }

    @Override // android.app.Service
    @Nullable
    public final IBinder onBind(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        O o10 = this.f15324a;
        o10.getClass();
        o10.a(Lifecycle.Event.ON_START);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        O o10 = this.f15324a;
        o10.getClass();
        o10.a(Lifecycle.Event.ON_CREATE);
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        O o10 = this.f15324a;
        o10.getClass();
        o10.a(Lifecycle.Event.ON_STOP);
        o10.a(Lifecycle.Event.ON_DESTROY);
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onStart(@Nullable Intent intent, int i10) {
        O o10 = this.f15324a;
        o10.getClass();
        o10.a(Lifecycle.Event.ON_START);
        super.onStart(intent, i10);
    }
}
