package y;

import H.C0111y0;
import androidx.camera.camera2.internal.compat.quirk.CaptureIntentPreviewQuirk;
import androidx.camera.camera2.internal.compat.quirk.CrashWhenTakingPhotoWithAutoFlashAEModeQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailWithAutoFlashQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailedForVideoSnapshotQuirk;
import java.util.Iterator;
import x.AbstractC1880a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: y.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1908a {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f14087a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f14088b;

    public C1908a(C0111y0 c0111y0, int i6) {
        boolean z3;
        boolean z4;
        switch (i6) {
            case 1:
                Iterator it = c0111y0.c(CaptureIntentPreviewQuirk.class).iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((CaptureIntentPreviewQuirk) it.next()).a()) {
                            z3 = true;
                        }
                    } else {
                        z3 = false;
                    }
                }
                this.f14087a = z3;
                this.f14088b = c0111y0.a(ImageCaptureFailedForVideoSnapshotQuirk.class);
                return;
            default:
                this.f14087a = c0111y0.a(ImageCaptureFailWithAutoFlashQuirk.class);
                if (AbstractC1880a.f13997a.b(CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.class) != null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                this.f14088b = z4;
                return;
        }
    }
}
