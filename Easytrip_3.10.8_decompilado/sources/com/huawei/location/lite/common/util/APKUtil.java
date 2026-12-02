package com.huawei.location.lite.common.util;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LruCache;
import com.huawei.location.lite.common.android.context.ContextUtil;
import com.huawei.location.lite.common.android.receiver.PackageOperateCallback;
import com.huawei.location.lite.common.android.receiver.PackageReceiver;
import com.huawei.location.lite.common.log.LogLocation;
import com.huawei.secure.android.common.util.SafeString;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes5.dex */
public class APKUtil {
    private static final String AUTHORITIES = "content://com.huawei.hms.servicemanager";
    private static final String KEY_AAID = "AAID";
    private static final String LBS_PKG_NAME = "com.huawei.lbs";
    private static final String METHOD_GET_AAID = "getAAID";
    private static final String TAG = "APKUtil";
    private static String aaid;
    private static LruCache<String, ApkInfo> apkInfoLruCache;

    /* loaded from: classes5.dex */
    public static class ApkInfo {
        public int applicationFlag;
        public int applicationLabelRes;
        public String defSecretSignature;
        public Signature signature;
        public int targetSdkVersion;
        public int uid;
        public long versionCode = -1;
        public String versionName;
    }

    static {
        PackageReceiver.getInstance().registerCallback(new PackageOperateCallback() { // from class: com.huawei.location.lite.common.util.APKUtil.1
            @Override // com.huawei.location.lite.common.android.receiver.PackageOperateCallback
            public void onAdded(String str) {
            }

            @Override // com.huawei.location.lite.common.android.receiver.PackageOperateCallback
            public void onRemoved(String str) {
                APKUtil.updateLruCache(str);
            }

            @Override // com.huawei.location.lite.common.android.receiver.PackageOperateCallback
            public void onReplaced(String str) {
                APKUtil.updateLruCache(str);
            }
        });
    }

    public static synchronized String getAAID() {
        String str;
        synchronized (APKUtil.class) {
            if (TextUtils.isEmpty(aaid)) {
                try {
                    Bundle call = ContextUtil.getHMSContext().getContentResolver().call(Uri.parse(AUTHORITIES), METHOD_GET_AAID, (String) null, (Bundle) null);
                    if (call != null) {
                        aaid = call.getString(KEY_AAID);
                    }
                } catch (Exception unused) {
                    LogLocation.d(TAG, "getAAID Exception");
                }
            }
            LogLocation.d(TAG, "getAAID:" + aaid);
            str = aaid;
        }
        return str;
    }

    public static synchronized ApkInfo getApkInfo(String str, int i) {
        synchronized (APKUtil.class) {
            if (TextUtils.isEmpty(str)) {
                LogLocation.d(TAG, "package name is empty");
                return new ApkInfo();
            }
            if (apkInfoLruCache == null) {
                apkInfoLruCache = new LruCache<>(4);
            }
            ApkInfo apkInfo = apkInfoLruCache.get(str);
            if (apkInfo != null) {
                LogLocation.d(TAG, "getPackageInfo From Cache");
                if (i == 1) {
                    if (apkInfo.uid <= 0) {
                        apkInfo = getPackageInfo(apkInfo, str, i);
                    }
                    return apkInfo;
                }
                if (i == 64) {
                    if (TextUtils.isEmpty(apkInfo.defSecretSignature)) {
                        apkInfo = getPackageInfo(apkInfo, str, i);
                    }
                    return apkInfo;
                }
                if (i == 16384) {
                    if (apkInfo.versionCode <= 0) {
                        apkInfo = getPackageInfo(apkInfo, str, i);
                    }
                    return apkInfo;
                }
            }
            return getPackageInfo(apkInfo, str, i);
        }
    }

    public static String getAppName(Context context) {
        return context == null ? "" : context.getResources().getString(getApkInfo(context.getPackageName(), 16384).applicationLabelRes);
    }

    public static long getAppVersionCode(Context context) {
        if (context == null) {
            return -1L;
        }
        return getVersionCode(context.getPackageName());
    }

    public static long getHMSVersionCode() {
        return getAppVersionCode(ContextUtil.getHMSContext());
    }

    public static long getLBSVersionCode() {
        return getThirdAppVersionCode(LBS_PKG_NAME);
    }

    public static long getLocationVersionCode() {
        return getAppVersionCode(ContextUtil.getContext());
    }

