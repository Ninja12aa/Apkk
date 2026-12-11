package E1;

import U2.C0181a;
import X2.AbstractC0264j;
import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
import java.util.List;

/* loaded from: classes.dex */
public final class d extends b3.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f1256a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f1257b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f1258c;

    public d(e eVar, j jVar, Context context) {
        this.f1258c = eVar;
        this.f1256a = jVar;
        this.f1257b = context;
    }

    @Override // b3.c
    public final synchronized void a(LocationAvailability locationAvailability) {
        D1.a aVar;
        if (!(locationAvailability.f7971V < 1000)) {
            e eVar = this.f1258c;
            Context context = this.f1257b;
            eVar.getClass();
            if (!h.b(context) && (aVar = this.f1258c.f1265g) != null) {
                aVar.b(3);
            }
        }
    }

    @Override // b3.c
    public final synchronized void b(LocationResult locationResult) {
        if (this.f1258c.f1266h == null) {
            Log.e("FlutterGeolocator", "LocationCallback was called with empty locationResult or no positionChangedCallback was registered.");
            e eVar = this.f1258c;
            C0181a c0181a = eVar.f1261c;
            d dVar = eVar.f1260b;
            c0181a.getClass();
            c0181a.c(AbstractC0264j.b(dVar, b3.c.class.getSimpleName()), 2418).f(G.b.f1665U, L3.a.f2351U);
            D1.a aVar = this.f1258c.f1265g;
            if (aVar != null) {
                aVar.b(2);
            }
            return;
        }
        List list = locationResult.f7988S;
        int size = list.size();
        Location location = size == 0 ? null : (Location) list.get(size - 1);
        if (location == null) {
            return;
        }
        if (location.getExtras() == null) {
            location.setExtras(Bundle.EMPTY);
        }
        if (this.f1256a != null) {
            location.getExtras().putBoolean("geolocator_use_mslAltitude", this.f1256a.f1295d);
        }
        this.f1258c.f1262d.a(location);
        this.f1258c.f1266h.a(location);
    }
}
