package j$.time.format;

/* loaded from: classes2.dex */
final class d implements f {

    /* renamed from: a, reason: collision with root package name */
    private final char f13102a;

    d(char c3) {
        this.f13102a = c3;
    }

    @Override // j$.time.format.f
    public final boolean q(t tVar, StringBuilder sb) {
        sb.append(this.f13102a);
        return true;
    }

    @Override // j$.time.format.f
    public final int s(q qVar, CharSequence charSequence, int i9) {
        if (i9 == charSequence.length()) {
            return ~i9;
        }
        char charAt = charSequence.charAt(i9);
        char c3 = this.f13102a;
        return (charAt == c3 || (!qVar.j() && (Character.toUpperCase(charAt) == Character.toUpperCase(c3) || Character.toLowerCase(charAt) == Character.toLowerCase(c3)))) ? i9 + 1 : ~i9;
    }

    public final String toString() {
        char c3 = this.f13102a;
        if (c3 == '\'') {
            return "''";
        }
        return "'" + c3 + "'";
    }
}
