package io.flutter.plugins.googlemaps;

import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class X {

    /* renamed from: a, reason: collision with root package name */
    public Y f8074a;

    /* renamed from: b, reason: collision with root package name */
    public E f8075b;

    /* renamed from: c, reason: collision with root package name */
    public Double f8076c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && X.class == obj.getClass()) {
            X x6 = (X) obj;
            if (this.f8074a.equals(x6.f8074a) && Objects.equals(this.f8075b, x6.f8075b) && Objects.equals(this.f8076c, x6.f8076c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f8074a, this.f8075b, this.f8076c);
    }
}
