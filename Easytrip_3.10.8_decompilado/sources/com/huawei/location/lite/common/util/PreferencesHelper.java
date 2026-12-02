package com.huawei.location.lite.common.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.huawei.location.lite.common.android.context.ContextUtil;
import com.huawei.location.lite.common.log.LogLocation;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes5.dex */
public class PreferencesHelper {
    private static final boolean DEFAULT_BOOLEAN_VALUE = false;
    private static final int DEFAULT_INT_VALUE = -1;
    private static final long DEFAULT_LONG_VALUE = -1;
    private static final String DEFAULT_STRING_VALUE = "";
    private static final Map<String, ?> DEF_MAP_VALUE = new HashMap();
    private static final String TAG = "LocationPreferences";
    private SharedPreferences sharedPreferences;

    public PreferencesHelper(String str) {
        this(str, 0);
    }

    public PreferencesHelper(String str, int i) {
        Context hMSContext = SDKComponentType.getComponentType() == 200 ? ContextUtil.getHMSContext() : ContextUtil.getContext();
        try {
            this.sharedPreferences = (Build.VERSION.SDK_INT >= 24 ? hMSContext.createDeviceProtectedStorageContext() : hMSContext).getSharedPreferences(str, i);
        } catch (Exception e) {
            LogLocation.e(TAG, "init getSharedPreferences fail:" + e.getMessage());
        }
    }

    public Map<String, ?> getAll() {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences == null) {
            return DEF_MAP_VALUE;
        }
        try {
            return sharedPreferences.getAll();
        } catch (Exception unused) {
            LogLocation.e(TAG, "getAll fail", true);
            return DEF_MAP_VALUE;
        }
    }

    public boolean getBoolean(String str) {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences == null) {
            return false;
        }
        try {
            return sharedPreferences.getBoolean(str, false);
        } catch (Exception unused) {
            LogLocation.e(TAG, "getBoolean fail");
            return false;
        }
    }

    public boolean getBoolean(String str, boolean z) {
        SharedPreferences sharedPreferences;
        if (TextUtils.isEmpty(str) || (sharedPreferences = this.sharedPreferences) == null) {
            return z;
        }
        try {
            return sharedPreferences.getBoolean(str, z);
        } catch (Exception unused) {
            LogLocation.e(TAG, "getBoolean fail", true);
            return z;
        }
    }

    public int getInt(String str) {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences == null) {
            return -1;
        }
        try {
            return sharedPreferences.getInt(str, -1);
        } catch (Exception unused) {
            LogLocation.e(TAG, "getInt fail");
            return -1;
        }
    }

    public int getInt(String str, int i) {
        SharedPreferences sharedPreferences;
        if (TextUtils.isEmpty(str) || (sharedPreferences = this.sharedPreferences) == null) {
            return i;
        }
        try {
            return sharedPreferences.getInt(str, i);
        } catch (Exception unused) {
            LogLocation.e(TAG, "getLong fail", true);
            return i;
        }
    }

    public long getLong(String str) {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences == null) {
            return -1L;
        }
        try {
            return sharedPreferences.getLong(str, -1L);
        } catch (Exception unused) {
            LogLocation.e(TAG, "getLong fail");
            return -1L;
        }
    }

    public String getString(String str) {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences == null) {
            return "";
        }
        try {
            return sharedPreferences.getString(str, "");
        } catch (Exception unused) {
            LogLocation.e(TAG, "getString fail");
            return "";
        }
    }

    public boolean remove(String str) {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences == null) {
            return false;
        }
        try {
            return sharedPreferences.edit().remove(str).commit();
        } catch (Exception unused) {
            LogLocation.e(TAG, "remove fail");
            return false;
        }
    }

    public boolean removeString(String str) {
        if (this.sharedPreferences == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            SharedPreferences.Editor edit = this.sharedPreferences.edit();
            if (edit != null) {
                return edit.remove(str).commit();
            }
        } catch (Exception unused) {
            LogLocation.e(TAG, "removeString fail", true);
        }
        return false;
    }

    public boolean saveBoolean(String str, boolean z) {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences == null) {
            return false;
        }
        try {
            SharedPreferences.Editor edit = sharedPreferences.edit();
            if (edit != null) {
                return edit.putBoolean(str, z).commit();
            }
        } catch (Exception unused) {
            LogLocation.e(TAG, "saveBoolean fail", true);
        }
        return false;
    }

    public boolean saveInt(String str, int i) {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences == null) {
            return false;
        }
        try {
            return sharedPreferences.edit().putInt(str, i).commit();
        } catch (Exception unused) {
            LogLocation.e(TAG, "setInt fail");
            return false;
        }
    }

    public boolean saveLong(String str, long j) {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences == null) {
            return false;
        }
        try {
            return sharedPreferences.edit().putLong(str, j).commit();
        } catch (Exception unused) {
            LogLocation.e(TAG, "saveLong fail");
            return false;
        }
    }

    public boolean saveString(String str, String str2) {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences == null) {
            return false;
        }
        try {
            SharedPreferences.Editor edit = sharedPreferences.edit();
            if (edit != null) {
                edit.putString(str, str2);
                return edit.commit();
            }
        } catch (Exception unused) {
            LogLocation.e(TAG, "saveString fail");
        }
        return false;
    }
}
