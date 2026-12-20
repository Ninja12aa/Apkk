package com.medallia.digital.mobilesdk;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import com.medallia.digital.mobilesdk.MDExternalError;
import com.medallia.digital.mobilesdk.c7;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class MedalliaDigital {
    private static final k3 killSwitch = new k3();
    private static p4 medalliaDigitalBrain;

    public static void closeEngagement(MDResultCallback mDResultCallback) {
        MDExternalError mDExternalError;
        z3.e("Close Engagement was called");
        if (isBelowApi28()) {
            mDExternalError = new MDExternalError(MDExternalError.ExternalError.OS_VERSION_IS_NOT_SUPPORTED);
        } else if (isSdkStopped()) {
            mDExternalError = new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED);
        } else {
            if (!isSdkKilled()) {
                p4 p4Var = medalliaDigitalBrain;
                if (p4Var != null) {
                    p4Var.a(mDResultCallback);
                    return;
                } else {
                    if (mDResultCallback != null) {
                        MDExternalError mDExternalError2 = new MDExternalError(MDExternalError.ExternalError.SDK_NOT_INITIALIZED);
                        z3.c(mDExternalError2.getMessage());
                        mDResultCallback.onError(mDExternalError2);
                        return;
                    }
                    return;
                }
            }
            mDExternalError = new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED);
        }
        z3.c(mDExternalError.getMessage());
        mDResultCallback.onError(mDExternalError);
    }

    public static void customInterceptTrigger(String str, MDInterceptActionType mDInterceptActionType, MDFailureCallback mDFailureCallback) {
        if (isBelowApi28()) {
            MDExternalError mDExternalError = new MDExternalError(MDExternalError.ExternalError.OS_VERSION_IS_NOT_SUPPORTED);
            z3.c(mDExternalError.getMessage());
            mDFailureCallback.onError(mDExternalError);
        } else if (isSdkStopped()) {
            MDExternalError mDExternalError2 = new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED);
            z3.c(mDExternalError2.getMessage());
            mDFailureCallback.onError(mDExternalError2);
        } else if (!isSdkKilled()) {
            initMedalliaDigitalBrainIfNecessary();
            medalliaDigitalBrain.a(str, mDInterceptActionType, mDFailureCallback);
        } else {
            MDExternalError mDExternalError3 = new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED);
            z3.c(mDExternalError3.getMessage());
            mDFailureCallback.onError(mDExternalError3);
        }
    }

    public static void disableIntercept() {
        if (isBelowApi28()) {
            return;
        }
        if (isSdkStopped()) {
            z3.c(new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED).getMessage());
        } else if (isSdkKilled()) {
            z3.c(new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED).getMessage());
        } else {
            initMedalliaDigitalBrainIfNecessary();
            medalliaDigitalBrain.a(false);
        }
    }

    public static void enableIntercept() {
        if (isBelowApi28()) {
            return;
        }
        if (isSdkStopped()) {
            z3.c(new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED).getMessage());
        } else if (isSdkKilled()) {
            z3.c(new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED).getMessage());
        } else {
            initMedalliaDigitalBrainIfNecessary();
            medalliaDigitalBrain.a(true);
        }
    }

    protected static p4 getMedalliaDigitalBrain() {
        return medalliaDigitalBrain;
    }

    public static void handleNotification(String str, MDResultCallback mDResultCallback) {
        if (isBelowApi28()) {
            MDExternalError mDExternalError = new MDExternalError(MDExternalError.ExternalError.OS_VERSION_IS_NOT_SUPPORTED);
            z3.c(mDExternalError.getMessage());
            mDResultCallback.onError(mDExternalError);
        } else if (isSdkStopped()) {
            MDExternalError mDExternalError2 = new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED);
            z3.c(mDExternalError2.getMessage());
            mDResultCallback.onError(mDExternalError2);
        } else if (!isSdkKilled()) {
            initMedalliaDigitalBrainIfNecessary();
            medalliaDigitalBrain.a(str, mDResultCallback);
        } else {
            MDExternalError mDExternalError3 = new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED);
            z3.c(mDExternalError3.getMessage());
            mDResultCallback.onError(mDExternalError3);
        }
    }

    public static void init(Application application, String str, MDResultCallback mDResultCallback) {
        if (isBelowApi28()) {
            mDResultCallback.onError(new MDExternalError(MDExternalError.ExternalError.OS_VERSION_IS_NOT_SUPPORTED));
            return;
        }
        if (application == null) {
            mDResultCallback.onError(new MDExternalError(MDExternalError.ExternalError.APPLICATION_IS_NULL));
            return;
        }
        if (g4.c().b() == null) {
            g4.a(application);
            if (isSdkStopped()) {
                mDResultCallback.onError(new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED));
                return;
            } else {
                q3.b();
                c7.b().a(application);
            }
        }
        if (isSdkStopped()) {
            mDResultCallback.onError(new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED));
            return;
        }
        z3.e("SDK init started");
        initMedalliaDigitalBrainIfNecessary();
        medalliaDigitalBrain.b(str, mDResultCallback);
    }

    protected static void initMedalliaDigitalBrainIfNecessary() {
        if (medalliaDigitalBrain == null) {
            medalliaDigitalBrain = new p4();
        }
    }

    private static boolean isBelowApi28() {
        return Build.VERSION.SDK_INT < 28;
    }

    private static boolean isSdkKilled() {
        return killSwitch.b();
    }

    private static boolean isSdkStopped() {
        return c7.b().a(c7.a.SDK_STOPPED, false);
    }

    public static void revertStopSDK() {
        if (isBelowApi28()) {
            return;
        }
        if (isSdkKilled()) {
            z3.c(new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED).getMessage());
        } else {
            initMedalliaDigitalBrainIfNecessary();
            medalliaDigitalBrain.h();
        }
    }

    public static void setActivity(Activity activity) {
        z3.e("setActivity was called");
        if (isBelowApi28()) {
            return;
        }
        if (isSdkStopped()) {
            z3.c(new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED).getMessage());
        } else if (isSdkKilled()) {
            z3.c(new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED).getMessage());
        } else {
            initMedalliaDigitalBrainIfNecessary();
            medalliaDigitalBrain.a(activity);
        }
    }

    public static void setCustomAppearance(MDAppearanceMode mDAppearanceMode) {
        z3.e("setCustomAppearance was called: " + mDAppearanceMode.name());
        if (isBelowApi28()) {
            return;
        }
        if (isSdkStopped()) {
            z3.c(new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED).getMessage());
        } else if (isSdkKilled()) {
            z3.c(new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED).getMessage());
        } else {
            initMedalliaDigitalBrainIfNecessary();
            medalliaDigitalBrain.a(mDAppearanceMode);
        }
    }

    public static void setCustomInterceptListener(MDCustomInterceptListener mDCustomInterceptListener) {
        if (isBelowApi28()) {
            return;
        }
        if (isSdkStopped()) {
            z3.c(new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED).getMessage());
        } else if (isSdkKilled()) {
            z3.c(new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED).getMessage());
        } else {
            initMedalliaDigitalBrainIfNecessary();
            medalliaDigitalBrain.a(mDCustomInterceptListener);
        }
    }

    public static void setCustomParameter(String str, Object obj) {
        if (isBelowApi28()) {
            return;
        }
        if (isSdkStopped()) {
            z3.c(new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED).getMessage());
        } else if (isSdkKilled()) {
            z3.c(new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED).getMessage());
        } else {
            initMedalliaDigitalBrainIfNecessary();
            medalliaDigitalBrain.a(str, obj);
        }
    }

    public static void setCustomParameters(HashMap<String, Object> hashMap) {
        if (isBelowApi28()) {
            return;
        }
        if (isSdkStopped()) {
            z3.c(new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED).getMessage());
        } else if (isSdkKilled()) {
            z3.c(new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED).getMessage());
        } else {
            initMedalliaDigitalBrainIfNecessary();
            medalliaDigitalBrain.a(hashMap);
        }
    }

    public static void setDebugForm(boolean z10) {
        z3.e("setDebugForm was called");
        if (isBelowApi28()) {
            return;
        }
        if (isSdkStopped()) {
            z3.c(new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED).getMessage());
        } else if (isSdkKilled()) {
            z3.c(new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED).getMessage());
        } else {
            initMedalliaDigitalBrainIfNecessary();
            medalliaDigitalBrain.c(z10);
        }
    }

    public static void setFeedbackListener(MDFeedbackListener mDFeedbackListener) {
        if (isBelowApi28()) {
            return;
        }
        if (isSdkStopped()) {
            z3.c(new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED).getMessage());
        } else if (isSdkKilled()) {
            z3.c(new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED).getMessage());
        } else {
            initMedalliaDigitalBrainIfNecessary();
            medalliaDigitalBrain.a(mDFeedbackListener);
        }
    }

    public static void setFormListener(MDFormListener mDFormListener) {
        if (isBelowApi28()) {
            return;
        }
        if (isSdkStopped()) {
            z3.c(new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED).getMessage());
        } else if (isSdkKilled()) {
            z3.c(new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED).getMessage());
        } else {
            initMedalliaDigitalBrainIfNecessary();
            medalliaDigitalBrain.a(mDFormListener);
        }
    }

    public static void setInterceptListener(MDInterceptListener mDInterceptListener) {
        if (isBelowApi28()) {
            return;
        }
        if (isSdkStopped()) {
            z3.c(new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED).getMessage());
        } else if (isSdkKilled()) {
            z3.c(new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED).getMessage());
        } else {
            initMedalliaDigitalBrainIfNecessary();
            medalliaDigitalBrain.a(mDInterceptListener);
        }
    }

    public static void setLogLevel(MDLogLevel mDLogLevel) {
        if (isBelowApi28()) {
            return;
        }
        if (isSdkStopped()) {
            z3.c(new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED).getMessage());
        } else if (isSdkKilled()) {
            z3.c(new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED).getMessage());
        } else {
            initMedalliaDigitalBrainIfNecessary();
            medalliaDigitalBrain.a(mDLogLevel);
        }
    }

    public static void setSdkFramework(MDSdkFrameworkType mDSdkFrameworkType) {
        if (isBelowApi28()) {
            return;
        }
        z3.e("setSdkFramework was called");
        if (isSdkStopped()) {
            z3.c(new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED).getMessage());
        } else if (isSdkKilled()) {
            z3.c(new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED).getMessage());
        } else {
            initMedalliaDigitalBrainIfNecessary();
            medalliaDigitalBrain.a(mDSdkFrameworkType);
        }
    }

    public static void setUserId(String str) {
        z3.e("setUserId was called");
        if (isBelowApi28()) {
            return;
        }
        if (isSdkStopped()) {
            z3.c(new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED).getMessage());
        } else if (isSdkKilled()) {
            z3.c(new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED).getMessage());
        } else {
            initMedalliaDigitalBrainIfNecessary();
            medalliaDigitalBrain.a(str);
        }
    }

    public static void showForm(String str, MDResultCallback mDResultCallback) {
        MDExternalError mDExternalError;
        z3.e("Show form was called");
        if (isBelowApi28()) {
            mDExternalError = new MDExternalError(MDExternalError.ExternalError.OS_VERSION_IS_NOT_SUPPORTED);
        } else if (isSdkStopped()) {
            mDExternalError = new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED);
        } else {
            if (!isSdkKilled()) {
                p4 p4Var = medalliaDigitalBrain;
                if (p4Var != null) {
                    p4Var.c(str, mDResultCallback);
                    return;
                } else {
                    if (mDResultCallback != null) {
                        MDExternalError mDExternalError2 = new MDExternalError(MDExternalError.ExternalError.SDK_NOT_INITIALIZED);
                        z3.c(mDExternalError2.getMessage());
                        mDResultCallback.onError(mDExternalError2);
                        return;
                    }
                    return;
                }
            }
            mDExternalError = new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED);
        }
        z3.c(mDExternalError.getMessage());
        mDResultCallback.onError(mDExternalError);
    }

    public static void stopSDK(boolean z10) {
        if (isBelowApi28()) {
            return;
        }
        if (isSdkKilled()) {
            z3.c(new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED).getMessage());
        } else {
            initMedalliaDigitalBrainIfNecessary();
            medalliaDigitalBrain.d(z10);
        }
    }

    protected static void updateBrainOnMigration() {
        medalliaDigitalBrain = null;
        initMedalliaDigitalBrainIfNecessary();
    }

    public static void updateCustomLocale(String str, MDCallback mDCallback) {
        if (isBelowApi28()) {
            return;
        }
        if (isSdkStopped()) {
            z3.c(new MDExternalError(MDExternalError.ExternalError.SDK_WAS_STOPPED).getMessage());
        } else if (isSdkKilled()) {
            z3.c(new MDExternalError(MDExternalError.ExternalError.SDK_IS_KILLED).getMessage());
        } else {
            initMedalliaDigitalBrainIfNecessary();
            medalliaDigitalBrain.a(str, mDCallback);
        }
    }
}
