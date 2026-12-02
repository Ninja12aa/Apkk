package p1;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import c0.AbstractC0753b;
import f5.w;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.sentry.hints.j;
import j0.AbstractC1353a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: p1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1536a implements io.flutter.plugin.common.d {

    /* renamed from: H, reason: collision with root package name */
    public final Context f12338H;

    /* renamed from: L, reason: collision with root package name */
    public final C1538c f12339L;

    public C1536a(Context context, j jVar, C1538c c1538c, d dVar) {
        this.f12338H = context;
        this.f12339L = c1538c;
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        String str = methodCall.f7810a;
        Object obj = methodCall.f7811b;
        char c6 = 65535;
        switch (str.hashCode()) {
            case -1544053025:
                if (str.equals("checkServiceStatus")) {
                    c6 = 0;
                    break;
                }
                break;
            case -1017315255:
                if (str.equals("shouldShowRequestPermissionRationale")) {
                    c6 = 1;
                    break;
                }
                break;
            case -576207927:
                if (str.equals("checkPermissionStatus")) {
                    c6 = 2;
                    break;
                }
                break;
            case 347240634:
                if (str.equals("openAppSettings")) {
                    c6 = 3;
                    break;
                }
                break;
            case 1669188213:
                if (str.equals("requestPermissions")) {
                    c6 = 4;
                    break;
                }
                break;
        }
        Context context = this.f12338H;
        C1538c c1538c = this.f12339L;
        switch (c6) {
            case 0:
                io.flutter.plugin.common.a aVar = (io.flutter.plugin.common.a) result;
                d.a(Integer.parseInt(obj.toString()), context, new w(aVar, 6), new w(aVar, 7));
                return;
            case 1:
                int parseInt = Integer.parseInt(obj.toString());
                Activity activity = c1538c.f12345M;
                if (activity == null) {
                    Log.d("permissions_handler", "Unable to detect current Activity.");
                    ((io.flutter.plugin.common.a) result).c("PermissionHandler.PermissionManager", "Unable to detect current Android Activity.", null);
                    return;
                }
                ArrayList c7 = AbstractC1353a.c(activity, parseInt);
                if (c7 == null) {
                    Log.d("permissions_handler", "No android specific permissions needed for: " + parseInt);
                    ((io.flutter.plugin.common.a) result).a(Boolean.FALSE);
                    return;
                }
                if (c7.isEmpty()) {
                    Log.d("permissions_handler", "No permissions found in manifest for: " + parseInt + " no need to show request rationale");
                    ((io.flutter.plugin.common.a) result).a(Boolean.FALSE);
                    return;
                }
                ((io.flutter.plugin.common.a) result).a(Boolean.valueOf(AbstractC0753b.e(c1538c.f12345M, (String) c7.get(0))));
                return;
            case 2:
                ((io.flutter.plugin.common.a) result).a(Integer.valueOf(c1538c.a(Integer.parseInt(obj.toString()))));
                return;
            case 3:
                if (context == null) {
                    Log.d("permissions_handler", "Context cannot be null.");
                    ((io.flutter.plugin.common.a) result).c("PermissionHandler.AppSettingsManager", "Android context cannot be null.", null);
                    return;
                }
                try {
                    Intent intent = new Intent();
                    intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.addCategory("android.intent.category.DEFAULT");
                    intent.setData(Uri.parse("package:" + context.getPackageName()));
                    intent.addFlags(268435456);
                    intent.addFlags(1073741824);
                    intent.addFlags(8388608);
                    context.startActivity(intent);
                    ((io.flutter.plugin.common.a) result).a(Boolean.TRUE);
                    return;
                } catch (Exception unused) {
                    ((io.flutter.plugin.common.a) result).a(Boolean.FALSE);
                    return;
                }
            case 4:
                List<Integer> list = (List) obj;
                io.flutter.plugin.common.a aVar2 = (io.flutter.plugin.common.a) result;
                w wVar = new w(aVar2, 8);
                if (c1538c.f12346Q > 0) {
                    aVar2.c("PermissionHandler.PermissionManager", "A request for permissions is already running, please wait for it to finish before doing another request (note that you can request multiple permissions at the same time).", null);
                    return;
                }
                if (c1538c.f12345M == null) {
                    Log.d("permissions_handler", "Unable to detect current Activity.");
                    aVar2.c("PermissionHandler.PermissionManager", "Unable to detect current Android Activity.", null);
                    return;
                }
                c1538c.f12344L = wVar;
                c1538c.f12347X = new HashMap();
                c1538c.f12346Q = 0;
                ArrayList arrayList = new ArrayList();
                for (Integer num : list) {
                    if (c1538c.a(num.intValue()) == 1) {
                        if (!c1538c.f12347X.containsKey(num)) {
                            c1538c.f12347X.put(num, 1);
                        }
                    } else {
                        ArrayList c8 = AbstractC1353a.c(c1538c.f12345M, num.intValue());
                        if (c8 != null && !c8.isEmpty()) {
                            int i6 = Build.VERSION.SDK_INT;
                            if (num.intValue() == 16) {
                                c1538c.c(209, "android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
                            } else if (i6 >= 30 && num.intValue() == 22) {
                                c1538c.c(210, "android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION");
                            } else if (num.intValue() == 23) {
                                c1538c.c(211, "android.settings.action.MANAGE_OVERLAY_PERMISSION");
                            } else if (i6 >= 26 && num.intValue() == 24) {
                                c1538c.c(212, "android.settings.MANAGE_UNKNOWN_APP_SOURCES");
                            } else if (num.intValue() == 27) {
                                c1538c.c(213, "android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS");
                            } else if (i6 >= 31 && num.intValue() == 34) {
                                c1538c.c(214, "android.settings.REQUEST_SCHEDULE_EXACT_ALARM");
                            } else if (num.intValue() != 37 && num.intValue() != 0) {
                                arrayList.addAll(c8);
                                c1538c.f12346Q = c8.size() + c1538c.f12346Q;
                            } else if (c1538c.b()) {
                                arrayList.add("android.permission.WRITE_CALENDAR");
                                arrayList.add("android.permission.READ_CALENDAR");
                                c1538c.f12346Q += 2;
                            } else {
                                c1538c.f12347X.put(num, 0);
                            }
                        } else if (!c1538c.f12347X.containsKey(num)) {
                            c1538c.f12347X.put(num, 0);
                            if (num.intValue() == 22 && Build.VERSION.SDK_INT < 30) {
                                c1538c.f12347X.put(num, 2);
                            } else {
                                c1538c.f12347X.put(num, 0);
                            }
                        }
                    }
                }
                if (arrayList.size() > 0) {
                    AbstractC0753b.d(c1538c.f12345M, (String[]) arrayList.toArray(new String[0]), 24);
                }
                w wVar2 = c1538c.f12344L;
                if (wVar2 != null && c1538c.f12346Q == 0) {
                    wVar2.f7574L.a(c1538c.f12347X);
                    return;
                }
                return;
            default:
                ((io.flutter.plugin.common.a) result).b();
                return;
        }
    }
}
