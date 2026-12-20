package s5;

import android.location.Geocoder;
import java.util.List;
import u3.g0;

/* loaded from: classes.dex */
class b implements Geocoder.GeocodeListener {

    /* renamed from: a, reason: collision with root package name */
    private final i4.b f33836a;

    b(i4.b bVar) {
        this.f33836a = bVar;
    }

    @Override // android.location.Geocoder.GeocodeListener
    public void onError(String str) {
        g0.f34465j.i("Geocoding", "An error occurred in Geocoder: " + str);
        this.f33836a.onError(str);
    }

    @Override // android.location.Geocoder.GeocodeListener
    public void onGeocode(List list) {
        this.f33836a.onGeocode(list);
    }
}
