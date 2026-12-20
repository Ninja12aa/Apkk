package p018b2;

import android.location.Location;
import com.baseflow.geolocator.GeolocatorLocationService;
import com.baseflow.geolocator.errors.ErrorCodes;
import io.flutter.plugin.common.EventChannel;
import p050d2.j;
import p050d2.o;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements o, p034c2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EventChannel.EventSink f16189a;

    @Override // p034c2.a
    public void b(ErrorCodes errorCodes) {
        this.f16189a.error(errorCodes.toString(), errorCodes.toDescription(), null);
    }

    @Override // p050d2.o
    public void c(Location location) {
        int i10 = GeolocatorLocationService.f16908k;
        this.f16189a.success(j.a(location));
    }
}
