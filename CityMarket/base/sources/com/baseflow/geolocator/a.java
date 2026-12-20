package com.baseflow.geolocator;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import androidx.annotation.NonNull;
import io.flutter.Log;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodChannel;
import p018b2.b;
import p018b2.g;
import p018b2.h;
import p050d2.f;
import p050d2.l;

/* JADX INFO: compiled from: GeolocatorPlugin.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements FlutterPlugin, ActivityAware {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public GeolocatorLocationService f16923d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g f16924e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public h f16925f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b f16927h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ActivityPluginBinding f16928i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ServiceConnectionC0220a f16926g = new ServiceConnectionC0220a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p066e2.a f16920a = p066e2.a.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f16921b = f.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p050d2.g f16922c = p050d2.g.a();

    /* JADX INFO: renamed from: com.baseflow.geolocator.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GeolocatorPlugin.java */
    public class ServiceConnectionC0220a implements ServiceConnection {
        public ServiceConnectionC0220a() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Log.d("FlutterGeolocator", "Geolocator foreground service connected");
            if (iBinder instanceof GeolocatorLocationService.a) {
                GeolocatorLocationService geolocatorLocationService = ((GeolocatorLocationService.a) iBinder).f16919e;
                a aVar = a.this;
                aVar.getClass();
                Log.d("FlutterGeolocator", "Initializing Geolocator services");
                aVar.f16923d = geolocatorLocationService;
                geolocatorLocationService.f16914f = aVar.f16921b;
                geolocatorLocationService.f16911c++;
                android.util.Log.d("FlutterGeolocator", "Flutter engine connected. Connected engine count " + geolocatorLocationService.f16911c);
                h hVar = aVar.f16925f;
                if (hVar != null) {
                    hVar.f16216e = geolocatorLocationService;
                }
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            Log.d("FlutterGeolocator", "Geolocator foreground service disconnected");
            a aVar = a.this;
            GeolocatorLocationService geolocatorLocationService = aVar.f16923d;
            if (geolocatorLocationService != null) {
                geolocatorLocationService.f16913e = null;
                aVar.f16923d = null;
            }
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onAttachedToActivity(@NonNull ActivityPluginBinding activityPluginBinding) {
        Log.d("FlutterGeolocator", "Attaching Geolocator to activity");
        this.f16928i = activityPluginBinding;
        if (activityPluginBinding != null) {
            activityPluginBinding.addActivityResultListener(this.f16921b);
            this.f16928i.addRequestPermissionsResultListener(this.f16920a);
        }
        g gVar = this.f16924e;
        if (gVar != null) {
            gVar.f16210f = activityPluginBinding.getActivity();
        }
        h hVar = this.f16925f;
        if (hVar != null) {
            Activity activity = activityPluginBinding.getActivity();
            if (activity == null && hVar.f16218g != null && hVar.f16213b != null) {
                hVar.b();
            }
            hVar.f16215d = activity;
        }
        GeolocatorLocationService geolocatorLocationService = this.f16923d;
        if (geolocatorLocationService != null) {
            geolocatorLocationService.f16913e = this.f16928i.getActivity();
        }
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        l lVar;
        p066e2.a aVar = this.f16920a;
        f fVar = this.f16921b;
        g gVar = new g(aVar, fVar, this.f16922c);
        this.f16924e = gVar;
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        if (gVar.f16211g != null) {
            android.util.Log.w("MethodCallHandlerImpl", "Setting a method call handler before the last was disposed.");
            MethodChannel methodChannel = gVar.f16211g;
            if (methodChannel == null) {
                android.util.Log.d("MethodCallHandlerImpl", "Tried to stop listening when no MethodChannel had been initialized.");
            } else {
                methodChannel.setMethodCallHandler(null);
                gVar.f16211g = null;
            }
        }
        MethodChannel methodChannel2 = new MethodChannel(binaryMessenger, "flutter.baseflow.com/geolocator_android");
        gVar.f16211g = methodChannel2;
        methodChannel2.setMethodCallHandler(gVar);
        gVar.f16209e = applicationContext;
        h hVar = new h(aVar, fVar);
        this.f16925f = hVar;
        Context applicationContext2 = flutterPluginBinding.getApplicationContext();
        BinaryMessenger binaryMessenger2 = flutterPluginBinding.getBinaryMessenger();
        if (hVar.f16213b != null) {
            android.util.Log.w("FlutterGeolocator", "Setting a event call handler before the last was disposed.");
            hVar.b();
        }
        EventChannel eventChannel = new EventChannel(binaryMessenger2, "flutter.baseflow.com/geolocator_updates_android");
        hVar.f16213b = eventChannel;
        eventChannel.setStreamHandler(hVar);
        hVar.f16214c = applicationContext2;
        b bVar = new b();
        this.f16927h = bVar;
        bVar.f16191b = flutterPluginBinding.getApplicationContext();
        b bVar2 = this.f16927h;
        Context applicationContext3 = flutterPluginBinding.getApplicationContext();
        BinaryMessenger binaryMessenger3 = flutterPluginBinding.getBinaryMessenger();
        if (bVar2.f16190a != null) {
            android.util.Log.w("LocationServiceHandler", "Setting a event call handler before the last was disposed.");
            if (bVar2.f16190a != null) {
                Context context = bVar2.f16191b;
                if (context != null && (lVar = bVar2.f16192c) != null) {
                    context.unregisterReceiver(lVar);
                }
                bVar2.f16190a.setStreamHandler(null);
                bVar2.f16190a = null;
            }
        }
        EventChannel eventChannel2 = new EventChannel(binaryMessenger3, "flutter.baseflow.com/geolocator_service_updates_android");
        bVar2.f16190a = eventChannel2;
        eventChannel2.setStreamHandler(bVar2);
        bVar2.f16191b = applicationContext3;
        Context applicationContext4 = flutterPluginBinding.getApplicationContext();
        applicationContext4.bindService(new Intent(applicationContext4, (Class<?>) GeolocatorLocationService.class), this.f16926g, 1);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivity() {
        Log.d("FlutterGeolocator", "Detaching Geolocator from activity");
        ActivityPluginBinding activityPluginBinding = this.f16928i;
        if (activityPluginBinding != null) {
            activityPluginBinding.removeActivityResultListener(this.f16921b);
            this.f16928i.removeRequestPermissionsResultListener(this.f16920a);
        }
        g gVar = this.f16924e;
        if (gVar != null) {
            gVar.f16210f = null;
        }
        h hVar = this.f16925f;
        if (hVar != null) {
            if (hVar.f16218g != null && hVar.f16213b != null) {
                hVar.b();
            }
            hVar.f16215d = null;
        }
        GeolocatorLocationService geolocatorLocationService = this.f16923d;
        if (geolocatorLocationService != null) {
            geolocatorLocationService.f16913e = null;
        }
        if (this.f16928i != null) {
            this.f16928i = null;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        GeolocatorLocationService geolocatorLocationService = this.f16923d;
        if (geolocatorLocationService != null) {
            geolocatorLocationService.f16911c--;
            android.util.Log.d("FlutterGeolocator", "Flutter engine disconnected. Connected engine count " + geolocatorLocationService.f16911c);
        }
        applicationContext.unbindService(this.f16926g);
        Log.d("FlutterGeolocator", "Disposing Geolocator services");
        g gVar = this.f16924e;
        if (gVar != null) {
            MethodChannel methodChannel = gVar.f16211g;
            if (methodChannel == null) {
                android.util.Log.d("MethodCallHandlerImpl", "Tried to stop listening when no MethodChannel had been initialized.");
            } else {
                methodChannel.setMethodCallHandler(null);
                gVar.f16211g = null;
            }
            this.f16924e.f16210f = null;
            this.f16924e = null;
        }
        h hVar = this.f16925f;
        if (hVar != null) {
            hVar.b();
            this.f16925f.f16216e = null;
            this.f16925f = null;
        }
        b bVar = this.f16927h;
        if (bVar != null) {
            bVar.f16191b = null;
            if (bVar.f16190a != null) {
                bVar.f16190a.setStreamHandler(null);
                bVar.f16190a = null;
            }
            this.f16927h = null;
        }
        GeolocatorLocationService geolocatorLocationService2 = this.f16923d;
        if (geolocatorLocationService2 != null) {
            geolocatorLocationService2.f16913e = null;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onReattachedToActivityForConfigChanges(@NonNull ActivityPluginBinding activityPluginBinding) {
        onAttachedToActivity(activityPluginBinding);
    }
}
