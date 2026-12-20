package com.onesignal;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import com.google.firebase.messaging.CommonNotificationBuilder;
import com.google.maps.android.BuildConfig;
import com.onesignal.w3;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
abstract class y0 {

    /* renamed from: a, reason: collision with root package name */
    private static final Pattern f25717a = Pattern.compile("^([A-Fa-f0-9]{8})$");

    /* JADX WARN: Can't wrap try/catch for region: R(28:0|1|(1:3)(1:64)|4|(1:6)|7|(2:9|(21:11|12|(1:14)|15|(4:17|(1:19)|20|21)|25|(1:27)(1:62)|28|(1:32)|33|(1:35)(1:61)|36|(2:38|(1:40)(2:41|(1:45)))|46|(1:48)(1:60)|49|(1:51)|52|53|54|55))|63|12|(0)|15|(0)|25|(0)(0)|28|(2:30|32)|33|(0)(0)|36|(0)|46|(0)(0)|49|(0)|52|53|54|55) */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0156, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0157, code lost:
    
        r7.printStackTrace();
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String a(Context context, NotificationManager notificationManager, JSONObject jSONObject) {
        JSONObject jSONObject2;
        NotificationChannel a10;
        String notificationChannel;
        long[] Q;
        Object opt = jSONObject.opt("chnl");
        JSONObject jSONObject3 = opt instanceof String ? new JSONObject((String) opt) : (JSONObject) opt;
        String str = CommonNotificationBuilder.FCM_FALLBACK_NOTIFICATION_CHANNEL;
        String optString = jSONObject3.optString("id", CommonNotificationBuilder.FCM_FALLBACK_NOTIFICATION_CHANNEL);
        if (!optString.equals("miscellaneous")) {
            str = optString;
        }
        if (jSONObject3.has("langs")) {
            JSONObject jSONObject4 = jSONObject3.getJSONObject("langs");
            String b10 = g7.a.a().b();
            if (jSONObject4.has(b10)) {
                jSONObject2 = jSONObject4.optJSONObject(b10);
                a10 = y3.o1.a(str, jSONObject2.optString("nm", "Miscellaneous"), e(jSONObject.optInt("pri", 6)));
                a10.setDescription(jSONObject2.optString("dscr", null));
                if (jSONObject3.has("grp_id")) {
                    String optString2 = jSONObject3.optString("grp_id");
                    notificationManager.createNotificationChannelGroup(o0.a(optString2, jSONObject2.optString("grp_nm")));
                    a10.setGroup(optString2);
                }
                if (jSONObject.has("ledc")) {
                    String optString3 = jSONObject.optString("ledc");
                    if (!f25717a.matcher(optString3).matches()) {
                        w3.a(w3.w.WARN, "OneSignal LED Color Settings: ARGB Hex value incorrect format (E.g: FF9900FF)");
                        optString3 = "FFFFFFFF";
                    }
                    try {
                        a10.setLightColor(new BigInteger(optString3, 16).intValue());
                    } catch (Throwable th) {
                        w3.b(w3.w.ERROR, "Couldn't convert ARGB Hex value to BigInteger:", th);
                    }
                }
                a10.enableLights(jSONObject.optInt("led", 1) != 1);
                if (jSONObject.has("vib_pt") && (Q = OSUtils.Q(jSONObject)) != null) {
                    a10.setVibrationPattern(Q);
                }
                a10.enableVibration(jSONObject.optInt("vib", 1) != 1);
                if (jSONObject.has("sound")) {
                    String optString4 = jSONObject.optString("sound", null);
                    Uri n10 = OSUtils.n(context, optString4);
                    if (n10 != null) {
                        a10.setSound(n10, null);
                    } else if (BuildConfig.TRAVIS.equals(optString4) || "nil".equals(optString4)) {
                        a10.setSound(null, null);
                    }
                }
                a10.setLockscreenVisibility(jSONObject.optInt("vis", 0));
                a10.setShowBadge(jSONObject.optInt("bdg", 1) != 1);
                a10.setBypassDnd(jSONObject.optInt("bdnd", 0) == 1);
                w3.w wVar = w3.w.VERBOSE;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Creating notification channel with channel:\n");
                notificationChannel = a10.toString();
                sb2.append(notificationChannel);
                w3.g1(wVar, sb2.toString());
                notificationManager.createNotificationChannel(a10);
                return str;
            }
        }
        jSONObject2 = jSONObject3;
        a10 = y3.o1.a(str, jSONObject2.optString("nm", "Miscellaneous"), e(jSONObject.optInt("pri", 6)));
        a10.setDescription(jSONObject2.optString("dscr", null));
        if (jSONObject3.has("grp_id")) {
        }
        if (jSONObject.has("ledc")) {
        }
        a10.enableLights(jSONObject.optInt("led", 1) != 1);
        if (jSONObject.has("vib_pt")) {
            a10.setVibrationPattern(Q);
        }
        a10.enableVibration(jSONObject.optInt("vib", 1) != 1);
        if (jSONObject.has("sound")) {
        }
        a10.setLockscreenVisibility(jSONObject.optInt("vis", 0));
        a10.setShowBadge(jSONObject.optInt("bdg", 1) != 1);
        a10.setBypassDnd(jSONObject.optInt("bdnd", 0) == 1);
        w3.w wVar2 = w3.w.VERBOSE;
        StringBuilder sb22 = new StringBuilder();
        sb22.append("Creating notification channel with channel:\n");
        notificationChannel = a10.toString();
        sb22.append(notificationChannel);
        w3.g1(wVar2, sb22.toString());
        notificationManager.createNotificationChannel(a10);
        return str;
    }

