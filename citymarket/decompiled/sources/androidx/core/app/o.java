package androidx.core.app;

import android.app.LocaleManager;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.LocaleList;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class o {

    static class a {
        static String a(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    static class b {
        static androidx.core.os.i a(Configuration configuration) {
            return androidx.core.os.i.c(configuration.getLocales().toLanguageTags());
        }
    }

    static class c {
        static LocaleList a(Object obj) {
            return ((LocaleManager) obj).getSystemLocales();
        }
    }

    static androidx.core.os.i a(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? b.a(configuration) : androidx.core.os.i.c(a.a(configuration.locale));
    }

    private static Object b(Context context) {
        return context.getSystemService("locale");
    }

    public static androidx.core.os.i c(Context context) {
        androidx.core.os.i f10 = androidx.core.os.i.f();
        if (!androidx.core.os.a.d()) {
            return a(context.getApplicationContext().getResources().getConfiguration());
        }
        Object b10 = b(context);
        return b10 != null ? androidx.core.os.i.j(c.a(b10)) : f10;
    }
}
