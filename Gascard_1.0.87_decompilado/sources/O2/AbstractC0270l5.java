package O2;

import B.AbstractC0025m0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.l5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0270l5 {
    public static void a(int i6, Object[] objArr) {
        for (int i7 = 0; i7 < i6; i7++) {
            if (objArr[i7] == null) {
                throw new NullPointerException(AbstractC0025m0.i(i7, "at index "));
            }
        }
    }
}
