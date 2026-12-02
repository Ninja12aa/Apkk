package l1;

import O3.B;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import c5.InterfaceC0783a;
import com.baseflow.geolocator.GeolocatorLocationService;
import e3.m;
import g5.InterfaceC1012f;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodChannel;
import n.H0;
import n1.h;
import n1.j;
import o1.C1495b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class d implements InterfaceC0783a, d5.a {

    /* renamed from: H, reason: collision with root package name */
    public final C1495b f11475H;

    /* renamed from: L, reason: collision with root package name */
    public final n1.f f11476L;

    /* renamed from: M, reason: collision with root package name */
    public final h f11477M;

    /* renamed from: Q, reason: collision with root package name */
    public GeolocatorLocationService f11478Q;

    /* renamed from: X, reason: collision with root package name */
    public f f11479X;

    /* renamed from: Y, reason: collision with root package name */
    public H0 f11480Y;

    /* renamed from: Z, reason: collision with root package name */
    public final c f11481Z = new c(this);

    /* renamed from: a0, reason: collision with root package name */
    public m f11482a0;

    /* renamed from: b0, reason: collision with root package name */
    public ActivityPluginBinding f11483b0;

    /* JADX WARN: Type inference failed for: r1v8, types: [o1.b, java.lang.Object] */
    public d() {
        C1495b c1495b;
        n1.f fVar;
        h hVar;
        synchronized (C1495b.class) {
            try {
                if (C1495b.f12180Q == null) {
                    C1495b.f12180Q = new Object();
                }
                c1495b = C1495b.f12180Q;
            } finally {
            }
        }
        this.f11475H = c1495b;
        synchronized (n1.f.class) {
            try {
                if (n1.f.f12123L == null) {
                    n1.f.f12123L = new n1.f();
                }
                fVar = n1.f.f12123L;
            } finally {
            }
        }
        this.f11476L = fVar;
        synchronized (h.class) {
            try {
                if (h.f12125L == null) {
                    h.f12125L = new h(0);
                }
                hVar = h.f12125L;
            } finally {
            }
        }
        this.f11477M = hVar;
    }

    @Override // d5.a
    public final void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        this.f11483b0 = activityPluginBinding;
        if (activityPluginBinding != null) {
            activityPluginBinding.e(this.f11476L);
            this.f11483b0.g(this.f11475H);
        }
        f fVar = this.f11479X;
        if (fVar != null) {
            fVar.f11494Y = activityPluginBinding.f();
        }
        H0 h0 = this.f11480Y;
        if (h0 != null) {
            Activity f2 = activityPluginBinding.f();
            if (f2 == null && ((j) h0.f11853Z) != null && ((m) h0.f11849M) != null) {
                h0.p();
            }
            h0.f11850Q = f2;
        }
        GeolocatorLocationService geolocatorLocationService = this.f11478Q;
        if (geolocatorLocationService != null) {
            geolocatorLocationService.f6452X = this.f11483b0.f();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [g5.h, java.lang.Object, n.H0] */
    @Override // c5.InterfaceC0783a
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        B b6;
        h hVar = this.f11477M;
        C1495b c1495b = this.f11475H;
        n1.f fVar = this.f11476L;
        f fVar2 = new f(c1495b, fVar, hVar);
        this.f11479X = fVar2;
        Context context = flutterPlugin$FlutterPluginBinding.f7745a;
        InterfaceC1012f interfaceC1012f = flutterPlugin$FlutterPluginBinding.f7746b;
        if (fVar2.f11495Z != null) {
            Log.w("MethodCallHandlerImpl", "Setting a method call handler before the last was disposed.");
            MethodChannel methodChannel = fVar2.f11495Z;
            if (methodChannel == null) {
                Log.d("MethodCallHandlerImpl", "Tried to stop listening when no MethodChannel had been initialized.");
            } else {
                methodChannel.b(null);
                fVar2.f11495Z = null;
            }
        }
        MethodChannel methodChannel2 = new MethodChannel(interfaceC1012f, "flutter.baseflow.com/geolocator_android");
        fVar2.f11495Z = methodChannel2;
        methodChannel2.b(fVar2);
        fVar2.f11493X = context;
        ?? obj = new Object();
        obj.f11848L = c1495b;
        obj.f11852Y = fVar;
        this.f11480Y = obj;
        if (((m) obj.f11849M) != null) {
            Log.w("FlutterGeolocator", "Setting a event call handler before the last was disposed.");
            obj.p();
        }
        m mVar = new m(interfaceC1012f, "flutter.baseflow.com/geolocator_updates_android");
        obj.f11849M = mVar;
        mVar.U(obj);
        obj.f11847H = context;
        m mVar2 = new m(17);
        this.f11482a0 = mVar2;
        mVar2.f7338Q = context;
        if (((m) mVar2.f7337M) != null) {
            Log.w("LocationServiceHandler", "Setting a event call handler before the last was disposed.");
            if (((m) mVar2.f7337M) != null) {
                Context context2 = (Context) mVar2.f7338Q;
                if (context2 != null && (b6 = (B) mVar2.f7336L) != null) {
                    context2.unregisterReceiver(b6);
                }
                ((m) mVar2.f7337M).U(null);
                mVar2.f7337M = null;
            }
        }
        m mVar3 = new m(interfaceC1012f, "flutter.baseflow.com/geolocator_service_updates_android");
        mVar2.f7337M = mVar3;
        mVar3.U(mVar2);
        mVar2.f7338Q = context;
        context.bindService(new Intent(context, (Class<?>) GeolocatorLocationService.class), this.f11481Z, 1);
    }

    @Override // d5.a
    public final void onDetachedFromActivity() {
        ActivityPluginBinding activityPluginBinding = this.f11483b0;
        if (activityPluginBinding != null) {
            activityPluginBinding.b(this.f11476L);
            this.f11483b0.d(this.f11475H);
        }
        f fVar = this.f11479X;
        if (fVar != null) {
            fVar.f11494Y = null;
        }
        H0 h0 = this.f11480Y;
        if (h0 != null) {
            if (((j) h0.f11853Z) != null && ((m) h0.f11849M) != null) {
                h0.p();
            }
            h0.f11850Q = null;
        }
        GeolocatorLocationService geolocatorLocationService = this.f11478Q;
        if (geolocatorLocationService != null) {
            geolocatorLocationService.f6452X = null;
        }
        if (this.f11483b0 != null) {
            this.f11483b0 = null;
        }
    }

    @Override // d5.a
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // c5.InterfaceC0783a
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        Context context = flutterPlugin$FlutterPluginBinding.f7745a;
        GeolocatorLocationService geolocatorLocationService = this.f11478Q;
        if (geolocatorLocationService != null) {
            geolocatorLocationService.f6450M--;
            Log.d("FlutterGeolocator", "Flutter engine disconnected. Connected engine count " + geolocatorLocationService.f6450M);
        }
        context.unbindService(this.f11481Z);
        f fVar = this.f11479X;
        if (fVar != null) {
            MethodChannel methodChannel = fVar.f11495Z;
            if (methodChannel == null) {
                Log.d("MethodCallHandlerImpl", "Tried to stop listening when no MethodChannel had been initialized.");
            } else {
                methodChannel.b(null);
                fVar.f11495Z = null;
            }
            this.f11479X.f11494Y = null;
            this.f11479X = null;
        }
        H0 h0 = this.f11480Y;
        if (h0 != null) {
            h0.p();
            this.f11480Y.f11851X = null;
            this.f11480Y = null;
        }
        m mVar = this.f11482a0;
        if (mVar != null) {
            mVar.f7338Q = null;
            if (((m) mVar.f7337M) != null) {
                ((m) mVar.f7337M).U(null);
                mVar.f7337M = null;
            }
            this.f11482a0 = null;
        }
        GeolocatorLocationService geolocatorLocationService2 = this.f11478Q;
        if (geolocatorLocationService2 != null) {
            geolocatorLocationService2.f6452X = null;
        }
    }

    @Override // d5.a
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        onAttachedToActivity(activityPluginBinding);
    }
}
