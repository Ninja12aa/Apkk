package j$.time.format;

/* loaded from: classes2.dex */
public final class d implements f {

    /* renamed from: a, reason: collision with root package name */
    public final char f12208a;

    public d(char c7) {
        this.f12208a = c7;
    }

    @Override // j$.time.format.f
    public final boolean h(p pVar, StringBuilder sb) {
        sb.append(this.f12208a);
        return true;
    }

    public final String toString() {
        char c7 = this.f12208a;
        if (c7 == '\'') {
            return "''";
        }
        return "'" + c7 + "'";
    }
}
