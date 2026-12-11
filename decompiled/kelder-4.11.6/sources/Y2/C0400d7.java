package Y2;

import U2.C0184d;
import java.util.Arrays;

/* renamed from: Y2.d7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0400d7 {

    /* renamed from: a, reason: collision with root package name */
    public final EnumC0391c7 f4690a;

    public /* synthetic */ C0400d7(C0184d c0184d) {
        this.f4690a = (EnumC0391c7) c0184d.f3142T;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof C0400d7) && F2.C.l(this.f4690a, ((C0400d7) obj).f4690a) && F2.C.l(null, null) && F2.C.l(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4690a, null, null});
    }
}
