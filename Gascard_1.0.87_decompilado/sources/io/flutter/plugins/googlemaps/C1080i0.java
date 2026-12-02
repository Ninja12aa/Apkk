package io.flutter.plugins.googlemaps;

import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.flutter.plugins.googlemaps.i0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1080i0 {

    /* renamed from: a, reason: collision with root package name */
    public String f8162a;

    /* renamed from: b, reason: collision with root package name */
    public String f8163b;

    /* renamed from: c, reason: collision with root package name */
    public C1070d0 f8164c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1080i0.class == obj.getClass()) {
            C1080i0 c1080i0 = (C1080i0) obj;
            if (Objects.equals(this.f8162a, c1080i0.f8162a) && Objects.equals(this.f8163b, c1080i0.f8163b) && this.f8164c.equals(c1080i0.f8164c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f8162a, this.f8163b, this.f8164c);
    }
}
