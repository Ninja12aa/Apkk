package io.flutter.plugins.googlemaps;

import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class G {

    /* renamed from: a, reason: collision with root package name */
    public String f8027a;

    /* renamed from: b, reason: collision with root package name */
    public Double f8028b;

    /* renamed from: c, reason: collision with root package name */
    public C1070d0 f8029c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && G.class == obj.getClass()) {
            G g6 = (G) obj;
            if (this.f8027a.equals(g6.f8027a) && this.f8028b.equals(g6.f8028b) && Objects.equals(this.f8029c, g6.f8029c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f8027a, this.f8028b, this.f8029c);
    }
}
