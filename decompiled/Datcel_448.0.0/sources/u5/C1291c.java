package u5;

import java.util.Collections;
import java.util.Map;

/* renamed from: u5.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1291c {

    /* renamed from: a, reason: collision with root package name */
    public final String f16571a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f16572b;

    public C1291c(String str, Map map) {
        this.f16571a = str;
        this.f16572b = map;
    }

    public static C1291c a(String str) {
        return new C1291c(str, Collections.EMPTY_MAP);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1291c)) {
            return false;
        }
        C1291c c1291c = (C1291c) obj;
        return this.f16571a.equals(c1291c.f16571a) && this.f16572b.equals(c1291c.f16572b);
    }

    public final int hashCode() {
        return this.f16572b.hashCode() + (this.f16571a.hashCode() * 31);
    }

    public final String toString() {
        return "FieldDescriptor{name=" + this.f16571a + ", properties=" + this.f16572b.values() + "}";
    }
}
