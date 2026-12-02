package io.flutter.plugins.googlemaps;

import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.flutter.plugins.googlemaps.c0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1068c0 {

    /* renamed from: a, reason: collision with root package name */
    public Long f8098a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1068c0.class == obj.getClass()) {
            return this.f8098a.equals(((C1068c0) obj).f8098a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f8098a);
    }
}
