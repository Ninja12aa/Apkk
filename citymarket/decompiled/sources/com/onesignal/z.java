package com.onesignal;

import android.location.Location;
import com.huawei.hmf.tasks.OnFailureListener;
import com.huawei.hmf.tasks.OnSuccessListener;
import com.huawei.hms.location.FusedLocationProviderClient;
import com.huawei.hms.location.LocationCallback;
import com.huawei.hms.location.LocationRequest;
import com.huawei.hms.location.LocationServices;
import com.onesignal.w3;

/* loaded from: classes3.dex */
abstract class z extends f0 {

    /* renamed from: j, reason: collision with root package name */
    private static FusedLocationProviderClient f25731j;

    /* renamed from: k, reason: collision with root package name */
    static c f25732k;

    class a implements OnFailureListener {
        a() {
        }
    }

    class b implements OnSuccessListener {
        b() {
        }
    }

    static class c extends LocationCallback {

        /* renamed from: a, reason: collision with root package name */
        private FusedLocationProviderClient f25733a;

        c(FusedLocationProviderClient fusedLocationProviderClient) {
            this.f25733a = fusedLocationProviderClient;
            a();
        }

        private void a() {
            long j10 = w3.R0() ? 270000L : 570000L;
            LocationRequest priority = LocationRequest.create().setFastestInterval(j10).setInterval(j10).setMaxWaitTime((long) (j10 * 1.5d)).setPriority(102);
            w3.a(w3.w.DEBUG, "HMSLocationController Huawei LocationServices requestLocationUpdates!");
            this.f25733a.requestLocationUpdates(priority, this, f0.h().getLooper());
        }
    }

    static void e() {
        synchronized (f0.f25052d) {
            f25731j = null;
        }
    }

    static void l() {
        synchronized (f0.f25052d) {
            try {
                w3.a(w3.w.DEBUG, "HMSLocationController onFocusChange!");
                if (f0.k() && f25731j == null) {
                    return;
                }
                FusedLocationProviderClient fusedLocationProviderClient = f25731j;
                if (fusedLocationProviderClient != null) {
                    c cVar = f25732k;
                    if (cVar != null) {
                        fusedLocationProviderClient.removeLocationUpdates(cVar);
                    }
                    f25732k = new c(f25731j);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static void p() {
        q();
    }

    private static void q() {
        synchronized (f0.f25052d) {
            if (f25731j == null) {
                try {
                    f25731j = LocationServices.getFusedLocationProviderClient(f0.f25055g);
                } catch (Exception e10) {
                    w3.a(w3.w.ERROR, "Huawei LocationServices getFusedLocationProviderClient failed! " + e10);
                    e();
                    return;
                }
            }
            Location location = f0.f25056h;
            if (location != null) {
                f0.d(location);
            } else {
                f25731j.getLastLocation().addOnSuccessListener(new b()).addOnFailureListener(new a());
            }
        }
    }
}
