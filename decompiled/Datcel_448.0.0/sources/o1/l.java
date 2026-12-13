package o1;

import java.util.Objects;

/* loaded from: classes.dex */
public final class l extends j {

    /* renamed from: b, reason: collision with root package name */
    public final String f14527b;

    /* renamed from: c, reason: collision with root package name */
    public final String f14528c;

    /* renamed from: d, reason: collision with root package name */
    public final String f14529d;

    public l(String str, String str2, String str3) {
        super("----");
        this.f14527b = str;
        this.f14528c = str2;
        this.f14529d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l.class == obj.getClass()) {
            l lVar = (l) obj;
            if (Objects.equals(this.f14528c, lVar.f14528c) && Objects.equals(this.f14527b, lVar.f14527b) && Objects.equals(this.f14529d, lVar.f14529d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f14527b;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f14528c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f14529d;
        return hashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // o1.j
    public final String toString() {
        return this.f14525a + ": domain=" + this.f14527b + ", description=" + this.f14528c;
    }
}
