package F;

import B.L0;
import G5.i;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c implements e {

    /* renamed from: a, reason: collision with root package name */
    public final L0 f930a;

    public c(L0 l02) {
        this.f930a = l02;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof c) && i.a(this.f930a, ((c) obj).f930a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f930a.hashCode();
    }

    public final String toString() {
        return "UnsupportedUseCase(unsupportedUseCase=" + this.f930a + ')';
    }
}
