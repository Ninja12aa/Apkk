package O2;

import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.t8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0352t8 {

    /* renamed from: a, reason: collision with root package name */
    public final K f3073a;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0352t8)) {
            return false;
        }
        return v2.v.k(this.f3073a, ((C0352t8) obj).f3073a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3073a});
    }
}
