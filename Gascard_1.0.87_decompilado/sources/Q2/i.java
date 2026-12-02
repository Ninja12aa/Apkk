package Q2;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i extends h {

    /* renamed from: e, reason: collision with root package name */
    public final WeakReference f3859e;

    /* renamed from: f, reason: collision with root package name */
    public final int f3860f;

    public i(Activity activity, int i6) {
        this.f3859e = new WeakReference(activity);
        this.f3860f = i6;
    }

    @Override // Q2.h, Q2.c
    public final void h(Status status) {
        int i6;
        Activity activity = (Activity) this.f3859e.get();
        if (activity == null) {
            Log.d("PayClientImpl", "Ignoring onPendingIntent, Activity is gone");
            return;
        }
        PendingIntent pendingIntent = status.f6538M;
        int i7 = this.f3860f;
        if (pendingIntent != null) {
            try {
                status.c(activity, i7);
                return;
            } catch (IntentSender.SendIntentException e5) {
                Log.w("PayClientImpl", "Exception starting pending intent", e5);
            }
        }
        PendingIntent createPendingResult = activity.createPendingResult(i7, new Intent(), 1073741824);
        if (createPendingResult == null) {
            Log.w("PayClientImpl", "Null pending result returned for onPendingIntent");
            return;
        }
        try {
            if (status.b()) {
                i6 = -1;
            } else {
                i6 = status.f6536H;
            }
            createPendingResult.send(i6);
        } catch (PendingIntent.CanceledException e6) {
            Log.w("PayClientImpl", "Exception setting pending result", e6);
        }
    }
}