    private static String b(NotificationManager notificationManager) {
        NotificationChannel a10 = y3.o1.a(CommonNotificationBuilder.FCM_FALLBACK_NOTIFICATION_CHANNEL, "Miscellaneous", 3);
        a10.enableLights(true);
        a10.enableVibration(true);
        notificationManager.createNotificationChannel(a10);
        return CommonNotificationBuilder.FCM_FALLBACK_NOTIFICATION_CHANNEL;
    }

    static String c(k2 k2Var) {
        NotificationChannel notificationChannel;
        if (Build.VERSION.SDK_INT < 26) {
            return CommonNotificationBuilder.FCM_FALLBACK_NOTIFICATION_CHANNEL;
        }
        Context d10 = k2Var.d();
        JSONObject e10 = k2Var.e();
        NotificationManager i10 = g4.i(d10);
        if (k2Var.n()) {
            return d(i10);
        }
        if (e10.has("oth_chnl")) {
            String optString = e10.optString("oth_chnl");
            notificationChannel = i10.getNotificationChannel(optString);
            if (notificationChannel != null) {
                return optString;
            }
        }
        if (!e10.has("chnl")) {
            return b(i10);
        }
        try {
            return a(d10, i10, e10);
        } catch (JSONException e11) {
            w3.b(w3.w.ERROR, "Could not create notification channel due to JSON payload error!", e11);
            return CommonNotificationBuilder.FCM_FALLBACK_NOTIFICATION_CHANNEL;
        }
    }

    private static String d(NotificationManager notificationManager) {
        notificationManager.createNotificationChannel(y3.o1.a("restored_OS_notifications", "Restored", 2));
        return "restored_OS_notifications";
    }

    private static int e(int i10) {
        if (i10 > 9) {
            return 5;
        }
        if (i10 > 7) {
            return 4;
        }
        if (i10 > 5) {
            return 3;
        }
        if (i10 > 3) {
            return 2;
        }
        return i10 > 1 ? 1 : 0;
    }

    static void f(Context context, JSONArray jSONArray) {
        String id2;
        if (Build.VERSION.SDK_INT < 26 || jSONArray == null || jSONArray.length() == 0) {
            return;
        }
        NotificationManager i10 = g4.i(context);
        HashSet hashSet = new HashSet();
        int length = jSONArray.length();
        for (int i11 = 0; i11 < length; i11++) {
            try {
                hashSet.add(a(context, i10, jSONArray.getJSONObject(i11)));
            } catch (JSONException e10) {
                w3.b(w3.w.ERROR, "Could not create notification channel due to JSON payload error!", e10);
            }
        }
        if (hashSet.isEmpty()) {
            return;
        }
        List arrayList = new ArrayList();
        try {
            arrayList = i10.getNotificationChannels();
        } catch (NullPointerException e11) {
            w3.g1(w3.w.ERROR, "Error when trying to delete notification channel: " + e11.getMessage());
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            id2 = p0.a(it.next()).getId();
            if (id2.startsWith("OS_") && !hashSet.contains(id2)) {
                i10.deleteNotificationChannel(id2);
            }
        }
    }
}
