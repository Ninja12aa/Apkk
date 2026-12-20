package androidx.camera.camera2.pipe.compat;

import android.hardware.camera2.CaptureFailure;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AndroidCaptureFailure.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/camera/camera2/pipe/compat/i;", "LE/K;", "LE/L;", "requestMetadata", "Landroid/hardware/camera2/CaptureFailure;", "captureFailure", "<init>", "(LE/L;Landroid/hardware/camera2/CaptureFailure;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1376i implements E.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final E.L f12927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final CaptureFailure f12928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f12929c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f12930d;

    public C1376i(@NotNull E.L requestMetadata, @NotNull CaptureFailure captureFailure) {
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        Intrinsics.checkNotNullParameter(captureFailure, "captureFailure");
        this.f12927a = requestMetadata;
        this.f12928b = captureFailure;
        captureFailure.getFrameNumber();
        this.f12929c = captureFailure.getReason();
        this.f12930d = captureFailure.wasImageCaptured();
    }

    @Override // E.K
    /* JADX INFO: renamed from: E, reason: from getter */
    public final int getF12929c() {
        return this.f12929c;
    }

    @Override // E.U
    @Nullable
    public final <T> T l(@NotNull p174kotlin.reflect.c<T> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.a(type, p174kotlin.jvm.internal.J.f31221a.b(CaptureFailure.class))) {
            return (T) this.f12928b;
        }
        return null;
    }

    @Override // E.K
    /* JADX INFO: renamed from: w, reason: from getter */
    public final boolean getF12930d() {
        return this.f12930d;
    }
}
