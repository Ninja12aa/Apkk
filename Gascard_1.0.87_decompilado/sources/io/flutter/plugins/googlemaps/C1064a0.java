package io.flutter.plugins.googlemaps;

import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.flutter.plugins.googlemaps.a0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1064a0 {

    /* renamed from: a, reason: collision with root package name */
    public String f8090a;

    /* renamed from: b, reason: collision with root package name */
    public C1084k0 f8091b;

    /* renamed from: c, reason: collision with root package name */
    public l0 f8092c;

    /* renamed from: d, reason: collision with root package name */
    public List f8093d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1064a0.class == obj.getClass()) {
            C1064a0 c1064a0 = (C1064a0) obj;
            if (this.f8090a.equals(c1064a0.f8090a) && this.f8091b.equals(c1064a0.f8091b) && this.f8092c.equals(c1064a0.f8092c) && this.f8093d.equals(c1064a0.f8093d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f8090a, this.f8091b, this.f8092c, this.f8093d);
    }
}
