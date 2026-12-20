package Ya;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.service.notification.StatusBarNotification;
import com.onesignal.common.AndroidUtils;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p238p0.E;

/* JADX INFO: compiled from: NotificationHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LYa/e;", "", "<init>", "()V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final e f10116a = new e();

    private e() {
    }

    public static boolean a(@NotNull Context context, @Nullable String str) {
        NotificationChannel notificationChannel;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (E.a.a(E.b(context).f34189b)) {
                return str == null || (notificationChannel = e(context).getNotificationChannel(str)) == null || notificationChannel.getImportance() != 0;
            }
            return false;
        } catch (Throwable unused) {
            return true;
        }
    }

    @NotNull
    public static Ka.d b(@NotNull JSONArray jsonArray, @NotNull N9.a time) {
        Intrinsics.checkNotNullParameter(jsonArray, "jsonArray");
        Intrinsics.checkNotNullParameter(time, "time");
        int length = jsonArray.length();
        int iOptInt = jsonArray.optJSONObject(0).optInt("androidNotificationId");
        ArrayList arrayList = new ArrayList();
        boolean z10 = true;
        JSONObject jSONObject = null;
        String strOptString = null;
        for (int i10 = 0; i10 < length; i10++) {
            try {
                jSONObject = jsonArray.getJSONObject(i10);
                if (strOptString == null && jSONObject.has("actionId")) {
                    strOptString = jSONObject.optString("actionId", null);
                }
                if (z10) {
                    z10 = false;
                } else {
                    arrayList.add(new Ka.c(jSONObject, time));
                }
            } catch (Throwable th) {
                S9.a.c("Error parsing JSON item " + i10 + '/' + length + " for callback.", th);
            }
        }
        Intrinsics.c(jSONObject);
        Ka.c cVar = new Ka.c(arrayList, jSONObject, iOptInt, time);
        return new Ka.d(cVar, new Ka.e(strOptString, cVar.f4312n));
    }

    @NotNull
    public static StatusBarNotification[] c(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        StatusBarNotification[] statusBarNotificationArr = new StatusBarNotification[0];
        try {
            StatusBarNotification[] activeNotifications = e(context).getActiveNotifications();
            Intrinsics.checkNotNullExpressionValue(activeNotifications, "getActiveNotifications(...)");
            return activeNotifications;
        } catch (Throwable unused) {
            return statusBarNotificationArr;
        }
    }

    @NotNull
    public static String d(@NotNull Ka.c notification) {
        String str;
        Intrinsics.checkNotNullParameter(notification, "notification");
        String str2 = notification.f4303e;
        if ((str2 == null || str2.length() != 0) && ((str = notification.f4304f) == null || str.length() != 0)) {
            return notification.f4303e + " - " + notification.f4304f;
        }
        String str3 = notification.f4305g;
        if (str3 == null) {
            return "";
        }
        Intrinsics.c(str3);
        String str4 = notification.f4305g;
        Intrinsics.c(str4);
        String strSubstring = str3.substring(0, Math.min(10, str4.length()));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @NotNull
    public static NotificationManager e(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("notification");
        Intrinsics.d(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        return (NotificationManager) systemService;
    }

    @Nullable
    public static Uri f(@NotNull Context context, @Nullable String str) {
        int identifier;
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = context.getResources();
        String packageName = context.getPackageName();
        AndroidUtils.f25600a.getClass();
        if (AndroidUtils.i(str) && (identifier = resources.getIdentifier(str, "raw", packageName)) != 0) {
            return Uri.parse("android.resource://" + packageName + '/' + identifier);
        }
        int identifier2 = resources.getIdentifier("onesignal_default_sound", "raw", packageName);
        if (identifier2 == 0) {
            return null;
        }
        return Uri.parse("android.resource://" + packageName + '/' + identifier2);
    }

    public static boolean g(@NotNull StatusBarNotification notif) {
        Intrinsics.checkNotNullParameter(notif, "notif");
        return (notif.getNotification().flags & 512) != 0;
    }

    @Nullable
    public static long[] h(@NotNull JSONObject fcmBundle) {
        JSONArray jSONArray;
        Intrinsics.checkNotNullParameter(fcmBundle, "fcmBundle");
        try {
            Object objOpt = fcmBundle.opt("vib_pt");
            if (objOpt instanceof String) {
                jSONArray = new JSONArray((String) objOpt);
            } else {
                Intrinsics.d(objOpt, "null cannot be cast to non-null type org.json.JSONArray");
                jSONArray = (JSONArray) objOpt;
            }
            long[] jArr = new long[jSONArray.length()];
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                jArr[i10] = jSONArray.optLong(i10);
            }
            return jArr;
        } catch (JSONException unused) {
            return null;
        }
    }
}
