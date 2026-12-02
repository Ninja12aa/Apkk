package l1;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import com.baseflow.geolocator.GeolocatorLocationService;
import n.H0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f11474a;

    public c(d dVar) {
        this.f11474a = dVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (iBinder instanceof BinderC1381b) {
            GeolocatorLocationService geolocatorLocationService = ((BinderC1381b) iBinder).f11473e;
            d dVar = this.f11474a;
            dVar.f11478Q = geolocatorLocationService;
            geolocatorLocationService.f6453Y = dVar.f11476L;
            geolocatorLocationService.f6450M++;
            Log.d("FlutterGeolocator", "Flutter engine connected. Connected engine count " + geolocatorLocationService.f6450M);
            H0 h0 = dVar.f11480Y;
            if (h0 != null) {
                h0.f11851X = geolocatorLocationService;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        d dVar = this.f11474a;
        GeolocatorLocationService geolocatorLocationService = dVar.f11478Q;
        if (geolocatorLocationService != null) {
            geolocatorLocationService.f6452X = null;
            dVar.f11478Q = null;
        }
    }
}
