package Y2;

import java.util.Arrays;
import t2.InterfaceC1706b;
import t2.InterfaceC1707c;
import v2.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a implements InterfaceC1707c, InterfaceC1706b {

    /* renamed from: H, reason: collision with root package name */
    public static final a f5282H = new Object();

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof a) && v.k(null, null) && v.k(null, null) && v.k(null, null) && v.k(null, null) && v.k(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        Boolean bool = Boolean.FALSE;
        return Arrays.hashCode(new Object[]{bool, bool, null, bool, bool, null, null, null, null});
    }
}
