package P2;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: P2.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0533s {
    public static final int a(int i6, int i7, int i8) {
        if (i8 > 0) {
            if (i6 < i7) {
                int i9 = i7 % i8;
                if (i9 < 0) {
                    i9 += i8;
                }
                int i10 = i6 % i8;
                if (i10 < 0) {
                    i10 += i8;
                }
                int i11 = (i9 - i10) % i8;
                if (i11 < 0) {
                    i11 += i8;
                }
                return i7 - i11;
            }
        } else if (i8 < 0) {
            if (i6 > i7) {
                int i12 = -i8;
                int i13 = i6 % i12;
                if (i13 < 0) {
                    i13 += i12;
                }
                int i14 = i7 % i12;
                if (i14 < 0) {
                    i14 += i12;
                }
                int i15 = (i13 - i14) % i12;
                if (i15 < 0) {
                    i15 += i12;
                }
                return i15 + i7;
            }
        } else {
            throw new IllegalArgumentException("Step is zero.");
        }
        return i7;
    }
}
