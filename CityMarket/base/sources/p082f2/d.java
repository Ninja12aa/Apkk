package p082f2;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.provider.Settings;
import android.util.Log;
import androidx.annotation.NonNull;
import com.appsflyer.attribution.RequestError;
import com.huawei.hms.api.ConnectionResult;
import io.flutter.plugin.common.PluginRegistry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import p018b2.f;
import p238p0.E;
import p270r0.a;

/* JADX INFO: compiled from: PermissionManager.java */
/* JADX INFO: loaded from: classes.dex */
public final class d implements PluginRegistry.ActivityResultListener, PluginRegistry.RequestPermissionsResultListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Context f27234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f f27235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Activity f27236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27237d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public HashMap f27238e;

    public d(@NonNull Context context) {
        this.f27234a = context;
    }

    public final int a(int i10) {
        int i11 = 0;
        Context context = this.f27234a;
        if (i10 == 17) {
            if (Build.VERSION.SDK_INT < 33) {
                return E.a.a(E.b(context).f34189b) ? 1 : 0;
            }
            if (context.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
                return 1;
            }
            return e.b(this.f27236c, "android.permission.POST_NOTIFICATIONS");
        }
        if (i10 == 21) {
            ArrayList arrayListC = e.c(context, 21);
            if (arrayListC != null && !arrayListC.isEmpty()) {
                return 1;
            }
            Log.d("permissions_handler", "Bluetooth permission missing in manifest");
            return 0;
        }
        if ((i10 == 30 || i10 == 28 || i10 == 29) && Build.VERSION.SDK_INT < 31) {
            ArrayList arrayListC2 = e.c(context, 21);
            if (arrayListC2 != null && !arrayListC2.isEmpty()) {
                return 1;
            }
            Log.d("permissions_handler", "Bluetooth permission missing in manifest");
            return 0;
        }
        if ((i10 == 37 || i10 == 0) && !b()) {
            return 0;
        }
        ArrayList<String> arrayListC3 = e.c(context, i10);
        if (arrayListC3 == null) {
            Log.d("permissions_handler", "No android specific permissions needed for: " + i10);
            return 1;
        }
        if (arrayListC3.size() == 0) {
            Log.d("permissions_handler", "No permissions found in manifest for: " + arrayListC3 + i10);
            return (i10 != 22 || Build.VERSION.SDK_INT >= 30) ? 0 : 2;
        }
        if (context.getApplicationInfo().targetSdkVersion >= 23) {
            HashSet hashSet = new HashSet();
            for (String str : arrayListC3) {
                if (i10 == 16) {
                    String packageName = context.getPackageName();
                    PowerManager powerManager = (PowerManager) context.getSystemService("power");
                    if (powerManager == null || !powerManager.isIgnoringBatteryOptimizations(packageName)) {
                        hashSet.add(Integer.valueOf(i11));
                    } else {
                        hashSet.add(1);
                    }
                } else if (i10 == 22) {
                    if (Build.VERSION.SDK_INT < 30) {
                        hashSet.add(2);
                    }
                    hashSet.add(Integer.valueOf(Environment.isExternalStorageManager() ? 1 : 0));
                } else if (i10 == 23) {
                    hashSet.add(Integer.valueOf(Settings.canDrawOverlays(context) ? 1 : 0));
                } else if (i10 == 24) {
                    hashSet.add(Integer.valueOf(context.getPackageManager().canRequestPackageInstalls() ? 1 : 0));
                } else if (i10 == 27) {
                    hashSet.add(Integer.valueOf(((NotificationManager) context.getSystemService("notification")).isNotificationPolicyAccessGranted() ? 1 : 0));
                } else if (i10 == 34) {
                    if (Build.VERSION.SDK_INT >= 31) {
                        hashSet.add(Integer.valueOf(((AlarmManager) context.getSystemService("alarm")).canScheduleExactAlarms() ? 1 : 0));
                    } else {
                        hashSet.add(1);
                    }
                } else if (i10 == 9 || i10 == 32) {
                    int iA = a.a(context, str);
                    if ((Build.VERSION.SDK_INT >= 34 ? a.a(context, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") : iA) == 0 && iA == -1) {
                        hashSet.add(3);
                    } else if (iA == 0) {
                        hashSet.add(1);
                    } else {
                        hashSet.add(Integer.valueOf(e.b(this.f27236c, str)));
                    }
                } else if (a.a(context, str) != 0) {
                    hashSet.add(Integer.valueOf(e.b(this.f27236c, str)));
                }
                i11 = 0;
            }
            if (!hashSet.isEmpty()) {
                return e.e(hashSet).intValue();
            }
        }
        return 1;
    }

    public final boolean b() {
        ArrayList arrayListC = e.c(this.f27234a, 37);
        boolean z10 = arrayListC != null && arrayListC.contains("android.permission.WRITE_CALENDAR");
        boolean z11 = arrayListC != null && arrayListC.contains("android.permission.READ_CALENDAR");
        if (z10 && z11) {
            return true;
        }
        if (!z10) {
            Log.d("permissions_handler", "android.permission.WRITE_CALENDAR missing in manifest");
        }
        if (!z11) {
            Log.d("permissions_handler", "android.permission.READ_CALENDAR missing in manifest");
        }
        return false;
    }

    public final void c(int i10, String str) {
        if (this.f27236c == null) {
            return;
        }
        Intent intent = new Intent(str);
        if (!str.equals("android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS")) {
            intent.setData(Uri.parse("package:" + this.f27236c.getPackageName()));
        }
        this.f27236c.startActivityForResult(intent, i10);
        this.f27237d++;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.flutter.plugin.common.PluginRegistry.ActivityResultListener
    public final boolean onActivityResult(int i10, int i11, Intent intent) {
        int i12;
        int iCanScheduleExactAlarms;
        Activity activity = this.f27236c;
        boolean z10 = false;
        z10 = false;
        if (activity == null) {
            return false;
        }
        if (this.f27238e == null) {
            this.f27237d = 0;
            return false;
        }
        if (i10 == 209) {
            Context context = this.f27234a;
            String packageName = context.getPackageName();
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            if (powerManager != null && powerManager.isIgnoringBatteryOptimizations(packageName)) {
                z10 = true;
            }
            i12 = 16;
            iCanScheduleExactAlarms = z10;
        } else if (i10 == 210) {
            if (Build.VERSION.SDK_INT < 30) {
                return false;
            }
            i12 = 22;
            iCanScheduleExactAlarms = Environment.isExternalStorageManager();
        } else if (i10 == 211) {
            i12 = 23;
            iCanScheduleExactAlarms = Settings.canDrawOverlays(activity);
        } else if (i10 == 212) {
            i12 = 24;
            iCanScheduleExactAlarms = activity.getPackageManager().canRequestPackageInstalls();
        } else if (i10 == 213) {
            i12 = 27;
            iCanScheduleExactAlarms = ((NotificationManager) activity.getSystemService("notification")).isNotificationPolicyAccessGranted();
        } else {
            if (i10 != 214) {
                return false;
            }
            i12 = 34;
            iCanScheduleExactAlarms = Build.VERSION.SDK_INT >= 31 ? ((AlarmManager) activity.getSystemService("alarm")).canScheduleExactAlarms() : true;
        }
        this.f27238e.put(Integer.valueOf(i12), Integer.valueOf(iCanScheduleExactAlarms));
        int i13 = this.f27237d - 1;
        this.f27237d = i13;
        f fVar = this.f27235b;
        if (fVar != null && i13 == 0) {
            fVar.f16204a.success(this.f27238e);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x009f  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // io.flutter.plugin.common.PluginRegistry.RequestPermissionsResultListener
    public final boolean onRequestPermissionsResult(int i10, @NonNull String[] strArr, @NonNull int[] iArr) {
        int i11;
        int i12 = 14;
        int i13 = 0;
        if (i10 != 24) {
            this.f27237d = 0;
            return false;
        }
        if (this.f27238e == null) {
            return false;
        }
        if (strArr.length == 0 && iArr.length == 0) {
            this.f27237d = 0;
            Log.w("permissions_handler", "onRequestPermissionsResult is called without results. This is probably caused by interfering request codes. If you see this error, please file an issue in flutter-permission-handler, including a list of plugins used by this application: https://github.com/Baseflow/flutter-permission-handler/issues");
            return false;
        }
        List listAsList = Arrays.asList(strArr);
        int iIndexOf = listAsList.indexOf("android.permission.WRITE_CALENDAR");
        if (iIndexOf >= 0) {
            int iF = e.f(this.f27236c, iArr[iIndexOf], "android.permission.WRITE_CALENDAR");
            this.f27238e.put(36, Integer.valueOf(iF));
            int iIndexOf2 = listAsList.indexOf("android.permission.READ_CALENDAR");
            if (iIndexOf2 >= 0) {
                int iF2 = e.f(this.f27236c, iArr[iIndexOf2], "android.permission.READ_CALENDAR");
                Integer numValueOf = Integer.valueOf(iF);
                Integer numValueOf2 = Integer.valueOf(iF2);
                HashSet hashSet = new HashSet();
                hashSet.add(numValueOf);
                hashSet.add(numValueOf2);
                Integer numE = e.e(hashSet);
                this.f27238e.put(37, numE);
                this.f27238e.put(0, numE);
            }
        }
        int i14 = 0;
        while (i14 < strArr.length) {
            String str = strArr[i14];
            if (!str.equals("android.permission.WRITE_CALENDAR") && !str.equals("android.permission.READ_CALENDAR")) {
                int i15 = -1;
                switch (str.hashCode()) {
                    case -2062386608:
                        if (str.equals("android.permission.READ_SMS")) {
                            i15 = i13;
                        }
                        break;
                    case -1928411001:
                        if (str.equals("android.permission.READ_CALENDAR")) {
                            i15 = 1;
                        }
                        break;
                    case -1925850455:
                        if (str.equals("android.permission.POST_NOTIFICATIONS")) {
                            i15 = 2;
                        }
                        break;
                    case -1921431796:
                        if (str.equals("android.permission.READ_CALL_LOG")) {
                            i15 = 3;
                        }
                        break;
                    case -1888586689:
                        if (str.equals("android.permission.ACCESS_FINE_LOCATION")) {
                            i15 = 4;
                        }
                        break;
                    case -1813079487:
                        if (str.equals("android.permission.MANAGE_EXTERNAL_STORAGE")) {
                            i15 = 5;
                        }
                        break;
                    case -1783097621:
                        if (str.equals("android.permission.ACCESS_NOTIFICATION_POLICY")) {
                            i15 = 6;
                        }
                        break;
                    case -1561629405:
                        if (str.equals("android.permission.SYSTEM_ALERT_WINDOW")) {
                            i15 = 7;
                        }
                        break;
                    case -1479758289:
                        if (str.equals("android.permission.RECEIVE_WAP_PUSH")) {
                            i15 = 8;
                        }
                        break;
                    case -1238066820:
                        if (str.equals("android.permission.BODY_SENSORS")) {
                            i15 = 9;
                        }
                        break;
                    case -1164582768:
                        if (str.equals("android.permission.READ_PHONE_NUMBERS")) {
                            i15 = 10;
                        }
                        break;
                    case -909527021:
                        if (str.equals("android.permission.NEARBY_WIFI_DEVICES")) {
                            i15 = 11;
                        }
                        break;
                    case -895679497:
                        if (str.equals("android.permission.RECEIVE_MMS")) {
                            i15 = 12;
                        }
                        break;
                    case -895673731:
                        if (str.equals("android.permission.RECEIVE_SMS")) {
                            i15 = 13;
                        }
                        break;
                    case -798669607:
                        if (str.equals("android.permission.BLUETOOTH_CONNECT")) {
                            i15 = i12;
                        }
                        break;
                    case -406040016:
                        if (str.equals("android.permission.READ_EXTERNAL_STORAGE")) {
                            i15 = 15;
                        }
                        break;
                    case -63024214:
                        if (str.equals("android.permission.ACCESS_COARSE_LOCATION")) {
                            i15 = 16;
                        }
                        break;
                    case -5573545:
                        if (str.equals("android.permission.READ_PHONE_STATE")) {
                            i15 = 17;
                        }
                        break;
                    case 52602690:
                        if (str.equals("android.permission.SEND_SMS")) {
                            i15 = 18;
                        }
                        break;
                    case 112197485:
                        if (str.equals("android.permission.CALL_PHONE")) {
                            i15 = 19;
                        }
                        break;
                    case 175802396:
                        if (str.equals("android.permission.READ_MEDIA_IMAGES")) {
                            i15 = 20;
                        }
                        break;
                    case 214526995:
                        if (str.equals("android.permission.WRITE_CONTACTS")) {
                            i15 = 21;
                        }
                        break;
                    case 361658321:
                        if (str.equals("android.permission.BODY_SENSORS_BACKGROUND")) {
                            i15 = 22;
                        }
                        break;
                    case 463403621:
                        if (str.equals("android.permission.CAMERA")) {
                            i15 = 23;
                        }
                        break;
                    case 603653886:
                        if (str.equals("android.permission.WRITE_CALENDAR")) {
                            i15 = 24;
                        }
                        break;
                    case 610633091:
                        if (str.equals("android.permission.WRITE_CALL_LOG")) {
                            i15 = 25;
                        }
                        break;
                    case 691260818:
                        if (str.equals("android.permission.READ_MEDIA_AUDIO")) {
                            i15 = 26;
                        }
                        break;
                    case 710297143:
                        if (str.equals("android.permission.READ_MEDIA_VIDEO")) {
                            i15 = 27;
                        }
                        break;
                    case 784519842:
                        if (str.equals("android.permission.USE_SIP")) {
                            i15 = 28;
                        }
                        break;
                    case 970694249:
                        if (str.equals("android.permission.SCHEDULE_EXACT_ALARM")) {
                            i15 = 29;
                        }
                        break;
                    case 1166454870:
                        if (str.equals("android.permission.BLUETOOTH_ADVERTISE")) {
                            i15 = 30;
                        }
                        break;
                    case 1271781903:
                        if (str.equals("android.permission.GET_ACCOUNTS")) {
                            i15 = 31;
                        }
                        break;
                    case 1365911975:
                        if (str.equals("android.permission.WRITE_EXTERNAL_STORAGE")) {
                            i15 = 32;
                        }
                        break;
                    case 1777263169:
                        if (str.equals("android.permission.REQUEST_INSTALL_PACKAGES")) {
                            i15 = 33;
                        }
                        break;
                    case 1780337063:
                        if (str.equals("android.permission.ACTIVITY_RECOGNITION")) {
                            i15 = 34;
                        }
                        break;
                    case 1831139720:
                        if (str.equals("android.permission.RECORD_AUDIO")) {
                            i15 = 35;
                        }
                        break;
                    case 1977429404:
                        if (str.equals("android.permission.READ_CONTACTS")) {
                            i15 = 36;
                        }
                        break;
                    case 2024715147:
                        if (str.equals("android.permission.ACCESS_BACKGROUND_LOCATION")) {
                            i15 = 37;
                        }
                        break;
                    case 2062356686:
                        if (str.equals("android.permission.BLUETOOTH_SCAN")) {
                            i15 = 38;
                        }
                        break;
                    case 2114579147:
                        if (str.equals("android.permission.ACCESS_MEDIA_LOCATION")) {
                            i15 = 39;
                        }
                        break;
                    case 2133799037:
                        if (str.equals("com.android.voicemail.permission.ADD_VOICEMAIL")) {
                            i15 = 40;
                        }
                        break;
                }
                switch (i15) {
                    case 0:
                    case 8:
                    case 12:
                    case 13:
                    case 18:
                        i11 = 13;
                        break;
                    case 1:
                    case 24:
                        i11 = i13;
                        break;
                    case 2:
                        i11 = 17;
                        break;
                    case 3:
                    case 10:
                    case 17:
                    case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                    case 25:
                    case 28:
                    case RequestError.NETWORK_FAILURE /* 40 */:
                        i11 = 8;
                        break;
                    case 4:
                    case 16:
                        i11 = 3;
                        break;
                    case 5:
                        i11 = 22;
                        break;
                    case 6:
                        i11 = 27;
                        break;
                    case 7:
                        i11 = 23;
                        break;
                    case 9:
                        i11 = 12;
                        break;
                    case 11:
                        i11 = 31;
                        break;
                    case 14:
                        i11 = 30;
                        break;
                    case 15:
                    case 32:
                        i11 = 15;
                        break;
                    case 20:
                        i11 = 9;
                        break;
                    case 21:
                    case 31:
                    case io.flutter.Build.API_LEVELS.API_36 /* 36 */:
                        i11 = 2;
                        break;
                    case io.flutter.Build.API_LEVELS.API_22 /* 22 */:
                        i11 = 35;
                        break;
                    case io.flutter.Build.API_LEVELS.API_23 /* 23 */:
                        i11 = 1;
                        break;
                    case 26:
                        i11 = 33;
                        break;
                    case 27:
                        i11 = 32;
                        break;
                    case 29:
                        i11 = 34;
                        break;
                    case 30:
                        i11 = 29;
                        break;
                    case io.flutter.Build.API_LEVELS.API_33 /* 33 */:
                        i11 = 24;
                        break;
                    case io.flutter.Build.API_LEVELS.API_34 /* 34 */:
                        i11 = 19;
                        break;
                    case 35:
                        i11 = 7;
                        break;
                    case 37:
                        i11 = 4;
                        break;
                    case 38:
                        i11 = 28;
                        break;
                    case 39:
                        i11 = 18;
                        break;
                    default:
                        i11 = 20;
                        break;
                }
                if (i11 != 20) {
                    int i16 = iArr[i14];
                    if (i11 == 8) {
                        Integer num = (Integer) this.f27238e.get(8);
                        Integer numValueOf3 = Integer.valueOf(e.f(this.f27236c, i16, str));
                        HashSet hashSet2 = new HashSet();
                        hashSet2.add(num);
                        hashSet2.add(numValueOf3);
                        this.f27238e.put(8, e.e(hashSet2));
                    } else if (i11 == 7) {
                        if (!this.f27238e.containsKey(7)) {
                            this.f27238e.put(7, Integer.valueOf(e.f(this.f27236c, i16, str)));
                        }
                        if (!this.f27238e.containsKey(Integer.valueOf(i12))) {
                            this.f27238e.put(Integer.valueOf(i12), Integer.valueOf(e.f(this.f27236c, i16, str)));
                        }
                    } else if (i11 == 4) {
                        int iF3 = e.f(this.f27236c, i16, str);
                        if (!this.f27238e.containsKey(4)) {
                            this.f27238e.put(4, Integer.valueOf(iF3));
                        }
                    } else if (i11 == 3) {
                        int iF4 = e.f(this.f27236c, i16, str);
                        if (Build.VERSION.SDK_INT < 29 && !this.f27238e.containsKey(4)) {
                            this.f27238e.put(4, Integer.valueOf(iF4));
                        }
                        if (!this.f27238e.containsKey(5)) {
                            this.f27238e.put(5, Integer.valueOf(iF4));
                        }
                        this.f27238e.put(Integer.valueOf(i11), Integer.valueOf(iF4));
                    } else if (i11 == 9 || i11 == 32) {
                        this.f27238e.put(Integer.valueOf(i11), Integer.valueOf(a(i11)));
                    } else if (!this.f27238e.containsKey(Integer.valueOf(i11))) {
                        this.f27238e.put(Integer.valueOf(i11), Integer.valueOf(e.f(this.f27236c, i16, str)));
                    }
                }
            }
            i14++;
            i12 = 14;
            i13 = 0;
        }
        int length = this.f27237d - iArr.length;
        this.f27237d = length;
        f fVar = this.f27235b;
        if (fVar != null && length == 0) {
            fVar.f16204a.success(this.f27238e);
        }
        return true;
    }
}
