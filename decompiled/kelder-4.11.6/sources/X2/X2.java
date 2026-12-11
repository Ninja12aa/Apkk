package X2;

import B.AbstractC0020i;

/* loaded from: classes.dex */
public abstract class X2 {
    public static void a(int i5, Object[] objArr) {
        for (int i6 = 0; i6 < i5; i6++) {
            if (objArr[i6] == null) {
                throw new NullPointerException(AbstractC0020i.l(new StringBuilder(String.valueOf(i6).length() + 9), "at index ", i6));
            }
        }
    }
}
