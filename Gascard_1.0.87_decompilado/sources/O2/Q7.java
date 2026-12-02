package O2;

import B.AbstractC0025m0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class Q7 {
    public static void a(int i6, int i7, int i8) {
        if (i6 >= 0 && i7 <= i8) {
            if (i6 <= i7) {
                return;
            } else {
                throw new IllegalArgumentException(AbstractC0025m0.h(i6, i7, "fromIndex: ", " > toIndex: "));
            }
        }
        throw new IndexOutOfBoundsException("fromIndex: " + i6 + ", toIndex: " + i7 + ", size: " + i8);
    }
}
