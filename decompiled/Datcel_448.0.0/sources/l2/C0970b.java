package l2;

import J.d;
import Y6.e;
import Z6.t;
import Z6.v;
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
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import l0.AbstractActivityC0918A;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.XMLReaderUtils;

/* renamed from: l2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0970b implements t, v {

    /* renamed from: a, reason: collision with root package name */
    public final Context f14029a;

    /* renamed from: b, reason: collision with root package name */
    public e f14030b;

    /* renamed from: c, reason: collision with root package name */
    public AbstractActivityC0918A f14031c;

    /* renamed from: d, reason: collision with root package name */
    public int f14032d;

    /* renamed from: e, reason: collision with root package name */
    public HashMap f14033e;

    public C0970b(Context context) {
        this.f14029a = context;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0021, code lost:
    
        if (new I.T(r6).f2916b.areNotificationsEnabled() != false) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(int i9) {
        int i10;
        boolean canScheduleExactAlarms;
        boolean canRequestPackageInstalls;
        boolean isExternalStorageManager;
        int i11 = 1;
        Context context = this.f14029a;
        if (i9 == 17) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (context.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
                    return D3.c.A(this.f14031c, "android.permission.POST_NOTIFICATIONS");
                }
            }
            return 1;
        }
        if (i9 == 21) {
            ArrayList K8 = D3.c.K(context, 21);
            if (K8 != null && !K8.isEmpty()) {
                return 1;
            }
            Log.d("permissions_handler", "Bluetooth permission missing in manifest");
            return 0;
        }
        if ((i9 == 30 || i9 == 28 || i9 == 29) && Build.VERSION.SDK_INT < 31) {
            ArrayList K9 = D3.c.K(context, 21);
            if (K9 != null && !K9.isEmpty()) {
                return 1;
            }
            Log.d("permissions_handler", "Bluetooth permission missing in manifest");
            return 0;
        }
        if ((i9 != 37 && i9 != 0) || b()) {
            ArrayList K10 = D3.c.K(context, i9);
            if (K10 == null) {
                Log.d("permissions_handler", "No android specific permissions needed for: " + i9);
                return 1;
            }
            if (K10.size() != 0) {
                if (context.getApplicationInfo().targetSdkVersion >= 23) {
                    HashSet hashSet = new HashSet();
                    Iterator it = K10.iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        if (i9 == 16) {
                            String packageName = context.getPackageName();
                            PowerManager powerManager = (PowerManager) context.getSystemService("power");
                            if (powerManager == null || !powerManager.isIgnoringBatteryOptimizations(packageName)) {
                                hashSet.add(0);
                            } else {
                                hashSet.add(1);
                            }
                        } else if (i9 == 22) {
                            if (Build.VERSION.SDK_INT < 30) {
                                hashSet.add(2);
                            }
                            isExternalStorageManager = Environment.isExternalStorageManager();
                            hashSet.add(Integer.valueOf(isExternalStorageManager ? 1 : 0));
                        } else if (i9 == 23) {
                            hashSet.add(Integer.valueOf(Settings.canDrawOverlays(context) ? 1 : 0));
                        } else if (i9 == 24) {
                            if (Build.VERSION.SDK_INT >= 26) {
                                canRequestPackageInstalls = context.getPackageManager().canRequestPackageInstalls();
                                hashSet.add(Integer.valueOf(canRequestPackageInstalls ? 1 : 0));
                            }
                        } else if (i9 == 27) {
                            hashSet.add(Integer.valueOf(((NotificationManager) context.getSystemService("notification")).isNotificationPolicyAccessGranted() ? 1 : 0));
                        } else if (i9 == 34) {
                            if (Build.VERSION.SDK_INT >= 31) {
                                canScheduleExactAlarms = ((AlarmManager) context.getSystemService("alarm")).canScheduleExactAlarms();
                                hashSet.add(Integer.valueOf(canScheduleExactAlarms ? 1 : 0));
                            } else {
                                hashSet.add(1);
                            }
                        } else if (i9 == 9 || i9 == 32) {
                            int a2 = d.a(context, str);
                            i10 = i11;
                            if ((Build.VERSION.SDK_INT >= 34 ? d.a(context, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") : a2) == 0 && a2 == -1) {
                                hashSet.add(3);
                            } else if (a2 == 0) {
                                hashSet.add(1);
                            } else {
                                hashSet.add(Integer.valueOf(D3.c.A(this.f14031c, str)));
                            }
                            i11 = i10;
                        } else if (d.a(context, str) != 0) {
                            hashSet.add(Integer.valueOf(D3.c.A(this.f14031c, str)));
                        }
                        i10 = i11;
                        i11 = i10;
                    }
                    return !hashSet.isEmpty() ? D3.c.Z(hashSet).intValue() : i11;
                }
                return 1;
            }
            Log.d("permissions_handler", "No permissions found in manifest for: " + K10 + i9);
            if (i9 == 22 && Build.VERSION.SDK_INT < 30) {
                return 2;
            }
        }
        return 0;
    }

    public final boolean b() {
        ArrayList K8 = D3.c.K(this.f14029a, 37);
        boolean z8 = K8 != null && K8.contains("android.permission.WRITE_CALENDAR");
        boolean z9 = K8 != null && K8.contains("android.permission.READ_CALENDAR");
        if (z8 && z9) {
            return true;
        }
        if (!z8) {
            Log.d("permissions_handler", "android.permission.WRITE_CALENDAR missing in manifest");
        }
        if (!z9) {
            Log.d("permissions_handler", "android.permission.READ_CALENDAR missing in manifest");
        }
        return false;
    }

    public final void c(int i9, String str) {
        if (this.f14031c == null) {
            return;
        }
        Intent intent = new Intent(str);
        if (!str.equals("android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS")) {
            intent.setData(Uri.parse("package:" + this.f14031c.getPackageName()));
        }
        this.f14031c.startActivityForResult(intent, i9);
        this.f14032d++;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Z6.t
    public final boolean onActivityResult(int i9, int i10, Intent intent) {
        boolean z8;
        int i11;
        boolean canScheduleExactAlarms;
        boolean canRequestPackageInstalls;
        boolean isExternalStorageManager;
        int i12;
        AbstractActivityC0918A abstractActivityC0918A = this.f14031c;
        boolean z9 = false;
        z9 = false;
        if (abstractActivityC0918A != null) {
            if (this.f14033e == null) {
                this.f14032d = 0;
                return false;
            }
            if (i9 == 209) {
                Context context = this.f14029a;
                String packageName = context.getPackageName();
                PowerManager powerManager = (PowerManager) context.getSystemService("power");
                if (powerManager != null && powerManager.isIgnoringBatteryOptimizations(packageName)) {
                    z9 = true;
                }
                i11 = 16;
                i12 = z9;
            } else if (i9 == 210) {
                if (Build.VERSION.SDK_INT >= 30) {
                    isExternalStorageManager = Environment.isExternalStorageManager();
                    i11 = 22;
                    i12 = isExternalStorageManager;
                }
            } else if (i9 == 211) {
                i11 = 23;
                i12 = Settings.canDrawOverlays(abstractActivityC0918A);
            } else if (i9 == 212) {
                if (Build.VERSION.SDK_INT >= 26) {
                    canRequestPackageInstalls = abstractActivityC0918A.getPackageManager().canRequestPackageInstalls();
                    i11 = 24;
                    i12 = canRequestPackageInstalls;
                }
            } else if (i9 == 213) {
                i11 = 27;
                i12 = ((NotificationManager) abstractActivityC0918A.getSystemService("notification")).isNotificationPolicyAccessGranted();
            } else if (i9 == 214) {
                AlarmManager alarmManager = (AlarmManager) abstractActivityC0918A.getSystemService("alarm");
                if (Build.VERSION.SDK_INT >= 31) {
                    canScheduleExactAlarms = alarmManager.canScheduleExactAlarms();
                    z8 = canScheduleExactAlarms;
                } else {
                    z8 = true;
                }
                i11 = 34;
                i12 = z8;
            }
            this.f14033e.put(Integer.valueOf(i11), Integer.valueOf(i12));
            int i13 = this.f14032d - 1;
            this.f14032d = i13;
            e eVar = this.f14030b;
            if (eVar != null && i13 == 0) {
                eVar.f8063a.c(this.f14033e);
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // Z6.v
    public final boolean onRequestPermissionsResult(int i9, String[] strArr, int[] iArr) {
        int i10;
        int i11 = 4;
        int i12 = 7;
        int i13 = 3;
        if (i9 != 24) {
            this.f14032d = 0;
            return false;
        }
        if (this.f14033e == null) {
            return false;
        }
        if (strArr.length == 0 && iArr.length == 0) {
            this.f14032d = 0;
            Log.w("permissions_handler", "onRequestPermissionsResult is called without results. This is probably caused by interfering request codes. If you see this error, please file an issue in flutter-permission-handler, including a list of plugins used by this application: https://github.com/Baseflow/flutter-permission-handler/issues");
            return false;
        }
        List asList = Arrays.asList(strArr);
        int indexOf = asList.indexOf("android.permission.WRITE_CALENDAR");
        if (indexOf >= 0) {
            int b02 = D3.c.b0(this.f14031c, "android.permission.WRITE_CALENDAR", iArr[indexOf]);
            this.f14033e.put(36, Integer.valueOf(b02));
            int indexOf2 = asList.indexOf("android.permission.READ_CALENDAR");
            if (indexOf2 >= 0) {
                int b03 = D3.c.b0(this.f14031c, "android.permission.READ_CALENDAR", iArr[indexOf2]);
                Integer valueOf = Integer.valueOf(b02);
                Integer valueOf2 = Integer.valueOf(b03);
                HashSet hashSet = new HashSet();
                hashSet.add(valueOf);
                hashSet.add(valueOf2);
                Integer Z8 = D3.c.Z(hashSet);
                this.f14033e.put(37, Z8);
                this.f14033e.put(0, Z8);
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
                            i15 = 0;
                            break;
                        }
                        break;
                    case -1928411001:
                        if (str.equals("android.permission.READ_CALENDAR")) {
                            i15 = 1;
                            break;
                        }
                        break;
                    case -1925850455:
                        if (str.equals("android.permission.POST_NOTIFICATIONS")) {
                            i15 = 2;
                            break;
                        }
                        break;
                    case -1921431796:
                        if (str.equals("android.permission.READ_CALL_LOG")) {
                            i15 = i13;
                            break;
                        }
                        break;
                    case -1888586689:
                        if (str.equals("android.permission.ACCESS_FINE_LOCATION")) {
                            i15 = i11;
                            break;
                        }
                        break;
                    case -1813079487:
                        if (str.equals("android.permission.MANAGE_EXTERNAL_STORAGE")) {
                            i15 = 5;
                            break;
                        }
                        break;
                    case -1783097621:
                        if (str.equals("android.permission.ACCESS_NOTIFICATION_POLICY")) {
                            i15 = 6;
                            break;
                        }
                        break;
                    case -1561629405:
                        if (str.equals("android.permission.SYSTEM_ALERT_WINDOW")) {
                            i15 = i12;
                            break;
                        }
                        break;
                    case -1479758289:
                        if (str.equals("android.permission.RECEIVE_WAP_PUSH")) {
                            i15 = 8;
                            break;
                        }
                        break;
                    case -1238066820:
                        if (str.equals("android.permission.BODY_SENSORS")) {
                            i15 = 9;
                            break;
                        }
                        break;
                    case -1164582768:
                        if (str.equals("android.permission.READ_PHONE_NUMBERS")) {
                            i15 = 10;
                            break;
                        }
                        break;
                    case -909527021:
                        if (str.equals("android.permission.NEARBY_WIFI_DEVICES")) {
                            i15 = 11;
                            break;
                        }
                        break;
                    case -895679497:
                        if (str.equals("android.permission.RECEIVE_MMS")) {
                            i15 = 12;
                            break;
                        }
                        break;
                    case -895673731:
                        if (str.equals("android.permission.RECEIVE_SMS")) {
                            i15 = 13;
                            break;
                        }
                        break;
                    case -798669607:
                        if (str.equals("android.permission.BLUETOOTH_CONNECT")) {
                            i15 = 14;
                            break;
                        }
                        break;
                    case -406040016:
                        if (str.equals("android.permission.READ_EXTERNAL_STORAGE")) {
                            i15 = 15;
                            break;
                        }
                        break;
                    case -63024214:
                        if (str.equals("android.permission.ACCESS_COARSE_LOCATION")) {
                            i15 = 16;
                            break;
                        }
                        break;
                    case -5573545:
                        if (str.equals("android.permission.READ_PHONE_STATE")) {
                            i15 = 17;
                            break;
                        }
                        break;
                    case 52602690:
                        if (str.equals("android.permission.SEND_SMS")) {
                            i15 = 18;
                            break;
                        }
                        break;
                    case 112197485:
                        if (str.equals("android.permission.CALL_PHONE")) {
                            i15 = 19;
                            break;
                        }
                        break;
                    case 175802396:
                        if (str.equals("android.permission.READ_MEDIA_IMAGES")) {
                            i15 = 20;
                            break;
                        }
                        break;
                    case 214526995:
                        if (str.equals("android.permission.WRITE_CONTACTS")) {
                            i15 = 21;
                            break;
                        }
                        break;
                    case 361658321:
                        if (str.equals("android.permission.BODY_SENSORS_BACKGROUND")) {
                            i15 = 22;
                            break;
                        }
                        break;
                    case 463403621:
                        if (str.equals("android.permission.CAMERA")) {
                            i15 = 23;
                            break;
                        }
                        break;
                    case 603653886:
                        if (str.equals("android.permission.WRITE_CALENDAR")) {
                            i15 = 24;
                            break;
                        }
                        break;
                    case 610633091:
                        if (str.equals("android.permission.WRITE_CALL_LOG")) {
                            i15 = 25;
                            break;
                        }
                        break;
                    case 691260818:
                        if (str.equals("android.permission.READ_MEDIA_AUDIO")) {
                            i15 = 26;
                            break;
                        }
                        break;
                    case 710297143:
                        if (str.equals("android.permission.READ_MEDIA_VIDEO")) {
                            i15 = 27;
                            break;
                        }
                        break;
                    case 784519842:
                        if (str.equals("android.permission.USE_SIP")) {
                            i15 = 28;
                            break;
                        }
                        break;
                    case 970694249:
                        if (str.equals("android.permission.SCHEDULE_EXACT_ALARM")) {
                            i15 = 29;
                            break;
                        }
                        break;
                    case 1166454870:
                        if (str.equals("android.permission.BLUETOOTH_ADVERTISE")) {
                            i15 = 30;
                            break;
                        }
                        break;
                    case 1271781903:
                        if (str.equals("android.permission.GET_ACCOUNTS")) {
                            i15 = 31;
                            break;
                        }
                        break;
                    case 1365911975:
                        if (str.equals("android.permission.WRITE_EXTERNAL_STORAGE")) {
                            i15 = 32;
                            break;
                        }
                        break;
                    case 1777263169:
                        if (str.equals("android.permission.REQUEST_INSTALL_PACKAGES")) {
                            i15 = 33;
                            break;
                        }
                        break;
                    case 1780337063:
                        if (str.equals("android.permission.ACTIVITY_RECOGNITION")) {
                            i15 = 34;
                            break;
                        }
                        break;
                    case 1831139720:
                        if (str.equals("android.permission.RECORD_AUDIO")) {
                            i15 = 35;
                            break;
                        }
                        break;
                    case 1977429404:
                        if (str.equals("android.permission.READ_CONTACTS")) {
                            i15 = 36;
                            break;
                        }
                        break;
                    case 2024715147:
                        if (str.equals("android.permission.ACCESS_BACKGROUND_LOCATION")) {
                            i15 = 37;
                            break;
                        }
                        break;
                    case 2062356686:
                        if (str.equals("android.permission.BLUETOOTH_SCAN")) {
                            i15 = 38;
                            break;
                        }
                        break;
                    case 2114579147:
                        if (str.equals("android.permission.ACCESS_MEDIA_LOCATION")) {
                            i15 = 39;
                            break;
                        }
                        break;
                    case 2133799037:
                        if (str.equals("com.android.voicemail.permission.ADD_VOICEMAIL")) {
                            i15 = 40;
                            break;
                        }
                        break;
                }
                switch (i15) {
                    case 0:
                    case 8:
                    case 12:
                    case 13:
                    case 18:
                        i10 = 13;
                        break;
                    case 1:
                    case 24:
                        i10 = 0;
                        break;
                    case 2:
                        i10 = 17;
                        break;
                    case 3:
                    case 10:
                    case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                    case 19:
                    case 25:
                    case 28:
                    case 40:
                        i10 = 8;
                        break;
                    case 4:
                    case 16:
                        i10 = i13;
                        break;
                    case 5:
                        i10 = 22;
                        break;
                    case 6:
                        i10 = 27;
                        break;
                    case 7:
                        i10 = 23;
                        break;
                    case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                        i10 = 12;
                        break;
                    case ModuleDescriptor.MODULE_VERSION /* 11 */:
                        i10 = 31;
                        break;
                    case 14:
                        i10 = 30;
                        break;
                    case 15:
                    case 32:
                        i10 = 15;
                        break;
                    case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                        i10 = 9;
                        break;
                    case 21:
                    case 31:
                    case 36:
                        i10 = 2;
                        break;
                    case 22:
                        i10 = 35;
                        break;
                    case 23:
                        i10 = 1;
                        break;
                    case 26:
                        i10 = 33;
                        break;
                    case 27:
                        i10 = 32;
                        break;
                    case 29:
                        i10 = 34;
                        break;
                    case 30:
                        i10 = 29;
                        break;
                    case 33:
                        i10 = 24;
                        break;
                    case 34:
                        i10 = 19;
                        break;
                    case 35:
                        i10 = i12;
                        break;
                    case 37:
                        i10 = i11;
                        break;
                    case 38:
                        i10 = 28;
                        break;
                    case 39:
                        i10 = 18;
                        break;
                    default:
                        i10 = 20;
                        break;
                }
                if (i10 != 20) {
                    int i16 = iArr[i14];
                    if (i10 == 8) {
                        Integer num = (Integer) this.f14033e.get(8);
                        Integer valueOf3 = Integer.valueOf(D3.c.b0(this.f14031c, str, i16));
                        HashSet hashSet2 = new HashSet();
                        hashSet2.add(num);
                        hashSet2.add(valueOf3);
                        this.f14033e.put(8, D3.c.Z(hashSet2));
                    } else if (i10 == i12) {
                        if (!this.f14033e.containsKey(Integer.valueOf(i12))) {
                            this.f14033e.put(Integer.valueOf(i12), Integer.valueOf(D3.c.b0(this.f14031c, str, i16)));
                        }
                        if (!this.f14033e.containsKey(14)) {
                            this.f14033e.put(14, Integer.valueOf(D3.c.b0(this.f14031c, str, i16)));
                        }
                    } else if (i10 == i11) {
                        int b04 = D3.c.b0(this.f14031c, str, i16);
                        if (!this.f14033e.containsKey(Integer.valueOf(i11))) {
                            this.f14033e.put(Integer.valueOf(i11), Integer.valueOf(b04));
                        }
                    } else if (i10 == i13) {
                        int b05 = D3.c.b0(this.f14031c, str, i16);
                        if (Build.VERSION.SDK_INT < 29 && !this.f14033e.containsKey(Integer.valueOf(i11))) {
                            this.f14033e.put(Integer.valueOf(i11), Integer.valueOf(b05));
                        }
                        if (!this.f14033e.containsKey(5)) {
                            this.f14033e.put(5, Integer.valueOf(b05));
                        }
                        this.f14033e.put(Integer.valueOf(i10), Integer.valueOf(b05));
                    } else {
                        if (i10 == 9 || i10 == 32) {
                            this.f14033e.put(Integer.valueOf(i10), Integer.valueOf(a(i10)));
                        } else if (!this.f14033e.containsKey(Integer.valueOf(i10))) {
                            this.f14033e.put(Integer.valueOf(i10), Integer.valueOf(D3.c.b0(this.f14031c, str, i16)));
                        }
                        i14++;
                        i13 = 3;
                        i11 = 4;
                        i12 = 7;
                    }
                }
            }
            i14++;
            i13 = 3;
            i11 = 4;
            i12 = 7;
        }
        int length = this.f14032d - iArr.length;
        this.f14032d = length;
        e eVar = this.f14030b;
        if (eVar != null && length == 0) {
            eVar.f8063a.c(this.f14033e);
        }
        return true;
    }
}