    private static ApkInfo getPackageInfo(ApkInfo apkInfo, String str, int i) {
        String str2;
        PackageInfo packageInfo;
        PackageManager packageManager = ContextUtil.getContext().getPackageManager();
        if (apkInfo == null) {
            apkInfo = new ApkInfo();
        }
        try {
            LogLocation.d(TAG, "getPackageInfo From PackageManager");
            packageInfo = packageManager.getPackageInfo(str, i);
        } catch (PackageManager.NameNotFoundException unused) {
            str2 = "NameNotFoundException!";
            LogLocation.d(TAG, str2);
            return apkInfo;
        } catch (Exception unused2) {
            str2 = "Package  manager  has  died Exception";
            LogLocation.d(TAG, str2);
            return apkInfo;
        }
        if (packageInfo == null) {
            return apkInfo;
        }
        if (i == 1) {
            apkInfo.uid = packageInfo.applicationInfo.uid;
        } else if (i == 64) {
            apkInfo.signature = !CollectionsUtils.isEmpty(packageInfo.signatures) ? packageInfo.signatures[0] : null;
            apkInfo.defSecretSignature = getSignature(packageInfo.signatures);
        } else if (i == 16384) {
            apkInfo.versionName = packageInfo.versionName;
            apkInfo.versionCode = Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode;
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            apkInfo.targetSdkVersion = applicationInfo.targetSdkVersion;
            apkInfo.applicationLabelRes = applicationInfo.labelRes;
            apkInfo.applicationFlag = applicationInfo.flags;
        }
        if (i != 64) {
            apkInfoLruCache.put(str, apkInfo);
        }
        return apkInfo;
    }

    public static Map<String, String> getPackageVersionCode(String str) {
        HashMap hashMap = new HashMap();
        if (str == null || str.isEmpty()) {
            hashMap.put("versionCode", String.valueOf(-1L));
            hashMap.put("versionName", "");
            LogLocation.d(TAG, "packageName is empty, return -1");
            return hashMap;
        }
        long versionCode = getVersionCode(str);
        String versionName = getVersionName(str);
        LogLocation.d(TAG, str + ":versionName:" + versionName + ", versionCode:" + versionCode);
        hashMap.put("versionCode", String.valueOf(versionCode));
        hashMap.put("versionName", versionName);
        return hashMap;
    }

    public static String getPackageVersionName(String str) {
        return getVersionName(str);
    }

    private static String getSignature(Signature[] signatureArr) {
        String str;
        if (CollectionsUtils.isEmpty(signatureArr)) {
            str = "signatures is empty!";
        } else {
            try {
                return getSignatureString(signatureArr[0]);
            } catch (NoSuchAlgorithmException unused) {
                str = "NoSuchAlgorithmException!";
            }
        }
        LogLocation.d(TAG, str);
        return null;
    }

    public static String getSignatureForPkgName(String str) {
        return getApkInfo(str, 64).defSecretSignature;
    }

    private static String getSignatureString(Signature signature) throws NoSuchAlgorithmException {
        byte[] digest = MessageDigest.getInstance("SHA256").digest(signature.toByteArray());
        StringBuilder sb = new StringBuilder();
        for (byte b : digest) {
            sb.append(SafeString.substring(Integer.toHexString((b & 255) | 256), 1, 3).toUpperCase(Locale.ROOT));
        }
        return sb.toString();
    }

    public static int getTargetSdkVersion(String str) {
        return getApkInfo(str, 16384).targetSdkVersion;
    }

    public static long getThirdAppVersionCode(String str) {
        return getVersionCode(str);
    }

    public static int getUidByPackageName(String str) {
        if (str != null && !str.isEmpty()) {
            return getApkInfo(str, 1).uid;
        }
        LogLocation.d(TAG, "packageName is empty, return -1");
        return -1;
    }

    private static long getVersionCode(String str) {
        return getApkInfo(str, 16384).versionCode;
    }

    public static String getVersionName() {
        return getVersionName(ContextUtil.getContext().getPackageName());
    }

    private static String getVersionName(String str) {
        return getApkInfo(str, 16384).versionName;
    }

    public static boolean isSystemApplication(String str) {
        return (getApkInfo(str, 16384).applicationFlag & 1) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void updateLruCache(String str) {
        if (apkInfoLruCache.get(str) != null) {
            apkInfoLruCache.remove(str);
        }
    }
}
