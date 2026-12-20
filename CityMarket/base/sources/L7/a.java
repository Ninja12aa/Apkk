package L7;

import java.util.List;

/* JADX INFO: compiled from: AutoValue_HeartBeatResult.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<String> f4553b;

    public a(String str, List<String> list) {
        if (str == null) {
            throw new NullPointerException("Null userAgent");
        }
        this.f4552a = str;
        if (list == null) {
            throw new NullPointerException("Null usedDates");
        }
        this.f4553b = list;
    }

    @Override // L7.l
    public final List<String> a() {
        return this.f4553b;
    }

    @Override // L7.l
    public final String b() {
        return this.f4552a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f4552a.equals(lVar.b()) && this.f4553b.equals(lVar.a());
    }

    public final int hashCode() {
        return ((this.f4552a.hashCode() ^ 1000003) * 1000003) ^ this.f4553b.hashCode();
    }

    public final String toString() {
        return "HeartBeatResult{userAgent=" + this.f4552a + ", usedDates=" + this.f4553b + "}";
    }
}
