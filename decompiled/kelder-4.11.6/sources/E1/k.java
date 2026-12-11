package E1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.flutter.plugin.common.EventChannel;

/* loaded from: classes.dex */
public final class k extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final EventChannel.EventSink f1296a;

    /* renamed from: b, reason: collision with root package name */
    public int f1297b;

    public k(EventChannel.EventSink eventSink) {
        this.f1296a = eventSink;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.location.PROVIDERS_CHANGED".equals(intent.getAction())) {
            LocationManager locationManager = (LocationManager) context.getSystemService(FirebaseAnalytics.Param.LOCATION);
            boolean isProviderEnabled = locationManager.isProviderEnabled("gps");
            boolean isProviderEnabled2 = locationManager.isProviderEnabled("network");
            EventChannel.EventSink eventSink = this.f1296a;
            if (isProviderEnabled || isProviderEnabled2) {
                int i5 = this.f1297b;
                if (i5 == 0 || i5 == 1) {
                    this.f1297b = 2;
                    eventSink.success(1);
                    return;
                }
                return;
            }
            int i6 = this.f1297b;
            if (i6 == 0 || i6 == 2) {
                this.f1297b = 1;
                eventSink.success(0);
            }
        }
    }
}
