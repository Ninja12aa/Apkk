package io.flutter.plugins.googlemaps;

import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class z0 {

    /* renamed from: a, reason: collision with root package name */
    public String f8316a;

    /* renamed from: b, reason: collision with root package name */
    public Boolean f8317b;

    /* renamed from: c, reason: collision with root package name */
    public Double f8318c;

    /* renamed from: d, reason: collision with root package name */
    public Long f8319d;

    /* renamed from: e, reason: collision with root package name */
    public Boolean f8320e;

    /* renamed from: f, reason: collision with root package name */
    public Long f8321f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && z0.class == obj.getClass()) {
            z0 z0Var = (z0) obj;
            if (this.f8316a.equals(z0Var.f8316a) && this.f8317b.equals(z0Var.f8317b) && this.f8318c.equals(z0Var.f8318c) && this.f8319d.equals(z0Var.f8319d) && this.f8320e.equals(z0Var.f8320e) && this.f8321f.equals(z0Var.f8321f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f8316a, this.f8317b, this.f8318c, this.f8319d, this.f8320e, this.f8321f);
    }
}
