package S;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: e, reason: collision with root package name */
    public static final byte[] f5853e = new byte[1792];

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f5854a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5855b;

    /* renamed from: c, reason: collision with root package name */
    public int f5856c;

    /* renamed from: d, reason: collision with root package name */
    public char f5857d;

    static {
        for (int i9 = 0; i9 < 1792; i9++) {
            f5853e[i9] = Character.getDirectionality(i9);
        }
    }

    public a(CharSequence charSequence) {
        this.f5854a = charSequence;
        this.f5855b = charSequence.length();
    }

    public final byte a() {
        int i9 = this.f5856c - 1;
        CharSequence charSequence = this.f5854a;
        char charAt = charSequence.charAt(i9);
        this.f5857d = charAt;
        if (Character.isLowSurrogate(charAt)) {
            int codePointBefore = Character.codePointBefore(charSequence, this.f5856c);
            this.f5856c -= Character.charCount(codePointBefore);
            return Character.getDirectionality(codePointBefore);
        }
        this.f5856c--;
        char c3 = this.f5857d;
        return c3 < 1792 ? f5853e[c3] : Character.getDirectionality(c3);
    }
}
