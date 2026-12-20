package h1;

/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public final String f28336a;

    /* renamed from: b, reason: collision with root package name */
    public final int f28337b;

    public g(String str, int i10) {
        this.f28336a = str;
        this.f28337b = i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (this.f28337b != gVar.f28337b) {
            return false;
        }
        return this.f28336a.equals(gVar.f28336a);
    }

    public int hashCode() {
        return (this.f28336a.hashCode() * 31) + this.f28337b;
    }
}
