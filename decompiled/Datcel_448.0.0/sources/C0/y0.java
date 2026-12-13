package C0;

import java.util.Objects;
import x4.AbstractC1461W;

/* loaded from: classes.dex */
public final class y0 {

    /* renamed from: b, reason: collision with root package name */
    public static final y0 f1040b;

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC1461W f1041a;

    static {
        L5.c cVar = new L5.c();
        cVar.f4340a = AbstractC1461W.C(2, 1, 5);
        f1040b = new y0(cVar);
    }

    public y0(L5.c cVar) {
        this.f1041a = (AbstractC1461W) cVar.f4340a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof y0) {
            return this.f1041a.equals(((y0) obj).f1041a);
        }
        return false;
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.f1041a, null, null, bool, bool, bool, bool);
    }
}
