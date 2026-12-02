package j$.time.format;

/* loaded from: classes2.dex */
public final class l implements f {

    /* renamed from: a, reason: collision with root package name */
    public final String f12228a;

    public l(String str) {
        this.f12228a = str;
    }

    @Override // j$.time.format.f
    public final boolean h(p pVar, StringBuilder sb) {
        sb.append(this.f12228a);
        return true;
    }

    public final String toString() {
        return "'" + this.f12228a.replace("'", "''") + "'";
    }
}
