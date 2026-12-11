package Y2;

import android.util.Log;
import java.util.List;

/* loaded from: classes.dex */
public abstract class S4 {
    public static final List a(Throwable th) {
        return G4.l.f(th.getClass().getSimpleName(), th.toString(), "Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
    }
}
