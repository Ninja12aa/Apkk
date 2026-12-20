package Z1;

import android.location.Address;
import java.util.List;

/* JADX INFO: compiled from: GeocodeListenerAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public interface a {
    void onError(String str);

    void onGeocode(List<Address> list);
}
