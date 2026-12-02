package p1;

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
import f5.w;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d {
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00cd, code lost:
    
        if (android.provider.Settings.Secure.getInt(r7.getContentResolver(), "location_mode") != 0) goto L60;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(int i6, Context context, w wVar, w wVar2) {
        List<ResolveInfo> queryIntentActivities;
        if (context == null) {
            Log.d("permissions_handler", "Context cannot be null.");
            wVar2.f7574L.c("PermissionHandler.ServiceManager", "Android context cannot be null.", null);
            return;
        }
        int i7 = 1;
        if (i6 != 3 && i6 != 4 && i6 != 5) {
            if (i6 == 21) {
                wVar.c(((BluetoothManager) context.getSystemService("bluetooth")).getAdapter().isEnabled() ? 1 : 0);
                return;
            }
            if (i6 == 8) {
                PackageManager packageManager = context.getPackageManager();
                if (!packageManager.hasSystemFeature("android.hardware.telephony")) {
                    wVar.c(2);
                    return;
                }
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (telephonyManager != null && telephonyManager.getPhoneType() != 0) {
                    Intent intent = new Intent("android.intent.action.CALL");
                    intent.setData(Uri.parse("tel:123123"));
                    if (Build.VERSION.SDK_INT >= 33) {
                        queryIntentActivities = packageManager.queryIntentActivities(intent, PackageManager.ResolveInfoFlags.of(0L));
                    } else {
                        queryIntentActivities = packageManager.queryIntentActivities(intent, 0);
                    }
                    if (queryIntentActivities.isEmpty()) {
                        wVar.c(2);
                        return;
                    } else if (telephonyManager.getSimState() != 5) {
                        wVar.c(0);
                        return;
                    } else {
                        wVar.c(1);
                        return;
                    }
                }
                wVar.c(2);
                return;
            }
            if (i6 == 16) {
                wVar.c(1);
                return;
            } else {
                wVar.c(2);
                return;
            }
        }
        if (Build.VERSION.SDK_INT >= 28) {
            LocationManager locationManager = (LocationManager) context.getSystemService(LocationManager.class);
            if (locationManager != null) {
                i7 = locationManager.isLocationEnabled();
            }
            i7 = 0;
        } else {
            try {
            } catch (Settings.SettingNotFoundException e5) {
                e5.printStackTrace();
            }
        }
        wVar.c(i7);
    }
}
