package p050d2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import androidx.annotation.NonNull;
import com.baseflow.geolocator.location.ServiceStatus;
import io.flutter.plugin.common.EventChannel;

/* JADX INFO: compiled from: LocationServiceStatusReceiver.java */
/* JADX INFO: loaded from: classes.dex */
public class l extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final EventChannel.EventSink f26423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ServiceStatus f26424b;

    public l(@NonNull EventChannel.EventSink eventSink) {
        this.f26423a = eventSink;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.location.PROVIDERS_CHANGED".equals(intent.getAction())) {
            LocationManager locationManager = (LocationManager) context.getSystemService("location");
            boolean zIsProviderEnabled = locationManager.isProviderEnabled("gps");
            boolean zIsProviderEnabled2 = locationManager.isProviderEnabled("network");
            EventChannel.EventSink eventSink = this.f26423a;
            if (zIsProviderEnabled || zIsProviderEnabled2) {
                ServiceStatus serviceStatus = this.f26424b;
                if (serviceStatus == null || serviceStatus == ServiceStatus.disabled) {
                    ServiceStatus serviceStatus2 = ServiceStatus.enabled;
                    this.f26424b = serviceStatus2;
                    eventSink.success(Integer.valueOf(serviceStatus2.ordinal()));
                    return;
                }
                return;
            }
            ServiceStatus serviceStatus3 = this.f26424b;
            if (serviceStatus3 == null || serviceStatus3 == ServiceStatus.enabled) {
                ServiceStatus serviceStatus4 = ServiceStatus.disabled;
                this.f26424b = serviceStatus4;
                eventSink.success(Integer.valueOf(serviceStatus4.ordinal()));
            }
        }
    }
}
