package com.onesignal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Set;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class OSSharedPreferencesWrapper implements OSSharedPreferences {
    @Override // com.onesignal.OSSharedPreferences
    public boolean getBool(String str, String str2, boolean z6) {
        return OneSignalPrefs.getBool(str, str2, z6);
    }

    @Override // com.onesignal.OSSharedPreferences
    public int getInt(String str, String str2, int i6) {
        return OneSignalPrefs.getInt(str, str2, i6);
    }

    @Override // com.onesignal.OSSharedPreferences
    public long getLong(String str, String str2, long j6) {
        return OneSignalPrefs.getLong(str, str2, j6);
    }

    @Override // com.onesignal.OSSharedPreferences
    public Object getObject(String str, String str2, Object obj) {
        return OneSignalPrefs.getObject(str, str2, obj);
    }

    @Override // com.onesignal.OSSharedPreferences
    public String getOutcomesV2KeyName() {
        return "PREFS_OS_OUTCOMES_V2";
    }

    @Override // com.onesignal.OSSharedPreferences
    public String getPreferencesName() {
        return OneSignalPrefs.PREFS_ONESIGNAL;
    }

    @Override // com.onesignal.OSSharedPreferences
    public String getString(String str, String str2, String str3) {
        return OneSignalPrefs.getString(str, str2, str3);
    }

    @Override // com.onesignal.OSSharedPreferences
    @Nullable
    public Set<String> getStringSet(@NonNull String str, @NonNull String str2, @Nullable Set<String> set) {
        return OneSignalPrefs.getStringSet(str, str2, set);
    }

    @Override // com.onesignal.OSSharedPreferences
    public void saveBool(String str, String str2, boolean z6) {
        OneSignalPrefs.saveBool(str, str2, z6);
    }

    @Override // com.onesignal.OSSharedPreferences
    public void saveInt(String str, String str2, int i6) {
        OneSignalPrefs.saveInt(str, str2, i6);
    }

    @Override // com.onesignal.OSSharedPreferences
    public void saveLong(String str, String str2, long j6) {
        OneSignalPrefs.saveLong(str, str2, j6);
    }

    @Override // com.onesignal.OSSharedPreferences
    public void saveObject(String str, String str2, Object obj) {
        OneSignalPrefs.saveObject(str, str2, obj);
    }

    @Override // com.onesignal.OSSharedPreferences
    public void saveString(String str, String str2, String str3) {
        OneSignalPrefs.saveString(str, str2, str3);
    }

    @Override // com.onesignal.OSSharedPreferences
    public void saveStringSet(@NonNull String str, @NonNull String str2, @NonNull Set<String> set) {
        OneSignalPrefs.saveStringSet(str, str2, set);
    }
}
