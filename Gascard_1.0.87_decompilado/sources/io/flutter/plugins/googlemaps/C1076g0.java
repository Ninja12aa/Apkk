package io.flutter.plugins.googlemaps;

import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.flutter.plugins.googlemaps.g0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1076g0 {

    /* renamed from: a, reason: collision with root package name */
    public String f8135a;

    /* renamed from: b, reason: collision with root package name */
    public List f8136b;

    /* renamed from: c, reason: collision with root package name */
    public C1078h0 f8137c;

    /* renamed from: d, reason: collision with root package name */
    public Double f8138d;

    /* renamed from: e, reason: collision with root package name */
    public Long f8139e;

    /* renamed from: f, reason: collision with root package name */
    public Double f8140f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1076g0.class == obj.getClass()) {
            C1076g0 c1076g0 = (C1076g0) obj;
            if (this.f8135a.equals(c1076g0.f8135a) && this.f8136b.equals(c1076g0.f8136b) && Objects.equals(this.f8137c, c1076g0.f8137c) && this.f8138d.equals(c1076g0.f8138d) && this.f8139e.equals(c1076g0.f8139e) && Objects.equals(this.f8140f, c1076g0.f8140f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f8135a, this.f8136b, this.f8137c, this.f8138d, this.f8139e, this.f8140f);
    }
}
