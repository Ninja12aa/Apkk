package androidx.lifecycle;

import android.app.Activity;
import androidx.lifecycle.L;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class K {
    public static void a(Activity activity) {
        G5.i.f("activity", activity);
        activity.registerActivityLifecycleCallbacks(new L.a());
    }
}
