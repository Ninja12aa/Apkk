package com.alphasoluciones.medallia;

import android.util.Log;
import com.alphasoluciones.medallia.MedalliaEO;
import com.genexus.android.core.activities.ActivityHelper;
import com.genexus.android.core.externalapi.h;
import com.genexus.android.websockets.WebSocketClient;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.google.android.gms.location.places.Place;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.messaging.Constants;
import com.medallia.digital.mobilesdk.MDAppearanceMode;
import com.medallia.digital.mobilesdk.MDCallback;
import com.medallia.digital.mobilesdk.MDCustomInterceptListener;
import com.medallia.digital.mobilesdk.MDCustomInterceptListenerData;
import com.medallia.digital.mobilesdk.MDCustomInterceptPayload;
import com.medallia.digital.mobilesdk.MDExternalError;
import com.medallia.digital.mobilesdk.MDFeedbackListener;
import com.medallia.digital.mobilesdk.MDFeedbackListenerData;
import com.medallia.digital.mobilesdk.MDFormListener;
import com.medallia.digital.mobilesdk.MDFormListenerData;
import com.medallia.digital.mobilesdk.MDInterceptListener;
import com.medallia.digital.mobilesdk.MDInterceptListenerData;
import com.medallia.digital.mobilesdk.MDLogLevel;
import com.medallia.digital.mobilesdk.MDResultCallback;
import com.medallia.digital.mobilesdk.MedalliaDigital;
import ha.q;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import x2.n0;

