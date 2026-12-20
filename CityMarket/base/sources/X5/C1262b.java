package X5;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.SystemClock;
import android.util.Log;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: X5.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public class C1262b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f9443a = TimeUnit.MINUTES.toMillis(10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f9444b = SystemClock.elapsedRealtime();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f9445c = 0;

    private C1262b() {
    }

    public static void a(Activity activity, int i10, int i11, Intent intent) {
        PendingIntent pendingIntentCreatePendingResult = activity.createPendingResult(i10, intent, 1073741824);
        if (pendingIntentCreatePendingResult == null) {
            if (Log.isLoggable("AutoResolveHelper", 5)) {
                Log.w("AutoResolveHelper", "Null pending result returned when trying to deliver task result!");
            }
        } else {
            try {
                pendingIntentCreatePendingResult.send(i11);
            } catch (PendingIntent.CanceledException e10) {
                if (Log.isLoggable("AutoResolveHelper", 6)) {
                    Log.e("AutoResolveHelper", "Exception sending pending result", e10);
                }
            }
        }
    }
}
