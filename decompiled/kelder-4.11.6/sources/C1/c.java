package C1;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.baseflow.geolocator.GeolocatorLocationService;
import io.flutter.Log;
import java.util.concurrent.ArrayBlockingQueue;

/* loaded from: classes.dex */
public final class c implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f768a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f769b;

    public c(d dVar) {
        this.f768a = 0;
        this.f769b = dVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        switch (this.f768a) {
            case 0:
                Log.d("FlutterGeolocator", "Geolocator foreground service connected");
                if (iBinder instanceof b) {
                    GeolocatorLocationService geolocatorLocationService = ((b) iBinder).f767c;
                    d dVar = (d) this.f769b;
                    dVar.getClass();
                    Log.d("FlutterGeolocator", "Initializing Geolocator services");
                    dVar.f773V = geolocatorLocationService;
                    geolocatorLocationService.f6660X = dVar.f771T;
                    geolocatorLocationService.f6657U++;
                    android.util.Log.d("FlutterGeolocator", "Flutter engine connected. Connected engine count " + geolocatorLocationService.f6657U);
                    i iVar = dVar.f775X;
                    if (iVar != null) {
                        iVar.f800W = geolocatorLocationService;
                        return;
                    }
                    return;
                }
                return;
            default:
                try {
                    ((ArrayBlockingQueue) this.f769b).put(iBinder);
                    return;
                } catch (InterruptedException unused) {
                    throw new IllegalStateException("Exception trying to parse GMS connection");
                }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.f768a) {
            case 0:
                Log.d("FlutterGeolocator", "Geolocator foreground service disconnected");
                d dVar = (d) this.f769b;
                GeolocatorLocationService geolocatorLocationService = dVar.f773V;
                if (geolocatorLocationService != null) {
                    geolocatorLocationService.f6659W = null;
                    dVar.f773V = null;
                    break;
                }
                break;
        }
    }

    public c() {
        this.f768a = 1;
        this.f769b = new ArrayBlockingQueue(1);
    }

    private final void a(ComponentName componentName) {
    }
}
