package io.flutter.plugins.googlemaps;

import java.util.Arrays;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class x0 {

    /* renamed from: a, reason: collision with root package name */
    public Long f8305a;

    /* renamed from: b, reason: collision with root package name */
    public Long f8306b;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f8307c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && x0.class == obj.getClass()) {
            x0 x0Var = (x0) obj;
            if (this.f8305a.equals(x0Var.f8305a) && this.f8306b.equals(x0Var.f8306b) && Arrays.equals(this.f8307c, x0Var.f8307c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f8307c) + (Objects.hash(this.f8305a, this.f8306b) * 31);
    }
}
