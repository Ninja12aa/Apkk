package com.medallia.digital.mobilesdk;

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.medallia.digital.mobilesdk.a0;
import com.medallia.digital.mobilesdk.c3;
import com.medallia.digital.mobilesdk.c7;
import com.medallia.digital.mobilesdk.h2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Observable;
import java.util.Observer;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class AnalyticsBridge extends Observable implements l8 {
    private static final String ANALYTICS_TABLE_SIZE = "analyticsSize";
    private static final String CLEAR_DATA = "clearData";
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
    private boolean isAnalyticsEnabled;
    private boolean isAnalyticsV2;
    private boolean isSdkRunning;
    private final ArrayList<b0> pendingEvents = new ArrayList<>();
    private final ArrayList<i> pendingEventsV2 = new ArrayList<>();
    private final ArrayList<Pair<b, JSONObject>> preInitEventsV2 = new ArrayList<>();
    private final k analyticsV2Generator = new k();
    private boolean isTreResourceReady = false;
    private boolean isFormResourcesReady = false;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f22763a;

        static {
            int[] iArr = new int[b.values().length];
            f22763a = iArr;
            try {
                iArr[b.init.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22763a[b.initCallback.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22763a[b.initOfflineMechanism.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f22763a[b.disableIntercept.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f22763a[b.enableIntercept.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f22763a[b.logger.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f22763a[b.setCustomParameter.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f22763a[b.setCustomParameters.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f22763a[b.updateCustomLocale.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f22763a[b.setCustomAppearance.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f22763a[b.internalError.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f22763a[b.setActivity.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f22763a[b.stopSDK.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f22763a[b.revertStopSDK.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f22763a[b.setFormListener.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f22763a[b.setFeedbackListener.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f22763a[b.setInvitationListener.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f22763a[b.setInterceptListener.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f22763a[b.setCustomInterceptListener.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f22763a[b.preloadMechanism.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f22763a[b.deleteStorage.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f22763a[b.restoreFromKillSDK.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f22763a[b.restClient.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f22763a[b.setUserId.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
        }
    }

    protected enum b {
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
        preloadMechanism,
        deleteStorage,
        restoreFromKillSDK,
        setCustomAppearance,
        restClient,
        setUserId
    }

    protected enum c {
        success,
        failure,
        pending
    }

    AnalyticsBridge() {
    }

    private void deleteStorageV2(JSONObject jSONObject) {
        reportOrStashToPendingV2(this.analyticsV2Generator.g(jSONObject));
    }

    private void disableInterceptV2() {
        reportOrStashToPendingV2(this.analyticsV2Generator.a());
    }

    private void enableInterceptV2() {
        reportOrStashToPendingV2(this.analyticsV2Generator.b());
    }

    private JSONArray getAndClearInitCallbackEventsFromStorage() {
        String a10;
        JSONArray jSONArray;
        SharedPreferences c10 = c7.b().c();
        c7.a aVar = c7.a.INIT_CALLBACK_EVENT;
        JSONArray jSONArray2 = null;
        if (!c10.contains(aVar.toString()) || (a10 = c7.b().a(aVar, (String) null)) == null) {
            return null;
        }
        try {
            jSONArray = new JSONArray(a10);
        } catch (Exception e10) {
            e = e10;
        }
        try {
            c7.b().a(aVar);
            return jSONArray;
        } catch (Exception e11) {
            e = e11;
            jSONArray2 = jSONArray;
            z3.c(e.getMessage());
            return jSONArray2;
        }
    }

    protected static AnalyticsBridge getInstance() {
        if (instance == null) {
            instance = new AnalyticsBridge();
        }
        return instance;
    }

    private void initCallbackV2(JSONObject jSONObject) {
        reportOrStashToPendingV2(this.analyticsV2Generator.q(jSONObject));
    }

    private void initOfflineMechanismV2(JSONObject jSONObject) {
        reportOrStashToPendingV2(this.analyticsV2Generator.r(jSONObject));
    }

    private void initV2() {
        reportOrStashToPendingV2(this.analyticsV2Generator.c());
    }

    private void internalErrorV2(JSONObject jSONObject) {
        reportOrStashToPendingV2(this.analyticsV2Generator.t(jSONObject));
    }

    private void loggerV2(JSONObject jSONObject) {
        reportOrStashToPendingV2(this.analyticsV2Generator.y(jSONObject));
    }

    private void preloadMechanismV2(JSONObject jSONObject) {
        reportOrStashToPendingV2(this.analyticsV2Generator.D(jSONObject));
    }

    private void report(b0 b0Var) {
        if (this.isAnalyticsEnabled) {
            setChanged();
            notifyObservers(b0Var);
        }
    }

    private void reportOrStashToPendingV2(i iVar) {
        if (!this.isAnalyticsV2 || iVar == null) {
            return;
        }
        if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
            report(iVar);
        } else {
            this.pendingEventsV2.add(iVar);
        }
    }

    private void reportRestClientV2Event(JSONObject jSONObject) {
        reportOrStashToPendingV2(this.analyticsV2Generator.L(jSONObject));
    }

    private void restoreFromKillSDKV2(JSONObject jSONObject) {
        reportOrStashToPendingV2(this.analyticsV2Generator.M(jSONObject));
    }

    private void revertStopSDKV2(JSONObject jSONObject) {
        reportOrStashToPendingV2(this.analyticsV2Generator.N(jSONObject));
    }

    private void setActivityV2(JSONObject jSONObject) {
        reportOrStashToPendingV2(this.analyticsV2Generator.O(jSONObject));
    }

    private void setCustomAppearanceV2(JSONObject jSONObject) {
        reportOrStashToPendingV2(this.analyticsV2Generator.P(jSONObject));
    }

    private void setCustomInterceptListenerV2() {
        reportOrStashToPendingV2(this.analyticsV2Generator.d());
    }

    private void setCustomParameterV2(JSONObject jSONObject) {
        reportOrStashToPendingV2(this.analyticsV2Generator.R(jSONObject));
    }

    private void setCustomParametersV2(JSONObject jSONObject) {
        reportOrStashToPendingV2(this.analyticsV2Generator.S(jSONObject));
    }

    private void setFeedbackListenerV2() {
        reportOrStashToPendingV2(this.analyticsV2Generator.e());
    }

    private void setFormListenerV2() {
        reportOrStashToPendingV2(this.analyticsV2Generator.f());
    }

    private void setInterceptListenerV2() {
        reportOrStashToPendingV2(this.analyticsV2Generator.g());
    }

    private void setInvitationListenerV2() {
        reportOrStashToPendingV2(this.analyticsV2Generator.h());
    }

    private void setUserIdV2(JSONObject jSONObject) {
        reportOrStashToPendingV2(this.analyticsV2Generator.W(jSONObject));
    }

    private void stopSDKV2(JSONObject jSONObject) {
        e1.a().b(this.analyticsV2Generator.Z(jSONObject));
    }

    private void updateCustomLocaleV2(JSONObject jSONObject) {
        reportOrStashToPendingV2(this.analyticsV2Generator.c0(jSONObject));
    }

    protected void addObserverToAnalyticsItems(Observer observer) {
        addObserver(observer);
    }

    @Override // com.medallia.digital.mobilesdk.l8
    public void clearAndDisconnect() {
        z3.a(getClass().getSimpleName());
        deleteObservers();
        this.pendingEvents.clear();
        this.isSdkRunning = false;
        instance = null;
    }

    protected String exportPendingEventsToJson() {
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator<b0> it = this.pendingEvents.iterator();
            while (it.hasNext()) {
                b0 next = it.next();
                if (next.d() != null) {
                    jSONArray.put(next.d());
                }
            }
            return jSONArray.toString();
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }

    protected String exportPendingV2EventsToJson() {
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator<i> it = this.pendingEventsV2.iterator();
            while (it.hasNext()) {
                i next = it.next();
                if (next != null) {
                    jSONArray.put(next.toJsonString());
                }
            }
            return jSONArray.toString();
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }

    protected void initAnalytics(boolean z10, j jVar, h hVar, HashMap<String, Object> hashMap) {
        this.isAnalyticsEnabled = z10;
        this.isSdkRunning = true;
        if (jVar != null) {
            this.isAnalyticsV2 = jVar.e();
        }
        this.analyticsV2Generator.a(hVar, hashMap, jVar);
    }

    void regeneratePreInitV2Events() {
        if (!this.preInitEventsV2.isEmpty()) {
            Iterator<Pair<b, JSONObject>> it = this.preInitEventsV2.iterator();
            while (it.hasNext()) {
                Pair<b, JSONObject> next = it.next();
                b bVar = (b) next.first;
                if (bVar != null) {
                    switch (a.f22763a[bVar.ordinal()]) {
                        case 1:
                            initV2();
                            break;
                        case 2:
                            initCallbackV2((JSONObject) next.second);
                            break;
                        case 3:
                            initOfflineMechanismV2((JSONObject) next.second);
                            break;
                        case 4:
                            disableInterceptV2();
                            break;
                        case 5:
                            enableInterceptV2();
                            break;
                        case 6:
                            loggerV2((JSONObject) next.second);
                            break;
                        case 7:
                            setCustomParameterV2((JSONObject) next.second);
                            break;
                        case 8:
                            setCustomParametersV2((JSONObject) next.second);
                            break;
                        case 9:
                            updateCustomLocaleV2((JSONObject) next.second);
                            break;
                        case 10:
                            setCustomAppearanceV2((JSONObject) next.second);
                            break;
                        case 11:
                            internalErrorV2((JSONObject) next.second);
                            break;
                        case 12:
                            setActivityV2((JSONObject) next.second);
                            break;
                        case 13:
                            stopSDKV2((JSONObject) next.second);
                            break;
                        case 14:
                            revertStopSDKV2((JSONObject) next.second);
                            break;
                        case 15:
                            setFormListenerV2();
                            break;
                        case 16:
                            setFeedbackListenerV2();
                            break;
                        case 17:
                            setInvitationListenerV2();
                            break;
                        case 18:
                            setInterceptListenerV2();
                            break;
                        case 19:
                            setCustomInterceptListenerV2();
                            break;
                        case 20:
                            preloadMechanismV2((JSONObject) next.second);
                            break;
                        case 21:
                            deleteStorageV2((JSONObject) next.second);
                            break;
                        case 22:
                            restoreFromKillSDKV2((JSONObject) next.second);
                            break;
                        case 23:
                            reportRestClientV2Event((JSONObject) next.second);
                            break;
                        case 24:
                            setUserIdV2((JSONObject) next.second);
                            break;
                    }
                }
            }
            this.preInitEventsV2.clear();
        }
        JSONArray andClearInitCallbackEventsFromStorage = getAndClearInitCallbackEventsFromStorage();
        if (andClearInitCallbackEventsFromStorage != null) {
            for (int i10 = 0; i10 < andClearInitCallbackEventsFromStorage.length(); i10++) {
                try {
                    initCallbackV2(andClearInitCallbackEventsFromStorage.getJSONObject(i10));
                } catch (Exception e10) {
                    z3.c(e10.getMessage());
                }
            }
        }
    }

    protected void reportCloseEngagementEvent(String str, String str2, String str3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_INTERFACE_TYPE, str2);
            jSONObject.put(JSON_ENGAGEMENT_ID, str3);
            jSONObject.put(JSON_ENGAGEMENT_TYPE, str);
            reportOrStashToPending(new b0(jSONObject, GroupType.api, Lifetime.Session, "CloseEngagement"));
            reportOrStashToPendingV2(this.analyticsV2Generator.a(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportCustomInterceptAcceptedEvent(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_ENGAGEMENT_ID, str);
            reportOrStashToPending(new b0(jSONObject, GroupType.feedback, Lifetime.Session, "CustomInterceptAccepted"));
            reportOrStashToPendingV2(this.analyticsV2Generator.b(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportCustomInterceptDeclinedEvent(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_ENGAGEMENT_ID, str);
            reportOrStashToPending(new b0(jSONObject, GroupType.feedback, Lifetime.Session, "CustomInterceptDeclined"));
            reportOrStashToPendingV2(this.analyticsV2Generator.c(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportCustomInterceptDeferredEvent(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_ENGAGEMENT_ID, str);
            reportOrStashToPending(new b0(jSONObject, GroupType.feedback, Lifetime.Session, "CustomInterceptDeferred"));
            reportOrStashToPendingV2(this.analyticsV2Generator.d(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportCustomInterceptSkippedEvent(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_ENGAGEMENT_ID, str);
            reportOrStashToPending(new b0(jSONObject, GroupType.feedback, Lifetime.Session, "CustomInterceptSkipped"));
            reportOrStashToPendingV2(this.analyticsV2Generator.e(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportCustomInterceptTriggerCallbackEvent(c cVar, String str, String str2, Integer num, String str3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method", cVar);
            jSONObject.put(JSON_ID, str);
            jSONObject.put(JSON_ENGAGEMENT_TYPE, str2);
            jSONObject.put(JSON_ERROR_CODE, num);
            jSONObject.put(JSON_ERROR_MESSAGE, str3);
            reportOrStashToPending(new b0(jSONObject, GroupType.callback, Lifetime.Session, "CustomInterceptTriggerCallback"));
            reportOrStashToPendingV2(this.analyticsV2Generator.f(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    public void reportDeleteStorageEvent(String str, boolean z10) {
        try {
            c cVar = z10 ? c.success : c.failure;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_FILE_PATH, str);
            jSONObject.put(JSON_STATUS, cVar);
            reportOrStashToPending(new b0(jSONObject, GroupType.internalSdk, Lifetime.Session, "DeleteStorage"));
            if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
                deleteStorageV2(jSONObject);
                return;
            }
            this.preInitEventsV2.add(new Pair<>(b.deleteStorage, jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportDisableInterceptEvent() {
        try {
            reportOrStashToPending(new b0(null, GroupType.api, Lifetime.Application, "DisableIntercept"));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
        if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
            disableInterceptV2();
        } else {
            this.preInitEventsV2.add(new Pair<>(b.disableIntercept, null));
        }
    }

    protected void reportEnableInterceptEvent() {
        try {
            reportOrStashToPending(new b0(null, GroupType.api, Lifetime.Application, "EnableIntercept"));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
        if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
            enableInterceptV2();
        } else {
            this.preInitEventsV2.add(new Pair<>(b.enableIntercept, null));
        }
    }

    protected void reportFeedbackRetryMechanismEvent(int i10) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_NUMBER_OF_FEEDBACKS, i10);
            reportOrStashToPending(new b0(jSONObject, GroupType.internalSdk, Lifetime.Session, "FeedbackRetryMechanism"));
            reportOrStashToPendingV2(this.analyticsV2Generator.h(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportFormClosedEvent(String str, FormTriggerType formTriggerType, FormViewType formViewType) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_FORM_TRIGGER_TYPE, formTriggerType != null ? formTriggerType.toString() : null);
            jSONObject.put(JSON_FORM_VIEW_TYPE, formViewType != null ? formViewType.toString() : null);
            jSONObject.put(JSON_FORM_ID, str);
            reportOrStashToPending(new b0(jSONObject, GroupType.feedback, Lifetime.Session, "FormClosed"));
            reportOrStashToPendingV2(this.analyticsV2Generator.i(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportFormDismissedEvent(String str, FormTriggerType formTriggerType, FormViewType formViewType) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_FORM_TRIGGER_TYPE, formTriggerType != null ? formTriggerType.toString() : null);
            jSONObject.put(JSON_FORM_VIEW_TYPE, formViewType != null ? formViewType.toString() : null);
            jSONObject.put(JSON_FORM_ID, str);
            reportOrStashToPending(new b0(jSONObject, GroupType.feedback, Lifetime.Session, "FormDismissed"));
            reportOrStashToPendingV2(this.analyticsV2Generator.j(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportFormDisplayedEvent(String str, FormTriggerType formTriggerType, FormViewType formViewType, long j10, String str2, String str3, MDAppearanceMode mDAppearanceMode) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_FORM_TRIGGER_TYPE, formTriggerType != null ? formTriggerType.toString() : null);
            jSONObject.put(JSON_FORM_VIEW_TYPE, formViewType != null ? formViewType.toString() : null);
            jSONObject.put(JSON_FORM_ID, str);
            jSONObject.put(JSON_FORM_TIME_TO_DISPLAY, j10);
            jSONObject.put(JSON_FORM_LOCALE_SET, str2);
            jSONObject.put(JSON_FORM_LOCALE_DISPLAY, str3);
            jSONObject.put(JSON_APPEARANCE_MODE, mDAppearanceMode.toString());
            reportOrStashToPending(new b0(jSONObject, GroupType.feedback, Lifetime.Session, "FormDisplayed"));
            reportOrStashToPendingV2(this.analyticsV2Generator.k(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportFormLoadSpinnerEvent(String str, Long l10, FormViewType formViewType, FormTriggerType formTriggerType) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_FORM_VIEW_TYPE, formViewType != null ? formViewType.toString() : null);
            jSONObject.put(JSON_DELAY, l10);
            jSONObject.put(JSON_FORM_ID, str);
            jSONObject.put(JSON_FORM_TRIGGER_TYPE, formTriggerType);
            reportOrStashToPending(new b0(jSONObject, GroupType.feedback, Lifetime.Session, "FormLoadSpinner"));
            reportOrStashToPendingV2(this.analyticsV2Generator.l(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportFormLoadedEvent(String str, FormTriggerType formTriggerType, long j10, FormViewType formViewType, boolean z10, int i10) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_FORM_TRIGGER_TYPE, formTriggerType != null ? formTriggerType.toString() : null);
            jSONObject.put(JSON_FORM_VIEW_TYPE, formViewType != null ? formViewType.toString() : null);
            jSONObject.put(JSON_FORM_ID, str);
            jSONObject.put(JSON_FORM_LOADING_TIME, j10);
            jSONObject.put(JSON_IS_FAST_LOADING_FORM, z10 ? 1 : 0);
            jSONObject.put(JSON_RELOADING_FORM_NUMBER, i10);
            reportOrStashToPending(new b0(jSONObject, GroupType.feedback, Lifetime.Session, "FormLoaded"));
            reportOrStashToPendingV2(this.analyticsV2Generator.m(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportFormSubmittedEvent(String str, FormTriggerType formTriggerType, long j10, FormViewType formViewType) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_FORM_TRIGGER_TYPE, formTriggerType != null ? formTriggerType.toString() : null);
            jSONObject.put(JSON_FORM_VIEW_TYPE, formViewType != null ? formViewType.toString() : null);
            jSONObject.put(JSON_FORM_ID, str);
            jSONObject.put(JSON_LAST_SUBMIT_TIMESTAMP, j10);
            reportOrStashToPending(new b0(jSONObject, GroupType.feedback, Lifetime.Session, "FormSubmitted"));
            reportOrStashToPendingV2(this.analyticsV2Generator.n(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportFormThankYouPromptEvent(String str, FormTriggerType formTriggerType, FormViewType formViewType, boolean z10, boolean z11, MDAppearanceMode mDAppearanceMode) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_FORM_TRIGGER_TYPE, formTriggerType != null ? formTriggerType.toString() : null);
            jSONObject.put(JSON_FORM_VIEW_TYPE, formViewType != null ? formViewType.toString() : null);
            jSONObject.put(JSON_FORM_ID, str);
            jSONObject.put(JSON_TYP_CLOSE_BUTTON, z10);
            jSONObject.put(JSON_TYP_IMAGE, z11);
            jSONObject.put(JSON_APPEARANCE_MODE, mDAppearanceMode.toString());
            reportOrStashToPending(new b0(jSONObject, GroupType.feedback, Lifetime.Session, "ThankYouPromptDisplayed"));
            reportOrStashToPendingV2(this.analyticsV2Generator.o(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportHandleNotificationEvent(String str, FormViewType formViewType, boolean z10, c cVar, MDExternalError mDExternalError) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_FORM_VIEW_TYPE, formViewType != null ? formViewType.toString() : null);
            jSONObject.put(JSON_FORM_ID, str);
            jSONObject.put(JSON_PRE_INIT, z10);
            jSONObject.put("method", cVar != null ? cVar.name() : null);
            jSONObject.put(JSON_ERROR_CODE, mDExternalError != null ? Integer.valueOf(mDExternalError.getErrorCode()) : null);
            jSONObject.put(JSON_ERROR_MESSAGE, mDExternalError != null ? mDExternalError.getMessage() : null);
            reportOrStashToPending(new b0(jSONObject, GroupType.api, Lifetime.Session, "HandleNotification"));
            reportOrStashToPendingV2(this.analyticsV2Generator.p(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportInitCallbackEvent(c cVar, Integer num, String str, long j10) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method", cVar != null ? cVar.name() : null);
            jSONObject.put(JSON_ERROR_CODE, num);
            jSONObject.put(JSON_ERROR_MESSAGE, str);
            jSONObject.put(JSON_DURATION, j10);
            reportOrStashToPending(new b0(jSONObject, GroupType.callback, Lifetime.Session, "InitCallback"));
            if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
                initCallbackV2(jSONObject);
                return;
            }
            if (cVar != c.failure) {
                this.preInitEventsV2.add(new Pair<>(b.initCallback, jSONObject));
                return;
            }
            c7 b10 = c7.b();
            c7.a aVar = c7.a.INIT_CALLBACK_EVENT;
            String a10 = b10.a(aVar, (String) null);
            JSONArray jSONArray = a10 == null ? new JSONArray() : new JSONArray(a10);
            jSONArray.put(jSONObject);
            c7.b().b(aVar, jSONArray.toString());
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportInitEvent() {
        try {
            reportOrStashToPending(new b0(null, GroupType.api, Lifetime.Session, "Init"));
            if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
                initV2();
            }
            this.preInitEventsV2.add(new Pair<>(b.init, null));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportInitOfflineMechanismEvent(long j10) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_TIMESTAMP_LAST_CACHED_DATA, j10);
            reportOrStashToPending(new b0(jSONObject, GroupType.internalSdk, Lifetime.Session, "InitOfflineMechanism"));
            if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
                initOfflineMechanismV2(jSONObject);
            }
            this.preInitEventsV2.add(new Pair<>(b.initOfflineMechanism, jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportInterceptMechanismEvent(long j10, long j11, String str, Reason reason, c cVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_START_TIME, j10);
            jSONObject.put(JSON_END_TIME, j11);
            jSONObject.put(JSON_FORM_ID, str);
            jSONObject.put(JSON_INVITATION_SKIPPED_REASON, reason == null ? null : reason.name());
            jSONObject.put(JSON_STATUS, cVar != null ? cVar.name() : null);
            reportOrStashToPending(new b0(jSONObject, GroupType.internalSdk, Lifetime.Session, "InterceptMechanism"));
            reportOrStashToPendingV2(this.analyticsV2Generator.s(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportInternalErrorEvent(int i10, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_ERROR_CODE, i10);
            jSONObject.put(JSON_ERROR_MESSAGE, str);
            reportOrStashToPending(new b0(jSONObject, GroupType.error, Lifetime.Session, "InternalError"));
            if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
                internalErrorV2(jSONObject);
            }
            this.preInitEventsV2.add(new Pair<>(b.internalError, jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportInvitationAcceptedEvent(String str, String str2, c3 c3Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_INVITATION_TYPE, str2);
            jSONObject.put(JSON_FORM_ID, str);
            jSONObject.put(JSON_STICKY_MODE, c3Var != null ? c3Var.b() : c3.c.No.toString());
            jSONObject.put(JSON_ACTION_BUTTONS_ENABLED, c3Var != null && c3Var.c());
            reportOrStashToPending(new b0(jSONObject, GroupType.feedback, Lifetime.Session, "InvitationAccepted"));
            reportOrStashToPendingV2(this.analyticsV2Generator.u(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportInvitationDeclinedEvent(String str, String str2, c3 c3Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_INVITATION_TYPE, str2);
            jSONObject.put(JSON_STICKY_MODE, c3Var.b());
            jSONObject.put(JSON_REASON, c3Var.a());
            jSONObject.put(JSON_ACTION_BUTTONS_ENABLED, c3Var.c());
            jSONObject.put(JSON_FORM_ID, str);
            reportOrStashToPending(new b0(jSONObject, GroupType.feedback, Lifetime.Session, "InvitationDeclined"));
            reportOrStashToPendingV2(this.analyticsV2Generator.v(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportInvitationDeferredEvent(String str, String str2, c3 c3Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_INVITATION_TYPE, str2);
            jSONObject.put(JSON_FORM_ID, str);
            jSONObject.put(JSON_STICKY_MODE, c3Var.b());
            jSONObject.put(JSON_REASON, c3Var.a());
            jSONObject.put(JSON_ACTION_BUTTONS_ENABLED, c3Var.c());
            reportOrStashToPending(new b0(jSONObject, GroupType.feedback, Lifetime.Session, "InvitationDeferred"));
            reportOrStashToPendingV2(this.analyticsV2Generator.w(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportInvitationDisplayedEvent(String str, String str2, c3 c3Var, MDAppearanceMode mDAppearanceMode) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_INVITATION_TYPE, str2);
            jSONObject.put(JSON_FORM_ID, str);
            jSONObject.put(JSON_ACTION_BUTTONS_ENABLED, c3Var != null && c3Var.c());
            jSONObject.put(JSON_STICKY_MODE, c3Var != null ? c3Var.b() : c3.c.No.toString());
            jSONObject.put(JSON_APPEARANCE_MODE, mDAppearanceMode != null ? mDAppearanceMode.toString() : com.google.maps.android.BuildConfig.TRAVIS);
            reportOrStashToPending(new b0(jSONObject, GroupType.feedback, Lifetime.Session, "InvitationDisplayed"));
            reportOrStashToPendingV2(this.analyticsV2Generator.x(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportLoggerEvent(MDLogLevel mDLogLevel) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_LOG_LEVEL, mDLogLevel != null ? mDLogLevel.toString() : null);
            reportOrStashToPending(new b0(jSONObject, GroupType.api, Lifetime.Application, "Logger"));
            if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
                loggerV2(jSONObject);
                return;
            }
            this.preInitEventsV2.add(new Pair<>(b.logger, jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected boolean reportMedalliaCrashEventImmediate(String str, long j10, String str2, Long l10) {
        a0 b0Var;
        try {
            if (!this.isSdkRunning) {
                return false;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_REASON, str);
            jSONObject.put("propertyId", l10);
            jSONObject.put("deviceId", c7.b().a(c7.a.DEVICE_ID, (String) null));
            jSONObject.put("osVersion", Build.VERSION.RELEASE);
            jSONObject.put("osName", "Android");
            jSONObject.put("sdkVersion", "4.4.0");
            if (this.isAnalyticsV2) {
                b0Var = this.analyticsV2Generator.a(jSONObject, str2, j10);
                if (b0Var == null) {
                    return true;
                }
            } else {
                b0Var = new b0(jSONObject, GroupType.error, Lifetime.Session, "MedalliaCrash");
            }
            return e1.a().b(b0Var);
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return false;
        }
    }

    protected void reportMediaCaptureCollectedEvent(c5 c5Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_FORM_ID, c5Var.getFormId());
            jSONObject.put(JSON_FEEDBACK_CLIENT_CORRELATION_ID, c5Var.b() != null ? c5Var.b() : UUID.randomUUID().toString());
            jSONObject.put(JSON_MEDIA_TYPE_CAPTURE, h5.d(c5Var.f()));
            jSONObject.put(JSON_MEDIA_CAPTURE_CLIENT_CORRELATION_ID, c5Var.d());
            reportOrStashToPending(new b0(jSONObject, GroupType.internalSdk, Lifetime.Session, "MediaCaptureCollected"));
            reportOrStashToPendingV2(this.analyticsV2Generator.z(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportMediaCaptureSubmitEvent(c5 c5Var, c cVar, MDExternalError mDExternalError, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_FORM_ID, c5Var.getFormId());
            jSONObject.put(JSON_FEEDBACK_CLIENT_CORRELATION_ID, c5Var.b() != null ? c5Var.b() : UUID.randomUUID().toString());
            jSONObject.put("method", cVar != null ? cVar.name() : null);
            jSONObject.put(JSON_MEDIA_CHANNEL_ID, str);
            jSONObject.put(JSON_MEDIA_CAPTURE_CLIENT_CORRELATION_ID, c5Var.d());
            jSONObject.put(JSON_ERROR_MESSAGE, mDExternalError != null ? mDExternalError.getMessage() : null);
            reportOrStashToPending(new b0(jSONObject, GroupType.internalSdk, Lifetime.Session, "MediaCaptureSubmit"));
            reportOrStashToPendingV2(this.analyticsV2Generator.A(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportMediaFeedbackRetryMechanismEvent(int i10) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_NUMBER_OF_FEEDBACKS, i10);
            reportOrStashToPending(new b0(jSONObject, GroupType.internalSdk, Lifetime.Session, "MediaFeedbackRetryMechanism"));
            reportOrStashToPendingV2(this.analyticsV2Generator.B(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportNativeTargetEvaluatorEvent(long j10, long j11, String str, h2.a aVar, String str2, String str3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_START_TIME, j10);
            jSONObject.put(JSON_END_TIME, j11);
            jSONObject.put(JSON_FORM_ID, str);
            jSONObject.put(JSON_FORM_STATUS, aVar != null ? aVar.name() : null);
            jSONObject.put(JSON_RESULT, str2);
            jSONObject.put(JSON_INITIATOR, str3);
            reportOrStashToPending(new b0(jSONObject, GroupType.internalSdk, Lifetime.Session, "NativeTargetEvaluator"));
            reportOrStashToPendingV2(this.analyticsV2Generator.C(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    void reportOrStashToPending(b0 b0Var) {
        if (b0Var == null) {
            return;
        }
        if (this.isSdkRunning) {
            report(b0Var);
        } else {
            this.pendingEvents.add(b0Var);
        }
    }

    protected void reportPreInitEvents() {
        if (this.pendingEvents.isEmpty()) {
            return;
        }
        Iterator<b0> it = this.pendingEvents.iterator();
        while (it.hasNext()) {
            b0 next = it.next();
            next.l();
            report(next);
        }
        this.pendingEvents.clear();
    }

    protected void reportPreloadMechanismEvent(long j10, long j11, String str, h2.a aVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_START_TIME, j10);
            jSONObject.put(JSON_END_TIME, j11);
            jSONObject.put(JSON_FORM_ID, str);
            jSONObject.put(JSON_FORM_STATUS, aVar != null ? aVar.name() : null);
            reportOrStashToPending(new b0(jSONObject, GroupType.internalSdk, Lifetime.Session, "PreloadMechanism"));
            if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
                preloadMechanismV2(jSONObject);
                return;
            }
            this.preInitEventsV2.add(new Pair<>(b.preloadMechanism, jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportPromptAcceptedEvent(String str, String str2, c3 c3Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_INVITATION_TYPE, str2);
            jSONObject.put(JSON_APP_RATING_ID, str);
            jSONObject.put(JSON_ACTION_BUTTONS_ENABLED, c3Var.c());
            jSONObject.put(JSON_STICKY_MODE, c3Var.b());
            reportOrStashToPending(new b0(jSONObject, GroupType.appRating, Lifetime.Session, "PromptAccepted"));
            reportOrStashToPendingV2(this.analyticsV2Generator.E(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportPromptDeclinedEvent(String str, String str2, c3 c3Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_INVITATION_TYPE, str2);
            jSONObject.put(JSON_APP_RATING_ID, str);
            jSONObject.put(JSON_STICKY_MODE, c3Var.b());
            jSONObject.put(JSON_REASON, c3Var.a());
            jSONObject.put(JSON_ACTION_BUTTONS_ENABLED, c3Var.c());
            reportOrStashToPending(new b0(jSONObject, GroupType.appRating, Lifetime.Session, "PromptDeclined"));
            reportOrStashToPendingV2(this.analyticsV2Generator.F(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportPromptDeferredEvent(String str, String str2, c3 c3Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_INVITATION_TYPE, str2);
            jSONObject.put(JSON_APP_RATING_ID, str);
            jSONObject.put(JSON_STICKY_MODE, c3Var.b());
            jSONObject.put(JSON_REASON, c3Var.a());
            jSONObject.put(JSON_ACTION_BUTTONS_ENABLED, c3Var.c());
            reportOrStashToPending(new b0(jSONObject, GroupType.appRating, Lifetime.Session, "PromptDeferred"));
            reportOrStashToPendingV2(this.analyticsV2Generator.G(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportPromptDisplayedEvent(String str, String str2, c3 c3Var, MDAppearanceMode mDAppearanceMode) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_INVITATION_TYPE, str2);
            jSONObject.put(JSON_APP_RATING_ID, str);
            jSONObject.put(JSON_ACTION_BUTTONS_ENABLED, c3Var.c());
            jSONObject.put(JSON_STICKY_MODE, c3Var.b());
            jSONObject.put(JSON_APPEARANCE_MODE, mDAppearanceMode.toString());
            reportOrStashToPending(new b0(jSONObject, GroupType.appRating, Lifetime.Session, "PromptDisplayed"));
            reportOrStashToPendingV2(this.analyticsV2Generator.H(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportPromptTriggeredEvent(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_APP_RATING_ID, str);
            reportOrStashToPending(new b0(jSONObject, GroupType.appRating, Lifetime.Session, "PromptTriggered"));
            reportOrStashToPendingV2(this.analyticsV2Generator.I(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportRefreshSessionEvent(long j10, long j11, long j12, long j13, String str, c cVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_START_TIME, j10);
            jSONObject.put(JSON_END_TIME, j11);
            jSONObject.put(JSON_TIME_IN_BACKGROUND, j12);
            jSONObject.put(JSON_SESSION_INACTIVITY_TIME, j13);
            jSONObject.put(JSON_PREVIOUS_SESSION_ID, str);
            jSONObject.put(JSON_STATUS, cVar != null ? cVar.name() : null);
            reportOrStashToPending(new b0(jSONObject, GroupType.internalSdk, Lifetime.Session, "RefreshSession"));
            reportOrStashToPendingV2(this.analyticsV2Generator.J(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportResourcesSizeEvent() {
        Double d10;
        if (!this.isTreResourceReady || !this.isFormResourcesReady) {
            z3.e("Can't report ResourcesSizeEvent, Resources not ready yet");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_TARGET_ENGINE_SIZE, e2.e());
            jSONObject.put(JSON_FORMS_RESOURCES_SIZE, e2.c());
            jSONObject.put(JSON_TEMPLATES_SIZE, e2.f());
            jSONObject.put(JSON_TOTAL_DIRECTORY_SIZE, e2.b());
            jSONObject.put(JSON_DB_SIZE, e1.a().b());
            try {
                d10 = t0.c().a().getSdkConfiguration().getMedalliaDigitalBrain().getMaxDbFileSizeInMb();
            } catch (Exception unused) {
                z3.b("Unable to get maxDbFileSize from config, use default value");
                d10 = null;
            }
            if (e1.a().a(d10)) {
                jSONObject.put(ANALYTICS_TABLE_SIZE, e1.a().c(a0.a.AnalyticsData));
                jSONObject.put(UJ_TABLE_SIZE, e1.a().c(a0.a.UserJourneyData));
            }
            reportOrStashToPending(new b0(jSONObject, GroupType.internalSdk, Lifetime.Session, "ResourcesSize"));
            reportOrStashToPendingV2(this.analyticsV2Generator.K(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportRestClientEvent(long j10, long j11, String str, int i10, int i11, Double d10) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_START_TIME, j10);
            jSONObject.put(JSON_END_TIME, j11);
            jSONObject.put("url", str);
            jSONObject.put(JSON_RESPONSE_CODE, i10);
            jSONObject.put(JSON_NUMBER_OF_RETRIES, i11);
            jSONObject.put(JSON_PAYLOAD_SIZE, d10);
            reportOrStashToPending(new b0(jSONObject, GroupType.internalSdk, Lifetime.Session, "RestClient"));
            if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
                reportRestClientV2Event(jSONObject);
            }
            this.preInitEventsV2.add(new Pair<>(b.restClient, jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportRestoreFromKillSDKEvent(long j10) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_RESTORE_TIME, j10);
            jSONObject.put(JSON_KILL_SDK_TIMESTAMP, c7.b().a(c7.a.SDK_KILL_TIMESTAMP, 0L));
            jSONObject.put(JSON_KILLED_SDK_VERSION, c7.b().a(c7.a.LAST_SDK_VERSION, (String) null));
            jSONObject.put(JSON_KILLED_OS_VERSION, c7.b().a(c7.a.LAST_OS_VERSION, (String) null));
            reportOrStashToPending(new b0(jSONObject, GroupType.internalSdk, Lifetime.Session, "RestoreFromKillSDK"));
            if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
                restoreFromKillSDKV2(jSONObject);
            }
            this.preInitEventsV2.add(new Pair<>(b.restoreFromKillSDK, jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportRevertStopSdkEvent() {
        try {
            JSONObject jSONObject = new JSONObject();
            reportOrStashToPending(new b0(jSONObject, GroupType.api, Lifetime.Application, "RevertStopSDK"));
            if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
                revertStopSDKV2(jSONObject);
            }
            this.preInitEventsV2.add(new Pair<>(b.revertStopSDK, jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportSetActivityEvent(Activity activity) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (activity != null) {
                jSONObject.put(JSON_ACTIVITY_NAME, activity.getClass().getSimpleName());
            }
            reportOrStashToPending(new b0(jSONObject, GroupType.internalSdk, Lifetime.Session, "SetActivity"));
            if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
                setActivityV2(jSONObject);
                return;
            }
            this.preInitEventsV2.add(new Pair<>(b.setActivity, jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportSetCustomAppearanceEvent(MDAppearanceMode mDAppearanceMode) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_APPEARANCE_MODE, mDAppearanceMode.toString());
            reportOrStashToPending(new b0(jSONObject, GroupType.internalSdk, Lifetime.Application, "SetCustomAppearance"));
            reportOrStashToPendingV2(this.analyticsV2Generator.P(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportSetCustomInterceptCallbackEvent(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_ID, str);
            jSONObject.put(JSON_ENGAGEMENT_TYPE, str2);
            reportOrStashToPending(new b0(jSONObject, GroupType.callback, Lifetime.Session, "SetCustomInterceptCallback"));
            reportOrStashToPendingV2(this.analyticsV2Generator.Q(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportSetCustomInterceptListenerEvent() {
        try {
            reportOrStashToPending(new b0(null, GroupType.api, Lifetime.Application, "SetCustomInterceptListener"));
            if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
                setCustomInterceptListenerV2();
            }
            this.preInitEventsV2.add(new Pair<>(b.setCustomInterceptListener, null));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportSetCustomParameterEvent(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(JSON_CUSTOM_PARAMETER_NAME, str);
                reportOrStashToPending(new b0(jSONObject, GroupType.api, Lifetime.Application, "SetCustomParameter"));
                if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
                    setCustomParameterV2(jSONObject);
                }
                this.preInitEventsV2.add(new Pair<>(b.setCustomParameter, jSONObject));
            }
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportSetCustomParametersEvent(HashMap<String, Object> hashMap) {
        if (hashMap != null) {
            try {
                if (!hashMap.isEmpty()) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(JSON_CUSTOM_PARAMETER_NAMES, hashMap);
                    reportOrStashToPending(new b0(jSONObject, GroupType.api, Lifetime.Application, "SetCustomParameters"));
                    if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
                        setCustomParametersV2(jSONObject);
                    }
                    this.preInitEventsV2.add(new Pair<>(b.setCustomParameters, jSONObject));
                }
            } catch (Exception e10) {
                z3.c(e10.getMessage());
            }
        }
    }

    protected void reportSetFeedbackCallbackEvent(String str, String str2, FormTriggerType formTriggerType, String str3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method", str);
            jSONObject.put(JSON_FORM_ID, str2);
            jSONObject.put(JSON_FORM_TRIGGER_TYPE, formTriggerType != null ? formTriggerType.toString() : null);
            jSONObject.put(JSON_FEEDBACK_CLIENT_CORRELATION_ID, str3);
            reportOrStashToPending(new b0(jSONObject, GroupType.callback, Lifetime.Session, "SetFeedbackCallback"));
            reportOrStashToPendingV2(this.analyticsV2Generator.T(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportSetFeedbackListenerEvent() {
        try {
            reportOrStashToPending(new b0(null, GroupType.api, Lifetime.Application, "SetFeedbackListener"));
            if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
                setFeedbackListenerV2();
            }
            this.preInitEventsV2.add(new Pair<>(b.setFeedbackListener, null));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportSetFormCallbackEvent(String str, String str2, FormTriggerType formTriggerType) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method", str);
            jSONObject.put(JSON_FORM_ID, str2);
            jSONObject.put(JSON_FORM_TRIGGER_TYPE, formTriggerType != null ? formTriggerType.toString() : null);
            reportOrStashToPending(new b0(jSONObject, GroupType.callback, Lifetime.Session, "SetFormCallback"));
            reportOrStashToPendingV2(this.analyticsV2Generator.U(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportSetFormListenerEvent() {
        try {
            reportOrStashToPending(new b0(null, GroupType.api, Lifetime.Application, "SetFormListener"));
            if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
                setFormListenerV2();
            }
            this.preInitEventsV2.add(new Pair<>(b.setFormListener, null));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportSetInterceptCallbackEvent(String str, String str2, String str3, String str4, c3 c3Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method", str);
            jSONObject.put(JSON_ID, str2);
            jSONObject.put(JSON_INVITE_TYPE, str3);
            jSONObject.put(JSON_ENGAGEMENT_TYPE, str4);
            if (c3Var != null) {
                jSONObject.put(JSON_STICKY_MODE, c3Var.b());
                jSONObject.put(JSON_ACTION_BUTTONS_ENABLED, c3Var.c());
                if (c3Var.d()) {
                    jSONObject.put(JSON_DEFERRED_REASON, c3Var.a());
                }
            }
            reportOrStashToPending(new b0(jSONObject, GroupType.callback, Lifetime.Session, "SetInterceptCallback"));
            reportOrStashToPendingV2(this.analyticsV2Generator.V(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportSetInterceptListenerEvent() {
        try {
            reportOrStashToPending(new b0(null, GroupType.api, Lifetime.Application, "SetInterceptListener"));
            if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
                setInterceptListenerV2();
            }
            this.preInitEventsV2.add(new Pair<>(b.setInterceptListener, null));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    @Deprecated
    protected void reportSetInvitationListenerEvent() {
        try {
            reportOrStashToPending(new b0(null, GroupType.api, Lifetime.Application, "SetInvitationListener"));
            if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
                setInvitationListenerV2();
            }
            this.preInitEventsV2.add(new Pair<>(b.setInvitationListener, null));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportSetUserIdEvent(Boolean bool) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_IS_USER_ID_EMPTY, bool);
            reportOrStashToPending(new b0(jSONObject, GroupType.api, Lifetime.Application, "SetUserId"));
            reportOrStashToPendingV2(this.analyticsV2Generator.W(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportShowFormCallbackEvent(c cVar, Integer num, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method", cVar != null ? cVar.name() : null);
            jSONObject.put(JSON_ERROR_CODE, num);
            jSONObject.put(JSON_ERROR_MESSAGE, str);
            reportOrStashToPending(new b0(jSONObject, GroupType.callback, Lifetime.Session, "ShowFormCallback"));
            reportOrStashToPendingV2(this.analyticsV2Generator.X(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportShowFormEvent(String str, FormViewType formViewType, boolean z10) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_FORM_VIEW_TYPE, formViewType != null ? formViewType.toString() : null);
            jSONObject.put(JSON_FORM_ID, str);
            jSONObject.put(JSON_IS_FAST_LOADING_FORM, z10 ? 1 : 0);
            reportOrStashToPending(new b0(jSONObject, GroupType.api, Lifetime.Session, "ShowForm"));
            reportOrStashToPendingV2(this.analyticsV2Generator.Y(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportStopSDKEventImmediated(boolean z10) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(CLEAR_DATA, z10);
            e1.a().b(new b0(jSONObject, GroupType.api, Lifetime.Application, "StopSDK"));
            if (this.isSdkRunning && CollectorsInfrastructure.getInstance().isInitialized()) {
                stopSDKV2(jSONObject);
            }
            this.preInitEventsV2.add(new Pair<>(b.stopSDK, jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportSubmitFeedbackEvent(a2 a2Var, long j10, c cVar, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_FEEDBACK_CLIENT_CORRELATION_ID, a2Var.b() != null ? a2Var.b() : UUID.randomUUID().toString());
            jSONObject.put(JSON_FEEDBACK_UUID, str);
            jSONObject.put(JSON_STATUS, cVar != null ? cVar.name() : null);
            jSONObject.put(JSON_SUBMITTED_TIMESTAMP, a2Var.e());
            jSONObject.put(JSON_DELIVERED_TIMESTAMP, j10);
            jSONObject.put(JSON_NUMBER_OF_RETRIES, a2Var.d());
            jSONObject.put(JSON_FORM_TRIGGER_TYPE, a2Var.c() != null ? a2Var.c().toString() : null);
            jSONObject.put(JSON_FORM_ID, a2Var.getFormId());
            reportOrStashToPending(new b0(jSONObject, GroupType.internalSdk, Lifetime.Session, "SubmitFeedback"));
            reportOrStashToPendingV2(this.analyticsV2Generator.a0(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void reportTargetEvaluatorEvent(long j10, long j11, String str, h2.a aVar, String str2, String str3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_START_TIME, j10);
            jSONObject.put(JSON_END_TIME, j11);
            jSONObject.put(JSON_FORM_ID, str);
            jSONObject.put(JSON_FORM_STATUS, aVar != null ? aVar.name() : null);
            jSONObject.put(JSON_RESULT_FROM_JS, str2);
            jSONObject.put(JSON_INITIATOR, str3);
            reportOrStashToPending(new b0(jSONObject, GroupType.internalSdk, Lifetime.Session, "TargetEvaluator"));
            reportOrStashToPendingV2(this.analyticsV2Generator.b0(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    public void setFormResourcesReady(boolean z10) {
        this.isFormResourcesReady = z10;
    }

    public void setTreResourceReady(boolean z10) {
        this.isTreResourceReady = z10;
    }

    protected void updateCustomLocaleEvent(String str, boolean z10) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_LOCALE, str);
            jSONObject.put(JSON_IS_VALID, z10);
            reportOrStashToPending(new b0(jSONObject, GroupType.api, Lifetime.Session, "UpdateCustomLocale"));
            reportOrStashToPendingV2(this.analyticsV2Generator.c0(jSONObject));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    private void report(i iVar) {
        if (this.isAnalyticsEnabled) {
            setChanged();
            notifyObservers(iVar);
        }
    }
}
