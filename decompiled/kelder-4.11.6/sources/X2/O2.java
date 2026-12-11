package X2;

import java.io.Closeable;

/* loaded from: classes.dex */
public abstract class O2 {
    public static final void a(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                r.a(th, th2);
            }
        }
    }
}
