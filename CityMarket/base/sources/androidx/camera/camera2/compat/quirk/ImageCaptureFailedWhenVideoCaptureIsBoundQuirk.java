package androidx.camera.camera2.compat.quirk;

import O.e0;
import android.annotation.SuppressLint;
import android.os.Build;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ImageCaptureFailedWhenVideoCaptureIsBoundQuirk.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Landroidx/camera/camera2/compat/quirk/ImageCaptureFailedWhenVideoCaptureIsBoundQuirk;", "Landroidx/camera/camera2/compat/quirk/CaptureIntentPreviewQuirk;", "", "<init>", "()V", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"CameraXQuirksClassDetector"})
public final class ImageCaptureFailedWhenVideoCaptureIsBoundQuirk implements CaptureIntentPreviewQuirk, e0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f11639b = new a(null);

    /* JADX INFO: compiled from: ImageCaptureFailedWhenVideoCaptureIsBoundQuirk.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/compat/quirk/ImageCaptureFailedWhenVideoCaptureIsBoundQuirk$a;", "", "<init>", "()V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // androidx.camera.camera2.compat.quirk.CaptureIntentPreviewQuirk
    public final boolean b() {
        f11639b.getClass();
        p396z.a aVar = p396z.a.f38129a;
        aVar.getClass();
        if (!p396z.a.a("Blu") || !"studio x10".equalsIgnoreCase(Build.MODEL)) {
            aVar.getClass();
            if (!p396z.a.a("Itel") || !"itel w6004".equalsIgnoreCase(Build.MODEL)) {
                aVar.getClass();
                if (!p396z.a.a("Vivo") || !"vivo 1805".equalsIgnoreCase(Build.MODEL)) {
                    aVar.getClass();
                    if (!p396z.a.a("Positivo") || !"twist 2 pro".equalsIgnoreCase(Build.MODEL)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
