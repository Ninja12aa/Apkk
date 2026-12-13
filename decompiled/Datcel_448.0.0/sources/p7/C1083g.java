package p7;

import java.util.List;

/* renamed from: p7.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1083g {

    /* renamed from: a, reason: collision with root package name */
    public final String f15031a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f15032b;

    public C1083g(String str, boolean z8) {
        this.f15031a = str;
        this.f15032b = z8;
    }

    public final List a() {
        return y7.h.K(this.f15031a, Boolean.valueOf(this.f15032b));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1083g)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return B2.x.i(a(), ((C1083g) obj).a());
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        return "SharedPreferencesPigeonOptions(fileName=" + this.f15031a + ", useDataStore=" + this.f15032b + ")";
    }
}
