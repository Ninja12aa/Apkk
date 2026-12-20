package va;

import com.fasterxml.jackson.core.JsonFactory;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f35123a;

    /* renamed from: b, reason: collision with root package name */
    private final String f35124b;

    /* renamed from: c, reason: collision with root package name */
    private final String f35125c;

    /* renamed from: d, reason: collision with root package name */
    private final String f35126d;

    /* renamed from: e, reason: collision with root package name */
    private final String f35127e;

    /* renamed from: f, reason: collision with root package name */
    private final int f35128f;

    /* renamed from: g, reason: collision with root package name */
    private final List f35129g;

    /* renamed from: h, reason: collision with root package name */
    private final List f35130h;

    /* renamed from: i, reason: collision with root package name */
    private final String f35131i;

    /* renamed from: j, reason: collision with root package name */
    private final String f35132j;

    /* renamed from: l, reason: collision with root package name */
    public static final b f35122l = new b(null);

    /* renamed from: k, reason: collision with root package name */
    private static final char[] f35121k = {PolyshapeWriter.KEY_POINT, PolyshapeWriter.KEY_LINE, PolyshapeWriter.KEY_POLYGON, PolyshapeWriter.KEY_MULTIPOINT, PolyshapeWriter.KEY_CIRCLE, PolyshapeWriter.KEY_BOX, '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static final class a {

        /* renamed from: i, reason: collision with root package name */
        public static final C0308a f35133i = new C0308a(null);

        /* renamed from: a, reason: collision with root package name */
        private String f35134a;

        /* renamed from: d, reason: collision with root package name */
        private String f35137d;

        /* renamed from: f, reason: collision with root package name */
        private final List f35139f;

        /* renamed from: g, reason: collision with root package name */
        private List f35140g;

        /* renamed from: h, reason: collision with root package name */
        private String f35141h;

        /* renamed from: b, reason: collision with root package name */
        private String f35135b = "";

        /* renamed from: c, reason: collision with root package name */
        private String f35136c = "";

        /* renamed from: e, reason: collision with root package name */
        private int f35138e = -1;

        /* renamed from: va.v$a$a, reason: collision with other inner class name */
        public static final class C0308a {
            private C0308a() {
            }

            public /* synthetic */ C0308a(aa.g gVar) {
                this();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int e(String str, int i10, int i11) {
                try {
                    int parseInt = Integer.parseInt(b.b(v.f35122l, str, i10, i11, "", false, false, false, false, null, 248, null));
                    if (1 <= parseInt && 65535 >= parseInt) {
                        return parseInt;
                    }
                    return -1;
                } catch (NumberFormatException unused) {
                    return -1;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int f(String str, int i10, int i11) {
                while (i10 < i11) {
                    char charAt = str.charAt(i10);
                    if (charAt == ':') {
                        return i10;
                    }
                    if (charAt == '[') {
                        do {
                            i10++;
                            if (i10 < i11) {
                            }
                        } while (str.charAt(i10) != ']');
                    }
                    i10++;
                }
                return i11;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int g(String str, int i10, int i11) {
                if (i11 - i10 < 2) {
                    return -1;
                }
                char charAt = str.charAt(i10);
                if ((aa.k.h(charAt, 97) < 0 || aa.k.h(charAt, 122) > 0) && (aa.k.h(charAt, 65) < 0 || aa.k.h(charAt, 90) > 0)) {
                    return -1;
                }
                while (true) {
                    i10++;
                    if (i10 >= i11) {
                        return -1;
                    }
                    char charAt2 = str.charAt(i10);
                    if ('a' > charAt2 || 'z' < charAt2) {
                        if ('A' > charAt2 || 'Z' < charAt2) {
                            if ('0' > charAt2 || '9' < charAt2) {
                                if (charAt2 != '+' && charAt2 != '-' && charAt2 != '.') {
                                    if (charAt2 == ':') {
                                        return i10;
                                    }
                                    return -1;
                                }
                            }
                        }
                    }
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int h(String str, int i10, int i11) {
                int i12 = 0;
                while (i10 < i11) {
                    char charAt = str.charAt(i10);
                    if (charAt != '\\' && charAt != '/') {
                        break;
                    }
                    i12++;
                    i10++;
                }
                return i12;
            }
        }

        public a() {
            ArrayList arrayList = new ArrayList();
            this.f35139f = arrayList;
            arrayList.add("");
        }

        private final int b() {
            int i10 = this.f35138e;
            if (i10 != -1) {
                return i10;
            }
            b bVar = v.f35122l;
            String str = this.f35134a;
            aa.k.c(str);
            return bVar.c(str);
        }

        private final boolean f(String str) {
            return aa.k.a(str, ".") || ha.q.n(str, "%2e", true);
        }

        private final boolean g(String str) {
            return aa.k.a(str, "..") || ha.q.n(str, "%2e.", true) || ha.q.n(str, ".%2e", true) || ha.q.n(str, "%2e%2e", true);
        }

        private final void j() {
            if (((String) this.f35139f.remove(r0.size() - 1)).length() != 0 || !(!this.f35139f.isEmpty())) {
                this.f35139f.add("");
            } else {
                this.f35139f.set(r0.size() - 1, "");
            }
        }

        private final void l(String str, int i10, int i11, boolean z10, boolean z11) {
            String b10 = b.b(v.f35122l, str, i10, i11, " \"<>^`{}|/\\?#", z11, false, false, false, null, 240, null);
            if (f(b10)) {
                return;
            }
            if (g(b10)) {
                j();
                return;
            }
            if (((CharSequence) this.f35139f.get(r2.size() - 1)).length() == 0) {
                this.f35139f.set(r2.size() - 1, b10);
            } else {
                this.f35139f.add(b10);
            }
            if (z10) {
                this.f35139f.add("");
            }
        }

        private final void n(String str, int i10, int i11) {
            if (i10 == i11) {
                return;
            }
            char charAt = str.charAt(i10);
            if (charAt == '/' || charAt == '\\') {
                this.f35139f.clear();
                this.f35139f.add("");
                i10++;
            } else {
                List list = this.f35139f;
                list.set(list.size() - 1, "");
            }
            while (true) {
                int i12 = i10;
                if (i12 >= i11) {
                    return;
                }
                i10 = wa.c.n(str, "/\\", i12, i11);
                boolean z10 = i10 < i11;
                l(str, i12, i10, z10, true);
                if (z10) {
                    i10++;
                }
            }
        }

        public final v a() {
            ArrayList arrayList;
            String str = this.f35134a;
            if (str == null) {
                throw new IllegalStateException("scheme == null");
            }
            b bVar = v.f35122l;
            String h10 = b.h(bVar, this.f35135b, 0, 0, false, 7, null);
            String h11 = b.h(bVar, this.f35136c, 0, 0, false, 7, null);
            String str2 = this.f35137d;
            if (str2 == null) {
                throw new IllegalStateException("host == null");
            }
            int b10 = b();
            List list = this.f35139f;
            ArrayList arrayList2 = new ArrayList(o9.p.p(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(b.h(v.f35122l, (String) it.next(), 0, 0, false, 7, null));
            }
            List list2 = this.f35140g;
            if (list2 != null) {
                List<String> list3 = list2;
                arrayList = new ArrayList(o9.p.p(list3, 10));
                for (String str3 : list3) {
                    arrayList.add(str3 != null ? b.h(v.f35122l, str3, 0, 0, true, 3, null) : null);
                }
            } else {
                arrayList = null;
            }
            String str4 = this.f35141h;
            return new v(str, h10, h11, str2, b10, arrayList2, arrayList, str4 != null ? b.h(v.f35122l, str4, 0, 0, false, 7, null) : null, toString());
        }

        public final a c(String str) {
            List list;
            if (str != null) {
                b bVar = v.f35122l;
                String b10 = b.b(bVar, str, 0, 0, " \"'<>#", true, false, true, false, null, 211, null);
                if (b10 != null) {
                    list = bVar.j(b10);
                    this.f35140g = list;
                    return this;
                }
            }
            list = null;
            this.f35140g = list;
            return this;
        }

        public final List d() {
            return this.f35139f;
        }

        public final a e(String str) {
            aa.k.f(str, "host");
            String e10 = wa.a.e(b.h(v.f35122l, str, 0, 0, false, 7, null));
            if (e10 != null) {
                this.f35137d = e10;
                return this;
            }
            throw new IllegalArgumentException("unexpected host: " + str);
        }

        public final a h(v vVar, String str) {
            int n10;
            int i10;
            int i11;
            String str2;
            int i12;
            String str3;
            int i13;
            boolean z10;
            boolean z11;
            aa.k.f(str, "input");
            int x10 = wa.c.x(str, 0, 0, 3, null);
            int z12 = wa.c.z(str, x10, 0, 2, null);
            C0308a c0308a = f35133i;
            int g10 = c0308a.g(str, x10, z12);
            String str4 = "(this as java.lang.Strin…ing(startIndex, endIndex)";
            char c10 = 65535;
            if (g10 != -1) {
                if (ha.q.y(str, "https:", x10, true)) {
                    this.f35134a = "https";
                    x10 += 6;
                } else {
                    if (!ha.q.y(str, "http:", x10, true)) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Expected URL scheme 'http' or 'https' but was '");
                        String substring = str.substring(0, g10);
                        aa.k.e(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        sb2.append(substring);
                        sb2.append("'");
                        throw new IllegalArgumentException(sb2.toString());
                    }
                    this.f35134a = "http";
                    x10 += 5;
                }
            } else {
                if (vVar == null) {
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no colon was found");
                }
                this.f35134a = vVar.q();
            }
            int h10 = c0308a.h(str, x10, z12);
            char c11 = '?';
            char c12 = '#';
            if (h10 >= 2 || vVar == null || (!aa.k.a(vVar.q(), this.f35134a))) {
                int i14 = x10 + h10;
                boolean z13 = false;
                boolean z14 = false;
                while (true) {
                    n10 = wa.c.n(str, "@/\\?#", i14, z12);
                    char charAt = n10 != z12 ? str.charAt(n10) : (char) 65535;
                    if (charAt == c10 || charAt == c12 || charAt == '/' || charAt == '\\' || charAt == c11) {
                        break;
                    }
                    if (charAt != '@') {
                        str3 = str4;
                        i12 = z12;
                    } else {
                        if (z13) {
                            i12 = z12;
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(this.f35136c);
                            sb3.append("%40");
                            str3 = str4;
                            i13 = n10;
                            sb3.append(b.b(v.f35122l, str, i14, n10, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null));
                            this.f35136c = sb3.toString();
                            z10 = z14;
                        } else {
                            int m10 = wa.c.m(str, ':', i14, n10);
                            b bVar = v.f35122l;
                            i12 = z12;
                            String str5 = str4;
                            String b10 = b.b(bVar, str, i14, m10, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                            if (z14) {
                                b10 = this.f35135b + "%40" + b10;
                            }
                            this.f35135b = b10;
                            if (m10 != n10) {
                                this.f35136c = b.b(bVar, str, m10 + 1, n10, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                                z11 = true;
                            } else {
                                z11 = z13;
                            }
                            z13 = z11;
                            str3 = str5;
                            z10 = true;
                            i13 = n10;
                        }
                        i14 = i13 + 1;
                        z14 = z10;
                    }
                    str4 = str3;
                    z12 = i12;
                    c12 = '#';
                    c11 = '?';
                    c10 = 65535;
                }
                String str6 = str4;
                i10 = z12;
                C0308a c0308a2 = f35133i;
                int f10 = c0308a2.f(str, i14, n10);
                int i15 = f10 + 1;
                if (i15 < n10) {
                    i11 = i14;
                    this.f35137d = wa.a.e(b.h(v.f35122l, str, i14, f10, false, 4, null));
                    int e10 = c0308a2.e(str, i15, n10);
                    this.f35138e = e10;
                    if (!(e10 != -1)) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append("Invalid URL port: \"");
                        String substring2 = str.substring(i15, n10);
                        aa.k.e(substring2, str6);
                        sb4.append(substring2);
                        sb4.append(JsonFactory.DEFAULT_QUOTE_CHAR);
                        throw new IllegalArgumentException(sb4.toString().toString());
                    }
                    str2 = str6;
                } else {
                    i11 = i14;
                    str2 = str6;
                    b bVar2 = v.f35122l;
                    this.f35137d = wa.a.e(b.h(bVar2, str, i11, f10, false, 4, null));
                    String str7 = this.f35134a;
                    aa.k.c(str7);
                    this.f35138e = bVar2.c(str7);
                }
                if (!(this.f35137d != null)) {
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append("Invalid URL host: \"");
                    String substring3 = str.substring(i11, f10);
                    aa.k.e(substring3, str2);
                    sb5.append(substring3);
                    sb5.append(JsonFactory.DEFAULT_QUOTE_CHAR);
                    throw new IllegalArgumentException(sb5.toString().toString());
                }
                x10 = n10;
            } else {
                this.f35135b = vVar.g();
                this.f35136c = vVar.c();
                this.f35137d = vVar.h();
                this.f35138e = vVar.m();
                this.f35139f.clear();
                this.f35139f.addAll(vVar.e());
                if (x10 == z12 || str.charAt(x10) == '#') {
                    c(vVar.f());
                }
                i10 = z12;
            }
            int i16 = i10;
            int n11 = wa.c.n(str, "?#", x10, i16);
            n(str, x10, n11);
            if (n11 < i16 && str.charAt(n11) == '?') {
                int m11 = wa.c.m(str, '#', n11, i16);
                b bVar3 = v.f35122l;
                this.f35140g = bVar3.j(b.b(bVar3, str, n11 + 1, m11, " \"'<>#", true, false, true, false, null, 208, null));
                n11 = m11;
            }
            if (n11 < i16 && str.charAt(n11) == '#') {
                this.f35141h = b.b(v.f35122l, str, n11 + 1, i16, "", true, false, false, true, null, 176, null);
            }
            return this;
        }

        public final a i(String str) {
            aa.k.f(str, "password");
            this.f35136c = b.b(v.f35122l, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
            return this;
        }

        public final a k(int i10) {
            if (1 <= i10 && 65535 >= i10) {
                this.f35138e = i10;
                return this;
            }
            throw new IllegalArgumentException(("unexpected port: " + i10).toString());
        }

        public final a m() {
            String str = this.f35137d;
            this.f35137d = str != null ? new ha.f("[\"<>^`{|}]").b(str, "") : null;
            int size = this.f35139f.size();
            for (int i10 = 0; i10 < size; i10++) {
                List list = this.f35139f;
                list.set(i10, b.b(v.f35122l, (String) list.get(i10), 0, 0, "[]", true, true, false, false, null, 227, null));
            }
            List list2 = this.f35140g;
            if (list2 != null) {
                int size2 = list2.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    String str2 = (String) list2.get(i11);
                    list2.set(i11, str2 != null ? b.b(v.f35122l, str2, 0, 0, "\\^`{|}", true, true, true, false, null, 195, null) : null);
                }
            }
            String str3 = this.f35141h;
            this.f35141h = str3 != null ? b.b(v.f35122l, str3, 0, 0, " \"#<>\\^`{|}", true, true, false, true, null, 163, null) : null;
            return this;
        }

        public final a o(String str) {
            aa.k.f(str, "scheme");
            String str2 = "http";
            if (!ha.q.n(str, "http", true)) {
                str2 = "https";
                if (!ha.q.n(str, "https", true)) {
                    throw new IllegalArgumentException("unexpected scheme: " + str);
                }
            }
            this.f35134a = str2;
            return this;
        }

        public final void p(String str) {
            this.f35141h = str;
        }

        public final void q(String str) {
            aa.k.f(str, "<set-?>");
            this.f35136c = str;
        }

        public final void r(String str) {
            aa.k.f(str, "<set-?>");
            this.f35135b = str;
        }

        public final void s(String str) {
            this.f35137d = str;
        }

        public final void t(int i10) {
            this.f35138e = i10;
        }

        /* JADX WARN: Code restructure failed: missing block: B:31:0x0081, code lost:
        
            if (r1 != r4.c(r3)) goto L30;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public String toString() {
            String str;
            boolean F;
            StringBuilder sb2 = new StringBuilder();
            String str2 = this.f35134a;
            if (str2 != null) {
                sb2.append(str2);
                str = "://";
            } else {
                str = "//";
            }
            sb2.append(str);
            if (this.f35135b.length() > 0 || this.f35136c.length() > 0) {
                sb2.append(this.f35135b);
                if (this.f35136c.length() > 0) {
                    sb2.append(':');
                    sb2.append(this.f35136c);
                }
                sb2.append('@');
            }
            String str3 = this.f35137d;
            if (str3 != null) {
                aa.k.c(str3);
                F = ha.r.F(str3, ':', false, 2, null);
                if (F) {
                    sb2.append('[');
                    sb2.append(this.f35137d);
                    sb2.append(']');
                } else {
                    sb2.append(this.f35137d);
                }
            }
            if (this.f35138e != -1 || this.f35134a != null) {
                int b10 = b();
                String str4 = this.f35134a;
                if (str4 != null) {
                    b bVar = v.f35122l;
                    aa.k.c(str4);
                }
                sb2.append(':');
                sb2.append(b10);
            }
            b bVar2 = v.f35122l;
            bVar2.i(this.f35139f, sb2);
            if (this.f35140g != null) {
                sb2.append('?');
                List list = this.f35140g;
                aa.k.c(list);
                bVar2.k(list, sb2);
            }
            if (this.f35141h != null) {
                sb2.append('#');
                sb2.append(this.f35141h);
            }
            String sb3 = sb2.toString();
            aa.k.e(sb3, "StringBuilder().apply(builderAction).toString()");
            return sb3;
        }

        public final void u(String str) {
            this.f35134a = str;
        }

        public final a v(String str) {
            aa.k.f(str, "username");
            this.f35135b = b.b(v.f35122l, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
            return this;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(aa.g gVar) {
            this();
        }

        public static /* synthetic */ String b(b bVar, String str, int i10, int i11, String str2, boolean z10, boolean z11, boolean z12, boolean z13, Charset charset, int i12, Object obj) {
            return bVar.a(str, (i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? str.length() : i11, str2, (i12 & 8) != 0 ? false : z10, (i12 & 16) != 0 ? false : z11, (i12 & 32) != 0 ? false : z12, (i12 & 64) != 0 ? false : z13, (i12 & 128) != 0 ? null : charset);
        }

        private final boolean e(String str, int i10, int i11) {
            int i12 = i10 + 2;
            return i12 < i11 && str.charAt(i10) == '%' && wa.c.E(str.charAt(i10 + 1)) != -1 && wa.c.E(str.charAt(i12)) != -1;
        }

        public static /* synthetic */ String h(b bVar, String str, int i10, int i11, boolean z10, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i10 = 0;
            }
            if ((i12 & 2) != 0) {
                i11 = str.length();
            }
            if ((i12 & 4) != 0) {
                z10 = false;
            }
            return bVar.g(str, i10, i11, z10);
        }

        /* JADX WARN: Code restructure failed: missing block: B:37:0x0067, code lost:
        
            if (e(r16, r5, r18) == false) goto L44;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final void l(kb.f fVar, String str, int i10, int i11, String str2, boolean z10, boolean z11, boolean z12, boolean z13, Charset charset) {
            boolean F;
            int i12 = i10;
            kb.f fVar2 = null;
            while (i12 < i11) {
                if (str == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                int codePointAt = str.codePointAt(i12);
                if (!z10 || (codePointAt != 9 && codePointAt != 10 && codePointAt != 12 && codePointAt != 13)) {
                    if (codePointAt == 43 && z12) {
                        fVar.g0(z10 ? "+" : "%2B");
                    } else {
                        if (codePointAt >= 32 && codePointAt != 127 && (codePointAt < 128 || z13)) {
                            F = ha.r.F(str2, (char) codePointAt, false, 2, null);
                            if (!F) {
                                if (codePointAt == 37) {
                                    if (z10) {
                                        if (z11) {
                                        }
                                    }
                                }
                                fVar.E0(codePointAt);
                                i12 += Character.charCount(codePointAt);
                            }
                        }
                        if (fVar2 == null) {
                            fVar2 = new kb.f();
                        }
                        if (charset == null || aa.k.a(charset, StandardCharsets.UTF_8)) {
                            fVar2.E0(codePointAt);
                        } else {
                            fVar2.z0(str, i12, Character.charCount(codePointAt) + i12, charset);
                        }
                        while (!fVar2.K()) {
                            byte readByte = fVar2.readByte();
                            int i13 = readByte & UnsignedBytes.MAX_VALUE;
                            fVar.writeByte(37);
                            fVar.writeByte(v.f35121k[(i13 >> 4) & 15]);
                            fVar.writeByte(v.f35121k[readByte & Ascii.SI]);
                        }
                        i12 += Character.charCount(codePointAt);
                    }
                }
                i12 += Character.charCount(codePointAt);
            }
        }

        private final void m(kb.f fVar, String str, int i10, int i11, boolean z10) {
            int i12;
            while (i10 < i11) {
                if (str == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                int codePointAt = str.codePointAt(i10);
                if (codePointAt != 37 || (i12 = i10 + 2) >= i11) {
                    if (codePointAt == 43 && z10) {
                        fVar.writeByte(32);
                        i10++;
                    }
                    fVar.E0(codePointAt);
                    i10 += Character.charCount(codePointAt);
                } else {
                    int E = wa.c.E(str.charAt(i10 + 1));
                    int E2 = wa.c.E(str.charAt(i12));
                    if (E != -1 && E2 != -1) {
                        fVar.writeByte((E << 4) + E2);
                        i10 = Character.charCount(codePointAt) + i12;
                    }
                    fVar.E0(codePointAt);
                    i10 += Character.charCount(codePointAt);
                }
            }
        }

        public final String a(String str, int i10, int i11, String str2, boolean z10, boolean z11, boolean z12, boolean z13, Charset charset) {
            boolean F;
            aa.k.f(str, "$this$canonicalize");
            aa.k.f(str2, "encodeSet");
            int i12 = i10;
            while (i12 < i11) {
                int codePointAt = str.codePointAt(i12);
                if (codePointAt >= 32 && codePointAt != 127 && (codePointAt < 128 || z13)) {
                    F = ha.r.F(str2, (char) codePointAt, false, 2, null);
                    if (!F) {
                        if (codePointAt == 37) {
                            if (z10) {
                                if (z11) {
                                    if (!e(str, i12, i11)) {
                                        kb.f fVar = new kb.f();
                                        fVar.o0(str, i10, i12);
                                        l(fVar, str, i12, i11, str2, z10, z11, z12, z13, charset);
                                        return fVar.F();
                                    }
                                    if (codePointAt != 43 && z12) {
                                        kb.f fVar2 = new kb.f();
                                        fVar2.o0(str, i10, i12);
                                        l(fVar2, str, i12, i11, str2, z10, z11, z12, z13, charset);
                                        return fVar2.F();
                                    }
                                    i12 += Character.charCount(codePointAt);
                                }
                            }
                        }
                        if (codePointAt != 43) {
                        }
                        i12 += Character.charCount(codePointAt);
                    }
                }
                kb.f fVar22 = new kb.f();
                fVar22.o0(str, i10, i12);
                l(fVar22, str, i12, i11, str2, z10, z11, z12, z13, charset);
                return fVar22.F();
            }
            String substring = str.substring(i10, i11);
            aa.k.e(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }

        public final int c(String str) {
            aa.k.f(str, "scheme");
            int hashCode = str.hashCode();
            if (hashCode != 3213448) {
                if (hashCode == 99617003 && str.equals("https")) {
                    return 443;
                }
            } else if (str.equals("http")) {
                return 80;
            }
            return -1;
        }

        public final v d(String str) {
            aa.k.f(str, "$this$toHttpUrl");
            return new a().h(null, str).a();
        }

        public final v f(String str) {
            aa.k.f(str, "$this$toHttpUrlOrNull");
            try {
                return d(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        public final String g(String str, int i10, int i11, boolean z10) {
            aa.k.f(str, "$this$percentDecode");
            for (int i12 = i10; i12 < i11; i12++) {
                char charAt = str.charAt(i12);
                if (charAt == '%' || (charAt == '+' && z10)) {
                    kb.f fVar = new kb.f();
                    fVar.o0(str, i10, i12);
                    m(fVar, str, i12, i11, z10);
                    return fVar.F();
                }
            }
            String substring = str.substring(i10, i11);
            aa.k.e(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }

        public final void i(List list, StringBuilder sb2) {
            aa.k.f(list, "$this$toPathString");
            aa.k.f(sb2, "out");
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                sb2.append('/');
                sb2.append((String) list.get(i10));
            }
        }

        public final List j(String str) {
            String str2;
            aa.k.f(str, "$this$toQueryNamesAndValues");
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            while (i10 <= str.length()) {
                int Q = ha.r.Q(str, '&', i10, false, 4, null);
                if (Q == -1) {
                    Q = str.length();
                }
                int i11 = Q;
                int Q2 = ha.r.Q(str, '=', i10, false, 4, null);
                if (Q2 == -1 || Q2 > i11) {
                    String substring = str.substring(i10, i11);
                    aa.k.e(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    arrayList.add(substring);
                    str2 = null;
                } else {
                    String substring2 = str.substring(i10, Q2);
                    aa.k.e(substring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    arrayList.add(substring2);
                    str2 = str.substring(Q2 + 1, i11);
                    aa.k.e(str2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                }
                arrayList.add(str2);
                i10 = i11 + 1;
            }
            return arrayList;
        }

        public final void k(List list, StringBuilder sb2) {
            ea.d i10;
            ea.b h10;
            aa.k.f(list, "$this$toQueryString");
            aa.k.f(sb2, "out");
            i10 = ea.g.i(0, list.size());
            h10 = ea.g.h(i10, 2);
            int o10 = h10.o();
            int q10 = h10.q();
            int s10 = h10.s();
            if (s10 >= 0) {
                if (o10 > q10) {
                    return;
                }
            } else if (o10 < q10) {
                return;
            }
            while (true) {
                String str = (String) list.get(o10);
                String str2 = (String) list.get(o10 + 1);
                if (o10 > 0) {
                    sb2.append('&');
                }
                sb2.append(str);
                if (str2 != null) {
                    sb2.append('=');
                    sb2.append(str2);
                }
                if (o10 == q10) {
                    return;
                } else {
                    o10 += s10;
                }
            }
        }
    }

    public v(String str, String str2, String str3, String str4, int i10, List list, List list2, String str5, String str6) {
        aa.k.f(str, "scheme");
        aa.k.f(str2, "username");
        aa.k.f(str3, "password");
        aa.k.f(str4, "host");
        aa.k.f(list, "pathSegments");
        aa.k.f(str6, ImagesContract.URL);
        this.f35124b = str;
        this.f35125c = str2;
        this.f35126d = str3;
        this.f35127e = str4;
        this.f35128f = i10;
        this.f35129g = list;
        this.f35130h = list2;
        this.f35131i = str5;
        this.f35132j = str6;
        this.f35123a = aa.k.a(str, "https");
    }

    public static final v l(String str) {
        return f35122l.f(str);
    }

    public final String b() {
        if (this.f35131i == null) {
            return null;
        }
        int Q = ha.r.Q(this.f35132j, '#', 0, false, 6, null) + 1;
        String str = this.f35132j;
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String substring = str.substring(Q);
        aa.k.e(substring, "(this as java.lang.String).substring(startIndex)");
        return substring;
    }

    public final String c() {
        if (this.f35126d.length() == 0) {
            return "";
        }
        int Q = ha.r.Q(this.f35132j, ':', this.f35124b.length() + 3, false, 4, null) + 1;
        int Q2 = ha.r.Q(this.f35132j, '@', 0, false, 6, null);
        String str = this.f35132j;
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String substring = str.substring(Q, Q2);
        aa.k.e(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    public final String d() {
        int Q = ha.r.Q(this.f35132j, '/', this.f35124b.length() + 3, false, 4, null);
        String str = this.f35132j;
        int n10 = wa.c.n(str, "?#", Q, str.length());
        String str2 = this.f35132j;
        if (str2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String substring = str2.substring(Q, n10);
        aa.k.e(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    public final List e() {
        int Q = ha.r.Q(this.f35132j, '/', this.f35124b.length() + 3, false, 4, null);
        String str = this.f35132j;
        int n10 = wa.c.n(str, "?#", Q, str.length());
        ArrayList arrayList = new ArrayList();
        while (Q < n10) {
            int i10 = Q + 1;
            int m10 = wa.c.m(this.f35132j, '/', i10, n10);
            String str2 = this.f35132j;
            if (str2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String substring = str2.substring(i10, m10);
            aa.k.e(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            arrayList.add(substring);
            Q = m10;
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        return (obj instanceof v) && aa.k.a(((v) obj).f35132j, this.f35132j);
    }

    public final String f() {
        if (this.f35130h == null) {
            return null;
        }
        int Q = ha.r.Q(this.f35132j, '?', 0, false, 6, null) + 1;
        String str = this.f35132j;
        int m10 = wa.c.m(str, '#', Q, str.length());
        String str2 = this.f35132j;
        if (str2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String substring = str2.substring(Q, m10);
        aa.k.e(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    public final String g() {
        if (this.f35125c.length() == 0) {
            return "";
        }
        int length = this.f35124b.length() + 3;
        String str = this.f35132j;
        int n10 = wa.c.n(str, ":@", length, str.length());
        String str2 = this.f35132j;
        if (str2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String substring = str2.substring(length, n10);
        aa.k.e(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    public final String h() {
        return this.f35127e;
    }

    public int hashCode() {
        return this.f35132j.hashCode();
    }

    public final boolean i() {
        return this.f35123a;
    }

    public final a j() {
        a aVar = new a();
        aVar.u(this.f35124b);
        aVar.r(g());
        aVar.q(c());
        aVar.s(this.f35127e);
        aVar.t(this.f35128f != f35122l.c(this.f35124b) ? this.f35128f : -1);
        aVar.d().clear();
        aVar.d().addAll(e());
        aVar.c(f());
        aVar.p(b());
        return aVar;
    }

    public final a k(String str) {
        aa.k.f(str, "link");
        try {
            return new a().h(this, str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public final int m() {
        return this.f35128f;
    }

    public final String n() {
        if (this.f35130h == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        f35122l.k(this.f35130h, sb2);
        return sb2.toString();
    }

    public final String o() {
        a k10 = k("/...");
        aa.k.c(k10);
        return k10.v("").i("").a().toString();
    }

    public final v p(String str) {
        aa.k.f(str, "link");
        a k10 = k(str);
        if (k10 != null) {
            return k10.a();
        }
        return null;
    }

    public final String q() {
        return this.f35124b;
    }

    public final URI r() {
        String aVar = j().m().toString();
        try {
            return new URI(aVar);
        } catch (URISyntaxException e10) {
            try {
                URI create = URI.create(new ha.f("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").b(aVar, ""));
                aa.k.e(create, "try {\n        val stripp…e) // Unexpected!\n      }");
                return create;
            } catch (Exception unused) {
                throw new RuntimeException(e10);
            }
        }
    }

    public final URL s() {
        try {
            return new URL(this.f35132j);
        } catch (MalformedURLException e10) {
            throw new RuntimeException(e10);
        }
    }

    public String toString() {
        return this.f35132j;
    }
}
