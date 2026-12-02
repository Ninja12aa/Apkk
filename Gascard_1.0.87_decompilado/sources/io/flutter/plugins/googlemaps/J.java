package io.flutter.plugins.googlemaps;

import java.util.Arrays;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class J {

    /* renamed from: a, reason: collision with root package name */
    public byte[] f8044a;

    /* renamed from: b, reason: collision with root package name */
    public m0 f8045b;

    /* renamed from: c, reason: collision with root package name */
    public Double f8046c;

    /* renamed from: d, reason: collision with root package name */
    public Double f8047d;

    /* renamed from: e, reason: collision with root package name */
    public Double f8048e;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && J.class == obj.getClass()) {
            J j = (J) obj;
            if (Arrays.equals(this.f8044a, j.f8044a) && this.f8045b.equals(j.f8045b) && this.f8046c.equals(j.f8046c) && Objects.equals(this.f8047d, j.f8047d) && Objects.equals(this.f8048e, j.f8048e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f8044a) + (Objects.hash(this.f8045b, this.f8046c, this.f8047d, this.f8048e) * 31);
    }
}
