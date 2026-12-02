package F;

import G5.i;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d implements e {

    /* renamed from: a, reason: collision with root package name */
    public final String f931a;

    /* renamed from: b, reason: collision with root package name */
    public final C.c f932b;

    public d(String str, C.c cVar) {
        i.f("requiredUseCases", str);
        i.f("featureRequiring", cVar);
        this.f931a = str;
        this.f932b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (i.a(this.f931a, dVar.f931a) && i.a(this.f932b, dVar.f932b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f932b.hashCode() + (this.f931a.hashCode() * 31);
    }

    public final String toString() {
        return "UseCaseMissing(requiredUseCases=" + this.f931a + ", featureRequiring=" + this.f932b + ')';
    }
}
