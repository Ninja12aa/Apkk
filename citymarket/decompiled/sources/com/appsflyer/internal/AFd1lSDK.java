package com.appsflyer.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import com.google.android.gms.location.LocationRequest;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Map;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes.dex */
public final class AFd1lSDK extends AFd1rSDK {
    private static int onAppOpenAttributionNative = 0;
    private static int onInstallConversionFailureNative = 1;
    private final AFc1xSDK AFLogger$LogLevel;
    private final String afErrorLogForExcManagerOnly;
    private static char[] getLevel = {13816, 13812, 13817, 13819, 13821, 13820, 13822, 13800, 13818};
    private static char afWarnLog = 3;

    public AFd1lSDK(String str, AFb1aSDK aFb1aSDK) {
        super(new AFd1bSDK(aFb1aSDK.afWarnLog().valueOf), aFb1aSDK, str);
        this.AFLogger$LogLevel = aFb1aSDK.afWarnLog();
        this.afErrorLogForExcManagerOnly = str;
    }

    private void AFVersionDeclaration() {
        int i10 = onAppOpenAttributionNative + 109;
        onInstallConversionFailureNative = i10 % 128;
        int i11 = i10 % 2;
        this.AFVersionDeclaration.AFInAppEventParameterName("sentRegisterRequestToAF", true);
        AFLogger.afDebugLog("[register] Successfully registered for Uninstall Tracking");
        int i12 = onInstallConversionFailureNative + 35;
        onAppOpenAttributionNative = i12 % 128;
        int i13 = i12 % 2;
    }

