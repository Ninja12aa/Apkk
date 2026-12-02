package androidx.core.os;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class h implements LocaleListInterface {

    /* renamed from: c, reason: collision with root package name */
    private static final Locale[] f2793c = new Locale[0];

    /* renamed from: d, reason: collision with root package name */
    private static final Locale f2794d = new Locale("en", "XA");

    /* renamed from: e, reason: collision with root package name */
    private static final Locale f2795e = new Locale("ar", "XB");

    /* renamed from: f, reason: collision with root package name */
    private static final Locale f2796f = g.b("en-Latn");

    /* renamed from: a, reason: collision with root package name */
    private final Locale[] f2797a;

    /* renamed from: b, reason: collision with root package name */
    private final String f2798b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(Locale... localeArr) {
        if (localeArr.length == 0) {
            this.f2797a = f2793c;
            this.f2798b = "";
            return;
        }
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        StringBuilder sb = new StringBuilder();
        for (int i6 = 0; i6 < localeArr.length; i6++) {
            Locale locale = localeArr[i6];
            if (locale != null) {
                if (!hashSet.contains(locale)) {
                    Locale locale2 = (Locale) locale.clone();
                    arrayList.add(locale2);
                    c(sb, locale2);
                    if (i6 < localeArr.length - 1) {
                        sb.append(',');
                    }
                    hashSet.add(locale2);
                }
            } else {
                throw new NullPointerException("list[" + i6 + "] is null");
            }
        }
        this.f2797a = (Locale[]) arrayList.toArray(new Locale[0]);
        this.f2798b = sb.toString();
    }

    static void c(StringBuilder sb, Locale locale) {
        sb.append(locale.getLanguage());
        String country = locale.getCountry();
        if (country != null && !country.isEmpty()) {
            sb.append('-');
            sb.append(locale.getCountry());
        }
    }

    @Override // androidx.core.os.LocaleListInterface
    public String a() {
        return this.f2798b;
    }

    @Override // androidx.core.os.LocaleListInterface
    public Object b() {
        return null;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        Locale[] localeArr = ((h) obj).f2797a;
        if (this.f2797a.length != localeArr.length) {
            return false;
        }
        int i6 = 0;
        while (true) {
            Locale[] localeArr2 = this.f2797a;
            if (i6 >= localeArr2.length) {
                return true;
            }
            if (!localeArr2[i6].equals(localeArr[i6])) {
                return false;
            }
            i6++;
        }
    }

    @Override // androidx.core.os.LocaleListInterface
    public Locale get(int i6) {
        if (i6 >= 0) {
            Locale[] localeArr = this.f2797a;
            if (i6 < localeArr.length) {
                return localeArr[i6];
            }
            return null;
        }
        return null;
    }

    public int hashCode() {
        int i6 = 1;
        for (Locale locale : this.f2797a) {
            i6 = (i6 * 31) + locale.hashCode();
        }
        return i6;
    }

    @Override // androidx.core.os.LocaleListInterface
    public boolean isEmpty() {
        if (this.f2797a.length == 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.core.os.LocaleListInterface
    public int size() {
        return this.f2797a.length;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        int i6 = 0;
        while (true) {
            Locale[] localeArr = this.f2797a;
            if (i6 < localeArr.length) {
                sb.append(localeArr[i6]);
                if (i6 < this.f2797a.length - 1) {
                    sb.append(',');
                }
                i6++;
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }
}
