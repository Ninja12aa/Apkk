package p018b2;

import B.q;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.baseflow.geolocator.errors.ErrorCodes;
import com.baseflow.geolocator.location.LocationAccuracyStatus;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.Map;
import p034c2.b;
import p050d2.c;
import p050d2.f;
import p050d2.h;
import p050d2.j;
import p050d2.k;
import p050d2.o;
import p066e2.a;

/* JADX INFO: compiled from: MethodCallHandlerImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class g implements MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f16205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f16206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p050d2.g f16207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f16208d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Context f16209e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Activity f16210f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public MethodChannel f16211g;

    public g(a aVar, f fVar, p050d2.g gVar) {
        this.f16205a = aVar;
        this.f16206b = fVar;
        this.f16207c = gVar;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(@NonNull MethodCall methodCall, @NonNull final MethodChannel.Result result) {
        boolean z10;
        boolean z11;
        String str = methodCall.method;
        str.getClass();
        HashMap map = this.f16208d;
        f fVar = this.f16206b;
        a aVar = this.f16205a;
        LocationAccuracyStatus locationAccuracyStatus = null;
        switch (str) {
            case "getCurrentPosition":
                try {
                    Context context = this.f16209e;
                    aVar.getClass();
                    if (!a.d(context)) {
                        ErrorCodes errorCodes = ErrorCodes.permissionDenied;
                        result.error(errorCodes.toString(), errorCodes.toDescription(), null);
                    } else {
                        Map map2 = (Map) methodCall.arguments;
                        boolean zBooleanValue = map2.get("forceLocationManager") != null ? ((Boolean) map2.get("forceLocationManager")).booleanValue() : false;
                        k kVarA = k.a(map2);
                        final String str2 = (String) map2.get("requestId");
                        final boolean[] zArr = {false};
                        Context context2 = this.f16209e;
                        fVar.getClass();
                        final h hVarA = f.a(context2, zBooleanValue, kVarA);
                        map.put(str2, hVarA);
                        Activity activity = this.f16210f;
                        o oVar = new o() { // from class: b2.c
                            @Override // p050d2.o
                            public final void c(Location location) {
                                g gVar = this.f16193a;
                                gVar.getClass();
                                boolean[] zArr2 = zArr;
                                if (zArr2[0]) {
                                    return;
                                }
                                zArr2[0] = true;
                                h hVar = hVarA;
                                gVar.f16206b.f26407a.remove(hVar);
                                hVar.e();
                                gVar.f16208d.remove(str2);
                                result.success(j.a(location));
                            }
                        };
                        p034c2.a aVar2 = new p034c2.a() { // from class: b2.d
                            @Override // p034c2.a
                            public final void b(ErrorCodes errorCodes2) {
                                g gVar = this.f16198a;
                                gVar.getClass();
                                boolean[] zArr2 = zArr;
                                if (zArr2[0]) {
                                    return;
                                }
                                zArr2[0] = true;
                                h hVar = hVarA;
                                gVar.f16206b.f26407a.remove(hVar);
                                hVar.e();
                                gVar.f16208d.remove(str2);
                                result.error(errorCodes2.toString(), errorCodes2.toDescription(), null);
                            }
                        };
                        fVar.f26407a.add(hVarA);
                        hVarA.f(activity, oVar, aVar2);
                    }
                    break;
                } catch (b unused) {
                    ErrorCodes errorCodes2 = ErrorCodes.permissionDefinitionsNotFound;
                    result.error(errorCodes2.toString(), errorCodes2.toDescription(), null);
                }
                break;
            case "getLastKnownPosition":
                try {
                    Context context3 = this.f16209e;
                    aVar.getClass();
                    if (!a.d(context3)) {
                        ErrorCodes errorCodes3 = ErrorCodes.permissionDenied;
                        result.error(errorCodes3.toString(), errorCodes3.toDescription(), null);
                    } else {
                        Boolean bool = (Boolean) methodCall.argument("forceLocationManager");
                        Context context4 = this.f16209e;
                        boolean z12 = bool != null && bool.booleanValue();
                        q qVar = new q(result, 16);
                        e eVar = new e(result);
                        fVar.getClass();
                        f.a(context4, z12, null).b(qVar, eVar);
                    }
                    break;
                } catch (b unused2) {
                    ErrorCodes errorCodes4 = ErrorCodes.permissionDefinitionsNotFound;
                    result.error(errorCodes4.toString(), errorCodes4.toDescription(), null);
                    return;
                }
                break;
            case "openLocationSettings":
                Context context5 = this.f16209e;
                try {
                    Intent intent = new Intent();
                    intent.setAction("android.settings.LOCATION_SOURCE_SETTINGS");
                    intent.addCategory("android.intent.category.DEFAULT");
                    intent.addFlags(268435456);
                    intent.addFlags(1073741824);
                    intent.addFlags(8388608);
                    context5.startActivity(intent);
                    z10 = true;
                } catch (Exception unused3) {
                    z10 = false;
                }
                result.success(Boolean.valueOf(z10));
                break;
            case "openAppSettings":
                Context context6 = this.f16209e;
                try {
                    Intent intent2 = new Intent();
                    intent2.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent2.addCategory("android.intent.category.DEFAULT");
                    intent2.setData(Uri.parse("package:" + context6.getPackageName()));
                    intent2.addFlags(268435456);
                    intent2.addFlags(1073741824);
                    intent2.addFlags(8388608);
                    context6.startActivity(intent2);
                    z11 = true;
                } catch (Exception unused4) {
                    z11 = false;
                }
                result.success(Boolean.valueOf(z11));
                break;
            case "isLocationServiceEnabled":
                Context context7 = this.f16209e;
                c cVar = new c(result);
                if (context7 == null) {
                    fVar.getClass();
                    ErrorCodes errorCodes5 = ErrorCodes.locationServicesDisabled;
                    cVar.f26385a.error(errorCodes5.toString(), errorCodes5.toDescription(), null);
                }
                fVar.getClass();
                f.a(context7, false, null).d(cVar);
                break;
            case "checkPermission":
                try {
                    Context context8 = this.f16209e;
                    aVar.getClass();
                    result.success(Integer.valueOf(a.a(context8).toInt()));
                    break;
                } catch (b unused5) {
                    ErrorCodes errorCodes6 = ErrorCodes.permissionDefinitionsNotFound;
                    result.error(errorCodes6.toString(), errorCodes6.toDescription(), null);
                    return;
                }
                break;
            case "requestPermission":
                try {
                    aVar.e(this.f16210f, new e(result), new f(result));
                    break;
                } catch (b unused6) {
                    ErrorCodes errorCodes7 = ErrorCodes.permissionDefinitionsNotFound;
                    result.error(errorCodes7.toString(), errorCodes7.toDescription(), null);
                    return;
                }
                break;
            case "getLocationAccuracy":
                Context context9 = this.f16209e;
                this.f16207c.getClass();
                if (p270r0.a.a(context9, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                    locationAccuracyStatus = LocationAccuracyStatus.precise;
                } else if (p270r0.a.a(context9, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                    locationAccuracyStatus = LocationAccuracyStatus.reduced;
                } else {
                    ErrorCodes errorCodes8 = ErrorCodes.permissionDenied;
                    result.error(errorCodes8.toString(), errorCodes8.toDescription(), null);
                }
                if (locationAccuracyStatus != null) {
                    result.success(Integer.valueOf(locationAccuracyStatus.ordinal()));
                    break;
                }
                break;
            case "cancelGetCurrentPosition":
                String str3 = (String) ((Map) methodCall.arguments).get("requestId");
                h hVar = (h) map.get(str3);
                if (hVar != null) {
                    hVar.e();
                }
                map.remove(str3);
                result.success(null);
                break;
            default:
                result.notImplemented();
                break;
        }
    }
}
