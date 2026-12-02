package com.baseflow.geolocator;

import android.app.Activity;
import android.app.Service;
import android.content.Intent;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import android.util.Log;
import c0.C0757f;
import l1.BinderC1381b;
import n1.C1477a;
import n1.f;
import n1.j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class GeolocatorLocationService extends Service {

    /* renamed from: d0, reason: collision with root package name */
    public static final /* synthetic */ int f6447d0 = 0;

    /* renamed from: Z, reason: collision with root package name */
    public j f6454Z;

    /* renamed from: H, reason: collision with root package name */
    public final BinderC1381b f6448H = new BinderC1381b(this);

    /* renamed from: L, reason: collision with root package name */
    public boolean f6449L = false;

    /* renamed from: M, reason: collision with root package name */
    public int f6450M = 0;

    /* renamed from: Q, reason: collision with root package name */
    public int f6451Q = 0;

    /* renamed from: X, reason: collision with root package name */
    public Activity f6452X = null;

    /* renamed from: Y, reason: collision with root package name */
    public f f6453Y = null;

    /* renamed from: a0, reason: collision with root package name */
    public PowerManager.WakeLock f6455a0 = null;

    /* renamed from: b0, reason: collision with root package name */
    public WifiManager.WifiLock f6456b0 = null;

    /* renamed from: c0, reason: collision with root package name */
    public C1477a f6457c0 = null;

    public final void a(C0757f c0757f) {
        WifiManager wifiManager;
        int i6;
        PowerManager powerManager;
        b();
        if (c0757f.f6335b && (powerManager = (PowerManager) getApplicationContext().getSystemService("power")) != null) {
            PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(1, "GeolocatorLocationService:Wakelock");
            this.f6455a0 = newWakeLock;
            newWakeLock.setReferenceCounted(false);
            this.f6455a0.acquire();
        }
        if (c0757f.f6334a && (wifiManager = (WifiManager) getApplicationContext().getSystemService("wifi")) != null) {
            if (Build.VERSION.SDK_INT < 29) {
                i6 = 3;
            } else {
                i6 = 4;
            }
            WifiManager.WifiLock createWifiLock = wifiManager.createWifiLock(i6, "GeolocatorLocationService:WifiLock");
            this.f6456b0 = createWifiLock;
            createWifiLock.setReferenceCounted(false);
            this.f6456b0.acquire();
        }
    }

    public final void b() {
        PowerManager.WakeLock wakeLock = this.f6455a0;
        if (wakeLock != null && wakeLock.isHeld()) {
            this.f6455a0.release();
            this.f6455a0 = null;
        }
        WifiManager.WifiLock wifiLock = this.f6456b0;
        if (wifiLock != null && wifiLock.isHeld()) {
            this.f6456b0.release();
            this.f6456b0 = null;
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        Log.d("FlutterGeolocator", "Binding to location service.");
        return this.f6448H;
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
        this.f6451Q--;
        Log.d("FlutterGeolocator", "Stopping location service.");
        j jVar = this.f6454Z;
        if (jVar != null && (fVar = this.f6453Y) != null) {
            fVar.f12124H.remove(jVar);
            jVar.e();
        }
        if (this.f6449L) {
            Log.d("FlutterGeolocator", "Stop service in foreground.");
            stopForeground(1);
            b();
            this.f6449L = false;
            this.f6457c0 = null;
        }
        this.f6453Y = null;
        this.f6457c0 = null;
        Log.d("FlutterGeolocator", "Destroyed location service.");
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i6, int i7) {
        return 1;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        Log.d("FlutterGeolocator", "Unbinding from location service.");
        return super.onUnbind(intent);
    }
}
