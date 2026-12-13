package Q;

import android.os.LocaleList;
import java.util.Locale;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: b, reason: collision with root package name */
    public static final d f5372b = new d(new e(new LocaleList(new Locale[0])));

    /* renamed from: a, reason: collision with root package name */
    public final e f5373a;

    public d(e eVar) {
        this.f5373a = eVar;
    }

    public static d a(String str) {
        if (str == null || str.isEmpty()) {
            return f5372b;
        }
        String[] split = str.split(",", -1);
        int length = split.length;
        Locale[] localeArr = new Locale[length];
        for (int i9 = 0; i9 < length; i9++) {
            String str2 = split[i9];
            int i10 = c.f5371a;
            localeArr[i9] = Locale.forLanguageTag(str2);
        }
        return new d(new e(new LocaleList(localeArr)));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f5373a.equals(((d) obj).f5373a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f5373a.f5374a.hashCode();
    }

    public final String toString() {
        return this.f5373a.f5374a.toString();
    }
}
