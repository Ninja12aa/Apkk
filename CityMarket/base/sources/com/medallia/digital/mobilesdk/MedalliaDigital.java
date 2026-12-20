package com.medallia.digital.mobilesdk;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class MedalliaDigital {
    private static final C2611u1 killSwitch = new C2611u1();
    private static C2549j2 medalliaDigitalBrain;

    public class a extends RunnableC2573n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MDResultCallback f24031a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Application f24032b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f24033c;

        public a(MDResultCallback mDResultCallback, Application application, String str) {
            this.f24031a = mDResultCallback;
            this.f24032b = application;
            this.f24033c = str;
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            if (MedalliaDigital.isSdkVersionSupported()) {
                this.f24031a.onError(new MDExternalError(MDExternalError.ExternalError.OS_VERSION_IS_NOT_SUPPORTED));
                return;
            }
            if (this.f24032b == null) {
                this.f24031a.onError(new MDExternalError(MDExternalError.ExternalError.APPLICATION_IS_NULL));
                return;
            }
            if (S1.c().b() == null) {
                S1.a(this.f24032b);
                if (MedalliaDigital.isSdkStopped()) {
                    this.f24031a.onError(new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED));
                    return;
                } else {
                    A1.b();
                    C2638z3.b().a(this.f24032b);
                }
            }
            if (MedalliaDigital.isSdkStopped()) {
                this.f24031a.onError(new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED));
                return;
            }
            J1.e("SDK init started");
            MedalliaDigital.initMedalliaDigitalBrainIfNecessary();
            MedalliaDigital.medalliaDigitalBrain.b(this.f24033c, this.f24031a);
        }
    }

    public class b extends RunnableC2573n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f24034a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MDResultCallback f24035b;

        public b(String str, MDResultCallback mDResultCallback) {
            this.f24034a = str;
            this.f24035b = mDResultCallback;
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            MedalliaDigital.medalliaDigitalBrain.c(this.f24034a, this.f24035b);
        }
    }

    public static void closeEngagement(MDResultCallback mDResultCallback) {
        J1.e("Close Engagement was called");
        if (isSdkVersionSupported()) {
            MDExternalError mDExternalError = new MDExternalError(MDExternalError.ExternalError.OS_VERSION_IS_NOT_SUPPORTED);
            J1.c(mDExternalError.getMessage());
            mDResultCallback.onError(mDExternalError);
            return;
        }
        if (isSdkStopped()) {
            MDExternalError mDExternalError2 = new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED);
            J1.c(mDExternalError2.getMessage());
            mDResultCallback.onError(mDExternalError2);
        } else {
            if (isSdkKilled()) {
                MDExternalError mDExternalError3 = new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED);
                J1.c(mDExternalError3.getMessage());
                mDResultCallback.onError(mDExternalError3);
                return;
            }
            C2549j2 c2549j2 = medalliaDigitalBrain;
            if (c2549j2 != null) {
                c2549j2.a(mDResultCallback);
            } else if (mDResultCallback != null) {
                MDExternalError mDExternalError4 = new MDExternalError(MDExternalError.ExternalError.SDK_NOT_INITIALIZED);
                J1.c(mDExternalError4.getMessage());
                mDResultCallback.onError(mDExternalError4);
            }
        }
    }

    public static void customInterceptTrigger(String str, MDInterceptActionType mDInterceptActionType, MDFailureCallback mDFailureCallback) {
        if (isSdkVersionSupported()) {
            MDExternalError mDExternalError = new MDExternalError(MDExternalError.ExternalError.OS_VERSION_IS_NOT_SUPPORTED);
            J1.c(mDExternalError.getMessage());
            mDFailureCallback.onError(mDExternalError);
        } else if (isSdkStopped()) {
            MDExternalError mDExternalError2 = new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED);
            J1.c(mDExternalError2.getMessage());
            mDFailureCallback.onError(mDExternalError2);
        } else if (!isSdkKilled()) {
            initMedalliaDigitalBrainIfNecessary();
            medalliaDigitalBrain.a(str, mDInterceptActionType, mDFailureCallback);
        } else {
            MDExternalError mDExternalError3 = new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED);
            J1.c(mDExternalError3.getMessage());
            mDFailureCallback.onError(mDExternalError3);
        }
    }

    public static void disableIntercept() {
        if (isSdkVersionSupported()) {
            return;
        }
        if (isSdkStopped()) {
            J1.c(new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED).getMessage());
        } else if (isSdkKilled()) {
            J1.c(new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED).getMessage());
        } else {
            initMedalliaDigitalBrainIfNecessary();
            medalliaDigitalBrain.a(false);
        }
    }

    public static void enableIntercept() {
        if (isSdkVersionSupported()) {
            return;
        }
        if (isSdkStopped()) {
            J1.c(new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED).getMessage());
        } else if (isSdkKilled()) {
            J1.c(new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED).getMessage());
        } else {
            initMedalliaDigitalBrainIfNecessary();
            medalliaDigitalBrain.a(true);
        }
    }

    public static MDCustomFormData getCustomFormData(String str) {
        J1.e("getCustomFormData was called");
        if (isSdkVersionSupported()) {
            return null;
        }
        if (isSdkStopped()) {
            J1.c(new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED).getMessage());
            return null;
        }
        if (isSdkKilled()) {
            J1.c(new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED).getMessage());
            return null;
        }
        C2549j2 c2549j2 = medalliaDigitalBrain;
        if (c2549j2 != null && c2549j2.e()) {
            return medalliaDigitalBrain.b(str);
        }
        J1.c(new MDExternalError(MDExternalError.ExternalError.SDK_NOT_INITIALIZED).getMessage());
        return null;
    }

    public static C2549j2 getMedalliaDigitalBrain() {
        return medalliaDigitalBrain;
    }

    public static void handleNotification(String str, MDResultCallback mDResultCallback) {
        if (isSdkVersionSupported()) {
            MDExternalError mDExternalError = new MDExternalError(MDExternalError.ExternalError.OS_VERSION_IS_NOT_SUPPORTED);
            J1.c(mDExternalError.getMessage());
            mDResultCallback.onError(mDExternalError);
        } else if (isSdkStopped()) {
            MDExternalError mDExternalError2 = new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED);
            J1.c(mDExternalError2.getMessage());
            mDResultCallback.onError(mDExternalError2);
        } else if (!isSdkKilled()) {
            initMedalliaDigitalBrainIfNecessary();
            medalliaDigitalBrain.a(str, mDResultCallback);
        } else {
            MDExternalError mDExternalError3 = new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED);
            J1.c(mDExternalError3.getMessage());
            mDResultCallback.onError(mDExternalError3);
        }
    }

    public static void init(Application application, String str, MDResultCallback mDResultCallback) {
        S3.b().a().execute(new a(mDResultCallback, application, str));
    }

    public static void initMedalliaDigitalBrainIfNecessary() {
        if (medalliaDigitalBrain == null) {
            medalliaDigitalBrain = new C2549j2();
        }
    }

    private static boolean isSdkKilled() {
        return killSwitch.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isSdkStopped() {
        return C2638z3.b().a(C2638z3.a.SDK_STOPPED, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isSdkVersionSupported() {
        return Build.VERSION.SDK_INT < 29;
    }

    public static void revertStopSDK() {
        if (isSdkVersionSupported()) {
            return;
        }
        if (isSdkKilled()) {
            J1.c(new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED).getMessage());
        } else {
            initMedalliaDigitalBrainIfNecessary();
            medalliaDigitalBrain.i();
        }
    }

    public static void setActivity(Activity activity) {
        J1.e("setActivity was called");
        if (isSdkVersionSupported()) {
            return;
        }
        if (isSdkStopped()) {
            J1.c(new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED).getMessage());
        } else if (isSdkKilled()) {
            J1.c(new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED).getMessage());
        } else {
            initMedalliaDigitalBrainIfNecessary();
            medalliaDigitalBrain.a(activity);
        }
    }

    public static void setCustomAppearance(MDAppearanceMode mDAppearanceMode) {
        J1.e("setCustomAppearance was called: " + mDAppearanceMode.name());
        if (isSdkVersionSupported()) {
            return;
        }
        if (isSdkStopped()) {
            J1.c(new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED).getMessage());
        } else if (isSdkKilled()) {
            J1.c(new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED).getMessage());
        } else {
            initMedalliaDigitalBrainIfNecessary();
            medalliaDigitalBrain.a(mDAppearanceMode);
        }
    }

    public static void setCustomFormListener(MDCustomFormListener mDCustomFormListener) {
        if (isSdkVersionSupported()) {
            return;
        }
        if (isSdkStopped()) {
            J1.c(new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED).getMessage());
        } else if (isSdkKilled()) {
            J1.c(new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED).getMessage());
        } else {
            initMedalliaDigitalBrainIfNecessary();
            medalliaDigitalBrain.a(mDCustomFormListener);
        }
    }

    public static void setCustomInterceptListener(MDCustomInterceptListener mDCustomInterceptListener) {
        if (isSdkVersionSupported()) {
            return;
        }
        if (isSdkStopped()) {
            J1.c(new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED).getMessage());
        } else if (isSdkKilled()) {
            J1.c(new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED).getMessage());
        } else {
            initMedalliaDigitalBrainIfNecessary();
            medalliaDigitalBrain.a(mDCustomInterceptListener);
        }
    }

    public static void setCustomParameter(String str, Object obj) {
        if (isSdkVersionSupported()) {
            return;
        }
        if (isSdkStopped()) {
            J1.c(new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED).getMessage());
        } else if (isSdkKilled()) {
            J1.c(new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED).getMessage());
        } else {
            initMedalliaDigitalBrainIfNecessary();
            medalliaDigitalBrain.a(str, obj);
        }
    }

    public static void setCustomParameters(HashMap<String, Object> map) {
        if (isSdkVersionSupported()) {
            return;
        }
        if (isSdkStopped()) {
            J1.c(new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED).getMessage());
        } else if (isSdkKilled()) {
            J1.c(new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED).getMessage());
        } else {
            initMedalliaDigitalBrainIfNecessary();
            medalliaDigitalBrain.a(map);
        }
    }

    public static void setDebugForm(boolean z10) {
        J1.e("setDebugForm was called");
        if (isSdkVersionSupported()) {
            return;
        }
        if (isSdkStopped()) {
            J1.c(new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED).getMessage());
        } else if (isSdkKilled()) {
            J1.c(new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED).getMessage());
        } else {
            initMedalliaDigitalBrainIfNecessary();
            medalliaDigitalBrain.b(z10);
        }
    }

    public static void setFeedbackListener(MDFeedbackListener mDFeedbackListener) {
        if (isSdkVersionSupported()) {
            return;
        }
        if (isSdkStopped()) {
            J1.c(new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED).getMessage());
        } else if (isSdkKilled()) {
            J1.c(new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED).getMessage());
        } else {
            initMedalliaDigitalBrainIfNecessary();
            medalliaDigitalBrain.a(mDFeedbackListener);
        }
    }

    public static void setFormListener(MDFormListener mDFormListener) {
        if (isSdkVersionSupported()) {
            return;
        }
        if (isSdkStopped()) {
            J1.c(new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED).getMessage());
        } else if (isSdkKilled()) {
            J1.c(new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED).getMessage());
        } else {
            initMedalliaDigitalBrainIfNecessary();
            medalliaDigitalBrain.a(mDFormListener);
        }
    }

    public static void setInterceptListener(MDInterceptListener mDInterceptListener) {
        if (isSdkVersionSupported()) {
            return;
        }
        if (isSdkStopped()) {
            J1.c(new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED).getMessage());
        } else if (isSdkKilled()) {
            J1.c(new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED).getMessage());
        } else {
            initMedalliaDigitalBrainIfNecessary();
            medalliaDigitalBrain.a(mDInterceptListener);
        }
    }

    public static void setLogLevel(MDLogLevel mDLogLevel) {
        if (isSdkVersionSupported()) {
            return;
        }
        if (isSdkStopped()) {
            J1.c(new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED).getMessage());
        } else if (isSdkKilled()) {
            J1.c(new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED).getMessage());
        } else {
            initMedalliaDigitalBrainIfNecessary();
            medalliaDigitalBrain.a(mDLogLevel);
        }
    }

    public static void setSdkFramework(MDSdkFrameworkType mDSdkFrameworkType) {
        if (isSdkVersionSupported()) {
            return;
        }
        J1.e("setSdkFramework was called");
        if (isSdkStopped()) {
            J1.c(new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED).getMessage());
        } else if (isSdkKilled()) {
            J1.c(new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED).getMessage());
        } else {
            initMedalliaDigitalBrainIfNecessary();
            medalliaDigitalBrain.a(mDSdkFrameworkType);
        }
    }

    public static void setTouchEventListener(MDTouchListener mDTouchListener) {
        if (isSdkVersionSupported()) {
            return;
        }
        if (isSdkStopped()) {
            J1.c(new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED).getMessage());
        } else if (isSdkKilled()) {
            J1.c(new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED).getMessage());
        } else {
            initMedalliaDigitalBrainIfNecessary();
            medalliaDigitalBrain.a(mDTouchListener);
        }
    }

    public static void setUserId(String str) {
        J1.e("setUserId was called");
        if (isSdkVersionSupported()) {
            return;
        }
        if (isSdkStopped()) {
            J1.c(new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED).getMessage());
        } else if (isSdkKilled()) {
            J1.c(new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED).getMessage());
        } else {
            initMedalliaDigitalBrainIfNecessary();
            medalliaDigitalBrain.c(str);
        }
    }

    public static void showForm(String str, MDResultCallback mDResultCallback) {
        J1.e("Show form was called");
        if (isSdkVersionSupported()) {
            MDExternalError mDExternalError = new MDExternalError(MDExternalError.ExternalError.OS_VERSION_IS_NOT_SUPPORTED);
            J1.c(mDExternalError.getMessage());
            mDResultCallback.onError(mDExternalError);
            return;
        }
        if (isSdkStopped()) {
            MDExternalError mDExternalError2 = new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED);
            J1.c(mDExternalError2.getMessage());
            mDResultCallback.onError(mDExternalError2);
        } else if (isSdkKilled()) {
            MDExternalError mDExternalError3 = new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED);
            J1.c(mDExternalError3.getMessage());
            mDResultCallback.onError(mDExternalError3);
        } else if (medalliaDigitalBrain != null) {
            S3.b().a().execute(new b(str, mDResultCallback));
        } else if (mDResultCallback != null) {
            MDExternalError mDExternalError4 = new MDExternalError(MDExternalError.ExternalError.SDK_NOT_INITIALIZED);
            J1.c(mDExternalError4.getMessage());
            mDResultCallback.onError(mDExternalError4);
        }
    }

    public static void stopSDK(boolean z10) {
        if (isSdkVersionSupported()) {
            return;
        }
        if (isSdkKilled()) {
            J1.c(new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED).getMessage());
        } else {
            initMedalliaDigitalBrainIfNecessary();
            medalliaDigitalBrain.c(z10);
        }
    }

    public static void updateBrainOnMigration() {
        medalliaDigitalBrain = null;
        initMedalliaDigitalBrainIfNecessary();
    }

    public static void updateCustomLocale(String str, MDCallback mDCallback) {
        if (isSdkVersionSupported()) {
            return;
        }
        if (isSdkStopped()) {
            J1.c(new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED).getMessage());
        } else if (isSdkKilled()) {
            J1.c(new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED).getMessage());
        } else {
            initMedalliaDigitalBrainIfNecessary();
            medalliaDigitalBrain.a(str, mDCallback);
        }
    }
}
