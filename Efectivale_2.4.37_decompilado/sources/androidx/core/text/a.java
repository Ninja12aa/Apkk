package androidx.core.text;

import android.text.SpannableStringBuilder;
import java.util.Locale;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    static final TextDirectionHeuristicCompat f2864d;

    /* renamed from: e, reason: collision with root package name */
    private static final String f2865e;

    /* renamed from: f, reason: collision with root package name */
    private static final String f2866f;

    /* renamed from: g, reason: collision with root package name */
    static final a f2867g;

    /* renamed from: h, reason: collision with root package name */
    static final a f2868h;

    /* renamed from: a, reason: collision with root package name */
    private final boolean f2869a;

    /* renamed from: b, reason: collision with root package name */
    private final int f2870b;

    /* renamed from: c, reason: collision with root package name */
    private final TextDirectionHeuristicCompat f2871c;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: androidx.core.text.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0026a {

        /* renamed from: a, reason: collision with root package name */
        private boolean f2872a;

        /* renamed from: b, reason: collision with root package name */
        private int f2873b;

        /* renamed from: c, reason: collision with root package name */
        private TextDirectionHeuristicCompat f2874c;

        public C0026a() {
            c(a.e(Locale.getDefault()));
        }

        private static a b(boolean z6) {
            if (z6) {
                return a.f2868h;
            }
            return a.f2867g;
        }

        private void c(boolean z6) {
            this.f2872a = z6;
            this.f2874c = a.f2864d;
            this.f2873b = 2;
        }

        public a a() {
            if (this.f2873b == 2 && this.f2874c == a.f2864d) {
                return b(this.f2872a);
            }
            return new a(this.f2872a, this.f2873b, this.f2874c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: f, reason: collision with root package name */
        private static final byte[] f2875f = new byte[1792];

        /* renamed from: a, reason: collision with root package name */
        private final CharSequence f2876a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f2877b;

        /* renamed from: c, reason: collision with root package name */
        private final int f2878c;

        /* renamed from: d, reason: collision with root package name */
        private int f2879d;

        /* renamed from: e, reason: collision with root package name */
        private char f2880e;

        static {
            for (int i6 = 0; i6 < 1792; i6++) {
                f2875f[i6] = Character.getDirectionality(i6);
            }
        }

        b(CharSequence charSequence, boolean z6) {
            this.f2876a = charSequence;
            this.f2877b = z6;
            this.f2878c = charSequence.length();
        }

        private static byte c(char c7) {
            if (c7 < 1792) {
                return f2875f[c7];
            }
            return Character.getDirectionality(c7);
        }

        private byte f() {
            char charAt;
            int i6 = this.f2879d;
            do {
                int i7 = this.f2879d;
                if (i7 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f2876a;
                int i8 = i7 - 1;
                this.f2879d = i8;
                charAt = charSequence.charAt(i8);
                this.f2880e = charAt;
                if (charAt == '&') {
                    return (byte) 12;
                }
            } while (charAt != ';');
            this.f2879d = i6;
            this.f2880e = ';';
            return (byte) 13;
        }

        private byte g() {
            char charAt;
            do {
                int i6 = this.f2879d;
                if (i6 < this.f2878c) {
                    CharSequence charSequence = this.f2876a;
                    this.f2879d = i6 + 1;
                    charAt = charSequence.charAt(i6);
                    this.f2880e = charAt;
                } else {
                    return (byte) 12;
                }
            } while (charAt != ';');
            return (byte) 12;
        }

        private byte h() {
            char charAt;
            int i6 = this.f2879d;
            while (true) {
                int i7 = this.f2879d;
                if (i7 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f2876a;
                int i8 = i7 - 1;
                this.f2879d = i8;
                char charAt2 = charSequence.charAt(i8);
                this.f2880e = charAt2;
                if (charAt2 == '<') {
                    return (byte) 12;
                }
                if (charAt2 == '>') {
                    break;
                }
                if (charAt2 == '\"' || charAt2 == '\'') {
                    do {
                        int i9 = this.f2879d;
                        if (i9 > 0) {
                            CharSequence charSequence2 = this.f2876a;
                            int i10 = i9 - 1;
                            this.f2879d = i10;
                            charAt = charSequence2.charAt(i10);
                            this.f2880e = charAt;
                        }
                    } while (charAt != charAt2);
                }
            }
            this.f2879d = i6;
            this.f2880e = '>';
            return (byte) 13;
        }

        private byte i() {
            char charAt;
            int i6 = this.f2879d;
            while (true) {
                int i7 = this.f2879d;
                if (i7 < this.f2878c) {
                    CharSequence charSequence = this.f2876a;
                    this.f2879d = i7 + 1;
                    char charAt2 = charSequence.charAt(i7);
                    this.f2880e = charAt2;
                    if (charAt2 == '>') {
                        return (byte) 12;
                    }
                    if (charAt2 == '\"' || charAt2 == '\'') {
                        do {
                            int i8 = this.f2879d;
                            if (i8 < this.f2878c) {
                                CharSequence charSequence2 = this.f2876a;
                                this.f2879d = i8 + 1;
                                charAt = charSequence2.charAt(i8);
                                this.f2880e = charAt;
                            }
                        } while (charAt != charAt2);
                    }
                } else {
                    this.f2879d = i6;
                    this.f2880e = '<';
                    return (byte) 13;
                }
            }
        }

        byte a() {
            char charAt = this.f2876a.charAt(this.f2879d - 1);
            this.f2880e = charAt;
            if (Character.isLowSurrogate(charAt)) {
                int codePointBefore = Character.codePointBefore(this.f2876a, this.f2879d);
                this.f2879d -= Character.charCount(codePointBefore);
                return Character.getDirectionality(codePointBefore);
            }
            this.f2879d--;
            byte c7 = c(this.f2880e);
            if (this.f2877b) {
                char c8 = this.f2880e;
                if (c8 == '>') {
                    return h();
                }
                if (c8 == ';') {
                    return f();
                }
                return c7;
            }
            return c7;
        }

        byte b() {
            char charAt = this.f2876a.charAt(this.f2879d);
            this.f2880e = charAt;
            if (Character.isHighSurrogate(charAt)) {
                int codePointAt = Character.codePointAt(this.f2876a, this.f2879d);
                this.f2879d += Character.charCount(codePointAt);
                return Character.getDirectionality(codePointAt);
            }
            this.f2879d++;
            byte c7 = c(this.f2880e);
            if (this.f2877b) {
                char c8 = this.f2880e;
                if (c8 == '<') {
                    return i();
                }
                if (c8 == '&') {
                    return g();
                }
                return c7;
            }
            return c7;
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:46:0x0045. Please report as an issue. */
        int d() {
            this.f2879d = 0;
            int i6 = 0;
            int i7 = 0;
            int i8 = 0;
            while (this.f2879d < this.f2878c && i6 == 0) {
                byte b7 = b();
                if (b7 != 0) {
                    if (b7 != 1 && b7 != 2) {
                        if (b7 != 9) {
                            switch (b7) {
                                case 14:
                                case 15:
                                    i8++;
                                    i7 = -1;
                                    continue;
                                case 16:
                                case 17:
                                    i8++;
                                    i7 = 1;
                                    continue;
                                case 18:
                                    i8--;
                                    i7 = 0;
                                    continue;
                            }
                        }
                    } else if (i8 == 0) {
                        return 1;
                    }
                } else if (i8 == 0) {
                    return -1;
                }
                i6 = i8;
            }
            if (i6 == 0) {
                return 0;
            }
            if (i7 != 0) {
                return i7;
            }
            while (this.f2879d > 0) {
                switch (a()) {
                    case 14:
                    case 15:
                        if (i6 == i8) {
                            return -1;
                        }
                        i8--;
                    case 16:
                    case 17:
                        if (i6 == i8) {
                            return 1;
                        }
                        i8--;
                    case 18:
                        i8++;
                }
            }
            return 0;
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:33:0x001c. Please report as an issue. */
        int e() {
            this.f2879d = this.f2878c;
            int i6 = 0;
            while (true) {
                int i7 = i6;
                while (this.f2879d > 0) {
                    byte a7 = a();
                    if (a7 != 0) {
                        if (a7 != 1 && a7 != 2) {
                            if (a7 != 9) {
                                switch (a7) {
                                    case 14:
                                    case 15:
                                        if (i7 == i6) {
                                            return -1;
                                        }
                                        i6--;
                                        break;
                                    case 16:
                                    case 17:
                                        if (i7 == i6) {
                                            return 1;
                                        }
                                        i6--;
                                        break;
                                    case 18:
                                        i6++;
                                        break;
                                    default:
                                        if (i7 != 0) {
                                            break;
                                        } else {
                                            break;
                                        }
                                }
                            } else {
                                continue;
                            }
                        } else {
                            if (i6 == 0) {
                                return 1;
                            }
                            if (i7 == 0) {
                                break;
                            }
                        }
                    } else {
                        if (i6 == 0) {
                            return -1;
                        }
                        if (i7 == 0) {
                            break;
                        }
                    }
                }
                return 0;
            }
        }
    }

    static {
        TextDirectionHeuristicCompat textDirectionHeuristicCompat = TextDirectionHeuristicsCompat.f2854c;
        f2864d = textDirectionHeuristicCompat;
        f2865e = Character.toString((char) 8206);
        f2866f = Character.toString((char) 8207);
        f2867g = new a(false, 2, textDirectionHeuristicCompat);
        f2868h = new a(true, 2, textDirectionHeuristicCompat);
    }

    a(boolean z6, int i6, TextDirectionHeuristicCompat textDirectionHeuristicCompat) {
        this.f2869a = z6;
        this.f2870b = i6;
        this.f2871c = textDirectionHeuristicCompat;
    }

    private static int a(CharSequence charSequence) {
        return new b(charSequence, false).d();
    }

    private static int b(CharSequence charSequence) {
        return new b(charSequence, false).e();
    }

    public static a c() {
        return new C0026a().a();
    }

    static boolean e(Locale locale) {
        if (e.a(locale) == 1) {
            return true;
        }
        return false;
    }

    private String f(CharSequence charSequence, TextDirectionHeuristicCompat textDirectionHeuristicCompat) {
        boolean isRtl = textDirectionHeuristicCompat.isRtl(charSequence, 0, charSequence.length());
        if (!this.f2869a && (isRtl || b(charSequence) == 1)) {
            return f2865e;
        }
        if (this.f2869a) {
            if (!isRtl || b(charSequence) == -1) {
                return f2866f;
            }
            return "";
        }
        return "";
    }

    private String g(CharSequence charSequence, TextDirectionHeuristicCompat textDirectionHeuristicCompat) {
        boolean isRtl = textDirectionHeuristicCompat.isRtl(charSequence, 0, charSequence.length());
        if (!this.f2869a && (isRtl || a(charSequence) == 1)) {
            return f2865e;
        }
        if (this.f2869a) {
            if (!isRtl || a(charSequence) == -1) {
                return f2866f;
            }
            return "";
        }
        return "";
    }

    public boolean d() {
        if ((this.f2870b & 2) != 0) {
            return true;
        }
        return false;
    }

    public CharSequence h(CharSequence charSequence) {
        return i(charSequence, this.f2871c, true);
    }

    public CharSequence i(CharSequence charSequence, TextDirectionHeuristicCompat textDirectionHeuristicCompat, boolean z6) {
        TextDirectionHeuristicCompat textDirectionHeuristicCompat2;
        char c7;
        TextDirectionHeuristicCompat textDirectionHeuristicCompat3;
        if (charSequence == null) {
            return null;
        }
        boolean isRtl = textDirectionHeuristicCompat.isRtl(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (d() && z6) {
            if (isRtl) {
                textDirectionHeuristicCompat3 = TextDirectionHeuristicsCompat.f2853b;
            } else {
                textDirectionHeuristicCompat3 = TextDirectionHeuristicsCompat.f2852a;
            }
            spannableStringBuilder.append((CharSequence) g(charSequence, textDirectionHeuristicCompat3));
        }
        if (isRtl != this.f2869a) {
            if (isRtl) {
                c7 = 8235;
            } else {
                c7 = 8234;
            }
            spannableStringBuilder.append(c7);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z6) {
            if (isRtl) {
                textDirectionHeuristicCompat2 = TextDirectionHeuristicsCompat.f2853b;
            } else {
                textDirectionHeuristicCompat2 = TextDirectionHeuristicsCompat.f2852a;
            }
            spannableStringBuilder.append((CharSequence) f(charSequence, textDirectionHeuristicCompat2));
        }
        return spannableStringBuilder;
    }

    public String j(String str) {
        return k(str, this.f2871c, true);
    }

    public String k(String str, TextDirectionHeuristicCompat textDirectionHeuristicCompat, boolean z6) {
        if (str == null) {
            return null;
        }
        return i(str, textDirectionHeuristicCompat, z6).toString();
    }
}
