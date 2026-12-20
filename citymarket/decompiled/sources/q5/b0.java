package q5;

import android.content.Context;
import com.genexus.android.location.GeoLocationAPI;
import com.genexus.android.location.MapsAPI;
import com.genexus.android.location.MapsOfflineAPI;
import y3.a2;
import y3.s2;

/* loaded from: classes.dex */
public final class b0 implements t4.a {
    @Override // t4.a
    public void initialize(Context context) {
        a2 f10 = u3.g0.f34456a.f();
        f10.e(new s5.j(context));
        f10.f(new z5.y(context), new z5.x(context));
        com.genexus.android.core.externalapi.l.a(new com.genexus.android.core.externalapi.k(GeoLocationAPI.OBJECT_NAME, GeoLocationAPI.class));
        com.genexus.android.core.externalapi.l.a(new com.genexus.android.core.externalapi.k(MapsAPI.OBJECT_NAME, MapsAPI.class));
        com.genexus.android.core.externalapi.l.a(new com.genexus.android.core.externalapi.k(MapsOfflineAPI.OBJECT_NAME, MapsOfflineAPI.class));
        j5.v.a(new j5.w("SD Maps", z5.w.class));
        j5.v.a(new j5.w("SDGeoLocation", r5.c.class));
        s2.a("LocationControl", r5.b.class);
    }
}
