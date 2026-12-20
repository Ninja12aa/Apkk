package Z1;

import android.location.Address;
import android.location.Geocoder$GeocodeListener;
import java.util.List;

/* JADX INFO: compiled from: Geocoding.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements Geocoder$GeocodeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f10149a;

    public c(d dVar, a aVar) {
        this.f10149a = aVar;
    }

    public final void onError(String str) {
        this.f10149a.onError(str);
    }

    public final void onGeocode(List<Address> list) {
        this.f10149a.onGeocode(list);
    }
}
