package V;

import B.C0026n;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import u.AbstractC1781v;

/* renamed from: V.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0195k {

    /* renamed from: d, reason: collision with root package name */
    public static final C0195k f3370d = new C0195k(0, 2, null);

    /* renamed from: e, reason: collision with root package name */
    public static final Set f3371e = Collections.unmodifiableSet(new HashSet(Arrays.asList(0, -1)));

    /* renamed from: f, reason: collision with root package name */
    public static final D.T f3372f = new D.T(new C0195k(0, 1, null));

    /* renamed from: a, reason: collision with root package name */
    public final int f3373a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3374b;

    /* renamed from: c, reason: collision with root package name */
    public final C0026n f3375c;

    public C0195k(int i5, int i6, C0026n c0026n) {
        this.f3373a = i5;
        if (i6 == 0) {
            throw new NullPointerException("Null streamState");
        }
        this.f3374b = i6;
        this.f3375c = c0026n;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0195k)) {
            return false;
        }
        C0195k c0195k = (C0195k) obj;
        if (this.f3373a != c0195k.f3373a || !AbstractC1781v.a(this.f3374b, c0195k.f3374b)) {
            return false;
        }
        C0026n c0026n = c0195k.f3375c;
        C0026n c0026n2 = this.f3375c;
        return c0026n2 == null ? c0026n == null : c0026n2.equals(c0026n);
    }

    public final int hashCode() {
        int j = (((this.f3373a ^ 1000003) * 1000003) ^ AbstractC1781v.j(this.f3374b)) * 1000003;
        C0026n c0026n = this.f3375c;
        return (c0026n == null ? 0 : c0026n.hashCode()) ^ j;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StreamInfo{id=");
        sb.append(this.f3373a);
        sb.append(", streamState=");
        int i5 = this.f3374b;
        sb.append(i5 != 1 ? i5 != 2 ? "null" : "INACTIVE" : "ACTIVE");
        sb.append(", inProgressTransformationInfo=");
        sb.append(this.f3375c);
        sb.append("}");
        return sb.toString();
    }
}
