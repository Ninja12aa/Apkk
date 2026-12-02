package io.flutter.plugins.googlemaps;

import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.flutter.plugins.googlemaps.d0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1070d0 {

    /* renamed from: a, reason: collision with root package name */
    public Double f8104a;

    /* renamed from: b, reason: collision with root package name */
    public Double f8105b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1070d0.class == obj.getClass()) {
            C1070d0 c1070d0 = (C1070d0) obj;
            if (this.f8104a.equals(c1070d0.f8104a) && this.f8105b.equals(c1070d0.f8105b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f8104a, this.f8105b);
    }
}
