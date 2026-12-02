package com.onesignal.language;

import androidx.annotation.NonNull;
import com.onesignal.OSSharedPreferences;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
