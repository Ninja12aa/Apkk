package F;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ThreadConfigModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LF/F;", "", "Landroidx/camera/camera2/pipe/h$g;", "threadConfig", "<init>", "(Landroidx/camera/camera2/pipe/h$g;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.h.g f1820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1823d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1824e;

    public F(@NotNull androidx.camera.camera2.pipe.h.g threadConfig) {
        Intrinsics.checkNotNullParameter(threadConfig, "threadConfig");
        this.f1820a = threadConfig;
        this.f1821b = Math.max(4, Runtime.getRuntime().availableProcessors() - 2);
        this.f1822c = 4;
        this.f1823d = -3;
        this.f1824e = -1;
    }
}
