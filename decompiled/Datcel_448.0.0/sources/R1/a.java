package R1;

import android.os.Trace;

/* loaded from: classes.dex */
public abstract class a {
    public static void a(int i9, String str) {
        Trace.beginAsyncSection(str, i9);
    }

    public static void b(int i9, String str) {
        Trace.endAsyncSection(str, i9);
    }

    public static boolean c() {
        return Trace.isEnabled();
    }
}
