package com.onesignal.language;

import androidx.annotation.NonNull;
import com.onesignal.OSSharedPreferences;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class LanguageContext {
    private static LanguageContext instance;
    private LanguageProvider strategy;

    public LanguageContext(OSSharedPreferences oSSharedPreferences) {
        instance = this;
        if (oSSharedPreferences.getString(oSSharedPreferences.getPreferencesName(), LanguageProviderAppDefined.PREFS_OS_LANGUAGE, null) != null) {
            this.strategy = new LanguageProviderAppDefined(oSSharedPreferences);
        } else {
            this.strategy = new LanguageProviderDevice();
        }
    }

    public static LanguageContext getInstance() {
        return instance;
    }

    @NonNull
    public String getLanguage() {
        return this.strategy.getLanguage();
    }

    public void setStrategy(LanguageProvider languageProvider) {
        this.strategy = languageProvider;
    }
}
