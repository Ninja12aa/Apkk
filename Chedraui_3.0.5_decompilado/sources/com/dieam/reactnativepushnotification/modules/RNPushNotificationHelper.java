package com.dieam.reactnativepushnotification.modules;

import android.R;
import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.Application;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.media.AudioAttributes;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.core.app.RemoteInput;
import androidx.core.text.HtmlCompat;
import com.adobe.xmp.options.PropertyOptions;
import com.dieam.reactnativepushnotification.modules.RNPushNotificationPicturesAggregator;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.ViewProps;
import com.google.firebase.messaging.Constants;
import com.lwansbrough.RCTCamera.RCTCameraModule;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes.dex */
public class RNPushNotificationHelper {
    private static final long DEFAULT_VIBRATION = 300;
    public static final String PREFERENCES_KEY = "rn_push_notification";
    private RNPushNotificationConfig config;
    private Context context;
    private final SharedPreferences scheduledNotificationsPersistence;

    public RNPushNotificationHelper(Application context) {
        this.context = context;
        this.config = new RNPushNotificationConfig(context);
        this.scheduledNotificationsPersistence = context.getSharedPreferences(PREFERENCES_KEY, 0);
    }

    public Class getMainActivityClass() {
        try {
            return Class.forName(this.context.getPackageManager().getLaunchIntentForPackage(this.context.getPackageName()).getComponent().getClassName());
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    private AlarmManager getAlarmManager() {
        return (AlarmManager) this.context.getSystemService(NotificationCompat.CATEGORY_ALARM);
    }

    public void invokeApp(Bundle bundle) {
        try {
            Intent intent = new Intent(this.context, Class.forName(this.context.getPackageManager().getLaunchIntentForPackage(this.context.getPackageName()).getComponent().getClassName()));
            if (bundle != null) {
                intent.putExtra("notification", bundle);
            }
            intent.addFlags(268435456);
            this.context.startActivity(intent);
        } catch (Exception e) {
            Log.e(RNPushNotification.LOG_TAG, "Class not found", e);
        }
    }

    private PendingIntent toScheduleNotificationIntent(Bundle bundle) {
        try {
            int parseInt = Integer.parseInt(bundle.getString("id"));
            Intent intent = new Intent(this.context, (Class<?>) RNPushNotificationPublisher.class);
            intent.putExtra("notificationId", parseInt);
            intent.putExtras(bundle);
            return PendingIntent.getBroadcast(this.context, parseInt, intent, Build.VERSION.SDK_INT >= 23 ? 201326592 : 134217728);
        } catch (Exception e) {
            Log.e(RNPushNotification.LOG_TAG, "Unable to parse Notification ID", e);
            return null;
        }
    }

    public void sendNotificationScheduled(Bundle bundle) {
        if (getMainActivityClass() == null) {
            Log.e(RNPushNotification.LOG_TAG, "No activity class found for the scheduled notification");
            return;
        }
        if (bundle.getString("message") == null) {
            Log.e(RNPushNotification.LOG_TAG, "No message specified for the scheduled notification");
            return;
        }
        if (bundle.getString("id") == null) {
            Log.e(RNPushNotification.LOG_TAG, "No notification ID specified for the scheduled notification");
            return;
        }
        if (bundle.getDouble("fireDate") == 0.0d) {
            Log.e(RNPushNotification.LOG_TAG, "No date specified for the scheduled notification");
            return;
        }
        RNPushNotificationAttributes rNPushNotificationAttributes = new RNPushNotificationAttributes(bundle);
        String id = rNPushNotificationAttributes.getId();
        Log.d(RNPushNotification.LOG_TAG, "Storing push notification with id " + id);
        SharedPreferences.Editor edit = this.scheduledNotificationsPersistence.edit();
        edit.putString(id, rNPushNotificationAttributes.toJson().toString());
        edit.apply();
        if (!this.scheduledNotificationsPersistence.contains(id)) {
            Log.e(RNPushNotification.LOG_TAG, "Failed to save " + id);
        }
        sendNotificationScheduledCore(bundle);
    }

    public void sendNotificationScheduledCore(Bundle bundle) {
        long j = (long) bundle.getDouble("fireDate");
        boolean z = bundle.getBoolean("allowWhileIdle");
        PendingIntent scheduleNotificationIntent = toScheduleNotificationIntent(bundle);
        if (scheduleNotificationIntent == null) {
            return;
        }
        Log.d(RNPushNotification.LOG_TAG, String.format("Setting a notification with id %s at time %s", bundle.getString("id"), Long.toString(j)));
        if (Build.VERSION.SDK_INT >= 19) {
            if (z && Build.VERSION.SDK_INT >= 23) {
                getAlarmManager().setExactAndAllowWhileIdle(0, j, scheduleNotificationIntent);
                return;
            } else {
                getAlarmManager().setExact(0, j, scheduleNotificationIntent);
                return;
            }
        }
        getAlarmManager().set(0, j, scheduleNotificationIntent);
    }

    public void sendToNotificationCentre(final Bundle bundle) {
        RNPushNotificationPicturesAggregator rNPushNotificationPicturesAggregator = new RNPushNotificationPicturesAggregator(new RNPushNotificationPicturesAggregator.Callback() { // from class: com.dieam.reactnativepushnotification.modules.RNPushNotificationHelper.1
            @Override // com.dieam.reactnativepushnotification.modules.RNPushNotificationPicturesAggregator.Callback
            public void call(Bitmap largeIconImage, Bitmap bigPictureImage, Bitmap bigLargeIconImage) {
                RNPushNotificationHelper.this.sendToNotificationCentreWithPicture(bundle, largeIconImage, bigPictureImage, bigLargeIconImage);
            }
        });
        rNPushNotificationPicturesAggregator.setLargeIconUrl(this.context, bundle.getString("largeIconUrl"));
        rNPushNotificationPicturesAggregator.setBigLargeIconUrl(this.context, bundle.getString("bigLargeIconUrl"));
        rNPushNotificationPicturesAggregator.setBigPictureUrl(this.context, bundle.getString("bigPictureUrl"));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:(68:21|22|(2:26|(2:28|(2:30|(2:32|(1:34)(1:35))(1:266))(1:267)))(1:268)|36|(5:38|39|40|41|(2:43|(4:45|(2:256|(63:50|(2:52|(1:54)(1:55))(1:252)|56|(1:58)|59|(1:61)|62|(1:64)|65|(4:67|(1:69)|70|(1:74))|75|(1:77)|78|79|(1:(1:250)(1:251))(2:83|(1:85)(1:248))|86|(1:90)|91|(3:93|(1:(1:245)(1:246))(2:97|(1:99))|(44:104|(1:106)|107|(1:109)|(2:(1:239)(1:118)|119)(2:240|(1:242)(1:243))|120|(1:122)|123|(26:128|(1:237)|132|(1:236)|136|(2:138|(1:140)(2:141|(1:143)))|144|(1:146)(1:235)|147|(5:227|(1:229)(1:234)|230|(1:232)|233)|151|(4:153|(1:155)|156|(1:160))|161|(1:165)|166|167|168|(1:170)(1:219)|171|(3:173|(10:176|177|178|(1:180)|181|(1:183)(1:198)|184|(2:186|(2:188|189)(1:191))(2:192|(2:194|195)(2:196|197))|190|174)|203)|204|(1:206)|207|(2:214|(1:216)(1:217))|211|213)|238|(1:130)|237|132|(1:134)|236|136|(0)|144|(0)(0)|147|(1:149)|227|(0)(0)|230|(0)|233|151|(0)|161|(2:163|165)|166|167|168|(0)(0)|171|(0)|204|(0)|207|(1:209)|214|(0)(0)|211|213))|247|(0)|107|(0)|(0)(0)|120|(0)|123|(36:125|128|(0)|237|132|(0)|236|136|(0)|144|(0)(0)|147|(0)|227|(0)(0)|230|(0)|233|151|(0)|161|(0)|166|167|168|(0)(0)|171|(0)|204|(0)|207|(0)|214|(0)(0)|211|213)|238|(0)|237|132|(0)|236|136|(0)|144|(0)(0)|147|(0)|227|(0)(0)|230|(0)|233|151|(0)|161|(0)|166|167|168|(0)(0)|171|(0)|204|(0)|207|(0)|214|(0)(0)|211|213))|48|(0))(4:257|(2:259|(0))|48|(0)))(4:260|(2:262|(0))|48|(0)))(1:265)|253|56|(0)|59|(0)|62|(0)|65|(0)|75|(0)|78|79|(1:81)|(0)(0)|86|(2:88|90)|91|(0)|247|(0)|107|(0)|(0)(0)|120|(0)|123|(0)|238|(0)|237|132|(0)|236|136|(0)|144|(0)(0)|147|(0)|227|(0)(0)|230|(0)|233|151|(0)|161|(0)|166|167|168|(0)(0)|171|(0)|204|(0)|207|(0)|214|(0)(0)|211|213)|167|168|(0)(0)|171|(0)|204|(0)|207|(0)|214|(0)(0)|211|213) */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x03e2, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x03e5, code lost:
    
        r10 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x03e7, code lost:
    
        android.util.Log.e(r10, "Exception while converting actions to JSON object.", r0);
        r9 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0223 A[Catch: Exception -> 0x0502, TryCatch #4 {Exception -> 0x0502, blocks: (B:41:0x00dc, B:56:0x0123, B:58:0x012b, B:59:0x0131, B:61:0x016c, B:62:0x0176, B:64:0x017c, B:65:0x0180, B:67:0x0186, B:69:0x018e, B:70:0x0191, B:72:0x0197, B:74:0x019d, B:75:0x01a4, B:77:0x01ac, B:78:0x01b3, B:81:0x01bf, B:83:0x01c5, B:85:0x01cb, B:88:0x01e1, B:91:0x01ea, B:93:0x01ef, B:95:0x01f7, B:97:0x01fd, B:99:0x0203, B:102:0x0214, B:104:0x021a, B:106:0x0223, B:107:0x0226, B:109:0x0235, B:112:0x023c, B:114:0x0244, B:116:0x024a, B:118:0x0250, B:119:0x0257, B:120:0x028d, B:122:0x02b6, B:123:0x02bb, B:125:0x02c2, B:130:0x02da, B:132:0x02e3, B:134:0x02eb, B:136:0x02f8, B:138:0x02fe, B:140:0x0311, B:143:0x031c, B:144:0x031f, B:147:0x0330, B:149:0x0342, B:151:0x0370, B:153:0x0376, B:155:0x037e, B:156:0x0381, B:158:0x038e, B:160:0x0396, B:161:0x039d, B:163:0x03aa, B:165:0x03b2, B:166:0x03b9, B:168:0x03c9, B:170:0x03d1, B:227:0x034a, B:229:0x0352, B:233:0x0362, B:236:0x02f1, B:237:0x02e0, B:238:0x02cb, B:240:0x026d, B:242:0x0275, B:243:0x027f, B:245:0x020a, B:250:0x01d5, B:254:0x00f2, B:257:0x00fc, B:260:0x0106), top: B:40:0x00dc }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0235 A[Catch: Exception -> 0x0502, TryCatch #4 {Exception -> 0x0502, blocks: (B:41:0x00dc, B:56:0x0123, B:58:0x012b, B:59:0x0131, B:61:0x016c, B:62:0x0176, B:64:0x017c, B:65:0x0180, B:67:0x0186, B:69:0x018e, B:70:0x0191, B:72:0x0197, B:74:0x019d, B:75:0x01a4, B:77:0x01ac, B:78:0x01b3, B:81:0x01bf, B:83:0x01c5, B:85:0x01cb, B:88:0x01e1, B:91:0x01ea, B:93:0x01ef, B:95:0x01f7, B:97:0x01fd, B:99:0x0203, B:102:0x0214, B:104:0x021a, B:106:0x0223, B:107:0x0226, B:109:0x0235, B:112:0x023c, B:114:0x0244, B:116:0x024a, B:118:0x0250, B:119:0x0257, B:120:0x028d, B:122:0x02b6, B:123:0x02bb, B:125:0x02c2, B:130:0x02da, B:132:0x02e3, B:134:0x02eb, B:136:0x02f8, B:138:0x02fe, B:140:0x0311, B:143:0x031c, B:144:0x031f, B:147:0x0330, B:149:0x0342, B:151:0x0370, B:153:0x0376, B:155:0x037e, B:156:0x0381, B:158:0x038e, B:160:0x0396, B:161:0x039d, B:163:0x03aa, B:165:0x03b2, B:166:0x03b9, B:168:0x03c9, B:170:0x03d1, B:227:0x034a, B:229:0x0352, B:233:0x0362, B:236:0x02f1, B:237:0x02e0, B:238:0x02cb, B:240:0x026d, B:242:0x0275, B:243:0x027f, B:245:0x020a, B:250:0x01d5, B:254:0x00f2, B:257:0x00fc, B:260:0x0106), top: B:40:0x00dc }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02b6 A[Catch: Exception -> 0x0502, TryCatch #4 {Exception -> 0x0502, blocks: (B:41:0x00dc, B:56:0x0123, B:58:0x012b, B:59:0x0131, B:61:0x016c, B:62:0x0176, B:64:0x017c, B:65:0x0180, B:67:0x0186, B:69:0x018e, B:70:0x0191, B:72:0x0197, B:74:0x019d, B:75:0x01a4, B:77:0x01ac, B:78:0x01b3, B:81:0x01bf, B:83:0x01c5, B:85:0x01cb, B:88:0x01e1, B:91:0x01ea, B:93:0x01ef, B:95:0x01f7, B:97:0x01fd, B:99:0x0203, B:102:0x0214, B:104:0x021a, B:106:0x0223, B:107:0x0226, B:109:0x0235, B:112:0x023c, B:114:0x0244, B:116:0x024a, B:118:0x0250, B:119:0x0257, B:120:0x028d, B:122:0x02b6, B:123:0x02bb, B:125:0x02c2, B:130:0x02da, B:132:0x02e3, B:134:0x02eb, B:136:0x02f8, B:138:0x02fe, B:140:0x0311, B:143:0x031c, B:144:0x031f, B:147:0x0330, B:149:0x0342, B:151:0x0370, B:153:0x0376, B:155:0x037e, B:156:0x0381, B:158:0x038e, B:160:0x0396, B:161:0x039d, B:163:0x03aa, B:165:0x03b2, B:166:0x03b9, B:168:0x03c9, B:170:0x03d1, B:227:0x034a, B:229:0x0352, B:233:0x0362, B:236:0x02f1, B:237:0x02e0, B:238:0x02cb, B:240:0x026d, B:242:0x0275, B:243:0x027f, B:245:0x020a, B:250:0x01d5, B:254:0x00f2, B:257:0x00fc, B:260:0x0106), top: B:40:0x00dc }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02c2 A[Catch: Exception -> 0x0502, TryCatch #4 {Exception -> 0x0502, blocks: (B:41:0x00dc, B:56:0x0123, B:58:0x012b, B:59:0x0131, B:61:0x016c, B:62:0x0176, B:64:0x017c, B:65:0x0180, B:67:0x0186, B:69:0x018e, B:70:0x0191, B:72:0x0197, B:74:0x019d, B:75:0x01a4, B:77:0x01ac, B:78:0x01b3, B:81:0x01bf, B:83:0x01c5, B:85:0x01cb, B:88:0x01e1, B:91:0x01ea, B:93:0x01ef, B:95:0x01f7, B:97:0x01fd, B:99:0x0203, B:102:0x0214, B:104:0x021a, B:106:0x0223, B:107:0x0226, B:109:0x0235, B:112:0x023c, B:114:0x0244, B:116:0x024a, B:118:0x0250, B:119:0x0257, B:120:0x028d, B:122:0x02b6, B:123:0x02bb, B:125:0x02c2, B:130:0x02da, B:132:0x02e3, B:134:0x02eb, B:136:0x02f8, B:138:0x02fe, B:140:0x0311, B:143:0x031c, B:144:0x031f, B:147:0x0330, B:149:0x0342, B:151:0x0370, B:153:0x0376, B:155:0x037e, B:156:0x0381, B:158:0x038e, B:160:0x0396, B:161:0x039d, B:163:0x03aa, B:165:0x03b2, B:166:0x03b9, B:168:0x03c9, B:170:0x03d1, B:227:0x034a, B:229:0x0352, B:233:0x0362, B:236:0x02f1, B:237:0x02e0, B:238:0x02cb, B:240:0x026d, B:242:0x0275, B:243:0x027f, B:245:0x020a, B:250:0x01d5, B:254:0x00f2, B:257:0x00fc, B:260:0x0106), top: B:40:0x00dc }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02da A[Catch: Exception -> 0x0502, TryCatch #4 {Exception -> 0x0502, blocks: (B:41:0x00dc, B:56:0x0123, B:58:0x012b, B:59:0x0131, B:61:0x016c, B:62:0x0176, B:64:0x017c, B:65:0x0180, B:67:0x0186, B:69:0x018e, B:70:0x0191, B:72:0x0197, B:74:0x019d, B:75:0x01a4, B:77:0x01ac, B:78:0x01b3, B:81:0x01bf, B:83:0x01c5, B:85:0x01cb, B:88:0x01e1, B:91:0x01ea, B:93:0x01ef, B:95:0x01f7, B:97:0x01fd, B:99:0x0203, B:102:0x0214, B:104:0x021a, B:106:0x0223, B:107:0x0226, B:109:0x0235, B:112:0x023c, B:114:0x0244, B:116:0x024a, B:118:0x0250, B:119:0x0257, B:120:0x028d, B:122:0x02b6, B:123:0x02bb, B:125:0x02c2, B:130:0x02da, B:132:0x02e3, B:134:0x02eb, B:136:0x02f8, B:138:0x02fe, B:140:0x0311, B:143:0x031c, B:144:0x031f, B:147:0x0330, B:149:0x0342, B:151:0x0370, B:153:0x0376, B:155:0x037e, B:156:0x0381, B:158:0x038e, B:160:0x0396, B:161:0x039d, B:163:0x03aa, B:165:0x03b2, B:166:0x03b9, B:168:0x03c9, B:170:0x03d1, B:227:0x034a, B:229:0x0352, B:233:0x0362, B:236:0x02f1, B:237:0x02e0, B:238:0x02cb, B:240:0x026d, B:242:0x0275, B:243:0x027f, B:245:0x020a, B:250:0x01d5, B:254:0x00f2, B:257:0x00fc, B:260:0x0106), top: B:40:0x00dc }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02eb A[Catch: Exception -> 0x0502, TryCatch #4 {Exception -> 0x0502, blocks: (B:41:0x00dc, B:56:0x0123, B:58:0x012b, B:59:0x0131, B:61:0x016c, B:62:0x0176, B:64:0x017c, B:65:0x0180, B:67:0x0186, B:69:0x018e, B:70:0x0191, B:72:0x0197, B:74:0x019d, B:75:0x01a4, B:77:0x01ac, B:78:0x01b3, B:81:0x01bf, B:83:0x01c5, B:85:0x01cb, B:88:0x01e1, B:91:0x01ea, B:93:0x01ef, B:95:0x01f7, B:97:0x01fd, B:99:0x0203, B:102:0x0214, B:104:0x021a, B:106:0x0223, B:107:0x0226, B:109:0x0235, B:112:0x023c, B:114:0x0244, B:116:0x024a, B:118:0x0250, B:119:0x0257, B:120:0x028d, B:122:0x02b6, B:123:0x02bb, B:125:0x02c2, B:130:0x02da, B:132:0x02e3, B:134:0x02eb, B:136:0x02f8, B:138:0x02fe, B:140:0x0311, B:143:0x031c, B:144:0x031f, B:147:0x0330, B:149:0x0342, B:151:0x0370, B:153:0x0376, B:155:0x037e, B:156:0x0381, B:158:0x038e, B:160:0x0396, B:161:0x039d, B:163:0x03aa, B:165:0x03b2, B:166:0x03b9, B:168:0x03c9, B:170:0x03d1, B:227:0x034a, B:229:0x0352, B:233:0x0362, B:236:0x02f1, B:237:0x02e0, B:238:0x02cb, B:240:0x026d, B:242:0x0275, B:243:0x027f, B:245:0x020a, B:250:0x01d5, B:254:0x00f2, B:257:0x00fc, B:260:0x0106), top: B:40:0x00dc }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02fe A[Catch: Exception -> 0x0502, TryCatch #4 {Exception -> 0x0502, blocks: (B:41:0x00dc, B:56:0x0123, B:58:0x012b, B:59:0x0131, B:61:0x016c, B:62:0x0176, B:64:0x017c, B:65:0x0180, B:67:0x0186, B:69:0x018e, B:70:0x0191, B:72:0x0197, B:74:0x019d, B:75:0x01a4, B:77:0x01ac, B:78:0x01b3, B:81:0x01bf, B:83:0x01c5, B:85:0x01cb, B:88:0x01e1, B:91:0x01ea, B:93:0x01ef, B:95:0x01f7, B:97:0x01fd, B:99:0x0203, B:102:0x0214, B:104:0x021a, B:106:0x0223, B:107:0x0226, B:109:0x0235, B:112:0x023c, B:114:0x0244, B:116:0x024a, B:118:0x0250, B:119:0x0257, B:120:0x028d, B:122:0x02b6, B:123:0x02bb, B:125:0x02c2, B:130:0x02da, B:132:0x02e3, B:134:0x02eb, B:136:0x02f8, B:138:0x02fe, B:140:0x0311, B:143:0x031c, B:144:0x031f, B:147:0x0330, B:149:0x0342, B:151:0x0370, B:153:0x0376, B:155:0x037e, B:156:0x0381, B:158:0x038e, B:160:0x0396, B:161:0x039d, B:163:0x03aa, B:165:0x03b2, B:166:0x03b9, B:168:0x03c9, B:170:0x03d1, B:227:0x034a, B:229:0x0352, B:233:0x0362, B:236:0x02f1, B:237:0x02e0, B:238:0x02cb, B:240:0x026d, B:242:0x0275, B:243:0x027f, B:245:0x020a, B:250:0x01d5, B:254:0x00f2, B:257:0x00fc, B:260:0x0106), top: B:40:0x00dc }] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0342 A[Catch: Exception -> 0x0502, TryCatch #4 {Exception -> 0x0502, blocks: (B:41:0x00dc, B:56:0x0123, B:58:0x012b, B:59:0x0131, B:61:0x016c, B:62:0x0176, B:64:0x017c, B:65:0x0180, B:67:0x0186, B:69:0x018e, B:70:0x0191, B:72:0x0197, B:74:0x019d, B:75:0x01a4, B:77:0x01ac, B:78:0x01b3, B:81:0x01bf, B:83:0x01c5, B:85:0x01cb, B:88:0x01e1, B:91:0x01ea, B:93:0x01ef, B:95:0x01f7, B:97:0x01fd, B:99:0x0203, B:102:0x0214, B:104:0x021a, B:106:0x0223, B:107:0x0226, B:109:0x0235, B:112:0x023c, B:114:0x0244, B:116:0x024a, B:118:0x0250, B:119:0x0257, B:120:0x028d, B:122:0x02b6, B:123:0x02bb, B:125:0x02c2, B:130:0x02da, B:132:0x02e3, B:134:0x02eb, B:136:0x02f8, B:138:0x02fe, B:140:0x0311, B:143:0x031c, B:144:0x031f, B:147:0x0330, B:149:0x0342, B:151:0x0370, B:153:0x0376, B:155:0x037e, B:156:0x0381, B:158:0x038e, B:160:0x0396, B:161:0x039d, B:163:0x03aa, B:165:0x03b2, B:166:0x03b9, B:168:0x03c9, B:170:0x03d1, B:227:0x034a, B:229:0x0352, B:233:0x0362, B:236:0x02f1, B:237:0x02e0, B:238:0x02cb, B:240:0x026d, B:242:0x0275, B:243:0x027f, B:245:0x020a, B:250:0x01d5, B:254:0x00f2, B:257:0x00fc, B:260:0x0106), top: B:40:0x00dc }] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0376 A[Catch: Exception -> 0x0502, TryCatch #4 {Exception -> 0x0502, blocks: (B:41:0x00dc, B:56:0x0123, B:58:0x012b, B:59:0x0131, B:61:0x016c, B:62:0x0176, B:64:0x017c, B:65:0x0180, B:67:0x0186, B:69:0x018e, B:70:0x0191, B:72:0x0197, B:74:0x019d, B:75:0x01a4, B:77:0x01ac, B:78:0x01b3, B:81:0x01bf, B:83:0x01c5, B:85:0x01cb, B:88:0x01e1, B:91:0x01ea, B:93:0x01ef, B:95:0x01f7, B:97:0x01fd, B:99:0x0203, B:102:0x0214, B:104:0x021a, B:106:0x0223, B:107:0x0226, B:109:0x0235, B:112:0x023c, B:114:0x0244, B:116:0x024a, B:118:0x0250, B:119:0x0257, B:120:0x028d, B:122:0x02b6, B:123:0x02bb, B:125:0x02c2, B:130:0x02da, B:132:0x02e3, B:134:0x02eb, B:136:0x02f8, B:138:0x02fe, B:140:0x0311, B:143:0x031c, B:144:0x031f, B:147:0x0330, B:149:0x0342, B:151:0x0370, B:153:0x0376, B:155:0x037e, B:156:0x0381, B:158:0x038e, B:160:0x0396, B:161:0x039d, B:163:0x03aa, B:165:0x03b2, B:166:0x03b9, B:168:0x03c9, B:170:0x03d1, B:227:0x034a, B:229:0x0352, B:233:0x0362, B:236:0x02f1, B:237:0x02e0, B:238:0x02cb, B:240:0x026d, B:242:0x0275, B:243:0x027f, B:245:0x020a, B:250:0x01d5, B:254:0x00f2, B:257:0x00fc, B:260:0x0106), top: B:40:0x00dc }] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03aa A[Catch: Exception -> 0x0502, TryCatch #4 {Exception -> 0x0502, blocks: (B:41:0x00dc, B:56:0x0123, B:58:0x012b, B:59:0x0131, B:61:0x016c, B:62:0x0176, B:64:0x017c, B:65:0x0180, B:67:0x0186, B:69:0x018e, B:70:0x0191, B:72:0x0197, B:74:0x019d, B:75:0x01a4, B:77:0x01ac, B:78:0x01b3, B:81:0x01bf, B:83:0x01c5, B:85:0x01cb, B:88:0x01e1, B:91:0x01ea, B:93:0x01ef, B:95:0x01f7, B:97:0x01fd, B:99:0x0203, B:102:0x0214, B:104:0x021a, B:106:0x0223, B:107:0x0226, B:109:0x0235, B:112:0x023c, B:114:0x0244, B:116:0x024a, B:118:0x0250, B:119:0x0257, B:120:0x028d, B:122:0x02b6, B:123:0x02bb, B:125:0x02c2, B:130:0x02da, B:132:0x02e3, B:134:0x02eb, B:136:0x02f8, B:138:0x02fe, B:140:0x0311, B:143:0x031c, B:144:0x031f, B:147:0x0330, B:149:0x0342, B:151:0x0370, B:153:0x0376, B:155:0x037e, B:156:0x0381, B:158:0x038e, B:160:0x0396, B:161:0x039d, B:163:0x03aa, B:165:0x03b2, B:166:0x03b9, B:168:0x03c9, B:170:0x03d1, B:227:0x034a, B:229:0x0352, B:233:0x0362, B:236:0x02f1, B:237:0x02e0, B:238:0x02cb, B:240:0x026d, B:242:0x0275, B:243:0x027f, B:245:0x020a, B:250:0x01d5, B:254:0x00f2, B:257:0x00fc, B:260:0x0106), top: B:40:0x00dc }] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x03d1 A[Catch: JSONException -> 0x03e2, Exception -> 0x0502, TRY_LEAVE, TryCatch #2 {JSONException -> 0x03e2, blocks: (B:168:0x03c9, B:170:0x03d1), top: B:167:0x03c9, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x04c3 A[Catch: Exception -> 0x0500, TryCatch #0 {Exception -> 0x0500, blocks: (B:174:0x03ee, B:177:0x03f4, B:178:0x03f8, B:180:0x042a, B:181:0x042f, B:184:0x043a, B:186:0x0448, B:188:0x044e, B:190:0x04ae, B:192:0x0485, B:194:0x048e, B:196:0x049d, B:201:0x04a3, B:204:0x04b8, B:206:0x04c3, B:207:0x04cf, B:209:0x04d5, B:211:0x04fc, B:214:0x04dd, B:216:0x04ef, B:217:0x04f9, B:226:0x03e7, B:168:0x03c9, B:170:0x03d1), top: B:167:0x03c9, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:209:0x04d5 A[Catch: Exception -> 0x0500, TryCatch #0 {Exception -> 0x0500, blocks: (B:174:0x03ee, B:177:0x03f4, B:178:0x03f8, B:180:0x042a, B:181:0x042f, B:184:0x043a, B:186:0x0448, B:188:0x044e, B:190:0x04ae, B:192:0x0485, B:194:0x048e, B:196:0x049d, B:201:0x04a3, B:204:0x04b8, B:206:0x04c3, B:207:0x04cf, B:209:0x04d5, B:211:0x04fc, B:214:0x04dd, B:216:0x04ef, B:217:0x04f9, B:226:0x03e7, B:168:0x03c9, B:170:0x03d1), top: B:167:0x03c9, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x04ef A[Catch: Exception -> 0x0500, TryCatch #0 {Exception -> 0x0500, blocks: (B:174:0x03ee, B:177:0x03f4, B:178:0x03f8, B:180:0x042a, B:181:0x042f, B:184:0x043a, B:186:0x0448, B:188:0x044e, B:190:0x04ae, B:192:0x0485, B:194:0x048e, B:196:0x049d, B:201:0x04a3, B:204:0x04b8, B:206:0x04c3, B:207:0x04cf, B:209:0x04d5, B:211:0x04fc, B:214:0x04dd, B:216:0x04ef, B:217:0x04f9, B:226:0x03e7, B:168:0x03c9, B:170:0x03d1), top: B:167:0x03c9, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x04f9 A[Catch: Exception -> 0x0500, TryCatch #0 {Exception -> 0x0500, blocks: (B:174:0x03ee, B:177:0x03f4, B:178:0x03f8, B:180:0x042a, B:181:0x042f, B:184:0x043a, B:186:0x0448, B:188:0x044e, B:190:0x04ae, B:192:0x0485, B:194:0x048e, B:196:0x049d, B:201:0x04a3, B:204:0x04b8, B:206:0x04c3, B:207:0x04cf, B:209:0x04d5, B:211:0x04fc, B:214:0x04dd, B:216:0x04ef, B:217:0x04f9, B:226:0x03e7, B:168:0x03c9, B:170:0x03d1), top: B:167:0x03c9, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0352 A[Catch: Exception -> 0x0502, TryCatch #4 {Exception -> 0x0502, blocks: (B:41:0x00dc, B:56:0x0123, B:58:0x012b, B:59:0x0131, B:61:0x016c, B:62:0x0176, B:64:0x017c, B:65:0x0180, B:67:0x0186, B:69:0x018e, B:70:0x0191, B:72:0x0197, B:74:0x019d, B:75:0x01a4, B:77:0x01ac, B:78:0x01b3, B:81:0x01bf, B:83:0x01c5, B:85:0x01cb, B:88:0x01e1, B:91:0x01ea, B:93:0x01ef, B:95:0x01f7, B:97:0x01fd, B:99:0x0203, B:102:0x0214, B:104:0x021a, B:106:0x0223, B:107:0x0226, B:109:0x0235, B:112:0x023c, B:114:0x0244, B:116:0x024a, B:118:0x0250, B:119:0x0257, B:120:0x028d, B:122:0x02b6, B:123:0x02bb, B:125:0x02c2, B:130:0x02da, B:132:0x02e3, B:134:0x02eb, B:136:0x02f8, B:138:0x02fe, B:140:0x0311, B:143:0x031c, B:144:0x031f, B:147:0x0330, B:149:0x0342, B:151:0x0370, B:153:0x0376, B:155:0x037e, B:156:0x0381, B:158:0x038e, B:160:0x0396, B:161:0x039d, B:163:0x03aa, B:165:0x03b2, B:166:0x03b9, B:168:0x03c9, B:170:0x03d1, B:227:0x034a, B:229:0x0352, B:233:0x0362, B:236:0x02f1, B:237:0x02e0, B:238:0x02cb, B:240:0x026d, B:242:0x0275, B:243:0x027f, B:245:0x020a, B:250:0x01d5, B:254:0x00f2, B:257:0x00fc, B:260:0x0106), top: B:40:0x00dc }] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x026d A[Catch: Exception -> 0x0502, TryCatch #4 {Exception -> 0x0502, blocks: (B:41:0x00dc, B:56:0x0123, B:58:0x012b, B:59:0x0131, B:61:0x016c, B:62:0x0176, B:64:0x017c, B:65:0x0180, B:67:0x0186, B:69:0x018e, B:70:0x0191, B:72:0x0197, B:74:0x019d, B:75:0x01a4, B:77:0x01ac, B:78:0x01b3, B:81:0x01bf, B:83:0x01c5, B:85:0x01cb, B:88:0x01e1, B:91:0x01ea, B:93:0x01ef, B:95:0x01f7, B:97:0x01fd, B:99:0x0203, B:102:0x0214, B:104:0x021a, B:106:0x0223, B:107:0x0226, B:109:0x0235, B:112:0x023c, B:114:0x0244, B:116:0x024a, B:118:0x0250, B:119:0x0257, B:120:0x028d, B:122:0x02b6, B:123:0x02bb, B:125:0x02c2, B:130:0x02da, B:132:0x02e3, B:134:0x02eb, B:136:0x02f8, B:138:0x02fe, B:140:0x0311, B:143:0x031c, B:144:0x031f, B:147:0x0330, B:149:0x0342, B:151:0x0370, B:153:0x0376, B:155:0x037e, B:156:0x0381, B:158:0x038e, B:160:0x0396, B:161:0x039d, B:163:0x03aa, B:165:0x03b2, B:166:0x03b9, B:168:0x03c9, B:170:0x03d1, B:227:0x034a, B:229:0x0352, B:233:0x0362, B:236:0x02f1, B:237:0x02e0, B:238:0x02cb, B:240:0x026d, B:242:0x0275, B:243:0x027f, B:245:0x020a, B:250:0x01d5, B:254:0x00f2, B:257:0x00fc, B:260:0x0106), top: B:40:0x00dc }] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x01d5 A[Catch: Exception -> 0x0502, TRY_LEAVE, TryCatch #4 {Exception -> 0x0502, blocks: (B:41:0x00dc, B:56:0x0123, B:58:0x012b, B:59:0x0131, B:61:0x016c, B:62:0x0176, B:64:0x017c, B:65:0x0180, B:67:0x0186, B:69:0x018e, B:70:0x0191, B:72:0x0197, B:74:0x019d, B:75:0x01a4, B:77:0x01ac, B:78:0x01b3, B:81:0x01bf, B:83:0x01c5, B:85:0x01cb, B:88:0x01e1, B:91:0x01ea, B:93:0x01ef, B:95:0x01f7, B:97:0x01fd, B:99:0x0203, B:102:0x0214, B:104:0x021a, B:106:0x0223, B:107:0x0226, B:109:0x0235, B:112:0x023c, B:114:0x0244, B:116:0x024a, B:118:0x0250, B:119:0x0257, B:120:0x028d, B:122:0x02b6, B:123:0x02bb, B:125:0x02c2, B:130:0x02da, B:132:0x02e3, B:134:0x02eb, B:136:0x02f8, B:138:0x02fe, B:140:0x0311, B:143:0x031c, B:144:0x031f, B:147:0x0330, B:149:0x0342, B:151:0x0370, B:153:0x0376, B:155:0x037e, B:156:0x0381, B:158:0x038e, B:160:0x0396, B:161:0x039d, B:163:0x03aa, B:165:0x03b2, B:166:0x03b9, B:168:0x03c9, B:170:0x03d1, B:227:0x034a, B:229:0x0352, B:233:0x0362, B:236:0x02f1, B:237:0x02e0, B:238:0x02cb, B:240:0x026d, B:242:0x0275, B:243:0x027f, B:245:0x020a, B:250:0x01d5, B:254:0x00f2, B:257:0x00fc, B:260:0x0106), top: B:40:0x00dc }] */
    /* JADX WARN: Removed duplicated region for block: B:251:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d6 A[Catch: Exception -> 0x0506, TRY_LEAVE, TryCatch #3 {Exception -> 0x0506, blocks: (B:3:0x0012, B:5:0x0018, B:8:0x001e, B:10:0x0024, B:12:0x0039, B:14:0x0041, B:16:0x0047, B:18:0x005b, B:19:0x006f, B:21:0x0077, B:22:0x007f, B:36:0x00ce, B:38:0x00d6, B:269:0x0083, B:272:0x008d, B:275:0x0097, B:278:0x00a1, B:281:0x00ab), top: B:2:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012b A[Catch: Exception -> 0x0502, TryCatch #4 {Exception -> 0x0502, blocks: (B:41:0x00dc, B:56:0x0123, B:58:0x012b, B:59:0x0131, B:61:0x016c, B:62:0x0176, B:64:0x017c, B:65:0x0180, B:67:0x0186, B:69:0x018e, B:70:0x0191, B:72:0x0197, B:74:0x019d, B:75:0x01a4, B:77:0x01ac, B:78:0x01b3, B:81:0x01bf, B:83:0x01c5, B:85:0x01cb, B:88:0x01e1, B:91:0x01ea, B:93:0x01ef, B:95:0x01f7, B:97:0x01fd, B:99:0x0203, B:102:0x0214, B:104:0x021a, B:106:0x0223, B:107:0x0226, B:109:0x0235, B:112:0x023c, B:114:0x0244, B:116:0x024a, B:118:0x0250, B:119:0x0257, B:120:0x028d, B:122:0x02b6, B:123:0x02bb, B:125:0x02c2, B:130:0x02da, B:132:0x02e3, B:134:0x02eb, B:136:0x02f8, B:138:0x02fe, B:140:0x0311, B:143:0x031c, B:144:0x031f, B:147:0x0330, B:149:0x0342, B:151:0x0370, B:153:0x0376, B:155:0x037e, B:156:0x0381, B:158:0x038e, B:160:0x0396, B:161:0x039d, B:163:0x03aa, B:165:0x03b2, B:166:0x03b9, B:168:0x03c9, B:170:0x03d1, B:227:0x034a, B:229:0x0352, B:233:0x0362, B:236:0x02f1, B:237:0x02e0, B:238:0x02cb, B:240:0x026d, B:242:0x0275, B:243:0x027f, B:245:0x020a, B:250:0x01d5, B:254:0x00f2, B:257:0x00fc, B:260:0x0106), top: B:40:0x00dc }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x016c A[Catch: Exception -> 0x0502, TryCatch #4 {Exception -> 0x0502, blocks: (B:41:0x00dc, B:56:0x0123, B:58:0x012b, B:59:0x0131, B:61:0x016c, B:62:0x0176, B:64:0x017c, B:65:0x0180, B:67:0x0186, B:69:0x018e, B:70:0x0191, B:72:0x0197, B:74:0x019d, B:75:0x01a4, B:77:0x01ac, B:78:0x01b3, B:81:0x01bf, B:83:0x01c5, B:85:0x01cb, B:88:0x01e1, B:91:0x01ea, B:93:0x01ef, B:95:0x01f7, B:97:0x01fd, B:99:0x0203, B:102:0x0214, B:104:0x021a, B:106:0x0223, B:107:0x0226, B:109:0x0235, B:112:0x023c, B:114:0x0244, B:116:0x024a, B:118:0x0250, B:119:0x0257, B:120:0x028d, B:122:0x02b6, B:123:0x02bb, B:125:0x02c2, B:130:0x02da, B:132:0x02e3, B:134:0x02eb, B:136:0x02f8, B:138:0x02fe, B:140:0x0311, B:143:0x031c, B:144:0x031f, B:147:0x0330, B:149:0x0342, B:151:0x0370, B:153:0x0376, B:155:0x037e, B:156:0x0381, B:158:0x038e, B:160:0x0396, B:161:0x039d, B:163:0x03aa, B:165:0x03b2, B:166:0x03b9, B:168:0x03c9, B:170:0x03d1, B:227:0x034a, B:229:0x0352, B:233:0x0362, B:236:0x02f1, B:237:0x02e0, B:238:0x02cb, B:240:0x026d, B:242:0x0275, B:243:0x027f, B:245:0x020a, B:250:0x01d5, B:254:0x00f2, B:257:0x00fc, B:260:0x0106), top: B:40:0x00dc }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x017c A[Catch: Exception -> 0x0502, TryCatch #4 {Exception -> 0x0502, blocks: (B:41:0x00dc, B:56:0x0123, B:58:0x012b, B:59:0x0131, B:61:0x016c, B:62:0x0176, B:64:0x017c, B:65:0x0180, B:67:0x0186, B:69:0x018e, B:70:0x0191, B:72:0x0197, B:74:0x019d, B:75:0x01a4, B:77:0x01ac, B:78:0x01b3, B:81:0x01bf, B:83:0x01c5, B:85:0x01cb, B:88:0x01e1, B:91:0x01ea, B:93:0x01ef, B:95:0x01f7, B:97:0x01fd, B:99:0x0203, B:102:0x0214, B:104:0x021a, B:106:0x0223, B:107:0x0226, B:109:0x0235, B:112:0x023c, B:114:0x0244, B:116:0x024a, B:118:0x0250, B:119:0x0257, B:120:0x028d, B:122:0x02b6, B:123:0x02bb, B:125:0x02c2, B:130:0x02da, B:132:0x02e3, B:134:0x02eb, B:136:0x02f8, B:138:0x02fe, B:140:0x0311, B:143:0x031c, B:144:0x031f, B:147:0x0330, B:149:0x0342, B:151:0x0370, B:153:0x0376, B:155:0x037e, B:156:0x0381, B:158:0x038e, B:160:0x0396, B:161:0x039d, B:163:0x03aa, B:165:0x03b2, B:166:0x03b9, B:168:0x03c9, B:170:0x03d1, B:227:0x034a, B:229:0x0352, B:233:0x0362, B:236:0x02f1, B:237:0x02e0, B:238:0x02cb, B:240:0x026d, B:242:0x0275, B:243:0x027f, B:245:0x020a, B:250:0x01d5, B:254:0x00f2, B:257:0x00fc, B:260:0x0106), top: B:40:0x00dc }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0186 A[Catch: Exception -> 0x0502, TryCatch #4 {Exception -> 0x0502, blocks: (B:41:0x00dc, B:56:0x0123, B:58:0x012b, B:59:0x0131, B:61:0x016c, B:62:0x0176, B:64:0x017c, B:65:0x0180, B:67:0x0186, B:69:0x018e, B:70:0x0191, B:72:0x0197, B:74:0x019d, B:75:0x01a4, B:77:0x01ac, B:78:0x01b3, B:81:0x01bf, B:83:0x01c5, B:85:0x01cb, B:88:0x01e1, B:91:0x01ea, B:93:0x01ef, B:95:0x01f7, B:97:0x01fd, B:99:0x0203, B:102:0x0214, B:104:0x021a, B:106:0x0223, B:107:0x0226, B:109:0x0235, B:112:0x023c, B:114:0x0244, B:116:0x024a, B:118:0x0250, B:119:0x0257, B:120:0x028d, B:122:0x02b6, B:123:0x02bb, B:125:0x02c2, B:130:0x02da, B:132:0x02e3, B:134:0x02eb, B:136:0x02f8, B:138:0x02fe, B:140:0x0311, B:143:0x031c, B:144:0x031f, B:147:0x0330, B:149:0x0342, B:151:0x0370, B:153:0x0376, B:155:0x037e, B:156:0x0381, B:158:0x038e, B:160:0x0396, B:161:0x039d, B:163:0x03aa, B:165:0x03b2, B:166:0x03b9, B:168:0x03c9, B:170:0x03d1, B:227:0x034a, B:229:0x0352, B:233:0x0362, B:236:0x02f1, B:237:0x02e0, B:238:0x02cb, B:240:0x026d, B:242:0x0275, B:243:0x027f, B:245:0x020a, B:250:0x01d5, B:254:0x00f2, B:257:0x00fc, B:260:0x0106), top: B:40:0x00dc }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01ac A[Catch: Exception -> 0x0502, TryCatch #4 {Exception -> 0x0502, blocks: (B:41:0x00dc, B:56:0x0123, B:58:0x012b, B:59:0x0131, B:61:0x016c, B:62:0x0176, B:64:0x017c, B:65:0x0180, B:67:0x0186, B:69:0x018e, B:70:0x0191, B:72:0x0197, B:74:0x019d, B:75:0x01a4, B:77:0x01ac, B:78:0x01b3, B:81:0x01bf, B:83:0x01c5, B:85:0x01cb, B:88:0x01e1, B:91:0x01ea, B:93:0x01ef, B:95:0x01f7, B:97:0x01fd, B:99:0x0203, B:102:0x0214, B:104:0x021a, B:106:0x0223, B:107:0x0226, B:109:0x0235, B:112:0x023c, B:114:0x0244, B:116:0x024a, B:118:0x0250, B:119:0x0257, B:120:0x028d, B:122:0x02b6, B:123:0x02bb, B:125:0x02c2, B:130:0x02da, B:132:0x02e3, B:134:0x02eb, B:136:0x02f8, B:138:0x02fe, B:140:0x0311, B:143:0x031c, B:144:0x031f, B:147:0x0330, B:149:0x0342, B:151:0x0370, B:153:0x0376, B:155:0x037e, B:156:0x0381, B:158:0x038e, B:160:0x0396, B:161:0x039d, B:163:0x03aa, B:165:0x03b2, B:166:0x03b9, B:168:0x03c9, B:170:0x03d1, B:227:0x034a, B:229:0x0352, B:233:0x0362, B:236:0x02f1, B:237:0x02e0, B:238:0x02cb, B:240:0x026d, B:242:0x0275, B:243:0x027f, B:245:0x020a, B:250:0x01d5, B:254:0x00f2, B:257:0x00fc, B:260:0x0106), top: B:40:0x00dc }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01bf A[Catch: Exception -> 0x0502, TRY_ENTER, TryCatch #4 {Exception -> 0x0502, blocks: (B:41:0x00dc, B:56:0x0123, B:58:0x012b, B:59:0x0131, B:61:0x016c, B:62:0x0176, B:64:0x017c, B:65:0x0180, B:67:0x0186, B:69:0x018e, B:70:0x0191, B:72:0x0197, B:74:0x019d, B:75:0x01a4, B:77:0x01ac, B:78:0x01b3, B:81:0x01bf, B:83:0x01c5, B:85:0x01cb, B:88:0x01e1, B:91:0x01ea, B:93:0x01ef, B:95:0x01f7, B:97:0x01fd, B:99:0x0203, B:102:0x0214, B:104:0x021a, B:106:0x0223, B:107:0x0226, B:109:0x0235, B:112:0x023c, B:114:0x0244, B:116:0x024a, B:118:0x0250, B:119:0x0257, B:120:0x028d, B:122:0x02b6, B:123:0x02bb, B:125:0x02c2, B:130:0x02da, B:132:0x02e3, B:134:0x02eb, B:136:0x02f8, B:138:0x02fe, B:140:0x0311, B:143:0x031c, B:144:0x031f, B:147:0x0330, B:149:0x0342, B:151:0x0370, B:153:0x0376, B:155:0x037e, B:156:0x0381, B:158:0x038e, B:160:0x0396, B:161:0x039d, B:163:0x03aa, B:165:0x03b2, B:166:0x03b9, B:168:0x03c9, B:170:0x03d1, B:227:0x034a, B:229:0x0352, B:233:0x0362, B:236:0x02f1, B:237:0x02e0, B:238:0x02cb, B:240:0x026d, B:242:0x0275, B:243:0x027f, B:245:0x020a, B:250:0x01d5, B:254:0x00f2, B:257:0x00fc, B:260:0x0106), top: B:40:0x00dc }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01e1 A[Catch: Exception -> 0x0502, TRY_ENTER, TryCatch #4 {Exception -> 0x0502, blocks: (B:41:0x00dc, B:56:0x0123, B:58:0x012b, B:59:0x0131, B:61:0x016c, B:62:0x0176, B:64:0x017c, B:65:0x0180, B:67:0x0186, B:69:0x018e, B:70:0x0191, B:72:0x0197, B:74:0x019d, B:75:0x01a4, B:77:0x01ac, B:78:0x01b3, B:81:0x01bf, B:83:0x01c5, B:85:0x01cb, B:88:0x01e1, B:91:0x01ea, B:93:0x01ef, B:95:0x01f7, B:97:0x01fd, B:99:0x0203, B:102:0x0214, B:104:0x021a, B:106:0x0223, B:107:0x0226, B:109:0x0235, B:112:0x023c, B:114:0x0244, B:116:0x024a, B:118:0x0250, B:119:0x0257, B:120:0x028d, B:122:0x02b6, B:123:0x02bb, B:125:0x02c2, B:130:0x02da, B:132:0x02e3, B:134:0x02eb, B:136:0x02f8, B:138:0x02fe, B:140:0x0311, B:143:0x031c, B:144:0x031f, B:147:0x0330, B:149:0x0342, B:151:0x0370, B:153:0x0376, B:155:0x037e, B:156:0x0381, B:158:0x038e, B:160:0x0396, B:161:0x039d, B:163:0x03aa, B:165:0x03b2, B:166:0x03b9, B:168:0x03c9, B:170:0x03d1, B:227:0x034a, B:229:0x0352, B:233:0x0362, B:236:0x02f1, B:237:0x02e0, B:238:0x02cb, B:240:0x026d, B:242:0x0275, B:243:0x027f, B:245:0x020a, B:250:0x01d5, B:254:0x00f2, B:257:0x00fc, B:260:0x0106), top: B:40:0x00dc }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01ef A[Catch: Exception -> 0x0502, TryCatch #4 {Exception -> 0x0502, blocks: (B:41:0x00dc, B:56:0x0123, B:58:0x012b, B:59:0x0131, B:61:0x016c, B:62:0x0176, B:64:0x017c, B:65:0x0180, B:67:0x0186, B:69:0x018e, B:70:0x0191, B:72:0x0197, B:74:0x019d, B:75:0x01a4, B:77:0x01ac, B:78:0x01b3, B:81:0x01bf, B:83:0x01c5, B:85:0x01cb, B:88:0x01e1, B:91:0x01ea, B:93:0x01ef, B:95:0x01f7, B:97:0x01fd, B:99:0x0203, B:102:0x0214, B:104:0x021a, B:106:0x0223, B:107:0x0226, B:109:0x0235, B:112:0x023c, B:114:0x0244, B:116:0x024a, B:118:0x0250, B:119:0x0257, B:120:0x028d, B:122:0x02b6, B:123:0x02bb, B:125:0x02c2, B:130:0x02da, B:132:0x02e3, B:134:0x02eb, B:136:0x02f8, B:138:0x02fe, B:140:0x0311, B:143:0x031c, B:144:0x031f, B:147:0x0330, B:149:0x0342, B:151:0x0370, B:153:0x0376, B:155:0x037e, B:156:0x0381, B:158:0x038e, B:160:0x0396, B:161:0x039d, B:163:0x03aa, B:165:0x03b2, B:166:0x03b9, B:168:0x03c9, B:170:0x03d1, B:227:0x034a, B:229:0x0352, B:233:0x0362, B:236:0x02f1, B:237:0x02e0, B:238:0x02cb, B:240:0x026d, B:242:0x0275, B:243:0x027f, B:245:0x020a, B:250:0x01d5, B:254:0x00f2, B:257:0x00fc, B:260:0x0106), top: B:40:0x00dc }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void sendToNotificationCentreWithPicture(Bundle bundle, Bitmap largeIconBitmap, Bitmap bigPictureBitmap, Bitmap bigLargeIconBitmap) {
        String str;
        int i;
        String string;
        String str2;
        String str3;
        int i2;
        String string2;
        String string3;
        int identifier;
        Bitmap bitmap;
        String string4;
        NotificationCompat.Style bigText;
        String string5;
        Uri soundUri;
        long j;
        Long valueOf;
        JSONArray jSONArray;
        String str4;
        String str5;
        String string6;
        int identifier2;
        int identifier3;
        char c;
        char c2;
        String str6 = "notification";
        try {
            Class mainActivityClass = getMainActivityClass();
            if (mainActivityClass == null) {
                Log.e(RNPushNotification.LOG_TAG, "No activity class found for the notification");
                return;
            }
            if (bundle.getString("message") == null) {
                Log.d(RNPushNotification.LOG_TAG, "Ignore this message if you sent data-only notification. Cannot send to notification centre because there is no 'message' field in: " + bundle);
                return;
            }
            String string7 = bundle.getString("id");
            if (string7 == null) {
                Log.e(RNPushNotification.LOG_TAG, "No notification ID specified for the notification");
                return;
            }
            Resources resources = this.context.getResources();
            String packageName = this.context.getPackageName();
            String string8 = bundle.getString("title");
            if (string8 == null) {
                string8 = this.context.getPackageManager().getApplicationLabel(this.context.getApplicationInfo()).toString();
            }
            String string9 = bundle.getString("priority");
            try {
                if (string9 != null) {
                    String lowerCase = string9.toLowerCase();
                    switch (lowerCase.hashCode()) {
                        case 107348:
                            if (lowerCase.equals(RCTCameraModule.RCT_CAMERA_CAPTURE_QUALITY_LOW)) {
                                c2 = 2;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 107876:
                            if (lowerCase.equals("max")) {
                                c2 = 0;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 108114:
                            if (lowerCase.equals("min")) {
                                c2 = 3;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 3202466:
                            if (lowerCase.equals(RCTCameraModule.RCT_CAMERA_CAPTURE_QUALITY_HIGH)) {
                                c2 = 1;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 1544803905:
                            if (lowerCase.equals("default")) {
                                c2 = 4;
                                break;
                            }
                            c2 = 65535;
                            break;
                        default:
                            c2 = 65535;
                            break;
                    }
                    if (c2 == 0) {
                        i = 2;
                    } else if (c2 != 1) {
                        if (c2 == 2) {
                            i = -1;
                        } else if (c2 == 3) {
                            i = -2;
                        } else if (c2 == 4) {
                            i = 0;
                        }
                    }
                    string = bundle.getString("visibility");
                    if (string == null) {
                        String lowerCase2 = string.toLowerCase();
                        str2 = RNPushNotification.LOG_TAG;
                        try {
                            int hashCode = lowerCase2.hashCode();
                            str3 = string7;
                            if (hashCode == -977423767) {
                                if (lowerCase2.equals("public")) {
                                    c = 1;
                                    if (c != 0) {
                                    }
                                }
                                c = 65535;
                                if (c != 0) {
                                }
                            } else if (hashCode != -906277200) {
                                if (hashCode == -314497661 && lowerCase2.equals("private")) {
                                    c = 0;
                                    if (c != 0) {
                                        if (c == 1) {
                                            i2 = 1;
                                        } else if (c == 2) {
                                            i2 = -1;
                                        }
                                        str = bundle.getString("channelId");
                                        if (str == null) {
                                            str = this.config.getNotificationDefaultChannelId();
                                        }
                                        NotificationCompat.Builder onlyAlertOnce = new NotificationCompat.Builder(this.context, str).setContentTitle(string8).setTicker(bundle.getString("ticker")).setVisibility(i2).setPriority(i).setAutoCancel(bundle.getBoolean("autoCancel", true)).setOnlyAlertOnce(bundle.getBoolean("onlyAlertOnce", false));
                                        if (Build.VERSION.SDK_INT >= 24) {
                                            onlyAlertOnce.setShowWhen(bundle.getBoolean("showWhen", true));
                                        }
                                        if (Build.VERSION.SDK_INT >= 26) {
                                            onlyAlertOnce.setDefaults(4);
                                        }
                                        if (Build.VERSION.SDK_INT >= 20) {
                                            String string10 = bundle.getString("group");
                                            if (string10 != null) {
                                                onlyAlertOnce.setGroup(string10);
                                            }
                                            if (bundle.containsKey("groupSummary") || bundle.getBoolean("groupSummary")) {
                                                onlyAlertOnce.setGroupSummary(bundle.getBoolean("groupSummary"));
                                            }
                                        }
                                        string2 = bundle.getString("number");
                                        if (string2 != null) {
                                            onlyAlertOnce.setNumber(Integer.parseInt(string2));
                                        }
                                        string3 = bundle.getString("smallIcon");
                                        if (string3 == null && !string3.isEmpty()) {
                                            int identifier4 = resources.getIdentifier(string3, "drawable", packageName);
                                            identifier = identifier4 == 0 ? resources.getIdentifier(string3, "mipmap", packageName) : identifier4;
                                        } else {
                                            identifier = string3 == null ? resources.getIdentifier("ic_notification", "mipmap", packageName) : 0;
                                        }
                                        if (identifier == 0 && (identifier = resources.getIdentifier("ic_launcher", "mipmap", packageName)) == 0) {
                                            identifier = R.drawable.ic_dialog_info;
                                        }
                                        onlyAlertOnce.setSmallIcon(identifier);
                                        if (largeIconBitmap == null) {
                                            String string11 = bundle.getString("largeIcon");
                                            if (string11 != null && !string11.isEmpty()) {
                                                identifier3 = resources.getIdentifier(string11, "drawable", packageName);
                                                if (identifier3 == 0) {
                                                    identifier3 = resources.getIdentifier(string11, "mipmap", packageName);
                                                }
                                            } else {
                                                identifier3 = string11 == null ? resources.getIdentifier("ic_launcher", "mipmap", packageName) : 0;
                                            }
                                            if (identifier3 != 0 && (string11 != null || Build.VERSION.SDK_INT >= 21)) {
                                                bitmap = BitmapFactory.decodeResource(resources, identifier3);
                                                if (bitmap != null) {
                                                    onlyAlertOnce.setLargeIcon(bitmap);
                                                }
                                                String string12 = bundle.getString("message");
                                                onlyAlertOnce.setContentText(string12);
                                                string4 = bundle.getString("subText");
                                                if (string4 != null) {
                                                    onlyAlertOnce.setSubText(string4);
                                                }
                                                if (bigPictureBitmap == null) {
                                                    bigText = new NotificationCompat.BigPictureStyle().bigPicture(bigPictureBitmap).setBigContentTitle(string8).setSummaryText(string12).bigLargeIcon((bigLargeIconBitmap != null || (string6 = bundle.getString("bigLargeIcon")) == null || string6.isEmpty() || (identifier2 = resources.getIdentifier(string6, "mipmap", packageName)) == 0) ? bigLargeIconBitmap : BitmapFactory.decodeResource(resources, identifier2));
                                                } else {
                                                    String string13 = bundle.getString("bigText");
                                                    if (string13 == null) {
                                                        bigText = new NotificationCompat.BigTextStyle().bigText(string12);
                                                    } else {
                                                        bigText = new NotificationCompat.BigTextStyle().bigText(HtmlCompat.fromHtml(string13, 0));
                                                    }
                                                }
                                                onlyAlertOnce.setStyle(bigText);
                                                Intent intent = new Intent(this.context, (Class<?>) mainActivityClass);
                                                intent.addFlags(PropertyOptions.DELETE_EXISTING);
                                                bundle.putBoolean("foreground", isApplicationInForeground());
                                                bundle.putBoolean("userInteraction", true);
                                                intent.putExtra("notification", bundle);
                                                string5 = bundle.getString("messageId");
                                                if (string5 != null) {
                                                    intent.putExtra(Constants.MessagePayloadKeys.MSGID_SERVER, string5);
                                                }
                                                if (bundle.containsKey("playSound") && !bundle.getBoolean("playSound")) {
                                                    soundUri = null;
                                                    if (soundUri != null || Build.VERSION.SDK_INT >= 26) {
                                                        onlyAlertOnce.setSound(null);
                                                    }
                                                    if (!bundle.containsKey("ongoing") || bundle.getBoolean("ongoing")) {
                                                        onlyAlertOnce.setOngoing(bundle.getBoolean("ongoing"));
                                                    }
                                                    if (Build.VERSION.SDK_INT >= 21) {
                                                        onlyAlertOnce.setCategory(NotificationCompat.CATEGORY_CALL);
                                                        String string14 = bundle.getString(ViewProps.COLOR);
                                                        int notificationColor = this.config.getNotificationColor();
                                                        if (string14 != null) {
                                                            onlyAlertOnce.setColor(Color.parseColor(string14));
                                                        } else if (notificationColor != -1) {
                                                            onlyAlertOnce.setColor(notificationColor);
                                                        }
                                                    }
                                                    int parseInt = Integer.parseInt(str3);
                                                    PendingIntent activity = PendingIntent.getActivity(this.context, parseInt, intent, Build.VERSION.SDK_INT < 23 ? 201326592 : 134217728);
                                                    NotificationManager notificationManager = notificationManager();
                                                    if (bundle.containsKey("vibrate") || bundle.getBoolean("vibrate")) {
                                                        j = !bundle.containsKey("vibration") ? (long) bundle.getDouble("vibration") : 300L;
                                                        if (j == 0) {
                                                            j = 300;
                                                        }
                                                        onlyAlertOnce.setVibrate(new long[]{0, j});
                                                    }
                                                    if (Build.VERSION.SDK_INT >= 26) {
                                                        String string15 = bundle.getString("shortcutId");
                                                        if (string15 != null) {
                                                            onlyAlertOnce.setShortcutId(string15);
                                                        }
                                                        Long valueOf2 = Long.valueOf((long) bundle.getDouble("timeoutAfter"));
                                                        if (valueOf2 != null && valueOf2.longValue() >= 0) {
                                                            onlyAlertOnce.setTimeoutAfter(valueOf2.longValue());
                                                        }
                                                    }
                                                    valueOf = Long.valueOf((long) bundle.getDouble("when"));
                                                    if (valueOf != null && valueOf.longValue() >= 0) {
                                                        onlyAlertOnce.setWhen(valueOf.longValue());
                                                    }
                                                    onlyAlertOnce.setUsesChronometer(bundle.getBoolean("usesChronometer", false));
                                                    onlyAlertOnce.setChannelId(str);
                                                    onlyAlertOnce.setContentIntent(activity);
                                                    jSONArray = bundle.getString("actions") == null ? new JSONArray(bundle.getString("actions")) : null;
                                                    str = str2;
                                                    if (jSONArray != null) {
                                                        int i3 = 0;
                                                        while (i3 < jSONArray.length()) {
                                                            try {
                                                                String string16 = jSONArray.getString(i3);
                                                                Intent intent2 = new Intent(this.context, (Class<?>) RNPushNotificationActions.class);
                                                                intent2.setAction(packageName + ".ACTION_" + i3);
                                                                intent2.addFlags(PropertyOptions.DELETE_EXISTING);
                                                                bundle.putString("action", string16);
                                                                intent2.putExtra(str6, bundle);
                                                                intent2.setPackage(packageName);
                                                                if (string5 != null) {
                                                                    intent.putExtra(Constants.MessagePayloadKeys.MSGID_SERVER, string5);
                                                                }
                                                                PendingIntent broadcast = PendingIntent.getBroadcast(this.context, parseInt, intent2, Build.VERSION.SDK_INT >= 23 ? 201326592 : 134217728);
                                                                if (string16.equals("ReplyInput")) {
                                                                    if (Build.VERSION.SDK_INT >= 20) {
                                                                        str5 = str6;
                                                                        onlyAlertOnce.addAction(new NotificationCompat.Action.Builder(0, bundle.getString("reply_button_text"), broadcast).addRemoteInput(new RemoteInput.Builder(RNPushNotification.KEY_TEXT_REPLY).setLabel(bundle.getString("reply_placeholder_text")).build()).setAllowGeneratedReplies(true).build());
                                                                    }
                                                                } else {
                                                                    str5 = str6;
                                                                    if (Build.VERSION.SDK_INT >= 23) {
                                                                        onlyAlertOnce.addAction(new NotificationCompat.Action.Builder(0, string16, broadcast).build());
                                                                    } else {
                                                                        onlyAlertOnce.addAction(0, string16, broadcast);
                                                                    }
                                                                }
                                                            } catch (JSONException e) {
                                                                str5 = str6;
                                                                Log.e(str, "Exception while getting action from actionsArray.", e);
                                                            }
                                                            i3++;
                                                            str6 = str5;
                                                        }
                                                    }
                                                    str4 = str3;
                                                    if (this.scheduledNotificationsPersistence.getString(str4, null) != null) {
                                                        SharedPreferences.Editor edit = this.scheduledNotificationsPersistence.edit();
                                                        edit.remove(str4);
                                                        edit.apply();
                                                    }
                                                    if (isApplicationInForeground() || !bundle.getBoolean("ignoreInForeground")) {
                                                        Notification build = onlyAlertOnce.build();
                                                        build.defaults |= 4;
                                                        if (!bundle.containsKey("tag")) {
                                                            notificationManager.notify(bundle.getString("tag"), parseInt, build);
                                                        } else {
                                                            notificationManager.notify(parseInt, build);
                                                        }
                                                    }
                                                    scheduleNextNotificationIfRepeating(bundle);
                                                    return;
                                                }
                                                soundUri = getSoundUri(bundle.getString("soundName"));
                                                onlyAlertOnce.setSound(soundUri);
                                                if (soundUri != null) {
                                                }
                                                onlyAlertOnce.setSound(null);
                                                if (!bundle.containsKey("ongoing")) {
                                                }
                                                onlyAlertOnce.setOngoing(bundle.getBoolean("ongoing"));
                                                if (Build.VERSION.SDK_INT >= 21) {
                                                }
                                                int parseInt2 = Integer.parseInt(str3);
                                                PendingIntent activity2 = PendingIntent.getActivity(this.context, parseInt2, intent, Build.VERSION.SDK_INT < 23 ? 201326592 : 134217728);
                                                NotificationManager notificationManager2 = notificationManager();
                                                if (bundle.containsKey("vibrate")) {
                                                }
                                                if (!bundle.containsKey("vibration")) {
                                                }
                                                if (j == 0) {
                                                }
                                                onlyAlertOnce.setVibrate(new long[]{0, j});
                                                if (Build.VERSION.SDK_INT >= 26) {
                                                }
                                                valueOf = Long.valueOf((long) bundle.getDouble("when"));
                                                if (valueOf != null) {
                                                    onlyAlertOnce.setWhen(valueOf.longValue());
                                                }
                                                onlyAlertOnce.setUsesChronometer(bundle.getBoolean("usesChronometer", false));
                                                onlyAlertOnce.setChannelId(str);
                                                onlyAlertOnce.setContentIntent(activity2);
                                                jSONArray = bundle.getString("actions") == null ? new JSONArray(bundle.getString("actions")) : null;
                                                str = str2;
                                                if (jSONArray != null) {
                                                }
                                                str4 = str3;
                                                if (this.scheduledNotificationsPersistence.getString(str4, null) != null) {
                                                }
                                                if (isApplicationInForeground()) {
                                                }
                                                Notification build2 = onlyAlertOnce.build();
                                                build2.defaults |= 4;
                                                if (!bundle.containsKey("tag")) {
                                                }
                                                scheduleNextNotificationIfRepeating(bundle);
                                                return;
                                            }
                                        }
                                        bitmap = largeIconBitmap;
                                        if (bitmap != null) {
                                        }
                                        String string122 = bundle.getString("message");
                                        onlyAlertOnce.setContentText(string122);
                                        string4 = bundle.getString("subText");
                                        if (string4 != null) {
                                        }
                                        if (bigPictureBitmap == null) {
                                        }
                                        onlyAlertOnce.setStyle(bigText);
                                        Intent intent3 = new Intent(this.context, (Class<?>) mainActivityClass);
                                        intent3.addFlags(PropertyOptions.DELETE_EXISTING);
                                        bundle.putBoolean("foreground", isApplicationInForeground());
                                        bundle.putBoolean("userInteraction", true);
                                        intent3.putExtra("notification", bundle);
                                        string5 = bundle.getString("messageId");
                                        if (string5 != null) {
                                        }
                                        if (bundle.containsKey("playSound")) {
                                            soundUri = null;
                                            if (soundUri != null) {
                                            }
                                            onlyAlertOnce.setSound(null);
                                            if (!bundle.containsKey("ongoing")) {
                                            }
                                            onlyAlertOnce.setOngoing(bundle.getBoolean("ongoing"));
                                            if (Build.VERSION.SDK_INT >= 21) {
                                            }
                                            int parseInt22 = Integer.parseInt(str3);
                                            PendingIntent activity22 = PendingIntent.getActivity(this.context, parseInt22, intent3, Build.VERSION.SDK_INT < 23 ? 201326592 : 134217728);
                                            NotificationManager notificationManager22 = notificationManager();
                                            if (bundle.containsKey("vibrate")) {
                                            }
                                            if (!bundle.containsKey("vibration")) {
                                            }
                                            if (j == 0) {
                                            }
                                            onlyAlertOnce.setVibrate(new long[]{0, j});
                                            if (Build.VERSION.SDK_INT >= 26) {
                                            }
                                            valueOf = Long.valueOf((long) bundle.getDouble("when"));
                                            if (valueOf != null) {
                                            }
                                            onlyAlertOnce.setUsesChronometer(bundle.getBoolean("usesChronometer", false));
                                            onlyAlertOnce.setChannelId(str);
                                            onlyAlertOnce.setContentIntent(activity22);
                                            jSONArray = bundle.getString("actions") == null ? new JSONArray(bundle.getString("actions")) : null;
                                            str = str2;
                                            if (jSONArray != null) {
                                            }
                                            str4 = str3;
                                            if (this.scheduledNotificationsPersistence.getString(str4, null) != null) {
                                            }
                                            if (isApplicationInForeground()) {
                                            }
                                            Notification build22 = onlyAlertOnce.build();
                                            build22.defaults |= 4;
                                            if (!bundle.containsKey("tag")) {
                                            }
                                            scheduleNextNotificationIfRepeating(bundle);
                                            return;
                                        }
                                        soundUri = getSoundUri(bundle.getString("soundName"));
                                        onlyAlertOnce.setSound(soundUri);
                                        if (soundUri != null) {
                                        }
                                        onlyAlertOnce.setSound(null);
                                        if (!bundle.containsKey("ongoing")) {
                                        }
                                        onlyAlertOnce.setOngoing(bundle.getBoolean("ongoing"));
                                        if (Build.VERSION.SDK_INT >= 21) {
                                        }
                                        int parseInt222 = Integer.parseInt(str3);
                                        PendingIntent activity222 = PendingIntent.getActivity(this.context, parseInt222, intent3, Build.VERSION.SDK_INT < 23 ? 201326592 : 134217728);
                                        NotificationManager notificationManager222 = notificationManager();
                                        if (bundle.containsKey("vibrate")) {
                                        }
                                        if (!bundle.containsKey("vibration")) {
                                        }
                                        if (j == 0) {
                                        }
                                        onlyAlertOnce.setVibrate(new long[]{0, j});
                                        if (Build.VERSION.SDK_INT >= 26) {
                                        }
                                        valueOf = Long.valueOf((long) bundle.getDouble("when"));
                                        if (valueOf != null) {
                                        }
                                        onlyAlertOnce.setUsesChronometer(bundle.getBoolean("usesChronometer", false));
                                        onlyAlertOnce.setChannelId(str);
                                        onlyAlertOnce.setContentIntent(activity222);
                                        jSONArray = bundle.getString("actions") == null ? new JSONArray(bundle.getString("actions")) : null;
                                        str = str2;
                                        if (jSONArray != null) {
                                        }
                                        str4 = str3;
                                        if (this.scheduledNotificationsPersistence.getString(str4, null) != null) {
                                        }
                                        if (isApplicationInForeground()) {
                                        }
                                        Notification build222 = onlyAlertOnce.build();
                                        build222.defaults |= 4;
                                        if (!bundle.containsKey("tag")) {
                                        }
                                        scheduleNextNotificationIfRepeating(bundle);
                                        return;
                                    }
                                }
                                c = 65535;
                                if (c != 0) {
                                }
                            } else {
                                if (lowerCase2.equals("secret")) {
                                    c = 2;
                                    if (c != 0) {
                                    }
                                }
                                c = 65535;
                                if (c != 0) {
                                }
                            }
                        } catch (Exception e2) {
                            e = e2;
                            str = str2;
                            Log.e(str, "failed to send push notification", e);
                            return;
                        }
                    } else {
                        str2 = RNPushNotification.LOG_TAG;
                        str3 = string7;
                    }
                    i2 = 0;
                    str = bundle.getString("channelId");
                    if (str == null) {
                    }
                    NotificationCompat.Builder onlyAlertOnce2 = new NotificationCompat.Builder(this.context, str).setContentTitle(string8).setTicker(bundle.getString("ticker")).setVisibility(i2).setPriority(i).setAutoCancel(bundle.getBoolean("autoCancel", true)).setOnlyAlertOnce(bundle.getBoolean("onlyAlertOnce", false));
                    if (Build.VERSION.SDK_INT >= 24) {
                    }
                    if (Build.VERSION.SDK_INT >= 26) {
                    }
                    if (Build.VERSION.SDK_INT >= 20) {
                    }
                    string2 = bundle.getString("number");
                    if (string2 != null) {
                    }
                    string3 = bundle.getString("smallIcon");
                    if (string3 == null) {
                    }
                    if (string3 == null) {
                    }
                    if (identifier == 0) {
                        identifier = R.drawable.ic_dialog_info;
                    }
                    onlyAlertOnce2.setSmallIcon(identifier);
                    if (largeIconBitmap == null) {
                    }
                    bitmap = largeIconBitmap;
                    if (bitmap != null) {
                    }
                    String string1222 = bundle.getString("message");
                    onlyAlertOnce2.setContentText(string1222);
                    string4 = bundle.getString("subText");
                    if (string4 != null) {
                    }
                    if (bigPictureBitmap == null) {
                    }
                    onlyAlertOnce2.setStyle(bigText);
                    Intent intent32 = new Intent(this.context, (Class<?>) mainActivityClass);
                    intent32.addFlags(PropertyOptions.DELETE_EXISTING);
                    bundle.putBoolean("foreground", isApplicationInForeground());
                    bundle.putBoolean("userInteraction", true);
                    intent32.putExtra("notification", bundle);
                    string5 = bundle.getString("messageId");
                    if (string5 != null) {
                    }
                    if (bundle.containsKey("playSound")) {
                    }
                    soundUri = getSoundUri(bundle.getString("soundName"));
                    onlyAlertOnce2.setSound(soundUri);
                    if (soundUri != null) {
                    }
                    onlyAlertOnce2.setSound(null);
                    if (!bundle.containsKey("ongoing")) {
                    }
                    onlyAlertOnce2.setOngoing(bundle.getBoolean("ongoing"));
                    if (Build.VERSION.SDK_INT >= 21) {
                    }
                    int parseInt2222 = Integer.parseInt(str3);
                    PendingIntent activity2222 = PendingIntent.getActivity(this.context, parseInt2222, intent32, Build.VERSION.SDK_INT < 23 ? 201326592 : 134217728);
                    NotificationManager notificationManager2222 = notificationManager();
                    if (bundle.containsKey("vibrate")) {
                    }
                    if (!bundle.containsKey("vibration")) {
                    }
                    if (j == 0) {
                    }
                    onlyAlertOnce2.setVibrate(new long[]{0, j});
                    if (Build.VERSION.SDK_INT >= 26) {
                    }
                    valueOf = Long.valueOf((long) bundle.getDouble("when"));
                    if (valueOf != null) {
                    }
                    onlyAlertOnce2.setUsesChronometer(bundle.getBoolean("usesChronometer", false));
                    onlyAlertOnce2.setChannelId(str);
                    onlyAlertOnce2.setContentIntent(activity2222);
                    jSONArray = bundle.getString("actions") == null ? new JSONArray(bundle.getString("actions")) : null;
                    str = str2;
                    if (jSONArray != null) {
                    }
                    str4 = str3;
                    if (this.scheduledNotificationsPersistence.getString(str4, null) != null) {
                    }
                    if (isApplicationInForeground()) {
                    }
                    Notification build2222 = onlyAlertOnce2.build();
                    build2222.defaults |= 4;
                    if (!bundle.containsKey("tag")) {
                    }
                    scheduleNextNotificationIfRepeating(bundle);
                    return;
                }
                jSONArray = bundle.getString("actions") == null ? new JSONArray(bundle.getString("actions")) : null;
                str = str2;
                if (jSONArray != null) {
                }
                str4 = str3;
                if (this.scheduledNotificationsPersistence.getString(str4, null) != null) {
                }
                if (isApplicationInForeground()) {
                }
                Notification build22222 = onlyAlertOnce2.build();
                build22222.defaults |= 4;
                if (!bundle.containsKey("tag")) {
                }
                scheduleNextNotificationIfRepeating(bundle);
                return;
            } catch (Exception e3) {
                e = e3;
                Log.e(str, "failed to send push notification", e);
                return;
            }
            i = 1;
            string = bundle.getString("visibility");
            if (string == null) {
            }
            i2 = 0;
            str = bundle.getString("channelId");
            if (str == null) {
            }
            NotificationCompat.Builder onlyAlertOnce22 = new NotificationCompat.Builder(this.context, str).setContentTitle(string8).setTicker(bundle.getString("ticker")).setVisibility(i2).setPriority(i).setAutoCancel(bundle.getBoolean("autoCancel", true)).setOnlyAlertOnce(bundle.getBoolean("onlyAlertOnce", false));
            if (Build.VERSION.SDK_INT >= 24) {
            }
            if (Build.VERSION.SDK_INT >= 26) {
            }
            if (Build.VERSION.SDK_INT >= 20) {
            }
            string2 = bundle.getString("number");
            if (string2 != null) {
            }
            string3 = bundle.getString("smallIcon");
            if (string3 == null) {
            }
            if (string3 == null) {
            }
            if (identifier == 0) {
            }
            onlyAlertOnce22.setSmallIcon(identifier);
            if (largeIconBitmap == null) {
            }
            bitmap = largeIconBitmap;
            if (bitmap != null) {
            }
            String string12222 = bundle.getString("message");
            onlyAlertOnce22.setContentText(string12222);
            string4 = bundle.getString("subText");
            if (string4 != null) {
            }
            if (bigPictureBitmap == null) {
            }
            onlyAlertOnce22.setStyle(bigText);
            Intent intent322 = new Intent(this.context, (Class<?>) mainActivityClass);
            intent322.addFlags(PropertyOptions.DELETE_EXISTING);
            bundle.putBoolean("foreground", isApplicationInForeground());
            bundle.putBoolean("userInteraction", true);
            intent322.putExtra("notification", bundle);
            string5 = bundle.getString("messageId");
            if (string5 != null) {
            }
            if (bundle.containsKey("playSound")) {
            }
            soundUri = getSoundUri(bundle.getString("soundName"));
            onlyAlertOnce22.setSound(soundUri);
            if (soundUri != null) {
            }
            onlyAlertOnce22.setSound(null);
            if (!bundle.containsKey("ongoing")) {
            }
            onlyAlertOnce22.setOngoing(bundle.getBoolean("ongoing"));
            if (Build.VERSION.SDK_INT >= 21) {
            }
            int parseInt22222 = Integer.parseInt(str3);
            PendingIntent activity22222 = PendingIntent.getActivity(this.context, parseInt22222, intent322, Build.VERSION.SDK_INT < 23 ? 201326592 : 134217728);
            NotificationManager notificationManager22222 = notificationManager();
            if (bundle.containsKey("vibrate")) {
            }
            if (!bundle.containsKey("vibration")) {
            }
            if (j == 0) {
            }
            onlyAlertOnce22.setVibrate(new long[]{0, j});
            if (Build.VERSION.SDK_INT >= 26) {
            }
            valueOf = Long.valueOf((long) bundle.getDouble("when"));
            if (valueOf != null) {
            }
            onlyAlertOnce22.setUsesChronometer(bundle.getBoolean("usesChronometer", false));
            onlyAlertOnce22.setChannelId(str);
            onlyAlertOnce22.setContentIntent(activity22222);
        } catch (Exception e4) {
            e = e4;
            str = RNPushNotification.LOG_TAG;
        }
    }

    private void scheduleNextNotificationIfRepeating(Bundle bundle) {
        long timeInMillis;
        String string = bundle.getString("repeatType");
        long j = (long) bundle.getDouble("repeatTime");
        if (string != null) {
            long j2 = (long) bundle.getDouble("fireDate");
            if (!Arrays.asList("time", "month", "week", "day", "hour", "minute").contains(string)) {
                Log.w(RNPushNotification.LOG_TAG, String.format("Invalid repeatType specified as %s", string));
                return;
            }
            if ("time".equals(string) && j <= 0) {
                Log.w(RNPushNotification.LOG_TAG, "repeatType specified as time but no repeatTime has been mentioned");
                return;
            }
            if ("time".equals(string)) {
                timeInMillis = j2 + j;
            } else {
                int repeatField = getRepeatField(string);
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(j2);
                calendar.add(repeatField, j > 0 ? (int) j : 1);
                timeInMillis = calendar.getTimeInMillis();
            }
            if (timeInMillis != 0) {
                Log.d(RNPushNotification.LOG_TAG, String.format("Repeating notification with id %s at time %s", bundle.getString("id"), Long.toString(timeInMillis)));
                bundle.putDouble("fireDate", timeInMillis);
                sendNotificationScheduled(bundle);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int getRepeatField(String repeatType) {
        char c;
        switch (repeatType.hashCode()) {
            case -1074026988:
                if (repeatType.equals("minute")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 99228:
                if (repeatType.equals("day")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 3208676:
                if (repeatType.equals("hour")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 3645428:
                if (repeatType.equals("week")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 104080000:
                if (repeatType.equals("month")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0) {
            return 2;
        }
        if (c == 1) {
            return 3;
        }
        if (c != 2) {
            return c != 3 ? 5 : 12;
        }
        return 10;
    }

    private Uri getSoundUri(String soundName) {
        int identifier;
        if (soundName == null || "default".equalsIgnoreCase(soundName)) {
            return RingtoneManager.getDefaultUri(2);
        }
        if (this.context.getResources().getIdentifier(soundName, "raw", this.context.getPackageName()) != 0) {
            identifier = this.context.getResources().getIdentifier(soundName, "raw", this.context.getPackageName());
        } else {
            identifier = this.context.getResources().getIdentifier(soundName.substring(0, soundName.lastIndexOf(46)), "raw", this.context.getPackageName());
        }
        return Uri.parse("android.resource://" + this.context.getPackageName() + "/" + identifier);
    }

    public void clearNotifications() {
        Log.i(RNPushNotification.LOG_TAG, "Clearing alerts from the notification centre");
        notificationManager().cancelAll();
    }

    public void clearNotification(String tag, int notificationID) {
        Log.i(RNPushNotification.LOG_TAG, "Clearing notification: " + notificationID);
        NotificationManager notificationManager = notificationManager();
        if (tag != null) {
            notificationManager.cancel(tag, notificationID);
        } else {
            notificationManager.cancel(notificationID);
        }
    }

    public void clearDeliveredNotifications(ReadableArray identifiers) {
        NotificationManager notificationManager = notificationManager();
        for (int i = 0; i < identifiers.size(); i++) {
            String string = identifiers.getString(i);
            Log.i(RNPushNotification.LOG_TAG, "Removing notification with id " + string);
            notificationManager.cancel(Integer.parseInt(string));
        }
    }

    public WritableArray getDeliveredNotifications() {
        WritableArray createArray = Arguments.createArray();
        if (Build.VERSION.SDK_INT < 23) {
            return createArray;
        }
        StatusBarNotification[] activeNotifications = notificationManager().getActiveNotifications();
        Log.i(RNPushNotification.LOG_TAG, "Found " + activeNotifications.length + " delivered notifications");
        for (StatusBarNotification statusBarNotification : activeNotifications) {
            Notification notification = statusBarNotification.getNotification();
            Bundle bundle = notification.extras;
            WritableMap createMap = Arguments.createMap();
            createMap.putString("identifier", "" + statusBarNotification.getId());
            createMap.putString("title", bundle.getString(NotificationCompat.EXTRA_TITLE));
            createMap.putString("body", bundle.getString(NotificationCompat.EXTRA_TEXT));
            createMap.putString("tag", statusBarNotification.getTag());
            createMap.putString("group", notification.getGroup());
            createArray.pushMap(createMap);
        }
        return createArray;
    }

    public WritableArray getScheduledLocalNotifications() {
        WritableArray createArray = Arguments.createArray();
        Iterator<Map.Entry<String, ?>> it = this.scheduledNotificationsPersistence.getAll().entrySet().iterator();
        while (it.hasNext()) {
            try {
                RNPushNotificationAttributes fromJson = RNPushNotificationAttributes.fromJson(it.next().getValue().toString());
                WritableMap createMap = Arguments.createMap();
                createMap.putString("title", fromJson.getTitle());
                createMap.putString("message", fromJson.getMessage());
                createMap.putString("number", fromJson.getNumber());
                createMap.putDouble("date", fromJson.getFireDate());
                createMap.putString("id", fromJson.getId());
                createMap.putString("repeatInterval", fromJson.getRepeatType());
                createMap.putString("soundName", fromJson.getSound());
                createMap.putString("data", fromJson.getUserInfo());
                createArray.pushMap(createMap);
            } catch (JSONException e) {
                Log.e(RNPushNotification.LOG_TAG, e.getMessage());
            }
        }
        return createArray;
    }

    public void cancelAllScheduledNotifications() {
        Log.i(RNPushNotification.LOG_TAG, "Cancelling all notifications");
        Iterator<String> it = this.scheduledNotificationsPersistence.getAll().keySet().iterator();
        while (it.hasNext()) {
            cancelScheduledNotification(it.next());
        }
    }

    public void cancelScheduledNotification(String notificationIDString) {
        Log.i(RNPushNotification.LOG_TAG, "Cancelling notification: " + notificationIDString);
        Bundle bundle = new Bundle();
        bundle.putString("id", notificationIDString);
        PendingIntent scheduleNotificationIntent = toScheduleNotificationIntent(bundle);
        if (scheduleNotificationIntent != null) {
            getAlarmManager().cancel(scheduleNotificationIntent);
        }
        if (this.scheduledNotificationsPersistence.contains(notificationIDString)) {
            SharedPreferences.Editor edit = this.scheduledNotificationsPersistence.edit();
            edit.remove(notificationIDString);
            edit.apply();
        } else {
            Log.w(RNPushNotification.LOG_TAG, "Unable to find notification " + notificationIDString);
        }
        try {
            notificationManager().cancel(Integer.parseInt(notificationIDString));
        } catch (Exception e) {
            Log.e(RNPushNotification.LOG_TAG, "Unable to parse Notification ID " + notificationIDString, e);
        }
    }

    private NotificationManager notificationManager() {
        return (NotificationManager) this.context.getSystemService("notification");
    }

    public List<String> listChannels() {
        NotificationManager notificationManager;
        ArrayList arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT < 26 || (notificationManager = notificationManager()) == null) {
            return arrayList;
        }
        Iterator<NotificationChannel> it = notificationManager.getNotificationChannels().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getId());
        }
        return arrayList;
    }

    public boolean channelBlocked(String channel_id) {
        NotificationManager notificationManager;
        NotificationChannel notificationChannel;
        return Build.VERSION.SDK_INT >= 26 && (notificationManager = notificationManager()) != null && (notificationChannel = notificationManager.getNotificationChannel(channel_id)) != null && notificationChannel.getImportance() == 0;
    }

    public boolean channelExists(String channel_id) {
        NotificationManager notificationManager;
        return (Build.VERSION.SDK_INT < 26 || (notificationManager = notificationManager()) == null || notificationManager.getNotificationChannel(channel_id) == null) ? false : true;
    }

    public void deleteChannel(String channel_id) {
        NotificationManager notificationManager;
        if (Build.VERSION.SDK_INT >= 26 && (notificationManager = notificationManager()) != null) {
            notificationManager.deleteNotificationChannel(channel_id);
        }
    }

    private boolean checkOrCreateChannel(NotificationManager manager, String channel_id, String channel_name, String channel_description, Uri soundUri, int importance, long[] vibratePattern) {
        if (Build.VERSION.SDK_INT < 26 || manager == null) {
            return false;
        }
        NotificationChannel notificationChannel = manager.getNotificationChannel(channel_id);
        if ((notificationChannel != null || channel_name == null || channel_description == null) && (notificationChannel == null || ((channel_name == null || channel_name.equals(notificationChannel.getName())) && (channel_description == null || channel_description.equals(notificationChannel.getDescription()))))) {
            return false;
        }
        NotificationChannel notificationChannel2 = new NotificationChannel(channel_id, channel_name, importance);
        notificationChannel2.setDescription(channel_description);
        notificationChannel2.enableLights(true);
        notificationChannel2.enableVibration(vibratePattern != null);
        notificationChannel2.setVibrationPattern(vibratePattern);
        if (soundUri != null) {
            notificationChannel2.setSound(soundUri, new AudioAttributes.Builder().setContentType(4).setUsage(5).build());
        } else {
            notificationChannel2.setSound(null, null);
        }
        manager.createNotificationChannel(notificationChannel2);
        return true;
    }

    public boolean createChannel(ReadableMap channelInfo) {
        boolean z = false;
        if (Build.VERSION.SDK_INT < 26) {
            return false;
        }
        String string = channelInfo.getString("channelId");
        String string2 = channelInfo.getString("channelName");
        String string3 = channelInfo.hasKey("channelDescription") ? channelInfo.getString("channelDescription") : "";
        boolean z2 = !channelInfo.hasKey("playSound") || channelInfo.getBoolean("playSound");
        String string4 = channelInfo.hasKey("soundName") ? channelInfo.getString("soundName") : "default";
        int i = channelInfo.hasKey("importance") ? channelInfo.getInt("importance") : 4;
        if (channelInfo.hasKey("vibrate") && channelInfo.getBoolean("vibrate")) {
            z = true;
        }
        return checkOrCreateChannel(notificationManager(), string, string2, string3, z2 ? getSoundUri(string4) : null, i, z ? new long[]{0, 300} : null);
    }

    public boolean isApplicationInForeground() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) this.context.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.processName.equals(this.context.getPackageName()) && runningAppProcessInfo.importance == 100 && runningAppProcessInfo.pkgList.length > 0) {
                return true;
            }
        }
        return false;
    }
}
