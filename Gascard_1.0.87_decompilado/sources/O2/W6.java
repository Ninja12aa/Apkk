package O2;

import android.content.Context;
import android.os.Process;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class W6 {
    public static boolean a(Context context) {
        io.sentry.util.a.s("The application context is required.", context);
        if (context.checkPermission("android.permission.ACCESS_NETWORK_STATE", Process.myPid(), Process.myUid()) == 0) {
            return true;
        }
        return false;
    }
}
