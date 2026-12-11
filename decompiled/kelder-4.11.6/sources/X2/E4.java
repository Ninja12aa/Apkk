package X2;

import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.analytics.FirebaseAnalytics;

/* loaded from: classes.dex */
public abstract class E4 {
    public static String a(int i5, String str, int i6) {
        if (i5 < 0) {
            return F4.a("%s (%s) must not be negative", str, Integer.valueOf(i5));
        }
        if (i6 >= 0) {
            return F4.a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i5), Integer.valueOf(i6));
        }
        throw new IllegalArgumentException(android.support.v4.media.session.a.l(i6, "negative size: "));
    }

    public static void b(boolean z2) {
        if (!z2) {
            throw new IllegalArgumentException();
        }
    }

    public static void c(boolean z2, String str, Object obj) {
        if (!z2) {
            throw new IllegalArgumentException(F4.a(str, obj));
        }
    }

    public static void d(int i5, int i6) {
        String a3;
        if (i5 < 0 || i5 >= i6) {
            if (i5 < 0) {
                a3 = F4.a("%s (%s) must not be negative", FirebaseAnalytics.Param.INDEX, Integer.valueOf(i5));
            } else {
                if (i6 < 0) {
                    throw new IllegalArgumentException(android.support.v4.media.session.a.l(i6, "negative size: "));
                }
                a3 = F4.a("%s (%s) must be less than size (%s)", FirebaseAnalytics.Param.INDEX, Integer.valueOf(i5), Integer.valueOf(i6));
            }
            throw new IndexOutOfBoundsException(a3);
        }
    }

    public static void e(ListenableFuture listenableFuture, String str, Object obj) {
        if (listenableFuture == null) {
            throw new NullPointerException(F4.a(str, obj));
        }
    }

    public static void f(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static void g(int i5, int i6) {
        if (i5 < 0 || i5 > i6) {
            throw new IndexOutOfBoundsException(a(i5, FirebaseAnalytics.Param.INDEX, i6));
        }
    }

    public static void h(int i5, int i6, int i7) {
        if (i5 < 0 || i6 < i5 || i6 > i7) {
            throw new IndexOutOfBoundsException((i5 < 0 || i5 > i7) ? a(i5, "start index", i7) : (i6 < 0 || i6 > i7) ? a(i6, "end index", i7) : F4.a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i6), Integer.valueOf(i5)));
        }
    }

    public static void i(boolean z2, String str) {
        if (!z2) {
            throw new IllegalStateException(str);
        }
    }
}
