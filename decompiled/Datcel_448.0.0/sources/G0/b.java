package G0;

import java.util.Objects;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f2299a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2300b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2301c;

    /* renamed from: d, reason: collision with root package name */
    public final int f2302d;

    public b(String str, int i9, int i10, String str2) {
        this.f2299a = str;
        this.f2300b = str2;
        this.f2301c = i9;
        this.f2302d = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f2301c == bVar.f2301c && this.f2302d == bVar.f2302d && Objects.equals(this.f2299a, bVar.f2299a) && Objects.equals(this.f2300b, bVar.f2300b);
    }

    public final int hashCode() {
        return Objects.hash(this.f2299a, this.f2300b, Integer.valueOf(this.f2301c), Integer.valueOf(this.f2302d));
    }
}
