package androidx.core.os;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import org.apache.commons.codec.language.Soundex;

/* loaded from: classes.dex */
final class j implements k {

    /* renamed from: c, reason: collision with root package name */
    private static final Locale[] f2898c = new Locale[0];

    /* renamed from: d, reason: collision with root package name */
    private static final Locale f2899d = new Locale("en", "XA");

    /* renamed from: e, reason: collision with root package name */
    private static final Locale f2900e = new Locale("ar", "XB");

    /* renamed from: f, reason: collision with root package name */
    private static final Locale f2901f = i.b("en-Latn");

    /* renamed from: a, reason: collision with root package name */
    private final Locale[] f2902a;

    /* renamed from: b, reason: collision with root package name */
    private final String f2903b;

    j(Locale... localeArr) {
        String sb2;
        if (localeArr.length == 0) {
            this.f2902a = f2898c;
            sb2 = "";
        } else {
            ArrayList arrayList = new ArrayList();
            HashSet hashSet = new HashSet();
            StringBuilder sb3 = new StringBuilder();
            for (int i10 = 0; i10 < localeArr.length; i10++) {
                Locale locale = localeArr[i10];
                if (locale == null) {
                    throw new NullPointerException("list[" + i10 + "] is null");
                }
                if (!hashSet.contains(locale)) {
                    Locale locale2 = (Locale) locale.clone();
                    arrayList.add(locale2);
                    c(sb3, locale2);
                    if (i10 < localeArr.length - 1) {
                        sb3.append(',');
                    }
                    hashSet.add(locale2);
                }
            }
            this.f2902a = (Locale[]) arrayList.toArray(new Locale[0]);
            sb2 = sb3.toString();
        }
        this.f2903b = sb2;
    }

    static void c(StringBuilder sb2, Locale locale) {
        sb2.append(locale.getLanguage());
        String country = locale.getCountry();
        if (country == null || country.isEmpty()) {
            return;
        }
        sb2.append(Soundex.SILENT_MARKER);
        sb2.append(locale.getCountry());
    }

    @Override // androidx.core.os.k
    public String a() {
        return this.f2903b;
    }

    @Override // androidx.core.os.k
    public Object b() {
        return null;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        Locale[] localeArr = ((j) obj).f2902a;
        if (this.f2902a.length != localeArr.length) {
            return false;
        }
        int i10 = 0;
        while (true) {
            Locale[] localeArr2 = this.f2902a;
            if (i10 >= localeArr2.length) {
                return true;
            }
            if (!localeArr2[i10].equals(localeArr[i10])) {
                return false;
            }
            i10++;
        }
    }

    @Override // androidx.core.os.k
    public Locale get(int i10) {
        if (i10 >= 0) {
            Locale[] localeArr = this.f2902a;
            if (i10 < localeArr.length) {
                return localeArr[i10];
            }
        }
        return null;
    }

    public int hashCode() {
        int i10 = 1;
        for (Locale locale : this.f2902a) {
            i10 = (i10 * 31) + locale.hashCode();
        }
        return i10;
    }

    @Override // androidx.core.os.k
    public boolean isEmpty() {
        return this.f2902a.length == 0;
    }

    @Override // androidx.core.os.k
    public int size() {
        return this.f2902a.length;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        int i10 = 0;
        while (true) {
            Locale[] localeArr = this.f2902a;
            if (i10 >= localeArr.length) {
                sb2.append("]");
                return sb2.toString();
            }
            sb2.append(localeArr[i10]);
            if (i10 < this.f2902a.length - 1) {
                sb2.append(',');
            }
            i10++;
        }
    }
}
