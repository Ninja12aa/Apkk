package y3;

import android.app.Activity;
import android.os.Build;
import com.google.firebase.messaging.Constants;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f36248a = new b();

    private b() {
    }

    public static final void a(Activity activity, int i10, int i11) {
        aa.k.f(activity, Constants.MessagePayloadKeys.FROM);
        if (Build.VERSION.SDK_INT >= 34) {
            activity.overrideActivityTransition(1, i10, i11);
        } else {
            activity.overridePendingTransition(i10, i11);
        }
    }

    public static final void b(Activity activity, int i10, int i11) {
        aa.k.f(activity, Constants.MessagePayloadKeys.FROM);
        if (Build.VERSION.SDK_INT >= 34) {
            activity.overrideActivityTransition(0, i10, i11);
        } else {
            activity.overridePendingTransition(i10, i11);
        }
    }
}
