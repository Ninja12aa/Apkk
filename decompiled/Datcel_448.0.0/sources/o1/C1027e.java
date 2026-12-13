package o1;

import java.util.Objects;

/* renamed from: o1.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1027e extends j {

    /* renamed from: b, reason: collision with root package name */
    public final String f14513b;

    /* renamed from: c, reason: collision with root package name */
    public final String f14514c;

    /* renamed from: d, reason: collision with root package name */
    public final String f14515d;

    public C1027e(String str, String str2, String str3) {
        super("COMM");
        this.f14513b = str;
        this.f14514c = str2;
        this.f14515d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1027e.class == obj.getClass()) {
            C1027e c1027e = (C1027e) obj;
            if (Objects.equals(this.f14514c, c1027e.f14514c) && Objects.equals(this.f14513b, c1027e.f14513b) && Objects.equals(this.f14515d, c1027e.f14515d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f14513b;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f14514c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f14515d;
        return hashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // o1.j
    public final String toString() {
        return this.f14525a + ": language=" + this.f14513b + ", description=" + this.f14514c + ", text=" + this.f14515d;
    }
}
