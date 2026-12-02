package D;

import B.C0003b0;
import B.L0;
import B.t0;
import G5.i;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e {
    public static g a(L0 l02) {
        i.f("<this>", l02);
        if (l02 instanceof t0) {
            return g.PREVIEW;
        }
        if (l02 instanceof C0003b0) {
            return g.IMAGE_CAPTURE;
        }
        if (L.g.z(l02)) {
            return g.VIDEO_CAPTURE;
        }
        if (l02 instanceof T.e) {
            return g.STREAM_SHARING;
        }
        return g.UNDEFINED;
    }
}
