package o1;

import java.util.Objects;
import u7.AbstractC1330t;

/* loaded from: classes.dex */
public final class p extends j {

    /* renamed from: b, reason: collision with root package name */
    public final String f14539b;

    /* renamed from: c, reason: collision with root package name */
    public final String f14540c;

    public p(String str, String str2, String str3) {
        super(str);
        this.f14539b = str2;
        this.f14540c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && p.class == obj.getClass()) {
            p pVar = (p) obj;
            if (this.f14525a.equals(pVar.f14525a) && Objects.equals(this.f14539b, pVar.f14539b) && Objects.equals(this.f14540c, pVar.f14540c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int a2 = AbstractC1330t.a(527, 31, this.f14525a);
        String str = this.f14539b;
        int hashCode = (a2 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f14540c;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // o1.j
    public final String toString() {
        return this.f14525a + ": url=" + this.f14540c;
    }
}
