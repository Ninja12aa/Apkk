package com.huawei.wisesecurity.ucs.common.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;

/* loaded from: classes5.dex */
public class SpUtil {
    private static final String FILE_NAME = "ucs.sdk";
    private static SharedPreferences mSharedPreferences;

    public static void clear(Context context) {
        getInstance(context).edit().clear().apply();
    }

    public static synchronized SharedPreferences getInstance(Context context) {
        SharedPreferences sharedPreferences;
        SharedPreferences sharedPreferences2;
        Context createDeviceProtectedStorageContext;
        synchronized (SpUtil.class) {
            if (mSharedPreferences == null) {
                if (Build.VERSION.SDK_INT >= 24) {
                    createDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
                    sharedPreferences2 = createDeviceProtectedStorageContext.getSharedPreferences(FILE_NAME, 0);
                } else {
                    sharedPreferences2 = context.getApplicationContext().getSharedPreferences(FILE_NAME, 0);
                }
                mSharedPreferences = sharedPreferences2;
            }
            sharedPreferences = mSharedPreferences;
        }
        return sharedPreferences;
    }

    public static int getInt(String str, int i, Context context) {
        return getInstance(context).getInt(str, i);
    }

    public static long getLong(String str, long j, Context context) {
        return getInstance(context).getLong(str, j);
    }

    public static String getString(String str, String str2, Context context) {
        return getInstance(context).getString(str, str2);
    }

    public static boolean isEmpty(String str, Context context) {
        return TextUtils.isEmpty(getString(str, "", context));
    }

    public static void putInt(String str, int i, Context context) {
        getInstance(context).edit().putInt(str, i).apply();
    }

    public static void putLong(String str, long j, Context context) {
        getInstance(context).edit().putLong(str, j).apply();
    }

    public static void putString(String str, String str2, Context context) {
        getInstance(context).edit().putString(str, str2).apply();
    }

    public static void remove(String str, Context context) {
        getInstance(context).edit().remove(str).apply();
    }

    public static void removeStartKeys(String str, Context context) {
        SharedPreferences spUtil = getInstance(context);
        SharedPreferences.Editor edit = spUtil.edit();
        for (String str2 : spUtil.getAll().keySet()) {
            if (str2.startsWith(str)) {
                edit.remove(str2);
            }
        }
        edit.apply();
    }
}
