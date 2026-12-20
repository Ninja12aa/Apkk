package A;

import O.i0;
import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.compat.quirk.CaptureIntentPreviewQuirk;
import androidx.camera.camera2.compat.quirk.ImageCaptureFailedForVideoSnapshotQuirk;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TemplateParamsOverride.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LA/I;", "LA/G;", "LO/i0;", "quirks", "<init>", "(LO/i0;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class I implements G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f10a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f11b;

    public I(@NotNull i0 quirks) {
        Intrinsics.checkNotNullParameter(quirks, "quirks");
        CaptureIntentPreviewQuirk.f11598a.getClass();
        this.f10a = CaptureIntentPreviewQuirk.a.a(quirks);
        this.f11b = quirks.a(ImageCaptureFailedForVideoSnapshotQuirk.class);
    }

    @Override // A.G
    @NotNull
    public final Map<CaptureRequest.Key<?>, Object> a(@Nullable E.N n10) {
        if (n10 != null && n10.f1348a == 3 && this.f10a) {
            return p174kotlin.collections.H.d(new Pair(CaptureRequest.CONTROL_CAPTURE_INTENT, 1));
        }
        return (n10 != null && n10.f1348a == 4 && this.f11b) ? p174kotlin.collections.H.d(new Pair(CaptureRequest.CONTROL_CAPTURE_INTENT, 2)) : p174kotlin.collections.I.f();
    }
}
