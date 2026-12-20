package Z1;

import android.location.Address;
import android.location.Geocoder$GeocodeListener;
import java.util.List;

/* JADX INFO: compiled from: Geocoding.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements Geocoder$GeocodeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f10148a;

    public b(d dVar, a aVar) {
        this.f10148a = aVar;
    }

    public final void onError(String str) {
        this.f10148a.onError(str);
    }

    public final void onGeocode(List<Address> list) {
        this.f10148a.onGeocode(list);
    }
}
