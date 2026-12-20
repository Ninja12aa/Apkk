package va;

import com.google.android.gms.auth.api.credentials.CredentialsApi;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.common.net.HttpHeaders;
import com.medallia.digital.mobilesdk.o2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* loaded from: classes3.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    private final String f35071a;

    /* renamed from: b, reason: collision with root package name */
    private final String f35072b;

    /* renamed from: c, reason: collision with root package name */
    private final long f35073c;

    /* renamed from: d, reason: collision with root package name */
    private final String f35074d;

    /* renamed from: e, reason: collision with root package name */
    private final String f35075e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f35076f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f35077g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f35078h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f35079i;

    /* renamed from: n, reason: collision with root package name */
    public static final b f35070n = new b(null);

    /* renamed from: j, reason: collision with root package name */
    private static final Pattern f35066j = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* renamed from: k, reason: collision with root package name */
    private static final Pattern f35067k = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* renamed from: l, reason: collision with root package name */
    private static final Pattern f35068l = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* renamed from: m, reason: collision with root package name */
    private static final Pattern f35069m = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private String f35080a;

        /* renamed from: b, reason: collision with root package name */
        private String f35081b;

        /* renamed from: d, reason: collision with root package name */
        private String f35083d;

        /* renamed from: f, reason: collision with root package name */
        private boolean f35085f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f35086g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f35087h;

        /* renamed from: i, reason: collision with root package name */
        private boolean f35088i;

        /* renamed from: c, reason: collision with root package name */
        private long f35082c = 253402300799999L;

        /* renamed from: e, reason: collision with root package name */
        private String f35084e = o2.f23978c;

        private final a c(String str, boolean z10) {
            String e10 = wa.a.e(str);
            if (e10 != null) {
                this.f35083d = e10;
                this.f35088i = z10;
                return this;
            }
            throw new IllegalArgumentException("unexpected domain: " + str);
        }

        public final m a() {
            String str = this.f35080a;
            if (str == null) {
                throw new NullPointerException("builder.name == null");
            }
            String str2 = this.f35081b;
            if (str2 == null) {
                throw new NullPointerException("builder.value == null");
            }
            long j10 = this.f35082c;
            String str3 = this.f35083d;
            if (str3 != null) {
                return new m(str, str2, j10, str3, this.f35084e, this.f35085f, this.f35086g, this.f35087h, this.f35088i, null);
            }
            throw new NullPointerException("builder.domain == null");
        }

        public final a b(String str) {
            aa.k.f(str, "domain");
            return c(str, false);
        }

        public final a d(String str) {
            CharSequence G0;
            aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
            G0 = ha.r.G0(str);
            if (!aa.k.a(G0.toString(), str)) {
                throw new IllegalArgumentException("name is not trimmed".toString());
            }
            this.f35080a = str;
            return this;
        }

        public final a e(String str) {
            CharSequence G0;
            aa.k.f(str, "value");
            G0 = ha.r.G0(str);
            if (!aa.k.a(G0.toString(), str)) {
                throw new IllegalArgumentException("value is not trimmed".toString());
            }
            this.f35081b = str;
            return this;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(aa.g gVar) {
            this();
        }

        private final int a(String str, int i10, int i11, boolean z10) {
            while (i10 < i11) {
                char charAt = str.charAt(i10);
                if (((charAt < ' ' && charAt != '\t') || charAt >= 127 || ('0' <= charAt && '9' >= charAt) || (('a' <= charAt && 'z' >= charAt) || (('A' <= charAt && 'Z' >= charAt) || charAt == ':'))) == (!z10)) {
                    return i10;
                }
                i10++;
            }
            return i11;
        }

        private final boolean b(String str, String str2) {
            if (aa.k.a(str, str2)) {
                return true;
            }
            return ha.q.m(str, str2, false, 2, null) && str.charAt((str.length() - str2.length()) - 1) == '.' && !wa.c.f(str);
        }

        private final String f(String str) {
            String h02;
            if (!(!ha.q.m(str, ".", false, 2, null))) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            h02 = ha.r.h0(str, ".");
            String e10 = wa.a.e(h02);
            if (e10 != null) {
                return e10;
            }
            throw new IllegalArgumentException();
        }

        private final long g(String str, int i10, int i11) {
            int a10 = a(str, i10, i11, false);
            Matcher matcher = m.f35069m.matcher(str);
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int i15 = -1;
            int i16 = -1;
            int i17 = -1;
            while (a10 < i11) {
                int a11 = a(str, a10 + 1, i11, true);
                matcher.region(a10, a11);
                if (i13 == -1 && matcher.usePattern(m.f35069m).matches()) {
                    String group = matcher.group(1);
                    aa.k.e(group, "matcher.group(1)");
                    i13 = Integer.parseInt(group);
                    String group2 = matcher.group(2);
                    aa.k.e(group2, "matcher.group(2)");
                    i16 = Integer.parseInt(group2);
                    String group3 = matcher.group(3);
                    aa.k.e(group3, "matcher.group(3)");
                    i17 = Integer.parseInt(group3);
                } else if (i14 == -1 && matcher.usePattern(m.f35068l).matches()) {
                    String group4 = matcher.group(1);
                    aa.k.e(group4, "matcher.group(1)");
                    i14 = Integer.parseInt(group4);
                } else if (i15 == -1 && matcher.usePattern(m.f35067k).matches()) {
                    String group5 = matcher.group(1);
                    aa.k.e(group5, "matcher.group(1)");
                    Locale locale = Locale.US;
                    aa.k.e(locale, "Locale.US");
                    if (group5 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                    String lowerCase = group5.toLowerCase(locale);
                    aa.k.e(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                    String pattern = m.f35067k.pattern();
                    aa.k.e(pattern, "MONTH_PATTERN.pattern()");
                    i15 = ha.r.R(pattern, lowerCase, 0, false, 6, null) / 4;
                } else if (i12 == -1 && matcher.usePattern(m.f35066j).matches()) {
                    String group6 = matcher.group(1);
                    aa.k.e(group6, "matcher.group(1)");
                    i12 = Integer.parseInt(group6);
                }
                a10 = a(str, a11 + 1, i11, false);
            }
            if (70 <= i12 && 99 >= i12) {
                i12 += 1900;
            }
            if (i12 >= 0 && 69 >= i12) {
                i12 += CredentialsApi.CREDENTIAL_PICKER_REQUEST_CODE;
            }
            if (!(i12 >= 1601)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (!(i15 != -1)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (!(1 <= i14 && 31 >= i14)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (!(i13 >= 0 && 23 >= i13)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (!(i16 >= 0 && 59 >= i16)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (!(i17 >= 0 && 59 >= i17)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            GregorianCalendar gregorianCalendar = new GregorianCalendar(wa.c.f35465f);
            gregorianCalendar.setLenient(false);
            gregorianCalendar.set(1, i12);
            gregorianCalendar.set(2, i15 - 1);
            gregorianCalendar.set(5, i14);
            gregorianCalendar.set(11, i13);
            gregorianCalendar.set(12, i16);
            gregorianCalendar.set(13, i17);
            gregorianCalendar.set(14, 0);
            return gregorianCalendar.getTimeInMillis();
        }

        private final long h(String str) {
            try {
                long parseLong = Long.parseLong(str);
                if (parseLong <= 0) {
                    return Long.MIN_VALUE;
                }
                return parseLong;
            } catch (NumberFormatException e10) {
                if (new ha.f("-?\\d+").a(str)) {
                    return ha.q.B(str, "-", false, 2, null) ? Long.MIN_VALUE : Long.MAX_VALUE;
                }
                throw e10;
            }
        }

        public final m c(v vVar, String str) {
            aa.k.f(vVar, ImagesContract.URL);
            aa.k.f(str, "setCookie");
            return d(System.currentTimeMillis(), vVar, str);
        }

        /* JADX WARN: Code restructure failed: missing block: B:86:0x00fe, code lost:
        
            if (r1 > 253402300799999L) goto L56;
         */
        /* JADX WARN: Removed duplicated region for block: B:54:0x0110  */
        /* JADX WARN: Removed duplicated region for block: B:69:0x0156  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x0113  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final m d(long j10, v vVar, String str) {
            long j11;
            String h10;
            m mVar;
            String str2;
            String str3;
            String str4;
            int W;
            String str5;
            aa.k.f(vVar, ImagesContract.URL);
            aa.k.f(str, "setCookie");
            int o10 = wa.c.o(str, ';', 0, 0, 6, null);
            int o11 = wa.c.o(str, '=', 0, o10, 2, null);
            if (o11 == o10) {
                return null;
            }
            String V = wa.c.V(str, 0, o11, 1, null);
            if (V.length() == 0 || wa.c.v(V) != -1) {
                return null;
            }
            String U = wa.c.U(str, o11 + 1, o10);
            if (wa.c.v(U) != -1) {
                return null;
            }
            int i10 = o10 + 1;
            int length = str.length();
            String str6 = null;
            String str7 = null;
            long j12 = -1;
            boolean z10 = false;
            boolean z11 = false;
            boolean z12 = false;
            boolean z13 = true;
            long j13 = 253402300799999L;
            while (i10 < length) {
                int m10 = wa.c.m(str, ';', i10, length);
                int m11 = wa.c.m(str, '=', i10, m10);
                String U2 = wa.c.U(str, i10, m11);
                String U3 = m11 < m10 ? wa.c.U(str, m11 + 1, m10) : "";
                if (ha.q.n(U2, "expires", true)) {
                    try {
                        j13 = g(U3, 0, U3.length());
                    } catch (NumberFormatException | IllegalArgumentException unused) {
                    }
                } else if (ha.q.n(U2, "max-age", true)) {
                    j12 = h(U3);
                } else {
                    if (ha.q.n(U2, "domain", true)) {
                        str6 = f(U3);
                        z13 = false;
                    } else if (ha.q.n(U2, "path", true)) {
                        str7 = U3;
                    } else if (ha.q.n(U2, "secure", true)) {
                        z10 = true;
                    } else if (ha.q.n(U2, "httponly", true)) {
                        z11 = true;
                    }
                    i10 = m10 + 1;
                }
                z12 = true;
                i10 = m10 + 1;
            }
            long j14 = Long.MIN_VALUE;
            if (j12 != Long.MIN_VALUE) {
                if (j12 != -1) {
                    j14 = j10 + (j12 <= 9223372036854775L ? j12 * 1000 : Long.MAX_VALUE);
                    long j15 = j14 >= j10 ? 253402300799999L : 253402300799999L;
                    j11 = j15;
                } else {
                    j11 = j13;
                }
                h10 = vVar.h();
                if (str6 != null) {
                    str2 = h10;
                    mVar = null;
                } else {
                    if (!b(h10, str6)) {
                        return null;
                    }
                    mVar = null;
                    str2 = str6;
                }
                if (h10.length() == str2.length() && PublicSuffixDatabase.f32428h.c().c(str2) == null) {
                    return mVar;
                }
                str3 = o2.f23978c;
                str4 = str7;
                if (str4 == null && ha.q.B(str4, o2.f23978c, false, 2, mVar)) {
                    str5 = str4;
                } else {
                    String d10 = vVar.d();
                    W = ha.r.W(d10, '/', 0, false, 6, null);
                    if (W != 0) {
                        if (d10 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                        }
                        str3 = d10.substring(0, W);
                        aa.k.e(str3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    }
                    str5 = str3;
                }
                return new m(V, U, j11, str2, str5, z10, z11, z12, z13, null);
            }
            j11 = j14;
            h10 = vVar.h();
            if (str6 != null) {
            }
            if (h10.length() == str2.length()) {
            }
            str3 = o2.f23978c;
            str4 = str7;
            if (str4 == null) {
            }
            String d102 = vVar.d();
            W = ha.r.W(d102, '/', 0, false, 6, null);
            if (W != 0) {
            }
            str5 = str3;
            return new m(V, U, j11, str2, str5, z10, z11, z12, z13, null);
        }

        public final List e(v vVar, u uVar) {
            aa.k.f(vVar, ImagesContract.URL);
            aa.k.f(uVar, "headers");
            List s10 = uVar.s(HttpHeaders.SET_COOKIE);
            int size = s10.size();
            ArrayList arrayList = null;
            for (int i10 = 0; i10 < size; i10++) {
                m c10 = c(vVar, (String) s10.get(i10));
                if (c10 != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(c10);
                }
            }
            if (arrayList == null) {
                return o9.o.h();
            }
            List unmodifiableList = Collections.unmodifiableList(arrayList);
            aa.k.e(unmodifiableList, "Collections.unmodifiableList(cookies)");
            return unmodifiableList;
        }
    }

    private m(String str, String str2, long j10, String str3, String str4, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f35071a = str;
        this.f35072b = str2;
        this.f35073c = j10;
        this.f35074d = str3;
        this.f35075e = str4;
        this.f35076f = z10;
        this.f35077g = z11;
        this.f35078h = z12;
        this.f35079i = z13;
    }

    public final String e() {
        return this.f35071a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (aa.k.a(mVar.f35071a, this.f35071a) && aa.k.a(mVar.f35072b, this.f35072b) && mVar.f35073c == this.f35073c && aa.k.a(mVar.f35074d, this.f35074d) && aa.k.a(mVar.f35075e, this.f35075e) && mVar.f35076f == this.f35076f && mVar.f35077g == this.f35077g && mVar.f35078h == this.f35078h && mVar.f35079i == this.f35079i) {
                return true;
            }
        }
        return false;
    }

    public final String f(boolean z10) {
        String b10;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f35071a);
        sb2.append('=');
        sb2.append(this.f35072b);
        if (this.f35078h) {
            if (this.f35073c == Long.MIN_VALUE) {
                b10 = "; max-age=0";
            } else {
                sb2.append("; expires=");
                b10 = bb.c.b(new Date(this.f35073c));
            }
            sb2.append(b10);
        }
        if (!this.f35079i) {
            sb2.append("; domain=");
            if (z10) {
                sb2.append(".");
            }
            sb2.append(this.f35074d);
        }
        sb2.append("; path=");
        sb2.append(this.f35075e);
        if (this.f35076f) {
            sb2.append("; secure");
        }
        if (this.f35077g) {
            sb2.append("; httponly");
        }
        String sb3 = sb2.toString();
        aa.k.e(sb3, "toString()");
        return sb3;
    }

    public final String g() {
        return this.f35072b;
    }

    public int hashCode() {
        return ((((((((((((((((527 + this.f35071a.hashCode()) * 31) + this.f35072b.hashCode()) * 31) + h4.e.a(this.f35073c)) * 31) + this.f35074d.hashCode()) * 31) + this.f35075e.hashCode()) * 31) + x3.i.a(this.f35076f)) * 31) + x3.i.a(this.f35077g)) * 31) + x3.i.a(this.f35078h)) * 31) + x3.i.a(this.f35079i);
    }

    public String toString() {
        return f(false);
    }

    public /* synthetic */ m(String str, String str2, long j10, String str3, String str4, boolean z10, boolean z11, boolean z12, boolean z13, aa.g gVar) {
        this(str, str2, j10, str3, str4, z10, z11, z12, z13);
    }
}
