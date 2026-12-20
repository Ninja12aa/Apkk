package h1;

/* loaded from: classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public String f28331a;

    /* renamed from: b, reason: collision with root package name */
    public Long f28332b;

    public d(String str, long j10) {
        this.f28331a = str;
        this.f28332b = Long.valueOf(j10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (!this.f28331a.equals(dVar.f28331a)) {
            return false;
        }
        Long l10 = this.f28332b;
        Long l11 = dVar.f28332b;
        return l10 != null ? l10.equals(l11) : l11 == null;
    }

    public int hashCode() {
        int hashCode = this.f28331a.hashCode() * 31;
        Long l10 = this.f28332b;
        return hashCode + (l10 != null ? l10.hashCode() : 0);
    }

    public d(String str, boolean z10) {
        this(str, z10 ? 1L : 0L);
    }
}
