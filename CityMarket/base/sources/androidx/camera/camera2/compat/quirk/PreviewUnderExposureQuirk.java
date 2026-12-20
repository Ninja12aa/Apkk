package androidx.camera.camera2.compat.quirk;

import O.e0;
import android.annotation.SuppressLint;
import android.os.Build;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.text.n;

/* JADX INFO: compiled from: PreviewUnderExposureQuirk.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/compat/quirk/PreviewUnderExposureQuirk;", "LO/e0;", "<init>", "()V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"CameraXQuirksClassDetector"})
public final class PreviewUnderExposureQuirk implements e0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final PreviewUnderExposureQuirk f11665b = new PreviewUnderExposureQuirk();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f11666c = n.j(Build.BRAND, "TCL", true);

    private PreviewUnderExposureQuirk() {
    }
}
