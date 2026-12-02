package k0;

import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: k0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1368a {

    /* renamed from: a, reason: collision with root package name */
    public String f11385a;

    /* renamed from: b, reason: collision with root package name */
    public String f11386b;

    /* renamed from: c, reason: collision with root package name */
    public List f11387c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1368a)) {
            return false;
        }
        C1368a c1368a = (C1368a) obj;
        if (Objects.equals(this.f11385a, c1368a.f11385a) && Objects.equals(this.f11386b, c1368a.f11386b) && Objects.equals(this.f11387c, c1368a.f11387c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f11385a, this.f11386b, this.f11387c);
    }
}
