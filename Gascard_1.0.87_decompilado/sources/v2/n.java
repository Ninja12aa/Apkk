package v2;

import java.util.Arrays;
import t2.InterfaceC1706b;
import t2.InterfaceC1707c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class n implements InterfaceC1707c, InterfaceC1706b {

    /* renamed from: L, reason: collision with root package name */
    public static final n f13803L = new n(null);

    /* renamed from: H, reason: collision with root package name */
    public final String f13804H;

    public /* synthetic */ n(String str) {
        this.f13804H = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        return v.k(this.f13804H, ((n) obj).f13804H);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f13804H});
    }
}
