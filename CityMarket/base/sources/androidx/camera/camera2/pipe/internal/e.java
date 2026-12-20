package androidx.camera.camera2.pipe.internal;

import java.util.LinkedHashSet;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.G;

/* JADX INFO: compiled from: CameraGraphRequestListenersImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B#\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/camera/camera2/pipe/internal/e;", "", "Landroidx/camera/camera2/pipe/internal/q;", "sessionLock", "LH/o;", "graphProcessor", "Lte/G;", "graphScope", "<init>", "(Landroidx/camera/camera2/pipe/internal/q;LH/o;Lte/G;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final H.o f13203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final G f13204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Object f13205c;

    public e(@NotNull q sessionLock, @NotNull H.o graphProcessor, @NotNull G graphScope) {
        Intrinsics.checkNotNullParameter(sessionLock, "sessionLock");
        Intrinsics.checkNotNullParameter(graphProcessor, "graphProcessor");
        Intrinsics.checkNotNullParameter(graphScope, "graphScope");
        this.f13203a = graphProcessor;
        this.f13204b = graphScope;
        this.f13205c = new Object();
        new LinkedHashSet();
    }
}
