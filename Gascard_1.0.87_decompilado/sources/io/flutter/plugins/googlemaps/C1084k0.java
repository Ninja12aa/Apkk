package io.flutter.plugins.googlemaps;

import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.flutter.plugins.googlemaps.k0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1084k0 {

    /* renamed from: a, reason: collision with root package name */
    public Double f8205a;

    /* renamed from: b, reason: collision with root package name */
    public Double f8206b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1084k0.class == obj.getClass()) {
            C1084k0 c1084k0 = (C1084k0) obj;
            if (this.f8205a.equals(c1084k0.f8205a) && this.f8206b.equals(c1084k0.f8206b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f8205a, this.f8206b);
    }
}
