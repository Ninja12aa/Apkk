package com.onesignal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.onesignal.OneSignal;
import com.onesignal.OneSignalRestClient;
import com.onesignal.influence.domain.OSInfluence;
import com.onesignal.outcomes.OSOutcomeConstants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class FocusTimeController {
    private OSLogger logger;
    private OSFocusTimeProcessorFactory processorFactory;

    @Nullable
    private Long timeFocusedAtMs;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public enum FocusEventType {
        BACKGROUND,
        END_SESSION
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class FocusTimeProcessorAttributed extends FocusTimeProcessorBase {
        /* JADX INFO: Access modifiers changed from: package-private */
        public FocusTimeProcessorAttributed() {
            this.MIN_ON_FOCUS_TIME_SEC = 1L;
            this.PREF_KEY_FOR_UNSENT_TIME = OneSignalPrefs.PREFS_OS_UNSENT_ATTRIBUTED_ACTIVE_TIME;
        }

        @Override // com.onesignal.FocusTimeController.FocusTimeProcessorBase
        protected void additionalFieldsToAddToOnFocusPayload(@NonNull JSONObject jSONObject) {
            OneSignal.getSessionManager().addSessionIds(jSONObject, getInfluences());
        }

        @Override // com.onesignal.FocusTimeController.FocusTimeProcessorBase
        protected List<OSInfluence> getInfluences() {
            ArrayList arrayList = new ArrayList();
            Iterator<String> it = OneSignalPrefs.getStringSet(OneSignalPrefs.PREFS_ONESIGNAL, OneSignalPrefs.PREFS_OS_ATTRIBUTED_INFLUENCES, new HashSet()).iterator();
            while (it.hasNext()) {
                try {
                    arrayList.add(new OSInfluence(it.next()));
                } catch (JSONException e6) {
                    OneSignal.Log(OneSignal.LOG_LEVEL.ERROR, getClass().getSimpleName() + ": error generation OSInfluence from json object: " + e6);
                }
            }
            return arrayList;
        }

        @Override // com.onesignal.FocusTimeController.FocusTimeProcessorBase
        protected void saveInfluences(List<OSInfluence> list) {
            HashSet hashSet = new HashSet();
            Iterator<OSInfluence> it = list.iterator();
            while (it.hasNext()) {
                try {
                    hashSet.add(it.next().toJSONString());
                } catch (JSONException e6) {
                    OneSignal.Log(OneSignal.LOG_LEVEL.ERROR, getClass().getSimpleName() + ": error generation json object OSInfluence: " + e6);
                }
            }
            OneSignalPrefs.saveStringSet(OneSignalPrefs.PREFS_ONESIGNAL, OneSignalPrefs.PREFS_OS_ATTRIBUTED_INFLUENCES, hashSet);
        }

        @Override // com.onesignal.FocusTimeController.FocusTimeProcessorBase
        protected void sendTime(@NonNull FocusEventType focusEventType) {
            OneSignal.onesignalLog(OneSignal.LOG_LEVEL.DEBUG, getClass().getSimpleName() + " sendTime with: " + focusEventType);
            if (focusEventType.equals(FocusEventType.END_SESSION)) {
                syncOnFocusTime();
            } else {
                OSSyncService.getInstance().scheduleSyncTask(OneSignal.appContext);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FocusTimeController(OSFocusTimeProcessorFactory oSFocusTimeProcessorFactory, OSLogger oSLogger) {
        this.processorFactory = oSFocusTimeProcessorFactory;
        this.logger = oSLogger;
    }

    @Nullable
    private Long getTimeFocusedElapsed() {
        if (this.timeFocusedAtMs == null) {
            return null;
        }
        long elapsedRealtime = (long) (((OneSignal.getTime().getElapsedRealtime() - this.timeFocusedAtMs.longValue()) / 1000.0d) + 0.5d);
        if (elapsedRealtime < 1 || elapsedRealtime > 86400) {
            return null;
        }
        return Long.valueOf(elapsedRealtime);
    }

    private boolean giveProcessorsValidFocusTime(@NonNull List<OSInfluence> list, @NonNull FocusEventType focusEventType) {
        Long timeFocusedElapsed = getTimeFocusedElapsed();
        if (timeFocusedElapsed != null) {
            this.processorFactory.getTimeProcessorWithInfluences(list).addTime(timeFocusedElapsed.longValue(), list, focusEventType);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void appBackgrounded() {
        this.logger.debug("Application backgrounded focus time: " + this.timeFocusedAtMs);
        this.processorFactory.getTimeProcessorSaved().sendUnsentTimeNow();
        this.timeFocusedAtMs = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void appForegrounded() {
        this.timeFocusedAtMs = Long.valueOf(OneSignal.getTime().getElapsedRealtime());
        this.logger.debug("Application foregrounded focus time: " + this.timeFocusedAtMs);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void appStopped() {
        Long timeFocusedElapsed = getTimeFocusedElapsed();
        this.logger.debug("Application stopped focus time: " + this.timeFocusedAtMs + " timeElapsed: " + timeFocusedElapsed);
        if (timeFocusedElapsed == null) {
            return;
        }
        List<OSInfluence> sessionInfluences = OneSignal.getSessionManager().getSessionInfluences();
        this.processorFactory.getTimeProcessorWithInfluences(sessionInfluences).saveUnsentActiveData(timeFocusedElapsed.longValue(), sessionInfluences);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void doBlockingBackgroundSyncOfUnsentTime() {
        if (!OneSignal.isInForeground()) {
            this.processorFactory.getTimeProcessorSaved().syncUnsentTimeFromSyncJob();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onSessionEnded(@NonNull List<OSInfluence> list) {
        FocusEventType focusEventType = FocusEventType.END_SESSION;
        if (!giveProcessorsValidFocusTime(list, focusEventType)) {
            this.processorFactory.getTimeProcessorWithInfluences(list).sendUnsentTimeNow(focusEventType);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class FocusTimeProcessorBase {
        protected long MIN_ON_FOCUS_TIME_SEC;

        @NonNull
        protected String PREF_KEY_FOR_UNSENT_TIME;

        @Nullable
        private Long unsentActiveTime = null;

        @NonNull
        private final AtomicBoolean runningOnFocusTime = new AtomicBoolean();

        FocusTimeProcessorBase() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addTime(long j6, @NonNull List<OSInfluence> list, @NonNull FocusEventType focusEventType) {
            saveUnsentActiveData(j6, list);
            sendUnsentTimeNow(focusEventType);
        }

        @NonNull
        private JSONObject generateOnFocusPayload(long j6) {
            JSONObject put = new JSONObject().put(OSOutcomeConstants.APP_ID, OneSignal.getSavedAppId()).put("type", 1).put("state", "ping").put("active_time", j6).put(OSOutcomeConstants.DEVICE_TYPE, new OSUtils().getDeviceType());
            OneSignal.addNetType(put);
            return put;
        }

        private long getUnsentActiveTime() {
            if (this.unsentActiveTime == null) {
                this.unsentActiveTime = Long.valueOf(OneSignalPrefs.getLong(OneSignalPrefs.PREFS_ONESIGNAL, this.PREF_KEY_FOR_UNSENT_TIME, 0L));
            }
            OneSignal.Log(OneSignal.LOG_LEVEL.DEBUG, getClass().getSimpleName() + ":getUnsentActiveTime: " + this.unsentActiveTime);
            return this.unsentActiveTime.longValue();
        }

        private boolean hasMinSyncTime() {
            if (getUnsentActiveTime() >= this.MIN_ON_FOCUS_TIME_SEC) {
                return true;
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void saveUnsentActiveData(long j6, @NonNull List<OSInfluence> list) {
            OneSignal.Log(OneSignal.LOG_LEVEL.DEBUG, getClass().getSimpleName() + ":saveUnsentActiveData with lastFocusTimeInfluences: " + list.toString());
            long unsentActiveTime = getUnsentActiveTime() + j6;
            saveInfluences(list);
            saveUnsentActiveTime(unsentActiveTime);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void saveUnsentActiveTime(long j6) {
            this.unsentActiveTime = Long.valueOf(j6);
            OneSignal.Log(OneSignal.LOG_LEVEL.DEBUG, getClass().getSimpleName() + ":saveUnsentActiveTime: " + this.unsentActiveTime);
            OneSignalPrefs.saveLong(OneSignalPrefs.PREFS_ONESIGNAL, this.PREF_KEY_FOR_UNSENT_TIME, j6);
        }

        private void sendOnFocus(long j6) {
            try {
                OneSignal.Log(OneSignal.LOG_LEVEL.DEBUG, getClass().getSimpleName() + ":sendOnFocus with totalTimeActive: " + j6);
                JSONObject generateOnFocusPayload = generateOnFocusPayload(j6);
                additionalFieldsToAddToOnFocusPayload(generateOnFocusPayload);
                sendOnFocusToPlayer(OneSignal.getUserId(), generateOnFocusPayload);
                if (OneSignal.hasEmailId()) {
                    sendOnFocusToPlayer(OneSignal.getEmailId(), generateOnFocusPayload(j6));
                }
                if (OneSignal.hasSMSlId()) {
                    sendOnFocusToPlayer(OneSignal.getSMSId(), generateOnFocusPayload(j6));
                }
                saveInfluences(new ArrayList());
            } catch (JSONException e6) {
                OneSignal.Log(OneSignal.LOG_LEVEL.ERROR, "Generating on_focus:JSON Failed.", e6);
            }
        }

        private void sendOnFocusToPlayer(@NonNull String str, @NonNull JSONObject jSONObject) {
            OneSignalRestClient.postSync("players/" + str + "/on_focus", jSONObject, new OneSignalRestClient.ResponseHandler() { // from class: com.onesignal.FocusTimeController.FocusTimeProcessorBase.1
                @Override // com.onesignal.OneSignalRestClient.ResponseHandler
                void onFailure(int i6, String str2, Throwable th) {
                    OneSignal.logHttpError("sending on_focus Failed", i6, th, str2);
                }

                @Override // com.onesignal.OneSignalRestClient.ResponseHandler
                void onSuccess(String str2) {
                    FocusTimeProcessorBase.this.saveUnsentActiveTime(0L);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void sendUnsentTimeNow() {
            List<OSInfluence> influences = getInfluences();
            long unsentActiveTime = getUnsentActiveTime();
            OneSignal.Log(OneSignal.LOG_LEVEL.DEBUG, getClass().getSimpleName() + ":sendUnsentTimeNow with time: " + unsentActiveTime + " and influences: " + influences.toString());
            sendUnsentTimeNow(FocusEventType.BACKGROUND);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void syncUnsentTimeFromSyncJob() {
            if (hasMinSyncTime()) {
                syncOnFocusTime();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public abstract List<OSInfluence> getInfluences();

        protected abstract void saveInfluences(List<OSInfluence> list);

        protected abstract void sendTime(@NonNull FocusEventType focusEventType);

        @WorkerThread
        protected void syncOnFocusTime() {
            if (this.runningOnFocusTime.get()) {
                return;
            }
            synchronized (this.runningOnFocusTime) {
                try {
                    this.runningOnFocusTime.set(true);
                    if (hasMinSyncTime()) {
                        sendOnFocus(getUnsentActiveTime());
                    }
                    this.runningOnFocusTime.set(false);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        protected void syncUnsentTimeOnBackgroundEvent() {
            if (!hasMinSyncTime()) {
                return;
            }
            OSSyncService.getInstance().scheduleSyncTask(OneSignal.appContext);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void sendUnsentTimeNow(FocusEventType focusEventType) {
            if (!OneSignal.hasUserId()) {
                OneSignal.Log(OneSignal.LOG_LEVEL.WARN, getClass().getSimpleName() + ":sendUnsentTimeNow not possible due to user id null");
                return;
            }
            sendTime(focusEventType);
        }

        protected void additionalFieldsToAddToOnFocusPayload(@NonNull JSONObject jSONObject) {
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class FocusTimeProcessorUnattributed extends FocusTimeProcessorBase {
        /* JADX INFO: Access modifiers changed from: package-private */
        public FocusTimeProcessorUnattributed() {
            this.MIN_ON_FOCUS_TIME_SEC = 60L;
            this.PREF_KEY_FOR_UNSENT_TIME = OneSignalPrefs.PREFS_GT_UNSENT_ACTIVE_TIME;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.onesignal.FocusTimeController.FocusTimeProcessorBase
        public List<OSInfluence> getInfluences() {
            return new ArrayList();
        }

        @Override // com.onesignal.FocusTimeController.FocusTimeProcessorBase
        protected void sendTime(@NonNull FocusEventType focusEventType) {
            OneSignal.onesignalLog(OneSignal.LOG_LEVEL.DEBUG, getClass().getSimpleName() + " sendTime with: " + focusEventType);
            if (focusEventType.equals(FocusEventType.END_SESSION)) {
                return;
            }
            syncUnsentTimeOnBackgroundEvent();
        }

        @Override // com.onesignal.FocusTimeController.FocusTimeProcessorBase
        protected void saveInfluences(List<OSInfluence> list) {
        }
    }
}
