package P2;

import B.AbstractC0025m0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: P2.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0462g {
    public static int a(int i6) {
        if (i6 != 0) {
            if (i6 != 90) {
                if (i6 != 180) {
                    if (i6 == 270) {
                        return 3;
                    }
                    throw new IllegalArgumentException(AbstractC0025m0.i(i6, "Invalid rotation: "));
                }
                return 2;
            }
            return 1;
        }
        return 0;
    }
}
