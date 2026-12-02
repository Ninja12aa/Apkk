package j$.time.format;

/* loaded from: classes2.dex */
public final class m implements e {

    /* renamed from: a, reason: collision with root package name */
    public final String f10617a;

    public m(String str) {
        this.f10617a = str;
    }

    @Override // j$.time.format.e
    public final boolean s(s sVar, StringBuilder sb) {
        sb.append(this.f10617a);
        return true;
    }

    @Override // j$.time.format.e
    public final int A(p pVar, CharSequence charSequence, int i6) {
        if (i6 > charSequence.length() || i6 < 0) {
            throw new IndexOutOfBoundsException();
        }
        String str = this.f10617a;
        return !pVar.g(charSequence, i6, str, 0, str.length()) ? ~i6 : str.length() + i6;
    }

    public final String toString() {
        return "'" + this.f10617a.replace("'", "''") + "'";
    }
}
