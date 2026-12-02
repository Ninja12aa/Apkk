package p5;

import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: p5.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1551e {

    /* renamed from: a, reason: collision with root package name */
    public Boolean f12371a;

    /* renamed from: b, reason: collision with root package name */
    public Boolean f12372b;

    /* renamed from: c, reason: collision with root package name */
    public Map f12373c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1551e.class == obj.getClass()) {
            C1551e c1551e = (C1551e) obj;
            if (this.f12371a.equals(c1551e.f12371a) && this.f12372b.equals(c1551e.f12372b) && this.f12373c.equals(c1551e.f12373c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f12371a, this.f12372b, this.f12373c);
    }
}
