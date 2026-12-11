package com.baseflow.geolocator;

import B.C0009c0;
import C1.b;
import E1.c;
import E1.f;
import E1.h;
import android.app.Activity;
import android.app.Service;
import android.content.Intent;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import android.util.Log;

/* loaded from: classes.dex */
public class GeolocatorLocationService extends Service {

    /* renamed from: c0, reason: collision with root package name */
    public static final /* synthetic */ int f6654c0 = 0;

    /* renamed from: Y, reason: collision with root package name */
    public h f6661Y;

    /* renamed from: S, reason: collision with root package name */
    public final b f6655S = new b(this);

    /* renamed from: T, reason: collision with root package name */
    public boolean f6656T = false;

    /* renamed from: U, reason: collision with root package name */
    public int f6657U = 0;

    /* renamed from: V, reason: collision with root package name */
    public int f6658V = 0;

    /* renamed from: W, reason: collision with root package name */
    public Activity f6659W = null;

    /* renamed from: X, reason: collision with root package name */
    public f f6660X = null;

    /* renamed from: Z, reason: collision with root package name */
    public PowerManager.WakeLock f6662Z = null;

    /* renamed from: a0, reason: collision with root package name */
    public WifiManager.WifiLock f6663a0 = null;

    /* renamed from: b0, reason: collision with root package name */
    public C0009c0 f6664b0 = null;

    public final void a(c cVar) {
        WifiManager wifiManager;
        PowerManager powerManager;
        b();
        if (cVar.f1253f && (powerManager = (PowerManager) getApplicationContext().getSystemService("power")) != null) {
            PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(1, "GeolocatorLocationService:Wakelock");
            this.f6662Z = newWakeLock;
            newWakeLock.setReferenceCounted(false);
            this.f6662Z.acquire();
        }
        if (!cVar.f1252e || (wifiManager = (WifiManager) getApplicationContext().getSystemService("wifi")) == null) {
            return;
        }
        WifiManager.WifiLock createWifiLock = wifiManager.createWifiLock(Build.VERSION.SDK_INT < 29 ? 3 : 4, "GeolocatorLocationService:WifiLock");
        this.f6663a0 = createWifiLock;
        createWifiLock.setReferenceCounted(false);
        this.f6663a0.acquire();
    }

    public final void b() {
        PowerManager.WakeLock wakeLock = this.f6662Z;
        if (wakeLock != null && wakeLock.isHeld()) {
            this.f6662Z.release();
            this.f6662Z = null;
        }
        WifiManager.WifiLock wifiLock = this.f6663a0;
        if (wifiLock == null || !wifiLock.isHeld()) {
            return;
        }
        this.f6663a0.release();
        this.f6663a0 = null;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        Log.d("FlutterGeolocator", "Binding to location service.");
        return this.f6655S;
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
        this.f6658V--;
        Log.d("FlutterGeolocator", "Stopping location service.");
        h hVar = this.f6661Y;
        if (hVar != null && (fVar = this.f6660X) != null) {
            fVar.f1268S.remove(hVar);
            hVar.e();
        }
        if (this.f6656T) {
            Log.d("FlutterGeolocator", "Stop service in foreground.");
            stopForeground(1);
            b();
            this.f6656T = false;
            this.f6664b0 = null;
        }
        this.f6660X = null;
        this.f6664b0 = null;
        Log.d("FlutterGeolocator", "Destroyed location service.");
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i5, int i6) {
        return 1;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        Log.d("FlutterGeolocator", "Unbinding from location service.");
        return super.onUnbind(intent);
    }
}
