package io.flutter.plugins.googlemaps;

import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class L {

    /* renamed from: a, reason: collision with root package name */
    public Double f8056a;

    /* renamed from: b, reason: collision with root package name */
    public C1084k0 f8057b;

    /* renamed from: c, reason: collision with root package name */
    public Double f8058c;

    /* renamed from: d, reason: collision with root package name */
    public Double f8059d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && L.class == obj.getClass()) {
            L l4 = (L) obj;
            if (this.f8056a.equals(l4.f8056a) && this.f8057b.equals(l4.f8057b) && this.f8058c.equals(l4.f8058c) && this.f8059d.equals(l4.f8059d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f8056a, this.f8057b, this.f8058c, this.f8059d);
    }
}
