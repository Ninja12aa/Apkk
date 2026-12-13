package q7;

import java.util.Map;
import java.util.Objects;

/* renamed from: q7.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1177e {

    /* renamed from: a, reason: collision with root package name */
    public Boolean f15639a;

    /* renamed from: b, reason: collision with root package name */
    public Boolean f15640b;

    /* renamed from: c, reason: collision with root package name */
    public Map f15641c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1177e.class == obj.getClass()) {
            C1177e c1177e = (C1177e) obj;
            if (this.f15639a.equals(c1177e.f15639a) && this.f15640b.equals(c1177e.f15640b) && this.f15641c.equals(c1177e.f15641c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f15639a, this.f15640b, this.f15641c);
    }
}
