package io.flutter.plugins.googlemaps;

import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class V {

    /* renamed from: a, reason: collision with root package name */
    public Double f8071a;

    /* renamed from: b, reason: collision with root package name */
    public C1070d0 f8072b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && V.class == obj.getClass()) {
            V v6 = (V) obj;
            if (this.f8071a.equals(v6.f8071a) && Objects.equals(this.f8072b, v6.f8072b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f8071a, this.f8072b);
    }
}
