package com.huawei.hms.common.util;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AndroidException;
import com.huawei.agconnect.AGConnectInstance;
import com.huawei.agconnect.AGConnectOptionsBuilder;
import com.huawei.agconnect.config.impl.AGConnectOptionsImpl;
import com.huawei.agconnect.core.impl.AGConnectInstanceImpl;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.IOUtils;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class AGCUtils {
    public static String a(Context context, String str) {
        String strA;
        InputStream inputStreamOpen = null;
        try {
            try {
                AGConnectOptionsBuilder aGConnectOptionsBuilder = new AGConnectOptionsBuilder();
                inputStreamOpen = context.getResources().getAssets().open("agconnect-services.json");
                aGConnectOptionsBuilder.f22459b = inputStreamOpen;
                strA = new AGConnectOptionsImpl(context, null, aGConnectOptionsBuilder.f22458a, inputStreamOpen, aGConnectOptionsBuilder.f22460c, aGConnectOptionsBuilder.f22461d, null).a(str);
            } catch (IOException e10) {
                HMSLog.e("AGCUtils", "Get " + str + " failed: " + e10);
                strA = "";
            } catch (NullPointerException e11) {
                HMSLog.e("AGCUtils", "Get " + str + " with AGConnectServicesConfig failed: " + e11);
                strA = "";
            }
            IOUtils.closeQuietly(inputStreamOpen);
            if (!TextUtils.isEmpty(strA)) {
                return strA;
            }
            HMSLog.e("AGCUtils", "The " + str + " is null.");
            return "";
        } catch (Throwable th) {
            IOUtils.closeQuietly(inputStreamOpen);
            throw th;
        }
    }

    public static String getAppId(Context context) {
        String strA;
        Bundle bundle;
        Object obj;
        String strSubstring = "";
        if (context == null) {
            HMSLog.w("AGCUtils", "getAppId context is null");
            return "";
        }
        if (context.getPackageName().equals(HMSPackageManager.getInstance(context).getHMSPackageNameForMultiService())) {
            strA = a(context, "client/app_id");
            if (!TextUtils.isEmpty(strA)) {
                return strA;
            }
        } else {
            strA = null;
        }
        try {
            String str = AGConnectInstanceImpl.f22510d;
            if (str == null) {
                str = "DEFAULT_INSTANCE";
            }
            AGConnectInstance aGConnectInstanceE = AGConnectInstanceImpl.e(str);
            if (aGConnectInstanceE.a() != context) {
                AGConnectOptionsBuilder aGConnectOptionsBuilder = new AGConnectOptionsBuilder();
                aGConnectInstanceE = AGConnectInstanceImpl.c(new AGConnectOptionsImpl(context, null, aGConnectOptionsBuilder.f22458a, aGConnectOptionsBuilder.f22459b, aGConnectOptionsBuilder.f22460c, aGConnectOptionsBuilder.f22461d, null), false);
            }
            strA = aGConnectInstanceE.b().a("client/app_id");
        } catch (NullPointerException unused) {
            HMSLog.e("AGCUtils", "Get appId with AGConnectServicesConfig failed");
        }
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            HMSLog.e("AGCUtils", "In getMetaDataAppId, Failed to get 'PackageManager' instance.");
        } else {
            try {
                ApplicationInfo applicationInfo = packageManager.getPackageInfo(context.getPackageName(), 128).applicationInfo;
                if (applicationInfo == null || (bundle = applicationInfo.metaData) == null || (obj = bundle.get("com.huawei.hms.client.appid")) == null) {
                    HMSLog.e("AGCUtils", "In getMetaDataAppId, Failed to read meta data for the AppID.");
                } else {
                    String strValueOf = String.valueOf(obj);
                    strSubstring = strValueOf.startsWith("appid=") ? strValueOf.substring(6) : strValueOf;
                }
            } catch (AndroidException unused2) {
                HMSLog.e("AGCUtils", "In getMetaDataAppId, Failed to read meta data for the AppID.");
            } catch (RuntimeException e10) {
                HMSLog.e("AGCUtils", "In getMetaDataAppId, Failed to read meta data for the AppID.", e10);
            }
        }
        return !TextUtils.isEmpty(strSubstring) ? strSubstring : a(context, "client/app_id");
    }

    public static String getCpId(Context context) {
        String strA;
        Bundle bundle;
        Object obj;
        String strSubstring = "";
        if (context == null) {
            HMSLog.w("AGCUtils", "getCpId context is null");
            return "";
        }
        if (context.getPackageName().equals(HMSPackageManager.getInstance(context).getHMSPackageNameForMultiService())) {
            return a(context, "client/cp_id");
        }
        try {
            String str = AGConnectInstanceImpl.f22510d;
            if (str == null) {
                str = "DEFAULT_INSTANCE";
            }
            AGConnectInstance aGConnectInstanceE = AGConnectInstanceImpl.e(str);
            if (aGConnectInstanceE.a() != context) {
                AGConnectOptionsBuilder aGConnectOptionsBuilder = new AGConnectOptionsBuilder();
                aGConnectInstanceE = AGConnectInstanceImpl.c(new AGConnectOptionsImpl(context, null, aGConnectOptionsBuilder.f22458a, aGConnectOptionsBuilder.f22459b, aGConnectOptionsBuilder.f22460c, aGConnectOptionsBuilder.f22461d, null), false);
            }
            strA = aGConnectInstanceE.b().a("client/cp_id");
        } catch (NullPointerException unused) {
            HMSLog.e("AGCUtils", "Get cpid with AGConnectServicesConfig failed");
            strA = null;
        }
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            HMSLog.e("AGCUtils", "In getMetaDataCpId, Failed to get 'PackageManager' instance.");
        } else {
            try {
                ApplicationInfo applicationInfo = packageManager.getPackageInfo(context.getPackageName(), 128).applicationInfo;
                if (applicationInfo == null || (bundle = applicationInfo.metaData) == null || (obj = bundle.get("com.huawei.hms.client.cpid")) == null) {
                    HMSLog.i("AGCUtils", "In getMetaDataCpId, Failed to read meta data for the CpId.");
                } else {
                    String strValueOf = String.valueOf(obj);
                    strSubstring = strValueOf.startsWith("cpid=") ? strValueOf.substring(5) : strValueOf;
                }
            } catch (AndroidException unused2) {
                HMSLog.e("AGCUtils", "In getMetaDataCpId, Failed to read meta data for the CpId.");
            } catch (RuntimeException e10) {
                HMSLog.e("AGCUtils", "In getMetaDataCpId, Failed to read meta data for the CpId.", e10);
            }
        }
        return !TextUtils.isEmpty(strSubstring) ? strSubstring : a(context, "client/cp_id");
    }
}
