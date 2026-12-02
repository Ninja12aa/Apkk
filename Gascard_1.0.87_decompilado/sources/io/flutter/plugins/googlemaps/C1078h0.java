package io.flutter.plugins.googlemaps;

import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.flutter.plugins.googlemaps.h0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1078h0 {

    /* renamed from: a, reason: collision with root package name */
    public List f8157a;

    /* renamed from: b, reason: collision with root package name */
    public List f8158b;

    /* renamed from: c, reason: collision with root package name */
    public Long f8159c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1078h0.class == obj.getClass()) {
            C1078h0 c1078h0 = (C1078h0) obj;
            if (this.f8157a.equals(c1078h0.f8157a) && this.f8158b.equals(c1078h0.f8158b) && this.f8159c.equals(c1078h0.f8159c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f8157a, this.f8158b, this.f8159c);
    }
}
