package com.onesignal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Set;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public interface OSSharedPreferences {
    boolean getBool(String str, String str2, boolean z6);

    int getInt(String str, String str2, int i6);

    long getLong(String str, String str2, long j6);

    Object getObject(String str, String str2, Object obj);

    String getOutcomesV2KeyName();

    String getPreferencesName();

    String getString(String str, String str2, String str3);

    @Nullable
    Set<String> getStringSet(@NonNull String str, @NonNull String str2, @Nullable Set<String> set);

    void saveBool(String str, String str2, boolean z6);

    void saveInt(String str, String str2, int i6);

    void saveLong(String str, String str2, long j6);

    void saveObject(String str, String str2, Object obj);

    void saveString(String str, String str2, String str3);

    void saveStringSet(@NonNull String str, @NonNull String str2, @NonNull Set<String> set);
}
