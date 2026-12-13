package r2;

import J2.N;
import java.io.Serializable;

/* renamed from: r2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1188b implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: a, reason: collision with root package name */
    public final String f15670a;

    /* renamed from: b, reason: collision with root package name */
    public final String f15671b;

    public C1188b(String str, String str2) {
        this.f15670a = str2;
        this.f15671b = N.C(str) ? null : str;
    }

    private final Object writeReplace() {
        return new C1187a(this.f15671b, this.f15670a);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1188b) {
            C1188b c1188b = (C1188b) obj;
            String str = c1188b.f15671b;
            String str2 = this.f15671b;
            if ((str == null ? str2 == null : str.equals(str2)) && c1188b.f15670a.equals(this.f15670a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f15671b;
        return (str != null ? str.hashCode() : 0) ^ this.f15670a.hashCode();
    }
}
