package j$.time.format;

/* loaded from: classes2.dex */
public final class d implements f {

    /* renamed from: a, reason: collision with root package name */
    public final char f12211a;

    public d(char c7) {
        this.f12211a = c7;
    }

    @Override // j$.time.format.f
    public final boolean h(p pVar, StringBuilder sb) {
        sb.append(this.f12211a);
        return true;
    }

    public final String toString() {
        char c7 = this.f12211a;
        if (c7 == '\'') {
            return "''";
        }
        return "'" + c7 + "'";
    }
}
