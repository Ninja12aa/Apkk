package x5;

import aa.k;
import android.content.Context;
import android.location.Location;
import com.genexus.android.location.geolocation.provider.system.SystemLocationUpdatesService;
import com.genexus.android.location.geolocation.provider.system.SystemOneTimeLocationWorker;
import com.google.firebase.analytics.FirebaseAnalytics;
import v5.d;

/* loaded from: classes.dex */
public final class b extends d {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context) {
        super(context);
        k.f(context, "context");
    }

    @Override // u3.o
    public boolean E(int i10, Location location, int i11, long j10) {
        k.f(location, FirebaseAnalytics.Param.LOCATION);
        return false;
    }

    @Override // v5.d
    protected Class m() {
        return SystemLocationUpdatesService.class;
    }

    @Override // v5.d
    protected Class n() {
        return SystemOneTimeLocationWorker.class;
    }

    @Override // u3.o
    public boolean p(Context context) {
        k.f(context, "context");
        return false;
    }

    @Override // u3.o
    public boolean r() {
        return false;
    }

    @Override // u3.o
    public boolean x(Context context) {
        k.f(context, "context");
        return false;
    }
}
