package androidx.camera.core.internal.compat.quirk;

import B.C0003b0;
import B.L0;
import B.t0;
import H.InterfaceC0103u0;
import H.W0;
import H.Y0;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class ImageCaptureFailedForSpecificCombinationQuirk implements InterfaceC0103u0 {

    /* renamed from: a, reason: collision with root package name */
    public static final HashSet f5778a = new HashSet(Arrays.asList("pixel 4a", "pixel 4a (5g)", "pixel 5", "pixel 5a"));

    public static boolean b(LinkedHashSet linkedHashSet) {
        if (linkedHashSet.size() == 3) {
            Iterator it = linkedHashSet.iterator();
            boolean z3 = false;
            boolean z4 = false;
            boolean z6 = false;
            while (it.hasNext()) {
                L0 l02 = (L0) it.next();
                if (l02 instanceof t0) {
                    z3 = true;
                } else if (l02 instanceof C0003b0) {
                    z6 = true;
                } else if (l02.f150g.d(W0.f1240D)) {
                    if (l02.f150g.m() == Y0.VIDEO_CAPTURE) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                }
            }
            if (z3 && z4 && z6) {
                return true;
            }
        }
        return false;
    }
}
