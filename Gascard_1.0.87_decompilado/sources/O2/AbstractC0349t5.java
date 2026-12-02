package O2;

import B.AbstractC0025m0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.t5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0349t5 {
    public static void a(int i6) {
        if (2 <= i6 && i6 < 37) {
            return;
        }
        StringBuilder p6 = AbstractC0025m0.p("radix ", i6, " was not in valid range ");
        p6.append(new L5.d(2, 36, 1));
        throw new IllegalArgumentException(p6.toString());
    }
}
