package E2;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final Object f1348a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1349b;

    public g(Object obj, String str) {
        this.f1348a = obj;
        this.f1349b = str;
    }

    public final String a() {
        int identityHashCode = System.identityHashCode(this.f1348a);
        String str = this.f1349b;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(identityHashCode).length());
        sb.append(str);
        sb.append("@");
        sb.append(identityHashCode);
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f1348a == gVar.f1348a && this.f1349b.equals(gVar.f1349b);
    }

    public final int hashCode() {
        return this.f1349b.hashCode() + (System.identityHashCode(this.f1348a) * 31);
    }
}
