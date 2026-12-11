package C1;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import com.baseflow.geolocator.GeolocatorLocationService;
import io.flutter.plugin.common.EventChannel;

/* loaded from: classes.dex */
public final class i implements EventChannel.StreamHandler {

    /* renamed from: S, reason: collision with root package name */
    public final F1.a f796S;

    /* renamed from: T, reason: collision with root package name */
    public EventChannel f797T;

    /* renamed from: U, reason: collision with root package name */
    public Context f798U;

    /* renamed from: V, reason: collision with root package name */
    public Activity f799V;

    /* renamed from: W, reason: collision with root package name */
    public GeolocatorLocationService f800W;

    /* renamed from: X, reason: collision with root package name */
    public final E1.f f801X;

    /* renamed from: Y, reason: collision with root package name */
    public E1.h f802Y;

    public i(F1.a aVar, E1.f fVar) {
        this.f796S = aVar;
        this.f801X = fVar;
    }

    public final void a(boolean z2) {
        E1.f fVar;
        E1.f fVar2;
        Log.e("FlutterGeolocator", "Geolocator position updates stopped");
        GeolocatorLocationService geolocatorLocationService = this.f800W;
        if (geolocatorLocationService == null || (!z2 ? geolocatorLocationService.f6657U == 0 : geolocatorLocationService.f6658V == 1)) {
            Log.e("FlutterGeolocator", "There is still another flutter engine connected, not stopping location service");
        } else {
            geolocatorLocationService.f6658V--;
            Log.d("FlutterGeolocator", "Stopping location service.");
            E1.h hVar = geolocatorLocationService.f6661Y;
            if (hVar != null && (fVar2 = geolocatorLocationService.f6660X) != null) {
                fVar2.f1268S.remove(hVar);
                hVar.e();
            }
            GeolocatorLocationService geolocatorLocationService2 = this.f800W;
            if (geolocatorLocationService2.f6656T) {
                Log.d("FlutterGeolocator", "Stop service in foreground.");
                geolocatorLocationService2.stopForeground(1);
                geolocatorLocationService2.b();
                geolocatorLocationService2.f6656T = false;
                geolocatorLocationService2.f6664b0 = null;
            }
        }
        E1.h hVar2 = this.f802Y;
        if (hVar2 == null || (fVar = this.f801X) == null) {
            return;
        }
        fVar.f1268S.remove(hVar2);
        hVar2.e();
        this.f802Y = null;
    }

    public final void b() {
        if (this.f797T == null) {
            Log.d("FlutterGeolocator", "Tried to stop listening when no MethodChannel had been initialized.");
            return;
        }
        a(false);
        this.f797T.setStreamHandler(null);
        this.f797T = null;
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public final void onCancel(Object obj) {
        a(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001e A[Catch: b -> 0x01a9, TRY_LEAVE, TryCatch #0 {b -> 0x01a9, blocks: (B:3:0x0006, B:9:0x001e), top: B:2:0x0006 }] */
    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onListen(java.lang.Object r21, io.flutter.plugin.common.EventChannel.EventSink r22) {
        /*
            Method dump skipped, instructions count: 437
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: C1.i.onListen(java.lang.Object, io.flutter.plugin.common.EventChannel$EventSink):void");
    }
}
