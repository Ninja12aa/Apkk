package com.onesignal.language;

import androidx.annotation.NonNull;
import java.util.Locale;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class LanguageProviderDevice implements LanguageProvider {
    private static final String CHINESE = "zh";
    private static final String HEBREW_CORRECTED = "he";
    private static final String HEBREW_INCORRECT = "iw";
    private static final String INDONESIAN_CORRECTED = "id";
    private static final String INDONESIAN_INCORRECT = "in";
    private static final String YIDDISH_CORRECTED = "yi";
    private static final String YIDDISH_INCORRECT = "ji";

    @Override // com.onesignal.language.LanguageProvider
    @NonNull
    public String getLanguage() {
        String language = Locale.getDefault().getLanguage();
        language.getClass();
        char c7 = 65535;
        switch (language.hashCode()) {
            case 3365:
                if (language.equals(INDONESIAN_INCORRECT)) {
                    c7 = 0;
                    break;
                }
                break;
            case 3374:
                if (language.equals(HEBREW_INCORRECT)) {
                    c7 = 1;
                    break;
                }
                break;
            case 3391:
                if (language.equals(YIDDISH_INCORRECT)) {
                    c7 = 2;
                    break;
                }
                break;
            case 3886:
                if (language.equals(CHINESE)) {
                    c7 = 3;
                    break;
                }
                break;
        }
        switch (c7) {
            case 0:
                return "id";
            case 1:
                return HEBREW_CORRECTED;
            case 2:
                return YIDDISH_CORRECTED;
            case 3:
                return language + "-" + Locale.getDefault().getCountry();
            default:
                return language;
        }
    }
}
