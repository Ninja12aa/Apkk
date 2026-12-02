package j$.time.format;

/* loaded from: classes2.dex */
public final class c implements e {

    /* renamed from: a, reason: collision with root package name */
    public final char f10592a;

    public c(char c6) {
        this.f10592a = c6;
    }

    @Override // j$.time.format.e
    public final boolean s(s sVar, StringBuilder sb) {
        sb.append(this.f10592a);
        return true;
    }

    @Override // j$.time.format.e
    public final int A(p pVar, CharSequence charSequence, int i6) {
        if (i6 == charSequence.length()) {
            return ~i6;
        }
        char charAt = charSequence.charAt(i6);
        char c6 = this.f10592a;
        return (charAt == c6 || (!pVar.f10629b && (Character.toUpperCase(charAt) == Character.toUpperCase(c6) || Character.toLowerCase(charAt) == Character.toLowerCase(c6)))) ? i6 + 1 : ~i6;
    }

    public final String toString() {
        char c6 = this.f10592a;
        if (c6 == '\'') {
            return "''";
        }
        return "'" + c6 + "'";
    }
}
