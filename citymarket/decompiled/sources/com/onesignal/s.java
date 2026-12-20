package com.onesignal;

import android.location.Location;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.LocationListener;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.onesignal.w3;

/* loaded from: classes3.dex */
abstract class s extends f0 {

    /* renamed from: j, reason: collision with root package name */
    private static x f25553j;

    /* renamed from: k, reason: collision with root package name */
    static d f25554k;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Thread.sleep(s.s());
                w3.a(w3.w.WARN, "Location permission exists but GoogleApiClient timed out. Maybe related to mismatch google-play aar versions.");
                f0.e();
                f0.m(f0.f25055g);
            } catch (InterruptedException unused) {
            }
        }
    }

    static class b {
        static Location a(GoogleApiClient googleApiClient) {
            synchronized (f0.f25052d) {
                try {
                    if (!googleApiClient.isConnected()) {
                        return null;
                    }
                    return LocationServices.FusedLocationApi.getLastLocation(googleApiClient);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        static void b(GoogleApiClient googleApiClient, LocationRequest locationRequest, LocationListener locationListener) {
            try {
                synchronized (f0.f25052d) {
                    try {
                        if (Looper.myLooper() == null) {
                            Looper.prepare();
                        }
                        if (googleApiClient.isConnected()) {
                            LocationServices.FusedLocationApi.requestLocationUpdates(googleApiClient, locationRequest, locationListener);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                w3.b(w3.w.WARN, "FusedLocationApi.requestLocationUpdates failed!", th2);
            }
        }
    }

    private static class c implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {
        private c() {
        }

        /* synthetic */ c(a aVar) {
            this();
        }

        @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
        public void onConnected(Bundle bundle) {
            synchronized (f0.f25052d) {
                try {
                    if (s.f25553j != null && s.f25553j.c() != null) {
                        w3.w wVar = w3.w.DEBUG;
                        w3.a(wVar, "GMSLocationController GoogleApiClientListener onConnected lastLocation: " + f0.f25056h);
                        if (f0.f25056h == null) {
                            f0.f25056h = b.a(s.f25553j.c());
                            w3.a(wVar, "GMSLocationController GoogleApiClientListener lastLocation: " + f0.f25056h);
                            Location location = f0.f25056h;
                            if (location != null) {
                                f0.d(location);
                            }
                        }
                        s.f25554k = new d(s.f25553j.c());
                        return;
                    }
                    w3.a(w3.w.DEBUG, "GMSLocationController GoogleApiClientListener onConnected googleApiClient not available, returning");
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.android.gms.common.api.internal.OnConnectionFailedListener
        public void onConnectionFailed(ConnectionResult connectionResult) {
            w3.a(w3.w.DEBUG, "GMSLocationController GoogleApiClientListener onConnectionSuspended connectionResult: " + connectionResult);
            s.e();
        }

        @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
        public void onConnectionSuspended(int i10) {
            w3.a(w3.w.DEBUG, "GMSLocationController GoogleApiClientListener onConnectionSuspended i: " + i10);
            s.e();
        }
    }

    static class d implements LocationListener {

        /* renamed from: a, reason: collision with root package name */
        private GoogleApiClient f25555a;

        d(GoogleApiClient googleApiClient) {
            this.f25555a = googleApiClient;
            a();
        }

        private void a() {
            long j10 = w3.R0() ? 270000L : 570000L;
            if (this.f25555a != null) {
                LocationRequest priority = LocationRequest.create().setFastestInterval(j10).setInterval(j10).setMaxWaitTime((long) (j10 * 1.5d)).setPriority(102);
                w3.a(w3.w.DEBUG, "GMSLocationController GoogleApiClient requestLocationUpdates!");
                b.b(this.f25555a, priority, this);
            }
        }

        @Override // com.google.android.gms.location.LocationListener
        public void onLocationChanged(Location location) {
            w3.a(w3.w.DEBUG, "GMSLocationController onLocationChanged: " + location);
            f0.f25056h = location;
        }
    }

    static void e() {
        synchronized (f0.f25052d) {
            try {
                x xVar = f25553j;
                if (xVar != null) {
                    xVar.b();
                }
                f25553j = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static void l() {
        synchronized (f0.f25052d) {
            try {
                w3.a(w3.w.DEBUG, "GMSLocationController onFocusChange!");
                x xVar = f25553j;
                if (xVar != null && xVar.c().isConnected()) {
                    x xVar2 = f25553j;
                    if (xVar2 != null) {
                        GoogleApiClient c10 = xVar2.c();
                        if (f25554k != null) {
                            LocationServices.FusedLocationApi.removeLocationUpdates(c10, f25554k);
                        }
                        f25554k = new d(c10);
                    }
                }
            } finally {
            }
        }
    }

    static void p() {
        t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int s() {
        return 30000;
    }

    private static void t() {
        Location location;
        if (f0.f25054f != null) {
            return;
        }
        synchronized (f0.f25052d) {
            try {
                u();
                if (f25553j != null && (location = f0.f25056h) != null) {
                    f0.d(location);
                }
                c cVar = new c(null);
                x xVar = new x(new GoogleApiClient.Builder(f0.f25055g).addApi(LocationServices.API).addConnectionCallbacks(cVar).addOnConnectionFailedListener(cVar).setHandler(f0.h().f25058a).build());
                f25553j = xVar;
                xVar.a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void u() {
        Thread thread = new Thread(new a(), "OS_GMS_LOCATION_FALLBACK");
        f0.f25054f = thread;
        thread.start();
    }
}
