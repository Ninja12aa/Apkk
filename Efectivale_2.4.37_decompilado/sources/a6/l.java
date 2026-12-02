package a6;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.internal._HostnamesCommonKt;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.http.DateFormattingKt;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: k, reason: collision with root package name */
    public static final a f297k = new a(null);

    /* renamed from: l, reason: collision with root package name */
    private static final Pattern f298l = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* renamed from: m, reason: collision with root package name */
    private static final Pattern f299m = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* renamed from: n, reason: collision with root package name */
    private static final Pattern f300n = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* renamed from: o, reason: collision with root package name */
    private static final Pattern f301o = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* renamed from: a, reason: collision with root package name */
    private final String f302a;

    /* renamed from: b, reason: collision with root package name */
    private final String f303b;

    /* renamed from: c, reason: collision with root package name */
    private final long f304c;

    /* renamed from: d, reason: collision with root package name */
    private final String f305d;

    /* renamed from: e, reason: collision with root package name */
    private final String f306e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f307f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f308g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f309h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f310i;

    /* renamed from: j, reason: collision with root package name */
    private final String f311j;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {
        public /* synthetic */ a(s5.f fVar) {
            this();
        }

        private final int a(String str, int i6, int i7, boolean z6) {
            boolean z7;
            while (i6 < i7) {
                char charAt = str.charAt(i6);
                if ((charAt >= ' ' || charAt == '\t') && charAt < 127 && (('0' > charAt || charAt >= ':') && (('a' > charAt || charAt >= '{') && (('A' > charAt || charAt >= '[') && charAt != ':')))) {
                    z7 = false;
                } else {
                    z7 = true;
                }
                if (z7 == (!z6)) {
                    return i6;
                }
                i6++;
            }
            return i7;
        }

        private final boolean b(String str, String str2) {
            if (s5.h.a(str, str2)) {
                return true;
            }
            if (kotlin.text.l.q(str, str2, false, 2, null) && str.charAt((str.length() - str2.length()) - 1) == '.' && !_HostnamesCommonKt.canParseAsIpAddress(str)) {
                return true;
            }
            return false;
        }

        private final String f(String str) {
            if (!kotlin.text.l.q(str, ".", false, 2, null)) {
                String canonicalHost = _HostnamesCommonKt.toCanonicalHost(kotlin.text.l.i0(str, "."));
                if (canonicalHost != null) {
                    return canonicalHost;
                }
                throw new IllegalArgumentException();
            }
            throw new IllegalArgumentException("Failed requirement.");
        }

        private final long g(String str, int i6, int i7) {
            int a7 = a(str, i6, i7, false);
            Matcher matcher = l.f301o.matcher(str);
            int i8 = -1;
            int i9 = -1;
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            while (a7 < i7) {
                int a8 = a(str, a7 + 1, i7, true);
                matcher.region(a7, a8);
                if (i9 == -1 && matcher.usePattern(l.f301o).matches()) {
                    String group = matcher.group(1);
                    s5.h.e(group, "group(...)");
                    i9 = Integer.parseInt(group);
                    String group2 = matcher.group(2);
                    s5.h.e(group2, "group(...)");
                    i12 = Integer.parseInt(group2);
                    String group3 = matcher.group(3);
                    s5.h.e(group3, "group(...)");
                    i13 = Integer.parseInt(group3);
                } else if (i10 == -1 && matcher.usePattern(l.f300n).matches()) {
                    String group4 = matcher.group(1);
                    s5.h.e(group4, "group(...)");
                    i10 = Integer.parseInt(group4);
                } else if (i11 == -1 && matcher.usePattern(l.f299m).matches()) {
                    String group5 = matcher.group(1);
                    s5.h.e(group5, "group(...)");
                    Locale locale = Locale.US;
                    s5.h.e(locale, "US");
                    String lowerCase = group5.toLowerCase(locale);
                    s5.h.e(lowerCase, "toLowerCase(...)");
                    String pattern = l.f299m.pattern();
                    s5.h.e(pattern, "pattern(...)");
                    i11 = kotlin.text.l.S(pattern, lowerCase, 0, false, 6, null) / 4;
                } else if (i8 == -1 && matcher.usePattern(l.f298l).matches()) {
                    String group6 = matcher.group(1);
                    s5.h.e(group6, "group(...)");
                    i8 = Integer.parseInt(group6);
                }
                a7 = a(str, a8 + 1, i7, false);
            }
            if (70 <= i8 && i8 < 100) {
                i8 += 1900;
            }
            if (i8 >= 0 && i8 < 70) {
                i8 += 2000;
            }
            if (i8 >= 1601) {
                if (i11 != -1) {
                    if (1 <= i10 && i10 < 32) {
                        if (i9 >= 0 && i9 < 24) {
                            if (i12 >= 0 && i12 < 60) {
                                if (i13 >= 0 && i13 < 60) {
                                    GregorianCalendar gregorianCalendar = new GregorianCalendar(_UtilJvmKt.UTC);
                                    gregorianCalendar.setLenient(false);
                                    gregorianCalendar.set(1, i8);
                                    gregorianCalendar.set(2, i11 - 1);
                                    gregorianCalendar.set(5, i10);
                                    gregorianCalendar.set(11, i9);
                                    gregorianCalendar.set(12, i12);
                                    gregorianCalendar.set(13, i13);
                                    gregorianCalendar.set(14, 0);
                                    return gregorianCalendar.getTimeInMillis();
                                }
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                throw new IllegalArgumentException("Failed requirement.");
            }
            throw new IllegalArgumentException("Failed requirement.");
        }

        private final long h(String str) {
            try {
                long parseLong = Long.parseLong(str);
                if (parseLong <= 0) {
                    return Long.MIN_VALUE;
                }
                return parseLong;
            } catch (NumberFormatException e6) {
                if (new kotlin.text.j("-?\\d+").b(str)) {
                    if (kotlin.text.l.C(str, "-", false, 2, null)) {
                        return Long.MIN_VALUE;
                    }
                    return Long.MAX_VALUE;
                }
                throw e6;
            }
        }

        public final l c(u uVar, String str) {
            s5.h.f(uVar, "url");
            s5.h.f(str, "setCookie");
            return d(System.currentTimeMillis(), uVar, str);
        }

        public final l d(long j6, u uVar, String str) {
            long j7;
            long j8;
            String str2;
            s5.h.f(uVar, "url");
            s5.h.f(str, "setCookie");
            int delimiterOffset$default = _UtilCommonKt.delimiterOffset$default(str, ';', 0, 0, 6, (Object) null);
            int delimiterOffset$default2 = _UtilCommonKt.delimiterOffset$default(str, '=', 0, delimiterOffset$default, 2, (Object) null);
            l lVar = null;
            if (delimiterOffset$default2 == delimiterOffset$default) {
                return null;
            }
            String trimSubstring$default = _UtilCommonKt.trimSubstring$default(str, 0, delimiterOffset$default2, 1, null);
            if (trimSubstring$default.length() == 0 || _UtilCommonKt.indexOfControlOrNonAscii(trimSubstring$default) != -1) {
                return null;
            }
            String trimSubstring = _UtilCommonKt.trimSubstring(str, delimiterOffset$default2 + 1, delimiterOffset$default);
            if (_UtilCommonKt.indexOfControlOrNonAscii(trimSubstring) != -1) {
                return null;
            }
            int i6 = delimiterOffset$default + 1;
            int length = str.length();
            String str3 = null;
            String str4 = null;
            String str5 = null;
            boolean z6 = false;
            boolean z7 = false;
            boolean z8 = false;
            boolean z9 = true;
            long j9 = -1;
            long j10 = DateFormattingKt.MAX_DATE;
            while (i6 < length) {
                int delimiterOffset = _UtilCommonKt.delimiterOffset(str, ';', i6, length);
                int delimiterOffset2 = _UtilCommonKt.delimiterOffset(str, '=', i6, delimiterOffset);
                String trimSubstring2 = _UtilCommonKt.trimSubstring(str, i6, delimiterOffset2);
                if (delimiterOffset2 < delimiterOffset) {
                    str2 = _UtilCommonKt.trimSubstring(str, delimiterOffset2 + 1, delimiterOffset);
                } else {
                    str2 = "";
                }
                l lVar2 = lVar;
                if (kotlin.text.l.r(trimSubstring2, "expires", true)) {
                    try {
                        j10 = g(str2, 0, str2.length());
                    } catch (NumberFormatException | IllegalArgumentException unused) {
                    }
                } else if (kotlin.text.l.r(trimSubstring2, "max-age", true)) {
                    j9 = h(str2);
                } else {
                    if (kotlin.text.l.r(trimSubstring2, "domain", true)) {
                        str3 = f(str2);
                        z9 = false;
                    } else if (kotlin.text.l.r(trimSubstring2, "path", true)) {
                        str4 = str2;
                    } else if (kotlin.text.l.r(trimSubstring2, "secure", true)) {
                        z8 = true;
                    } else if (kotlin.text.l.r(trimSubstring2, "httponly", true)) {
                        z6 = true;
                    } else if (kotlin.text.l.r(trimSubstring2, "samesite", true)) {
                        str5 = str2;
                    }
                    i6 = delimiterOffset + 1;
                    lVar = lVar2;
                }
                z7 = true;
                i6 = delimiterOffset + 1;
                lVar = lVar2;
            }
            l lVar3 = lVar;
            if (j9 == Long.MIN_VALUE) {
                j7 = Long.MIN_VALUE;
            } else if (j9 != -1) {
                if (j9 <= 9223372036854775L) {
                    j8 = j9 * 1000;
                } else {
                    j8 = Long.MAX_VALUE;
                }
                long j11 = j6 + j8;
                if (j11 >= j6 && j11 <= DateFormattingKt.MAX_DATE) {
                    j7 = j11;
                } else {
                    j7 = 253402300799999L;
                }
            } else {
                j7 = j10;
            }
            String h6 = uVar.h();
            if (str3 == null) {
                str3 = h6;
            } else if (!b(h6, str3)) {
                return lVar3;
            }
            if (h6.length() != str3.length() && PublicSuffixDatabase.Companion.get().getEffectiveTldPlusOne(str3) == null) {
                return lVar3;
            }
            String str6 = "/";
            if (str4 == null || !kotlin.text.l.C(str4, "/", false, 2, lVar3)) {
                String c7 = uVar.c();
                int X = kotlin.text.l.X(c7, '/', 0, false, 6, null);
                if (X != 0) {
                    str6 = c7.substring(0, X);
                    s5.h.e(str6, "substring(...)");
                }
                str4 = str6;
            }
            return new l(trimSubstring$default, trimSubstring, j7, str3, str4, z8, z6, z7, z9, str5, null);
        }

        public final List e(u uVar, t tVar) {
            s5.h.f(uVar, "url");
            s5.h.f(tVar, "headers");
            List g6 = tVar.g("Set-Cookie");
            int size = g6.size();
            List list = null;
            ArrayList arrayList = null;
            for (int i6 = 0; i6 < size; i6++) {
                l c7 = c(uVar, (String) g6.get(i6));
                if (c7 != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(c7);
                }
            }
            if (arrayList != null) {
                list = DesugarCollections.unmodifiableList(arrayList);
                s5.h.e(list, "unmodifiableList(...)");
            }
            if (list == null) {
                return kotlin.collections.m.j();
            }
            return list;
        }

        private a() {
        }
    }

    public /* synthetic */ l(String str, String str2, long j6, String str3, String str4, boolean z6, boolean z7, boolean z8, boolean z9, String str5, s5.f fVar) {
        this(str, str2, j6, str3, str4, z6, z7, z8, z9, str5);
    }

    public final String e() {
        return this.f302a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (s5.h.a(lVar.f302a, this.f302a) && s5.h.a(lVar.f303b, this.f303b) && lVar.f304c == this.f304c && s5.h.a(lVar.f305d, this.f305d) && s5.h.a(lVar.f306e, this.f306e) && lVar.f307f == this.f307f && lVar.f308g == this.f308g && lVar.f309h == this.f309h && lVar.f310i == this.f310i && s5.h.a(lVar.f311j, this.f311j)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final String f(boolean z6) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f302a);
        sb.append('=');
        sb.append(this.f303b);
        if (this.f309h) {
            if (this.f304c == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                sb.append(DateFormattingKt.toHttpDateString(new Date(this.f304c)));
            }
        }
        if (!this.f310i) {
            sb.append("; domain=");
            if (z6) {
                sb.append(".");
            }
            sb.append(this.f305d);
        }
        sb.append("; path=");
        sb.append(this.f306e);
        if (this.f307f) {
            sb.append("; secure");
        }
        if (this.f308g) {
            sb.append("; httponly");
        }
        if (this.f311j != null) {
            sb.append("; samesite=");
            sb.append(this.f311j);
        }
        String sb2 = sb.toString();
        s5.h.e(sb2, "toString(...)");
        return sb2;
    }

    public final String g() {
        return this.f303b;
    }

    public int hashCode() {
        int i6;
        int hashCode = (((((((((((((((((527 + this.f302a.hashCode()) * 31) + this.f303b.hashCode()) * 31) + j.a(this.f304c)) * 31) + this.f305d.hashCode()) * 31) + this.f306e.hashCode()) * 31) + k.a(this.f307f)) * 31) + k.a(this.f308g)) * 31) + k.a(this.f309h)) * 31) + k.a(this.f310i)) * 31;
        String str = this.f311j;
        if (str != null) {
            i6 = str.hashCode();
        } else {
            i6 = 0;
        }
        return hashCode + i6;
    }

    public String toString() {
        return f(false);
    }

    private l(String str, String str2, long j6, String str3, String str4, boolean z6, boolean z7, boolean z8, boolean z9, String str5) {
        this.f302a = str;
        this.f303b = str2;
        this.f304c = j6;
        this.f305d = str3;
        this.f306e = str4;
        this.f307f = z6;
        this.f308g = z7;
        this.f309h = z8;
        this.f310i = z9;
        this.f311j = str5;
    }
}
