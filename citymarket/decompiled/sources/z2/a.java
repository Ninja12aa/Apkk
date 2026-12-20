package z2;

/* loaded from: classes.dex */
public class a {

    /* renamed from: c, reason: collision with root package name */
    public static final a f36695c = new a(null, "ROOT");

    /* renamed from: a, reason: collision with root package name */
    private final a f36696a;

    /* renamed from: b, reason: collision with root package name */
    private final String f36697b;

    public a(a aVar, String str) {
        this.f36696a = aVar;
        this.f36697b = str;
    }

    public boolean a(a aVar) {
        a aVar2 = this.f36696a;
        if (aVar2 == null) {
            return false;
        }
        if (aVar2.equals(aVar)) {
            return true;
        }
        return this.f36696a.a(aVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        a aVar2 = this.f36696a;
        if (aVar2 == null ? aVar.f36696a == null : aVar2.equals(aVar.f36696a)) {
            return this.f36697b.equals(aVar.f36697b);
        }
        return false;
    }

    public int hashCode() {
        a aVar = this.f36696a;
        return ((aVar != null ? aVar.hashCode() : 0) * 31) + this.f36697b.hashCode();
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        if (this.f36696a != null) {
            str = this.f36696a.toString() + ".";
        } else {
            str = "::";
        }
        sb2.append(str);
        sb2.append(this.f36697b);
        return sb2.toString();
    }
}
