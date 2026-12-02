package com.huawei.wisesecurity.kfs.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.wisesecurity.kfs.crypto.digest.DigestAlg;
import com.huawei.wisesecurity.kfs.crypto.digest.KfsDigest;
import com.huawei.wisesecurity.kfs.exception.CryptoException;
import com.huawei.wisesecurity.kfs.exception.KfsException;
import com.huawei.wisesecurity.ucs_credential.f;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Locale;
import java.util.UUID;
import lib.android.paypal.com.magnessdk.filesystem.b;

/* loaded from: classes5.dex */
public class KfsDeviceUtil {
    private static final int MIN_MAGIC_API_LEVEL = 33;
    private static final String PREFERENCES_NAME = "com.huawei.wisesecurity.kfs.DeviceId";
    private static final String TAG = "KfsDeviceUtil";
    private static final String UUID_KEY = "UUID";
    public static final int MAGIC_SDK_INT = PropertyUtil.getSystemPropertiesInt("ro.build.magic_api_level", 0);
    public static final int EMUI_SDK_INT = PropertyUtil.getSystemPropertiesInt("ro.build.hw_emui_api_level", 0);
    private static String uuid = "";
    private static String uuidHash = "";

    public static String getAndroidId(Context context) throws KfsException {
        if (Build.VERSION.SDK_INT < 26) {
            throw new KfsException("Android version not support, min version is Android8(O)");
        }
        String upperCase = Settings.Secure.getString(context.getContentResolver(), b.f).toUpperCase(Locale.US);
        if (TextUtils.isEmpty(upperCase)) {
            throw new KfsException("getAndroidId failed, androidId is null or empty");
        }
        return upperCase;
    }

    private static Class<?> getBuildExClass() throws KfsException {
        String str;
        try {
            StringBuilder sb = new StringBuilder("getUDID MAGIC_SDK_INT:");
            int i = MAGIC_SDK_INT;
            sb.append(i);
            Log.i(TAG, sb.toString());
            if (i >= 33) {
                Log.i(TAG, "clazz name is com.hihonor.android.os.Build");
                str = "com.hihonor.android.os.Build";
            } else {
                Log.i(TAG, "clazz name is com.huawei.android.os.BuildEx");
                str = "com.huawei.android.os.BuildEx";
            }
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            StringBuilder a = f.a("getBuildExClass get exception");
            a.append(e.getMessage());
            throw new KfsException(a.toString());
        }
    }

    public static String getIMEI(Context context) throws KfsException {
        String deviceId = ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
        if (TextUtils.isEmpty(deviceId)) {
            throw new KfsException("getIMEI failed, imei is null or empty");
        }
        return deviceId;
    }

    public static String getSN(Context context) throws KfsException {
        return KfsDigest.getDigestHandler(DigestAlg.SHA256).from(getSerial(context)).digestHex();
    }

    public static String getSerial(Context context) throws KfsException {
        String serial;
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                if (context.checkSelfPermission("android.permission.READ_PHONE_STATE") != 0) {
                    throw new KfsException("getSN failed, read phone state permission not permit");
                }
                serial = Build.getSerial();
            } catch (SecurityException e) {
                StringBuilder a = f.a("getSN get exception, ");
                a.append(e.getMessage());
                throw new KfsException(a.toString());
            }
        } else {
            serial = Build.SERIAL;
        }
        if (TextUtils.isEmpty(serial)) {
            throw new KfsException("getSN failed, SN is null or empty");
        }
        return serial;
    }

    public static String getUDID() throws KfsException {
        try {
            Method declaredMethod = getBuildExClass().getDeclaredMethod("getUDID", null);
            declaredMethod.setAccessible(true);
            String str = (String) declaredMethod.invoke(null, null);
            if (TextUtils.isEmpty(str)) {
                throw new KfsException("getUDID failed, udid is null or empty");
            }
            return str;
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            StringBuilder a = f.a("getUDID get exception, ");
            a.append(e.getMessage());
            throw new KfsException(a.toString());
        }
    }

    public static String getUUID(Context context) {
        if (!TextUtils.isEmpty(uuid)) {
            return uuid;
        }
        SharedPreferences sharedPreferences = (Build.VERSION.SDK_INT >= 24 ? context.createDeviceProtectedStorageContext() : context.getApplicationContext()).getSharedPreferences(PREFERENCES_NAME, 0);
        String string = sharedPreferences.getString(UUID_KEY, "");
        uuid = string;
        if (TextUtils.isEmpty(string)) {
            uuid = UUID.randomUUID().toString();
            sharedPreferences.edit().putString(UUID_KEY, uuid).apply();
        }
        return uuid;
    }

    public static String getUUIDHash(Context context) throws CryptoException {
        if (TextUtils.isEmpty(uuidHash)) {
            uuidHash = KfsDigest.getDigestHandler(DigestAlg.SHA256).from(getUUID(context)).digestHex();
        }
        return uuidHash;
    }
}
