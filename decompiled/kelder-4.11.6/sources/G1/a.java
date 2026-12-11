package G1;

import C1.g;
import W2.u;
import X2.AbstractC0328t4;
import X2.AbstractC0347x;
import android.app.Activity;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.Log;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class a implements MethodChannel.MethodCallHandler {

    /* renamed from: S, reason: collision with root package name */
    public final Context f1702S;

    /* renamed from: T, reason: collision with root package name */
    public final d f1703T;

    public a(Context context, L3.a aVar, d dVar, u uVar) {
        this.f1702S = context;
        this.f1703T = dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        Context context;
        d dVar;
        boolean isLocationEnabled;
        List<ResolveInfo> queryIntentActivities;
        PackageManager.ResolveInfoFlags of;
        String str = methodCall.method;
        str.getClass();
        context = this.f1702S;
        dVar = this.f1703T;
        switch (str) {
            case "checkServiceStatus":
                int parseInt = Integer.parseInt(methodCall.arguments.toString());
                Objects.requireNonNull(result);
                if (context == null) {
                    Log.d("permissions_handler", "Context cannot be null.");
                    result.error("PermissionHandler.ServiceManager", "Android context cannot be null.", null);
                    break;
                } else if (parseInt != 3 && parseInt != 4 && parseInt != 5) {
                    if (parseInt == 21) {
                        result.success(Integer.valueOf(((BluetoothManager) context.getSystemService("bluetooth")).getAdapter().isEnabled() ? 1 : 0));
                        break;
                    } else if (parseInt == 8) {
                        PackageManager packageManager = context.getPackageManager();
                        if (packageManager.hasSystemFeature("android.hardware.telephony")) {
                            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                            if (telephonyManager != null && telephonyManager.getPhoneType() != 0) {
                                Intent intent = new Intent("android.intent.action.CALL");
                                intent.setData(Uri.parse("tel:123123"));
                                if (Build.VERSION.SDK_INT >= 33) {
                                    of = PackageManager.ResolveInfoFlags.of(0L);
                                    queryIntentActivities = packageManager.queryIntentActivities(intent, of);
                                } else {
                                    queryIntentActivities = packageManager.queryIntentActivities(intent, 0);
                                }
                                if (queryIntentActivities.isEmpty()) {
                                    result.success(2);
                                    break;
                                } else if (telephonyManager.getSimState() != 5) {
                                    result.success(0);
                                    break;
                                } else {
                                    result.success(1);
                                    break;
                                }
                            } else {
                                result.success(2);
                                break;
                            }
                        } else {
                            result.success(2);
                            break;
                        }
                    } else if (parseInt == 16) {
                        result.success(1);
                        break;
                    } else {
                        result.success(2);
                        break;
                    }
                } else {
                    int i5 = 0;
                    i5 = 0;
                    i5 = 0;
                    if (Build.VERSION.SDK_INT >= 28) {
                        LocationManager locationManager = (LocationManager) context.getSystemService(LocationManager.class);
                        if (locationManager != null) {
                            isLocationEnabled = locationManager.isLocationEnabled();
                            i5 = isLocationEnabled;
                        }
                    } else {
                        try {
                            if (Settings.Secure.getInt(context.getContentResolver(), "location_mode") != 0) {
                                i5 = 1;
                            }
                        } catch (Settings.SettingNotFoundException e6) {
                            e6.printStackTrace();
                        }
                    }
                    result.success(Integer.valueOf(i5));
                    break;
                }
                break;
            case "shouldShowRequestPermissionRationale":
                int parseInt2 = Integer.parseInt(methodCall.arguments.toString());
                Objects.requireNonNull(result);
                Activity activity = dVar.f1709U;
                if (activity == null) {
                    Log.d("permissions_handler", "Unable to detect current Activity.");
                    result.error("PermissionHandler.PermissionManager", "Unable to detect current Android Activity.", null);
                    break;
                } else {
                    ArrayList c6 = AbstractC0347x.c(activity, parseInt2);
                    if (c6 == null) {
                        Log.d("permissions_handler", "No android specific permissions needed for: " + parseInt2);
                        result.success(Boolean.FALSE);
                        break;
                    } else if (c6.isEmpty()) {
                        Log.d("permissions_handler", "No permissions found in manifest for: " + parseInt2 + " no need to show request rationale");
                        result.success(Boolean.FALSE);
                        break;
                    } else {
                        result.success(Boolean.valueOf(AbstractC0328t4.e(dVar.f1709U, (String) c6.get(0))));
                        break;
                    }
                }
            case "checkPermissionStatus":
                int parseInt3 = Integer.parseInt(methodCall.arguments.toString());
                Objects.requireNonNull(result);
                result.success(Integer.valueOf(dVar.a(parseInt3)));
                break;
            case "openAppSettings":
                Objects.requireNonNull(result);
                if (context == null) {
                    Log.d("permissions_handler", "Context cannot be null.");
                    result.error("PermissionHandler.AppSettingsManager", "Android context cannot be null.", null);
                    break;
                } else {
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
                        break;
                    } catch (Exception unused) {
                        result.success(Boolean.FALSE);
                        return;
                    }
                }
            case "requestPermissions":
                List<Integer> list = (List) methodCall.arguments();
                Objects.requireNonNull(result);
                g gVar = new g(result, 4);
                if (dVar.f1710V > 0) {
                    result.error("PermissionHandler.PermissionManager", "A request for permissions is already running, please wait for it to finish before doing another request (note that you can request multiple permissions at the same time).", null);
                    break;
                } else if (dVar.f1709U == null) {
                    Log.d("permissions_handler", "Unable to detect current Activity.");
                    result.error("PermissionHandler.PermissionManager", "Unable to detect current Android Activity.", null);
                    break;
                } else {
                    dVar.f1708T = gVar;
                    dVar.f1711W = new HashMap();
                    dVar.f1710V = 0;
                    ArrayList arrayList = new ArrayList();
                    for (Integer num : list) {
                        if (dVar.a(num.intValue()) != 1) {
                            ArrayList c7 = AbstractC0347x.c(dVar.f1709U, num.intValue());
                            if (c7 != null && !c7.isEmpty()) {
                                int i6 = Build.VERSION.SDK_INT;
                                if (num.intValue() == 16) {
                                    dVar.c(209, "android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
                                } else if (i6 >= 30 && num.intValue() == 22) {
                                    dVar.c(210, "android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION");
                                } else if (num.intValue() == 23) {
                                    dVar.c(211, "android.settings.action.MANAGE_OVERLAY_PERMISSION");
                                } else if (i6 >= 26 && num.intValue() == 24) {
                                    dVar.c(212, "android.settings.MANAGE_UNKNOWN_APP_SOURCES");
                                } else if (num.intValue() == 27) {
                                    dVar.c(213, "android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS");
                                } else if (i6 >= 31 && num.intValue() == 34) {
                                    dVar.c(214, "android.settings.REQUEST_SCHEDULE_EXACT_ALARM");
                                } else if (num.intValue() != 37 && num.intValue() != 0) {
                                    arrayList.addAll(c7);
                                    dVar.f1710V = c7.size() + dVar.f1710V;
                                } else if (dVar.b()) {
                                    arrayList.add("android.permission.WRITE_CALENDAR");
                                    arrayList.add("android.permission.READ_CALENDAR");
                                    dVar.f1710V += 2;
                                } else {
                                    dVar.f1711W.put(num, 0);
                                }
                            } else if (!dVar.f1711W.containsKey(num)) {
                                dVar.f1711W.put(num, 0);
                                if (num.intValue() != 22 || Build.VERSION.SDK_INT >= 30) {
                                    dVar.f1711W.put(num, 0);
                                } else {
                                    dVar.f1711W.put(num, 2);
                                }
                            }
                        } else if (!dVar.f1711W.containsKey(num)) {
                            dVar.f1711W.put(num, 1);
                        }
                    }
                    if (arrayList.size() > 0) {
                        AbstractC0328t4.d(dVar.f1709U, (String[]) arrayList.toArray(new String[0]), 24);
                    }
                    g gVar2 = dVar.f1708T;
                    if (gVar2 != null && dVar.f1710V == 0) {
                        gVar2.f788T.success(dVar.f1711W);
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
