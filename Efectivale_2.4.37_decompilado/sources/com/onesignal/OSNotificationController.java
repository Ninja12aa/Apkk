package com.onesignal;

import android.content.Context;
import androidx.annotation.Nullable;
import com.onesignal.OneSignal;
import org.json.JSONObject;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class OSNotificationController {
    private static final String EXTENSION_SERVICE_META_DATA_TAG_NAME = "com.onesignal.NotificationServiceExtension";
    static final String GOOGLE_SENT_TIME_KEY = "google.sent_time";
    static final String GOOGLE_TTL_KEY = "google.ttl";
    private boolean fromBackgroundLogic;
    private final OSNotificationGenerationJob notificationJob;
    private boolean restoring;

    /* JADX INFO: Access modifiers changed from: package-private */
    public OSNotificationController(OSNotificationGenerationJob oSNotificationGenerationJob, boolean z6, boolean z7) {
        this.restoring = z6;
        this.fromBackgroundLogic = z7;
        this.notificationJob = oSNotificationGenerationJob;
    }

    private OSNotificationGenerationJob createNotificationJobFromCurrent(Context context, OSNotification oSNotification, JSONObject jSONObject, Long l6) {
        OSNotificationGenerationJob oSNotificationGenerationJob = new OSNotificationGenerationJob(context);
        oSNotificationGenerationJob.setJsonPayload(jSONObject);
        oSNotificationGenerationJob.setShownTimeStamp(l6);
        oSNotificationGenerationJob.setRestoring(this.restoring);
        oSNotificationGenerationJob.setNotification(oSNotification);
        return oSNotificationGenerationJob;
    }

    private void notDisplayNotificationLogic(OSNotification oSNotification) {
        this.notificationJob.setNotification(oSNotification);
        if (this.restoring) {
            NotificationBundleProcessor.markNotificationAsDismissed(this.notificationJob);
            return;
        }
        this.notificationJob.setIsNotificationToDisplay(false);
        NotificationBundleProcessor.processNotification(this.notificationJob, true, false);
        OneSignal.handleNotificationReceived(this.notificationJob);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void setupNotificationServiceExtension(Context context) {
        String manifestMeta = OSUtils.getManifestMeta(context, EXTENSION_SERVICE_META_DATA_TAG_NAME);
        if (manifestMeta == null) {
            OneSignal.onesignalLog(OneSignal.LOG_LEVEL.VERBOSE, "No class found, not setting up OSRemoteNotificationReceivedHandler");
            return;
        }
        OneSignal.onesignalLog(OneSignal.LOG_LEVEL.VERBOSE, "Found class: " + manifestMeta + ", attempting to call constructor");
        try {
            Object newInstance = Class.forName(manifestMeta).newInstance();
            if ((newInstance instanceof OneSignal.OSRemoteNotificationReceivedHandler) && OneSignal.remoteNotificationReceivedHandler == null) {
                OneSignal.setRemoteNotificationReceivedHandler((OneSignal.OSRemoteNotificationReceivedHandler) newInstance);
            }
        } catch (ClassNotFoundException e6) {
            e6.printStackTrace();
        } catch (IllegalAccessException e7) {
            e7.printStackTrace();
        } catch (InstantiationException e8) {
            e8.printStackTrace();
        }
    }

    public OSNotificationGenerationJob getNotificationJob() {
        return this.notificationJob;
    }

    public OSNotificationReceivedEvent getNotificationReceivedEvent() {
        return new OSNotificationReceivedEvent(this, this.notificationJob.getNotification());
    }

    public boolean isFromBackgroundLogic() {
        return this.fromBackgroundLogic;
    }

    public boolean isNotificationWithinTTL() {
        if (!OneSignal.getRemoteParamController().isRestoreTTLFilterActive()) {
            return true;
        }
        if (this.notificationJob.getNotification().getSentTime() + this.notificationJob.getNotification().getTtl() > OneSignal.getTime().getCurrentTimeMillis() / 1000) {
            return true;
        }
        return false;
    }

    public boolean isRestoring() {
        return this.restoring;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void processNotification(OSNotification oSNotification, @Nullable OSNotification oSNotification2) {
        if (oSNotification2 != null) {
            boolean isStringNotEmpty = OSUtils.isStringNotEmpty(oSNotification2.getBody());
            boolean isNotificationWithinTTL = isNotificationWithinTTL();
            if (isStringNotEmpty && isNotificationWithinTTL) {
                this.notificationJob.setNotification(oSNotification2);
                NotificationBundleProcessor.processJobForDisplay(this, this.fromBackgroundLogic);
            } else {
                notDisplayNotificationLogic(oSNotification);
            }
            if (this.restoring) {
                OSUtils.sleep(100);
                return;
            }
            return;
        }
        notDisplayNotificationLogic(oSNotification);
    }

    public void setFromBackgroundLogic(boolean z6) {
        this.fromBackgroundLogic = z6;
    }

    public void setRestoring(boolean z6) {
        this.restoring = z6;
    }

    public String toString() {
        return "OSNotificationController{notificationJob=" + this.notificationJob + ", isRestoring=" + this.restoring + ", isBackgroundLogic=" + this.fromBackgroundLogic + '}';
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public OSNotificationController(Context context, OSNotification oSNotification, JSONObject jSONObject, boolean z6, boolean z7, Long l6) {
        this.restoring = z6;
        this.fromBackgroundLogic = z7;
        this.notificationJob = createNotificationJobFromCurrent(context, oSNotification, jSONObject, l6);
    }
}
