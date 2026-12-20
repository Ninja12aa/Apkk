package p082f2;

import android.app.Activity;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.Log;
import androidx.annotation.NonNull;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import p018b2.f;
import p238p0.C3144a;

/* JADX INFO: compiled from: MethodCallHandlerImpl.java */
/* JADX INFO: loaded from: classes.dex */
public final class b implements MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f27227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f27228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f27229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f27230d;

    public b(Context context, a aVar, d dVar, f fVar) {
        this.f27227a = context;
        this.f27228b = aVar;
        this.f27229c = dVar;
        this.f27230d = fVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [int] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v9 */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(@NonNull MethodCall methodCall, @NonNull MethodChannel.Result result) {
        ?? IsLocationEnabled;
        String str = methodCall.method;
        str.getClass();
        Context context = this.f27227a;
        d dVar = this.f27229c;
        switch (str) {
            case "checkServiceStatus":
                int i10 = Integer.parseInt(methodCall.arguments.toString());
                Objects.requireNonNull(result);
                this.f27230d.getClass();
                if (context != null) {
                    if (i10 == 3 || i10 == 4 || i10 == 5) {
                        boolean z10 = false;
                        if (Build.VERSION.SDK_INT >= 28) {
                            LocationManager locationManager = (LocationManager) context.getSystemService(LocationManager.class);
                            if (locationManager != null) {
                                IsLocationEnabled = locationManager.isLocationEnabled();
                            }
                            result.success(Integer.valueOf((int) IsLocationEnabled));
                            break;
                        } else {
                            try {
                                if (Settings.Secure.getInt(context.getContentResolver(), "location_mode") != 0) {
                                    z10 = true;
                                }
                            } catch (Settings.SettingNotFoundException e10) {
                                e10.printStackTrace();
                            }
                        }
                        IsLocationEnabled = z10;
                        result.success(Integer.valueOf((int) IsLocationEnabled));
                    } else if (i10 == 21) {
                        result.success(Integer.valueOf(((BluetoothManager) context.getSystemService("bluetooth")).getAdapter().isEnabled() ? 1 : 0));
                    } else if (i10 == 8) {
                        PackageManager packageManager = context.getPackageManager();
                        if (packageManager.hasSystemFeature("android.hardware.telephony")) {
                            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                            if (telephonyManager == null || telephonyManager.getPhoneType() == 0) {
                                result.success(2);
                            } else {
                                Intent intent = new Intent("android.intent.action.CALL");
                                intent.setData(Uri.parse("tel:123123"));
                                if ((Build.VERSION.SDK_INT >= 33 ? packageManager.queryIntentActivities(intent, PackageManager.ResolveInfoFlags.of(0L)) : packageManager.queryIntentActivities(intent, 0)).isEmpty()) {
                                    result.success(2);
                                } else if (telephonyManager.getSimState() != 5) {
                                    result.success(0);
                                } else {
                                    result.success(1);
                                }
                            }
                        } else {
                            result.success(2);
                        }
                    } else if (i10 == 16) {
                        result.success(1);
                    } else {
                        result.success(2);
                    }
                    break;
                } else {
                    Log.d("permissions_handler", "Context cannot be null.");
                    result.error("PermissionHandler.ServiceManager", "Android context cannot be null.", null);
                    break;
                }
                break;
            case "shouldShowRequestPermissionRationale":
                int i11 = Integer.parseInt(methodCall.arguments.toString());
                Objects.requireNonNull(result);
                Activity activity = dVar.f27236c;
                if (activity != null) {
                    ArrayList arrayListC = e.c(activity, i11);
                    if (arrayListC == null) {
                        Log.d("permissions_handler", "No android specific permissions needed for: " + i11);
                        result.success(Boolean.FALSE);
                    } else if (arrayListC.isEmpty()) {
                        Log.d("permissions_handler", "No permissions found in manifest for: " + i11 + " no need to show request rationale");
                        result.success(Boolean.FALSE);
                    } else {
                        result.success(Boolean.valueOf(C3144a.f(dVar.f27236c, (String) arrayListC.get(0))));
                    }
                    break;
                } else {
                    Log.d("permissions_handler", "Unable to detect current Activity.");
                    result.error("PermissionHandler.PermissionManager", "Unable to detect current Android Activity.", null);
                    break;
                }
                break;
            case "checkPermissionStatus":
                int i12 = Integer.parseInt(methodCall.arguments.toString());
                Objects.requireNonNull(result);
                result.success(Integer.valueOf(dVar.a(i12)));
                break;
            case "openAppSettings":
                Objects.requireNonNull(result);
                this.f27228b.getClass();
                if (context != null) {
                    try {
                        Intent intent2 = new Intent();
                        intent2.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent2.addCategory("android.intent.category.DEFAULT");
                        intent2.setData(Uri.parse("package:" + context.getPackageName()));
                        intent2.addFlags(268435456);
                        intent2.addFlags(1073741824);
                        intent2.addFlags(8388608);
                        context.startActivity(intent2);
                        result.success(Boolean.TRUE);
                    } catch (Exception unused) {
                        result.success(Boolean.FALSE);
                        return;
                    }
                    break;
                } else {
                    Log.d("permissions_handler", "Context cannot be null.");
                    result.error("PermissionHandler.AppSettingsManager", "Android context cannot be null.", null);
                    break;
                }
                break;
            case "requestPermissions":
                List<Integer> list = (List) methodCall.arguments();
                Objects.requireNonNull(result);
                f fVar = new f(result);
                if (dVar.f27237d > 0) {
                    result.error("PermissionHandler.PermissionManager", "A request for permissions is already running, please wait for it to finish before doing another request (note that you can request multiple permissions at the same time).", null);
                    break;
                } else if (dVar.f27236c == null) {
                    Log.d("permissions_handler", "Unable to detect current Activity.");
                    result.error("PermissionHandler.PermissionManager", "Unable to detect current Android Activity.", null);
                    break;
                } else {
                    dVar.f27235b = fVar;
                    dVar.f27238e = new HashMap();
                    dVar.f27237d = 0;
                    ArrayList arrayList = new ArrayList();
                    for (Integer num : list) {
                        if (dVar.a(num.intValue()) != 1) {
                            ArrayList arrayListC2 = e.c(dVar.f27236c, num.intValue());
                            if (arrayListC2 != null && !arrayListC2.isEmpty()) {
                                int i13 = Build.VERSION.SDK_INT;
                                if (num.intValue() == 16) {
                                    dVar.c(209, "android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
                                } else if (i13 >= 30 && num.intValue() == 22) {
                                    dVar.c(210, "android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION");
                                } else if (num.intValue() == 23) {
                                    dVar.c(211, "android.settings.action.MANAGE_OVERLAY_PERMISSION");
                                } else if (num.intValue() == 24) {
                                    dVar.c(212, "android.settings.MANAGE_UNKNOWN_APP_SOURCES");
                                } else if (num.intValue() == 27) {
                                    dVar.c(213, "android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS");
                                } else if (i13 >= 31 && num.intValue() == 34) {
                                    dVar.c(214, "android.settings.REQUEST_SCHEDULE_EXACT_ALARM");
                                } else if (num.intValue() != 37 && num.intValue() != 0) {
                                    arrayList.addAll(arrayListC2);
                                    dVar.f27237d = arrayListC2.size() + dVar.f27237d;
                                } else if (dVar.b()) {
                                    arrayList.add("android.permission.WRITE_CALENDAR");
                                    arrayList.add("android.permission.READ_CALENDAR");
                                    dVar.f27237d += 2;
                                } else {
                                    dVar.f27238e.put(num, 0);
                                }
                            } else if (!dVar.f27238e.containsKey(num)) {
                                dVar.f27238e.put(num, 0);
                                if (num.intValue() != 22 || Build.VERSION.SDK_INT >= 30) {
                                    dVar.f27238e.put(num, 0);
                                } else {
                                    dVar.f27238e.put(num, 2);
                                }
                            }
                        } else if (!dVar.f27238e.containsKey(num)) {
                            dVar.f27238e.put(num, 1);
                        }
                    }
                    if (arrayList.size() > 0) {
                        C3144a.e(dVar.f27236c, (String[]) arrayList.toArray(new String[0]), 24);
                    }
                    f fVar2 = dVar.f27235b;
                    if (fVar2 != null && dVar.f27237d == 0) {
                        fVar2.f16204a.success(dVar.f27238e);
                        break;
                    }
                }
                break;
            default:
                result.notImplemented();
                break;
        }
    }
}