    @Override // com.appsflyer.internal.AFd1vSDK, com.appsflyer.internal.AFc1eSDK
    public final void AFInAppEventType() {
        int i10 = onAppOpenAttributionNative + 111;
        onInstallConversionFailureNative = i10 % 128;
        int i11 = i10 % 2;
        super.AFInAppEventType();
        if (i11 == 0) {
            throw null;
        }
        ResponseNetwork responseNetwork = ((AFd1vSDK) this).AFLogger;
        if (responseNetwork != null && responseNetwork.isSuccessful()) {
            int i12 = onAppOpenAttributionNative + LocationRequest.PRIORITY_NO_POWER;
            onInstallConversionFailureNative = i12 % 128;
            int i13 = i12 % 2;
            AFVersionDeclaration();
        }
        int i14 = onAppOpenAttributionNative + 17;
        onInstallConversionFailureNative = i14 % 128;
        if (i14 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.internal.AFd1rSDK, com.appsflyer.internal.AFd1vSDK
    protected final boolean AFLogger() {
        int i10 = onInstallConversionFailureNative;
        int i11 = i10 + 123;
        onAppOpenAttributionNative = i11 % 128;
        boolean z10 = i11 % 2 != 0;
        int i12 = i10 + 55;
        onAppOpenAttributionNative = i12 % 128;
        if (i12 % 2 == 0) {
            return z10;
        }
        throw null;
    }

    @Override // com.appsflyer.internal.AFd1rSDK
    protected final void valueOf(AFa1qSDK aFa1qSDK) {
        super.valueOf(aFa1qSDK);
        Context context = this.AFLogger$LogLevel.valueOf;
        AFb1zSDK AFInAppEventType = AFb1zSDK.AFInAppEventType();
        if (context == null) {
            throw new IllegalStateException("Context is not provided, can't send register request");
        }
        if (AFInAppEventType.AFInAppEventParameterName()) {
            AFLogger.afInfoLog("CustomerUserId not set, Tracking is disabled", true);
            throw new IllegalStateException("CustomerUserId not set, register is not sent");
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
            aFa1qSDK.valueOf("app_version_code", Integer.toString(packageInfo.versionCode));
            aFa1qSDK.valueOf("app_version_name", packageInfo.versionName);
            aFa1qSDK.valueOf("app_name", packageManager.getApplicationLabel(packageInfo.applicationInfo).toString());
            aFa1qSDK.valueOf("installDate", AFb1zSDK.values(new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", Locale.US), packageInfo.firstInstallTime));
        } catch (Throwable th) {
            AFLogger.afErrorLog("Exception while collecting application version info.", th);
        }
        AFb1zSDK.values(context, (Map<String, ? super String>) aFa1qSDK.valueOf());
        String AFKeystoreWrapper = AFb1zSDK.AFKeystoreWrapper();
        if (AFKeystoreWrapper != null) {
            aFa1qSDK.valueOf("appUserId", AFKeystoreWrapper);
        }
        try {
            aFa1qSDK.valueOf("model", Build.MODEL);
            Object[] objArr = new Object[1];
            valueOf("\u0001\u0006\u0004\u0000㙪", 4 - TextUtils.indexOf("", PolyshapeWriter.KEY_POINT, 0, 0), (byte) (156 - AndroidCharacter.getMirror(PolyshapeWriter.KEY_POINT)), objArr);
            aFa1qSDK.valueOf(((String) objArr[0]).intern(), Build.BRAND);
        } catch (Throwable th2) {
            AFLogger.afErrorLog("Exception while collecting device brand and model.", th2);
        }
        if (AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, false)) {
            int i10 = onAppOpenAttributionNative + 17;
            onInstallConversionFailureNative = i10 % 128;
            int i11 = i10 % 2;
            aFa1qSDK.valueOf(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, "true");
            if (i11 == 0) {
                throw null;
            }
        }
        AFa1rSDK values = AFb1ySDK.values(context.getContentResolver());
        if (values != null) {
            int i12 = onInstallConversionFailureNative + 29;
            onAppOpenAttributionNative = i12 % 128;
            if (i12 % 2 != 0) {
                aFa1qSDK.valueOf("amazon_aid", values.AFKeystoreWrapper);
                aFa1qSDK.valueOf("amazon_aid_limit", String.valueOf(values.values));
                int i13 = 38 / 0;
            } else {
                aFa1qSDK.valueOf("amazon_aid", values.AFKeystoreWrapper);
                aFa1qSDK.valueOf("amazon_aid_limit", String.valueOf(values.values));
            }
            int i14 = onAppOpenAttributionNative + 125;
            onInstallConversionFailureNative = i14 % 128;
            int i15 = i14 % 2;
        }
        String string = AppsFlyerProperties.getInstance().getString("advertiserId");
        if (string != null) {
            aFa1qSDK.valueOf("advertiserId", string);
        }
        aFa1qSDK.valueOf("devkey", ((AFd1vSDK) this).afRDLog.AFInAppEventType);
        aFa1qSDK.valueOf("uid", AFb1sSDK.AFInAppEventType((WeakReference<Context>) new WeakReference(context)));
        aFa1qSDK.valueOf("af_gcm_token", this.afErrorLogForExcManagerOnly);
        aFa1qSDK.valueOf("launch_counter", Integer.toString(this.AFVersionDeclaration.AFInAppEventType("appsFlyerCount")));
        aFa1qSDK.valueOf("sdk", Integer.toString(Build.VERSION.SDK_INT));
        String values2 = AFInAppEventType.values(context);
        if (values2 != null) {
            aFa1qSDK.valueOf(AppsFlyerProperties.CHANNEL, values2);
        }
    }

    private static void valueOf(String str, int i10, byte b10, Object[] objArr) {
        int i11;
        String str2;
        char[] cArr = str;
        if (str != null) {
            cArr = str.toCharArray();
        }
        char[] cArr2 = cArr;
        synchronized (AFf1iSDK.afErrorLog) {
            try {
                char[] cArr3 = getLevel;
                char c10 = afWarnLog;
                char[] cArr4 = new char[i10];
                if (i10 % 2 != 0) {
                    i11 = i10 - 1;
                    cArr4[i11] = (char) (cArr2[i11] - b10);
                } else {
                    i11 = i10;
                }
                if (i11 > 1) {
                    AFf1iSDK.valueOf = 0;
                    while (true) {
                        int i12 = AFf1iSDK.valueOf;
                        if (i12 >= i11) {
                            break;
                        }
                        AFf1iSDK.AFInAppEventParameterName = cArr2[i12];
                        AFf1iSDK.values = cArr2[AFf1iSDK.valueOf + 1];
                        if (AFf1iSDK.AFInAppEventParameterName == AFf1iSDK.values) {
                            cArr4[AFf1iSDK.valueOf] = (char) (AFf1iSDK.AFInAppEventParameterName - b10);
                            cArr4[AFf1iSDK.valueOf + 1] = (char) (AFf1iSDK.values - b10);
                        } else {
                            AFf1iSDK.AFKeystoreWrapper = AFf1iSDK.AFInAppEventParameterName / c10;
                            AFf1iSDK.afDebugLog = AFf1iSDK.AFInAppEventParameterName % c10;
                            AFf1iSDK.AFInAppEventType = AFf1iSDK.values / c10;
                            AFf1iSDK.afInfoLog = AFf1iSDK.values % c10;
                            if (AFf1iSDK.afDebugLog == AFf1iSDK.afInfoLog) {
                                AFf1iSDK.AFKeystoreWrapper = ((AFf1iSDK.AFKeystoreWrapper + c10) - 1) % c10;
                                AFf1iSDK.AFInAppEventType = ((AFf1iSDK.AFInAppEventType + c10) - 1) % c10;
                                int i13 = (AFf1iSDK.AFKeystoreWrapper * c10) + AFf1iSDK.afDebugLog;
                                int i14 = (AFf1iSDK.AFInAppEventType * c10) + AFf1iSDK.afInfoLog;
                                int i15 = AFf1iSDK.valueOf;
                                cArr4[i15] = cArr3[i13];
                                cArr4[i15 + 1] = cArr3[i14];
                            } else if (AFf1iSDK.AFKeystoreWrapper == AFf1iSDK.AFInAppEventType) {
                                AFf1iSDK.afDebugLog = ((AFf1iSDK.afDebugLog + c10) - 1) % c10;
                                AFf1iSDK.afInfoLog = ((AFf1iSDK.afInfoLog + c10) - 1) % c10;
                                int i16 = (AFf1iSDK.AFKeystoreWrapper * c10) + AFf1iSDK.afDebugLog;
                                int i17 = (AFf1iSDK.AFInAppEventType * c10) + AFf1iSDK.afInfoLog;
                                int i18 = AFf1iSDK.valueOf;
                                cArr4[i18] = cArr3[i16];
                                cArr4[i18 + 1] = cArr3[i17];
                            } else {
                                int i19 = (AFf1iSDK.AFKeystoreWrapper * c10) + AFf1iSDK.afInfoLog;
                                int i20 = (AFf1iSDK.AFInAppEventType * c10) + AFf1iSDK.afDebugLog;
                                int i21 = AFf1iSDK.valueOf;
                                cArr4[i21] = cArr3[i19];
                                cArr4[i21 + 1] = cArr3[i20];
                            }
                        }
                        AFf1iSDK.valueOf += 2;
                    }
                }
                for (int i22 = 0; i22 < i10; i22++) {
                    cArr4[i22] = (char) (cArr4[i22] ^ 13722);
                }
                str2 = new String(cArr4);
            } catch (Throwable th) {
                throw th;
            }
        }
        objArr[0] = str2;
    }
}
