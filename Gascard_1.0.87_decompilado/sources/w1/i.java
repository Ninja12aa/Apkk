package w1;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final t f13925a;

    /* renamed from: b, reason: collision with root package name */
    public final r f13926b;

    public i(t tVar, r rVar) {
        G5.i.f("field", rVar);
        this.f13925a = tVar;
        this.f13926b = rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (this.f13925a == iVar.f13925a && this.f13926b == iVar.f13926b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        t tVar = this.f13925a;
        if (tVar == null) {
            hashCode = 0;
        } else {
            hashCode = tVar.hashCode();
        }
        return this.f13926b.hashCode() + (hashCode * 31);
    }

    public final String toString() {
        return "SectionCustomEventFieldMapping(section=" + this.f13925a + ", field=" + this.f13926b + ')';
    }
}
