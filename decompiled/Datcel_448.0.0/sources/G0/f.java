package G0;

import java.util.Objects;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final String f2328a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2329b;

    /* renamed from: c, reason: collision with root package name */
    public final String f2330c;

    public f(String str, String str2, String str3) {
        this.f2328a = str;
        this.f2329b = str2;
        this.f2330c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f.class == obj.getClass()) {
            f fVar = (f) obj;
            if (Objects.equals(this.f2328a, fVar.f2328a) && Objects.equals(this.f2329b, fVar.f2329b) && Objects.equals(this.f2330c, fVar.f2330c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f2328a.hashCode() * 31;
        String str = this.f2329b;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f2330c;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }
}
