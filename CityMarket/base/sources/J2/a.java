package J2;

import A3.f;
import android.os.Handler;
import android.os.Looper;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConcurrentHandlerHolder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J!\u0010\u001c\u001a\u0002H\u001d\"\u0004\b\u0000\u0010\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u001d0\u001fH\u0016¢\u0006\u0002\u0010 J\u0010\u0010!\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\"\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010#\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013¨\u0006$"}, d2 = {"Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "", "coreHandler", "Lcom/emarsys/core/handler/SdkHandler;", "networkHandler", "backgroundHandler", "<init>", "(Lcom/emarsys/core/handler/SdkHandler;Lcom/emarsys/core/handler/SdkHandler;Lcom/emarsys/core/handler/SdkHandler;)V", "getCoreHandler", "()Lcom/emarsys/core/handler/SdkHandler;", "getNetworkHandler", "getBackgroundHandler", "uiHandler", "Landroid/os/Handler;", "getUiHandler", "()Landroid/os/Handler;", "coreLooper", "Landroid/os/Looper;", "getCoreLooper", "()Landroid/os/Looper;", "networkLooper", "getNetworkLooper", "backgroundLooper", "getBackgroundLooper", "post", "", "runnable", "Ljava/lang/Runnable;", "run", "T", "callable", "Lcom/emarsys/core/Callable;", "(Lcom/emarsys/core/Callable;)Ljava/lang/Object;", "postOnMain", "postOnNetwork", "postOnBackground", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final b f3391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final b f3392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final b f3393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Handler f3394d;

    public a(@NotNull b coreHandler, @NotNull b networkHandler, @NotNull b backgroundHandler) {
        Intrinsics.checkNotNullParameter(coreHandler, "coreHandler");
        Intrinsics.checkNotNullParameter(networkHandler, "networkHandler");
        Intrinsics.checkNotNullParameter(backgroundHandler, "backgroundHandler");
        this.f3391a = coreHandler;
        this.f3392b = networkHandler;
        this.f3393c = backgroundHandler;
        this.f3394d = new Handler(Looper.getMainLooper());
        Intrinsics.checkNotNullExpressionValue(coreHandler.f3395a.getLooper(), "getLooper(...)");
        Intrinsics.checkNotNullExpressionValue(networkHandler.f3395a.getLooper(), "getLooper(...)");
        Intrinsics.checkNotNullExpressionValue(backgroundHandler.f3395a.getLooper(), "getLooper(...)");
    }

    public final void a(@NotNull Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        b bVar = this.f3391a;
        if (bVar.f3395a.getLooper().getThread().getState() != Thread.State.TERMINATED) {
            bVar.a(runnable);
        } else {
            b(new f(4, this, runnable));
        }
    }

    public final void b(@NotNull Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.f3394d.post(runnable);
    }
}
