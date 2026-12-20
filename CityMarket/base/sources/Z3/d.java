package Z3;

import android.location.Location;
import java.util.Comparator;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: Comparisons.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final class d<T> implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Location f10206a;

    public d(Location location) {
        this.f10206a = location;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(T t10, T t11) {
        Q3.a aVar = (Q3.a) t10;
        Location location = new Location("gps");
        location.setLongitude(aVar.f6113c);
        location.setLatitude(aVar.f6112b);
        Location location2 = this.f10206a;
        Double dValueOf = Double.valueOf(((double) location.distanceTo(location2)) - aVar.f6114d);
        Q3.a aVar2 = (Q3.a) t11;
        Location location3 = new Location("gps");
        location3.setLongitude(aVar2.f6113c);
        location3.setLatitude(aVar2.f6112b);
        return p029bd.a.a(dValueOf, Double.valueOf(((double) location3.distanceTo(location2)) - aVar2.f6114d));
    }
}
