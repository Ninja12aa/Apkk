package com.onesignal;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.onesignal.OneSignal;
import com.onesignal.language.LanguageContext;
import com.onesignal.outcomes.OSOutcomeConstants;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class NotificationChannelManager {
    private static final String CHANNEL_PREFIX = "OS_";
    private static final String DEFAULT_CHANNEL_ID = "fcm_fallback_notification_channel";
    private static final String RESTORE_CHANNEL_ID = "restored_OS_notifications";
    private static final Pattern hexPattern = Pattern.compile("^([A-Fa-f0-9]{8})$");

    NotificationChannelManager() {
    }

    /* JADX WARN: Can't wrap try/catch for region: R(27:1|(1:3)(1:64)|4|(1:6)|7|(2:9|(21:11|12|(1:14)|15|(4:17|(1:19)|20|21)|25|(1:27)(1:62)|28|(1:32)|33|(1:35)(1:61)|36|(2:38|(1:40)(2:41|(1:45)))|46|(1:48)(1:60)|49|(1:51)|52|53|54|55))|63|12|(0)|15|(0)|25|(0)(0)|28|(2:30|32)|33|(0)(0)|36|(0)|46|(0)(0)|49|(0)|52|53|54|55) */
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
    @RequiresApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String createChannel(Context context, NotificationManager notificationManager, JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        NotificationChannel a7;
        boolean z6;
        boolean z7;
        boolean z8;
        long[] parseVibrationPattern;
        Object opt = jSONObject.opt("chnl");
        if (opt instanceof String) {
            jSONObject2 = new JSONObject((String) opt);
        } else {
            jSONObject2 = (JSONObject) opt;
        }
        String str = DEFAULT_CHANNEL_ID;
        String optString = jSONObject2.optString(OSOutcomeConstants.OUTCOME_ID, DEFAULT_CHANNEL_ID);
        if (!optString.equals("miscellaneous")) {
            str = optString;
        }
        if (jSONObject2.has("langs")) {
            JSONObject jSONObject4 = jSONObject2.getJSONObject("langs");
            String language = LanguageContext.getInstance().getLanguage();
            if (jSONObject4.has(language)) {
                jSONObject3 = jSONObject4.optJSONObject(language);
                a7 = p1.c.a(str, jSONObject3.optString("nm", "Miscellaneous"), priorityToImportance(jSONObject.optInt("pri", 6)));
                a7.setDescription(jSONObject3.optString("dscr", null));
                if (jSONObject2.has("grp_id")) {
                    String optString2 = jSONObject2.optString("grp_id");
                    notificationManager.createNotificationChannelGroup(b.a(optString2, jSONObject3.optString("grp_nm")));
                    a7.setGroup(optString2);
                }
                if (jSONObject.has("ledc")) {
                    String optString3 = jSONObject.optString("ledc");
                    if (!hexPattern.matcher(optString3).matches()) {
                        OneSignal.Log(OneSignal.LOG_LEVEL.WARN, "OneSignal LED Color Settings: ARGB Hex value incorrect format (E.g: FF9900FF)");
                        optString3 = "FFFFFFFF";
                    }
                    try {
                        a7.setLightColor(new BigInteger(optString3, 16).intValue());
                    } catch (Throwable th) {
                        OneSignal.Log(OneSignal.LOG_LEVEL.ERROR, "Couldn't convert ARGB Hex value to BigInteger:", th);
                    }
                }
                boolean z9 = true;
                if (jSONObject.optInt("led", 1) != 1) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                a7.enableLights(z6);
                if (jSONObject.has("vib_pt") && (parseVibrationPattern = OSUtils.parseVibrationPattern(jSONObject)) != null) {
                    a7.setVibrationPattern(parseVibrationPattern);
                }
                if (jSONObject.optInt("vib", 1) != 1) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                a7.enableVibration(z7);
                if (jSONObject.has("sound")) {
                    String optString4 = jSONObject.optString("sound", null);
                    Uri soundUri = OSUtils.getSoundUri(context, optString4);
                    if (soundUri != null) {
                        a7.setSound(soundUri, null);
                    } else if ("null".equals(optString4) || "nil".equals(optString4)) {
                        a7.setSound(null, null);
                    }
                }
                a7.setLockscreenVisibility(jSONObject.optInt("vis", 0));
                if (jSONObject.optInt("bdg", 1) != 1) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                a7.setShowBadge(z8);
                if (jSONObject.optInt("bdnd", 0) != 1) {
                    z9 = false;
                }
                a7.setBypassDnd(z9);
                OneSignal.onesignalLog(OneSignal.LOG_LEVEL.VERBOSE, "Creating notification channel with channel:\n" + a7.toString());
                notificationManager.createNotificationChannel(a7);
                return str;
            }
        }
        jSONObject3 = jSONObject2;
        a7 = p1.c.a(str, jSONObject3.optString("nm", "Miscellaneous"), priorityToImportance(jSONObject.optInt("pri", 6)));
        a7.setDescription(jSONObject3.optString("dscr", null));
        if (jSONObject2.has("grp_id")) {
        }
        if (jSONObject.has("ledc")) {
        }
        boolean z92 = true;
        if (jSONObject.optInt("led", 1) != 1) {
        }
        a7.enableLights(z6);
        if (jSONObject.has("vib_pt")) {
            a7.setVibrationPattern(parseVibrationPattern);
        }
        if (jSONObject.optInt("vib", 1) != 1) {
        }
        a7.enableVibration(z7);
        if (jSONObject.has("sound")) {
        }
        a7.setLockscreenVisibility(jSONObject.optInt("vis", 0));
        if (jSONObject.optInt("bdg", 1) != 1) {
        }
        a7.setShowBadge(z8);
        if (jSONObject.optInt("bdnd", 0) != 1) {
        }
        a7.setBypassDnd(z92);
        OneSignal.onesignalLog(OneSignal.LOG_LEVEL.VERBOSE, "Creating notification channel with channel:\n" + a7.toString());
        notificationManager.createNotificationChannel(a7);
        return str;
    }

    @RequiresApi
    private static String createDefaultChannel(NotificationManager notificationManager) {
        NotificationChannel a7 = p1.c.a(DEFAULT_CHANNEL_ID, "Miscellaneous", 3);
        a7.enableLights(true);
        a7.enableVibration(true);
        notificationManager.createNotificationChannel(a7);
        return DEFAULT_CHANNEL_ID;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String createNotificationChannel(OSNotificationGenerationJob oSNotificationGenerationJob) {
        if (Build.VERSION.SDK_INT < 26) {
            return DEFAULT_CHANNEL_ID;
        }
        Context context = oSNotificationGenerationJob.getContext();
        JSONObject jsonPayload = oSNotificationGenerationJob.getJsonPayload();
        NotificationManager notificationManager = OneSignalNotificationManager.getNotificationManager(context);
        if (oSNotificationGenerationJob.isRestoring()) {
            return createRestoreChannel(notificationManager);
        }
        if (jsonPayload.has("oth_chnl")) {
            String optString = jsonPayload.optString("oth_chnl");
            if (notificationManager.getNotificationChannel(optString) != null) {
                return optString;
            }
        }
        if (!jsonPayload.has("chnl")) {
            return createDefaultChannel(notificationManager);
        }
        try {
            return createChannel(context, notificationManager, jsonPayload);
        } catch (JSONException e6) {
            OneSignal.Log(OneSignal.LOG_LEVEL.ERROR, "Could not create notification channel due to JSON payload error!", e6);
            return DEFAULT_CHANNEL_ID;
        }
    }

    @RequiresApi
    private static String createRestoreChannel(NotificationManager notificationManager) {
        notificationManager.createNotificationChannel(p1.c.a(RESTORE_CHANNEL_ID, "Restored", 2));
        return RESTORE_CHANNEL_ID;
    }

    private static int priorityToImportance(int i6) {
        if (i6 > 9) {
            return 5;
        }
        if (i6 > 7) {
            return 4;
        }
        if (i6 > 5) {
            return 3;
        }
        if (i6 > 3) {
            return 2;
        }
        if (i6 > 1) {
            return 1;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void processChannelList(@NonNull Context context, @Nullable JSONArray jSONArray) {
        if (Build.VERSION.SDK_INT >= 26 && jSONArray != null && jSONArray.length() != 0) {
            NotificationManager notificationManager = OneSignalNotificationManager.getNotificationManager(context);
            HashSet hashSet = new HashSet();
            int length = jSONArray.length();
            for (int i6 = 0; i6 < length; i6++) {
                try {
                    hashSet.add(createChannel(context, notificationManager, jSONArray.getJSONObject(i6)));
                } catch (JSONException e6) {
                    OneSignal.Log(OneSignal.LOG_LEVEL.ERROR, "Could not create notification channel due to JSON payload error!", e6);
                }
            }
            if (!hashSet.isEmpty()) {
                List<NotificationChannel> arrayList = new ArrayList<>();
                try {
                    arrayList = notificationManager.getNotificationChannels();
                } catch (NullPointerException e7) {
                    OneSignal.onesignalLog(OneSignal.LOG_LEVEL.ERROR, "Error when trying to delete notification channel: " + e7.getMessage());
                }
                Iterator<NotificationChannel> it = arrayList.iterator();
                while (it.hasNext()) {
                    String id = c.a(it.next()).getId();
                    if (id.startsWith(CHANNEL_PREFIX) && !hashSet.contains(id)) {
                        notificationManager.deleteNotificationChannel(id);
                    }
                }
            }
        }
    }
}
