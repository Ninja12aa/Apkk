package z5;

import java.util.ArrayList;

/* renamed from: z5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1560a {

    /* renamed from: a, reason: collision with root package name */
    public final String f18050a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f18051b;

    public C1560a(String str, ArrayList arrayList) {
        if (str == null) {
            throw new NullPointerException("Null userAgent");
        }
        this.f18050a = str;
        this.f18051b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1560a)) {
            return false;
        }
        C1560a c1560a = (C1560a) obj;
        return this.f18050a.equals(c1560a.f18050a) && this.f18051b.equals(c1560a.f18051b);
    }

    public final int hashCode() {
        return ((this.f18050a.hashCode() ^ 1000003) * 1000003) ^ this.f18051b.hashCode();
    }

    public final String toString() {
        return "HeartBeatResult{userAgent=" + this.f18050a + ", usedDates=" + this.f18051b + "}";
    }
}
