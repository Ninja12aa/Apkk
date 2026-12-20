package w5;

import aa.g;
import aa.k;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import com.genexus.android.location.geolocation.geofence.GeofenceBroadcastReceiver;
import com.genexus.android.location.geolocation.provider.google.GoogleLocationUpdatesService;
import com.genexus.android.location.geolocation.provider.google.GoogleOneTimeLocationWorker;
import com.google.android.gms.location.Geofence;
import com.google.android.gms.location.GeofencingClient;
import com.google.android.gms.location.GeofencingRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.analytics.FirebaseAnalytics;
import i2.h;
import java.util.ArrayList;
import java.util.List;
import u3.g0;
import v5.d;

/* loaded from: classes.dex */
public final class c extends d implements OnCompleteListener {

    /* renamed from: l, reason: collision with root package name */
    public static final a f35451l = new a(null);

    /* renamed from: j, reason: collision with root package name */
    private List f35452j;

    /* renamed from: k, reason: collision with root package name */
    private final GeofencingClient f35453k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final boolean a(Context context) {
            k.f(context, "context");
            return h.b(context);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context) {
        super(context);
        k.f(context, "context");
        this.f35452j = new ArrayList();
        this.f35453k = LocationServices.getGeofencingClient(context);
    }

    private final PendingIntent q(Context context) {
        return PendingIntent.getBroadcast(context, 0, new Intent(context, (Class<?>) GeofenceBroadcastReceiver.class), 167772160);
    }

    private final GeofencingRequest s() {
        GeofencingRequest.Builder builder = new GeofencingRequest.Builder();
        builder.setInitialTrigger(1);
        builder.addGeofences(this.f35452j);
        return builder.build();
    }

    @Override // u3.o
    public boolean E(int i10, Location location, int i11, long j10) {
        k.f(location, FirebaseAnalytics.Param.LOCATION);
        List list = this.f35452j;
        Geofence build = new Geofence.Builder().setRequestId(String.valueOf(i10)).setCircularRegion(location.getLatitude(), location.getLongitude(), i11).setExpirationDuration(j10).setTransitionTypes(3).build();
        k.e(build, "Builder() // Set the req…\n                .build()");
        list.add(build);
        return true;
    }

    @Override // v5.d, u3.o
    public void f() {
        if (f35451l.a(j())) {
            super.f();
        } else {
            g0.f34465j.t("GoogleLocationProvider", "PlayServices isn't available for Default location provider");
        }
    }

    @Override // v5.d
    protected Class m() {
        return GoogleLocationUpdatesService.class;
    }

    @Override // v5.d
    protected Class n() {
        return GoogleOneTimeLocationWorker.class;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        k.f(task, "task");
        if (task.isSuccessful()) {
            g0.f34465j.h("GoogleLocationProvider", "geofences_change success");
            return;
        }
        g0.f34465j.h("GoogleLocationProvider", "geofences_change error: " + task.getResult());
    }

    @Override // u3.o
    public boolean p(Context context) {
        k.f(context, "context");
        try {
            this.f35453k.removeGeofences(q(context)).addOnCompleteListener(this);
            return true;
        } catch (SecurityException e10) {
            g0.f34465j.w(e10);
            return false;
        }
    }

    @Override // u3.o
    public boolean r() {
        return true;
    }

    @Override // u3.o
    public boolean x(Context context) {
        k.f(context, "context");
        try {
            this.f35453k.addGeofences(s(), q(context)).addOnCompleteListener(this);
            this.f35452j.clear();
            return true;
        } catch (SecurityException e10) {
            g0.f34465j.w(e10);
            return false;
        }
    }
}
