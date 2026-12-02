package p1;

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
import com.google.android.libraries.barhopper.RecognitionOptions;
import f5.w;
import g5.InterfaceC1020n;
import g5.InterfaceC1022p;
import j0.AbstractC1353a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import u0.j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: p1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1538c implements InterfaceC1020n, InterfaceC1022p {

    /* renamed from: H, reason: collision with root package name */
    public final Context f12343H;

    /* renamed from: L, reason: collision with root package name */
    public w f12344L;

    /* renamed from: M, reason: collision with root package name */
    public Activity f12345M;

    /* renamed from: Q, reason: collision with root package name */
    public int f12346Q;

    /* renamed from: X, reason: collision with root package name */
    public HashMap f12347X;

    public C1538c(Context context) {
        this.f12343H = context;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0021, code lost:
    
        if (new c0.N(r6).f6318b.areNotificationsEnabled() != false) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(int i6) {
        int i7;
        int i8;
        int i9 = 1;
        Context context = this.f12343H;
        if (i6 == 17) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (context.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
                    return AbstractC1353a.b(this.f12345M, "android.permission.POST_NOTIFICATIONS");
                }
            }
            return 1;
        }
        if (i6 == 21) {
            ArrayList c6 = AbstractC1353a.c(context, 21);
            if (c6 != null && !c6.isEmpty()) {
                return 1;
            }
            Log.d("permissions_handler", "Bluetooth permission missing in manifest");
            return 0;
        }
        if ((i6 == 30 || i6 == 28 || i6 == 29) && Build.VERSION.SDK_INT < 31) {
            ArrayList c7 = AbstractC1353a.c(context, 21);
            if (c7 != null && !c7.isEmpty()) {
                return 1;
            }
            Log.d("permissions_handler", "Bluetooth permission missing in manifest");
            return 0;
        }
        if ((i6 != 37 && i6 != 0) || b()) {
            ArrayList c8 = AbstractC1353a.c(context, i6);
            if (c8 == null) {
                Log.d("permissions_handler", "No android specific permissions needed for: " + i6);
                return 1;
            }
            if (c8.size() == 0) {
                Log.d("permissions_handler", "No permissions found in manifest for: " + c8 + i6);
                if (i6 == 22 && Build.VERSION.SDK_INT < 30) {
                    return 2;
                }
            } else {
                if (context.getApplicationInfo().targetSdkVersion >= 23) {
                    HashSet hashSet = new HashSet();
                    Iterator it = c8.iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        if (i6 == 16) {
                            String packageName = context.getPackageName();
                            PowerManager powerManager = (PowerManager) context.getSystemService("power");
                            if (powerManager != null && powerManager.isIgnoringBatteryOptimizations(packageName)) {
                                hashSet.add(1);
                            } else {
                                hashSet.add(0);
                            }
                        } else if (i6 == 22) {
                            if (Build.VERSION.SDK_INT < 30) {
                                hashSet.add(2);
                            }
                            hashSet.add(Integer.valueOf(Environment.isExternalStorageManager() ? 1 : 0));
                        } else if (i6 == 23) {
                            hashSet.add(Integer.valueOf(Settings.canDrawOverlays(context) ? 1 : 0));
                        } else if (i6 == 24) {
                            if (Build.VERSION.SDK_INT >= 26) {
                                hashSet.add(Integer.valueOf(context.getPackageManager().canRequestPackageInstalls() ? 1 : 0));
                            }
                        } else if (i6 == 27) {
                            hashSet.add(Integer.valueOf(((NotificationManager) context.getSystemService("notification")).isNotificationPolicyAccessGranted() ? 1 : 0));
                        } else if (i6 == 34) {
                            if (Build.VERSION.SDK_INT >= 31) {
                                hashSet.add(Integer.valueOf(((AlarmManager) context.getSystemService("alarm")).canScheduleExactAlarms() ? 1 : 0));
                            } else {
                                hashSet.add(1);
                            }
                        } else if (i6 != 9 && i6 != 32) {
                            if (d0.c.a(context, str) != 0) {
                                hashSet.add(Integer.valueOf(AbstractC1353a.b(this.f12345M, str)));
                            }
                        } else {
                            int a6 = d0.c.a(context, str);
                            i7 = i9;
                            if (Build.VERSION.SDK_INT >= 34) {
                                i8 = d0.c.a(context, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
                            } else {
                                i8 = a6;
                            }
                            if (i8 == 0 && a6 == -1) {
                                hashSet.add(3);
                            } else if (a6 == 0) {
                                hashSet.add(1);
                            } else {
                                hashSet.add(Integer.valueOf(AbstractC1353a.b(this.f12345M, str)));
                            }
                            i9 = i7;
                        }
                        i7 = i9;
                        i9 = i7;
                    }
                    int i10 = i9;
                    if (!hashSet.isEmpty()) {
                        return AbstractC1353a.k(hashSet).intValue();
                    }
                    return i10;
                }
                return 1;
            }
        }
        return 0;
    }

    public final boolean b() {
        boolean z3;
        boolean z4;
        ArrayList c6 = AbstractC1353a.c(this.f12343H, 37);
        if (c6 != null && c6.contains("android.permission.WRITE_CALENDAR")) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (c6 != null && c6.contains("android.permission.READ_CALENDAR")) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z3 && z4) {
            return true;
        }
        if (!z3) {
            Log.d("permissions_handler", "android.permission.WRITE_CALENDAR missing in manifest");
        }
        if (!z4) {
            Log.d("permissions_handler", "android.permission.READ_CALENDAR missing in manifest");
        }
        return false;
    }

    public final void c(int i6, String str) {
        if (this.f12345M == null) {
            return;
        }
        Intent intent = new Intent(str);
        if (!str.equals("android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS")) {
            intent.setData(Uri.parse("package:" + this.f12345M.getPackageName()));
        }
        this.f12345M.startActivityForResult(intent, i6);
        this.f12346Q++;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // g5.InterfaceC1020n
    public final boolean onActivityResult(int i6, int i7, Intent intent) {
        boolean z3;
        int i8;
        int i9;
        Activity activity = this.f12345M;
        boolean z4 = false;
        z4 = false;
        if (activity != null) {
            if (this.f12347X == null) {
                this.f12346Q = 0;
                return false;
            }
            if (i6 == 209) {
                Context context = this.f12343H;
                String packageName = context.getPackageName();
                PowerManager powerManager = (PowerManager) context.getSystemService("power");
                if (powerManager != null && powerManager.isIgnoringBatteryOptimizations(packageName)) {
                    z4 = true;
                }
                i8 = 16;
                i9 = z4;
            } else if (i6 == 210) {
                if (Build.VERSION.SDK_INT >= 30) {
                    i8 = 22;
                    i9 = Environment.isExternalStorageManager();
                }
            } else if (i6 == 211) {
                i8 = 23;
                i9 = Settings.canDrawOverlays(activity);
            } else if (i6 == 212) {
                if (Build.VERSION.SDK_INT >= 26) {
                    i8 = 24;
                    i9 = activity.getPackageManager().canRequestPackageInstalls();
                }
            } else if (i6 == 213) {
                i8 = 27;
                i9 = ((NotificationManager) activity.getSystemService("notification")).isNotificationPolicyAccessGranted();
            } else if (i6 == 214) {
                AlarmManager alarmManager = (AlarmManager) activity.getSystemService("alarm");
                if (Build.VERSION.SDK_INT >= 31) {
                    z3 = alarmManager.canScheduleExactAlarms();
                } else {
                    z3 = true;
                }
                i8 = 34;
                i9 = z3;
            }
            this.f12347X.put(Integer.valueOf(i8), Integer.valueOf(i9));
            int i10 = this.f12346Q - 1;
            this.f12346Q = i10;
            w wVar = this.f12344L;
            if (wVar != null && i10 == 0) {
                wVar.f7574L.a(this.f12347X);
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:28:0x00c6. Please report as an issue. */
    @Override // g5.InterfaceC1022p
    public final boolean onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        int i7;
        int i8 = 8;
        if (i6 != 24) {
            this.f12346Q = 0;
            return false;
        }
        if (this.f12347X == null) {
            return false;
        }
        if (strArr.length == 0 && iArr.length == 0) {
            Log.w("permissions_handler", "onRequestPermissionsResult is called without results. This is probably caused by interfering request codes. If you see this error, please file an issue in flutter-permission-handler, including a list of plugins used by this application: https://github.com/Baseflow/flutter-permission-handler/issues");
            return false;
        }
        List asList = Arrays.asList(strArr);
        int indexOf = asList.indexOf("android.permission.WRITE_CALENDAR");
        if (indexOf >= 0) {
            int l4 = AbstractC1353a.l(this.f12345M, "android.permission.WRITE_CALENDAR", iArr[indexOf]);
            this.f12347X.put(36, Integer.valueOf(l4));
            int indexOf2 = asList.indexOf("android.permission.READ_CALENDAR");
            if (indexOf2 >= 0) {
                int l6 = AbstractC1353a.l(this.f12345M, "android.permission.READ_CALENDAR", iArr[indexOf2]);
                Integer valueOf = Integer.valueOf(l4);
                Integer valueOf2 = Integer.valueOf(l6);
                HashSet hashSet = new HashSet();
                hashSet.add(valueOf);
                hashSet.add(valueOf2);
                Integer k6 = AbstractC1353a.k(hashSet);
                this.f12347X.put(37, k6);
                this.f12347X.put(0, k6);
            }
        }
        int i9 = 0;
        while (i9 < strArr.length) {
            String str = strArr[i9];
            if (!str.equals("android.permission.WRITE_CALENDAR") && !str.equals("android.permission.READ_CALENDAR")) {
                int i10 = -1;
                switch (str.hashCode()) {
                    case -2062386608:
                        if (str.equals("android.permission.READ_SMS")) {
                            i10 = 0;
                            break;
                        }
                        break;
                    case -1928411001:
                        if (str.equals("android.permission.READ_CALENDAR")) {
                            i10 = 1;
                            break;
                        }
                        break;
                    case -1925850455:
                        if (str.equals("android.permission.POST_NOTIFICATIONS")) {
                            i10 = 2;
                            break;
                        }
                        break;
                    case -1921431796:
                        if (str.equals("android.permission.READ_CALL_LOG")) {
                            i10 = 3;
                            break;
                        }
                        break;
                    case -1888586689:
                        if (str.equals("android.permission.ACCESS_FINE_LOCATION")) {
                            i10 = 4;
                            break;
                        }
                        break;
                    case -1813079487:
                        if (str.equals("android.permission.MANAGE_EXTERNAL_STORAGE")) {
                            i10 = 5;
                            break;
                        }
                        break;
                    case -1783097621:
                        if (str.equals("android.permission.ACCESS_NOTIFICATION_POLICY")) {
                            i10 = 6;
                            break;
                        }
                        break;
                    case -1561629405:
                        if (str.equals("android.permission.SYSTEM_ALERT_WINDOW")) {
                            i10 = 7;
                            break;
                        }
                        break;
                    case -1479758289:
                        if (str.equals("android.permission.RECEIVE_WAP_PUSH")) {
                            i10 = i8;
                            break;
                        }
                        break;
                    case -1238066820:
                        if (str.equals("android.permission.BODY_SENSORS")) {
                            i10 = 9;
                            break;
                        }
                        break;
                    case -1164582768:
                        if (str.equals("android.permission.READ_PHONE_NUMBERS")) {
                            i10 = 10;
                            break;
                        }
                        break;
                    case -909527021:
                        if (str.equals("android.permission.NEARBY_WIFI_DEVICES")) {
                            i10 = 11;
                            break;
                        }
                        break;
                    case -895679497:
                        if (str.equals("android.permission.RECEIVE_MMS")) {
                            i10 = 12;
                            break;
                        }
                        break;
                    case -895673731:
                        if (str.equals("android.permission.RECEIVE_SMS")) {
                            i10 = 13;
                            break;
                        }
                        break;
                    case -798669607:
                        if (str.equals("android.permission.BLUETOOTH_CONNECT")) {
                            i10 = 14;
                            break;
                        }
                        break;
                    case -406040016:
                        if (str.equals("android.permission.READ_EXTERNAL_STORAGE")) {
                            i10 = 15;
                            break;
                        }
                        break;
                    case -63024214:
                        if (str.equals("android.permission.ACCESS_COARSE_LOCATION")) {
                            i10 = 16;
                            break;
                        }
                        break;
                    case -5573545:
                        if (str.equals("android.permission.READ_PHONE_STATE")) {
                            i10 = 17;
                            break;
                        }
                        break;
                    case 52602690:
                        if (str.equals("android.permission.SEND_SMS")) {
                            i10 = 18;
                            break;
                        }
                        break;
                    case 112197485:
                        if (str.equals("android.permission.CALL_PHONE")) {
                            i10 = 19;
                            break;
                        }
                        break;
                    case 175802396:
                        if (str.equals("android.permission.READ_MEDIA_IMAGES")) {
                            i10 = 20;
                            break;
                        }
                        break;
                    case 214526995:
                        if (str.equals("android.permission.WRITE_CONTACTS")) {
                            i10 = 21;
                            break;
                        }
                        break;
                    case 361658321:
                        if (str.equals("android.permission.BODY_SENSORS_BACKGROUND")) {
                            i10 = 22;
                            break;
                        }
                        break;
                    case 463403621:
                        if (str.equals("android.permission.CAMERA")) {
                            i10 = 23;
                            break;
                        }
                        break;
                    case 603653886:
                        if (str.equals("android.permission.WRITE_CALENDAR")) {
                            i10 = 24;
                            break;
                        }
                        break;
                    case 610633091:
                        if (str.equals("android.permission.WRITE_CALL_LOG")) {
                            i10 = 25;
                            break;
                        }
                        break;
                    case 691260818:
                        if (str.equals("android.permission.READ_MEDIA_AUDIO")) {
                            i10 = 26;
                            break;
                        }
                        break;
                    case 710297143:
                        if (str.equals("android.permission.READ_MEDIA_VIDEO")) {
                            i10 = 27;
                            break;
                        }
                        break;
                    case 784519842:
                        if (str.equals("android.permission.USE_SIP")) {
                            i10 = 28;
                            break;
                        }
                        break;
                    case 970694249:
                        if (str.equals("android.permission.SCHEDULE_EXACT_ALARM")) {
                            i10 = 29;
                            break;
                        }
                        break;
                    case 1166454870:
                        if (str.equals("android.permission.BLUETOOTH_ADVERTISE")) {
                            i10 = 30;
                            break;
                        }
                        break;
                    case 1271781903:
                        if (str.equals("android.permission.GET_ACCOUNTS")) {
                            i10 = 31;
                            break;
                        }
                        break;
                    case 1365911975:
                        if (str.equals("android.permission.WRITE_EXTERNAL_STORAGE")) {
                            i10 = 32;
                            break;
                        }
                        break;
                    case 1777263169:
                        if (str.equals("android.permission.REQUEST_INSTALL_PACKAGES")) {
                            i10 = 33;
                            break;
                        }
                        break;
                    case 1780337063:
                        if (str.equals("android.permission.ACTIVITY_RECOGNITION")) {
                            i10 = 34;
                            break;
                        }
                        break;
                    case 1831139720:
                        if (str.equals("android.permission.RECORD_AUDIO")) {
                            i10 = 35;
                            break;
                        }
                        break;
                    case 1977429404:
                        if (str.equals("android.permission.READ_CONTACTS")) {
                            i10 = 36;
                            break;
                        }
                        break;
                    case 2024715147:
                        if (str.equals("android.permission.ACCESS_BACKGROUND_LOCATION")) {
                            i10 = 37;
                            break;
                        }
                        break;
                    case 2062356686:
                        if (str.equals("android.permission.BLUETOOTH_SCAN")) {
                            i10 = 38;
                            break;
                        }
                        break;
                    case 2114579147:
                        if (str.equals("android.permission.ACCESS_MEDIA_LOCATION")) {
                            i10 = 39;
                            break;
                        }
                        break;
                    case 2133799037:
                        if (str.equals("com.android.voicemail.permission.ADD_VOICEMAIL")) {
                            i10 = 40;
                            break;
                        }
                        break;
                }
                switch (i10) {
                    case 0:
                    case 8:
                    case 12:
                    case 13:
                    case 18:
                        i7 = 13;
                        break;
                    case 1:
                    case 24:
                        i7 = 0;
                        break;
                    case 2:
                        i7 = 17;
                        break;
                    case 3:
                    case 10:
                    case 17:
                    case 19:
                    case 25:
                    case 28:
                    case 40:
                        i7 = i8;
                        break;
                    case 4:
                    case RecognitionOptions.DATA_MATRIX /* 16 */:
                        i7 = 3;
                        break;
                    case 5:
                        i7 = 22;
                        break;
                    case j.STRING_SET_FIELD_NUMBER /* 6 */:
                        i7 = 27;
                        break;
                    case j.DOUBLE_FIELD_NUMBER /* 7 */:
                        i7 = 23;
                        break;
                    case 9:
                        i7 = 12;
                        break;
                    case 11:
                        i7 = 31;
                        break;
                    case 14:
                        i7 = 30;
                        break;
                    case 15:
                    case RecognitionOptions.EAN_13 /* 32 */:
                        i7 = 15;
                        break;
                    case 20:
                        i7 = 9;
                        break;
                    case 21:
                    case 31:
                    case 36:
                        i7 = 2;
                        break;
                    case 22:
                        i7 = 35;
                        break;
                    case 23:
                        i7 = 1;
                        break;
                    case 26:
                        i7 = 33;
                        break;
                    case 27:
                        i7 = 32;
                        break;
                    case 29:
                        i7 = 34;
                        break;
                    case 30:
                        i7 = 29;
                        break;
                    case 33:
                        i7 = 24;
                        break;
                    case 34:
                        i7 = 19;
                        break;
                    case 35:
                        i7 = 7;
                        break;
                    case 37:
                        i7 = 4;
                        break;
                    case 38:
                        i7 = 28;
                        break;
                    case 39:
                        i7 = 18;
                        break;
                    default:
                        i7 = 20;
                        break;
                }
                if (i7 != 20) {
                    int i11 = iArr[i9];
                    if (i7 == i8) {
                        Integer num = (Integer) this.f12347X.get(8);
                        Integer valueOf3 = Integer.valueOf(AbstractC1353a.l(this.f12345M, str, i11));
                        HashSet hashSet2 = new HashSet();
                        hashSet2.add(num);
                        hashSet2.add(valueOf3);
                        this.f12347X.put(8, AbstractC1353a.k(hashSet2));
                    } else if (i7 == 7) {
                        if (!this.f12347X.containsKey(7)) {
                            this.f12347X.put(7, Integer.valueOf(AbstractC1353a.l(this.f12345M, str, i11)));
                        }
                        if (!this.f12347X.containsKey(14)) {
                            this.f12347X.put(14, Integer.valueOf(AbstractC1353a.l(this.f12345M, str, i11)));
                        }
                    } else if (i7 == 4) {
                        int l7 = AbstractC1353a.l(this.f12345M, str, i11);
                        if (!this.f12347X.containsKey(4)) {
                            this.f12347X.put(4, Integer.valueOf(l7));
                        }
                    } else if (i7 == 3) {
                        int l8 = AbstractC1353a.l(this.f12345M, str, i11);
                        if (Build.VERSION.SDK_INT < 29 && !this.f12347X.containsKey(4)) {
                            this.f12347X.put(4, Integer.valueOf(l8));
                        }
                        if (!this.f12347X.containsKey(5)) {
                            this.f12347X.put(5, Integer.valueOf(l8));
                        }
                        this.f12347X.put(Integer.valueOf(i7), Integer.valueOf(l8));
                    } else if (i7 != 9 && i7 != 32) {
                        if (!this.f12347X.containsKey(Integer.valueOf(i7))) {
                            this.f12347X.put(Integer.valueOf(i7), Integer.valueOf(AbstractC1353a.l(this.f12345M, str, i11)));
                        }
                    } else {
                        this.f12347X.put(Integer.valueOf(i7), Integer.valueOf(a(i7)));
                    }
                }
            }
            i9++;
            i8 = 8;
        }
        int length = this.f12346Q - iArr.length;
        this.f12346Q = length;
        w wVar = this.f12344L;
        if (wVar != null && length == 0) {
            wVar.f7574L.a(this.f12347X);
        }
        return true;
    }
}