/* loaded from: classes.dex */
public final class MedalliaEO extends com.genexus.android.core.externalapi.h {
    private static final String EVENT_ON_CLOSE_ENGAGEMENT = "onCloseEngagement";
    private static final String EVENT_ON_FEEDBACK_SUBMITTED = "onFeedbackSubmitted";
    private static final String EVENT_ON_FORM_CLOSED = "onFormClosed";
    private static final String EVENT_ON_FORM_DISMISSED = "onFormDismissed";
    private static final String EVENT_ON_FORM_DISPLAYED = "onFormDisplayed";
    private static final String EVENT_ON_FORM_LINK_SELECTED = "onFormLinkSelected";
    private static final String EVENT_ON_FORM_SUBMITTED = "onFormSubmitted";
    private static final String EVENT_ON_FORM_THANK_YOU_PROMPT = "onFormThankYouPrompt";
    private static final String EVENT_ON_HANDLE_NOTIFICATION = "onHandleNotification";
    public static final String EVENT_ON_INITIALIZATION = "onInitialization";
    private static final String EVENT_ON_INTERCEPT_ACCEPTED = "onInterceptAccepted";
    private static final String EVENT_ON_INTERCEPT_CLOSED = "onInterceptClosed";
    private static final String EVENT_ON_INTERCEPT_DECLINED = "onInterceptDeclined";
    private static final String EVENT_ON_INTERCEPT_DEFERRED = "onInterceptDeferred";
    private static final String EVENT_ON_INTERCEPT_DISPLAYED = "onInterceptDisplayed";
    private static final String EVENT_ON_INTERCEPT_TRIGGER_IN_APP_REVIEW = "onInterceptTriggerInAppReview";
    private static final String EVENT_ON_SHOW_FORM = "onShowForm";
    private static final String EVENT_ON_TARGET_EVALUATION_SUCCESS = "onTargetEvaluationSuccess";
    private static final String EVENT_ON_UPDATE_CUSTOM_LOCALE = "onUpdateCustomLocale";
    private static final String LOG_TAG = "MedalliaSDKEOAPI";
    private static final String METHOD_CLOSE_ENGAGEMENT = "closeEngagement";
    private static final String METHOD_DEBUG_LEVEL = "DebugLevel";
    private static final String METHOD_HANDLE_NOTIFICATION = "handleNotification";
    private static final String METHOD_INITIALIZATION = "Initialization";
    private static final String METHOD_SET_CUSTOM_APPEARANCE = "setCustomAppearance";
    private static final String METHOD_SET_CUSTOM_PARAMETER = "setCustomParameter";
    private static final String METHOD_SET_CUSTOM_PARAMETERS = "setCustomParameters";
    private static final String METHOD_SHOW_FORM = "ShowForm";
    private static final String METHOD_STOP_SDK = "stopSDK";
    private static final String METHOD_SUPPRESS_TARGETING = "SuppressTargeting";
    private static final String METHOD_UPDATE_CUSTOM_LOCALE = "updateCustomLocale";
    public static final String OBJECT_NAME = "MedalliaDigitalSDK.MedalliaDigitalApi";
    private static final String PROPERTY_ANDROID_TOKEN = "AndroidToken";
    private static final String PROPERTY_IOS_TOKEN = "iOSToken";
    private h.d getTokenString;
    private final h.d mCloseEngagement;
    private final h.d mCustomAppearance;
    private final h.d mDebugLevel;
    private final h.d mHandleNotification;
    private final h.d mInit;
    private final h.d mSetCustomParameter;
    private final h.d mSetCustomParameters;
    private final h.d mShowForm;
    private final h.d mStopSDK;
    private final h.d mSuppressTargeting;
    private final h.d mUpdateCustomLocale;
    private h.d setTokenString;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(aa.g gVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void initCustomInterceptListener() {
            MedalliaDigital.setCustomInterceptListener(new MDCustomInterceptListener() { // from class: com.alphasoluciones.medallia.MedalliaEO$Companion$initCustomInterceptListener$1
                @Override // com.medallia.digital.mobilesdk.MDCustomInterceptListener
                public void onTargetEvaluationSuccess(MDCustomInterceptListenerData mDCustomInterceptListenerData) {
                    MedalliaEO.Companion companion = MedalliaEO.Companion;
                    Object[] objArr = new Object[4];
                    objArr[0] = mDCustomInterceptListenerData != null ? Long.valueOf(mDCustomInterceptListenerData.getFormPreloadTimestamp()) : "";
                    objArr[1] = mDCustomInterceptListenerData != null ? Long.valueOf(mDCustomInterceptListenerData.getTargetingEvaluationTimestamp()) : "";
                    String engagementId = mDCustomInterceptListenerData != null ? mDCustomInterceptListenerData.getEngagementId() : null;
                    if (engagementId == null) {
                        engagementId = "";
                    }
                    objArr[2] = engagementId;
                    MDCustomInterceptPayload customInterceptPayload = mDCustomInterceptListenerData != null ? mDCustomInterceptListenerData.getCustomInterceptPayload() : null;
                    objArr[3] = customInterceptPayload != null ? customInterceptPayload : "";
                    companion.fireEvent("onTargetEvaluationSuccess", objArr);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void initFeedbackListeners() {
            MedalliaDigital.setFeedbackListener(new MDFeedbackListener() { // from class: com.alphasoluciones.medallia.MedalliaEO$Companion$initFeedbackListeners$1
                @Override // com.medallia.digital.mobilesdk.MDFeedbackListener
                public void onFeedbackSubmitted(MDFeedbackListenerData mDFeedbackListenerData) {
                    MedalliaEO.Companion companion = MedalliaEO.Companion;
                    Object[] objArr = new Object[3];
                    String feedbackClientCorrelationId = mDFeedbackListenerData != null ? mDFeedbackListenerData.getFeedbackClientCorrelationId() : null;
                    if (feedbackClientCorrelationId == null) {
                        feedbackClientCorrelationId = "";
                    }
                    objArr[0] = feedbackClientCorrelationId;
                    objArr[1] = mDFeedbackListenerData != null ? Long.valueOf(mDFeedbackListenerData.getTimestamp()) : "";
                    String feedbackPayload = mDFeedbackListenerData != null ? mDFeedbackListenerData.getFeedbackPayload() : null;
                    objArr[2] = feedbackPayload != null ? feedbackPayload : "";
                    companion.fireEvent("onFeedbackSubmitted", objArr);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void initFormListeners() {
            MedalliaDigital.setFormListener(new MDFormListener() { // from class: com.alphasoluciones.medallia.MedalliaEO$Companion$initFormListeners$1
                @Override // com.medallia.digital.mobilesdk.MDFormListener
                public void onFormClosed(MDFormListenerData mDFormListenerData) {
                    MedalliaEO.Companion companion = MedalliaEO.Companion;
                    Object[] objArr = new Object[8];
                    objArr[0] = mDFormListenerData != null ? Long.valueOf(mDFormListenerData.getTimestamp()) : "";
                    String engagementId = mDFormListenerData != null ? mDFormListenerData.getEngagementId() : null;
                    if (engagementId == null) {
                        engagementId = "";
                    }
                    objArr[1] = engagementId;
                    Object formTriggerType = mDFormListenerData != null ? mDFormListenerData.getFormTriggerType() : null;
                    if (formTriggerType == null) {
                        formTriggerType = "";
                    }
                    objArr[2] = formTriggerType;
                    objArr[3] = "";
                    String url = mDFormListenerData != null ? mDFormListenerData.getUrl() : null;
                    if (url == null) {
                        url = "";
                    }
                    objArr[4] = url;
                    objArr[5] = mDFormListenerData != null ? Boolean.valueOf(mDFormListenerData.isBlocked()) : "";
                    String formLocaleSet = mDFormListenerData != null ? mDFormListenerData.getFormLocaleSet() : null;
                    if (formLocaleSet == null) {
                        formLocaleSet = "";
                    }
                    objArr[6] = formLocaleSet;
                    String formLocaleDisplay = mDFormListenerData != null ? mDFormListenerData.getFormLocaleDisplay() : null;
                    objArr[7] = formLocaleDisplay != null ? formLocaleDisplay : "";
                    companion.fireEvent("onFormClosed", objArr);
                }

                @Override // com.medallia.digital.mobilesdk.MDFormListener
                public void onFormDismissed(MDFormListenerData mDFormListenerData) {
                    MedalliaEO.Companion companion = MedalliaEO.Companion;
                    Object[] objArr = new Object[8];
                    objArr[0] = mDFormListenerData != null ? Long.valueOf(mDFormListenerData.getTimestamp()) : "";
                    String engagementId = mDFormListenerData != null ? mDFormListenerData.getEngagementId() : null;
                    if (engagementId == null) {
                        engagementId = "";
                    }
                    objArr[1] = engagementId;
                    Object formTriggerType = mDFormListenerData != null ? mDFormListenerData.getFormTriggerType() : null;
                    if (formTriggerType == null) {
                        formTriggerType = "";
                    }
                    objArr[2] = formTriggerType;
                    objArr[3] = "";
                    String url = mDFormListenerData != null ? mDFormListenerData.getUrl() : null;
                    if (url == null) {
                        url = "";
                    }
                    objArr[4] = url;
                    objArr[5] = mDFormListenerData != null ? Boolean.valueOf(mDFormListenerData.isBlocked()) : "";
                    String formLocaleSet = mDFormListenerData != null ? mDFormListenerData.getFormLocaleSet() : null;
                    if (formLocaleSet == null) {
                        formLocaleSet = "";
                    }
                    objArr[6] = formLocaleSet;
                    String formLocaleDisplay = mDFormListenerData != null ? mDFormListenerData.getFormLocaleDisplay() : null;
                    objArr[7] = formLocaleDisplay != null ? formLocaleDisplay : "";
                    companion.fireEvent("onFormDismissed", objArr);
                }

                @Override // com.medallia.digital.mobilesdk.MDFormListener
                public void onFormDisplayed(MDFormListenerData mDFormListenerData) {
                    MedalliaEO.Companion companion = MedalliaEO.Companion;
                    Object[] objArr = new Object[8];
                    objArr[0] = mDFormListenerData != null ? Long.valueOf(mDFormListenerData.getTimestamp()) : "";
                    String engagementId = mDFormListenerData != null ? mDFormListenerData.getEngagementId() : null;
                    if (engagementId == null) {
                        engagementId = "";
                    }
                    objArr[1] = engagementId;
                    Object formTriggerType = mDFormListenerData != null ? mDFormListenerData.getFormTriggerType() : null;
                    if (formTriggerType == null) {
                        formTriggerType = "";
                    }
                    objArr[2] = formTriggerType;
                    objArr[3] = "";
                    String url = mDFormListenerData != null ? mDFormListenerData.getUrl() : null;
                    if (url == null) {
                        url = "";
                    }
                    objArr[4] = url;
                    objArr[5] = mDFormListenerData != null ? Boolean.valueOf(mDFormListenerData.isBlocked()) : "";
                    String formLocaleSet = mDFormListenerData != null ? mDFormListenerData.getFormLocaleSet() : null;
                    if (formLocaleSet == null) {
                        formLocaleSet = "";
                    }
                    objArr[6] = formLocaleSet;
                    String formLocaleDisplay = mDFormListenerData != null ? mDFormListenerData.getFormLocaleDisplay() : null;
                    objArr[7] = formLocaleDisplay != null ? formLocaleDisplay : "";
                    companion.fireEvent("onFormDisplayed", objArr);
                }

                @Override // com.medallia.digital.mobilesdk.MDFormListener
                public void onFormLinkSelected(MDFormListenerData mDFormListenerData) {
                    MedalliaEO.Companion companion = MedalliaEO.Companion;
                    Object[] objArr = new Object[8];
                    objArr[0] = mDFormListenerData != null ? Long.valueOf(mDFormListenerData.getTimestamp()) : "";
                    String engagementId = mDFormListenerData != null ? mDFormListenerData.getEngagementId() : null;
                    if (engagementId == null) {
                        engagementId = "";
                    }
                    objArr[1] = engagementId;
                    Object formTriggerType = mDFormListenerData != null ? mDFormListenerData.getFormTriggerType() : null;
                    if (formTriggerType == null) {
                        formTriggerType = "";
                    }
                    objArr[2] = formTriggerType;
                    objArr[3] = "";
                    String url = mDFormListenerData != null ? mDFormListenerData.getUrl() : null;
                    if (url == null) {
                        url = "";
                    }
                    objArr[4] = url;
                    objArr[5] = mDFormListenerData != null ? Boolean.valueOf(mDFormListenerData.isBlocked()) : "";
                    String formLocaleSet = mDFormListenerData != null ? mDFormListenerData.getFormLocaleSet() : null;
                    if (formLocaleSet == null) {
                        formLocaleSet = "";
                    }
                    objArr[6] = formLocaleSet;
                    String formLocaleDisplay = mDFormListenerData != null ? mDFormListenerData.getFormLocaleDisplay() : null;
                    objArr[7] = formLocaleDisplay != null ? formLocaleDisplay : "";
                    companion.fireEvent("onFormLinkSelected", objArr);
                }

                @Override // com.medallia.digital.mobilesdk.MDFormListener
                public void onFormSubmitted(MDFormListenerData mDFormListenerData) {
                    MedalliaEO.Companion companion = MedalliaEO.Companion;
                    Object[] objArr = new Object[8];
                    objArr[0] = mDFormListenerData != null ? Long.valueOf(mDFormListenerData.getTimestamp()) : "";
                    String engagementId = mDFormListenerData != null ? mDFormListenerData.getEngagementId() : null;
                    if (engagementId == null) {
                        engagementId = "";
                    }
                    objArr[1] = engagementId;
                    Object formTriggerType = mDFormListenerData != null ? mDFormListenerData.getFormTriggerType() : null;
                    if (formTriggerType == null) {
                        formTriggerType = "";
                    }
                    objArr[2] = formTriggerType;
                    objArr[3] = "";
                    String url = mDFormListenerData != null ? mDFormListenerData.getUrl() : null;
                    if (url == null) {
                        url = "";
                    }
                    objArr[4] = url;
                    objArr[5] = mDFormListenerData != null ? Boolean.valueOf(mDFormListenerData.isBlocked()) : "";
                    String formLocaleSet = mDFormListenerData != null ? mDFormListenerData.getFormLocaleSet() : null;
                    if (formLocaleSet == null) {
                        formLocaleSet = "";
                    }
                    objArr[6] = formLocaleSet;
                    String formLocaleDisplay = mDFormListenerData != null ? mDFormListenerData.getFormLocaleDisplay() : null;
                    objArr[7] = formLocaleDisplay != null ? formLocaleDisplay : "";
                    companion.fireEvent("onFormSubmitted", objArr);
                }

                @Override // com.medallia.digital.mobilesdk.MDFormListener
                public void onFormThankYouPrompt(MDFormListenerData mDFormListenerData) {
                    MedalliaEO.Companion companion = MedalliaEO.Companion;
                    Object[] objArr = new Object[8];
                    objArr[0] = mDFormListenerData != null ? Long.valueOf(mDFormListenerData.getTimestamp()) : "";
                    String engagementId = mDFormListenerData != null ? mDFormListenerData.getEngagementId() : null;
                    if (engagementId == null) {
                        engagementId = "";
                    }
                    objArr[1] = engagementId;
                    Object formTriggerType = mDFormListenerData != null ? mDFormListenerData.getFormTriggerType() : null;
                    if (formTriggerType == null) {
                        formTriggerType = "";
                    }
                    objArr[2] = formTriggerType;
                    objArr[3] = "";
                    String url = mDFormListenerData != null ? mDFormListenerData.getUrl() : null;
                    if (url == null) {
                        url = "";
                    }
                    objArr[4] = url;
                    objArr[5] = mDFormListenerData != null ? Boolean.valueOf(mDFormListenerData.isBlocked()) : "";
                    String formLocaleSet = mDFormListenerData != null ? mDFormListenerData.getFormLocaleSet() : null;
                    if (formLocaleSet == null) {
                        formLocaleSet = "";
                    }
                    objArr[6] = formLocaleSet;
                    String formLocaleDisplay = mDFormListenerData != null ? mDFormListenerData.getFormLocaleDisplay() : null;
                    objArr[7] = formLocaleDisplay != null ? formLocaleDisplay : "";
                    companion.fireEvent("onFormThankYouPrompt", objArr);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void initInterceptListeners() {
            MedalliaDigital.setInterceptListener(new MDInterceptListener() { // from class: com.alphasoluciones.medallia.MedalliaEO$Companion$initInterceptListeners$1
                @Override // com.medallia.digital.mobilesdk.MDInterceptListener
                public void onInterceptAccepted(MDInterceptListenerData mDInterceptListenerData) {
                    MedalliaEO.Companion companion = MedalliaEO.Companion;
                    Object[] objArr = new Object[4];
                    objArr[0] = mDInterceptListenerData != null ? Long.valueOf(mDInterceptListenerData.getTimestamp()) : "";
                    String engagementId = mDInterceptListenerData != null ? mDInterceptListenerData.getEngagementId() : null;
                    if (engagementId == null) {
                        engagementId = "";
                    }
                    objArr[1] = engagementId;
                    Object engagementType = mDInterceptListenerData != null ? mDInterceptListenerData.getEngagementType() : null;
                    if (engagementType == null) {
                        engagementType = "";
                    }
                    objArr[2] = engagementType;
                    String reason = mDInterceptListenerData != null ? mDInterceptListenerData.getReason() : null;
                    objArr[3] = reason != null ? reason : "";
                    companion.fireEvent("onInterceptAccepted", objArr);
                }

                @Override // com.medallia.digital.mobilesdk.MDInterceptListener
                public void onInterceptClosed(MDInterceptListenerData mDInterceptListenerData) {
                    MedalliaEO.Companion companion = MedalliaEO.Companion;
                    Object[] objArr = new Object[4];
                    objArr[0] = mDInterceptListenerData != null ? Long.valueOf(mDInterceptListenerData.getTimestamp()) : "";
                    String engagementId = mDInterceptListenerData != null ? mDInterceptListenerData.getEngagementId() : null;
                    if (engagementId == null) {
                        engagementId = "";
                    }
                    objArr[1] = engagementId;
                    Object engagementType = mDInterceptListenerData != null ? mDInterceptListenerData.getEngagementType() : null;
                    if (engagementType == null) {
                        engagementType = "";
                    }
                    objArr[2] = engagementType;
                    String reason = mDInterceptListenerData != null ? mDInterceptListenerData.getReason() : null;
                    objArr[3] = reason != null ? reason : "";
                    companion.fireEvent("onInterceptClosed", objArr);
                }

                @Override // com.medallia.digital.mobilesdk.MDInterceptListener
                public void onInterceptDeclined(MDInterceptListenerData mDInterceptListenerData) {
                    MedalliaEO.Companion companion = MedalliaEO.Companion;
                    Object[] objArr = new Object[4];
                    objArr[0] = mDInterceptListenerData != null ? Long.valueOf(mDInterceptListenerData.getTimestamp()) : "";
                    String engagementId = mDInterceptListenerData != null ? mDInterceptListenerData.getEngagementId() : null;
                    if (engagementId == null) {
                        engagementId = "";
                    }
                    objArr[1] = engagementId;
                    Object engagementType = mDInterceptListenerData != null ? mDInterceptListenerData.getEngagementType() : null;
                    if (engagementType == null) {
                        engagementType = "";
                    }
                    objArr[2] = engagementType;
                    String reason = mDInterceptListenerData != null ? mDInterceptListenerData.getReason() : null;
                    objArr[3] = reason != null ? reason : "";
                    companion.fireEvent("onInterceptDeclined", objArr);
                }

                @Override // com.medallia.digital.mobilesdk.MDInterceptListener
                public void onInterceptDeferred(MDInterceptListenerData mDInterceptListenerData) {
                    MedalliaEO.Companion companion = MedalliaEO.Companion;
                    Object[] objArr = new Object[4];
                    objArr[0] = mDInterceptListenerData != null ? Long.valueOf(mDInterceptListenerData.getTimestamp()) : "";
                    String engagementId = mDInterceptListenerData != null ? mDInterceptListenerData.getEngagementId() : null;
                    if (engagementId == null) {
                        engagementId = "";
                    }
                    objArr[1] = engagementId;
                    Object engagementType = mDInterceptListenerData != null ? mDInterceptListenerData.getEngagementType() : null;
                    if (engagementType == null) {
                        engagementType = "";
                    }
                    objArr[2] = engagementType;
                    String reason = mDInterceptListenerData != null ? mDInterceptListenerData.getReason() : null;
                    objArr[3] = reason != null ? reason : "";
                    companion.fireEvent("onInterceptDeferred", objArr);
                }

                @Override // com.medallia.digital.mobilesdk.MDInterceptListener
                public void onInterceptDisplayed(MDInterceptListenerData mDInterceptListenerData) {
                    MedalliaEO.Companion companion = MedalliaEO.Companion;
                    Object[] objArr = new Object[4];
                    objArr[0] = mDInterceptListenerData != null ? Long.valueOf(mDInterceptListenerData.getTimestamp()) : "";
                    String engagementId = mDInterceptListenerData != null ? mDInterceptListenerData.getEngagementId() : null;
                    if (engagementId == null) {
                        engagementId = "";
                    }
                    objArr[1] = engagementId;
                    Object engagementType = mDInterceptListenerData != null ? mDInterceptListenerData.getEngagementType() : null;
                    if (engagementType == null) {
                        engagementType = "";
                    }
                    objArr[2] = engagementType;
                    String reason = mDInterceptListenerData != null ? mDInterceptListenerData.getReason() : null;
                    objArr[3] = reason != null ? reason : "";
                    companion.fireEvent("onInterceptDisplayed", objArr);
                }

                @Override // com.medallia.digital.mobilesdk.MDInterceptListener
                public void onInterceptTriggerInAppReview(MDInterceptListenerData mDInterceptListenerData) {
                    MedalliaEO.Companion companion = MedalliaEO.Companion;
                    Object[] objArr = new Object[4];
                    objArr[0] = mDInterceptListenerData != null ? Long.valueOf(mDInterceptListenerData.getTimestamp()) : "";
                    String engagementId = mDInterceptListenerData != null ? mDInterceptListenerData.getEngagementId() : null;
                    if (engagementId == null) {
                        engagementId = "";
                    }
                    objArr[1] = engagementId;
                    Object engagementType = mDInterceptListenerData != null ? mDInterceptListenerData.getEngagementType() : null;
                    if (engagementType == null) {
                        engagementType = "";
                    }
                    objArr[2] = engagementType;
                    String reason = mDInterceptListenerData != null ? mDInterceptListenerData.getReason() : null;
                    objArr[3] = reason != null ? reason : "";
                    companion.fireEvent("onInterceptTriggerInAppReview", objArr);
                }
            });
        }

        public final void fireEvent(String str, Object... objArr) {
            List l10;
            aa.k.f(str, "eventName");
            aa.k.f(objArr, "eventArgs");
            n0 n0Var = new n0(MedalliaEO.OBJECT_NAME, str);
            l10 = o9.o.l(Arrays.copyOf(objArr, objArr.length));
            n0Var.c(l10);
        }
    }

    public static class ResultCallback implements MDResultCallback, MDCallback {
        public static final int $stable = 0;
        private final String eventName;

        public ResultCallback(String str) {
            aa.k.f(str, "eName");
            this.eventName = str;
        }

        @Override // com.medallia.digital.mobilesdk.MDResultCallback, com.medallia.digital.mobilesdk.MDCallback
        public void onError(MDExternalError mDExternalError) {
            aa.k.f(mDExternalError, Constants.IPC_BUNDLE_KEY_SEND_ERROR);
            String str = "Failed to " + this.eventName + ": " + mDExternalError.getMessage();
            Log.e(MedalliaEO.LOG_TAG, str);
            MedalliaEO.Companion.fireEvent(this.eventName, Integer.valueOf(mDExternalError.getErrorCode()), str);
        }

        @Override // com.medallia.digital.mobilesdk.MDResultCallback
        public void onSuccess() {
            Log.d(MedalliaEO.LOG_TAG, "1: " + this.eventName);
            if (q.n(this.eventName, MedalliaEO.EVENT_ON_INITIALIZATION, true)) {
                Log.d(MedalliaEO.LOG_TAG, "2: " + this.eventName);
                MedalliaDigital.setActivity(ActivityHelper.n());
                Companion companion = MedalliaEO.Companion;
                companion.initInterceptListeners();
                companion.initFormListeners();
                companion.initFeedbackListeners();
                companion.initCustomInterceptListener();
            }
            String str = this.eventName + " successfully";
            Log.d(MedalliaEO.LOG_TAG, str);
            MedalliaEO.Companion.fireEvent(this.eventName, 0, str);
        }

        @Override // com.medallia.digital.mobilesdk.MDCallback
        public void onSuccess(String str) {
            String str2 = this.eventName + ": " + str;
            Log.d(MedalliaEO.LOG_TAG, str2);
            MedalliaEO.Companion.fireEvent(this.eventName, 0, str2);
        }
    }

    public MedalliaEO(x2.m mVar) {
        super(mVar);
        h.d dVar = new h.d() { // from class: com.alphasoluciones.medallia.a
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m mInit$lambda$0;
                mInit$lambda$0 = MedalliaEO.mInit$lambda$0(MedalliaEO.this, list);
                return mInit$lambda$0;
            }
        };
        this.mInit = dVar;
        h.d dVar2 = new h.d() { // from class: com.alphasoluciones.medallia.j
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m mShowForm$lambda$2;
                mShowForm$lambda$2 = MedalliaEO.mShowForm$lambda$2(MedalliaEO.this, list);
                return mShowForm$lambda$2;
            }
        };
        this.mShowForm = dVar2;
        h.d dVar3 = new h.d() { // from class: com.alphasoluciones.medallia.k
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m mSetCustomParameter$lambda$3;
                mSetCustomParameter$lambda$3 = MedalliaEO.mSetCustomParameter$lambda$3(list);
                return mSetCustomParameter$lambda$3;
            }
        };
        this.mSetCustomParameter = dVar3;
        h.d dVar4 = new h.d() { // from class: com.alphasoluciones.medallia.l
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m mSetCustomParameters$lambda$4;
                mSetCustomParameters$lambda$4 = MedalliaEO.mSetCustomParameters$lambda$4(list);
                return mSetCustomParameters$lambda$4;
            }
        };
        this.mSetCustomParameters = dVar4;
        h.d dVar5 = new h.d() { // from class: com.alphasoluciones.medallia.m
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m mSuppressTargeting$lambda$5;
                mSuppressTargeting$lambda$5 = MedalliaEO.mSuppressTargeting$lambda$5(list);
                return mSuppressTargeting$lambda$5;
            }
        };
        this.mSuppressTargeting = dVar5;
        h.d dVar6 = new h.d() { // from class: com.alphasoluciones.medallia.n
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m mStopSDK$lambda$6;
                mStopSDK$lambda$6 = MedalliaEO.mStopSDK$lambda$6(list);
                return mStopSDK$lambda$6;
            }
        };
        this.mStopSDK = dVar6;
        h.d dVar7 = new h.d() { // from class: com.alphasoluciones.medallia.o
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m mUpdateCustomLocale$lambda$7;
                mUpdateCustomLocale$lambda$7 = MedalliaEO.mUpdateCustomLocale$lambda$7(list);
                return mUpdateCustomLocale$lambda$7;
            }
        };
        this.mUpdateCustomLocale = dVar7;
        h.d dVar8 = new h.d() { // from class: com.alphasoluciones.medallia.b
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m mCloseEngagement$lambda$8;
                mCloseEngagement$lambda$8 = MedalliaEO.mCloseEngagement$lambda$8(list);
                return mCloseEngagement$lambda$8;
            }
        };
        this.mCloseEngagement = dVar8;
        h.d dVar9 = new h.d() { // from class: com.alphasoluciones.medallia.c
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m mCustomAppearance$lambda$9;
                mCustomAppearance$lambda$9 = MedalliaEO.mCustomAppearance$lambda$9(list);
                return mCustomAppearance$lambda$9;
            }
        };
        this.mCustomAppearance = dVar9;
        h.d dVar10 = new h.d() { // from class: com.alphasoluciones.medallia.d
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m mDebugLevel$lambda$10;
                mDebugLevel$lambda$10 = MedalliaEO.mDebugLevel$lambda$10(list);
                return mDebugLevel$lambda$10;
            }
        };
        this.mDebugLevel = dVar10;
        h.d dVar11 = new h.d() { // from class: com.alphasoluciones.medallia.g
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m mHandleNotification$lambda$12;
                mHandleNotification$lambda$12 = MedalliaEO.mHandleNotification$lambda$12(MedalliaEO.this, list);
                return mHandleNotification$lambda$12;
            }
        };
        this.mHandleNotification = dVar11;
        this.getTokenString = new h.d() { // from class: com.alphasoluciones.medallia.h
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m tokenString$lambda$13;
                tokenString$lambda$13 = MedalliaEO.getTokenString$lambda$13(list);
                return tokenString$lambda$13;
            }
        };
        h.d dVar12 = new h.d() { // from class: com.alphasoluciones.medallia.i
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m tokenString$lambda$14;
                tokenString$lambda$14 = MedalliaEO.setTokenString$lambda$14(list);
                return tokenString$lambda$14;
            }
        };
        this.setTokenString = dVar12;
        addPropertyHandler(PROPERTY_ANDROID_TOKEN, this.getTokenString, dVar12);
        addPropertyHandler(PROPERTY_IOS_TOKEN, this.getTokenString, this.setTokenString);
        addMethodHandler(METHOD_INITIALIZATION, 0, dVar);
        addMethodHandler(METHOD_SHOW_FORM, 1, dVar2);
        addMethodHandler(METHOD_SET_CUSTOM_PARAMETER, 2, dVar3);
        addMethodHandler(METHOD_SET_CUSTOM_PARAMETERS, 1, dVar4);
        addMethodHandler(METHOD_SUPPRESS_TARGETING, 1, dVar5);
        addMethodHandler(METHOD_STOP_SDK, 1, dVar6);
        addMethodHandler(METHOD_UPDATE_CUSTOM_LOCALE, 1, dVar7);
        addMethodHandler(METHOD_CLOSE_ENGAGEMENT, 0, dVar8);
        addMethodHandler(METHOD_SET_CUSTOM_APPEARANCE, 1, dVar9);
        addMethodHandler(METHOD_DEBUG_LEVEL, 1, dVar10);
        addMethodHandler(METHOD_HANDLE_NOTIFICATION, 1, dVar11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.genexus.android.core.externalapi.m getTokenString$lambda$13(List list) {
        return com.genexus.android.core.externalapi.m.f7135e.i(MSingleton.INSTANCE.getTokenString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.genexus.android.core.externalapi.m mCloseEngagement$lambda$8(List list) {
        MedalliaDigital.closeEngagement(new ResultCallback(EVENT_ON_CLOSE_ENGAGEMENT));
        return com.genexus.android.core.externalapi.m.f7136f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.genexus.android.core.externalapi.m mCustomAppearance$lambda$9(List list) {
        MedalliaDigital.setCustomAppearance(q.n((String) list.get(0), "L", true) ? MDAppearanceMode.light : MDAppearanceMode.dark);
        return com.genexus.android.core.externalapi.m.f7136f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final com.genexus.android.core.externalapi.m mDebugLevel$lambda$10(List list) {
        MDLogLevel mDLogLevel;
        Object obj = list.get(0);
        aa.k.d(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj;
        switch (str.hashCode()) {
            case Place.TYPE_HOME_GOODS_STORE /* 49 */:
                if (str.equals(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED)) {
                    mDLogLevel = MDLogLevel.FATAL;
                    break;
                }
                mDLogLevel = MDLogLevel.OFF;
                break;
            case Place.TYPE_HOSPITAL /* 50 */:
                if (str.equals("2")) {
                    mDLogLevel = MDLogLevel.ERROR;
                    break;
                }
                mDLogLevel = MDLogLevel.OFF;
                break;
            case Place.TYPE_INSURANCE_AGENCY /* 51 */:
                if (str.equals("3")) {
                    mDLogLevel = MDLogLevel.WARN;
                    break;
                }
                mDLogLevel = MDLogLevel.OFF;
                break;
            case Place.TYPE_JEWELRY_STORE /* 52 */:
                if (str.equals("4")) {
                    mDLogLevel = MDLogLevel.INFO;
                    break;
                }
                mDLogLevel = MDLogLevel.OFF;
                break;
            case Place.TYPE_LAUNDRY /* 53 */:
                if (str.equals("5")) {
                    mDLogLevel = MDLogLevel.DEBUG;
                    break;
                }
                mDLogLevel = MDLogLevel.OFF;
                break;
            default:
                mDLogLevel = MDLogLevel.OFF;
                break;
        }
        MedalliaDigital.setLogLevel(mDLogLevel);
        return com.genexus.android.core.externalapi.m.f7136f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.genexus.android.core.externalapi.m mHandleNotification$lambda$12(MedalliaEO medalliaEO, List list) {
        aa.k.f(medalliaEO, "this$0");
        final String str = (String) list.get(0);
        if (str == null || str.length() == 0) {
            Companion.fireEvent(EVENT_ON_HANDLE_NOTIFICATION, Integer.valueOf(ModuleDescriptor.MODULE_VERSION), "formId is empty");
        } else {
            medalliaEO.getActivity().runOnUiThread(new Runnable() { // from class: com.alphasoluciones.medallia.e
                @Override // java.lang.Runnable
                public final void run() {
                    MedalliaEO.mHandleNotification$lambda$12$lambda$11(str);
                }
            });
        }
        return com.genexus.android.core.externalapi.m.f7136f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mHandleNotification$lambda$12$lambda$11(String str) {
        MedalliaDigital.handleNotification(str, new ResultCallback(EVENT_ON_HANDLE_NOTIFICATION));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.genexus.android.core.externalapi.m mInit$lambda$0(MedalliaEO medalliaEO, List list) {
        aa.k.f(medalliaEO, "this$0");
        MSingleton mSingleton = MSingleton.INSTANCE;
        if (mSingleton.getTokenString().length() == 0) {
            Companion.fireEvent(EVENT_ON_INITIALIZATION, Integer.valueOf(ModuleDescriptor.MODULE_VERSION), "Token String is empty");
        } else {
            MedalliaDigital.init(medalliaEO.getActivity().getApplication(), mSingleton.getTokenString(), new ResultCallback(EVENT_ON_INITIALIZATION));
        }
        return com.genexus.android.core.externalapi.m.f7136f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.genexus.android.core.externalapi.m mSetCustomParameter$lambda$3(List list) {
        MedalliaDigital.setCustomParameter((String) list.get(0), list.get(1));
        return com.genexus.android.core.externalapi.m.f7136f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.genexus.android.core.externalapi.m mSetCustomParameters$lambda$4(List list) {
        HashMap hashMap = new HashMap();
        r3.f fVar = (r3.f) list.get(0);
        Log.d(LOG_TAG, "eventData: " + fVar);
        if (fVar != null) {
            Iterator<E> it = fVar.iterator();
            while (it.hasNext()) {
                r3.b bVar = (r3.b) it.next();
                Log.d(LOG_TAG, "parameter: " + bVar);
                Object a10 = bVar != null ? bVar.a(AppMeasurementSdk.ConditionalUserProperty.NAME) : null;
                aa.k.d(a10, "null cannot be cast to non-null type kotlin.String");
                Object a11 = bVar.a("value");
                aa.k.e(a11, "value");
                hashMap.put((String) a10, a11);
            }
        }
        MedalliaDigital.setCustomParameters(hashMap);
        return com.genexus.android.core.externalapi.m.f7136f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.genexus.android.core.externalapi.m mShowForm$lambda$2(MedalliaEO medalliaEO, List list) {
        aa.k.f(medalliaEO, "this$0");
        Object obj = list.get(0);
        aa.k.d(obj, "null cannot be cast to non-null type kotlin.String");
        final String str = (String) obj;
        Log.d(LOG_TAG, "formId: " + str);
        if (str.length() == 0) {
            Companion.fireEvent(EVENT_ON_SHOW_FORM, Integer.valueOf(ModuleDescriptor.MODULE_VERSION), "Form Id is empty");
        } else {
            medalliaEO.getActivity().runOnUiThread(new Runnable() { // from class: com.alphasoluciones.medallia.f
                @Override // java.lang.Runnable
                public final void run() {
                    MedalliaEO.mShowForm$lambda$2$lambda$1(str);
                }
            });
        }
        return com.genexus.android.core.externalapi.m.f7136f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mShowForm$lambda$2$lambda$1(String str) {
        aa.k.f(str, "$formId");
        MedalliaDigital.showForm(str, new ResultCallback(EVENT_ON_SHOW_FORM));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.genexus.android.core.externalapi.m mStopSDK$lambda$6(List list) {
        boolean parseBoolean = Boolean.parseBoolean(list.get(0).toString());
        Log.d(LOG_TAG, "mSuppressTargeting: " + parseBoolean);
        if (parseBoolean) {
            MedalliaDigital.stopSDK(false);
        } else {
            MedalliaDigital.revertStopSDK();
        }
        return com.genexus.android.core.externalapi.m.f7136f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.genexus.android.core.externalapi.m mSuppressTargeting$lambda$5(List list) {
        boolean parseBoolean = Boolean.parseBoolean(list.get(0).toString());
        Log.d(LOG_TAG, "mSuppressTargeting: " + parseBoolean);
        if (parseBoolean) {
            MedalliaDigital.disableIntercept();
        } else {
            MedalliaDigital.enableIntercept();
        }
        return com.genexus.android.core.externalapi.m.f7136f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.genexus.android.core.externalapi.m mUpdateCustomLocale$lambda$7(List list) {
        String str = (String) list.get(0);
        if (str == null || str.length() == 0) {
            Companion.fireEvent(EVENT_ON_UPDATE_CUSTOM_LOCALE, Integer.valueOf(ModuleDescriptor.MODULE_VERSION), "Locale Format is empty");
        } else {
            MedalliaDigital.updateCustomLocale(str, new ResultCallback(EVENT_ON_UPDATE_CUSTOM_LOCALE));
        }
        return com.genexus.android.core.externalapi.m.f7136f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.genexus.android.core.externalapi.m setTokenString$lambda$14(List list) {
        MSingleton.INSTANCE.setTokenString(list.get(0).toString());
        return com.genexus.android.core.externalapi.m.f7136f;
    }
}
