package C0;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.Locale;

/* JADX INFO: compiled from: BidiFormatter.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h.e f910d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f911e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f912f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f913g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f914h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f917c;

    /* JADX INFO: renamed from: C0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BidiFormatter.java */
    public static final class C0011a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f918a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f919b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final h.e f920c;

        public C0011a() {
            Locale locale = Locale.getDefault();
            h.e eVar = a.f910d;
            this.f918a = TextUtils.getLayoutDirectionFromLocale(locale) == 1;
            this.f920c = a.f910d;
            this.f919b = 2;
        }

        public C0011a(Locale locale) {
            h.e eVar = a.f910d;
            this.f918a = TextUtils.getLayoutDirectionFromLocale(locale) == 1;
            this.f920c = a.f910d;
            this.f919b = 2;
        }

        public C0011a(boolean z10) {
            this.f918a = z10;
            this.f920c = a.f910d;
            this.f919b = 2;
        }
    }

    /* JADX INFO: compiled from: BidiFormatter.java */
    public static class b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final byte[] f921f = new byte[1792];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CharSequence f922a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f923b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f924c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f925d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public char f926e;

        static {
            for (int i10 = 0; i10 < 1792; i10++) {
                f921f[i10] = Character.getDirectionality(i10);
            }
        }

        public b(CharSequence charSequence, boolean z10) {
            this.f922a = charSequence;
            this.f923b = z10;
            this.f924c = charSequence.length();
        }

        public final byte a() {
            char cCharAt;
            char cCharAt2;
            int i10 = this.f925d - 1;
            CharSequence charSequence = this.f922a;
            char cCharAt3 = charSequence.charAt(i10);
            this.f926e = cCharAt3;
            if (Character.isLowSurrogate(cCharAt3)) {
                int iCodePointBefore = Character.codePointBefore(charSequence, this.f925d);
                this.f925d -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.f925d--;
            char c10 = this.f926e;
            byte directionality = c10 < 1792 ? f921f[c10] : Character.getDirectionality(c10);
            if (!this.f923b) {
                return directionality;
            }
            char c11 = this.f926e;
            if (c11 != '>') {
                if (c11 != ';') {
                    return directionality;
                }
                int i11 = this.f925d;
                do {
                    int i12 = this.f925d;
                    if (i12 <= 0) {
                        break;
                    }
                    int i13 = i12 - 1;
                    this.f925d = i13;
                    cCharAt = charSequence.charAt(i13);
                    this.f926e = cCharAt;
                    if (cCharAt == '&') {
                        return (byte) 12;
                    }
                } while (cCharAt != ';');
                this.f925d = i11;
                this.f926e = ';';
                return (byte) 13;
            }
            int i14 = this.f925d;
            while (true) {
                int i15 = this.f925d;
                if (i15 <= 0) {
                    break;
                }
                int i16 = i15 - 1;
                this.f925d = i16;
                char cCharAt4 = charSequence.charAt(i16);
                this.f926e = cCharAt4;
                if (cCharAt4 == '<') {
                    return (byte) 12;
                }
                if (cCharAt4 == '>') {
                    break;
                }
                if (cCharAt4 == '\"' || cCharAt4 == '\'') {
                    do {
                        int i17 = this.f925d;
                        if (i17 <= 0) {
                            break;
                        }
                        int i18 = i17 - 1;
                        this.f925d = i18;
                        cCharAt2 = charSequence.charAt(i18);
                        this.f926e = cCharAt2;
                    } while (cCharAt2 != cCharAt4);
                }
            }
            this.f925d = i14;
            this.f926e = '>';
            return (byte) 13;
        }
    }

    static {
        h.e eVar = h.f939c;
        f910d = eVar;
        f911e = Character.toString((char) 8206);
        f912f = Character.toString((char) 8207);
        f913g = new a(false, 2, eVar);
        f914h = new a(true, 2, eVar);
    }

    public a(boolean z10, int i10, g gVar) {
        this.f915a = z10;
        this.f916b = i10;
        this.f917c = gVar;
    }

    public static int a(CharSequence charSequence) {
        byte directionality;
        char cCharAt;
        char cCharAt2;
        b bVar = new b(charSequence, false);
        bVar.f925d = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int i13 = bVar.f925d;
            int i14 = bVar.f924c;
            if (i13 < i14 && i10 == 0) {
                CharSequence charSequence2 = bVar.f922a;
                char cCharAt3 = charSequence2.charAt(i13);
                bVar.f926e = cCharAt3;
                if (Character.isHighSurrogate(cCharAt3)) {
                    int iCodePointAt = Character.codePointAt(charSequence2, bVar.f925d);
                    bVar.f925d = Character.charCount(iCodePointAt) + bVar.f925d;
                    directionality = Character.getDirectionality(iCodePointAt);
                } else {
                    bVar.f925d++;
                    char c10 = bVar.f926e;
                    directionality = c10 < 1792 ? b.f921f[c10] : Character.getDirectionality(c10);
                    if (bVar.f923b) {
                        char c11 = bVar.f926e;
                        byte b10 = 12;
                        if (c11 == '<') {
                            int i15 = bVar.f925d;
                            while (true) {
                                int i16 = bVar.f925d;
                                if (i16 < i14) {
                                    bVar.f925d = i16 + 1;
                                    char cCharAt4 = charSequence2.charAt(i16);
                                    bVar.f926e = cCharAt4;
                                    if (cCharAt4 != '>') {
                                        if (cCharAt4 == '\"' || cCharAt4 == '\'') {
                                            do {
                                                int i17 = bVar.f925d;
                                                if (i17 >= i14) {
                                                    break;
                                                }
                                                bVar.f925d = i17 + 1;
                                                cCharAt2 = charSequence2.charAt(i17);
                                                bVar.f926e = cCharAt2;
                                            } while (cCharAt2 != cCharAt4);
                                        }
                                    }
                                } else {
                                    bVar.f925d = i15;
                                    bVar.f926e = '<';
                                    b10 = 13;
                                }
                            }
                        } else if (c11 == '&') {
                            do {
                                int i18 = bVar.f925d;
                                if (i18 < i14) {
                                    bVar.f925d = i18 + 1;
                                    cCharAt = charSequence2.charAt(i18);
                                    bVar.f926e = cCharAt;
                                }
                            } while (cCharAt != ';');
                        }
                        directionality = b10;
                    }
                }
                if (directionality != 0) {
                    if (directionality == 1 || directionality == 2) {
                        if (i12 == 0) {
                            return 1;
                        }
                    } else if (directionality != 9) {
                        switch (directionality) {
                            case 14:
                            case 15:
                                i12++;
                                i11 = -1;
                                continue;
                            case 16:
                            case 17:
                                i12++;
                                i11 = 1;
                                continue;
                            case 18:
                                i12--;
                                i11 = 0;
                                continue;
                        }
                    }
                } else if (i12 == 0) {
                    return -1;
                }
                i10 = i12;
            }
        }
        if (i10 == 0) {
            return 0;
        }
        if (i11 != 0) {
            return i11;
        }
        while (bVar.f925d > 0) {
            switch (bVar.a()) {
                case 14:
                case 15:
                    if (i10 == i12) {
                        return -1;
                    }
                    i12--;
                    break;
                case 16:
                case 17:
                    if (i10 == i12) {
                        return 1;
                    }
                    i12--;
                    break;
                case 18:
                    i12++;
                    break;
                default:
                    break;
            }
        }
        return 0;
    }

    public static int b(CharSequence charSequence) {
        b bVar = new b(charSequence, false);
        bVar.f925d = bVar.f924c;
        int i10 = 0;
        while (true) {
            int i11 = i10;
            while (bVar.f925d > 0) {
                byte bA = bVar.a();
                if (bA == 0) {
                    if (i10 == 0) {
                        return -1;
                    }
                    if (i11 == 0) {
                    }
                } else if (bA == 1 || bA == 2) {
                    if (i10 == 0) {
                        return 1;
                    }
                    if (i11 == 0) {
                    }
                } else if (bA != 9) {
                    switch (bA) {
                        case 14:
                        case 15:
                            if (i11 == i10) {
                                return -1;
                            }
                            i10--;
                            break;
                        case 16:
                        case 17:
                            if (i11 == i10) {
                                return 1;
                            }
                            i10--;
                            break;
                        case 18:
                            i10++;
                            break;
                        default:
                            if (i11 != 0) {
                            }
                            break;
                    }
                } else {
                    continue;
                }
            }
            return 0;
        }
    }

    public static a c() {
        C0011a c0011a = new C0011a();
        int i10 = c0011a.f919b;
        if (i10 == 2 && c0011a.f920c == f910d) {
            return c0011a.f918a ? f914h : f913g;
        }
        return new a(c0011a.f918a, i10, c0011a.f920c);
    }

    public final SpannableStringBuilder d(CharSequence charSequence, g gVar) {
        String str;
        if (charSequence == null) {
            return null;
        }
        boolean zB = ((h.d) gVar).b(charSequence.length(), charSequence);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i10 = this.f916b & 2;
        String str2 = "";
        String str3 = f912f;
        String str4 = f911e;
        boolean z10 = this.f915a;
        if (i10 != 0) {
            boolean zB2 = (zB ? h.f938b : h.f937a).b(charSequence.length(), charSequence);
            if (z10 || !(zB2 || a(charSequence) == 1)) {
                str = (!z10 || (zB2 && a(charSequence) != -1)) ? "" : str3;
            } else {
                str = str4;
            }
            spannableStringBuilder.append((CharSequence) str);
        }
        if (zB != z10) {
            spannableStringBuilder.append(zB ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        boolean zB3 = (zB ? h.f938b : h.f937a).b(charSequence.length(), charSequence);
        if (!z10 && (zB3 || b(charSequence) == 1)) {
            str2 = str4;
        } else if (z10 && (!zB3 || b(charSequence) == -1)) {
            str2 = str3;
        }
        spannableStringBuilder.append((CharSequence) str2);
        return spannableStringBuilder;
    }
}
