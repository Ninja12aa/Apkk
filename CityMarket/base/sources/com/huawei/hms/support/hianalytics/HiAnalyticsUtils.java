package com.huawei.hms.support.hianalytics;

import I8.AbstractC0635c;
import I8.C0633a;
import I8.C0644l;
import I8.C0645m;
import I8.C0648p;
import I8.W;
import I8.a0;
import N8.c;
import N8.d;
import N8.e;
import N8.f;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import com.huawei.hianalytics.process.HiAnalyticsManager;
import com.huawei.hianalytics.util.HiAnalyticTools;
import com.huawei.hms.stats.HiAnalyticsOfCpUtils;
import com.huawei.hms.stats.HianalyticsExist;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.AnalyticsSwitchHolder;
import java.nio.charset.Charset;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class HiAnalyticsUtils {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f22976c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f22977d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static HiAnalyticsUtils f22978e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22979a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f22980b = HianalyticsExist.isHianalyticsExist();

    private HiAnalyticsUtils() {
    }

    public static LinkedHashMap<String, String> a(Map<String, String> map) {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
        if (map != null && map.size() > 0) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    public static boolean b(boolean z10, boolean z11, Map map) {
        if (!z10 && z11) {
            try {
                long length = 0;
                for (Object obj : map.values()) {
                    if (obj instanceof String) {
                        length += (long) ((String) obj).getBytes(Charset.forName("UTF-8")).length;
                    }
                }
                if (length <= 512) {
                    return true;
                }
            } catch (Throwable th) {
                HMSLog.e("HiAnalyticsUtils", "<isValidSize map> Exception: " + th.getMessage());
            }
        }
        return false;
    }

    public static HiAnalyticsUtils getInstance() {
        HiAnalyticsUtils hiAnalyticsUtils;
        synchronized (f22976c) {
            try {
                if (f22978e == null) {
                    f22978e = new HiAnalyticsUtils();
                }
                hiAnalyticsUtils = f22978e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return hiAnalyticsUtils;
    }

    public static String versionCodeToName(String str) {
        if (!TextUtils.isEmpty(str) && (str.length() == 8 || str.length() == 9)) {
            try {
                Integer.parseInt(str);
                return Integer.parseInt(str.substring(0, str.length() - 7)) + "." + Integer.parseInt(str.substring(str.length() - 7, str.length() - 5)) + "." + Integer.parseInt(str.substring(str.length() - 5, str.length() - 3)) + "." + Integer.parseInt(str.substring(str.length() - 3));
            } catch (NumberFormatException unused) {
            }
        }
        return "";
    }

    public final void c(Context context) {
        synchronized (f22977d) {
            try {
                int i10 = this.f22979a;
                if (i10 < 60) {
                    this.f22979a = i10 + 1;
                } else {
                    this.f22979a = 0;
                    if (this.f22980b) {
                        HiAnalyticsOfCpUtils.onReport(context, 0);
                        HiAnalyticsOfCpUtils.onReport(context, 1);
                    } else {
                        C0633a.e();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void enableLog() {
        HMSLog.i("HiAnalyticsUtils", "Enable Log");
        if (this.f22980b) {
            HMSLog.i("HiAnalyticsUtils", "cp needs to pass in the context, this method is not supported");
        } else {
            C0633a.a();
        }
    }

    public void enableLog(Context context) {
        HMSLog.i("HiAnalyticsUtils", "Enable Log");
        if (this.f22980b) {
            HiAnalyticTools.enableLog(context);
        } else {
            C0633a.a();
        }
    }

    public boolean getInitFlag() {
        return !this.f22980b ? C0633a.b() : HiAnalyticsManager.getInitFlag(HiAnalyticsConstant.HA_SERVICE_TAG);
    }

    public int getOobeAnalyticsState(Context context) {
        int i10 = 0;
        if (context == null) {
            return 0;
        }
        try {
            i10 = Settings.Secure.getInt(context.getContentResolver(), "hw_app_analytics_state");
            HMSLog.i("HiAnalyticsUtils", "getOobeStateForSettings value is " + i10);
        } catch (Settings.SettingNotFoundException e10) {
            HMSLog.i("HiAnalyticsUtils", "Settings.SettingNotFoundException " + e10.getMessage());
        }
        if (i10 == 1) {
            return i10;
        }
        Bundle bundle = new Bundle();
        bundle.putString("hms_cp_bundle_key", "content://com.huawei.hms.contentprovider/com.huawei.hms.privacy.HmsAnalyticsStateProvider");
        try {
            Bundle bundleCall = context.getApplicationContext().getContentResolver().call(Uri.parse("content://com.huawei.hms.contentprovider"), "getAnalyticsState", (String) null, bundle);
            if (bundleCall == null) {
                return i10;
            }
            i10 = bundleCall.getInt("SWITCH_IS_CHECKED");
            HMSLog.i("HiAnalyticsUtils", "get hms analyticsOobe state " + i10);
            return i10;
        } catch (IllegalArgumentException unused) {
            HMSLog.i("HiAnalyticsUtils", "getOobeAnalyticsState IllegalArgumentException ");
            return i10;
        } catch (SecurityException unused2) {
            HMSLog.i("HiAnalyticsUtils", "getOobeAnalyticsState SecurityException ");
            return i10;
        } catch (Exception unused3) {
            HMSLog.i("HiAnalyticsUtils", "getOobeAnalyticsState Exception ");
            return i10;
        }
    }

    public boolean hasError(Context context) {
        return AnalyticsSwitchHolder.isAnalyticsDisabled(context);
    }

    public void onBuoyEvent(Context context, String str, String str2) {
        onEvent2(context, str, str2);
    }

    public void onEvent(Context context, String str, Map<String, String> map) {
        int andRefreshAnalyticsState = AnalyticsSwitchHolder.getAndRefreshAnalyticsState(context);
        if (map == null || map.isEmpty() || context == null) {
            HMSLog.e("HiAnalyticsUtils", "<onEvent> map or context is null, state: " + andRefreshAnalyticsState);
            return;
        }
        boolean initFlag = getInitFlag();
        if (b(initFlag, andRefreshAnalyticsState != 2, map)) {
            try {
                com.huawei.hms.stats.a.c().a(new N8.a(this, context.getApplicationContext(), str, map));
            } catch (Throwable th) {
                HMSLog.e("HiAnalyticsUtils", "<addOnEventToCache> failed. " + th.getMessage());
            }
        }
        if (andRefreshAnalyticsState == 1 && initFlag) {
            if (this.f22980b) {
                HiAnalyticsOfCpUtils.onEvent(context, 0, str, a(map));
                HiAnalyticsOfCpUtils.onEvent(context, 1, str, a(map));
            } else {
                C0633a.d(0, str, a(map));
                C0633a.d(1, str, a(map));
            }
            c(context);
        }
    }

    public void onEvent2(Context context, String str, String str2) {
        int andRefreshAnalyticsState = AnalyticsSwitchHolder.getAndRefreshAnalyticsState(context);
        if (context == null) {
            HMSLog.e("HiAnalyticsUtils", "<onEvent2> context is null, state: " + andRefreshAnalyticsState);
            return;
        }
        boolean initFlag = getInitFlag();
        if (!initFlag && andRefreshAnalyticsState != 2 && str2 != null) {
            try {
                if (str2.getBytes(Charset.forName("UTF-8")).length <= 512) {
                    try {
                        com.huawei.hms.stats.a.c().a(new N8.b(this, context.getApplicationContext(), str, str2));
                    } catch (Throwable th) {
                        HMSLog.e("HiAnalyticsUtils", "<addOnEvent2ToCache> Failed. " + th.getMessage());
                    }
                }
            } catch (Throwable th2) {
                HMSLog.e("HiAnalyticsUtils", "<isValidSize String> Exception: " + th2.getMessage());
            }
        }
        if (andRefreshAnalyticsState == 1 && initFlag) {
            if (this.f22980b) {
                HiAnalyticsOfCpUtils.onEvent(context, str, str2);
                return;
            }
            if (AbstractC0635c.b() != null) {
                a0 a0Var = AbstractC0635c.f3030a;
                StringBuilder sb2 = new StringBuilder("onEvent(context). TAG: ");
                String str3 = a0Var.f3022a;
                sb2.append(str3);
                sb2.append(", eventId : ");
                sb2.append(str);
                W.d(sb2.toString());
                if (!C0644l.a(256, "eventId", str) || !a0Var.a(0)) {
                    W.e("hmsSdk", "onEvent() parameters check fail. Nothing will be recorded.TAG: " + str3);
                    return;
                }
                if (!C0644l.a(65536, "value", str2)) {
                    W.e("hmsSdk", "onEvent() parameter VALUE is overlong, content will be cleared.TAG: " + str3);
                    str2 = "";
                }
                C0648p.a().getClass();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("_constants", str2);
                    C0645m.a().getClass();
                    C0645m.c(str3, 0, str, jSONObject);
                } catch (JSONException unused) {
                    W.f("hmsSdk", "onEvent():JSON structure Exception!");
                }
            }
        }
    }

    public void onNewEvent(Context context, String str, Map map) {
        int andRefreshAnalyticsState = AnalyticsSwitchHolder.getAndRefreshAnalyticsState(context);
        if (map == null || map.isEmpty() || context == null) {
            HMSLog.e("HiAnalyticsUtils", "<onNewEvent> map or context is null, state: " + andRefreshAnalyticsState);
            return;
        }
        boolean initFlag = getInitFlag();
        if (b(initFlag, andRefreshAnalyticsState != 2, map)) {
            try {
                com.huawei.hms.stats.a.c().a(new c(this, context.getApplicationContext(), str, map));
            } catch (Throwable th) {
                HMSLog.e("HiAnalyticsUtils", "<addOnNewEventToCache> failed. " + th.getMessage());
            }
        }
        if (andRefreshAnalyticsState == 1 && initFlag) {
            if (this.f22980b) {
                HiAnalyticsOfCpUtils.onEvent(context, 0, str, a(map));
                HiAnalyticsOfCpUtils.onEvent(context, 1, str, a(map));
            } else {
                C0633a.d(0, str, a(map));
                C0633a.d(1, str, a(map));
            }
            c(context);
        }
    }

    public void onNewEvent(Context context, String str, Map map, int i10) {
        if (i10 != 0 && i10 != 1) {
            HMSLog.e("HiAnalyticsUtils", "<onNewEvent with type> Data reporting type is not supported");
            return;
        }
        int andRefreshAnalyticsState = AnalyticsSwitchHolder.getAndRefreshAnalyticsState(context);
        if (map == null || map.isEmpty() || context == null) {
            HMSLog.e("HiAnalyticsUtils", "<onNewEvent with type> map or context is null, state: " + andRefreshAnalyticsState);
            return;
        }
        boolean initFlag = getInitFlag();
        if (b(initFlag, andRefreshAnalyticsState != 2, map)) {
            try {
                com.huawei.hms.stats.a.c().a(new d(this, context.getApplicationContext(), str, map, i10));
            } catch (Throwable th) {
                HMSLog.e("HiAnalyticsUtils", "<addOnNewEventToCache with type> failed. " + th.getMessage());
            }
        }
        if (andRefreshAnalyticsState == 1 && initFlag) {
            if (this.f22980b) {
                HiAnalyticsOfCpUtils.onEvent(context, i10, str, a(map));
            } else {
                C0633a.d(i10, str, a(map));
            }
            c(context);
        }
    }

    public void onReport(Context context, String str, Map map) {
        int andRefreshAnalyticsState = AnalyticsSwitchHolder.getAndRefreshAnalyticsState(context);
        if (map == null || map.isEmpty() || context == null) {
            HMSLog.e("HiAnalyticsUtils", "<onReport> map or context is null, state: " + andRefreshAnalyticsState);
            return;
        }
        boolean initFlag = getInitFlag();
        if (b(initFlag, andRefreshAnalyticsState != 2, map)) {
            try {
                com.huawei.hms.stats.a.c().a(new e(this, context.getApplicationContext(), str, map));
            } catch (Throwable th) {
                HMSLog.e("HiAnalyticsUtils", "<addOnReportToCache> failed. " + th.getMessage());
            }
        }
        if (andRefreshAnalyticsState == 1 && initFlag) {
            if (this.f22980b) {
                HiAnalyticsOfCpUtils.onStreamEvent(context, 0, str, a(map));
                HiAnalyticsOfCpUtils.onStreamEvent(context, 1, str, a(map));
            } else {
                C0633a.f(0, str, a(map));
                C0633a.f(1, str, a(map));
            }
        }
    }

    public void onReport(Context context, String str, Map map, int i10) {
        if (i10 != 0 && i10 != 1) {
            HMSLog.e("HiAnalyticsUtils", "<onReport with type> Data reporting type is not supported");
            return;
        }
        int andRefreshAnalyticsState = AnalyticsSwitchHolder.getAndRefreshAnalyticsState(context);
        if (map == null || map.isEmpty() || context == null) {
            HMSLog.e("HiAnalyticsUtils", "<onReport with type> map or context is null, state: " + andRefreshAnalyticsState);
            return;
        }
        boolean initFlag = getInitFlag();
        if (b(initFlag, andRefreshAnalyticsState != 2, map)) {
            try {
                com.huawei.hms.stats.a.c().a(new f(this, context.getApplicationContext(), str, map, i10));
            } catch (Throwable th) {
                HMSLog.e("HiAnalyticsUtils", "<addOnReportToCache with type> failed. " + th.getMessage());
            }
        }
        if (andRefreshAnalyticsState == 1 && initFlag) {
            if (this.f22980b) {
                HiAnalyticsOfCpUtils.onStreamEvent(context, i10, str, a(map));
            } else {
                C0633a.f(i10, str, a(map));
            }
        }
    }
}
