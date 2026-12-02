package io.flutter.plugins.googlemaps;

import java.util.Arrays;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class I {

    /* renamed from: a, reason: collision with root package name */
    public byte[] f8041a;

    /* renamed from: b, reason: collision with root package name */
    public C1070d0 f8042b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && I.class == obj.getClass()) {
            I i6 = (I) obj;
            if (Arrays.equals(this.f8041a, i6.f8041a) && Objects.equals(this.f8042b, i6.f8042b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f8041a) + (Objects.hash(this.f8042b) * 31);
    }
}
