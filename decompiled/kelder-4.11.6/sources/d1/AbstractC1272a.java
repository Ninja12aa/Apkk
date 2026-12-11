package d1;

import android.os.Trace;

/* renamed from: d1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1272a {
    public static void a(String str, int i5) {
        Trace.beginAsyncSection(str, i5);
    }

    public static void b(String str, int i5) {
        Trace.endAsyncSection(str, i5);
    }

    public static boolean c() {
        return Trace.isEnabled();
    }

    public static void d(int i5, String str) {
        Trace.setCounter(str, i5);
    }
}
