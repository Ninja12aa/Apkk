package androidx.work.impl.background.systemalarm;

import N1.C;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.l;

/* JADX INFO: loaded from: classes.dex */
public class RescheduleReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f16102a = l.g("RescheduleReceiver");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        l.e().a(f16102a, "Received intent " + intent);
        try {
            C cB = C.b(context);
            BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
            cB.getClass();
            synchronized (C.f4880m) {
                try {
                    BroadcastReceiver.PendingResult pendingResult = cB.f4889i;
                    if (pendingResult != null) {
                        pendingResult.finish();
                    }
                    cB.f4889i = pendingResultGoAsync;
                    if (cB.f4888h) {
                        pendingResultGoAsync.finish();
                        cB.f4889i = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (IllegalStateException e10) {
            l.e().d(f16102a, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e10);
        }
    }
}
