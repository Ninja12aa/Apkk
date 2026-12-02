package com.onesignal;

import android.R;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.service.notification.StatusBarNotification;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.widget.RemoteViews;
import androidx.annotation.RequiresApi;
import androidx.annotation.WorkerThread;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.onesignal.AndroidSupportV4Compat;
import com.onesignal.OSThrowable;
import com.onesignal.OneSignal;
import com.onesignal.OneSignalDbContract;
import com.onesignal.outcomes.OSOutcomeConstants;
import java.lang.reflect.Field;
import java.math.BigInteger;
import java.net.URL;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class GenerateNotification {
    public static final String BUNDLE_KEY_ACTION_ID = "actionId";
    public static final String BUNDLE_KEY_ANDROID_NOTIFICATION_ID = "androidNotificationId";
    public static final String BUNDLE_KEY_ONESIGNAL_DATA = "onesignalData";
    public static final String OS_SHOW_NOTIFICATION_THREAD = "OS_SHOW_NOTIFICATION_THREAD";
    private static Resources contextResources;
    private static Context currentContext;
    private static Integer groupAlertBehavior;
    private static String packageName;
    private static Class<?> notificationOpenedClass = NotificationOpenedReceiver.class;
    private static Class<?> notificationDismissedClass = NotificationDismissReceiver.class;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class OneSignalNotificationBuilder {
        NotificationCompat.d compatBuilder;
        boolean hasLargeIcon;

        private OneSignalNotificationBuilder() {
        }
    }

    GenerateNotification() {
    }

    private static void addAlertButtons(Context context, JSONObject jSONObject, List<String> list, List<String> list2) {
        try {
            addCustomAlertButtons(jSONObject, list, list2);
        } catch (Throwable th) {
            OneSignal.Log(OneSignal.LOG_LEVEL.ERROR, "Failed to parse JSON for custom buttons for alert dialog.", th);
        }
        if (list.size() == 0 || list.size() < 3) {
            list.add(OSUtils.getResourceString(context, "onesignal_in_app_alert_ok_button_text", "Ok"));
            list2.add("__DEFAULT__");
        }
    }

    private static void addBackgroundImage(JSONObject jSONObject, NotificationCompat.d dVar) {
        Bitmap bitmap;
        JSONObject jSONObject2;
        String str;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 31) {
            OneSignal.Log(OneSignal.LOG_LEVEL.VERBOSE, "Cannot use background images in notifications for device on version: " + i6);
            return;
        }
        String optString = jSONObject.optString("bg_img", null);
        if (optString != null) {
            jSONObject2 = new JSONObject(optString);
            bitmap = getBitmap(jSONObject2.optString("img", null));
        } else {
            bitmap = null;
            jSONObject2 = null;
        }
        if (bitmap == null) {
            bitmap = getBitmapFromAssetsOrResourceName("onesignal_bgimage_default_image");
        }
        if (bitmap != null) {
            RemoteViews remoteViews = new RemoteViews(currentContext.getPackageName(), R.layout.onesignal_bgimage_notif_layout);
            int i7 = R.id.os_bgimage_notif_title;
            remoteViews.setTextViewText(i7, getTitle(jSONObject));
            int i8 = R.id.os_bgimage_notif_body;
            remoteViews.setTextViewText(i8, jSONObject.optString("alert"));
            setTextColor(remoteViews, jSONObject2, i7, "tc", "onesignal_bgimage_notif_title_color");
            setTextColor(remoteViews, jSONObject2, i8, "bc", "onesignal_bgimage_notif_body_color");
            if (jSONObject2 != null && jSONObject2.has("img_align")) {
                str = jSONObject2.getString("img_align");
            } else {
                int identifier = contextResources.getIdentifier("onesignal_bgimage_notif_image_align", "string", packageName);
                if (identifier != 0) {
                    str = contextResources.getString(identifier);
                } else {
                    str = null;
                }
            }
            if ("right".equals(str)) {
                remoteViews.setViewPadding(R.id.os_bgimage_notif_bgimage_align_layout, -5000, 0, 0, 0);
                int i9 = R.id.os_bgimage_notif_bgimage_right_aligned;
                remoteViews.setImageViewBitmap(i9, bitmap);
                remoteViews.setViewVisibility(i9, 0);
                remoteViews.setViewVisibility(R.id.os_bgimage_notif_bgimage, 2);
            } else {
                remoteViews.setImageViewBitmap(R.id.os_bgimage_notif_bgimage, bitmap);
            }
            dVar.j(remoteViews);
            dVar.C(null);
        }
    }

    private static void addCustomAlertButtons(JSONObject jSONObject, List<String> list, List<String> list2) {
        JSONObject jSONObject2 = new JSONObject(jSONObject.optString("custom"));
        if (jSONObject2.has(NotificationBundleProcessor.PUSH_ADDITIONAL_DATA_KEY)) {
            JSONObject jSONObject3 = jSONObject2.getJSONObject(NotificationBundleProcessor.PUSH_ADDITIONAL_DATA_KEY);
            if (jSONObject3.has("actionButtons")) {
                JSONArray optJSONArray = jSONObject3.optJSONArray("actionButtons");
                for (int i6 = 0; i6 < optJSONArray.length(); i6++) {
                    JSONObject jSONObject4 = optJSONArray.getJSONObject(i6);
                    list.add(jSONObject4.optString("text"));
                    list2.add(jSONObject4.optString(OSOutcomeConstants.OUTCOME_ID));
                }
            }
        }
    }

    private static void addNotificationActionButtons(JSONObject jSONObject, IntentGeneratorForAttachingToNotifications intentGeneratorForAttachingToNotifications, NotificationCompat.d dVar, int i6, String str) {
        int i7;
        try {
            JSONObject jSONObject2 = new JSONObject(jSONObject.optString("custom"));
            if (jSONObject2.has(NotificationBundleProcessor.PUSH_ADDITIONAL_DATA_KEY)) {
                JSONObject jSONObject3 = jSONObject2.getJSONObject(NotificationBundleProcessor.PUSH_ADDITIONAL_DATA_KEY);
                if (jSONObject3.has("actionButtons")) {
                    JSONArray jSONArray = jSONObject3.getJSONArray("actionButtons");
                    for (int i8 = 0; i8 < jSONArray.length(); i8++) {
                        JSONObject optJSONObject = jSONArray.optJSONObject(i8);
                        JSONObject jSONObject4 = new JSONObject(jSONObject.toString());
                        Intent newBaseIntent = intentGeneratorForAttachingToNotifications.getNewBaseIntent(i6);
                        newBaseIntent.setAction("" + i8);
                        newBaseIntent.putExtra("action_button", true);
                        jSONObject4.put(BUNDLE_KEY_ACTION_ID, optJSONObject.optString(OSOutcomeConstants.OUTCOME_ID));
                        newBaseIntent.putExtra(BUNDLE_KEY_ONESIGNAL_DATA, jSONObject4.toString());
                        if (str != null) {
                            newBaseIntent.putExtra("summary", str);
                        } else if (jSONObject.has("grp")) {
                            newBaseIntent.putExtra("grp", jSONObject.optString("grp"));
                        }
                        PendingIntent newActionPendingIntent = intentGeneratorForAttachingToNotifications.getNewActionPendingIntent(i6, newBaseIntent);
                        if (optJSONObject.has("icon")) {
                            i7 = getResourceIcon(optJSONObject.optString("icon"));
                        } else {
                            i7 = 0;
                        }
                        dVar.a(i7, optJSONObject.optString("text"), newActionPendingIntent);
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private static void addXiaomiSettings(OneSignalNotificationBuilder oneSignalNotificationBuilder, Notification notification) {
        if (oneSignalNotificationBuilder.hasLargeIcon) {
            try {
                Object newInstance = Class.forName("android.app.MiuiNotification").newInstance();
                Field declaredField = newInstance.getClass().getDeclaredField("customizedIcon");
                declaredField.setAccessible(true);
                declaredField.set(newInstance, Boolean.TRUE);
                Field field = notification.getClass().getField("extraNotification");
                field.setAccessible(true);
                field.set(notification, newInstance);
            } catch (Throwable unused) {
            }
        }
    }

    private static void applyNotificationExtender(OSNotificationGenerationJob oSNotificationGenerationJob, NotificationCompat.d dVar) {
        if (oSNotificationGenerationJob.hasExtender()) {
            try {
                Field declaredField = NotificationCompat.d.class.getDeclaredField("R");
                declaredField.setAccessible(true);
                Notification notification = (Notification) declaredField.get(dVar);
                oSNotificationGenerationJob.setOrgFlags(Integer.valueOf(notification.flags));
                oSNotificationGenerationJob.setOrgSound(notification.sound);
                dVar.c(oSNotificationGenerationJob.getNotification().getNotificationExtender());
                Notification notification2 = (Notification) declaredField.get(dVar);
                Field declaredField2 = NotificationCompat.d.class.getDeclaredField("f");
                declaredField2.setAccessible(true);
                CharSequence charSequence = (CharSequence) declaredField2.get(dVar);
                Field declaredField3 = NotificationCompat.d.class.getDeclaredField("e");
                declaredField3.setAccessible(true);
                CharSequence charSequence2 = (CharSequence) declaredField3.get(dVar);
                oSNotificationGenerationJob.setOverriddenBodyFromExtender(charSequence);
                oSNotificationGenerationJob.setOverriddenTitleFromExtender(charSequence2);
                if (!oSNotificationGenerationJob.isRestoring()) {
                    oSNotificationGenerationJob.setOverriddenFlags(Integer.valueOf(notification2.flags));
                    oSNotificationGenerationJob.setOverriddenSound(notification2.sound);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    private static int convertOSToAndroidPriority(int i6) {
        if (i6 > 9) {
            return 2;
        }
        if (i6 > 7) {
            return 1;
        }
        if (i6 > 4) {
            return 0;
        }
        if (i6 > 2) {
            return -1;
        }
        return -2;
    }

    private static Intent createBaseSummaryIntent(int i6, IntentGeneratorForAttachingToNotifications intentGeneratorForAttachingToNotifications, JSONObject jSONObject, String str) {
        return intentGeneratorForAttachingToNotifications.getNewBaseIntent(i6).putExtra(BUNDLE_KEY_ONESIGNAL_DATA, jSONObject.toString()).putExtra("summary", str);
    }

    private static void createGenericPendingIntentsForGroup(NotificationCompat.d dVar, IntentGeneratorForAttachingToNotifications intentGeneratorForAttachingToNotifications, JSONObject jSONObject, String str, int i6) {
        SecureRandom secureRandom = new SecureRandom();
        dVar.k(intentGeneratorForAttachingToNotifications.getNewActionPendingIntent(secureRandom.nextInt(), intentGeneratorForAttachingToNotifications.getNewBaseIntent(i6).putExtra(BUNDLE_KEY_ONESIGNAL_DATA, jSONObject.toString()).putExtra("grp", str)));
        dVar.o(getNewDismissActionPendingIntent(secureRandom.nextInt(), getNewBaseDismissIntent(i6).putExtra("grp", str)));
        dVar.q(str);
        try {
            dVar.r(groupAlertBehavior.intValue());
        } catch (Throwable unused) {
        }
    }

    private static Notification createGenericPendingIntentsForNotif(NotificationCompat.d dVar, IntentGeneratorForAttachingToNotifications intentGeneratorForAttachingToNotifications, JSONObject jSONObject, int i6) {
        SecureRandom secureRandom = new SecureRandom();
        dVar.k(intentGeneratorForAttachingToNotifications.getNewActionPendingIntent(secureRandom.nextInt(), intentGeneratorForAttachingToNotifications.getNewBaseIntent(i6).putExtra(BUNDLE_KEY_ONESIGNAL_DATA, jSONObject.toString())));
        dVar.o(getNewDismissActionPendingIntent(secureRandom.nextInt(), getNewBaseDismissIntent(i6)));
        return dVar.b();
    }

    @RequiresApi
    private static void createGrouplessSummaryNotification(OSNotificationGenerationJob oSNotificationGenerationJob, IntentGeneratorForAttachingToNotifications intentGeneratorForAttachingToNotifications, int i6) {
        JSONObject jsonPayload = oSNotificationGenerationJob.getJsonPayload();
        SecureRandom secureRandom = new SecureRandom();
        String grouplessSummaryKey = OneSignalNotificationManager.getGrouplessSummaryKey();
        String str = i6 + " new messages";
        int grouplessSummaryId = OneSignalNotificationManager.getGrouplessSummaryId();
        createSummaryIdDatabaseEntry(OneSignalDbHelper.getInstance(currentContext), grouplessSummaryKey, grouplessSummaryId);
        PendingIntent newActionPendingIntent = intentGeneratorForAttachingToNotifications.getNewActionPendingIntent(secureRandom.nextInt(), createBaseSummaryIntent(grouplessSummaryId, intentGeneratorForAttachingToNotifications, jsonPayload, grouplessSummaryKey));
        PendingIntent newDismissActionPendingIntent = getNewDismissActionPendingIntent(secureRandom.nextInt(), getNewBaseDismissIntent(0).putExtra("summary", grouplessSummaryKey));
        NotificationCompat.d dVar = getBaseOneSignalNotificationBuilder(oSNotificationGenerationJob).compatBuilder;
        if (oSNotificationGenerationJob.getOverriddenSound() != null) {
            dVar.B(oSNotificationGenerationJob.getOverriddenSound());
        }
        if (oSNotificationGenerationJob.getOverriddenFlags() != null) {
            dVar.n(oSNotificationGenerationJob.getOverriddenFlags().intValue());
        }
        dVar.k(newActionPendingIntent).o(newDismissActionPendingIntent).m(currentContext.getPackageManager().getApplicationLabel(currentContext.getApplicationInfo())).l(str).w(i6).A(getDefaultSmallIconId()).t(getDefaultLargeIcon()).x(true).g(false).q(grouplessSummaryKey).s(true);
        try {
            dVar.r(groupAlertBehavior.intValue());
        } catch (Throwable unused) {
        }
        NotificationCompat.e eVar = new NotificationCompat.e();
        eVar.i(str);
        dVar.C(eVar);
        NotificationManagerCompat.d(currentContext).f(grouplessSummaryId, dVar.b());
    }

    private static Notification createSingleNotificationBeforeSummaryBuilder(OSNotificationGenerationJob oSNotificationGenerationJob, NotificationCompat.d dVar) {
        boolean z6;
        if (Build.VERSION.SDK_INT < 24 && !oSNotificationGenerationJob.isRestoring()) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z6 && oSNotificationGenerationJob.getOverriddenSound() != null && !oSNotificationGenerationJob.getOverriddenSound().equals(oSNotificationGenerationJob.getOrgSound())) {
            dVar.B(null);
        }
        Notification b7 = dVar.b();
        if (z6) {
            dVar.B(oSNotificationGenerationJob.getOverriddenSound());
        }
        return b7;
    }

    private static void createSummaryIdDatabaseEntry(OneSignalDbHelper oneSignalDbHelper, String str, int i6) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(OneSignalDbContract.NotificationTable.COLUMN_NAME_ANDROID_NOTIFICATION_ID, Integer.valueOf(i6));
        contentValues.put(OneSignalDbContract.NotificationTable.COLUMN_NAME_GROUP_ID, str);
        contentValues.put(OneSignalDbContract.NotificationTable.COLUMN_NAME_IS_SUMMARY, (Integer) 1);
        oneSignalDbHelper.insertOrThrow(OneSignalDbContract.NotificationTable.TABLE_NAME, null, contentValues);
    }

    private static void createSummaryNotification(OSNotificationGenerationJob oSNotificationGenerationJob, OneSignalNotificationBuilder oneSignalNotificationBuilder) {
        JSONObject jSONObject;
        ArrayList arrayList;
        Integer num;
        Notification b7;
        CharSequence replace;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6 = OneSignalDbContract.NotificationTable.COLUMN_NAME_MESSAGE;
        String str7 = OneSignalDbContract.NotificationTable.COLUMN_NAME_TITLE;
        String str8 = OneSignalDbContract.NotificationTable.COLUMN_NAME_IS_SUMMARY;
        boolean isRestoring = oSNotificationGenerationJob.isRestoring();
        JSONObject jsonPayload = oSNotificationGenerationJob.getJsonPayload();
        IntentGeneratorForAttachingToNotifications intentGeneratorForAttachingToNotifications = new IntentGeneratorForAttachingToNotifications(currentContext);
        Cursor cursor = null;
        String optString = jsonPayload.optString("grp", null);
        SecureRandom secureRandom = new SecureRandom();
        PendingIntent newDismissActionPendingIntent = getNewDismissActionPendingIntent(secureRandom.nextInt(), getNewBaseDismissIntent(0).putExtra("summary", optString));
        OneSignalDbHelper oneSignalDbHelper = OneSignalDbHelper.getInstance(currentContext);
        try {
            String[] strArr = {OneSignalDbContract.NotificationTable.COLUMN_NAME_ANDROID_NOTIFICATION_ID, OneSignalDbContract.NotificationTable.COLUMN_NAME_FULL_DATA, OneSignalDbContract.NotificationTable.COLUMN_NAME_IS_SUMMARY, OneSignalDbContract.NotificationTable.COLUMN_NAME_TITLE, OneSignalDbContract.NotificationTable.COLUMN_NAME_MESSAGE};
            String str9 = "group_id = ? AND dismissed = 0 AND opened = 0";
            String[] strArr2 = {optString};
            if (!isRestoring) {
                try {
                    str9 = "group_id = ? AND dismissed = 0 AND opened = 0 AND android_notification_id <> " + oSNotificationGenerationJob.getAndroidId();
                } catch (Throwable th) {
                    th = th;
                    cursor = null;
                    if (cursor != null && !cursor.isClosed()) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            try {
                cursor = oneSignalDbHelper.query(OneSignalDbContract.NotificationTable.TABLE_NAME, strArr, str9, strArr2, null, null, "_id DESC");
            } catch (Throwable th2) {
                th = th2;
                cursor = null;
            }
        } catch (Throwable th3) {
            th = th3;
        }
        try {
            String str10 = "";
            if (cursor.moveToFirst()) {
                arrayList = new ArrayList();
                String str11 = null;
                num = null;
                while (true) {
                    String str12 = str8;
                    if (cursor.getInt(cursor.getColumnIndex(str8)) == 1) {
                        num = Integer.valueOf(cursor.getInt(cursor.getColumnIndex(OneSignalDbContract.NotificationTable.COLUMN_NAME_ANDROID_NOTIFICATION_ID)));
                        str3 = str6;
                        str4 = str7;
                    } else {
                        String string = cursor.getString(cursor.getColumnIndex(str7));
                        if (string == null) {
                            str2 = "";
                        } else {
                            str2 = string + " ";
                        }
                        str3 = str6;
                        str4 = str7;
                        SpannableString spannableString = new SpannableString(str2 + cursor.getString(cursor.getColumnIndex(str6)));
                        if (str2.length() > 0) {
                            spannableString.setSpan(new StyleSpan(1), 0, str2.length(), 0);
                        }
                        arrayList.add(spannableString);
                        if (str11 == null) {
                            str11 = cursor.getString(cursor.getColumnIndex(OneSignalDbContract.NotificationTable.COLUMN_NAME_FULL_DATA));
                        }
                    }
                    str5 = str11;
                    if (!cursor.moveToNext()) {
                        break;
                    }
                    str11 = str5;
                    str8 = str12;
                    str6 = str3;
                    str7 = str4;
                }
                if (isRestoring && str5 != null) {
                    try {
                        jSONObject = new JSONObject(str5);
                    } catch (JSONException e6) {
                        e6.printStackTrace();
                    }
                }
                jSONObject = jsonPayload;
            } else {
                jSONObject = jsonPayload;
                arrayList = null;
                num = null;
            }
            if (!cursor.isClosed()) {
                cursor.close();
            }
            if (num == null) {
                int nextInt = secureRandom.nextInt();
                num = Integer.valueOf(nextInt);
                createSummaryIdDatabaseEntry(oneSignalDbHelper, optString, nextInt);
            }
            PendingIntent newActionPendingIntent = intentGeneratorForAttachingToNotifications.getNewActionPendingIntent(secureRandom.nextInt(), createBaseSummaryIntent(num.intValue(), intentGeneratorForAttachingToNotifications, jSONObject, optString));
            if (arrayList != null && ((isRestoring && arrayList.size() > 1) || (!isRestoring && arrayList.size() > 0))) {
                int size = arrayList.size() + (!isRestoring ? 1 : 0);
                String optString2 = jSONObject.optString("grp_msg", null);
                if (optString2 == null) {
                    replace = size + " new messages";
                } else {
                    replace = optString2.replace("$[notif_count]", "" + size);
                }
                NotificationCompat.d dVar = getBaseOneSignalNotificationBuilder(oSNotificationGenerationJob).compatBuilder;
                if (isRestoring) {
                    removeNotifyOptions(dVar);
                } else {
                    if (oSNotificationGenerationJob.getOverriddenSound() != null) {
                        dVar.B(oSNotificationGenerationJob.getOverriddenSound());
                    }
                    if (oSNotificationGenerationJob.getOverriddenFlags() != null) {
                        dVar.n(oSNotificationGenerationJob.getOverriddenFlags().intValue());
                    }
                }
                dVar.k(newActionPendingIntent).o(newDismissActionPendingIntent).m(currentContext.getPackageManager().getApplicationLabel(currentContext.getApplicationInfo())).l(replace).w(size).A(getDefaultSmallIconId()).t(getDefaultLargeIcon()).x(isRestoring).g(false).q(optString).s(true);
                try {
                    dVar.r(groupAlertBehavior.intValue());
                } catch (Throwable unused) {
                }
                if (!isRestoring) {
                    dVar.D(replace);
                }
                NotificationCompat.e eVar = new NotificationCompat.e();
                if (!isRestoring) {
                    if (oSNotificationGenerationJob.getTitle() != null) {
                        str = oSNotificationGenerationJob.getTitle().toString();
                    } else {
                        str = null;
                    }
                    if (str != null) {
                        str10 = str + " ";
                    }
                    SpannableString spannableString2 = new SpannableString(str10 + oSNotificationGenerationJob.getBody().toString());
                    if (str10.length() > 0) {
                        spannableString2.setSpan(new StyleSpan(1), 0, str10.length(), 0);
                    }
                    eVar.h(spannableString2);
                }
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    eVar.h((SpannableString) obj);
                }
                eVar.i(replace);
                dVar.C(eVar);
                b7 = dVar.b();
            } else {
                NotificationCompat.d dVar2 = oneSignalNotificationBuilder.compatBuilder;
                dVar2.f2580b.clear();
                addNotificationActionButtons(jSONObject, intentGeneratorForAttachingToNotifications, dVar2, num.intValue(), optString);
                dVar2.k(newActionPendingIntent).o(newDismissActionPendingIntent).x(isRestoring).g(false).q(optString).s(true);
                try {
                    dVar2.r(groupAlertBehavior.intValue());
                } catch (Throwable unused2) {
                }
                b7 = dVar2.b();
                addXiaomiSettings(oneSignalNotificationBuilder, b7);
            }
            NotificationManagerCompat.d(currentContext).f(num.intValue(), b7);
        } catch (Throwable th4) {
            th = th4;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean displayIAMPreviewNotification(OSNotificationGenerationJob oSNotificationGenerationJob) {
        setStatics(oSNotificationGenerationJob.getContext());
        return showNotification(oSNotificationGenerationJob);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public static boolean displayNotification(OSNotificationGenerationJob oSNotificationGenerationJob) {
        setStatics(oSNotificationGenerationJob.getContext());
        isRunningOnMainThreadCheck();
        initGroupAlertBehavior();
        return showNotification(oSNotificationGenerationJob);
    }

    static BigInteger getAccentColor(JSONObject jSONObject) {
        try {
            if (jSONObject.has("bgac")) {
                return new BigInteger(jSONObject.optString("bgac", null), 16);
            }
        } catch (Throwable unused) {
        }
        try {
            String resourceString = OSUtils.getResourceString(OneSignal.appContext, "onesignal_notification_accent_color", null);
            if (resourceString != null) {
                return new BigInteger(resourceString, 16);
            }
        } catch (Throwable unused2) {
        }
        try {
            String manifestMeta = OSUtils.getManifestMeta(OneSignal.appContext, "com.onesignal.NotificationAccentColor.DEFAULT");
            if (manifestMeta != null) {
                return new BigInteger(manifestMeta, 16);
            }
        } catch (Throwable unused3) {
        }
        return null;
    }

    private static OneSignalNotificationBuilder getBaseOneSignalNotificationBuilder(OSNotificationGenerationJob oSNotificationGenerationJob) {
        NotificationCompat.d dVar;
        int i6;
        JSONObject jsonPayload = oSNotificationGenerationJob.getJsonPayload();
        OneSignalNotificationBuilder oneSignalNotificationBuilder = new OneSignalNotificationBuilder();
        try {
            dVar = new NotificationCompat.d(currentContext, NotificationChannelManager.createNotificationChannel(oSNotificationGenerationJob));
        } catch (Throwable unused) {
            dVar = new NotificationCompat.d(currentContext);
        }
        String optString = jsonPayload.optString("alert", null);
        dVar.g(true).A(getSmallIconId(jsonPayload)).C(new NotificationCompat.b().h(optString)).l(optString).D(optString);
        if (Build.VERSION.SDK_INT < 24 || !jsonPayload.optString(OneSignalDbContract.NotificationTable.COLUMN_NAME_TITLE).equals("")) {
            dVar.m(getTitle(jsonPayload));
        }
        try {
            BigInteger accentColor = getAccentColor(jsonPayload);
            if (accentColor != null) {
                dVar.i(accentColor.intValue());
            }
        } catch (Throwable unused2) {
        }
        try {
            if (jsonPayload.has("vis")) {
                i6 = Integer.parseInt(jsonPayload.optString("vis"));
            } else {
                i6 = 1;
            }
            dVar.F(i6);
        } catch (Throwable unused3) {
        }
        Bitmap largeIcon = getLargeIcon(jsonPayload);
        if (largeIcon != null) {
            oneSignalNotificationBuilder.hasLargeIcon = true;
            dVar.t(largeIcon);
        }
        Bitmap bitmap = getBitmap(jsonPayload.optString("bicon", null));
        if (bitmap != null) {
            dVar.C(new NotificationCompat.a().i(bitmap).j(optString));
        }
        if (oSNotificationGenerationJob.getShownTimeStamp() != null) {
            try {
                dVar.G(oSNotificationGenerationJob.getShownTimeStamp().longValue() * 1000);
            } catch (Throwable unused4) {
            }
        }
        setAlertnessOptions(jsonPayload, dVar);
        oneSignalNotificationBuilder.compatBuilder = dVar;
        return oneSignalNotificationBuilder;
    }

    private static Bitmap getBitmap(String str) {
        if (str == null) {
            return null;
        }
        String trim = str.trim();
        if (!trim.startsWith("http://") && !trim.startsWith("https://")) {
            return getBitmapFromAssetsOrResourceName(str);
        }
        return getBitmapFromURL(trim);
    }

    private static Bitmap getBitmapFromAssetsOrResourceName(String str) {
        Bitmap bitmap;
        try {
            bitmap = BitmapFactory.decodeStream(currentContext.getAssets().open(str));
        } catch (Throwable unused) {
            bitmap = null;
        }
        if (bitmap != null) {
            return bitmap;
        }
        try {
            for (String str2 : Arrays.asList(".png", ".webp", ".jpg", ".gif", ".bmp")) {
                try {
                    bitmap = BitmapFactory.decodeStream(currentContext.getAssets().open(str + str2));
                } catch (Throwable unused2) {
                }
                if (bitmap != null) {
                    return bitmap;
                }
            }
            int resourceIcon = getResourceIcon(str);
            if (resourceIcon != 0) {
                return BitmapFactory.decodeResource(contextResources, resourceIcon);
            }
        } catch (Throwable unused3) {
        }
        return null;
    }

    private static Bitmap getBitmapFromURL(String str) {
        try {
            return BitmapFactory.decodeStream(new URL(str).openConnection().getInputStream());
        } catch (Throwable th) {
            OneSignal.Log(OneSignal.LOG_LEVEL.WARN, "Could not download image!", th);
            return null;
        }
    }

    private static Bitmap getDefaultLargeIcon() {
        return resizeBitmapForLargeIconArea(getBitmapFromAssetsOrResourceName("ic_onesignal_large_icon_default"));
    }

    private static int getDefaultSmallIconId() {
        int drawableId = getDrawableId("ic_stat_onesignal_default");
        if (drawableId != 0) {
            return drawableId;
        }
        int drawableId2 = getDrawableId("corona_statusbar_icon_default");
        if (drawableId2 != 0) {
            return drawableId2;
        }
        int drawableId3 = getDrawableId("ic_os_notification_fallback_white_24dp");
        if (drawableId3 != 0) {
            return drawableId3;
        }
        return android.R.drawable.ic_popup_reminder;
    }

    private static int getDrawableId(String str) {
        return contextResources.getIdentifier(str, "drawable", packageName);
    }

    private static Bitmap getLargeIcon(JSONObject jSONObject) {
        Bitmap bitmap = getBitmap(jSONObject.optString("licon"));
        if (bitmap == null) {
            bitmap = getBitmapFromAssetsOrResourceName("ic_onesignal_large_icon_default");
        }
        if (bitmap == null) {
            return null;
        }
        return resizeBitmapForLargeIconArea(bitmap);
    }

    private static Intent getNewBaseDismissIntent(int i6) {
        return new Intent(currentContext, notificationDismissedClass).putExtra(BUNDLE_KEY_ANDROID_NOTIFICATION_ID, i6).putExtra(OneSignalDbContract.NotificationTable.COLUMN_NAME_DISMISSED, true);
    }

    private static PendingIntent getNewDismissActionPendingIntent(int i6, Intent intent) {
        return PendingIntent.getBroadcast(currentContext, i6, intent, 201326592);
    }

    private static int getResourceIcon(String str) {
        if (str == null) {
            return 0;
        }
        String trim = str.trim();
        if (!OSUtils.isValidResourceName(trim)) {
            return 0;
        }
        int drawableId = getDrawableId(trim);
        if (drawableId != 0) {
            return drawableId;
        }
        try {
            return R.drawable.class.getField(str).getInt(null);
        } catch (Throwable unused) {
            return 0;
        }
    }

    private static int getSmallIconId(JSONObject jSONObject) {
        int resourceIcon = getResourceIcon(jSONObject.optString("sicon", null));
        if (resourceIcon != 0) {
            return resourceIcon;
        }
        return getDefaultSmallIconId();
    }

    private static CharSequence getTitle(JSONObject jSONObject) {
        String optString = jSONObject.optString(OneSignalDbContract.NotificationTable.COLUMN_NAME_TITLE, null);
        if (optString != null) {
            return optString;
        }
        return currentContext.getPackageManager().getApplicationLabel(currentContext.getApplicationInfo());
    }

    private static void initGroupAlertBehavior() {
        if (Build.VERSION.SDK_INT >= 24) {
            groupAlertBehavior = 2;
        } else {
            groupAlertBehavior = 1;
        }
    }

    static void isRunningOnMainThreadCheck() {
        if (!OSUtils.isRunningOnMainThread()) {
        } else {
            throw new OSThrowable.OSMainThreadException("Process for showing a notification should never been done on Main Thread!");
        }
    }

    private static boolean isSoundEnabled(JSONObject jSONObject) {
        String optString = jSONObject.optString("sound", null);
        if (!"null".equals(optString) && !"nil".equals(optString)) {
            return true;
        }
        return false;
    }

    private static void removeNotifyOptions(NotificationCompat.d dVar) {
        dVar.x(true).n(0).B(null).E(null).D(null);
    }

    private static Bitmap resizeBitmapForLargeIconArea(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        try {
            int dimension = (int) contextResources.getDimension(android.R.dimen.notification_large_icon_height);
            int dimension2 = (int) contextResources.getDimension(android.R.dimen.notification_large_icon_width);
            int height = bitmap.getHeight();
            int width = bitmap.getWidth();
            if (width > dimension2 || height > dimension) {
                if (height > width) {
                    dimension2 = (int) (dimension * (width / height));
                } else if (width > height) {
                    dimension = (int) (dimension2 * (height / width));
                }
                return Bitmap.createScaledBitmap(bitmap, dimension2, dimension, true);
            }
            return bitmap;
        } catch (Throwable unused) {
            return bitmap;
        }
    }

    private static Integer safeGetColorFromHex(JSONObject jSONObject, String str) {
        if (jSONObject != null) {
            try {
                if (jSONObject.has(str)) {
                    return Integer.valueOf(new BigInteger(jSONObject.optString(str), 16).intValue());
                }
                return null;
            } catch (Throwable unused) {
                return null;
            }
        }
        return null;
    }

    private static void setAlertnessOptions(JSONObject jSONObject, NotificationCompat.d dVar) {
        int convertOSToAndroidPriority = convertOSToAndroidPriority(jSONObject.optInt("pri", 6));
        dVar.y(convertOSToAndroidPriority);
        if (convertOSToAndroidPriority < 0) {
            return;
        }
        int i6 = 4;
        if (jSONObject.has("ledc") && jSONObject.optInt("led", 1) == 1) {
            try {
                dVar.u(new BigInteger(jSONObject.optString("ledc"), 16).intValue(), 2000, 5000);
                i6 = 0;
            } catch (Throwable unused) {
            }
        }
        if (jSONObject.optInt("vib", 1) == 1) {
            if (jSONObject.has("vib_pt")) {
                long[] parseVibrationPattern = OSUtils.parseVibrationPattern(jSONObject);
                if (parseVibrationPattern != null) {
                    dVar.E(parseVibrationPattern);
                }
            } else {
                i6 |= 2;
            }
        }
        if (isSoundEnabled(jSONObject)) {
            Uri soundUri = OSUtils.getSoundUri(currentContext, jSONObject.optString("sound", null));
            if (soundUri != null) {
                dVar.B(soundUri);
            } else {
                i6 |= 1;
            }
        }
        dVar.n(i6);
    }

    private static void setStatics(Context context) {
        currentContext = context;
        packageName = context.getPackageName();
        contextResources = currentContext.getResources();
    }

    private static void setTextColor(RemoteViews remoteViews, JSONObject jSONObject, int i6, String str, String str2) {
        Integer safeGetColorFromHex = safeGetColorFromHex(jSONObject, str);
        if (safeGetColorFromHex != null) {
            remoteViews.setTextColor(i6, safeGetColorFromHex.intValue());
            return;
        }
        int identifier = contextResources.getIdentifier(str2, "color", packageName);
        if (identifier != 0) {
            remoteViews.setTextColor(i6, AndroidSupportV4Compat.ContextCompat.getColor(currentContext, identifier));
        }
    }

    private static boolean showNotification(OSNotificationGenerationJob oSNotificationGenerationJob) {
        int i6;
        Notification createGenericPendingIntentsForNotif;
        int intValue = oSNotificationGenerationJob.getAndroidId().intValue();
        JSONObject jsonPayload = oSNotificationGenerationJob.getJsonPayload();
        String optString = jsonPayload.optString("grp", null);
        IntentGeneratorForAttachingToNotifications intentGeneratorForAttachingToNotifications = new IntentGeneratorForAttachingToNotifications(currentContext);
        ArrayList<StatusBarNotification> arrayList = new ArrayList<>();
        if (Build.VERSION.SDK_INT >= 24) {
            arrayList = OneSignalNotificationManager.getActiveGrouplessNotifications(currentContext);
            if (optString == null && arrayList.size() >= 3) {
                optString = OneSignalNotificationManager.getGrouplessSummaryKey();
                OneSignalNotificationManager.assignGrouplessNotifications(currentContext, arrayList);
            }
        }
        OneSignalNotificationBuilder baseOneSignalNotificationBuilder = getBaseOneSignalNotificationBuilder(oSNotificationGenerationJob);
        NotificationCompat.d dVar = baseOneSignalNotificationBuilder.compatBuilder;
        addNotificationActionButtons(jsonPayload, intentGeneratorForAttachingToNotifications, dVar, intValue, null);
        try {
            addBackgroundImage(jsonPayload, dVar);
        } catch (Throwable th) {
            OneSignal.Log(OneSignal.LOG_LEVEL.ERROR, "Could not set background notification image!", th);
        }
        applyNotificationExtender(oSNotificationGenerationJob, dVar);
        if (oSNotificationGenerationJob.isRestoring()) {
            removeNotifyOptions(dVar);
        }
        if (optString != null) {
            i6 = 2;
        } else {
            i6 = 1;
        }
        NotificationLimitManager.clearOldestOverLimit(currentContext, i6);
        if (optString != null) {
            createGenericPendingIntentsForGroup(dVar, intentGeneratorForAttachingToNotifications, jsonPayload, optString, intValue);
            createGenericPendingIntentsForNotif = createSingleNotificationBeforeSummaryBuilder(oSNotificationGenerationJob, dVar);
            if (Build.VERSION.SDK_INT >= 24 && optString.equals(OneSignalNotificationManager.getGrouplessSummaryKey())) {
                createGrouplessSummaryNotification(oSNotificationGenerationJob, intentGeneratorForAttachingToNotifications, arrayList.size() + 1);
            } else {
                createSummaryNotification(oSNotificationGenerationJob, baseOneSignalNotificationBuilder);
            }
        } else {
            createGenericPendingIntentsForNotif = createGenericPendingIntentsForNotif(dVar, intentGeneratorForAttachingToNotifications, jsonPayload, intValue);
        }
        addXiaomiSettings(baseOneSignalNotificationBuilder, createGenericPendingIntentsForNotif);
        NotificationManagerCompat.d(currentContext).f(intValue, createGenericPendingIntentsForNotif);
        if (Build.VERSION.SDK_INT < 26) {
            return true;
        }
        return OneSignalNotificationManager.areNotificationsEnabled(currentContext, createGenericPendingIntentsForNotif.getChannelId());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void updateSummaryNotification(OSNotificationGenerationJob oSNotificationGenerationJob) {
        setStatics(oSNotificationGenerationJob.getContext());
        createSummaryNotification(oSNotificationGenerationJob, null);
    }
}
