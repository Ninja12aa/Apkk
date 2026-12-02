package io.flutter.plugins.googlemaps;

import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.flutter.plugins.googlemaps.e0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1072e0 {

    /* renamed from: a, reason: collision with root package name */
    public Double f8107a;

    /* renamed from: b, reason: collision with root package name */
    public Double f8108b;

    /* renamed from: c, reason: collision with root package name */
    public Double f8109c;

    /* renamed from: d, reason: collision with root package name */
    public Double f8110d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1072e0.class == obj.getClass()) {
            C1072e0 c1072e0 = (C1072e0) obj;
            if (this.f8107a.equals(c1072e0.f8107a) && this.f8108b.equals(c1072e0.f8108b) && this.f8109c.equals(c1072e0.f8109c) && this.f8110d.equals(c1072e0.f8110d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f8107a, this.f8108b, this.f8109c, this.f8110d);
    }
}
