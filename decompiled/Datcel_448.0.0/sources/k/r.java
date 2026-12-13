package k;

import android.content.res.Configuration;
import android.os.LocaleList;

/* loaded from: classes.dex */
public abstract class r {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (locales.equals(locales2)) {
            return;
        }
        configuration3.setLocales(locales2);
        configuration3.locale = configuration2.locale;
    }

    public static Q.d b(Configuration configuration) {
        return Q.d.a(configuration.getLocales().toLanguageTags());
    }

    public static void c(Q.d dVar) {
        LocaleList.setDefault(LocaleList.forLanguageTags(dVar.f5373a.f5374a.toLanguageTags()));
    }

    public static void d(Configuration configuration, Q.d dVar) {
        configuration.setLocales(LocaleList.forLanguageTags(dVar.f5373a.f5374a.toLanguageTags()));
    }
}
