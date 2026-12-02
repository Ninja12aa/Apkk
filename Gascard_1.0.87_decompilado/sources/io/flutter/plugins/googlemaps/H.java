package io.flutter.plugins.googlemaps;

import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class H {

    /* renamed from: a, reason: collision with root package name */
    public String f8030a;

    /* renamed from: b, reason: collision with root package name */
    public m0 f8031b;

    /* renamed from: c, reason: collision with root package name */
    public Double f8032c;

    /* renamed from: d, reason: collision with root package name */
    public Double f8033d;

    /* renamed from: e, reason: collision with root package name */
    public Double f8034e;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && H.class == obj.getClass()) {
            H h6 = (H) obj;
            if (this.f8030a.equals(h6.f8030a) && this.f8031b.equals(h6.f8031b) && this.f8032c.equals(h6.f8032c) && Objects.equals(this.f8033d, h6.f8033d) && Objects.equals(this.f8034e, h6.f8034e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f8030a, this.f8031b, this.f8032c, this.f8033d, this.f8034e);
    }
}
