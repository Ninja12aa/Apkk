package a6;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okhttp3.internal._HostnamesCommonKt;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal.url._UrlKt;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class u {

    /* renamed from: j, reason: collision with root package name */
    public static final b f341j = new b(null);

    /* renamed from: a, reason: collision with root package name */
    private final String f342a;

    /* renamed from: b, reason: collision with root package name */
    private final String f343b;

    /* renamed from: c, reason: collision with root package name */
    private final String f344c;

    /* renamed from: d, reason: collision with root package name */
    private final String f345d;

    /* renamed from: e, reason: collision with root package name */
    private final int f346e;

    /* renamed from: f, reason: collision with root package name */
    private final List f347f;

    /* renamed from: g, reason: collision with root package name */
    private final List f348g;

    /* renamed from: h, reason: collision with root package name */
    private final String f349h;

    /* renamed from: i, reason: collision with root package name */
    private final String f350i;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private String f351a;

        /* renamed from: d, reason: collision with root package name */
        private String f354d;

        /* renamed from: g, reason: collision with root package name */
        private List f357g;

        /* renamed from: h, reason: collision with root package name */
        private String f358h;

        /* renamed from: b, reason: collision with root package name */
        private String f352b = "";

        /* renamed from: c, reason: collision with root package name */
        private String f353c = "";

        /* renamed from: e, reason: collision with root package name */
        private int f355e = -1;

        /* renamed from: f, reason: collision with root package name */
        private final List f356f = kotlin.collections.m.o("");

        private final int A(String str, int i6, int i7) {
            int i8 = 0;
            while (i6 < i7) {
                char charAt = str.charAt(i6);
                if (charAt != '/' && charAt != '\\') {
                    break;
                }
                i8++;
                i6++;
            }
            return i8;
        }

        private final void B(List list, StringBuilder sb) {
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                sb.append('/');
                sb.append((String) list.get(i6));
            }
        }

        private final List C(String str) {
            ArrayList arrayList = new ArrayList();
            int i6 = 0;
            while (i6 <= str.length()) {
                String str2 = str;
                int R = kotlin.text.l.R(str2, '&', i6, false, 4, null);
                if (R == -1) {
                    R = str2.length();
                }
                int R2 = kotlin.text.l.R(str2, '=', i6, false, 4, null);
                if (R2 != -1 && R2 <= R) {
                    String substring = str2.substring(i6, R2);
                    s5.h.e(substring, "substring(...)");
                    arrayList.add(substring);
                    String substring2 = str2.substring(R2 + 1, R);
                    s5.h.e(substring2, "substring(...)");
                    arrayList.add(substring2);
                } else {
                    String substring3 = str2.substring(i6, R);
                    s5.h.e(substring3, "substring(...)");
                    arrayList.add(substring3);
                    arrayList.add(null);
                }
                i6 = R + 1;
                str = str2;
            }
            return arrayList;
        }

        private final int d() {
            int i6 = this.f355e;
            if (i6 != -1) {
                return i6;
            }
            b bVar = u.f341j;
            String str = this.f351a;
            s5.h.c(str);
            return bVar.b(str);
        }

        private final boolean h(String str) {
            if (s5.h.a(str, ".") || kotlin.text.l.r(str, "%2e", true)) {
                return true;
            }
            return false;
        }

        private final boolean i(String str) {
            if (s5.h.a(str, "..") || kotlin.text.l.r(str, "%2e.", true) || kotlin.text.l.r(str, ".%2e", true) || kotlin.text.l.r(str, "%2e%2e", true)) {
                return true;
            }
            return false;
        }

        private final int k(String str, int i6, int i7) {
            int parseInt;
            try {
                parseInt = Integer.parseInt(_UrlKt.canonicalize$default(str, i6, i7, "", false, false, false, false, 120, null));
            } catch (NumberFormatException unused) {
            }
            if (1 > parseInt || parseInt >= 65536) {
                return -1;
            }
            return parseInt;
        }

        private final void m() {
            if (((String) this.f356f.remove(r0.size() - 1)).length() == 0 && !this.f356f.isEmpty()) {
                this.f356f.set(r0.size() - 1, "");
            } else {
                this.f356f.add("");
            }
        }

        private final int o(String str, int i6, int i7) {
            while (i6 < i7) {
                char charAt = str.charAt(i6);
                if (charAt != ':') {
                    if (charAt != '[') {
                        i6++;
                    }
                    do {
                        i6++;
                        if (i6 < i7) {
                        }
                        i6++;
                    } while (str.charAt(i6) != ']');
                    i6++;
                } else {
                    return i6;
                }
            }
            return i7;
        }

        private final void p(String str, int i6, int i7, boolean z6, boolean z7) {
            String canonicalize$default = _UrlKt.canonicalize$default(str, i6, i7, _UrlKt.PATH_SEGMENT_ENCODE_SET, z7, false, false, false, 112, null);
            if (!h(canonicalize$default)) {
                if (i(canonicalize$default)) {
                    m();
                    return;
                }
                if (((CharSequence) this.f356f.get(r12.size() - 1)).length() == 0) {
                    this.f356f.set(r12.size() - 1, canonicalize$default);
                } else {
                    this.f356f.add(canonicalize$default);
                }
                if (z6) {
                    this.f356f.add("");
                }
            }
        }

        private final void r(String str, int i6, int i7) {
            boolean z6;
            if (i6 != i7) {
                char charAt = str.charAt(i6);
                if (charAt != '/' && charAt != '\\') {
                    List list = this.f356f;
                    list.set(list.size() - 1, "");
                } else {
                    this.f356f.clear();
                    this.f356f.add("");
                    i6++;
                }
                int i8 = i6;
                while (i8 < i7) {
                    int delimiterOffset = _UtilCommonKt.delimiterOffset(str, "/\\", i8, i7);
                    if (delimiterOffset < i7) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    String str2 = str;
                    p(str2, i8, delimiterOffset, z6, true);
                    if (z6) {
                        i8 = delimiterOffset + 1;
                        str = str2;
                    } else {
                        str = str2;
                        i8 = delimiterOffset;
                    }
                }
            }
        }

        private final int t(String str, int i6, int i7) {
            if (i7 - i6 < 2) {
                return -1;
            }
            char charAt = str.charAt(i6);
            if ((s5.h.h(charAt, 97) >= 0 && s5.h.h(charAt, 122) <= 0) || (s5.h.h(charAt, 65) >= 0 && s5.h.h(charAt, 90) <= 0)) {
                while (true) {
                    i6++;
                    if (i6 >= i7) {
                        break;
                    }
                    char charAt2 = str.charAt(i6);
                    if ('a' > charAt2 || charAt2 >= '{') {
                        if ('A' > charAt2 || charAt2 >= '[') {
                            if ('0' > charAt2 || charAt2 >= ':') {
                                if (charAt2 != '+' && charAt2 != '-' && charAt2 != '.') {
                                    if (charAt2 == ':') {
                                        return i6;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return -1;
        }

        public final a D(String str) {
            s5.h.f(str, "username");
            this.f352b = _UrlKt.canonicalize$default(str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, 123, null);
            return this;
        }

        public final a a(String str, String str2) {
            String str3;
            s5.h.f(str, "encodedName");
            if (this.f357g == null) {
                this.f357g = new ArrayList();
            }
            List list = this.f357g;
            s5.h.c(list);
            list.add(_UrlKt.canonicalize$default(str, 0, 0, _UrlKt.QUERY_COMPONENT_REENCODE_SET, true, false, true, false, 83, null));
            List list2 = this.f357g;
            s5.h.c(list2);
            if (str2 != null) {
                str3 = _UrlKt.canonicalize$default(str2, 0, 0, _UrlKt.QUERY_COMPONENT_REENCODE_SET, true, false, true, false, 83, null);
            } else {
                str3 = null;
            }
            list2.add(str3);
            return this;
        }

        public final a b(String str, String str2) {
            String str3;
            s5.h.f(str, "name");
            if (this.f357g == null) {
                this.f357g = new ArrayList();
            }
            List list = this.f357g;
            s5.h.c(list);
            list.add(_UrlKt.canonicalize$default(str, 0, 0, _UrlKt.QUERY_COMPONENT_ENCODE_SET, false, false, true, false, 91, null));
            List list2 = this.f357g;
            s5.h.c(list2);
            if (str2 != null) {
                str3 = _UrlKt.canonicalize$default(str2, 0, 0, _UrlKt.QUERY_COMPONENT_ENCODE_SET, false, false, true, false, 91, null);
            } else {
                str3 = null;
            }
            list2.add(str3);
            return this;
        }

        public final u c() {
            ArrayList arrayList;
            String str;
            String str2 = this.f351a;
            if (str2 != null) {
                String percentDecode$default = _UrlKt.percentDecode$default(this.f352b, 0, 0, false, 7, null);
                String percentDecode$default2 = _UrlKt.percentDecode$default(this.f353c, 0, 0, false, 7, null);
                String str3 = this.f354d;
                if (str3 != null) {
                    int d6 = d();
                    List list = this.f356f;
                    ArrayList arrayList2 = new ArrayList(kotlin.collections.m.t(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(_UrlKt.percentDecode$default((String) it.next(), 0, 0, false, 7, null));
                    }
                    List list2 = this.f357g;
                    String str4 = null;
                    if (list2 != null) {
                        List<String> list3 = list2;
                        ArrayList arrayList3 = new ArrayList(kotlin.collections.m.t(list3, 10));
                        for (String str5 : list3) {
                            if (str5 != null) {
                                str = _UrlKt.percentDecode$default(str5, 0, 0, true, 3, null);
                            } else {
                                str = null;
                            }
                            arrayList3.add(str);
                        }
                        arrayList = arrayList3;
                    } else {
                        arrayList = null;
                    }
                    String str6 = this.f358h;
                    if (str6 != null) {
                        str4 = _UrlKt.percentDecode$default(str6, 0, 0, false, 7, null);
                    }
                    return new u(str2, percentDecode$default, percentDecode$default2, str3, d6, arrayList2, arrayList, str4, toString(), null);
                }
                throw new IllegalStateException("host == null");
            }
            throw new IllegalStateException("scheme == null");
        }

        public final a e(String str) {
            List list;
            String canonicalize$default;
            if (str != null && (canonicalize$default = _UrlKt.canonicalize$default(str, 0, 0, _UrlKt.QUERY_ENCODE_SET, true, false, true, false, 83, null)) != null) {
                list = C(canonicalize$default);
            } else {
                list = null;
            }
            this.f357g = list;
            return this;
        }

        public final List f() {
            return this.f356f;
        }

        public final a g(String str) {
            s5.h.f(str, "host");
            String canonicalHost = _HostnamesCommonKt.toCanonicalHost(_UrlKt.percentDecode$default(str, 0, 0, false, 7, null));
            if (canonicalHost != null) {
                this.f354d = canonicalHost;
                return this;
            }
            throw new IllegalArgumentException("unexpected host: " + str);
        }

        public final a j(u uVar, String str) {
            int delimiterOffset;
            char c7;
            boolean z6;
            int i6;
            int i7;
            char c8;
            String str2 = str;
            s5.h.f(str2, "input");
            int indexOfFirstNonAsciiWhitespace$default = _UtilCommonKt.indexOfFirstNonAsciiWhitespace$default(str2, 0, 0, 3, null);
            int indexOfLastNonAsciiWhitespace$default = _UtilCommonKt.indexOfLastNonAsciiWhitespace$default(str2, indexOfFirstNonAsciiWhitespace$default, 0, 2, null);
            int t6 = t(str2, indexOfFirstNonAsciiWhitespace$default, indexOfLastNonAsciiWhitespace$default);
            boolean z7 = true;
            if (t6 != -1) {
                if (kotlin.text.l.z(str2, "https:", indexOfFirstNonAsciiWhitespace$default, true)) {
                    this.f351a = "https";
                    indexOfFirstNonAsciiWhitespace$default += 6;
                } else if (kotlin.text.l.z(str2, "http:", indexOfFirstNonAsciiWhitespace$default, true)) {
                    this.f351a = "http";
                    indexOfFirstNonAsciiWhitespace$default += 5;
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Expected URL scheme 'http' or 'https' but was '");
                    String substring = str2.substring(0, t6);
                    s5.h.e(substring, "substring(...)");
                    sb.append(substring);
                    sb.append('\'');
                    throw new IllegalArgumentException(sb.toString());
                }
            } else if (uVar != null) {
                this.f351a = uVar.q();
            } else {
                if (str2.length() > 6) {
                    str2 = kotlin.text.l.A0(str2, 6) + "...";
                }
                throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no scheme was found for " + str2);
            }
            int A = A(str2, indexOfFirstNonAsciiWhitespace$default, indexOfLastNonAsciiWhitespace$default);
            char c9 = '?';
            char c10 = '#';
            if (A < 2 && uVar != null && s5.h.a(uVar.q(), this.f351a)) {
                this.f352b = uVar.f();
                this.f353c = uVar.b();
                this.f354d = uVar.h();
                this.f355e = uVar.m();
                this.f356f.clear();
                this.f356f.addAll(uVar.d());
                if (indexOfFirstNonAsciiWhitespace$default == indexOfLastNonAsciiWhitespace$default || str2.charAt(indexOfFirstNonAsciiWhitespace$default) == '#') {
                    e(uVar.e());
                }
            } else {
                boolean z8 = false;
                boolean z9 = false;
                int i8 = indexOfFirstNonAsciiWhitespace$default + A;
                while (true) {
                    delimiterOffset = _UtilCommonKt.delimiterOffset(str2, "@/\\?#", i8, indexOfLastNonAsciiWhitespace$default);
                    if (delimiterOffset != indexOfLastNonAsciiWhitespace$default) {
                        c7 = str2.charAt(delimiterOffset);
                    } else {
                        c7 = 65535;
                    }
                    if (c7 == 65535 || c7 == c10 || c7 == '/' || c7 == '\\' || c7 == c9) {
                        break;
                    }
                    if (c7 == '@') {
                        if (!z8) {
                            int delimiterOffset2 = _UtilCommonKt.delimiterOffset(str2, ':', i8, delimiterOffset);
                            z6 = z7;
                            String canonicalize$default = _UrlKt.canonicalize$default(str2, i8, delimiterOffset2, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, 112, null);
                            if (z9) {
                                canonicalize$default = this.f352b + "%40" + canonicalize$default;
                            }
                            this.f352b = canonicalize$default;
                            if (delimiterOffset2 != delimiterOffset) {
                                i7 = delimiterOffset;
                                this.f353c = _UrlKt.canonicalize$default(str, delimiterOffset2 + 1, i7, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, 112, null);
                                z8 = z6;
                            } else {
                                i7 = delimiterOffset;
                            }
                            str2 = str;
                            i6 = i7;
                            z9 = z6;
                        } else {
                            z6 = z7;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(this.f353c);
                            sb2.append("%40");
                            str2 = str;
                            i6 = delimiterOffset;
                            sb2.append(_UrlKt.canonicalize$default(str2, i8, delimiterOffset, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, 112, null));
                            this.f353c = sb2.toString();
                        }
                        i8 = i6 + 1;
                        z7 = z6;
                        c10 = '#';
                        c9 = '?';
                    }
                }
                int o6 = o(str2, i8, delimiterOffset);
                int i9 = o6 + 1;
                if (i9 < delimiterOffset) {
                    this.f354d = _HostnamesCommonKt.toCanonicalHost(_UrlKt.percentDecode$default(str2, i8, o6, false, 4, null));
                    int k6 = k(str2, i9, delimiterOffset);
                    this.f355e = k6;
                    if (k6 == -1) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("Invalid URL port: \"");
                        String substring2 = str2.substring(i9, delimiterOffset);
                        s5.h.e(substring2, "substring(...)");
                        sb3.append(substring2);
                        sb3.append('\"');
                        throw new IllegalArgumentException(sb3.toString().toString());
                    }
                } else {
                    this.f354d = _HostnamesCommonKt.toCanonicalHost(_UrlKt.percentDecode$default(str2, i8, o6, false, 4, null));
                    b bVar = u.f341j;
                    String str3 = this.f351a;
                    s5.h.c(str3);
                    this.f355e = bVar.b(str3);
                }
                if (this.f354d != null) {
                    indexOfFirstNonAsciiWhitespace$default = delimiterOffset;
                } else {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("Invalid URL host: \"");
                    String substring3 = str2.substring(i8, o6);
                    s5.h.e(substring3, "substring(...)");
                    sb4.append(substring3);
                    sb4.append('\"');
                    throw new IllegalArgumentException(sb4.toString().toString());
                }
            }
            int delimiterOffset3 = _UtilCommonKt.delimiterOffset(str2, "?#", indexOfFirstNonAsciiWhitespace$default, indexOfLastNonAsciiWhitespace$default);
            r(str2, indexOfFirstNonAsciiWhitespace$default, delimiterOffset3);
            if (delimiterOffset3 < indexOfLastNonAsciiWhitespace$default && str2.charAt(delimiterOffset3) == '?') {
                c8 = '#';
                int delimiterOffset4 = _UtilCommonKt.delimiterOffset(str2, '#', delimiterOffset3, indexOfLastNonAsciiWhitespace$default);
                this.f357g = C(_UrlKt.canonicalize$default(str2, delimiterOffset3 + 1, delimiterOffset4, _UrlKt.QUERY_ENCODE_SET, true, false, true, false, 80, null));
                delimiterOffset3 = delimiterOffset4;
            } else {
                c8 = '#';
            }
            if (delimiterOffset3 < indexOfLastNonAsciiWhitespace$default && str2.charAt(delimiterOffset3) == c8) {
                this.f358h = _UrlKt.canonicalize$default(str2, delimiterOffset3 + 1, indexOfLastNonAsciiWhitespace$default, "", true, false, false, true, 48, null);
            }
            return this;
        }

        public final a l(String str) {
            s5.h.f(str, "password");
            this.f353c = _UrlKt.canonicalize$default(str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, 123, null);
            return this;
        }

        public final a n(int i6) {
            if (1 <= i6 && i6 < 65536) {
                this.f355e = i6;
                return this;
            }
            throw new IllegalArgumentException(("unexpected port: " + i6).toString());
        }

        public final a q() {
            String str;
            String str2;
            String str3 = this.f354d;
            String str4 = null;
            if (str3 != null) {
                str = new kotlin.text.j("[\"<>^`{|}]").c(str3, "");
            } else {
                str = null;
            }
            this.f354d = str;
            int size = this.f356f.size();
            for (int i6 = 0; i6 < size; i6++) {
                List list = this.f356f;
                list.set(i6, _UrlKt.canonicalize$default((String) list.get(i6), 0, 0, _UrlKt.PATH_SEGMENT_ENCODE_SET_URI, true, true, false, false, 99, null));
            }
            List list2 = this.f357g;
            if (list2 != null) {
                int size2 = list2.size();
                for (int i7 = 0; i7 < size2; i7++) {
                    String str5 = (String) list2.get(i7);
                    if (str5 != null) {
                        str2 = _UrlKt.canonicalize$default(str5, 0, 0, _UrlKt.QUERY_COMPONENT_ENCODE_SET_URI, true, true, true, false, 67, null);
                    } else {
                        str2 = null;
                    }
                    list2.set(i7, str2);
                }
            }
            String str6 = this.f358h;
            if (str6 != null) {
                str4 = _UrlKt.canonicalize$default(str6, 0, 0, _UrlKt.FRAGMENT_ENCODE_SET_URI, true, true, false, true, 35, null);
            }
            this.f358h = str4;
            return this;
        }

        public final a s(String str) {
            s5.h.f(str, "scheme");
            if (kotlin.text.l.r(str, "http", true)) {
                this.f351a = "http";
                return this;
            }
            if (kotlin.text.l.r(str, "https", true)) {
                this.f351a = "https";
                return this;
            }
            throw new IllegalArgumentException("unexpected scheme: " + str);
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x0083, code lost:
        
            if (r1 != r4.b(r3)) goto L29;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public String toString() {
            StringBuilder sb = new StringBuilder();
            String str = this.f351a;
            if (str != null) {
                sb.append(str);
                sb.append("://");
            } else {
                sb.append("//");
            }
            if (this.f352b.length() > 0 || this.f353c.length() > 0) {
                sb.append(this.f352b);
                if (this.f353c.length() > 0) {
                    sb.append(':');
                    sb.append(this.f353c);
                }
                sb.append('@');
            }
            String str2 = this.f354d;
            if (str2 != null) {
                s5.h.c(str2);
                if (kotlin.text.l.G(str2, ':', false, 2, null)) {
                    sb.append('[');
                    sb.append(this.f354d);
                    sb.append(']');
                } else {
                    sb.append(this.f354d);
                }
            }
            if (this.f355e != -1 || this.f351a != null) {
                int d6 = d();
                String str3 = this.f351a;
                if (str3 != null) {
                    b bVar = u.f341j;
                    s5.h.c(str3);
                }
                sb.append(':');
                sb.append(d6);
            }
            B(this.f356f, sb);
            if (this.f357g != null) {
                sb.append('?');
                b bVar2 = u.f341j;
                List list = this.f357g;
                s5.h.c(list);
                bVar2.e(list, sb);
            }
            if (this.f358h != null) {
                sb.append('#');
                sb.append(this.f358h);
            }
            return sb.toString();
        }

        public final void u(String str) {
            this.f358h = str;
        }

        public final void v(String str) {
            s5.h.f(str, "<set-?>");
            this.f353c = str;
        }

        public final void w(String str) {
            s5.h.f(str, "<set-?>");
            this.f352b = str;
        }

        public final void x(String str) {
            this.f354d = str;
        }

        public final void y(int i6) {
            this.f355e = i6;
        }

        public final void z(String str) {
            this.f351a = str;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b {
        public /* synthetic */ b(s5.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void e(List list, StringBuilder sb) {
            v5.a h6 = v5.d.h(v5.d.i(0, list.size()), 2);
            int a7 = h6.a();
            int b7 = h6.b();
            int c7 = h6.c();
            if ((c7 <= 0 || a7 > b7) && (c7 >= 0 || b7 > a7)) {
                return;
            }
            while (true) {
                String str = (String) list.get(a7);
                String str2 = (String) list.get(a7 + 1);
                if (a7 > 0) {
                    sb.append('&');
                }
                sb.append(str);
                if (str2 != null) {
                    sb.append('=');
                    sb.append(str2);
                }
                if (a7 != b7) {
                    a7 += c7;
                } else {
                    return;
                }
            }
        }

        public final int b(String str) {
            s5.h.f(str, "scheme");
            if (s5.h.a(str, "http")) {
                return 80;
            }
            if (s5.h.a(str, "https")) {
                return 443;
            }
            return -1;
        }

        public final u c(String str) {
            s5.h.f(str, "<this>");
            return new a().j(null, str).c();
        }

        public final u d(String str) {
            s5.h.f(str, "<this>");
            try {
                return c(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        private b() {
        }
    }

    public /* synthetic */ u(String str, String str2, String str3, String str4, int i6, List list, List list2, String str5, String str6, s5.f fVar) {
        this(str, str2, str3, str4, i6, list, list2, str5, str6);
    }

    public static final u g(String str) {
        return f341j.c(str);
    }

    public final String a() {
        if (this.f349h == null) {
            return null;
        }
        String substring = this.f350i.substring(kotlin.text.l.R(this.f350i, '#', 0, false, 6, null) + 1);
        s5.h.e(substring, "substring(...)");
        return substring;
    }

    public final String b() {
        if (this.f344c.length() == 0) {
            return "";
        }
        String substring = this.f350i.substring(kotlin.text.l.R(this.f350i, ':', this.f342a.length() + 3, false, 4, null) + 1, kotlin.text.l.R(this.f350i, '@', 0, false, 6, null));
        s5.h.e(substring, "substring(...)");
        return substring;
    }

    public final String c() {
        int R = kotlin.text.l.R(this.f350i, '/', this.f342a.length() + 3, false, 4, null);
        String str = this.f350i;
        String substring = this.f350i.substring(R, _UtilCommonKt.delimiterOffset(str, "?#", R, str.length()));
        s5.h.e(substring, "substring(...)");
        return substring;
    }

    public final List d() {
        int R = kotlin.text.l.R(this.f350i, '/', this.f342a.length() + 3, false, 4, null);
        String str = this.f350i;
        int delimiterOffset = _UtilCommonKt.delimiterOffset(str, "?#", R, str.length());
        ArrayList arrayList = new ArrayList();
        while (R < delimiterOffset) {
            int i6 = R + 1;
            int delimiterOffset2 = _UtilCommonKt.delimiterOffset(this.f350i, '/', i6, delimiterOffset);
            String substring = this.f350i.substring(i6, delimiterOffset2);
            s5.h.e(substring, "substring(...)");
            arrayList.add(substring);
            R = delimiterOffset2;
        }
        return arrayList;
    }

    public final String e() {
        if (this.f348g == null) {
            return null;
        }
        int R = kotlin.text.l.R(this.f350i, '?', 0, false, 6, null) + 1;
        String str = this.f350i;
        String substring = this.f350i.substring(R, _UtilCommonKt.delimiterOffset(str, '#', R, str.length()));
        s5.h.e(substring, "substring(...)");
        return substring;
    }

    public boolean equals(Object obj) {
        if ((obj instanceof u) && s5.h.a(((u) obj).f350i, this.f350i)) {
            return true;
        }
        return false;
    }

    public final String f() {
        if (this.f343b.length() == 0) {
            return "";
        }
        int length = this.f342a.length() + 3;
        String str = this.f350i;
        String substring = this.f350i.substring(length, _UtilCommonKt.delimiterOffset(str, ":@", length, str.length()));
        s5.h.e(substring, "substring(...)");
        return substring;
    }

    public final String h() {
        return this.f345d;
    }

    public int hashCode() {
        return this.f350i.hashCode();
    }

    public final boolean i() {
        return s5.h.a(this.f342a, "https");
    }

    public final a j() {
        int i6;
        a aVar = new a();
        aVar.z(this.f342a);
        aVar.w(f());
        aVar.v(b());
        aVar.x(this.f345d);
        if (this.f346e != f341j.b(this.f342a)) {
            i6 = this.f346e;
        } else {
            i6 = -1;
        }
        aVar.y(i6);
        aVar.f().clear();
        aVar.f().addAll(d());
        aVar.e(e());
        aVar.u(a());
        return aVar;
    }

    public final a k(String str) {
        s5.h.f(str, "link");
        try {
            return new a().j(this, str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public final List l() {
        return this.f347f;
    }

    public final int m() {
        return this.f346e;
    }

    public final String n() {
        if (this.f348g == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        f341j.e(this.f348g, sb);
        return sb.toString();
    }

    public final String o() {
        a k6 = k("/...");
        s5.h.c(k6);
        return k6.D("").l("").c().toString();
    }

    public final u p(String str) {
        s5.h.f(str, "link");
        a k6 = k(str);
        if (k6 != null) {
            return k6.c();
        }
        return null;
    }

    public final String q() {
        return this.f342a;
    }

    public final URI r() {
        String aVar = j().q().toString();
        try {
            return new URI(aVar);
        } catch (URISyntaxException e6) {
            try {
                URI create = URI.create(new kotlin.text.j("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").c(aVar, ""));
                s5.h.c(create);
                return create;
            } catch (Exception unused) {
                throw new RuntimeException(e6);
            }
        }
    }

    public final URL s() {
        try {
            return new URL(this.f350i);
        } catch (MalformedURLException e6) {
            throw new RuntimeException(e6);
        }
    }

    public String toString() {
        return this.f350i;
    }

    private u(String str, String str2, String str3, String str4, int i6, List list, List list2, String str5, String str6) {
        this.f342a = str;
        this.f343b = str2;
        this.f344c = str3;
        this.f345d = str4;
        this.f346e = i6;
        this.f347f = list;
        this.f348g = list2;
        this.f349h = str5;
        this.f350i = str6;
    }
}
