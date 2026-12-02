package B0;

import B.AbstractC0025m0;
import android.view.View;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class m0 {
    public static o0 a(View view) {
        G5.i.f("<this>", view);
        if (view.getAlpha() == 0.0f && view.getVisibility() == 0) {
            return o0.INVISIBLE;
        }
        return b(view.getVisibility());
    }

    public static o0 b(int i6) {
        if (i6 != 0) {
            if (i6 != 4) {
                if (i6 == 8) {
                    return o0.GONE;
                }
                throw new IllegalArgumentException(AbstractC0025m0.i(i6, "Unknown visibility "));
            }
            return o0.INVISIBLE;
        }
        return o0.VISIBLE;
    }
}
