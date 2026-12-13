package io.capawesome.capacitorjs.plugins.firebase.messaging;

import android.app.Notification;
import android.app.NotificationChannel;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewCompat;
import com.android.plugins.Permissions$$ExternalSyntheticApiModelOutline0;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.share.internal.ShareConstants;
import com.getcapacitor.JSObject;
import com.getcapacitor.Logger;
import com.getcapacitor.PluginCall;
import com.getcapacitor.util.WebColor;
import com.google.firebase.messaging.Constants;
import com.google.firebase.messaging.RemoteMessage;

/* loaded from: classes2.dex */
public class FirebaseMessagingHelper {
    public static JSObject createNotificationResult(RemoteMessage remoteMessage) {
        JSObject jSObject = new JSObject();
        jSObject.put("id", remoteMessage.getMessageId());
        JSObject jSObject2 = new JSObject();
        for (String str : remoteMessage.getData().keySet()) {
            jSObject2.put(str, (Object) remoteMessage.getData().get(str));
        }
        jSObject.put("data", (Object) jSObject2);
        RemoteMessage.Notification notification = remoteMessage.getNotification();
        if (notification != null) {
            jSObject.put(ShareConstants.WEB_DIALOG_PARAM_TITLE, notification.getTitle());
            jSObject.put("body", notification.getBody());
            jSObject.put("clickAction", notification.getClickAction());
            jSObject.put(ViewHierarchyConstants.TAG_KEY, notification.getTag());
            Uri link = notification.getLink();
            if (link != null) {
                jSObject.put("link", link.toString());
            }
        }
        return jSObject;
    }

    public static JSObject createNotificationResult(Bundle bundle) {
        JSObject jSObject = new JSObject();
        JSObject jSObject2 = new JSObject();
        for (String str : bundle.keySet()) {
            if (str.equals(Constants.MessagePayloadKeys.MSGID)) {
                jSObject.put("id", "" + bundle.get(str).toString());
            } else {
                jSObject2.put(str, bundle.get(str));
            }
        }
        jSObject.put("data", (Object) jSObject2);
        return jSObject;
    }

    public static JSObject createNotificationResult(StatusBarNotification statusBarNotification) {
        JSObject jSObject = new JSObject();
        jSObject.put("id", "" + statusBarNotification.getId());
        jSObject.put(ViewHierarchyConstants.TAG_KEY, statusBarNotification.getTag());
        Notification notification = statusBarNotification.getNotification();
        if (notification != null) {
            jSObject.put(ShareConstants.WEB_DIALOG_PARAM_TITLE, (Object) notification.extras.getCharSequence(NotificationCompat.EXTRA_TITLE));
            jSObject.put("body", (Object) notification.extras.getCharSequence(NotificationCompat.EXTRA_TEXT));
            JSObject jSObject2 = new JSObject();
            for (String str : notification.extras.keySet()) {
                jSObject2.put(str, notification.extras.get(str));
            }
            jSObject.put("data", (Object) jSObject2);
        }
        return jSObject;
    }

    public static NotificationChannel createNotificationChannelFromPluginCall(PluginCall pluginCall, String str) {
        String string;
        String string2 = pluginCall.getString("id");
        if (string2 == null || (string = pluginCall.getString("name")) == null) {
            return null;
        }
        int intValue = pluginCall.getInt("importance", 3).intValue();
        String string3 = pluginCall.getString("description", "");
        int intValue2 = pluginCall.getInt("visibility", 1).intValue();
        boolean booleanValue = pluginCall.getBoolean("vibrate", false).booleanValue();
        boolean booleanValue2 = pluginCall.getBoolean("lights", false).booleanValue();
        String string4 = pluginCall.getString("lightColor", null);
        String string5 = pluginCall.getString("sound", null);
        NotificationChannel m = Permissions$$ExternalSyntheticApiModelOutline0.m(string2, string, intValue);
        m.setDescription(string3);
        m.setLockscreenVisibility(intValue2);
        m.enableVibration(booleanValue);
        m.enableLights(booleanValue2);
        if (string4 != null) {
            try {
                m.setLightColor(WebColor.parseColor(string4));
            } catch (Exception e) {
                Logger.error("FirebaseMessaging", "setLightColor failed.", e);
            }
        }
        if (string5 != null && !string5.isEmpty()) {
            if (string5.contains(".")) {
                string5 = string5.substring(0, string5.lastIndexOf(46));
            }
            m.setSound(Uri.parse("android.resource://" + str + "/raw/" + string5), new AudioAttributes.Builder().setContentType(4).setUsage(5).build());
        }
        return m;
    }

    public static JSObject createChannelResult(NotificationChannel notificationChannel) {
        String id;
        CharSequence name;
        String description;
        int importance;
        int lockscreenVisibility;
        Uri sound;
        boolean shouldVibrate;
        boolean shouldShowLights;
        int lightColor;
        JSObject jSObject = new JSObject();
        id = notificationChannel.getId();
        jSObject.put("id", id);
        name = notificationChannel.getName();
        jSObject.put("name", (Object) name);
        description = notificationChannel.getDescription();
        jSObject.put("description", description);
        importance = notificationChannel.getImportance();
        jSObject.put("importance", importance);
        lockscreenVisibility = notificationChannel.getLockscreenVisibility();
        jSObject.put("visibility", lockscreenVisibility);
        sound = notificationChannel.getSound();
        jSObject.put("sound", (Object) sound);
        shouldVibrate = notificationChannel.shouldVibrate();
        jSObject.put("vibration", shouldVibrate);
        shouldShowLights = notificationChannel.shouldShowLights();
        jSObject.put("lights", shouldShowLights);
        lightColor = notificationChannel.getLightColor();
        jSObject.put("lightColor", String.format("#%06X", Integer.valueOf(lightColor & ViewCompat.MEASURED_SIZE_MASK)));
        return jSObject;
    }
}
