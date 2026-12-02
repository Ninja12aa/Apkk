package w1;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final t f13927a;

    /* renamed from: b, reason: collision with root package name */
    public final u f13928b;

    public j(t tVar, u uVar) {
        G5.i.f("section", tVar);
        this.f13927a = tVar;
        this.f13928b = uVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (this.f13927a == jVar.f13927a && this.f13928b == jVar.f13928b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.f13927a.hashCode() * 31;
        u uVar = this.f13928b;
        if (uVar == null) {
            hashCode = 0;
        } else {
            hashCode = uVar.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public final String toString() {
        return "SectionFieldMapping(section=" + this.f13927a + ", field=" + this.f13928b + ')';
    }
}
