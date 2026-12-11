package y;

import B.D;
import androidx.camera.camera2.internal.compat.quirk.AutoFlashUnderExposedQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureIntentPreviewQuirk;
import androidx.camera.camera2.internal.compat.quirk.CrashWhenTakingPhotoWithAutoFlashAEModeQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailWithAutoFlashQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailedForVideoSnapshotQuirk;
import java.util.Iterator;
import x.AbstractC1845a;

/* renamed from: y.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1887a {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f12633a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f12634b;

    public C1887a(D d4, int i5) {
        boolean z2;
        switch (i5) {
            case 1:
                this.f12634b = false;
                this.f12633a = d4.c(AutoFlashUnderExposedQuirk.class) != null;
                break;
            case 2:
                Iterator it = d4.d(CaptureIntentPreviewQuirk.class).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z2 = false;
                    } else if (((CaptureIntentPreviewQuirk) it.next()).c()) {
                        z2 = true;
                    }
                }
                this.f12633a = z2;
                this.f12634b = d4.b(ImageCaptureFailedForVideoSnapshotQuirk.class);
                break;
            default:
                this.f12633a = d4.b(ImageCaptureFailWithAutoFlashQuirk.class);
                this.f12634b = AbstractC1845a.f12383a.c(CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.class) != null;
                break;
        }
    }
}
