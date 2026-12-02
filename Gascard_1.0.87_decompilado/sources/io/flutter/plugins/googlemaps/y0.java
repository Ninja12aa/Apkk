package io.flutter.plugins.googlemaps;

import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class y0 {

    /* renamed from: a, reason: collision with root package name */
    public Boolean f8310a;

    /* renamed from: b, reason: collision with root package name */
    public Boolean f8311b;

    /* renamed from: c, reason: collision with root package name */
    public Double f8312c;

    /* renamed from: d, reason: collision with root package name */
    public Double f8313d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && y0.class == obj.getClass()) {
            y0 y0Var = (y0) obj;
            if (this.f8310a.equals(y0Var.f8310a) && this.f8311b.equals(y0Var.f8311b) && this.f8312c.equals(y0Var.f8312c) && this.f8313d.equals(y0Var.f8313d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f8310a, this.f8311b, this.f8312c, this.f8313d);
    }
}
