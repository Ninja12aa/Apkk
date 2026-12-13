package r7;

import java.util.List;
import java.util.Map;
import w0.AbstractC1404c;

/* renamed from: r7.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1219f {

    /* renamed from: a, reason: collision with root package name */
    public final String f15767a;

    /* renamed from: b, reason: collision with root package name */
    public final q f15768b;

    /* renamed from: c, reason: collision with root package name */
    public final Map f15769c;

    /* renamed from: d, reason: collision with root package name */
    public final String f15770d;

    public C1219f(String str, q qVar, Map map, String str2) {
        this.f15767a = str;
        this.f15768b = qVar;
        this.f15769c = map;
        this.f15770d = str2;
    }

    public final List a() {
        return y7.h.K(this.f15767a, this.f15768b, this.f15769c, this.f15770d);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1219f)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return AbstractC1404c.f(a(), ((C1219f) obj).a());
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        return "CreationOptions(uri=" + this.f15767a + ", formatHint=" + this.f15768b + ", httpHeaders=" + this.f15769c + ", userAgent=" + this.f15770d + ")";
    }
}
