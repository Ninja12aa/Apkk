package androidx.camera.camera2.pipe.compat;

import E.C0575p;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptyMap;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FrameMetadata.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/camera/camera2/pipe/compat/o;", "LE/y;", "Landroid/hardware/camera2/CaptureResult;", "captureResult", "LE/p;", "camera", "<init>", "(Landroid/hardware/camera2/CaptureResult;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1388o implements E.y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final CaptureResult f13011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f13012b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final EmptyMap f13013c;

    private C1388o(CaptureResult captureResult, String camera) {
        Intrinsics.checkNotNullParameter(captureResult, "captureResult");
        Intrinsics.checkNotNullParameter(camera, "camera");
        this.f13011a = captureResult;
        this.f13012b = camera;
        this.f13013c = p174kotlin.collections.I.f();
    }

    public /* synthetic */ C1388o(CaptureResult captureResult, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(captureResult, str);
    }

    @Override // E.y
    public final long M0() {
        return this.f13011a.getFrameNumber();
    }

    @Override // E.y
    public final Object Q(@NotNull CaptureResult.Key key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object objF0 = f0(key);
        if (objF0 == null) {
            return -1L;
        }
        return objF0;
    }

    @Override // E.y
    @Nullable
    public final <T> T f0(@NotNull CaptureResult.Key<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f13013c.getClass();
        return (T) this.f13011a.get(key);
    }

    @Override // E.U
    @Nullable
    public final <T> T l(@NotNull p174kotlin.reflect.c<T> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        p174kotlin.jvm.internal.K k10 = p174kotlin.jvm.internal.J.f31221a;
        boolean zA = Intrinsics.a(type, k10.b(CaptureResult.class));
        T t10 = (T) this.f13011a;
        if (zA) {
            Intrinsics.d(t10, "null cannot be cast to non-null type T of androidx.camera.camera2.pipe.compat.AndroidFrameMetadata.unwrapAs");
            return t10;
        }
        if (!Intrinsics.a(type, k10.b(TotalCaptureResult.class)) || t10 == null) {
            return null;
        }
        return t10;
    }

    @NotNull
    public final String toString() {
        return "FrameMetadata(camera: " + ((Object) C0575p.c(this.f13012b)) + ", frameNumber: " + this.f13011a.getFrameNumber() + ')';
    }
}
