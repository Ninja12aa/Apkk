package G1;

import C1.g;
import X2.AbstractC0347x;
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
import io.flutter.Build;
import io.flutter.plugin.common.PluginRegistry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes.dex */
public final class d implements PluginRegistry.ActivityResultListener, PluginRegistry.RequestPermissionsResultListener {

    /* renamed from: S, reason: collision with root package name */
    public final Context f1707S;

    /* renamed from: T, reason: collision with root package name */
    public g f1708T;

    /* renamed from: U, reason: collision with root package name */
    public Activity f1709U;

    /* renamed from: V, reason: collision with root package name */
    public int f1710V;

    /* renamed from: W, reason: collision with root package name */
    public HashMap f1711W;

    public d(Context context) {
        this.f1707S = context;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0021, code lost:
    
        if (new k0.r(r6).f10454a.areNotificationsEnabled() != false) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int a(int r18) {
        /*
            Method dump skipped, instructions count: 485
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: G1.d.a(int):int");
    }

    public final boolean b() {
        ArrayList c6 = AbstractC0347x.c(this.f1707S, 37);
        boolean z2 = c6 != null && c6.contains("android.permission.WRITE_CALENDAR");
        boolean z6 = c6 != null && c6.contains("android.permission.READ_CALENDAR");
        if (z2 && z6) {
            return true;
        }
        if (!z2) {
            Log.d("permissions_handler", "android.permission.WRITE_CALENDAR missing in manifest");
        }
        if (!z6) {
            Log.d("permissions_handler", "android.permission.READ_CALENDAR missing in manifest");
        }
        return false;
    }

    public final void c(int i5, String str) {
        if (this.f1709U == null) {
            return;
        }
        Intent intent = new Intent(str);
        if (!str.equals("android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS")) {
            intent.setData(Uri.parse("package:" + this.f1709U.getPackageName()));
        }
        this.f1709U.startActivityForResult(intent, i5);
        this.f1710V++;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.flutter.plugin.common.PluginRegistry.ActivityResultListener
    public final boolean onActivityResult(int i5, int i6, Intent intent) {
        boolean z2;
        int i7;
        boolean canScheduleExactAlarms;
        boolean canRequestPackageInstalls;
        boolean isExternalStorageManager;
        int i8;
        Activity activity = this.f1709U;
        boolean z6 = false;
        z6 = false;
        if (activity != null) {
            if (this.f1711W == null) {
                this.f1710V = 0;
                return false;
            }
            if (i5 == 209) {
                Context context = this.f1707S;
                String packageName = context.getPackageName();
                PowerManager powerManager = (PowerManager) context.getSystemService("power");
                if (powerManager != null && powerManager.isIgnoringBatteryOptimizations(packageName)) {
                    z6 = true;
                }
                i7 = 16;
                i8 = z6;
            } else if (i5 == 210) {
                if (Build.VERSION.SDK_INT >= 30) {
                    isExternalStorageManager = Environment.isExternalStorageManager();
                    i7 = 22;
                    i8 = isExternalStorageManager;
                }
            } else if (i5 == 211) {
                i7 = 23;
                i8 = Settings.canDrawOverlays(activity);
            } else if (i5 == 212) {
                if (Build.VERSION.SDK_INT >= 26) {
                    canRequestPackageInstalls = activity.getPackageManager().canRequestPackageInstalls();
                    i7 = 24;
                    i8 = canRequestPackageInstalls;
                }
            } else if (i5 == 213) {
                i7 = 27;
                i8 = ((NotificationManager) activity.getSystemService("notification")).isNotificationPolicyAccessGranted();
            } else if (i5 == 214) {
                AlarmManager alarmManager = (AlarmManager) activity.getSystemService("alarm");
                if (Build.VERSION.SDK_INT >= 31) {
                    canScheduleExactAlarms = alarmManager.canScheduleExactAlarms();
                    z2 = canScheduleExactAlarms;
                } else {
                    z2 = true;
                }
                i7 = 34;
                i8 = z2;
            }
            this.f1711W.put(Integer.valueOf(i7), Integer.valueOf(i8));
            int i9 = this.f1710V - 1;
            this.f1710V = i9;
            g gVar = this.f1708T;
            if (gVar != null && i9 == 0) {
                gVar.f788T.success(this.f1711W);
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // io.flutter.plugin.common.PluginRegistry.RequestPermissionsResultListener
    public final boolean onRequestPermissionsResult(int i5, String[] strArr, int[] iArr) {
        int i6;
        int i7 = 4;
        int i8 = 7;
        int i9 = 3;
        if (i5 != 24) {
            this.f1710V = 0;
            return false;
        }
        if (this.f1711W == null) {
            return false;
        }
        if (strArr.length == 0 && iArr.length == 0) {
            Log.w("permissions_handler", "onRequestPermissionsResult is called without results. This is probably caused by interfering request codes. If you see this error, please file an issue in flutter-permission-handler, including a list of plugins used by this application: https://github.com/Baseflow/flutter-permission-handler/issues");
            return false;
        }
        List asList = Arrays.asList(strArr);
        int indexOf = asList.indexOf("android.permission.WRITE_CALENDAR");
        if (indexOf >= 0) {
            int f6 = AbstractC0347x.f(this.f1709U, "android.permission.WRITE_CALENDAR", iArr[indexOf]);
            this.f1711W.put(36, Integer.valueOf(f6));
            int indexOf2 = asList.indexOf("android.permission.READ_CALENDAR");
            if (indexOf2 >= 0) {
                int f7 = AbstractC0347x.f(this.f1709U, "android.permission.READ_CALENDAR", iArr[indexOf2]);
                Integer valueOf = Integer.valueOf(f6);
                Integer valueOf2 = Integer.valueOf(f7);
                HashSet hashSet = new HashSet();
                hashSet.add(valueOf);
                hashSet.add(valueOf2);
                Integer e6 = AbstractC0347x.e(hashSet);
                this.f1711W.put(37, e6);
                this.f1711W.put(0, e6);
            }
        }
        int i10 = 0;
        while (i10 < strArr.length) {
            String str = strArr[i10];
            if (!str.equals("android.permission.WRITE_CALENDAR") && !str.equals("android.permission.READ_CALENDAR")) {
                int i11 = -1;
                switch (str.hashCode()) {
                    case -2062386608:
                        if (str.equals("android.permission.READ_SMS")) {
                            i11 = 0;
                            break;
                        }
                        break;
                    case -1928411001:
                        if (str.equals("android.permission.READ_CALENDAR")) {
                            i11 = 1;
                            break;
                        }
                        break;
                    case -1925850455:
                        if (str.equals("android.permission.POST_NOTIFICATIONS")) {
                            i11 = 2;
                            break;
                        }
                        break;
                    case -1921431796:
                        if (str.equals("android.permission.READ_CALL_LOG")) {
                            i11 = i9;
                            break;
                        }
                        break;
                    case -1888586689:
                        if (str.equals("android.permission.ACCESS_FINE_LOCATION")) {
                            i11 = i7;
                            break;
                        }
                        break;
                    case -1813079487:
                        if (str.equals("android.permission.MANAGE_EXTERNAL_STORAGE")) {
                            i11 = 5;
                            break;
                        }
                        break;
                    case -1783097621:
                        if (str.equals("android.permission.ACCESS_NOTIFICATION_POLICY")) {
                            i11 = 6;
                            break;
                        }
                        break;
                    case -1561629405:
                        if (str.equals("android.permission.SYSTEM_ALERT_WINDOW")) {
                            i11 = i8;
                            break;
                        }
                        break;
                    case -1479758289:
                        if (str.equals("android.permission.RECEIVE_WAP_PUSH")) {
                            i11 = 8;
                            break;
                        }
                        break;
                    case -1238066820:
                        if (str.equals("android.permission.BODY_SENSORS")) {
                            i11 = 9;
                            break;
                        }
                        break;
                    case -1164582768:
                        if (str.equals("android.permission.READ_PHONE_NUMBERS")) {
                            i11 = 10;
                            break;
                        }
                        break;
                    case -909527021:
                        if (str.equals("android.permission.NEARBY_WIFI_DEVICES")) {
                            i11 = 11;
                            break;
                        }
                        break;
                    case -895679497:
                        if (str.equals("android.permission.RECEIVE_MMS")) {
                            i11 = 12;
                            break;
                        }
                        break;
                    case -895673731:
                        if (str.equals("android.permission.RECEIVE_SMS")) {
                            i11 = 13;
                            break;
                        }
                        break;
                    case -798669607:
                        if (str.equals("android.permission.BLUETOOTH_CONNECT")) {
                            i11 = 14;
                            break;
                        }
                        break;
                    case -406040016:
                        if (str.equals("android.permission.READ_EXTERNAL_STORAGE")) {
                            i11 = 15;
                            break;
                        }
                        break;
                    case -63024214:
                        if (str.equals("android.permission.ACCESS_COARSE_LOCATION")) {
                            i11 = 16;
                            break;
                        }
                        break;
                    case -5573545:
                        if (str.equals("android.permission.READ_PHONE_STATE")) {
                            i11 = 17;
                            break;
                        }
                        break;
                    case 52602690:
                        if (str.equals("android.permission.SEND_SMS")) {
                            i11 = 18;
                            break;
                        }
                        break;
                    case 112197485:
                        if (str.equals("android.permission.CALL_PHONE")) {
                            i11 = 19;
                            break;
                        }
                        break;
                    case 175802396:
                        if (str.equals("android.permission.READ_MEDIA_IMAGES")) {
                            i11 = 20;
                            break;
                        }
                        break;
                    case 214526995:
                        if (str.equals("android.permission.WRITE_CONTACTS")) {
                            i11 = 21;
                            break;
                        }
                        break;
                    case 361658321:
                        if (str.equals("android.permission.BODY_SENSORS_BACKGROUND")) {
                            i11 = 22;
                            break;
                        }
                        break;
                    case 463403621:
                        if (str.equals("android.permission.CAMERA")) {
                            i11 = 23;
                            break;
                        }
                        break;
                    case 603653886:
                        if (str.equals("android.permission.WRITE_CALENDAR")) {
                            i11 = 24;
                            break;
                        }
                        break;
                    case 610633091:
                        if (str.equals("android.permission.WRITE_CALL_LOG")) {
                            i11 = 25;
                            break;
                        }
                        break;
                    case 691260818:
                        if (str.equals("android.permission.READ_MEDIA_AUDIO")) {
                            i11 = 26;
                            break;
                        }
                        break;
                    case 710297143:
                        if (str.equals("android.permission.READ_MEDIA_VIDEO")) {
                            i11 = 27;
                            break;
                        }
                        break;
                    case 784519842:
                        if (str.equals("android.permission.USE_SIP")) {
                            i11 = 28;
                            break;
                        }
                        break;
                    case 970694249:
                        if (str.equals("android.permission.SCHEDULE_EXACT_ALARM")) {
                            i11 = 29;
                            break;
                        }
                        break;
                    case 1166454870:
                        if (str.equals("android.permission.BLUETOOTH_ADVERTISE")) {
                            i11 = 30;
                            break;
                        }
                        break;
                    case 1271781903:
                        if (str.equals("android.permission.GET_ACCOUNTS")) {
                            i11 = 31;
                            break;
                        }
                        break;
                    case 1365911975:
                        if (str.equals("android.permission.WRITE_EXTERNAL_STORAGE")) {
                            i11 = 32;
                            break;
                        }
                        break;
                    case 1777263169:
                        if (str.equals("android.permission.REQUEST_INSTALL_PACKAGES")) {
                            i11 = 33;
                            break;
                        }
                        break;
                    case 1780337063:
                        if (str.equals("android.permission.ACTIVITY_RECOGNITION")) {
                            i11 = 34;
                            break;
                        }
                        break;
                    case 1831139720:
                        if (str.equals("android.permission.RECORD_AUDIO")) {
                            i11 = 35;
                            break;
                        }
                        break;
                    case 1977429404:
                        if (str.equals("android.permission.READ_CONTACTS")) {
                            i11 = 36;
                            break;
                        }
                        break;
                    case 2024715147:
                        if (str.equals("android.permission.ACCESS_BACKGROUND_LOCATION")) {
                            i11 = 37;
                            break;
                        }
                        break;
                    case 2062356686:
                        if (str.equals("android.permission.BLUETOOTH_SCAN")) {
                            i11 = 38;
                            break;
                        }
                        break;
                    case 2114579147:
                        if (str.equals("android.permission.ACCESS_MEDIA_LOCATION")) {
                            i11 = 39;
                            break;
                        }
                        break;
                    case 2133799037:
                        if (str.equals("com.android.voicemail.permission.ADD_VOICEMAIL")) {
                            i11 = 40;
                            break;
                        }
                        break;
                }
                switch (i11) {
                    case 0:
                    case 8:
                    case 12:
                    case 13:
                    case IWLAN_VALUE:
                        i6 = 13;
                        break;
                    case 1:
                    case 24:
                        i6 = 0;
                        break;
                    case 2:
                        i6 = 17;
                        break;
                    case 3:
                    case 10:
                    case 17:
                    case LTE_CA_VALUE:
                    case 25:
                    case Build.API_LEVELS.API_28 /* 28 */:
                    case 40:
                        i6 = 8;
                        break;
                    case 4:
                    case 16:
                        i6 = i9;
                        break;
                    case 5:
                        i6 = 22;
                        break;
                    case 6:
                        i6 = 27;
                        break;
                    case 7:
                        i6 = 23;
                        break;
                    case 9:
                        i6 = 12;
                        break;
                    case 11:
                        i6 = 31;
                        break;
                    case 14:
                        i6 = 30;
                        break;
                    case 15:
                    case 32:
                        i6 = 15;
                        break;
                    case 20:
                        i6 = 9;
                        break;
                    case Build.API_LEVELS.API_21 /* 21 */:
                    case Build.API_LEVELS.API_31 /* 31 */:
                    case Build.API_LEVELS.API_36 /* 36 */:
                        i6 = 2;
                        break;
                    case Build.API_LEVELS.API_22 /* 22 */:
                        i6 = 35;
                        break;
                    case Build.API_LEVELS.API_23 /* 23 */:
                        i6 = 1;
                        break;
                    case Build.API_LEVELS.API_26 /* 26 */:
                        i6 = 33;
                        break;
                    case Build.API_LEVELS.API_27 /* 27 */:
                        i6 = 32;
                        break;
                    case Build.API_LEVELS.API_29 /* 29 */:
                        i6 = 34;
                        break;
                    case Build.API_LEVELS.API_30 /* 30 */:
                        i6 = 29;
                        break;
                    case Build.API_LEVELS.API_33 /* 33 */:
                        i6 = 24;
                        break;
                    case Build.API_LEVELS.API_34 /* 34 */:
                        i6 = 19;
                        break;
                    case Build.API_LEVELS.API_35 /* 35 */:
                        i6 = i8;
                        break;
                    case 37:
                        i6 = i7;
                        break;
                    case 38:
                        i6 = 28;
                        break;
                    case 39:
                        i6 = 18;
                        break;
                    default:
                        i6 = 20;
                        break;
                }
                if (i6 != 20) {
                    int i12 = iArr[i10];
                    if (i6 == 8) {
                        Integer num = (Integer) this.f1711W.get(8);
                        Integer valueOf3 = Integer.valueOf(AbstractC0347x.f(this.f1709U, str, i12));
                        HashSet hashSet2 = new HashSet();
                        hashSet2.add(num);
                        hashSet2.add(valueOf3);
                        this.f1711W.put(8, AbstractC0347x.e(hashSet2));
                    } else if (i6 == i8) {
                        if (!this.f1711W.containsKey(Integer.valueOf(i8))) {
                            this.f1711W.put(Integer.valueOf(i8), Integer.valueOf(AbstractC0347x.f(this.f1709U, str, i12)));
                        }
                        if (!this.f1711W.containsKey(14)) {
                            this.f1711W.put(14, Integer.valueOf(AbstractC0347x.f(this.f1709U, str, i12)));
                        }
                    } else if (i6 == i7) {
                        int f8 = AbstractC0347x.f(this.f1709U, str, i12);
                        if (!this.f1711W.containsKey(Integer.valueOf(i7))) {
                            this.f1711W.put(Integer.valueOf(i7), Integer.valueOf(f8));
                        }
                    } else if (i6 == i9) {
                        int f9 = AbstractC0347x.f(this.f1709U, str, i12);
                        if (Build.VERSION.SDK_INT < 29 && !this.f1711W.containsKey(Integer.valueOf(i7))) {
                            this.f1711W.put(Integer.valueOf(i7), Integer.valueOf(f9));
                        }
                        if (!this.f1711W.containsKey(5)) {
                            this.f1711W.put(5, Integer.valueOf(f9));
                        }
                        this.f1711W.put(Integer.valueOf(i6), Integer.valueOf(f9));
                    } else {
                        if (i6 == 9 || i6 == 32) {
                            this.f1711W.put(Integer.valueOf(i6), Integer.valueOf(a(i6)));
                        } else if (!this.f1711W.containsKey(Integer.valueOf(i6))) {
                            this.f1711W.put(Integer.valueOf(i6), Integer.valueOf(AbstractC0347x.f(this.f1709U, str, i12)));
                        }
                        i10++;
                        i9 = 3;
                        i7 = 4;
                        i8 = 7;
                    }
                }
            }
            i10++;
            i9 = 3;
            i7 = 4;
            i8 = 7;
        }
        int length = this.f1710V - iArr.length;
        this.f1710V = length;
        g gVar = this.f1708T;
        if (gVar != null && length == 0) {
            gVar.f788T.success(this.f1711W);
        }
        return true;
    }
}
