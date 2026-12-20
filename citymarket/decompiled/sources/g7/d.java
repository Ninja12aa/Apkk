package g7;

import java.util.Locale;

/* loaded from: classes3.dex */
public class d implements b {
    @Override // g7.b
    public String getLanguage() {
        String language;
        language = Locale.getDefault().getLanguage();
        language.hashCode();
        switch (language) {
            case "in":
                return "id";
            case "iw":
                return "he";
            case "ji":
                return "yi";
            case "zh":
                return language + "-" + Locale.getDefault().getCountry();
            default:
                return language;
        }
    }
}
