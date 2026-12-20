package androidx.camera.core.internal.compat.quirk;

import O.e0;
import android.os.Build;
import androidx.camera.core.U;
import androidx.camera.core.UseCase;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.v;
import androidx.camera.core.l0;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class ImageCaptureFailedForSpecificCombinationQuirk implements e0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashSet f13857b = new HashSet(Arrays.asList("pixel 4a", "pixel 4a (5g)", "pixel 5", "pixel 5a"));

    public static boolean c() {
        return "google".equalsIgnoreCase(Build.BRAND) && f13857b.contains(Build.MODEL.toLowerCase());
    }

    public static boolean d(LinkedHashSet linkedHashSet) {
        if (linkedHashSet.size() != 3) {
            return false;
        }
        Iterator it = linkedHashSet.iterator();
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        while (it.hasNext()) {
            UseCase useCase = (UseCase) it.next();
            if (useCase instanceof l0) {
                z10 = true;
            } else if (useCase instanceof U) {
                z12 = true;
            } else if (useCase.f13575h.b(v.f13845J)) {
                z11 = useCase.f13575h.D() == UseCaseConfigFactory.CaptureType.VIDEO_CAPTURE;
            }
        }
        return z10 && z11 && z12;
    }
}
