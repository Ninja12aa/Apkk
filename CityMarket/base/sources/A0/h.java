package A0;

import android.os.LocaleList;
import androidx.annotation.NonNull;
import java.util.Locale;

/* JADX INFO: compiled from: LocaleListCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f73b = b(b.a(new Locale[0]));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f74a;

    /* JADX INFO: compiled from: LocaleListCompat.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Locale[] f75a = {new Locale("en", "XA"), new Locale("ar", "XB")};

        private a() {
        }

        public static Locale a(String str) {
            return Locale.forLanguageTag(str);
        }

        public static boolean b(@NonNull Locale locale, @NonNull Locale locale2) {
            if (locale.equals(locale2)) {
                return true;
            }
            if (!locale.getLanguage().equals(locale2.getLanguage())) {
                return false;
            }
            Locale[] localeArr = f75a;
            for (Locale locale3 : localeArr) {
                if (locale3.equals(locale)) {
                    return false;
                }
            }
            for (Locale locale4 : localeArr) {
                if (locale4.equals(locale2)) {
                    return false;
                }
            }
            String strC = C0.b.c(C0.b.a(C0.b.b(locale)));
            if (!strC.isEmpty()) {
                return strC.equals(C0.b.c(C0.b.a(C0.b.b(locale2))));
            }
            String country = locale.getCountry();
            return country.isEmpty() || country.equals(locale2.getCountry());
        }
    }

    /* JADX INFO: compiled from: LocaleListCompat.java */
    public static class b {
        private b() {
        }

        public static LocaleList a(Locale... localeArr) {
            return new LocaleList(localeArr);
        }

        public static LocaleList b() {
            return LocaleList.getAdjustedDefault();
        }

        public static LocaleList c() {
            return LocaleList.getDefault();
        }
    }

    private h(i iVar) {
        this.f74a = iVar;
    }

    @NonNull
    public static h a(String str) {
        if (str == null || str.isEmpty()) {
            return f73b;
        }
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i10 = 0; i10 < length; i10++) {
            localeArr[i10] = a.a(strArrSplit[i10]);
        }
        return b(b.a(localeArr));
    }

    @NonNull
    public static h b(@NonNull LocaleList localeList) {
        return new h(new j(localeList));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            if (this.f74a.equals(((h) obj).f74a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f74a.hashCode();
    }

    @NonNull
    public final String toString() {
        return this.f74a.toString();
    }
}
