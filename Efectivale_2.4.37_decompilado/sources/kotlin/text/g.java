package kotlin.text;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    private final String f13375a;

    /* renamed from: b, reason: collision with root package name */
    private final v5.c f13376b;

    public g(String str, v5.c cVar) {
        s5.h.f(str, "value");
        s5.h.f(cVar, "range");
        this.f13375a = str;
        this.f13376b = cVar;
    }

    public final String a() {
        return this.f13375a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (s5.h.a(this.f13375a, gVar.f13375a) && s5.h.a(this.f13376b, gVar.f13376b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (this.f13375a.hashCode() * 31) + this.f13376b.hashCode();
    }

    public String toString() {
        return "MatchGroup(value=" + this.f13375a + ", range=" + this.f13376b + ')';
    }
}
