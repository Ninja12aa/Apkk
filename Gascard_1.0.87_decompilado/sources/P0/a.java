package P0;

import android.os.Trace;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class a {
    public static void a(int i6, String str) {
        Trace.beginAsyncSection(str, i6);
    }

    public static void b(int i6, String str) {
        Trace.endAsyncSection(str, i6);
    }

    public static boolean c() {
        return Trace.isEnabled();
    }

    public static void d(int i6, String str) {
        Trace.setCounter(str, i6);
    }
}
