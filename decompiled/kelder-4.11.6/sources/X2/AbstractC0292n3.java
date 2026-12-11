package X2;

import com.google.firebase.analytics.FirebaseAnalytics;

/* renamed from: X2.n3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0292n3 {
    public static void a(int i5, int i6) {
        String a3;
        if (i5 < 0 || i5 >= i6) {
            if (i5 < 0) {
                a3 = AbstractC0298o3.a("%s (%s) must not be negative", FirebaseAnalytics.Param.INDEX, Integer.valueOf(i5));
            } else {
                if (i6 < 0) {
                    throw new IllegalArgumentException(android.support.v4.media.session.a.l(i6, "negative size: "));
                }
                a3 = AbstractC0298o3.a("%s (%s) must be less than size (%s)", FirebaseAnalytics.Param.INDEX, Integer.valueOf(i5), Integer.valueOf(i6));
            }
            throw new IndexOutOfBoundsException(a3);
        }
    }

    public static void b(int i5, int i6) {
        if (i5 < 0 || i5 > i6) {
            throw new IndexOutOfBoundsException(d(i5, FirebaseAnalytics.Param.INDEX, i6));
        }
    }

    public static void c(int i5, int i6, int i7) {
        if (i5 < 0 || i6 < i5 || i6 > i7) {
            throw new IndexOutOfBoundsException((i5 < 0 || i5 > i7) ? d(i5, "start index", i7) : (i6 < 0 || i6 > i7) ? d(i6, "end index", i7) : AbstractC0298o3.a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i6), Integer.valueOf(i5)));
        }
    }

    public static String d(int i5, String str, int i6) {
        if (i5 < 0) {
            return AbstractC0298o3.a("%s (%s) must not be negative", str, Integer.valueOf(i5));
        }
        if (i6 >= 0) {
            return AbstractC0298o3.a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i5), Integer.valueOf(i6));
        }
        throw new IllegalArgumentException(android.support.v4.media.session.a.l(i6, "negative size: "));
    }
}
