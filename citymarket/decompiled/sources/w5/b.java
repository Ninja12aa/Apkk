package w5;

import aa.g;
import aa.k;
import android.content.Context;
import android.location.Location;
import android.os.Looper;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import h4.f;
import u3.g0;

/* loaded from: classes.dex */
public final class b extends x5.a {

    /* renamed from: g, reason: collision with root package name */
    public static final a f35447g = new a(null);

    /* renamed from: e, reason: collision with root package name */
    private final FusedLocationProviderClient f35448e;

    /* renamed from: f, reason: collision with root package name */
    private final C0314b f35449f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    /* renamed from: w5.b$b, reason: collision with other inner class name */
    public static final class C0314b extends LocationCallback {
        C0314b() {
        }

        @Override // com.google.android.gms.location.LocationCallback
        public void onLocationResult(LocationResult locationResult) {
            k.f(locationResult, "locationResult");
            b.this.f().onLocationChanged(locationResult.getLastLocation());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(Context context) {
        this(context, null);
        k.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(b bVar, Task task) {
        k.f(bVar, "this$0");
        k.f(task, "task");
        if (!task.isSuccessful()) {
            g0.f34465j.t("FusedLocationManager", "Failed to get location.");
            return;
        }
        Location location = (Location) task.getResult();
        if (location != null) {
            bVar.f().onLocationChanged(location);
        }
    }

    private final void l() {
        g0.f34465j.h("FusedLocationManager", "removeLocationUpdates using FusedLocationHelper.");
        this.f35448e.removeLocationUpdates(this.f35449f);
    }

    private final void m(f fVar) {
        g0.f34465j.h("FusedLocationManager", "requestLocationUpdates using FusedLocationHelper.");
        this.f35448e.requestLocationUpdates(n(fVar), this.f35449f, Looper.myLooper());
    }

    private final LocationRequest n(f fVar) {
        LocationRequest locationRequest = new LocationRequest();
        locationRequest.setExpirationTime(fVar.a());
        locationRequest.setFastestInterval(fVar.b());
        locationRequest.setInterval(fVar.d());
        locationRequest.setMaxWaitTime(fVar.e());
        locationRequest.setNumUpdates(fVar.f());
        locationRequest.setPriority(fVar.g());
        locationRequest.setSmallestDisplacement(fVar.h());
        return locationRequest;
    }

    @Override // x5.a, v5.e
    public void a() {
        FusedLocationProviderClient fusedLocationProviderClient = this.f35448e;
        if (fusedLocationProviderClient == null) {
            super.a();
        } else {
            fusedLocationProviderClient.getLastLocation().addOnCompleteListener(new OnCompleteListener() { // from class: w5.a
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    b.k(b.this, task);
                }
            });
        }
    }

    @Override // x5.a
    public void g() {
        if (this.f35448e == null) {
            super.g();
        } else {
            l();
        }
    }

    @Override // x5.a
    public void h(f fVar) {
        k.f(fVar, "locationRequest");
        if (this.f35448e == null) {
            super.h(fVar);
        } else {
            m(fVar);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, h4.c cVar) {
        super(context, cVar);
        k.f(context, "context");
        this.f35448e = LocationServices.getFusedLocationProviderClient(context);
        this.f35449f = new C0314b();
    }
}
