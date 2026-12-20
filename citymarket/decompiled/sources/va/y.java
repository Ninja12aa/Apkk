package va;

import com.fasterxml.jackson.core.JsonFactory;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    private final String f35146a;

    /* renamed from: b, reason: collision with root package name */
    private final String f35147b;

    /* renamed from: c, reason: collision with root package name */
    private final String f35148c;

    /* renamed from: d, reason: collision with root package name */
    private final String[] f35149d;

    /* renamed from: g, reason: collision with root package name */
    public static final a f35145g = new a(null);

    /* renamed from: e, reason: collision with root package name */
    private static final Pattern f35143e = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* renamed from: f, reason: collision with root package name */
    private static final Pattern f35144f = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        public final y a(String str) {
            aa.k.f(str, "$this$toMediaType");
            Matcher matcher = y.f35143e.matcher(str);
            if (!matcher.lookingAt()) {
                throw new IllegalArgumentException(("No subtype found for: \"" + str + JsonFactory.DEFAULT_QUOTE_CHAR).toString());
            }
            String group = matcher.group(1);
            aa.k.e(group, "typeSubtype.group(1)");
            Locale locale = Locale.US;
            aa.k.e(locale, "Locale.US");
            if (group == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String lowerCase = group.toLowerCase(locale);
            aa.k.e(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            String group2 = matcher.group(2);
            aa.k.e(group2, "typeSubtype.group(2)");
            aa.k.e(locale, "Locale.US");
            if (group2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String lowerCase2 = group2.toLowerCase(locale);
            aa.k.e(lowerCase2, "(this as java.lang.String).toLowerCase(locale)");
            ArrayList arrayList = new ArrayList();
            Matcher matcher2 = y.f35144f.matcher(str);
            for (int end = matcher.end(); end < str.length(); end = matcher2.end()) {
                matcher2.region(end, str.length());
                if (!matcher2.lookingAt()) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Parameter is not formatted correctly: \"");
                    String substring = str.substring(end);
                    aa.k.e(substring, "(this as java.lang.String).substring(startIndex)");
                    sb2.append(substring);
                    sb2.append("\" for: \"");
                    sb2.append(str);
                    sb2.append(JsonFactory.DEFAULT_QUOTE_CHAR);
                    throw new IllegalArgumentException(sb2.toString().toString());
                }
                String group3 = matcher2.group(1);
                if (group3 != null) {
                    String group4 = matcher2.group(2);
                    if (group4 == null) {
                        group4 = matcher2.group(3);
                    } else if (ha.q.B(group4, "'", false, 2, null) && ha.q.m(group4, "'", false, 2, null) && group4.length() > 2) {
                        group4 = group4.substring(1, group4.length() - 1);
                        aa.k.e(group4, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    }
                    arrayList.add(group3);
                    arrayList.add(group4);
                }
            }
            Object[] array = arrayList.toArray(new String[0]);
            if (array != null) {
                return new y(str, lowerCase, lowerCase2, (String[]) array, null);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }

        public final y b(String str) {
            aa.k.f(str, "$this$toMediaTypeOrNull");
            try {
                return a(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
    }

    private y(String str, String str2, String str3, String[] strArr) {
        this.f35146a = str;
        this.f35147b = str2;
        this.f35148c = str3;
        this.f35149d = strArr;
    }

    public static /* synthetic */ Charset d(y yVar, Charset charset, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            charset = null;
        }
        return yVar.c(charset);
    }

    public static final y f(String str) {
        return f35145g.b(str);
    }

    public final Charset c(Charset charset) {
        String e10 = e("charset");
        if (e10 == null) {
            return charset;
        }
        try {
            return Charset.forName(e10);
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }

    public final String e(String str) {
        ea.d p10;
        ea.b h10;
        aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        p10 = o9.k.p(this.f35149d);
        h10 = ea.g.h(p10, 2);
        int o10 = h10.o();
        int q10 = h10.q();
        int s10 = h10.s();
        if (s10 >= 0) {
            if (o10 > q10) {
                return null;
            }
        } else if (o10 < q10) {
            return null;
        }
        while (!ha.q.n(this.f35149d[o10], str, true)) {
            if (o10 == q10) {
                return null;
            }
            o10 += s10;
        }
        return this.f35149d[o10 + 1];
    }

    public boolean equals(Object obj) {
        return (obj instanceof y) && aa.k.a(((y) obj).f35146a, this.f35146a);
    }

    public int hashCode() {
        return this.f35146a.hashCode();
    }

    public String toString() {
        return this.f35146a;
    }

    public /* synthetic */ y(String str, String str2, String str3, String[] strArr, aa.g gVar) {
        this(str, str2, str3, strArr);
    }
}
