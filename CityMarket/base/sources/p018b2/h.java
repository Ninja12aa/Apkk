package p018b2;

import B.r;
import android.app.Activity;
import android.app.NotificationChannel;
import android.content.Context;
import android.util.Log;
import com.baseflow.geolocator.GeolocatorLocationService;
import com.baseflow.geolocator.errors.ErrorCodes;
import io.flutter.plugin.common.EventChannel;
import java.util.Map;
import p050d2.b;
import p050d2.d;
import p050d2.f;
import p050d2.k;
import p066e2.a;
import p238p0.E;

/* JADX INFO: compiled from: StreamHandlerImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class h implements EventChannel.StreamHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f16212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public EventChannel f16213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f16214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Activity f16215d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public GeolocatorLocationService f16216e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f16217f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p050d2.h f16218g;

    public h(a aVar, f fVar) {
        this.f16212a = aVar;
        this.f16217f = fVar;
    }

    public final void a(boolean z10) {
        f fVar;
        f fVar2;
        Log.e("FlutterGeolocator", "Geolocator position updates stopped");
        GeolocatorLocationService geolocatorLocationService = this.f16216e;
        if (geolocatorLocationService == null || (!z10 ? geolocatorLocationService.f16911c == 0 : geolocatorLocationService.f16912d == 1)) {
            Log.e("FlutterGeolocator", "There is still another flutter engine connected, not stopping location service");
        } else {
            geolocatorLocationService.f16912d--;
            Log.d("FlutterGeolocator", "Stopping location service.");
            p050d2.h hVar = geolocatorLocationService.f16915g;
            if (hVar != null && (fVar2 = geolocatorLocationService.f16914f) != null) {
                fVar2.f26407a.remove(hVar);
                hVar.e();
            }
            GeolocatorLocationService geolocatorLocationService2 = this.f16216e;
            if (geolocatorLocationService2.f16910b) {
                Log.d("FlutterGeolocator", "Stop service in foreground.");
                geolocatorLocationService2.stopForeground(1);
                geolocatorLocationService2.b();
                geolocatorLocationService2.f16910b = false;
                geolocatorLocationService2.f16918j = null;
            }
        }
        p050d2.h hVar2 = this.f16218g;
        if (hVar2 == null || (fVar = this.f16217f) == null) {
            return;
        }
        fVar.f26407a.remove(hVar2);
        hVar2.e();
        this.f16218g = null;
    }

    public final void b() {
        if (this.f16213b == null) {
            Log.d("FlutterGeolocator", "Tried to stop listening when no MethodChannel had been initialized.");
            return;
        }
        a(false);
        this.f16213b.setStreamHandler(null);
        this.f16213b = null;
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public final void onCancel(Object obj) {
        a(true);
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public final void onListen(Object obj, EventChannel.EventSink eventSink) {
        try {
            a aVar = this.f16212a;
            Context context = this.f16214c;
            aVar.getClass();
            if (!a.d(context)) {
                ErrorCodes errorCodes = ErrorCodes.permissionDenied;
                eventSink.error(errorCodes.toString(), errorCodes.toDescription(), null);
                return;
            }
            if (this.f16216e == null) {
                Log.e("FlutterGeolocator", "Location background service has not started correctly");
                return;
            }
            Map map = (Map) obj;
            boolean zBooleanValue = (map == null || map.get("forceLocationManager") == null) ? false : ((Boolean) map.get("forceLocationManager")).booleanValue();
            k kVarA = k.a(map);
            d dVarA = map != null ? d.a((Map) map.get("foregroundNotificationConfig")) : null;
            if (dVarA == null) {
                Log.e("FlutterGeolocator", "Geolocator position updates started");
                Context context2 = this.f16214c;
                boolean zEquals = Boolean.TRUE.equals(Boolean.valueOf(zBooleanValue));
                f fVar = this.f16217f;
                fVar.getClass();
                p050d2.h hVarA = f.a(context2, zEquals, kVarA);
                this.f16218g = hVarA;
                Activity activity = this.f16215d;
                I9.a aVar2 = new I9.a(eventSink, 8);
                a aVar3 = new a(eventSink);
                fVar.f26407a.add(hVarA);
                hVarA.f(activity, aVar2, aVar3);
                return;
            }
            Log.e("FlutterGeolocator", "Geolocator position updates started using Android foreground service");
            GeolocatorLocationService geolocatorLocationService = this.f16216e;
            geolocatorLocationService.f16912d++;
            if (geolocatorLocationService.f16914f != null) {
                p050d2.h hVarA2 = f.a(geolocatorLocationService.getApplicationContext(), Boolean.TRUE.equals(Boolean.valueOf(zBooleanValue)), kVarA);
                geolocatorLocationService.f16915g = hVarA2;
                f fVar2 = geolocatorLocationService.f16914f;
                Activity activity2 = geolocatorLocationService.f16913e;
                a aVar4 = new a(eventSink);
                r rVar = new r(eventSink, 12);
                fVar2.f26407a.add(hVarA2);
                hVarA2.f(activity2, aVar4, rVar);
            }
            GeolocatorLocationService geolocatorLocationService2 = this.f16216e;
            if (geolocatorLocationService2.f16918j != null) {
                Log.d("FlutterGeolocator", "Service already in foreground mode.");
                b bVar = geolocatorLocationService2.f16918j;
                if (bVar != null) {
                    bVar.a(dVarA, geolocatorLocationService2.f16910b);
                    geolocatorLocationService2.a(dVarA);
                }
            } else {
                Log.d("FlutterGeolocator", "Start service in foreground mode.");
                b bVar2 = new b(geolocatorLocationService2.getApplicationContext(), "geolocator_channel_01", 75415, dVarA);
                geolocatorLocationService2.f16918j = bVar2;
                E eB = E.b(bVar2.f26381a);
                NotificationChannel notificationChannel = new NotificationChannel(bVar2.f26383c, dVarA.f26388c, 0);
                notificationChannel.setLockscreenVisibility(0);
                E.b.a(eB.f34189b, notificationChannel);
                geolocatorLocationService2.startForeground(75415, geolocatorLocationService2.f16918j.f26384d.a());
                geolocatorLocationService2.f16910b = true;
            }
            geolocatorLocationService2.a(dVarA);
        } catch (p034c2.b unused) {
            ErrorCodes errorCodes2 = ErrorCodes.permissionDefinitionsNotFound;
            eventSink.error(errorCodes2.toString(), errorCodes2.toDescription(), null);
        }
    }
}
