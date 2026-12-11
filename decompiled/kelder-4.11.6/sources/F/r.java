package F;

import Y2.AbstractC0527s0;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.io.File;

/* loaded from: classes.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    public static volatile Handler f1471a;

    public static final File a(Context context, String fileName) {
        kotlin.jvm.internal.l.f(context, "<this>");
        kotlin.jvm.internal.l.f(fileName, "fileName");
        return new File(context.getApplicationContext().getFilesDir(), "datastore/".concat(fileName));
    }

    public static Handler b() {
        if (f1471a != null) {
            return f1471a;
        }
        synchronized (r.class) {
            try {
                if (f1471a == null) {
                    f1471a = AbstractC0527s0.a(Looper.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f1471a;
    }
}
