package io.invertase.firebase.common;

import android.content.SharedPreferences;
import io.invertase.firebase.app.ReactNativeFirebaseApp;

/* loaded from: classes2.dex */
public class UniversalFirebasePreferences {
    private static final String PREFERENCES_FILE = "io.invertase.firebase";
    private static UniversalFirebasePreferences sharedInstance = new UniversalFirebasePreferences();
    private SharedPreferences preferences;

    public static UniversalFirebasePreferences getSharedInstance() {
        return sharedInstance;
    }

    public boolean contains(String key) {
        return getPreferences().contains(key);
    }

    public void setBooleanValue(String key, boolean value) {
        getPreferences().edit().putBoolean(key, value).apply();
    }

    public boolean getBooleanValue(String key, boolean defaultValue) {
        return getPreferences().getBoolean(key, defaultValue);
    }

    public void setIntValue(String key, int value) {
        getPreferences().edit().putInt(key, value).apply();
    }

    public int getIntValue(String key, int defaultValue) {
        return getPreferences().getInt(key, defaultValue);
    }

    public void setLongValue(String key, long value) {
        getPreferences().edit().putLong(key, value).apply();
    }

    public long getLongValue(String key, long defaultValue) {
        return getPreferences().getLong(key, defaultValue);
    }

    public void setStringValue(String key, String value) {
        getPreferences().edit().putString(key, value).apply();
    }

    public String getStringValue(String key, String defaultValue) {
        return getPreferences().getString(key, defaultValue);
    }

    public void clearAll() {
        getPreferences().edit().clear().apply();
    }

    public SharedPreferences.Editor remove(String key) {
        return getPreferences().edit().remove(key);
    }

    private SharedPreferences getPreferences() {
        if (this.preferences == null) {
            this.preferences = ReactNativeFirebaseApp.getApplicationContext().getSharedPreferences("io.invertase.firebase", 0);
        }
        return this.preferences;
    }
}
