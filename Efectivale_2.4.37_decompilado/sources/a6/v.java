package a6;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.text.MatchResult;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class v {

    /* renamed from: e, reason: collision with root package name */
    public static final a f359e = new a(null);

    /* renamed from: f, reason: collision with root package name */
    private static final kotlin.text.j f360f = new kotlin.text.j("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* renamed from: g, reason: collision with root package name */
    private static final kotlin.text.j f361g = new kotlin.text.j(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* renamed from: a, reason: collision with root package name */
    private final String f362a;

    /* renamed from: b, reason: collision with root package name */
    private final String f363b;

    /* renamed from: c, reason: collision with root package name */
    private final String f364c;

    /* renamed from: d, reason: collision with root package name */
    private final String[] f365d;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {
        public /* synthetic */ a(s5.f fVar) {
            this();
        }

        public final v a(String str) {
            String str2;
            String str3;
            s5.h.f(str, "<this>");
            MatchResult a7 = v.f360f.a(str, 0);
            if (a7 != null) {
                String str4 = (String) a7.a().get(1);
                Locale locale = Locale.ROOT;
                String lowerCase = str4.toLowerCase(locale);
                s5.h.e(lowerCase, "toLowerCase(...)");
                String lowerCase2 = ((String) a7.a().get(2)).toLowerCase(locale);
                s5.h.e(lowerCase2, "toLowerCase(...)");
                ArrayList arrayList = new ArrayList();
                int b7 = a7.c().b();
                while (true) {
                    int i6 = b7 + 1;
                    if (i6 < str.length()) {
                        MatchResult a8 = v.f361g.a(str, i6);
                        if (a8 != null) {
                            kotlin.text.g gVar = a8.b().get(1);
                            if (gVar != null) {
                                str2 = gVar.a();
                            } else {
                                str2 = null;
                            }
                            if (str2 == null) {
                                b7 = a8.c().b();
                            } else {
                                kotlin.text.g gVar2 = a8.b().get(2);
                                if (gVar2 != null) {
                                    str3 = gVar2.a();
                                } else {
                                    str3 = null;
                                }
                                if (str3 == null) {
                                    kotlin.text.g gVar3 = a8.b().get(3);
                                    s5.h.c(gVar3);
                                    str3 = gVar3.a();
                                } else if (kotlin.text.l.s0(str3, '\'', false, 2, null) && kotlin.text.l.K(str3, '\'', false, 2, null) && str3.length() > 2) {
                                    str3 = str3.substring(1, str3.length() - 1);
                                    s5.h.e(str3, "substring(...)");
                                }
                                arrayList.add(str2);
                                arrayList.add(str3);
                                b7 = a8.c().b();
                            }
                        } else {
                            StringBuilder sb = new StringBuilder();
                            sb.append("Parameter is not formatted correctly: \"");
                            String substring = str.substring(i6);
                            s5.h.e(substring, "substring(...)");
                            sb.append(substring);
                            sb.append("\" for: \"");
                            sb.append(str);
                            sb.append('\"');
                            throw new IllegalArgumentException(sb.toString().toString());
                        }
                    } else {
                        return new v(str, lowerCase, lowerCase2, (String[]) arrayList.toArray(new String[0]));
                    }
                }
            } else {
                throw new IllegalArgumentException("No subtype found for: \"" + str + '\"');
            }
        }

        public final v b(String str) {
            s5.h.f(str, "<this>");
            try {
                return a(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        private a() {
        }
    }

    public v(String str, String str2, String str3, String[] strArr) {
        s5.h.f(str, "mediaType");
        s5.h.f(str2, "type");
        s5.h.f(str3, "subtype");
        s5.h.f(strArr, "parameterNamesAndValues");
        this.f362a = str;
        this.f363b = str2;
        this.f364c = str3;
        this.f365d = strArr;
    }

    public static /* synthetic */ Charset d(v vVar, Charset charset, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            charset = null;
        }
        return vVar.c(charset);
    }

    public static final v e(String str) {
        return f359e.a(str);
    }

    public final Charset c(Charset charset) {
        String f6 = f("charset");
        if (f6 == null) {
            return charset;
        }
        try {
            return Charset.forName(f6);
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }

    public boolean equals(Object obj) {
        if ((obj instanceof v) && s5.h.a(((v) obj).f362a, this.f362a)) {
            return true;
        }
        return false;
    }

    public final String f(String str) {
        s5.h.f(str, "name");
        int i6 = 0;
        int b7 = m5.c.b(0, this.f365d.length - 1, 2);
        if (b7 >= 0) {
            while (!kotlin.text.l.r(this.f365d[i6], str, true)) {
                if (i6 != b7) {
                    i6 += 2;
                } else {
                    return null;
                }
            }
            return this.f365d[i6 + 1];
        }
        return null;
    }

    public final String g() {
        return this.f363b;
    }

    public int hashCode() {
        return this.f362a.hashCode();
    }

    public String toString() {
        return this.f362a;
    }
}
