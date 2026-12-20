package com.baseflow.geolocator;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Service;
import android.content.Intent;
import android.net.wifi.WifiManager;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import android.util.Log;
import p050d2.b;
import p050d2.d;
import p050d2.f;
import p050d2.h;

/* JADX INFO: loaded from: classes.dex */
public class GeolocatorLocationService extends Service {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f16908k = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public h f16915g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f16909a = new a(this, this);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f16910b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16911c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f16912d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Activity f16913e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public f f16914f = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PowerManager.WakeLock f16916h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public WifiManager.WifiLock f16917i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b f16918j = null;

    public class a extends Binder {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final GeolocatorLocationService f16919e;

        public a(GeolocatorLocationService geolocatorLocationService, GeolocatorLocationService geolocatorLocationService2) {
            this.f16919e = geolocatorLocationService2;
        }
    }

    @SuppressLint({"WakelockTimeout"})
    public final void a(d dVar) {
        WifiManager wifiManager;
        PowerManager powerManager;
        b();
        if (dVar.f26391f && (powerManager = (PowerManager) getApplicationContext().getSystemService("power")) != null) {
            PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "GeolocatorLocationService:Wakelock");
            this.f16916h = wakeLockNewWakeLock;
            wakeLockNewWakeLock.setReferenceCounted(false);
            this.f16916h.acquire();
        }
        if (!dVar.f26390e || (wifiManager = (WifiManager) getApplicationContext().getSystemService("wifi")) == null) {
            return;
        }
        WifiManager.WifiLock wifiLockCreateWifiLock = wifiManager.createWifiLock(Build.VERSION.SDK_INT < 29 ? 3 : 4, "GeolocatorLocationService:WifiLock");
        this.f16917i = wifiLockCreateWifiLock;
        wifiLockCreateWifiLock.setReferenceCounted(false);
        this.f16917i.acquire();
    }

    public final void b() {
        PowerManager.WakeLock wakeLock = this.f16916h;
        if (wakeLock != null && wakeLock.isHeld()) {
            this.f16916h.release();
            this.f16916h = null;
        }
        WifiManager.WifiLock wifiLock = this.f16917i;
        if (wifiLock == null || !wifiLock.isHeld()) {
            return;
        }
        this.f16917i.release();
        this.f16917i = null;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        Log.d("FlutterGeolocator", "Binding to location service.");
        return this.f16909a;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        Log.d("FlutterGeolocator", "Creating service.");
    }

    @Override // android.app.Service
    public final void onDestroy() {
        f fVar;
        Log.d("FlutterGeolocator", "Destroying location service.");
        this.f16912d--;
        Log.d("FlutterGeolocator", "Stopping location service.");
        h hVar = this.f16915g;
        if (hVar != null && (fVar = this.f16914f) != null) {
            fVar.f26407a.remove(hVar);
            hVar.e();
        }
        if (this.f16910b) {
            Log.d("FlutterGeolocator", "Stop service in foreground.");
            stopForeground(1);
            b();
            this.f16910b = false;
            this.f16918j = null;
        }
        this.f16914f = null;
        this.f16918j = null;
        Log.d("FlutterGeolocator", "Destroyed location service.");
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i10, int i11) {
        return 1;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        Log.d("FlutterGeolocator", "Unbinding from location service.");
        return super.onUnbind(intent);
    }
}
