package Q6;

import B2.v;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f5465a;

    /* renamed from: b, reason: collision with root package name */
    public final String f5466b;

    /* renamed from: c, reason: collision with root package name */
    public final String f5467c;

    public a(String str, String str2) {
        this.f5465a = str;
        this.f5466b = null;
        this.f5467c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f5465a.equals(aVar.f5465a)) {
            return this.f5467c.equals(aVar.f5467c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f5467c.hashCode() + (this.f5465a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DartEntrypoint( bundle path: ");
        sb.append(this.f5465a);
        sb.append(", function: ");
        return v.n(sb, this.f5467c, " )");
    }

    public a(String str, String str2, String str3) {
        this.f5465a = str;
        this.f5466b = str2;
        this.f5467c = str3;
    }
}
