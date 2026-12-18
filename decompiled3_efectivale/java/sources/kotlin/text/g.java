package kotlin.text;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    private final String f13372a;

    /* renamed from: b, reason: collision with root package name */
    private final v5.c f13373b;

    public g(String str, v5.c cVar) {
        s5.h.f(str, "value");
        s5.h.f(cVar, "range");
        this.f13372a = str;
        this.f13373b = cVar;
    }

    public final String a() {
        return this.f13372a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (s5.h.a(this.f13372a, gVar.f13372a) && s5.h.a(this.f13373b, gVar.f13373b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (this.f13372a.hashCode() * 31) + this.f13373b.hashCode();
    }

    public String toString() {
        return "MatchGroup(value=" + this.f13372a + ", range=" + this.f13373b + ')';
    }
}
