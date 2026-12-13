package G0;

import java.util.Objects;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final String f2339a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2340b;

    /* renamed from: c, reason: collision with root package name */
    public final String f2341c;

    /* renamed from: d, reason: collision with root package name */
    public final String f2342d;

    /* renamed from: e, reason: collision with root package name */
    public final String f2343e;

    public i(String str, String str2, String str3, String str4, String str5) {
        this.f2339a = str;
        this.f2340b = str2;
        this.f2341c = str3;
        this.f2342d = str4;
        this.f2343e = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Objects.equals(this.f2339a, iVar.f2339a) && Objects.equals(this.f2340b, iVar.f2340b) && Objects.equals(this.f2341c, iVar.f2341c) && Objects.equals(this.f2342d, iVar.f2342d) && Objects.equals(this.f2343e, iVar.f2343e);
    }

    public final int hashCode() {
        String str = this.f2339a;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f2340b;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f2341c;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f2342d;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f2343e;
        return hashCode4 + (str5 != null ? str5.hashCode() : 0);
    }
}
