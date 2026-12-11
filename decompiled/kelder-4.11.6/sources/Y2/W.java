package Y2;

/* loaded from: classes.dex */
public abstract class W {
    public static void a(int i5, Object[] objArr) {
        for (int i6 = 0; i6 < i5; i6++) {
            if (objArr[i6] == null) {
                throw new NullPointerException(android.support.v4.media.session.a.l(i6, "at index "));
            }
        }
    }
}
