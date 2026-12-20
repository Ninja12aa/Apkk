package com.medallia.digital.mobilesdk;

import android.app.Activity;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Pair;
import com.huawei.hms.android.SystemUtils;
import com.huawei.hms.api.ConnectionResult;
import io.flutter.Build;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class AnalyticsBridge extends Observable implements InterfaceC2533g4 {
    private static final String ANALYTICS_TABLE_SIZE = "analyticsSize";
    private static final String CLEAR_DATA = "clearData";
    private static final String JSON_ACTION = "action";
    private static final String JSON_ACTION_BUTTONS_ENABLED = "actionButtonsEnabled";
    private static final String JSON_ACTIVITY_NAME = "activityName";
    private static final String JSON_APPEARANCE_MODE = "appearanceMode";
    private static final String JSON_APP_RATING_ID = "appRatingId";
    private static final String JSON_CUSTOM_PARAMETER_NAME = "customParameterName";
    private static final String JSON_CUSTOM_PARAMETER_NAMES = "customParameterNames";
    private static final String JSON_DB_SIZE = "dbSize";
    private static final String JSON_DEFERRED_REASON = "deferredReason";
    private static final String JSON_DELAY = "delay";
    private static final String JSON_DELIVERED_TIMESTAMP = "deliveredTimestamp";
    private static final String JSON_DURATION = "duration";
    private static final String JSON_END_TIME = "endTime";
    private static final String JSON_ENGAGEMENT_ID = "engagementId";
    private static final String JSON_ENGAGEMENT_TYPE = "engagementType";
    private static final String JSON_ERROR_CODE = "errorCode";
    private static final String JSON_ERROR_MESSAGE = "errorMessage";
    private static final String JSON_FEEDBACK_CLIENT_CORRELATION_ID = "feedbackClientCorrelationId";
    private static final String JSON_FEEDBACK_UUID = "feedbackUUID";
    private static final String JSON_FILE_PATH = "filePath";
    private static final String JSON_FORMS_RESOURCES_SIZE = "formsResourcesSize";
    private static final String JSON_FORM_ID = "formId";
    private static final String JSON_FORM_LOADING_TIME = "formLoadingTime";
    private static final String JSON_FORM_LOCALE_DISPLAY = "formLocaleDisplay";
    private static final String JSON_FORM_LOCALE_SET = "formLocaleSet";
    private static final String JSON_FORM_STATUS = "formStatus";
    private static final String JSON_FORM_TIME_TO_DISPLAY = "timeToDisplay";
    private static final String JSON_FORM_TRIGGER_TYPE = "formTriggerType";
    private static final String JSON_FORM_VIEW_TYPE = "formViewType";
    private static final String JSON_ID = "id";
    private static final String JSON_INITIATOR = "initiator";
    private static final String JSON_INTERFACE_TYPE = "interfaceType";
    private static final String JSON_INVITATION_SKIPPED_REASON = "invitationSkippedReason";
    private static final String JSON_INVITATION_TYPE = "invitationType";
    private static final String JSON_INVITE_TYPE = "inviteType";
    private static final String JSON_IS_FAST_LOADING_FORM = "isFastLoadingForm";
    private static final String JSON_IS_USER_ID_EMPTY = "isUserIdEmpty";
    private static final String JSON_IS_VALID = "isValid";
    private static final String JSON_KILLED_OS_VERSION = "killedOsVersion";
    private static final String JSON_KILLED_SDK_VERSION = "killedSdkVersion";
    private static final String JSON_KILL_SDK_TIMESTAMP = "killSdkTimestamp";
    private static final String JSON_LAST_SUBMIT_TIMESTAMP = "lastSubmitTimestamp";
    private static final String JSON_LOCALE = "locale";
    private static final String JSON_LOG_LEVEL = "logLevel";
    private static final String JSON_MEDIA_CAPTURE_CLIENT_CORRELATION_ID = "mediaCaptureClientCorrelationId";
    private static final String JSON_MEDIA_CHANNEL_ID = "channelId";
    private static final String JSON_MEDIA_TYPE_CAPTURE = "mediaTypeCapture";
    private static final String JSON_METHOD = "method";
    private static final String JSON_NUMBER_OF_FEEDBACKS = "numberOfFeedbacks";
    private static final String JSON_NUMBER_OF_RETRIES = "numberOfRetries";
    private static final String JSON_PAYLOAD_SIZE = "payloadSizeInKB";
    private static final String JSON_PREVIOUS_SESSION_ID = "previousSessionId";
    private static final String JSON_PRE_INIT = "preInit";
    private static final String JSON_REASON = "reason";
    private static final String JSON_RELOADING_FORM_NUMBER = "reloadingFormNumber";
    private static final String JSON_RESPONSE_CODE = "responseCode";
    private static final String JSON_RESTORE_TIME = "restoreTime";
    private static final String JSON_RESULT = "result";
    private static final String JSON_RESULT_FROM_JS = "resultFromJs";
    private static final String JSON_SESSION_INACTIVITY_TIME = "sessionInactivityTime";
    private static final String JSON_START_TIME = "startTime";
    private static final String JSON_STATUS = "status";
    private static final String JSON_STICKY_MODE = "stickyMode";
    private static final String JSON_SUBMISSION_BLOCK_REASON = "blockReason";
    private static final String JSON_SUBMISSION_TRIGGER = "submissionTrigger";
    private static final String JSON_SUBMITTED_TIMESTAMP = "submittedTimestamp";
    private static final String JSON_TARGET_ENGINE_SIZE = "targetEngineSize";
    private static final String JSON_TEMPLATES_SIZE = "templatesSize";
    private static final String JSON_TIMESTAMP_LAST_CACHED_DATA = "timestampLastCachedData";
    private static final String JSON_TIME_IN_BACKGROUND = "timeInBackground";
    private static final String JSON_TOTAL_DIRECTORY_SIZE = "totalDirectorySize";
    private static final String JSON_TYP_CLOSE_BUTTON = "closeButtonSelected";
    private static final String JSON_TYP_IMAGE = "image";
    private static final String JSON_URL = "url";
    private static final String UJ_TABLE_SIZE = "ujSize";
    private static AnalyticsBridge instance;
    private boolean isDigitalAnalyticsEnabled;
    private boolean isSdkRunning;
    private final ArrayList<C2552k> pendingEvents = new ArrayList<>();
    private final ArrayList<Pair<a, JSONObject>> preInitEvents = new ArrayList<>();
    private final C2546j analyticsGenerator = new C2546j();
    private boolean isTreResourceReady = false;
    private boolean isFormResourcesReady = false;

    public enum a {
        init,
        initCallback,
        initOfflineMechanism,
        disableIntercept,
        enableIntercept,
        logger,
        setCustomParameter,
        setCustomParameters,
        updateCustomLocale,
        internalError,
        crash,
        setActivity,
        stopSDK,
        revertStopSDK,
        setFormListener,
        setFeedbackListener,
        setInvitationListener,
        setInterceptListener,
        setCustomInterceptListener,
        setCustomFormListener,
        preloadMechanism,
        deleteStorage,
        restoreFromKillSDK,
        setCustomAppearance,
        restClient,
        setUserId,
        setTouchEventListener
    }

    public enum b {
        success,
        failure,
        pending
    }

    private void deleteStorageV2(JSONObject jSONObject) {
        reportOrStashToPending(this.analyticsGenerator.l(jSONObject));
    }

    private void disableInterceptV2() {
        reportOrStashToPending(this.analyticsGenerator.a());
    }

    private void enableInterceptV2() {
        reportOrStashToPending(this.analyticsGenerator.b());
    }

    private JSONArray getAndClearInitCallbackEventsFromStorage() {
        String strA;
        SharedPreferences sharedPreferencesC = C2638z3.b().c();
        C2638z3.a aVar = C2638z3.a.INIT_CALLBACK_EVENT;
        JSONArray jSONArray = null;
        if (sharedPreferencesC.contains(aVar.toString()) && (strA = C2638z3.b().a(aVar, (String) null)) != null) {
            try {
                JSONArray jSONArray2 = new JSONArray(strA);
                try {
                    C2638z3.b().a(aVar);
                    return jSONArray2;
                } catch (Exception e10) {
                    e = e10;
                    jSONArray = jSONArray2;
                    J1.c(e.getMessage());
                    return jSONArray;
                }
            } catch (Exception e11) {
                e = e11;
            }
        }
        return jSONArray;
    }

    public static AnalyticsBridge getInstance() {
        if (instance == null) {
            instance = new AnalyticsBridge();
        }
        return instance;
    }

    private void initCallbackV2(JSONObject jSONObject) {
        reportOrStashToPending(this.analyticsGenerator.v(jSONObject));
    }

    private void initOfflineMechanismV2(JSONObject jSONObject) {
        reportOrStashToPending(this.analyticsGenerator.w(jSONObject));
    }

    private void initV2() {
        reportOrStashToPending(this.analyticsGenerator.c());
    }

    private void internalErrorV2(JSONObject jSONObject) {
        reportOrStashToPending(this.analyticsGenerator.y(jSONObject));
    }

    private void loggerV2(JSONObject jSONObject) {
        reportOrStashToPending(this.analyticsGenerator.I(jSONObject));
    }

    private void preloadMechanismV2(JSONObject jSONObject) {
        reportOrStashToPending(this.analyticsGenerator.N(jSONObject));
    }

    private void report(C2552k c2552k) {
        if (this.isDigitalAnalyticsEnabled) {
            setChanged();
            notifyObservers(c2552k);
        }
    }

    private void reportRestClientV2Event(JSONObject jSONObject) {
        reportOrStashToPending(this.analyticsGenerator.V(jSONObject));
    }

    private void restoreFromKillSDKV2(JSONObject jSONObject) {
        reportOrStashToPending(this.analyticsGenerator.W(jSONObject));
    }

    private void revertStopSDKV2(JSONObject jSONObject) {
        reportOrStashToPending(this.analyticsGenerator.X(jSONObject));
    }

    private void setActivityV2(JSONObject jSONObject) {
        reportOrStashToPending(this.analyticsGenerator.Y(jSONObject));
    }

    private void setCustomAppearanceV2(JSONObject jSONObject) {
        reportOrStashToPending(this.analyticsGenerator.Z(jSONObject));
    }

    private void setCustomFormListener() {
        reportOrStashToPending(this.analyticsGenerator.d());
    }

    private void setCustomInterceptListenerV2() {
        reportOrStashToPending(this.analyticsGenerator.e());
    }

    private void setCustomParameterV2(JSONObject jSONObject) {
        reportOrStashToPending(this.analyticsGenerator.b0(jSONObject));
    }

    private void setCustomParametersV2(JSONObject jSONObject) {
        reportOrStashToPending(this.analyticsGenerator.c0(jSONObject));
    }

    private void setFeedbackListenerV2() {
        reportOrStashToPending(this.analyticsGenerator.f());
    }

    private void setFormListenerV2() {
        reportOrStashToPending(this.analyticsGenerator.g());
    }

    private void setInterceptListenerV2() {
        reportOrStashToPending(this.analyticsGenerator.h());
    }

    private void setInvitationListenerV2() {
        reportOrStashToPending(this.analyticsGenerator.i());
    }

    private void setTouchEventListenerV2() {
        reportOrStashToPending(this.analyticsGenerator.j());
    }

    private void setUserIdV2(JSONObject jSONObject) {
        reportOrStashToPending(this.analyticsGenerator.g0(jSONObject));
    }

    private void stopSDKV2(JSONObject jSONObject) {
        C2541i0.a().b(this.analyticsGenerator.j0(jSONObject));
    }

    private void updateCustomLocaleV2(JSONObject jSONObject) {
        reportOrStashToPending(this.analyticsGenerator.p0(jSONObject));
    }

    public void addObserverToAnalyticsItems(Observer observer) {
        addObserver(observer);
    }

    @Override // com.medallia.digital.mobilesdk.InterfaceC2533g4
    public void clearAndDisconnect() {
        J1.a(getClass().getSimpleName());
        deleteObservers();
        this.pendingEvents.clear();
        this.isSdkRunning = false;
        instance = null;
    }

    public String exportPendingEventsToJson() {
        try {
            JSONArray jSONArray = new JSONArray();
            ArrayList<C2552k> arrayList = this.pendingEvents;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                C2552k c2552k = arrayList.get(i10);
                i10++;
                C2552k c2552k2 = c2552k;
                if (c2552k2 != null) {
                    jSONArray.put(c2552k2.toJsonString());
                }
            }
            return jSONArray.toString();
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }

    public void initAnalytics(boolean z10, C2615v0 c2615v0, C2540i c2540i, HashMap<String, Object> map) {
        this.isDigitalAnalyticsEnabled = z10;
        this.isSdkRunning = true;
        this.analyticsGenerator.a(c2540i, map, z10, c2615v0);
    }

    public void regeneratePreInitEvents() {
        if (!this.preInitEvents.isEmpty()) {
            ArrayList<Pair<a, JSONObject>> arrayList = this.preInitEvents;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Pair<a, JSONObject> pair = arrayList.get(i10);
                i10++;
                Pair<a, JSONObject> pair2 = pair;
                a aVar = (a) pair2.first;
                if (aVar != null) {
                    switch (aVar.ordinal()) {
                        case 0:
                            initV2();
                            break;
                        case 1:
                            initCallbackV2((JSONObject) pair2.second);
                            break;
                        case 2:
                            initOfflineMechanismV2((JSONObject) pair2.second);
                            break;
                        case 3:
                            disableInterceptV2();
                            break;
                        case 4:
                            enableInterceptV2();
                            break;
                        case 5:
                            loggerV2((JSONObject) pair2.second);
                            break;
                        case 6:
                            setCustomParameterV2((JSONObject) pair2.second);
                            break;
                        case 7:
                            setCustomParametersV2((JSONObject) pair2.second);
                            break;
                        case 8:
                            updateCustomLocaleV2((JSONObject) pair2.second);
                            break;
                        case 9:
                            internalErrorV2((JSONObject) pair2.second);
                            break;
                        case 11:
                            setActivityV2((JSONObject) pair2.second);
                            break;
                        case 12:
                            stopSDKV2((JSONObject) pair2.second);
                            break;
                        case 13:
                            revertStopSDKV2((JSONObject) pair2.second);
                            break;
                        case 14:
                            setFormListenerV2();
                            break;
                        case 15:
                            setFeedbackListenerV2();
                            break;
                        case 16:
                            setInvitationListenerV2();
                            break;
                        case 17:
                            setInterceptListenerV2();
                            break;
                        case 18:
                            setCustomInterceptListenerV2();
                            break;
                        case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                            setCustomFormListener();
                            break;
                        case 20:
                            preloadMechanismV2((JSONObject) pair2.second);
                            break;
                        case 21:
                            deleteStorageV2((JSONObject) pair2.second);
                            break;
                        case Build.API_LEVELS.API_22 /* 22 */:
                            restoreFromKillSDKV2((JSONObject) pair2.second);
                            break;
                        case Build.API_LEVELS.API_23 /* 23 */:
                            setCustomAppearanceV2((JSONObject) pair2.second);
                            break;
                        case 24:
                            reportRestClientV2Event((JSONObject) pair2.second);
                            break;
                        case 25:
                            setUserIdV2((JSONObject) pair2.second);
                            break;
                    }
                }
            }
            this.preInitEvents.clear();
        }
        JSONArray andClearInitCallbackEventsFromStorage = getAndClearInitCallbackEventsFromStorage();
        if (andClearInitCallbackEventsFromStorage != null) {
            for (int i11 = 0; i11 < andClearInitCallbackEventsFromStorage.length(); i11++) {
                try {
                    initCallbackV2(andClearInitCallbackEventsFromStorage.getJSONObject(i11));
                } catch (Exception e10) {
                    J1.c(e10.getMessage());
                }
            }
        }
    }

    public void reportAnalyticsSubmissionBlockedEvent(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (str == null) {
                str = SystemUtils.UNKNOWN;
            }
            jSONObject.put(JSON_SUBMISSION_TRIGGER, str);
            jSONObject.put(JSON_SUBMISSION_BLOCK_REASON, "submissionInProgress");
            reportOrStashToPending(this.analyticsGenerator.a(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportCloseEngagementEvent(String str, String str2, String str3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_INTERFACE_TYPE, str2);
            jSONObject.put(JSON_ENGAGEMENT_ID, str3);
            jSONObject.put(JSON_ENGAGEMENT_TYPE, str);
            reportOrStashToPending(this.analyticsGenerator.b(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportCodeFormReadyEvent(String str, FormTriggerType formTriggerType, FormViewType formViewType) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_FORM_TRIGGER_TYPE, formTriggerType != null ? formTriggerType.toString() : null);
            jSONObject.put(JSON_FORM_VIEW_TYPE, formViewType != null ? formViewType.toString() : null);
            jSONObject.put(JSON_FORM_ID, str);
            reportOrStashToPending(this.analyticsGenerator.c(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportCustomFormCompleteDeclineEvent(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_FORM_ID, str);
            reportOrStashToPending(this.analyticsGenerator.d(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportCustomFormCompleteSubmitEvent(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_FORM_ID, str);
            reportOrStashToPending(this.analyticsGenerator.e(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportCustomFormTriggeredEvent(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_FORM_ID, str);
            reportOrStashToPending(this.analyticsGenerator.f(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportCustomInterceptAcceptedEvent(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_ENGAGEMENT_ID, str);
            reportOrStashToPending(this.analyticsGenerator.g(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportCustomInterceptDeclinedEvent(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_ENGAGEMENT_ID, str);
            reportOrStashToPending(this.analyticsGenerator.h(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportCustomInterceptDeferredEvent(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_ENGAGEMENT_ID, str);
            reportOrStashToPending(this.analyticsGenerator.i(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportCustomInterceptSkippedEvent(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_ENGAGEMENT_ID, str);
            reportOrStashToPending(this.analyticsGenerator.j(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportCustomInterceptTriggerCallbackEvent(b bVar, String str, String str2, Integer num, String str3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method", bVar);
            jSONObject.put(JSON_ID, str);
            jSONObject.put(JSON_ENGAGEMENT_TYPE, str2);
            jSONObject.put(JSON_ERROR_CODE, num);
            jSONObject.put(JSON_ERROR_MESSAGE, str3);
            reportOrStashToPending(this.analyticsGenerator.k(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportDeleteStorageEvent(String str, boolean z10) {
        try {
            b bVar = z10 ? b.success : b.failure;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_FILE_PATH, str);
            jSONObject.put(JSON_STATUS, bVar);
            if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
                deleteStorageV2(jSONObject);
                return;
            }
            this.preInitEvents.add(new Pair<>(a.deleteStorage, jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportDisableInterceptEvent() {
        if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
            disableInterceptV2();
        } else {
            this.preInitEvents.add(new Pair<>(a.disableIntercept, null));
        }
    }

    public void reportEnableInterceptEvent() {
        if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
            enableInterceptV2();
        } else {
            this.preInitEvents.add(new Pair<>(a.enableIntercept, null));
        }
    }

    public void reportFeedbackRetryMechanismEvent(int i10) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_NUMBER_OF_FEEDBACKS, i10);
            reportOrStashToPending(this.analyticsGenerator.m(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportFormClosedEvent(String str, FormTriggerType formTriggerType, FormViewType formViewType) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_FORM_TRIGGER_TYPE, formTriggerType != null ? formTriggerType.toString() : null);
            jSONObject.put(JSON_FORM_VIEW_TYPE, formViewType != null ? formViewType.toString() : null);
            jSONObject.put(JSON_FORM_ID, str);
            reportOrStashToPending(this.analyticsGenerator.n(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportFormDismissedEvent(String str, FormTriggerType formTriggerType, FormViewType formViewType) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_FORM_TRIGGER_TYPE, formTriggerType != null ? formTriggerType.toString() : null);
            jSONObject.put(JSON_FORM_VIEW_TYPE, formViewType != null ? formViewType.toString() : null);
            jSONObject.put(JSON_FORM_ID, str);
            reportOrStashToPending(this.analyticsGenerator.o(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportFormDisplayedEvent(String str, FormTriggerType formTriggerType, FormViewType formViewType, long j10, String str2, String str3, MDAppearanceMode mDAppearanceMode) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_FORM_TRIGGER_TYPE, formTriggerType != null ? formTriggerType.toString() : null);
            jSONObject.put(JSON_FORM_VIEW_TYPE, formViewType != null ? formViewType.toString() : null);
            jSONObject.put(JSON_FORM_ID, str);
            jSONObject.put(JSON_FORM_TIME_TO_DISPLAY, j10);
            jSONObject.put(JSON_FORM_LOCALE_SET, str2);
            jSONObject.put(JSON_FORM_LOCALE_DISPLAY, str3);
            jSONObject.put(JSON_APPEARANCE_MODE, mDAppearanceMode.toString());
            reportOrStashToPending(this.analyticsGenerator.p(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportFormLoadSpinnerEvent(String str, Long l9, FormViewType formViewType, FormTriggerType formTriggerType) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_FORM_VIEW_TYPE, formViewType != null ? formViewType.toString() : null);
            jSONObject.put(JSON_DELAY, l9);
            jSONObject.put(JSON_FORM_ID, str);
            jSONObject.put(JSON_FORM_TRIGGER_TYPE, formTriggerType);
            reportOrStashToPending(this.analyticsGenerator.q(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportFormLoadedEvent(String str, FormTriggerType formTriggerType, long j10, FormViewType formViewType, boolean z10, int i10) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_FORM_TRIGGER_TYPE, formTriggerType != null ? formTriggerType.toString() : null);
            jSONObject.put(JSON_FORM_VIEW_TYPE, formViewType != null ? formViewType.toString() : null);
            jSONObject.put(JSON_FORM_ID, str);
            jSONObject.put(JSON_FORM_LOADING_TIME, j10);
            jSONObject.put(JSON_IS_FAST_LOADING_FORM, z10 ? 1 : 0);
            jSONObject.put(JSON_RELOADING_FORM_NUMBER, i10);
            reportOrStashToPending(this.analyticsGenerator.r(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportFormSubmittedEvent(String str, FormTriggerType formTriggerType, long j10, FormViewType formViewType) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_FORM_TRIGGER_TYPE, formTriggerType != null ? formTriggerType.toString() : null);
            jSONObject.put(JSON_FORM_VIEW_TYPE, formViewType != null ? formViewType.toString() : null);
            jSONObject.put(JSON_FORM_ID, str);
            jSONObject.put(JSON_LAST_SUBMIT_TIMESTAMP, j10);
            reportOrStashToPending(this.analyticsGenerator.s(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportFormThankYouPromptEvent(String str, FormTriggerType formTriggerType, FormViewType formViewType, boolean z10, boolean z11, MDAppearanceMode mDAppearanceMode) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_FORM_TRIGGER_TYPE, formTriggerType != null ? formTriggerType.toString() : null);
            jSONObject.put(JSON_FORM_VIEW_TYPE, formViewType != null ? formViewType.toString() : null);
            jSONObject.put(JSON_FORM_ID, str);
            jSONObject.put(JSON_TYP_CLOSE_BUTTON, z10);
            jSONObject.put(JSON_TYP_IMAGE, z11);
            jSONObject.put(JSON_APPEARANCE_MODE, mDAppearanceMode.toString());
            reportOrStashToPending(this.analyticsGenerator.t(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportHandleNotificationEvent(String str, FormViewType formViewType, boolean z10, b bVar, MDExternalError mDExternalError) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_FORM_VIEW_TYPE, formViewType != null ? formViewType.toString() : null);
            jSONObject.put(JSON_FORM_ID, str);
            jSONObject.put(JSON_PRE_INIT, z10);
            jSONObject.put("method", bVar != null ? bVar.name() : null);
            jSONObject.put(JSON_ERROR_CODE, mDExternalError != null ? Integer.valueOf(mDExternalError.getErrorCode()) : null);
            jSONObject.put(JSON_ERROR_MESSAGE, mDExternalError != null ? mDExternalError.getMessage() : null);
            reportOrStashToPending(this.analyticsGenerator.u(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportInitCallbackEvent(b bVar, Integer num, String str, long j10) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method", bVar != null ? bVar.name() : null);
            jSONObject.put(JSON_ERROR_CODE, num);
            jSONObject.put(JSON_ERROR_MESSAGE, str);
            jSONObject.put(JSON_DURATION, j10);
            if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
                initCallbackV2(jSONObject);
                return;
            }
            if (bVar != b.failure) {
                this.preInitEvents.add(new Pair<>(a.initCallback, jSONObject));
                return;
            }
            C2638z3 c2638z3B = C2638z3.b();
            C2638z3.a aVar = C2638z3.a.INIT_CALLBACK_EVENT;
            String strA = c2638z3B.a(aVar, (String) null);
            JSONArray jSONArray = strA == null ? new JSONArray() : new JSONArray(strA);
            jSONArray.put(jSONObject);
            C2638z3.b().b(aVar, jSONArray.toString());
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportInitEvent() {
        try {
            if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
                initV2();
                return;
            }
            this.preInitEvents.add(new Pair<>(a.init, null));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportInitOfflineMechanismEvent(long j10) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_TIMESTAMP_LAST_CACHED_DATA, j10);
            if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
                initOfflineMechanismV2(jSONObject);
                return;
            }
            this.preInitEvents.add(new Pair<>(a.initOfflineMechanism, jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportInterceptMechanismEvent(long j10, long j11, String str, Reason reason, b bVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_START_TIME, j10);
            jSONObject.put(JSON_END_TIME, j11);
            jSONObject.put(JSON_FORM_ID, str);
            jSONObject.put(JSON_INVITATION_SKIPPED_REASON, reason == null ? null : reason.name());
            jSONObject.put(JSON_STATUS, bVar != null ? bVar.name() : null);
            reportOrStashToPending(this.analyticsGenerator.x(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportInternalErrorEvent(int i10, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_ERROR_CODE, i10);
            jSONObject.put(JSON_ERROR_MESSAGE, str);
            if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
                internalErrorV2(jSONObject);
                return;
            }
            this.preInitEvents.add(new Pair<>(a.internalError, jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportInvitationAcceptedEvent(String str, String str2, C2566m1 c2566m1) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_INVITATION_TYPE, str2);
            jSONObject.put(JSON_FORM_ID, str);
            jSONObject.put(JSON_STICKY_MODE, c2566m1 != null ? c2566m1.b() : C2566m1.c.No.toString());
            jSONObject.put(JSON_ACTION_BUTTONS_ENABLED, c2566m1 != null && c2566m1.c());
            reportOrStashToPending(this.analyticsGenerator.z(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportInvitationDeclinedEvent(String str, String str2, C2566m1 c2566m1) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_INVITATION_TYPE, str2);
            jSONObject.put(JSON_STICKY_MODE, c2566m1.b());
            jSONObject.put("reason", c2566m1.a());
            jSONObject.put(JSON_ACTION_BUTTONS_ENABLED, c2566m1.c());
            jSONObject.put(JSON_FORM_ID, str);
            reportOrStashToPending(this.analyticsGenerator.A(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportInvitationDeferredEvent(String str, String str2, C2566m1 c2566m1) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_INVITATION_TYPE, str2);
            jSONObject.put(JSON_FORM_ID, str);
            jSONObject.put(JSON_STICKY_MODE, c2566m1.b());
            jSONObject.put("reason", c2566m1.a());
            jSONObject.put(JSON_ACTION_BUTTONS_ENABLED, c2566m1.c());
            reportOrStashToPending(this.analyticsGenerator.B(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportInvitationDisplayedEvent(String str, String str2, C2566m1 c2566m1, MDAppearanceMode mDAppearanceMode) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_INVITATION_TYPE, str2);
            jSONObject.put(JSON_FORM_ID, str);
            jSONObject.put(JSON_ACTION_BUTTONS_ENABLED, c2566m1 != null && c2566m1.c());
            jSONObject.put(JSON_STICKY_MODE, c2566m1 != null ? c2566m1.b() : C2566m1.c.No.toString());
            jSONObject.put(JSON_APPEARANCE_MODE, mDAppearanceMode != null ? mDAppearanceMode.toString() : "null");
            reportOrStashToPending(this.analyticsGenerator.C(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportInvitationSkippedEvent(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_INVITATION_TYPE, str2);
            jSONObject.put(JSON_FORM_ID, str);
            reportOrStashToPending(this.analyticsGenerator.D(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportLoadingIndicatorClosedEvent(String str, FormTriggerType formTriggerType, FormViewType formViewType) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_FORM_TRIGGER_TYPE, formTriggerType != null ? formTriggerType.toString() : null);
            jSONObject.put(JSON_FORM_VIEW_TYPE, formViewType != null ? formViewType.toString() : null);
            jSONObject.put(JSON_FORM_ID, str);
            reportOrStashToPending(this.analyticsGenerator.E(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportLoadingIndicatorCompletedEvent(String str, FormTriggerType formTriggerType, FormViewType formViewType) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_FORM_TRIGGER_TYPE, formTriggerType != null ? formTriggerType.toString() : null);
            jSONObject.put(JSON_FORM_VIEW_TYPE, formViewType != null ? formViewType.toString() : null);
            jSONObject.put(JSON_FORM_ID, str);
            reportOrStashToPending(this.analyticsGenerator.F(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportLoadingIndicatorShownEvent(String str, FormTriggerType formTriggerType, FormViewType formViewType) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_FORM_TRIGGER_TYPE, formTriggerType != null ? formTriggerType.toString() : null);
            jSONObject.put(JSON_FORM_VIEW_TYPE, formViewType != null ? formViewType.toString() : null);
            jSONObject.put(JSON_FORM_ID, str);
            reportOrStashToPending(this.analyticsGenerator.G(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportLoadingIndicatorTimeoutEvent(String str, FormTriggerType formTriggerType, FormViewType formViewType) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_FORM_TRIGGER_TYPE, formTriggerType != null ? formTriggerType.toString() : null);
            jSONObject.put(JSON_FORM_VIEW_TYPE, formViewType != null ? formViewType.toString() : null);
            jSONObject.put(JSON_FORM_ID, str);
            reportOrStashToPending(this.analyticsGenerator.H(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportLoggerEvent(MDLogLevel mDLogLevel) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_LOG_LEVEL, mDLogLevel != null ? mDLogLevel.toString() : null);
            if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
                loggerV2(jSONObject);
                return;
            }
            this.preInitEvents.add(new Pair<>(a.logger, jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public boolean reportMedalliaCrashEventImmediate(String str, long j10, String str2, Long l9) {
        try {
            if (!this.isSdkRunning) {
                return false;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("reason", str);
            jSONObject.put("propertyId", l9);
            jSONObject.put("deviceId", C2638z3.b().a(C2638z3.a.DEVICE_ID, (String) null));
            jSONObject.put("osVersion", android.os.Build.VERSION.RELEASE);
            jSONObject.put("osName", "Android");
            jSONObject.put("sdkVersion", "4.11.3");
            C2552k c2552kA = this.analyticsGenerator.a(jSONObject, str2, j10);
            if (c2552kA != null) {
                return C2541i0.a().b(c2552kA);
            }
            return true;
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return false;
        }
    }

    public void reportMediaCaptureCollectedEvent(C2622w2 c2622w2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_FORM_ID, c2622w2.getFormId());
            jSONObject.put(JSON_FEEDBACK_CLIENT_CORRELATION_ID, c2622w2.b() != null ? c2622w2.b() : UUID.randomUUID().toString());
            jSONObject.put(JSON_MEDIA_TYPE_CAPTURE, B2.d(c2622w2.f()));
            jSONObject.put(JSON_MEDIA_CAPTURE_CLIENT_CORRELATION_ID, c2622w2.d());
            reportOrStashToPending(this.analyticsGenerator.J(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportMediaCaptureSubmitEvent(C2622w2 c2622w2, b bVar, MDExternalError mDExternalError, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_FORM_ID, c2622w2.getFormId());
            jSONObject.put(JSON_FEEDBACK_CLIENT_CORRELATION_ID, c2622w2.b() != null ? c2622w2.b() : UUID.randomUUID().toString());
            jSONObject.put("method", bVar != null ? bVar.name() : null);
            jSONObject.put(JSON_MEDIA_CHANNEL_ID, str);
            jSONObject.put(JSON_MEDIA_CAPTURE_CLIENT_CORRELATION_ID, c2622w2.d());
            jSONObject.put(JSON_ERROR_MESSAGE, mDExternalError != null ? mDExternalError.getMessage() : null);
            reportOrStashToPending(this.analyticsGenerator.K(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportMediaFeedbackRetryMechanismEvent(int i10) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_NUMBER_OF_FEEDBACKS, i10);
            reportOrStashToPending(this.analyticsGenerator.L(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportNativeTargetEvaluatorEvent(long j10, long j11, String str, O0.a aVar, String str2, String str3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_START_TIME, j10);
            jSONObject.put(JSON_END_TIME, j11);
            jSONObject.put(JSON_FORM_ID, str);
            jSONObject.put(JSON_FORM_STATUS, aVar != null ? aVar.name() : null);
            jSONObject.put("result", str2);
            jSONObject.put(JSON_INITIATOR, str3);
            reportOrStashToPending(this.analyticsGenerator.M(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportOrStashToPending(C2552k c2552k) {
        if (!this.isDigitalAnalyticsEnabled || c2552k == null) {
            return;
        }
        if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
            report(c2552k);
        } else {
            this.pendingEvents.add(c2552k);
        }
    }

    public void reportPreloadMechanismEvent(long j10, long j11, String str, O0.a aVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_START_TIME, j10);
            jSONObject.put(JSON_END_TIME, j11);
            jSONObject.put(JSON_FORM_ID, str);
            jSONObject.put(JSON_FORM_STATUS, aVar != null ? aVar.name() : null);
            if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
                preloadMechanismV2(jSONObject);
                return;
            }
            this.preInitEvents.add(new Pair<>(a.preloadMechanism, jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportPromptAcceptedEvent(String str, String str2, C2566m1 c2566m1) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_INVITATION_TYPE, str2);
            jSONObject.put(JSON_APP_RATING_ID, str);
            jSONObject.put(JSON_ACTION_BUTTONS_ENABLED, c2566m1.c());
            jSONObject.put(JSON_STICKY_MODE, c2566m1.b());
            reportOrStashToPending(this.analyticsGenerator.O(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportPromptDeclinedEvent(String str, String str2, C2566m1 c2566m1) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_INVITATION_TYPE, str2);
            jSONObject.put(JSON_APP_RATING_ID, str);
            jSONObject.put(JSON_STICKY_MODE, c2566m1.b());
            jSONObject.put("reason", c2566m1.a());
            jSONObject.put(JSON_ACTION_BUTTONS_ENABLED, c2566m1.c());
            reportOrStashToPending(this.analyticsGenerator.P(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportPromptDeferredEvent(String str, String str2, C2566m1 c2566m1) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_INVITATION_TYPE, str2);
            jSONObject.put(JSON_APP_RATING_ID, str);
            jSONObject.put(JSON_STICKY_MODE, c2566m1.b());
            jSONObject.put("reason", c2566m1.a());
            jSONObject.put(JSON_ACTION_BUTTONS_ENABLED, c2566m1.c());
            reportOrStashToPending(this.analyticsGenerator.Q(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportPromptDisplayedEvent(String str, String str2, C2566m1 c2566m1, MDAppearanceMode mDAppearanceMode) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_INVITATION_TYPE, str2);
            jSONObject.put(JSON_APP_RATING_ID, str);
            jSONObject.put(JSON_ACTION_BUTTONS_ENABLED, c2566m1.c());
            jSONObject.put(JSON_STICKY_MODE, c2566m1.b());
            jSONObject.put(JSON_APPEARANCE_MODE, mDAppearanceMode.toString());
            reportOrStashToPending(this.analyticsGenerator.R(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportPromptTriggeredEvent(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_APP_RATING_ID, str);
            reportOrStashToPending(this.analyticsGenerator.S(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportRefreshSessionEvent(long j10, long j11, long j12, long j13, String str, b bVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_START_TIME, j10);
            jSONObject.put(JSON_END_TIME, j11);
            jSONObject.put(JSON_TIME_IN_BACKGROUND, j12);
            jSONObject.put(JSON_SESSION_INACTIVITY_TIME, j13);
            jSONObject.put(JSON_PREVIOUS_SESSION_ID, str);
            jSONObject.put(JSON_STATUS, bVar != null ? bVar.name() : null);
            reportOrStashToPending(this.analyticsGenerator.T(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportResourcesSizeEvent() {
        Double maxDbFileSizeInMb;
        if (!this.isTreResourceReady || !this.isFormResourcesReady) {
            J1.e("Can't report ResourcesSizeEvent, Resources not ready yet");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_TARGET_ENGINE_SIZE, L0.e());
            jSONObject.put(JSON_FORMS_RESOURCES_SIZE, L0.c());
            jSONObject.put(JSON_TEMPLATES_SIZE, L0.f());
            jSONObject.put(JSON_TOTAL_DIRECTORY_SIZE, L0.b());
            jSONObject.put(JSON_DB_SIZE, C2541i0.a().c());
            try {
                maxDbFileSizeInMb = V.c().a().getSdkConfiguration().getMedalliaDigitalBrain().getMaxDbFileSizeInMb();
            } catch (Exception unused) {
                J1.b("Unable to get maxDbFileSize from config, use default value");
                maxDbFileSizeInMb = null;
            }
            if (C2541i0.a().a(maxDbFileSizeInMb)) {
                jSONObject.put(ANALYTICS_TABLE_SIZE, C2541i0.a().c(A.a.AnalyticsData));
                jSONObject.put(UJ_TABLE_SIZE, C2541i0.a().c(A.a.UserJourneyData));
            }
            reportOrStashToPending(this.analyticsGenerator.U(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportRestClientEvent(long j10, long j11, String str, int i10, int i11, Double d10) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_START_TIME, j10);
            jSONObject.put(JSON_END_TIME, j11);
            jSONObject.put(JSON_URL, str);
            jSONObject.put(JSON_RESPONSE_CODE, i10);
            jSONObject.put(JSON_NUMBER_OF_RETRIES, i11);
            jSONObject.put(JSON_PAYLOAD_SIZE, d10);
            if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
                reportRestClientV2Event(jSONObject);
                return;
            }
            this.preInitEvents.add(new Pair<>(a.restClient, jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportRestoreFromKillSDKEvent(long j10) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_RESTORE_TIME, j10);
            jSONObject.put(JSON_KILL_SDK_TIMESTAMP, C2638z3.b().a(C2638z3.a.SDK_KILL_TIMESTAMP, 0L));
            jSONObject.put(JSON_KILLED_SDK_VERSION, C2638z3.b().a(C2638z3.a.LAST_SDK_VERSION, (String) null));
            jSONObject.put(JSON_KILLED_OS_VERSION, C2638z3.b().a(C2638z3.a.LAST_OS_VERSION, (String) null));
            if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
                restoreFromKillSDKV2(jSONObject);
                return;
            }
            this.preInitEvents.add(new Pair<>(a.restoreFromKillSDK, jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportRevertStopSdkEvent() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
                revertStopSDKV2(jSONObject);
                return;
            }
            this.preInitEvents.add(new Pair<>(a.revertStopSDK, jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportSetActivityEvent(Activity activity) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (activity != null) {
                jSONObject.put(JSON_ACTIVITY_NAME, activity.getClass().getSimpleName());
            }
            if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
                setActivityV2(jSONObject);
                return;
            }
            this.preInitEvents.add(new Pair<>(a.setActivity, jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportSetCustomAppearanceEvent(MDAppearanceMode mDAppearanceMode) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_APPEARANCE_MODE, mDAppearanceMode.toString());
            setCustomAppearanceV2(jSONObject);
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportSetCustomFormListenerEvent() {
        try {
            if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
                setCustomFormListener();
                return;
            }
            this.preInitEvents.add(new Pair<>(a.setCustomFormListener, null));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportSetCustomInterceptCallbackEvent(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_ID, str);
            jSONObject.put(JSON_ENGAGEMENT_TYPE, str2);
            reportOrStashToPending(this.analyticsGenerator.a0(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportSetCustomInterceptListenerEvent() {
        try {
            if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
                setCustomInterceptListenerV2();
                return;
            }
            this.preInitEvents.add(new Pair<>(a.setCustomInterceptListener, null));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportSetCustomParameterEvent(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_CUSTOM_PARAMETER_NAME, str);
            if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
                setCustomParameterV2(jSONObject);
                return;
            }
            this.preInitEvents.add(new Pair<>(a.setCustomParameter, jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportSetCustomParametersEvent(Map<String, Object> map, boolean z10) {
        if (map != null) {
            try {
                if (map.isEmpty()) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = map.keySet().iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                jSONObject.put(JSON_CUSTOM_PARAMETER_NAMES, jSONArray);
                jSONObject.put(JSON_PRE_INIT, z10);
                if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
                    setCustomParametersV2(jSONObject);
                    return;
                }
                this.preInitEvents.add(new Pair<>(a.setCustomParameters, jSONObject));
            } catch (Exception e10) {
                J1.c(e10.getMessage());
            }
        }
    }

    public void reportSetFeedbackCallbackEvent(String str, String str2, FormTriggerType formTriggerType, String str3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method", str);
            jSONObject.put(JSON_FORM_ID, str2);
            jSONObject.put(JSON_FORM_TRIGGER_TYPE, formTriggerType != null ? formTriggerType.toString() : null);
            jSONObject.put(JSON_FEEDBACK_CLIENT_CORRELATION_ID, str3);
            reportOrStashToPending(this.analyticsGenerator.d0(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportSetFeedbackListenerEvent() {
        try {
            if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
                setFeedbackListenerV2();
                return;
            }
            this.preInitEvents.add(new Pair<>(a.setFeedbackListener, null));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportSetFormCallbackEvent(String str, String str2, FormTriggerType formTriggerType) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method", str);
            jSONObject.put(JSON_FORM_ID, str2);
            jSONObject.put(JSON_FORM_TRIGGER_TYPE, formTriggerType != null ? formTriggerType.toString() : null);
            reportOrStashToPending(this.analyticsGenerator.e0(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportSetFormListenerEvent() {
        try {
            if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
                setFormListenerV2();
                return;
            }
            this.preInitEvents.add(new Pair<>(a.setFormListener, null));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportSetInterceptCallbackEvent(String str, String str2, String str3, String str4, C2566m1 c2566m1) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method", str);
            jSONObject.put(JSON_ID, str2);
            jSONObject.put(JSON_INVITE_TYPE, str3);
            jSONObject.put(JSON_ENGAGEMENT_TYPE, str4);
            if (c2566m1 != null) {
                jSONObject.put(JSON_STICKY_MODE, c2566m1.b());
                jSONObject.put(JSON_ACTION_BUTTONS_ENABLED, c2566m1.c());
                if (c2566m1.d()) {
                    jSONObject.put(JSON_DEFERRED_REASON, c2566m1.a());
                }
            }
            reportOrStashToPending(this.analyticsGenerator.f0(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportSetInterceptListenerEvent() {
        try {
            if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
                setInterceptListenerV2();
                return;
            }
            this.preInitEvents.add(new Pair<>(a.setInterceptListener, null));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    @Deprecated
    public void reportSetInvitationListenerEvent() {
        try {
            if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
                setInvitationListenerV2();
                return;
            }
            this.preInitEvents.add(new Pair<>(a.setInvitationListener, null));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportSetTouchEventListenerEvent() {
        try {
            if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
                setTouchEventListenerV2();
                return;
            }
            this.preInitEvents.add(new Pair<>(a.setTouchEventListener, null));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportSetUserIdEvent(Boolean bool) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_IS_USER_ID_EMPTY, bool);
            setUserIdV2(jSONObject);
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportShowFormCallbackEvent(b bVar, Integer num, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method", bVar != null ? bVar.name() : null);
            jSONObject.put(JSON_ERROR_CODE, num);
            jSONObject.put(JSON_ERROR_MESSAGE, str);
            reportOrStashToPending(this.analyticsGenerator.h0(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportShowFormEvent(String str, FormViewType formViewType, boolean z10) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_FORM_VIEW_TYPE, formViewType != null ? formViewType.toString() : null);
            jSONObject.put(JSON_FORM_ID, str);
            jSONObject.put(JSON_IS_FAST_LOADING_FORM, z10 ? 1 : 0);
            reportOrStashToPending(this.analyticsGenerator.i0(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportStopSDKEventImmediated(boolean z10) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(CLEAR_DATA, z10);
            C2541i0.a().b(new B(jSONObject, GroupType.api, Lifetime.Application, "StopSDK"));
            if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
                stopSDKV2(jSONObject);
                return;
            }
            this.preInitEvents.add(new Pair<>(a.stopSDK, jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportSubmitFeedbackEvent(G0 g10, long j10, b bVar, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_FEEDBACK_CLIENT_CORRELATION_ID, g10.b() != null ? g10.b() : UUID.randomUUID().toString());
            jSONObject.put(JSON_FEEDBACK_UUID, str);
            jSONObject.put(JSON_SUBMITTED_TIMESTAMP, g10.e());
            jSONObject.put(JSON_DELIVERED_TIMESTAMP, j10);
            jSONObject.put(JSON_NUMBER_OF_RETRIES, g10.d());
            jSONObject.put(JSON_FORM_TRIGGER_TYPE, g10.c() != null ? g10.c().toString() : null);
            jSONObject.put(JSON_FORM_ID, g10.getFormId());
            int iOrdinal = bVar.ordinal();
            if (iOrdinal == 0) {
                reportOrStashToPending(this.analyticsGenerator.m0(jSONObject));
            } else if (iOrdinal == 1) {
                reportOrStashToPending(this.analyticsGenerator.k0(jSONObject));
            } else {
                if (iOrdinal != 2) {
                    return;
                }
                reportOrStashToPending(this.analyticsGenerator.l0(jSONObject));
            }
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportTargetEvaluatorEvent(long j10, long j11, String str, O0.a aVar, String str2, String str3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_START_TIME, j10);
            jSONObject.put(JSON_END_TIME, j11);
            jSONObject.put(JSON_FORM_ID, str);
            jSONObject.put(JSON_FORM_STATUS, aVar != null ? aVar.name() : null);
            jSONObject.put(JSON_RESULT_FROM_JS, str2);
            jSONObject.put(JSON_INITIATOR, str3);
            reportOrStashToPending(this.analyticsGenerator.n0(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void reportTouchEventCallbackEvent(int i10) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_ACTION, i10);
            reportOrStashToPending(this.analyticsGenerator.o0(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void setFormResourcesReady(boolean z10) {
        this.isFormResourcesReady = z10;
    }

    public void setTreResourceReady(boolean z10) {
        this.isTreResourceReady = z10;
    }

    public void updateCustomLocaleEvent(String str, boolean z10) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_LOCALE, str);
            jSONObject.put(JSON_IS_VALID, z10);
            reportOrStashToPending(this.analyticsGenerator.p0(jSONObject));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }
}
