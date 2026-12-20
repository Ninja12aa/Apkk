package x3;

import java.util.Comparator;
import java.util.Locale;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: d, reason: collision with root package name */
    public static final a f36055d = new a(null);

    /* renamed from: e, reason: collision with root package name */
    private static final b f36056e = new b();

    /* renamed from: a, reason: collision with root package name */
    private final String f36057a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f36058b;

    /* renamed from: c, reason: collision with root package name */
    private final int f36059c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        public final b a() {
            return j.f36056e;
        }
    }

    public static final class b implements Comparator {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(j jVar, j jVar2) {
            aa.k.f(jVar, "a");
            aa.k.f(jVar2, "b");
            String str = jVar.f36057a;
            Locale locale = Locale.US;
            aa.k.e(locale, "US");
            String lowerCase = str.toLowerCase(locale);
            aa.k.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            String str2 = jVar2.f36057a;
            aa.k.e(locale, "US");
            String lowerCase2 = str2.toLowerCase(locale);
            aa.k.e(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
            int compareTo = lowerCase.compareTo(lowerCase2);
            if (compareTo != 0) {
                return compareTo;
            }
            return aa.k.h(jVar.f36058b ? 1 : 0, jVar2.f36058b ? 1 : 0);
        }
    }

    public j(String str, boolean z10) {
        aa.k.f(str, "methodName");
        this.f36057a = str;
        this.f36058b = z10;
        Locale locale = Locale.US;
        aa.k.e(locale, "US");
        String lowerCase = str.toLowerCase(locale);
        aa.k.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        this.f36059c = (lowerCase.hashCode() * 31) + i.a(z10);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return ha.q.n(this.f36057a, jVar.f36057a, true) && this.f36058b == jVar.f36058b;
    }

    public int hashCode() {
        return this.f36059c;
    }
}
