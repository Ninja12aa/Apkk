package C1;

import E1.k;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.baseflow.geolocator.GeolocatorLocationService;
import io.flutter.Log;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodChannel;

/* loaded from: classes.dex */
public class d implements FlutterPlugin, ActivityAware {

    /* renamed from: S, reason: collision with root package name */
    public final F1.a f770S;

    /* renamed from: T, reason: collision with root package name */
    public final E1.f f771T;

    /* renamed from: U, reason: collision with root package name */
    public final E1.g f772U;

    /* renamed from: V, reason: collision with root package name */
    public GeolocatorLocationService f773V;

    /* renamed from: W, reason: collision with root package name */
    public h f774W;

    /* renamed from: X, reason: collision with root package name */
    public i f775X;

    /* renamed from: Y, reason: collision with root package name */
    public final c f776Y = new c(this);

    /* renamed from: Z, reason: collision with root package name */
    public e f777Z;

    /* renamed from: a0, reason: collision with root package name */
    public ActivityPluginBinding f778a0;

    public d() {
        F1.a aVar;
        E1.f fVar;
        E1.g gVar;
        synchronized (F1.a.class) {
            try {
                if (F1.a.f1486V == null) {
                    F1.a.f1486V = new F1.a();
                }
                aVar = F1.a.f1486V;
            } finally {
            }
        }
        this.f770S = aVar;
        synchronized (E1.f.class) {
            try {
                if (E1.f.f1267T == null) {
                    E1.f.f1267T = new E1.f();
                }
                fVar = E1.f.f1267T;
            } finally {
            }
        }
        this.f771T = fVar;
        synchronized (E1.g.class) {
            try {
                if (E1.g.f1269T == null) {
                    E1.g.f1269T = new E1.g(0);
                }
                gVar = E1.g.f1269T;
            } finally {
            }
        }
        this.f772U = gVar;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        Log.d("FlutterGeolocator", "Attaching Geolocator to activity");
        this.f778a0 = activityPluginBinding;
        if (activityPluginBinding != null) {
            activityPluginBinding.addActivityResultListener(this.f771T);
            this.f778a0.addRequestPermissionsResultListener(this.f770S);
        }
        h hVar = this.f774W;
        if (hVar != null) {
            hVar.f794X = activityPluginBinding.getActivity();
        }
        i iVar = this.f775X;
        if (iVar != null) {
            Activity activity = activityPluginBinding.getActivity();
            if (activity == null && iVar.f802Y != null && iVar.f797T != null) {
                iVar.b();
            }
            iVar.f799V = activity;
        }
        GeolocatorLocationService geolocatorLocationService = this.f773V;
        if (geolocatorLocationService != null) {
            geolocatorLocationService.f6659W = this.f778a0.getActivity();
        }
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        k kVar;
        F1.a aVar = this.f770S;
        E1.f fVar = this.f771T;
        h hVar = new h(aVar, fVar, this.f772U);
        this.f774W = hVar;
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        if (hVar.f795Y != null) {
            android.util.Log.w("MethodCallHandlerImpl", "Setting a method call handler before the last was disposed.");
            MethodChannel methodChannel = hVar.f795Y;
            if (methodChannel == null) {
                android.util.Log.d("MethodCallHandlerImpl", "Tried to stop listening when no MethodChannel had been initialized.");
            } else {
                methodChannel.setMethodCallHandler(null);
                hVar.f795Y = null;
            }
        }
        MethodChannel methodChannel2 = new MethodChannel(binaryMessenger, "flutter.baseflow.com/geolocator_android");
        hVar.f795Y = methodChannel2;
        methodChannel2.setMethodCallHandler(hVar);
        hVar.f793W = applicationContext;
        i iVar = new i(aVar, fVar);
        this.f775X = iVar;
        Context applicationContext2 = flutterPluginBinding.getApplicationContext();
        BinaryMessenger binaryMessenger2 = flutterPluginBinding.getBinaryMessenger();
        if (iVar.f797T != null) {
            android.util.Log.w("FlutterGeolocator", "Setting a event call handler before the last was disposed.");
            iVar.b();
        }
        EventChannel eventChannel = new EventChannel(binaryMessenger2, "flutter.baseflow.com/geolocator_updates_android");
        iVar.f797T = eventChannel;
        eventChannel.setStreamHandler(iVar);
        iVar.f798U = applicationContext2;
        e eVar = new e();
        this.f777Z = eVar;
        eVar.f780T = flutterPluginBinding.getApplicationContext();
        e eVar2 = this.f777Z;
        Context applicationContext3 = flutterPluginBinding.getApplicationContext();
        BinaryMessenger binaryMessenger3 = flutterPluginBinding.getBinaryMessenger();
        if (eVar2.f779S != null) {
            android.util.Log.w("LocationServiceHandler", "Setting a event call handler before the last was disposed.");
            if (eVar2.f779S != null) {
                Context context = eVar2.f780T;
                if (context != null && (kVar = eVar2.f781U) != null) {
                    context.unregisterReceiver(kVar);
                }
                eVar2.f779S.setStreamHandler(null);
                eVar2.f779S = null;
            }
        }
        EventChannel eventChannel2 = new EventChannel(binaryMessenger3, "flutter.baseflow.com/geolocator_service_updates_android");
        eVar2.f779S = eventChannel2;
        eventChannel2.setStreamHandler(eVar2);
        eVar2.f780T = applicationContext3;
        Context applicationContext4 = flutterPluginBinding.getApplicationContext();
        applicationContext4.bindService(new Intent(applicationContext4, (Class<?>) GeolocatorLocationService.class), this.f776Y, 1);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivity() {
        Log.d("FlutterGeolocator", "Detaching Geolocator from activity");
        ActivityPluginBinding activityPluginBinding = this.f778a0;
        if (activityPluginBinding != null) {
            activityPluginBinding.removeActivityResultListener(this.f771T);
            this.f778a0.removeRequestPermissionsResultListener(this.f770S);
        }
        h hVar = this.f774W;
        if (hVar != null) {
            hVar.f794X = null;
        }
        i iVar = this.f775X;
        if (iVar != null) {
            if (iVar.f802Y != null && iVar.f797T != null) {
                iVar.b();
            }
            iVar.f799V = null;
        }
        GeolocatorLocationService geolocatorLocationService = this.f773V;
        if (geolocatorLocationService != null) {
            geolocatorLocationService.f6659W = null;
        }
        if (this.f778a0 != null) {
            this.f778a0 = null;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        GeolocatorLocationService geolocatorLocationService = this.f773V;
        if (geolocatorLocationService != null) {
            geolocatorLocationService.f6657U--;
            android.util.Log.d("FlutterGeolocator", "Flutter engine disconnected. Connected engine count " + geolocatorLocationService.f6657U);
        }
        applicationContext.unbindService(this.f776Y);
        Log.d("FlutterGeolocator", "Disposing Geolocator services");
        h hVar = this.f774W;
        if (hVar != null) {
            MethodChannel methodChannel = hVar.f795Y;
            if (methodChannel == null) {
                android.util.Log.d("MethodCallHandlerImpl", "Tried to stop listening when no MethodChannel had been initialized.");
            } else {
                methodChannel.setMethodCallHandler(null);
                hVar.f795Y = null;
            }
            this.f774W.f794X = null;
            this.f774W = null;
        }
        i iVar = this.f775X;
        if (iVar != null) {
            iVar.b();
            this.f775X.f800W = null;
            this.f775X = null;
        }
        e eVar = this.f777Z;
        if (eVar != null) {
            eVar.f780T = null;
            if (eVar.f779S != null) {
                eVar.f779S.setStreamHandler(null);
                eVar.f779S = null;
            }
            this.f777Z = null;
        }
        GeolocatorLocationService geolocatorLocationService2 = this.f773V;
        if (geolocatorLocationService2 != null) {
            geolocatorLocationService2.f6659W = null;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        onAttachedToActivity(activityPluginBinding);
    }
}
