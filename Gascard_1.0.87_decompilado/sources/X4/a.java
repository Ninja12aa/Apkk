package X4;

import B.AbstractC0025m0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f5176a;

    /* renamed from: b, reason: collision with root package name */
    public final String f5177b;

    /* renamed from: c, reason: collision with root package name */
    public final String f5178c;

    public a(String str, String str2) {
        this.f5176a = str;
        this.f5177b = null;
        this.f5178c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (!this.f5176a.equals(aVar.f5176a)) {
            return false;
        }
        return this.f5178c.equals(aVar.f5178c);
    }

    public final int hashCode() {
        return this.f5178c.hashCode() + (this.f5176a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DartEntrypoint( bundle path: ");
        sb.append(this.f5176a);
        sb.append(", function: ");
        return AbstractC0025m0.o(sb, this.f5178c, " )");
    }

    public a(String str, String str2, String str3) {
        this.f5176a = str;
        this.f5177b = str2;
        this.f5178c = str3;
    }
}
